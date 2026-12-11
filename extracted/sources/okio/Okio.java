package okio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
/* loaded from: classes.jar:okio/Okio.class */
public final class Okio {
    static final Logger logger = Logger.getLogger(Okio.class.getName());

    private Okio() {
    }

    public static Sink appendingSink(File file) throws FileNotFoundException {
        if (file != null) {
            return sink(new FileOutputStream(file, true));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static Sink blackhole() {
        return new Sink() { // from class: okio.Okio.3
            @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
            }

            @Override // okio.Sink, java.io.Flushable
            public void flush() throws IOException {
            }

            @Override // okio.Sink
            public Timeout timeout() {
                return Timeout.NONE;
            }

            @Override // okio.Sink
            public void write(Buffer buffer, long j) throws IOException {
                buffer.skip(j);
            }
        };
    }

    public static BufferedSink buffer(Sink sink) {
        return new RealBufferedSink(sink);
    }

    public static BufferedSource buffer(Source source) {
        return new RealBufferedSource(source);
    }

    static boolean isAndroidGetsocknameError(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static Sink sink(File file) throws FileNotFoundException {
        if (file != null) {
            return sink(new FileOutputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static Sink sink(OutputStream outputStream) {
        return sink(outputStream, new Timeout());
    }

    private static Sink sink(OutputStream outputStream, Timeout timeout) {
        if (outputStream != null) {
            if (timeout != null) {
                return new Sink(timeout, outputStream) { // from class: okio.Okio.1
                    final OutputStream val$out;
                    final Timeout val$timeout;

                    {
                        this.val$timeout = timeout;
                        this.val$out = outputStream;
                    }

                    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
                    public void close() throws IOException {
                        this.val$out.close();
                    }

                    @Override // okio.Sink, java.io.Flushable
                    public void flush() throws IOException {
                        this.val$out.flush();
                    }

                    @Override // okio.Sink
                    public Timeout timeout() {
                        return this.val$timeout;
                    }

                    public String toString() {
                        return "sink(" + this.val$out + ")";
                    }

                    @Override // okio.Sink
                    public void write(Buffer buffer, long j) throws IOException {
                        Util.checkOffsetAndCount(buffer.size, 0L, j);
                        while (j > 0) {
                            this.val$timeout.throwIfReached();
                            Segment segment = buffer.head;
                            int min = (int) Math.min(j, segment.limit - segment.pos);
                            this.val$out.write(segment.data, segment.pos, min);
                            segment.pos += min;
                            long j2 = min;
                            long j3 = j - j2;
                            buffer.size -= j2;
                            j = j3;
                            if (segment.pos == segment.limit) {
                                buffer.head = segment.pop();
                                SegmentPool.recycle(segment);
                                j = j3;
                            }
                        }
                    }
                };
            }
            throw new IllegalArgumentException("timeout == null");
        }
        throw new IllegalArgumentException("out == null");
    }

    public static Sink sink(Socket socket) throws IOException {
        if (socket != null) {
            if (socket.getOutputStream() != null) {
                AsyncTimeout timeout = timeout(socket);
                return timeout.sink(sink(socket.getOutputStream(), timeout));
            }
            throw new IOException("socket's output stream == null");
        }
        throw new IllegalArgumentException("socket == null");
    }

    public static Sink sink(Path path, OpenOption... openOptionArr) throws IOException {
        OutputStream newOutputStream;
        if (path != null) {
            newOutputStream = Files.newOutputStream(path, openOptionArr);
            return sink(newOutputStream);
        }
        throw new IllegalArgumentException("path == null");
    }

    public static Source source(File file) throws FileNotFoundException {
        if (file != null) {
            return source(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static Source source(InputStream inputStream) {
        return source(inputStream, new Timeout());
    }

    private static Source source(InputStream inputStream, Timeout timeout) {
        if (inputStream != null) {
            if (timeout != null) {
                return new Source(timeout, inputStream) { // from class: okio.Okio.2
                    final InputStream val$in;
                    final Timeout val$timeout;

                    {
                        this.val$timeout = timeout;
                        this.val$in = inputStream;
                    }

                    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
                    public void close() throws IOException {
                        this.val$in.close();
                    }

                    @Override // okio.Source
                    public long read(Buffer buffer, long j) throws IOException {
                        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        if (i < 0) {
                            throw new IllegalArgumentException("byteCount < 0: " + j);
                        } else if (i == 0) {
                            return 0L;
                        } else {
                            try {
                                this.val$timeout.throwIfReached();
                                Segment writableSegment = buffer.writableSegment(1);
                                int read = this.val$in.read(writableSegment.data, writableSegment.limit, (int) Math.min(j, 8192 - writableSegment.limit));
                                if (read != -1) {
                                    writableSegment.limit += read;
                                    long j2 = read;
                                    buffer.size += j2;
                                    return j2;
                                } else if (writableSegment.pos == writableSegment.limit) {
                                    buffer.head = writableSegment.pop();
                                    SegmentPool.recycle(writableSegment);
                                    return -1L;
                                } else {
                                    return -1L;
                                }
                            } catch (AssertionError e) {
                                if (Okio.isAndroidGetsocknameError(e)) {
                                    throw new IOException(e);
                                }
                                throw e;
                            }
                        }
                    }

                    @Override // okio.Source
                    public Timeout timeout() {
                        return this.val$timeout;
                    }

                    public String toString() {
                        return "source(" + this.val$in + ")";
                    }
                };
            }
            throw new IllegalArgumentException("timeout == null");
        }
        throw new IllegalArgumentException("in == null");
    }

    public static Source source(Socket socket) throws IOException {
        if (socket != null) {
            if (socket.getInputStream() != null) {
                AsyncTimeout timeout = timeout(socket);
                return timeout.source(source(socket.getInputStream(), timeout));
            }
            throw new IOException("socket's input stream == null");
        }
        throw new IllegalArgumentException("socket == null");
    }

    public static Source source(Path path, OpenOption... openOptionArr) throws IOException {
        InputStream newInputStream;
        if (path != null) {
            newInputStream = Files.newInputStream(path, openOptionArr);
            return source(newInputStream);
        }
        throw new IllegalArgumentException("path == null");
    }

    private static AsyncTimeout timeout(Socket socket) {
        return new AsyncTimeout(socket) { // from class: okio.Okio.4
            final Socket val$socket;

            {
                this.val$socket = socket;
            }

            @Override // okio.AsyncTimeout
            protected IOException newTimeoutException(@Nullable IOException iOException) {
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            }

            @Override // okio.AsyncTimeout
            protected void timedOut() {
                try {
                    this.val$socket.close();
                } catch (AssertionError e) {
                    if (!Okio.isAndroidGetsocknameError(e)) {
                        throw e;
                    }
                    Logger logger2 = Okio.logger;
                    Level level = Level.WARNING;
                    logger2.log(level, "Failed to close timed out socket " + this.val$socket, (Throwable) e);
                } catch (Exception e2) {
                    Logger logger3 = Okio.logger;
                    Level level2 = Level.WARNING;
                    logger3.log(level2, "Failed to close timed out socket " + this.val$socket, (Throwable) e2);
                }
            }
        };
    }
}
