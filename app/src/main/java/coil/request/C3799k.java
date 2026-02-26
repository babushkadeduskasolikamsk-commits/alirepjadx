package coil.request;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.os.Build;
import androidx.paging.AbstractC2394o;
import coil.size.C3813g;
import coil.size.Scale;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19729s;

/* renamed from: coil.request.k */
/* loaded from: classes3.dex */
public final class C3799k {

    /* renamed from: a */
    public final Context f13053a;

    /* renamed from: b */
    public final Bitmap.Config f13054b;

    /* renamed from: c */
    public final ColorSpace f13055c;

    /* renamed from: d */
    public final C3813g f13056d;

    /* renamed from: e */
    public final Scale f13057e;

    /* renamed from: f */
    public final boolean f13058f;

    /* renamed from: g */
    public final boolean f13059g;

    /* renamed from: h */
    public final boolean f13060h;

    /* renamed from: i */
    public final String f13061i;

    /* renamed from: j */
    public final C19729s f13062j;

    /* renamed from: k */
    public final C3804p f13063k;

    /* renamed from: l */
    public final C3800l f13064l;

    /* renamed from: m */
    public final CachePolicy f13065m;

    /* renamed from: n */
    public final CachePolicy f13066n;

    /* renamed from: o */
    public final CachePolicy f13067o;

    public C3799k(Context context, Bitmap.Config config, ColorSpace colorSpace, C3813g c3813g, Scale scale, boolean z11, boolean z12, boolean z13, String str, C19729s c19729s, C3804p c3804p, C3800l c3800l, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3) {
        this.f13053a = context;
        this.f13054b = config;
        this.f13055c = colorSpace;
        this.f13056d = c3813g;
        this.f13057e = scale;
        this.f13058f = z11;
        this.f13059g = z12;
        this.f13060h = z13;
        this.f13061i = str;
        this.f13062j = c19729s;
        this.f13063k = c3804p;
        this.f13064l = c3800l;
        this.f13065m = cachePolicy;
        this.f13066n = cachePolicy2;
        this.f13067o = cachePolicy3;
    }

    /* renamed from: a */
    public final C3799k m16444a(Context context, Bitmap.Config config, ColorSpace colorSpace, C3813g c3813g, Scale scale, boolean z11, boolean z12, boolean z13, String str, C19729s c19729s, C3804p c3804p, C3800l c3800l, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3) {
        return new C3799k(context, config, colorSpace, c3813g, scale, z11, z12, z13, str, c19729s, c3804p, c3800l, cachePolicy, cachePolicy2, cachePolicy3);
    }

    /* renamed from: c */
    public final boolean m16445c() {
        return this.f13058f;
    }

    /* renamed from: d */
    public final boolean m16446d() {
        return this.f13059g;
    }

    /* renamed from: e */
    public final ColorSpace m16447e() {
        return this.f13055c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3799k)) {
            return false;
        }
        C3799k c3799k = (C3799k) obj;
        if (Intrinsics.areEqual(this.f13053a, c3799k.f13053a) && this.f13054b == c3799k.f13054b) {
            return (Build.VERSION.SDK_INT < 26 || Intrinsics.areEqual(this.f13055c, c3799k.f13055c)) && Intrinsics.areEqual(this.f13056d, c3799k.f13056d) && this.f13057e == c3799k.f13057e && this.f13058f == c3799k.f13058f && this.f13059g == c3799k.f13059g && this.f13060h == c3799k.f13060h && Intrinsics.areEqual(this.f13061i, c3799k.f13061i) && Intrinsics.areEqual(this.f13062j, c3799k.f13062j) && Intrinsics.areEqual(this.f13063k, c3799k.f13063k) && Intrinsics.areEqual(this.f13064l, c3799k.f13064l) && this.f13065m == c3799k.f13065m && this.f13066n == c3799k.f13066n && this.f13067o == c3799k.f13067o;
        }
        return false;
    }

    /* renamed from: f */
    public final Bitmap.Config m16448f() {
        return this.f13054b;
    }

    /* renamed from: g */
    public final Context m16449g() {
        return this.f13053a;
    }

    /* renamed from: h */
    public final String m16450h() {
        return this.f13061i;
    }

    public int hashCode() {
        int iHashCode = ((this.f13053a.hashCode() * 31) + this.f13054b.hashCode()) * 31;
        ColorSpace colorSpace = this.f13055c;
        int iHashCode2 = (((((((((((iHashCode + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31) + this.f13056d.hashCode()) * 31) + this.f13057e.hashCode()) * 31) + AbstractC2394o.m11299a(this.f13058f)) * 31) + AbstractC2394o.m11299a(this.f13059g)) * 31) + AbstractC2394o.m11299a(this.f13060h)) * 31;
        String str = this.f13061i;
        return ((((((((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.f13062j.hashCode()) * 31) + this.f13063k.hashCode()) * 31) + this.f13064l.hashCode()) * 31) + this.f13065m.hashCode()) * 31) + this.f13066n.hashCode()) * 31) + this.f13067o.hashCode();
    }

    /* renamed from: i */
    public final CachePolicy m16451i() {
        return this.f13066n;
    }

    /* renamed from: j */
    public final C19729s m16452j() {
        return this.f13062j;
    }

    /* renamed from: k */
    public final CachePolicy m16453k() {
        return this.f13067o;
    }

    /* renamed from: l */
    public final C3800l m16454l() {
        return this.f13064l;
    }

    /* renamed from: m */
    public final boolean m16455m() {
        return this.f13060h;
    }

    /* renamed from: n */
    public final Scale m16456n() {
        return this.f13057e;
    }

    /* renamed from: o */
    public final C3813g m16457o() {
        return this.f13056d;
    }

    /* renamed from: p */
    public final C3804p m16458p() {
        return this.f13063k;
    }
}
