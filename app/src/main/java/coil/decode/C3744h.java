package coil.decode;

import coil.size.Scale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ranges.RangesKt;

/* renamed from: coil.decode.h */
/* loaded from: classes3.dex */
public final class C3744h {

    /* renamed from: a */
    public static final C3744h f12763a = new C3744h();

    /* renamed from: coil.decode.h$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f12764a;

        static {
            int[] iArr = new int[Scale.values().length];
            iArr[Scale.FILL.ordinal()] = 1;
            iArr[Scale.FIT.ordinal()] = 2;
            f12764a = iArr;
        }
    }

    /* renamed from: a */
    public static final int m16152a(int i11, int i12, int i13, int i14, Scale scale) {
        int iMin;
        int iHighestOneBit = Integer.highestOneBit(i11 / i13);
        int iHighestOneBit2 = Integer.highestOneBit(i12 / i14);
        int i15 = a.f12764a[scale.ordinal()];
        if (i15 == 1) {
            iMin = Math.min(iHighestOneBit, iHighestOneBit2);
        } else {
            if (i15 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iMin = Math.max(iHighestOneBit, iHighestOneBit2);
        }
        return RangesKt.coerceAtLeast(iMin, 1);
    }

    /* renamed from: b */
    public static final double m16153b(double d11, double d12, double d13, double d14, Scale scale) {
        double d15 = d13 / d11;
        double d16 = d14 / d12;
        int i11 = a.f12764a[scale.ordinal()];
        if (i11 == 1) {
            return Math.max(d15, d16);
        }
        if (i11 == 2) {
            return Math.min(d15, d16);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: c */
    public static final double m16154c(int i11, int i12, int i13, int i14, Scale scale) {
        double d11 = i13 / i11;
        double d12 = i14 / i12;
        int i15 = a.f12764a[scale.ordinal()];
        if (i15 == 1) {
            return Math.max(d11, d12);
        }
        if (i15 == 2) {
            return Math.min(d11, d12);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: d */
    public static final float m16155d(float f11, float f12, float f13, float f14, Scale scale) {
        float f15 = f13 / f11;
        float f16 = f14 / f12;
        int i11 = a.f12764a[scale.ordinal()];
        if (i11 == 1) {
            return Math.max(f15, f16);
        }
        if (i11 == 2) {
            return Math.min(f15, f16);
        }
        throw new NoWhenBranchMatchedException();
    }
}
