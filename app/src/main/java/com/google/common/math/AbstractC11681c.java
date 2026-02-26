package com.google.common.math;

import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.google.common.primitives.Ints;
import java.math.RoundingMode;
import kotlin.time.DurationKt;
import kotlin.time.InstantKt;

/* renamed from: com.google.common.math.c */
/* loaded from: classes5.dex */
public abstract class AbstractC11681c {

    /* renamed from: a */
    public static final byte[] f35629a = {9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0};

    /* renamed from: b */
    public static final int[] f35630b = {1, 10, 100, 1000, 10000, SnsAuthErrorInfo.Huawei.GET_AUTH_FAILED, DurationKt.NANOS_IN_MILLIS, 10000000, 100000000, InstantKt.NANOS_PER_SECOND};

    /* renamed from: c */
    public static final int[] f35631c = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, Integer.MAX_VALUE};

    /* renamed from: d */
    public static final int[] f35632d = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600};

    /* renamed from: e */
    public static int[] f35633e = {Integer.MAX_VALUE, Integer.MAX_VALUE, 65536, 2345, 477, 193, 110, 75, 58, 49, 43, 39, 37, 35, 34, 34, 33};

    /* renamed from: com.google.common.math.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f35634a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f35634a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35634a[RoundingMode.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f35634a[RoundingMode.FLOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f35634a[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f35634a[RoundingMode.CEILING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f35634a[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f35634a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f35634a[RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* renamed from: a */
    public static int m41622a(int i11, int i12) {
        long j11 = i11 + i12;
        int i13 = (int) j11;
        AbstractC11683e.m41634b(j11 == ((long) i13), "checkedAdd", i11, i12);
        return i13;
    }

    /* renamed from: b */
    public static int m41623b(int i11, int i12) {
        long j11 = i11 * i12;
        int i13 = (int) j11;
        AbstractC11683e.m41634b(j11 == ((long) i13), "checkedMultiply", i11, i12);
        return i13;
    }

    /* renamed from: c */
    public static boolean m41624c(int i11) {
        return (i11 > 0) & ((i11 & (i11 + (-1))) == 0);
    }

    /* renamed from: d */
    public static int m41625d(int i11, int i12) {
        return (~(~(i11 - i12))) >>> 31;
    }

    /* renamed from: e */
    public static int m41626e(int i11, RoundingMode roundingMode) {
        AbstractC11683e.m41635c("x", i11);
        switch (a.f35634a[roundingMode.ordinal()]) {
            case 1:
                AbstractC11683e.m41636d(m41624c(i11));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i11 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i11);
                return (31 - iNumberOfLeadingZeros) + m41625d((-1257966797) >>> iNumberOfLeadingZeros, i11);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i11);
    }

    /* renamed from: f */
    public static int m41627f(int i11, int i12) {
        return Ints.m41727k(i11 + i12);
    }
}
