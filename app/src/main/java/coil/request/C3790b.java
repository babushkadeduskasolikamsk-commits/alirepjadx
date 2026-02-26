package coil.request;

import android.graphics.Bitmap;
import androidx.view.Lifecycle;
import coil.size.InterfaceC3814h;
import coil.size.Precision;
import coil.size.Scale;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18385i0;
import p425n6.InterfaceC19392b;

/* renamed from: coil.request.b */
/* loaded from: classes3.dex */
public final class C3790b {

    /* renamed from: a */
    public final Lifecycle f12951a;

    /* renamed from: b */
    public final InterfaceC3814h f12952b;

    /* renamed from: c */
    public final Scale f12953c;

    /* renamed from: d */
    public final AbstractC18385i0 f12954d;

    /* renamed from: e */
    public final AbstractC18385i0 f12955e;

    /* renamed from: f */
    public final AbstractC18385i0 f12956f;

    /* renamed from: g */
    public final AbstractC18385i0 f12957g;

    /* renamed from: h */
    public final InterfaceC19392b.a f12958h;

    /* renamed from: i */
    public final Precision f12959i;

    /* renamed from: j */
    public final Bitmap.Config f12960j;

    /* renamed from: k */
    public final Boolean f12961k;

    /* renamed from: l */
    public final Boolean f12962l;

    /* renamed from: m */
    public final CachePolicy f12963m;

    /* renamed from: n */
    public final CachePolicy f12964n;

    /* renamed from: o */
    public final CachePolicy f12965o;

    public C3790b(Lifecycle lifecycle, InterfaceC3814h interfaceC3814h, Scale scale, AbstractC18385i0 abstractC18385i0, AbstractC18385i0 abstractC18385i02, AbstractC18385i0 abstractC18385i03, AbstractC18385i0 abstractC18385i04, InterfaceC19392b.a aVar, Precision precision, Bitmap.Config config, Boolean bool, Boolean bool2, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3) {
        this.f12951a = lifecycle;
        this.f12952b = interfaceC3814h;
        this.f12953c = scale;
        this.f12954d = abstractC18385i0;
        this.f12955e = abstractC18385i02;
        this.f12956f = abstractC18385i03;
        this.f12957g = abstractC18385i04;
        this.f12958h = aVar;
        this.f12959i = precision;
        this.f12960j = config;
        this.f12961k = bool;
        this.f12962l = bool2;
        this.f12963m = cachePolicy;
        this.f12964n = cachePolicy2;
        this.f12965o = cachePolicy3;
    }

    /* renamed from: a */
    public final Boolean m16368a() {
        return this.f12961k;
    }

    /* renamed from: b */
    public final Boolean m16369b() {
        return this.f12962l;
    }

    /* renamed from: c */
    public final Bitmap.Config m16370c() {
        return this.f12960j;
    }

    /* renamed from: d */
    public final AbstractC18385i0 m16371d() {
        return this.f12956f;
    }

    /* renamed from: e */
    public final CachePolicy m16372e() {
        return this.f12964n;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3790b)) {
            return false;
        }
        C3790b c3790b = (C3790b) obj;
        return Intrinsics.areEqual(this.f12951a, c3790b.f12951a) && Intrinsics.areEqual(this.f12952b, c3790b.f12952b) && this.f12953c == c3790b.f12953c && Intrinsics.areEqual(this.f12954d, c3790b.f12954d) && Intrinsics.areEqual(this.f12955e, c3790b.f12955e) && Intrinsics.areEqual(this.f12956f, c3790b.f12956f) && Intrinsics.areEqual(this.f12957g, c3790b.f12957g) && Intrinsics.areEqual(this.f12958h, c3790b.f12958h) && this.f12959i == c3790b.f12959i && this.f12960j == c3790b.f12960j && Intrinsics.areEqual(this.f12961k, c3790b.f12961k) && Intrinsics.areEqual(this.f12962l, c3790b.f12962l) && this.f12963m == c3790b.f12963m && this.f12964n == c3790b.f12964n && this.f12965o == c3790b.f12965o;
    }

    /* renamed from: f */
    public final AbstractC18385i0 m16373f() {
        return this.f12955e;
    }

    /* renamed from: g */
    public final AbstractC18385i0 m16374g() {
        return this.f12954d;
    }

    /* renamed from: h */
    public final Lifecycle m16375h() {
        return this.f12951a;
    }

    public int hashCode() {
        Lifecycle lifecycle = this.f12951a;
        int iHashCode = (lifecycle != null ? lifecycle.hashCode() : 0) * 31;
        InterfaceC3814h interfaceC3814h = this.f12952b;
        int iHashCode2 = (iHashCode + (interfaceC3814h != null ? interfaceC3814h.hashCode() : 0)) * 31;
        Scale scale = this.f12953c;
        int iHashCode3 = (iHashCode2 + (scale != null ? scale.hashCode() : 0)) * 31;
        AbstractC18385i0 abstractC18385i0 = this.f12954d;
        int iHashCode4 = (iHashCode3 + (abstractC18385i0 != null ? abstractC18385i0.hashCode() : 0)) * 31;
        AbstractC18385i0 abstractC18385i02 = this.f12955e;
        int iHashCode5 = (iHashCode4 + (abstractC18385i02 != null ? abstractC18385i02.hashCode() : 0)) * 31;
        AbstractC18385i0 abstractC18385i03 = this.f12956f;
        int iHashCode6 = (iHashCode5 + (abstractC18385i03 != null ? abstractC18385i03.hashCode() : 0)) * 31;
        AbstractC18385i0 abstractC18385i04 = this.f12957g;
        int iHashCode7 = (iHashCode6 + (abstractC18385i04 != null ? abstractC18385i04.hashCode() : 0)) * 31;
        InterfaceC19392b.a aVar = this.f12958h;
        int iHashCode8 = (iHashCode7 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        Precision precision = this.f12959i;
        int iHashCode9 = (iHashCode8 + (precision != null ? precision.hashCode() : 0)) * 31;
        Bitmap.Config config = this.f12960j;
        int iHashCode10 = (iHashCode9 + (config != null ? config.hashCode() : 0)) * 31;
        Boolean bool = this.f12961k;
        int iHashCode11 = (iHashCode10 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.f12962l;
        int iHashCode12 = (iHashCode11 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        CachePolicy cachePolicy = this.f12963m;
        int iHashCode13 = (iHashCode12 + (cachePolicy != null ? cachePolicy.hashCode() : 0)) * 31;
        CachePolicy cachePolicy2 = this.f12964n;
        int iHashCode14 = (iHashCode13 + (cachePolicy2 != null ? cachePolicy2.hashCode() : 0)) * 31;
        CachePolicy cachePolicy3 = this.f12965o;
        return iHashCode14 + (cachePolicy3 != null ? cachePolicy3.hashCode() : 0);
    }

    /* renamed from: i */
    public final CachePolicy m16376i() {
        return this.f12963m;
    }

    /* renamed from: j */
    public final CachePolicy m16377j() {
        return this.f12965o;
    }

    /* renamed from: k */
    public final Precision m16378k() {
        return this.f12959i;
    }

    /* renamed from: l */
    public final Scale m16379l() {
        return this.f12953c;
    }

    /* renamed from: m */
    public final InterfaceC3814h m16380m() {
        return this.f12952b;
    }

    /* renamed from: n */
    public final AbstractC18385i0 m16381n() {
        return this.f12957g;
    }

    /* renamed from: o */
    public final InterfaceC19392b.a m16382o() {
        return this.f12958h;
    }
}
