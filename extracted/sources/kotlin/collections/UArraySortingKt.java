package kotlin.collections;

import kotlin.Metadata;
import kotlin.UByteArray;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"��0\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\u001a'\u0010��\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010��\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\t\u0010\n\u001a'\u0010��\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\f\u0010\r\u001a'\u0010��\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001e\u0010\u0014\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001f\u0010\u0016\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b \u0010\u0018\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b!\u0010\u001a¨\u0006\""}, d2 = {"partition", "", "array", "Lkotlin/UByteArray;", "left", "right", "partition-4UcCI2c", "([BII)I", "Lkotlin/UIntArray;", "partition-oBK06Vg", "([III)I", "Lkotlin/ULongArray;", "partition--nroSd4", "([JII)I", "Lkotlin/UShortArray;", "partition-Aa5vz7o", "([SII)I", "quickSort", "", "quickSort-4UcCI2c", "([BII)V", "quickSort-oBK06Vg", "([III)V", "quickSort--nroSd4", "([JII)V", "quickSort-Aa5vz7o", "([SII)V", "sortArray", "fromIndex", "toIndex", "sortArray-4UcCI2c", "sortArray-oBK06Vg", "sortArray--nroSd4", "sortArray-Aa5vz7o", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.jar:kotlin/collections/UArraySortingKt.class */
public final class UArraySortingKt {
    /* JADX WARN: Incorrect condition in loop: B:10:0x0033 */
    /* renamed from: partition--nroSd4  reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final int m1454partitionnroSd4(long[] r5, int r6, int r7) {
        /*
            r0 = r5
            r1 = r6
            r2 = r7
            int r1 = r1 + r2
            r2 = 2
            int r1 = r1 / r2
            long r0 = kotlin.ULongArray.m1218getsVKNKU(r0, r1)
            r10 = r0
        Lb:
            r0 = r6
            r1 = r7
            if (r0 > r1) goto L6d
            r0 = r6
            r9 = r0
        L13:
            r0 = r7
            r8 = r0
            r0 = r5
            r1 = r9
            long r0 = kotlin.ULongArray.m1218getsVKNKU(r0, r1)
            r1 = r10
            int r0 = kotlin.UByte$$ExternalSyntheticBackport0.m(r0, r1)
            if (r0 >= 0) goto L29
            int r9 = r9 + 1
            goto L13
        L29:
            r0 = r5
            r1 = r8
            long r0 = kotlin.ULongArray.m1218getsVKNKU(r0, r1)
            r1 = r10
            int r0 = kotlin.UByte$$ExternalSyntheticBackport0.m(r0, r1)
            if (r0 <= 0) goto L3c
            int r8 = r8 + (-1)
            goto L29
        L3c:
            r0 = r9
            r6 = r0
            r0 = r8
            r7 = r0
            r0 = r9
            r1 = r8
            if (r0 > r1) goto Lb
            r0 = r5
            r1 = r9
            long r0 = kotlin.ULongArray.m1218getsVKNKU(r0, r1)
            r12 = r0
            r0 = r5
            r1 = r9
            r2 = r5
            r3 = r8
            long r2 = kotlin.ULongArray.m1218getsVKNKU(r2, r3)
            kotlin.ULongArray.m1223setk8EXiF4(r0, r1, r2)
            r0 = r5
            r1 = r8
            r2 = r12
            kotlin.ULongArray.m1223setk8EXiF4(r0, r1, r2)
            r0 = r9
            r1 = 1
            int r0 = r0 + r1
            r6 = r0
            r0 = r8
            r1 = 1
            int r0 = r0 - r1
            r7 = r0
            goto Lb
        L6d:
            r0 = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.UArraySortingKt.m1454partitionnroSd4(long[], int, int):int");
    }

    /* renamed from: partition-4UcCI2c  reason: not valid java name */
    private static final int m1455partition4UcCI2c(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        byte m1058getw2LRezQ = UByteArray.m1058getw2LRezQ(bArr, (i + i2) / 2);
        while (i <= i2) {
            int i5 = i;
            while (true) {
                i3 = m1058getw2LRezQ & 255;
                i4 = i2;
                if (Intrinsics.compare(UByteArray.m1058getw2LRezQ(bArr, i5) & 255, i3) >= 0) {
                    break;
                }
                i5++;
            }
            while (Intrinsics.compare(UByteArray.m1058getw2LRezQ(bArr, i4) & 255, i3) > 0) {
                i4--;
            }
            i = i5;
            i2 = i4;
            if (i5 <= i4) {
                byte m1058getw2LRezQ2 = UByteArray.m1058getw2LRezQ(bArr, i5);
                UByteArray.m1063setVurrAj0(bArr, i5, UByteArray.m1058getw2LRezQ(bArr, i4));
                UByteArray.m1063setVurrAj0(bArr, i4, m1058getw2LRezQ2);
                i = i5 + 1;
                i2 = i4 - 1;
            }
        }
        return i;
    }

    /* renamed from: partition-Aa5vz7o  reason: not valid java name */
    private static final int m1456partitionAa5vz7o(short[] sArr, int i, int i2) {
        int i3;
        int i4;
        short m1325getMh2AYeg = UShortArray.m1325getMh2AYeg(sArr, (i + i2) / 2);
        while (i <= i2) {
            int i5 = i;
            while (true) {
                i3 = m1325getMh2AYeg & 65535;
                i4 = i2;
                if (Intrinsics.compare(UShortArray.m1325getMh2AYeg(sArr, i5) & 65535, i3) >= 0) {
                    break;
                }
                i5++;
            }
            while (Intrinsics.compare(UShortArray.m1325getMh2AYeg(sArr, i4) & 65535, i3) > 0) {
                i4--;
            }
            i = i5;
            i2 = i4;
            if (i5 <= i4) {
                short m1325getMh2AYeg2 = UShortArray.m1325getMh2AYeg(sArr, i5);
                UShortArray.m1330set01HTLdE(sArr, i5, UShortArray.m1325getMh2AYeg(sArr, i4));
                UShortArray.m1330set01HTLdE(sArr, i4, m1325getMh2AYeg2);
                i = i5 + 1;
                i2 = i4 - 1;
            }
        }
        return i;
    }

    /* JADX WARN: Incorrect condition in loop: B:10:0x0033 */
    /* renamed from: partition-oBK06Vg  reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final int m1457partitionoBK06Vg(int[] r5, int r6, int r7) {
        /*
            r0 = r5
            r1 = r6
            r2 = r7
            int r1 = r1 + r2
            r2 = 2
            int r1 = r1 / r2
            int r0 = kotlin.UIntArray.m1138getpVg5ArA(r0, r1)
            r10 = r0
        Lb:
            r0 = r6
            r1 = r7
            if (r0 > r1) goto L6b
            r0 = r6
            r8 = r0
        L12:
            r0 = r7
            r9 = r0
            r0 = r5
            r1 = r8
            int r0 = kotlin.UIntArray.m1138getpVg5ArA(r0, r1)
            r1 = r10
            int r0 = kotlin.UByte$$ExternalSyntheticBackport0.m$2(r0, r1)
            if (r0 >= 0) goto L28
            int r8 = r8 + 1
            goto L12
        L28:
            r0 = r5
            r1 = r9
            int r0 = kotlin.UIntArray.m1138getpVg5ArA(r0, r1)
            r1 = r10
            int r0 = kotlin.UByte$$ExternalSyntheticBackport0.m$2(r0, r1)
            if (r0 <= 0) goto L3c
            int r9 = r9 + (-1)
            goto L28
        L3c:
            r0 = r8
            r6 = r0
            r0 = r9
            r7 = r0
            r0 = r8
            r1 = r9
            if (r0 > r1) goto Lb
            r0 = r5
            r1 = r8
            int r0 = kotlin.UIntArray.m1138getpVg5ArA(r0, r1)
            r6 = r0
            r0 = r5
            r1 = r8
            r2 = r5
            r3 = r9
            int r2 = kotlin.UIntArray.m1138getpVg5ArA(r2, r3)
            kotlin.UIntArray.m1143setVXSXFK8(r0, r1, r2)
            r0 = r5
            r1 = r9
            r2 = r6
            kotlin.UIntArray.m1143setVXSXFK8(r0, r1, r2)
            r0 = r8
            r1 = 1
            int r0 = r0 + r1
            r6 = r0
            r0 = r9
            r1 = 1
            int r0 = r0 - r1
            r7 = r0
            goto Lb
        L6b:
            r0 = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.UArraySortingKt.m1457partitionoBK06Vg(int[], int, int):int");
    }

    /* renamed from: quickSort--nroSd4  reason: not valid java name */
    private static final void m1458quickSortnroSd4(long[] jArr, int i, int i2) {
        int m1454partitionnroSd4 = m1454partitionnroSd4(jArr, i, i2);
        int i3 = m1454partitionnroSd4 - 1;
        if (i < i3) {
            m1458quickSortnroSd4(jArr, i, i3);
        }
        if (m1454partitionnroSd4 < i2) {
            m1458quickSortnroSd4(jArr, m1454partitionnroSd4, i2);
        }
    }

    /* renamed from: quickSort-4UcCI2c  reason: not valid java name */
    private static final void m1459quickSort4UcCI2c(byte[] bArr, int i, int i2) {
        int m1455partition4UcCI2c = m1455partition4UcCI2c(bArr, i, i2);
        int i3 = m1455partition4UcCI2c - 1;
        if (i < i3) {
            m1459quickSort4UcCI2c(bArr, i, i3);
        }
        if (m1455partition4UcCI2c < i2) {
            m1459quickSort4UcCI2c(bArr, m1455partition4UcCI2c, i2);
        }
    }

    /* renamed from: quickSort-Aa5vz7o  reason: not valid java name */
    private static final void m1460quickSortAa5vz7o(short[] sArr, int i, int i2) {
        int m1456partitionAa5vz7o = m1456partitionAa5vz7o(sArr, i, i2);
        int i3 = m1456partitionAa5vz7o - 1;
        if (i < i3) {
            m1460quickSortAa5vz7o(sArr, i, i3);
        }
        if (m1456partitionAa5vz7o < i2) {
            m1460quickSortAa5vz7o(sArr, m1456partitionAa5vz7o, i2);
        }
    }

    /* renamed from: quickSort-oBK06Vg  reason: not valid java name */
    private static final void m1461quickSortoBK06Vg(int[] iArr, int i, int i2) {
        int m1457partitionoBK06Vg = m1457partitionoBK06Vg(iArr, i, i2);
        int i3 = m1457partitionoBK06Vg - 1;
        if (i < i3) {
            m1461quickSortoBK06Vg(iArr, i, i3);
        }
        if (m1457partitionoBK06Vg < i2) {
            m1461quickSortoBK06Vg(iArr, m1457partitionoBK06Vg, i2);
        }
    }

    /* renamed from: sortArray--nroSd4  reason: not valid java name */
    public static final void m1462sortArraynroSd4(long[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m1458quickSortnroSd4(array, i, i2 - 1);
    }

    /* renamed from: sortArray-4UcCI2c  reason: not valid java name */
    public static final void m1463sortArray4UcCI2c(byte[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m1459quickSort4UcCI2c(array, i, i2 - 1);
    }

    /* renamed from: sortArray-Aa5vz7o  reason: not valid java name */
    public static final void m1464sortArrayAa5vz7o(short[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m1460quickSortAa5vz7o(array, i, i2 - 1);
    }

    /* renamed from: sortArray-oBK06Vg  reason: not valid java name */
    public static final void m1465sortArrayoBK06Vg(int[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m1461quickSortoBK06Vg(array, i, i2 - 1);
    }
}
