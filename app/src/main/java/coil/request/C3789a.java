package coil.request;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.paging.AbstractC2394o;
import coil.size.Precision;
import coil.util.AbstractC3826j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.C18527z0;
import p425n6.InterfaceC19392b;

/* renamed from: coil.request.a */
/* loaded from: classes3.dex */
public final class C3789a {

    /* renamed from: a */
    public final AbstractC18385i0 f12936a;

    /* renamed from: b */
    public final AbstractC18385i0 f12937b;

    /* renamed from: c */
    public final AbstractC18385i0 f12938c;

    /* renamed from: d */
    public final AbstractC18385i0 f12939d;

    /* renamed from: e */
    public final InterfaceC19392b.a f12940e;

    /* renamed from: f */
    public final Precision f12941f;

    /* renamed from: g */
    public final Bitmap.Config f12942g;

    /* renamed from: h */
    public final boolean f12943h;

    /* renamed from: i */
    public final boolean f12944i;

    /* renamed from: j */
    public final Drawable f12945j;

    /* renamed from: k */
    public final Drawable f12946k;

    /* renamed from: l */
    public final Drawable f12947l;

    /* renamed from: m */
    public final CachePolicy f12948m;

    /* renamed from: n */
    public final CachePolicy f12949n;

    /* renamed from: o */
    public final CachePolicy f12950o;

    public C3789a(AbstractC18385i0 abstractC18385i0, AbstractC18385i0 abstractC18385i02, AbstractC18385i0 abstractC18385i03, AbstractC18385i0 abstractC18385i04, InterfaceC19392b.a aVar, Precision precision, Bitmap.Config config, boolean z11, boolean z12, Drawable drawable, Drawable drawable2, Drawable drawable3, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3) {
        this.f12936a = abstractC18385i0;
        this.f12937b = abstractC18385i02;
        this.f12938c = abstractC18385i03;
        this.f12939d = abstractC18385i04;
        this.f12940e = aVar;
        this.f12941f = precision;
        this.f12942g = config;
        this.f12943h = z11;
        this.f12944i = z12;
        this.f12945j = drawable;
        this.f12946k = drawable2;
        this.f12947l = drawable3;
        this.f12948m = cachePolicy;
        this.f12949n = cachePolicy2;
        this.f12950o = cachePolicy3;
    }

    /* renamed from: a */
    public final boolean m16353a() {
        return this.f12943h;
    }

    /* renamed from: b */
    public final boolean m16354b() {
        return this.f12944i;
    }

    /* renamed from: c */
    public final Bitmap.Config m16355c() {
        return this.f12942g;
    }

    /* renamed from: d */
    public final AbstractC18385i0 m16356d() {
        return this.f12938c;
    }

    /* renamed from: e */
    public final CachePolicy m16357e() {
        return this.f12949n;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3789a)) {
            return false;
        }
        C3789a c3789a = (C3789a) obj;
        return Intrinsics.areEqual(this.f12936a, c3789a.f12936a) && Intrinsics.areEqual(this.f12937b, c3789a.f12937b) && Intrinsics.areEqual(this.f12938c, c3789a.f12938c) && Intrinsics.areEqual(this.f12939d, c3789a.f12939d) && Intrinsics.areEqual(this.f12940e, c3789a.f12940e) && this.f12941f == c3789a.f12941f && this.f12942g == c3789a.f12942g && this.f12943h == c3789a.f12943h && this.f12944i == c3789a.f12944i && Intrinsics.areEqual(this.f12945j, c3789a.f12945j) && Intrinsics.areEqual(this.f12946k, c3789a.f12946k) && Intrinsics.areEqual(this.f12947l, c3789a.f12947l) && this.f12948m == c3789a.f12948m && this.f12949n == c3789a.f12949n && this.f12950o == c3789a.f12950o;
    }

    /* renamed from: f */
    public final Drawable m16358f() {
        return this.f12946k;
    }

    /* renamed from: g */
    public final Drawable m16359g() {
        return this.f12947l;
    }

    /* renamed from: h */
    public final AbstractC18385i0 m16360h() {
        return this.f12937b;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.f12936a.hashCode() * 31) + this.f12937b.hashCode()) * 31) + this.f12938c.hashCode()) * 31) + this.f12939d.hashCode()) * 31) + this.f12940e.hashCode()) * 31) + this.f12941f.hashCode()) * 31) + this.f12942g.hashCode()) * 31) + AbstractC2394o.m11299a(this.f12943h)) * 31) + AbstractC2394o.m11299a(this.f12944i)) * 31;
        Drawable drawable = this.f12945j;
        int iHashCode2 = (iHashCode + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Drawable drawable2 = this.f12946k;
        int iHashCode3 = (iHashCode2 + (drawable2 != null ? drawable2.hashCode() : 0)) * 31;
        Drawable drawable3 = this.f12947l;
        return ((((((iHashCode3 + (drawable3 != null ? drawable3.hashCode() : 0)) * 31) + this.f12948m.hashCode()) * 31) + this.f12949n.hashCode()) * 31) + this.f12950o.hashCode();
    }

    /* renamed from: i */
    public final AbstractC18385i0 m16361i() {
        return this.f12936a;
    }

    /* renamed from: j */
    public final CachePolicy m16362j() {
        return this.f12948m;
    }

    /* renamed from: k */
    public final CachePolicy m16363k() {
        return this.f12950o;
    }

    /* renamed from: l */
    public final Drawable m16364l() {
        return this.f12945j;
    }

    /* renamed from: m */
    public final Precision m16365m() {
        return this.f12941f;
    }

    /* renamed from: n */
    public final AbstractC18385i0 m16366n() {
        return this.f12939d;
    }

    /* renamed from: o */
    public final InterfaceC19392b.a m16367o() {
        return this.f12940e;
    }

    public /* synthetic */ C3789a(AbstractC18385i0 abstractC18385i0, AbstractC18385i0 abstractC18385i02, AbstractC18385i0 abstractC18385i03, AbstractC18385i0 abstractC18385i04, InterfaceC19392b.a aVar, Precision precision, Bitmap.Config config, boolean z11, boolean z12, Drawable drawable, Drawable drawable2, Drawable drawable3, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? C18527z0.m59438c().mo57683w0() : abstractC18385i0, (i11 & 2) != 0 ? C18527z0.m59437b() : abstractC18385i02, (i11 & 4) != 0 ? C18527z0.m59437b() : abstractC18385i03, (i11 & 8) != 0 ? C18527z0.m59437b() : abstractC18385i04, (i11 & 16) != 0 ? InterfaceC19392b.a.f56894b : aVar, (i11 & 32) != 0 ? Precision.AUTOMATIC : precision, (i11 & 64) != 0 ? AbstractC3826j.m16534e() : config, (i11 & 128) != 0 ? true : z11, (i11 & 256) != 0 ? false : z12, (i11 & 512) != 0 ? null : drawable, (i11 & 1024) != 0 ? null : drawable2, (i11 & 2048) == 0 ? drawable3 : null, (i11 & 4096) != 0 ? CachePolicy.ENABLED : cachePolicy, (i11 & 8192) != 0 ? CachePolicy.ENABLED : cachePolicy2, (i11 & 16384) != 0 ? CachePolicy.ENABLED : cachePolicy3);
    }
}
