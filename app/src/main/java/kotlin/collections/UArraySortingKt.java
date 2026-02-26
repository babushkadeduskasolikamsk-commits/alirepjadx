package kotlin.collections;

import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001e\u0010\u000b\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001f\u0010\u0010\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b \u0010\u0015\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b!\u0010\u001a¨\u0006\""}, m57991d2 = {"partition", "", "array", "Lkotlin/UByteArray;", "left", "right", "partition-4UcCI2c", "([BII)I", "quickSort", "", "quickSort-4UcCI2c", "([BII)V", "Lkotlin/UShortArray;", "partition-Aa5vz7o", "([SII)I", "quickSort-Aa5vz7o", "([SII)V", "Lkotlin/UIntArray;", "partition-oBK06Vg", "([III)I", "quickSort-oBK06Vg", "([III)V", "Lkotlin/ULongArray;", "partition--nroSd4", "([JII)I", "quickSort--nroSd4", "([JII)V", "sortArray", "fromIndex", "toIndex", "sortArray-4UcCI2c", "sortArray-Aa5vz7o", "sortArray-oBK06Vg", "sortArray--nroSd4", "kotlin-stdlib"}, m57992k = 2, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class UArraySortingKt {
    @ExperimentalUnsignedTypes
    /* renamed from: partition--nroSd4, reason: not valid java name */
    private static final int m74772partitionnroSd4(long[] jArr, int i11, int i12) {
        long jM74551getsVKNKU = ULongArray.m74551getsVKNKU(jArr, (i11 + i12) / 2);
        while (i11 <= i12) {
            while (Long.compare(ULongArray.m74551getsVKNKU(jArr, i11) ^ Long.MIN_VALUE, jM74551getsVKNKU ^ Long.MIN_VALUE) < 0) {
                i11++;
            }
            while (Long.compare(ULongArray.m74551getsVKNKU(jArr, i12) ^ Long.MIN_VALUE, jM74551getsVKNKU ^ Long.MIN_VALUE) > 0) {
                i12--;
            }
            if (i11 <= i12) {
                long jM74551getsVKNKU2 = ULongArray.m74551getsVKNKU(jArr, i11);
                ULongArray.m74556setk8EXiF4(jArr, i11, ULongArray.m74551getsVKNKU(jArr, i12));
                ULongArray.m74556setk8EXiF4(jArr, i12, jM74551getsVKNKU2);
                i11++;
                i12--;
            }
        }
        return i11;
    }

    @ExperimentalUnsignedTypes
    /* renamed from: partition-4UcCI2c, reason: not valid java name */
    private static final int m74773partition4UcCI2c(byte[] bArr, int i11, int i12) {
        int i13;
        byte bM74393getw2LRezQ = UByteArray.m74393getw2LRezQ(bArr, (i11 + i12) / 2);
        while (i11 <= i12) {
            while (true) {
                int iM74393getw2LRezQ = UByteArray.m74393getw2LRezQ(bArr, i11) & UByte.MAX_VALUE;
                i13 = bM74393getw2LRezQ & UByte.MAX_VALUE;
                if (Intrinsics.compare(iM74393getw2LRezQ, i13) >= 0) {
                    break;
                }
                i11++;
            }
            while (Intrinsics.compare(UByteArray.m74393getw2LRezQ(bArr, i12) & UByte.MAX_VALUE, i13) > 0) {
                i12--;
            }
            if (i11 <= i12) {
                byte bM74393getw2LRezQ2 = UByteArray.m74393getw2LRezQ(bArr, i11);
                UByteArray.m74398setVurrAj0(bArr, i11, UByteArray.m74393getw2LRezQ(bArr, i12));
                UByteArray.m74398setVurrAj0(bArr, i12, bM74393getw2LRezQ2);
                i11++;
                i12--;
            }
        }
        return i11;
    }

    @ExperimentalUnsignedTypes
    /* renamed from: partition-Aa5vz7o, reason: not valid java name */
    private static final int m74774partitionAa5vz7o(short[] sArr, int i11, int i12) {
        int i13;
        short sM74656getMh2AYeg = UShortArray.m74656getMh2AYeg(sArr, (i11 + i12) / 2);
        while (i11 <= i12) {
            while (true) {
                int iM74656getMh2AYeg = UShortArray.m74656getMh2AYeg(sArr, i11) & UShort.MAX_VALUE;
                i13 = sM74656getMh2AYeg & UShort.MAX_VALUE;
                if (Intrinsics.compare(iM74656getMh2AYeg, i13) >= 0) {
                    break;
                }
                i11++;
            }
            while (Intrinsics.compare(UShortArray.m74656getMh2AYeg(sArr, i12) & UShort.MAX_VALUE, i13) > 0) {
                i12--;
            }
            if (i11 <= i12) {
                short sM74656getMh2AYeg2 = UShortArray.m74656getMh2AYeg(sArr, i11);
                UShortArray.m74661set01HTLdE(sArr, i11, UShortArray.m74656getMh2AYeg(sArr, i12));
                UShortArray.m74661set01HTLdE(sArr, i12, sM74656getMh2AYeg2);
                i11++;
                i12--;
            }
        }
        return i11;
    }

    @ExperimentalUnsignedTypes
    /* renamed from: partition-oBK06Vg, reason: not valid java name */
    private static final int m74775partitionoBK06Vg(int[] iArr, int i11, int i12) {
        int iM74472getpVg5ArA = UIntArray.m74472getpVg5ArA(iArr, (i11 + i12) / 2);
        while (i11 <= i12) {
            while (Integer.compare(UIntArray.m74472getpVg5ArA(iArr, i11) ^ Integer.MIN_VALUE, iM74472getpVg5ArA ^ Integer.MIN_VALUE) < 0) {
                i11++;
            }
            while (Integer.compare(UIntArray.m74472getpVg5ArA(iArr, i12) ^ Integer.MIN_VALUE, iM74472getpVg5ArA ^ Integer.MIN_VALUE) > 0) {
                i12--;
            }
            if (i11 <= i12) {
                int iM74472getpVg5ArA2 = UIntArray.m74472getpVg5ArA(iArr, i11);
                UIntArray.m74477setVXSXFK8(iArr, i11, UIntArray.m74472getpVg5ArA(iArr, i12));
                UIntArray.m74477setVXSXFK8(iArr, i12, iM74472getpVg5ArA2);
                i11++;
                i12--;
            }
        }
        return i11;
    }

    @ExperimentalUnsignedTypes
    /* renamed from: quickSort--nroSd4, reason: not valid java name */
    private static final void m74776quickSortnroSd4(long[] jArr, int i11, int i12) {
        int iM74772partitionnroSd4 = m74772partitionnroSd4(jArr, i11, i12);
        int i13 = iM74772partitionnroSd4 - 1;
        if (i11 < i13) {
            m74776quickSortnroSd4(jArr, i11, i13);
        }
        if (iM74772partitionnroSd4 < i12) {
            m74776quickSortnroSd4(jArr, iM74772partitionnroSd4, i12);
        }
    }

    @ExperimentalUnsignedTypes
    /* renamed from: quickSort-4UcCI2c, reason: not valid java name */
    private static final void m74777quickSort4UcCI2c(byte[] bArr, int i11, int i12) {
        int iM74773partition4UcCI2c = m74773partition4UcCI2c(bArr, i11, i12);
        int i13 = iM74773partition4UcCI2c - 1;
        if (i11 < i13) {
            m74777quickSort4UcCI2c(bArr, i11, i13);
        }
        if (iM74773partition4UcCI2c < i12) {
            m74777quickSort4UcCI2c(bArr, iM74773partition4UcCI2c, i12);
        }
    }

    @ExperimentalUnsignedTypes
    /* renamed from: quickSort-Aa5vz7o, reason: not valid java name */
    private static final void m74778quickSortAa5vz7o(short[] sArr, int i11, int i12) {
        int iM74774partitionAa5vz7o = m74774partitionAa5vz7o(sArr, i11, i12);
        int i13 = iM74774partitionAa5vz7o - 1;
        if (i11 < i13) {
            m74778quickSortAa5vz7o(sArr, i11, i13);
        }
        if (iM74774partitionAa5vz7o < i12) {
            m74778quickSortAa5vz7o(sArr, iM74774partitionAa5vz7o, i12);
        }
    }

    @ExperimentalUnsignedTypes
    /* renamed from: quickSort-oBK06Vg, reason: not valid java name */
    private static final void m74779quickSortoBK06Vg(int[] iArr, int i11, int i12) {
        int iM74775partitionoBK06Vg = m74775partitionoBK06Vg(iArr, i11, i12);
        int i13 = iM74775partitionoBK06Vg - 1;
        if (i11 < i13) {
            m74779quickSortoBK06Vg(iArr, i11, i13);
        }
        if (iM74775partitionoBK06Vg < i12) {
            m74779quickSortoBK06Vg(iArr, iM74775partitionoBK06Vg, i12);
        }
    }

    @ExperimentalUnsignedTypes
    /* renamed from: sortArray--nroSd4, reason: not valid java name */
    public static final void m74780sortArraynroSd4(@NotNull long[] array, int i11, int i12) {
        Intrinsics.checkNotNullParameter(array, "array");
        m74776quickSortnroSd4(array, i11, i12 - 1);
    }

    @ExperimentalUnsignedTypes
    /* renamed from: sortArray-4UcCI2c, reason: not valid java name */
    public static final void m74781sortArray4UcCI2c(@NotNull byte[] array, int i11, int i12) {
        Intrinsics.checkNotNullParameter(array, "array");
        m74777quickSort4UcCI2c(array, i11, i12 - 1);
    }

    @ExperimentalUnsignedTypes
    /* renamed from: sortArray-Aa5vz7o, reason: not valid java name */
    public static final void m74782sortArrayAa5vz7o(@NotNull short[] array, int i11, int i12) {
        Intrinsics.checkNotNullParameter(array, "array");
        m74778quickSortAa5vz7o(array, i11, i12 - 1);
    }

    @ExperimentalUnsignedTypes
    /* renamed from: sortArray-oBK06Vg, reason: not valid java name */
    public static final void m74783sortArrayoBK06Vg(@NotNull int[] array, int i11, int i12) {
        Intrinsics.checkNotNullParameter(array, "array");
        m74779quickSortoBK06Vg(array, i11, i12 - 1);
    }
}
