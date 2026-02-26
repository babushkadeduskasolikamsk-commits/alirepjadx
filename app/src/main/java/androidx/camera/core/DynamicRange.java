package androidx.camera.core;

import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public final class DynamicRange {

    /* renamed from: c */
    public static final DynamicRange f3304c = new DynamicRange(0, 0);

    /* renamed from: d */
    public static final DynamicRange f3305d = new DynamicRange(1, 8);

    /* renamed from: e */
    public static final DynamicRange f3306e = new DynamicRange(2, 10);

    /* renamed from: f */
    public static final DynamicRange f3307f = new DynamicRange(3, 10);

    /* renamed from: g */
    public static final DynamicRange f3308g = new DynamicRange(4, 10);

    /* renamed from: h */
    public static final DynamicRange f3309h = new DynamicRange(5, 10);

    /* renamed from: i */
    public static final DynamicRange f3310i = new DynamicRange(6, 10);

    /* renamed from: j */
    public static final DynamicRange f3311j = new DynamicRange(6, 8);

    /* renamed from: a */
    public final int f3312a;

    /* renamed from: b */
    public final int f3313b;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface BitDepth {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface DynamicRangeEncoding {
    }

    public DynamicRange(int i11, int i12) {
        this.f3312a = i11;
        this.f3313b = i12;
    }

    /* renamed from: c */
    public static String m3519c(int i11) {
        switch (i11) {
            case 0:
                return "UNSPECIFIED";
            case 1:
                return "SDR";
            case 2:
                return "HDR_UNSPECIFIED";
            case 3:
                return "HLG";
            case 4:
                return "HDR10";
            case 5:
                return "HDR10_PLUS";
            case 6:
                return "DOLBY_VISION";
            default:
                return "<Unknown>";
        }
    }

    /* renamed from: a */
    public int m3520a() {
        return this.f3313b;
    }

    /* renamed from: b */
    public int m3521b() {
        return this.f3312a;
    }

    /* renamed from: d */
    public boolean m3522d() {
        return m3523e() && m3521b() != 1 && m3520a() == 10;
    }

    /* renamed from: e */
    public boolean m3523e() {
        return (m3521b() == 0 || m3521b() == 2 || m3520a() == 0) ? false : true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof DynamicRange) {
            DynamicRange dynamicRange = (DynamicRange) obj;
            if (this.f3312a == dynamicRange.m3521b() && this.f3313b == dynamicRange.m3520a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f3312a ^ 1000003) * 1000003) ^ this.f3313b;
    }

    public String toString() {
        return "DynamicRange@" + Integer.toHexString(System.identityHashCode(this)) + "{encoding=" + m3519c(this.f3312a) + ", bitDepth=" + this.f3313b + "}";
    }
}
