package com.airbnb.lottie.parser.moshi;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
/* loaded from: classes.jar:com/airbnb/lottie/parser/moshi/JsonReader.class */
public abstract class JsonReader implements Closeable {
    private static final String[] REPLACEMENT_CHARS = new String[128];
    boolean failOnUnknown;
    boolean lenient;
    int stackSize;
    int[] scopes = new int[32];
    String[] pathNames = new String[32];
    int[] pathIndices = new int[32];

    /* loaded from: classes.jar:com/airbnb/lottie/parser/moshi/JsonReader$Options.class */
    public static final class Options {
        final okio.Options doubleQuoteSuffix;
        final String[] strings;

        private Options(String[] strArr, okio.Options options) {
            this.strings = strArr;
            this.doubleQuoteSuffix = options;
        }

        public static Options of(String... strArr) {
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                Buffer buffer = new Buffer();
                for (int i = 0; i < strArr.length; i++) {
                    JsonReader.string(buffer, strArr[i]);
                    buffer.readByte();
                    byteStringArr[i] = buffer.readByteString();
                }
                return new Options((String[]) strArr.clone(), okio.Options.of(byteStringArr));
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }
    }

    /* loaded from: classes.jar:com/airbnb/lottie/parser/moshi/JsonReader$Token.class */
    public enum Token {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i = 0; i <= 31; i++) {
            REPLACEMENT_CHARS[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = REPLACEMENT_CHARS;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public static JsonReader of(BufferedSource bufferedSource) {
        return new JsonUtf8Reader(bufferedSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void string(okio.BufferedSink r5, java.lang.String r6) throws java.io.IOException {
        /*
            java.lang.String[] r0 = com.airbnb.lottie.parser.moshi.JsonReader.REPLACEMENT_CHARS
            r14 = r0
            r0 = r5
            r1 = 34
            okio.BufferedSink r0 = r0.writeByte(r1)
            r0 = r6
            int r0 = r0.length()
            r10 = r0
            r0 = 0
            r7 = r0
            r0 = 0
            r9 = r0
        L19:
            r0 = r7
            r1 = r10
            if (r0 >= r1) goto L89
            r0 = r6
            r1 = r7
            char r0 = r0.charAt(r1)
            r11 = r0
            r0 = r11
            r1 = 128(0x80, float:1.794E-43)
            if (r0 >= r1) goto L44
            r0 = r14
            r1 = r11
            r0 = r0[r1]
            r13 = r0
            r0 = r13
            r12 = r0
            r0 = r13
            if (r0 != 0) goto L62
            r0 = r9
            r8 = r0
            goto L80
        L44:
            r0 = r11
            r1 = 8232(0x2028, float:1.1535E-41)
            if (r0 != r1) goto L53
            java.lang.String r0 = "\\u2028"
            r12 = r0
            goto L62
        L53:
            r0 = r9
            r8 = r0
            r0 = r11
            r1 = 8233(0x2029, float:1.1537E-41)
            if (r0 != r1) goto L80
            java.lang.String r0 = "\\u2029"
            r12 = r0
        L62:
            r0 = r9
            r1 = r7
            if (r0 >= r1) goto L73
            r0 = r5
            r1 = r6
            r2 = r9
            r3 = r7
            okio.BufferedSink r0 = r0.writeUtf8(r1, r2, r3)
        L73:
            r0 = r5
            r1 = r12
            okio.BufferedSink r0 = r0.writeUtf8(r1)
            r0 = r7
            r1 = 1
            int r0 = r0 + r1
            r8 = r0
        L80:
            int r7 = r7 + 1
            r0 = r8
            r9 = r0
            goto L19
        L89:
            r0 = r9
            r1 = r10
            if (r0 >= r1) goto L9c
            r0 = r5
            r1 = r6
            r2 = r9
            r3 = r10
            okio.BufferedSink r0 = r0.writeUtf8(r1, r2, r3)
        L9c:
            r0 = r5
            r1 = 34
            okio.BufferedSink r0 = r0.writeByte(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.JsonReader.string(okio.BufferedSink, java.lang.String):void");
    }

    public abstract void beginArray() throws IOException;

    public abstract void beginObject() throws IOException;

    public abstract void endArray() throws IOException;

    public abstract void endObject() throws IOException;

    public final String getPath() {
        return JsonScope.getPath(this.stackSize, this.scopes, this.pathNames, this.pathIndices);
    }

    public abstract boolean hasNext() throws IOException;

    public abstract boolean nextBoolean() throws IOException;

    public abstract double nextDouble() throws IOException;

    public abstract int nextInt() throws IOException;

    public abstract String nextName() throws IOException;

    public abstract String nextString() throws IOException;

    public abstract Token peek() throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void pushScope(int i) {
        int i2 = this.stackSize;
        int[] iArr = this.scopes;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                throw new JsonDataException("Nesting too deep at " + getPath());
            }
            this.scopes = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.pathNames;
            this.pathNames = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.pathIndices;
            this.pathIndices = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.scopes;
        int i3 = this.stackSize;
        this.stackSize = i3 + 1;
        iArr3[i3] = i;
    }

    public abstract int selectName(Options options) throws IOException;

    public abstract void skipName() throws IOException;

    public abstract void skipValue() throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final JsonEncodingException syntaxError(String str) throws JsonEncodingException {
        throw new JsonEncodingException(str + " at path " + getPath());
    }
}
