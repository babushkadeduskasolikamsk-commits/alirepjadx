package coil.util;

import coil.decode.ExifOrientationPolicy;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: coil.util.o */
/* loaded from: classes3.dex */
public final class C3831o {

    /* renamed from: a */
    public final boolean f13124a;

    /* renamed from: b */
    public final boolean f13125b;

    /* renamed from: c */
    public final boolean f13126c;

    /* renamed from: d */
    public final int f13127d;

    /* renamed from: e */
    public final ExifOrientationPolicy f13128e;

    public C3831o(boolean z11, boolean z12, boolean z13, int i11, ExifOrientationPolicy exifOrientationPolicy) {
        this.f13124a = z11;
        this.f13125b = z12;
        this.f13126c = z13;
        this.f13127d = i11;
        this.f13128e = exifOrientationPolicy;
    }

    /* renamed from: a */
    public final boolean m16563a() {
        return this.f13124a;
    }

    /* renamed from: b */
    public final ExifOrientationPolicy m16564b() {
        return this.f13128e;
    }

    /* renamed from: c */
    public final int m16565c() {
        return this.f13127d;
    }

    /* renamed from: d */
    public final boolean m16566d() {
        return this.f13125b;
    }

    /* renamed from: e */
    public final boolean m16567e() {
        return this.f13126c;
    }

    public /* synthetic */ C3831o(boolean z11, boolean z12, boolean z13, int i11, ExifOrientationPolicy exifOrientationPolicy, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? true : z11, (i12 & 2) != 0 ? true : z12, (i12 & 4) != 0 ? true : z13, (i12 & 8) != 0 ? 4 : i11, (i12 & 16) != 0 ? ExifOrientationPolicy.RESPECT_PERFORMANCE : exifOrientationPolicy);
    }
}
