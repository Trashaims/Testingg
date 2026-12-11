package okio;

import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;
/* loaded from: classes.jar:okio/Options.class */
public final class Options extends AbstractList<ByteString> implements RandomAccess {
    final ByteString[] byteStrings;
    final int[] trie;

    private Options(ByteString[] byteStringArr, int[] iArr) {
        this.byteStrings = byteStringArr;
        this.trie = iArr;
    }

    private static void buildTrieRecursive(long j, Buffer buffer, int i, List<ByteString> list, int i2, int i3, List<Integer> list2) {
        int i4;
        int i5;
        int i6;
        if (i2 >= i3) {
            throw new AssertionError();
        }
        for (int i7 = i2; i7 < i3; i7++) {
            if (list.get(i7).size() < i) {
                throw new AssertionError();
            }
        }
        ByteString byteString = list.get(i2);
        ByteString byteString2 = list.get(i3 - 1);
        if (i == byteString.size()) {
            i4 = list2.get(i2).intValue();
            i2++;
            byteString = list.get(i2);
        } else {
            i4 = -1;
        }
        if (byteString.getByte(i) == byteString2.getByte(i)) {
            int min = Math.min(byteString.size(), byteString2.size());
            int i8 = 0;
            for (int i9 = i; i9 < min && byteString.getByte(i9) == byteString2.getByte(i9); i9++) {
                i8++;
            }
            long intCount = 1 + j + intCount(buffer) + 2 + i8;
            buffer.writeInt(-i8);
            buffer.writeInt(i4);
            int i10 = i;
            while (true) {
                i5 = i + i8;
                if (i10 >= i5) {
                    break;
                }
                buffer.writeInt(byteString.getByte(i10) & 255);
                i10++;
            }
            if (i2 + 1 == i3) {
                if (i5 != list.get(i2).size()) {
                    throw new AssertionError();
                }
                buffer.writeInt(list2.get(i2).intValue());
                return;
            }
            Buffer buffer2 = new Buffer();
            buffer.writeInt((int) ((intCount(buffer2) + intCount) * (-1)));
            buildTrieRecursive(intCount, buffer2, i5, list, i2, i3, list2);
            buffer.write(buffer2, buffer2.size());
            return;
        }
        int i11 = i2 + 1;
        int i12 = 1;
        while (true) {
            i6 = i12;
            if (i11 >= i3) {
                break;
            }
            int i13 = i6;
            if (list.get(i11 - 1).getByte(i) != list.get(i11).getByte(i)) {
                i13 = i6 + 1;
            }
            i11++;
            i12 = i13;
        }
        long intCount2 = j + intCount(buffer) + 2 + (i6 * 2);
        buffer.writeInt(i6);
        buffer.writeInt(i4);
        for (int i14 = i2; i14 < i3; i14++) {
            byte b = list.get(i14).getByte(i);
            if (i14 == i2 || b != list.get(i14 - 1).getByte(i)) {
                buffer.writeInt(b & 255);
            }
        }
        Buffer buffer3 = new Buffer();
        while (true) {
            int i15 = i2;
            if (i15 >= i3) {
                buffer.write(buffer3, buffer3.size());
                return;
            }
            byte b2 = list.get(i15).getByte(i);
            int i16 = i15 + 1;
            i2 = i16;
            while (true) {
                if (i2 >= i3) {
                    i2 = i3;
                    break;
                } else if (b2 != list.get(i2).getByte(i)) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i16 == i2 && i + 1 == list.get(i15).size()) {
                buffer.writeInt(list2.get(i15).intValue());
            } else {
                buffer.writeInt((int) ((intCount(buffer3) + intCount2) * (-1)));
                buildTrieRecursive(intCount2, buffer3, i + 1, list, i15, i2, list2);
            }
        }
    }

    private static int intCount(Buffer buffer) {
        return (int) (buffer.size() / 4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x013c, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static okio.Options of(okio.ByteString... r9) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Options.of(okio.ByteString[]):okio.Options");
    }

    @Override // java.util.AbstractList, java.util.List
    public ByteString get(int i) {
        return this.byteStrings[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.byteStrings.length;
    }
}
