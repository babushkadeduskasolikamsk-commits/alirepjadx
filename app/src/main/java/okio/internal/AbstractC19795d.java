package okio.internal;

import kotlin.jvm.internal.Intrinsics;
import okio.SegmentedByteString;

/* renamed from: okio.internal.d */
/* loaded from: classes6.dex */
public abstract class AbstractC19795d {
    /* renamed from: a */
    public static final int m63943a(int[] iArr, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int i14 = i13 - 1;
        while (i12 <= i14) {
            int i15 = (i12 + i14) >>> 1;
            int i16 = iArr[i15];
            if (i16 < i11) {
                i12 = i15 + 1;
            } else {
                if (i16 <= i11) {
                    return i15;
                }
                i14 = i15 - 1;
            }
        }
        return (-i12) - 1;
    }

    /* renamed from: b */
    public static final int m63944b(SegmentedByteString segmentedByteString, int i11) {
        Intrinsics.checkNotNullParameter(segmentedByteString, "<this>");
        int iM63943a = m63943a(segmentedByteString.getDirectory(), i11 + 1, 0, segmentedByteString.getSegments().length);
        return iM63943a >= 0 ? iM63943a : ~iM63943a;
    }
}
