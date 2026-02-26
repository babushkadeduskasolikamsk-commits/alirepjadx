package com.aliexpress.aer.login.data.repositories;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.data.repositories.c0 */
/* loaded from: classes4.dex */
public final class C5674c0 {

    /* renamed from: a */
    public final String f19372a;

    /* renamed from: b */
    public final String f19373b;

    /* renamed from: c */
    public final String f19374c;

    /* renamed from: d */
    public final String f19375d;

    /* renamed from: e */
    public final String f19376e;

    /* renamed from: f */
    public final String f19377f;

    /* renamed from: g */
    public final String f19378g;

    /* renamed from: h */
    public final String f19379h;

    /* renamed from: i */
    public final String f19380i;

    /* renamed from: j */
    public final String f19381j;

    /* renamed from: k */
    public final String f19382k;

    /* renamed from: l */
    public final String f19383l;

    /* renamed from: m */
    public final String f19384m;

    /* renamed from: n */
    public final String f19385n;

    /* renamed from: o */
    public final String f19386o;

    /* renamed from: p */
    public final String f19387p;

    public C5674c0(String title, String subtitle, String placeholder, String ctaButton, String snsTitle, String secondaryButton, String helpButton, String termsAgreement, String termsAgreementDetail, String forgotPassword, String snsHint, String changeAccount, String createAccount, String emptyInputError, String invalidCredentialsError, String iconUrl) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(ctaButton, "ctaButton");
        Intrinsics.checkNotNullParameter(snsTitle, "snsTitle");
        Intrinsics.checkNotNullParameter(secondaryButton, "secondaryButton");
        Intrinsics.checkNotNullParameter(helpButton, "helpButton");
        Intrinsics.checkNotNullParameter(termsAgreement, "termsAgreement");
        Intrinsics.checkNotNullParameter(termsAgreementDetail, "termsAgreementDetail");
        Intrinsics.checkNotNullParameter(forgotPassword, "forgotPassword");
        Intrinsics.checkNotNullParameter(snsHint, "snsHint");
        Intrinsics.checkNotNullParameter(changeAccount, "changeAccount");
        Intrinsics.checkNotNullParameter(createAccount, "createAccount");
        Intrinsics.checkNotNullParameter(emptyInputError, "emptyInputError");
        Intrinsics.checkNotNullParameter(invalidCredentialsError, "invalidCredentialsError");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        this.f19372a = title;
        this.f19373b = subtitle;
        this.f19374c = placeholder;
        this.f19375d = ctaButton;
        this.f19376e = snsTitle;
        this.f19377f = secondaryButton;
        this.f19378g = helpButton;
        this.f19379h = termsAgreement;
        this.f19380i = termsAgreementDetail;
        this.f19381j = forgotPassword;
        this.f19382k = snsHint;
        this.f19383l = changeAccount;
        this.f19384m = createAccount;
        this.f19385n = emptyInputError;
        this.f19386o = invalidCredentialsError;
        this.f19387p = iconUrl;
    }

    /* renamed from: a */
    public final String m22890a() {
        return this.f19383l;
    }

    /* renamed from: b */
    public final String m22891b() {
        return this.f19384m;
    }

    /* renamed from: c */
    public final String m22892c() {
        return this.f19375d;
    }

    /* renamed from: d */
    public final String m22893d() {
        return this.f19385n;
    }

    /* renamed from: e */
    public final String m22894e() {
        return this.f19381j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5674c0)) {
            return false;
        }
        C5674c0 c5674c0 = (C5674c0) obj;
        return Intrinsics.areEqual(this.f19372a, c5674c0.f19372a) && Intrinsics.areEqual(this.f19373b, c5674c0.f19373b) && Intrinsics.areEqual(this.f19374c, c5674c0.f19374c) && Intrinsics.areEqual(this.f19375d, c5674c0.f19375d) && Intrinsics.areEqual(this.f19376e, c5674c0.f19376e) && Intrinsics.areEqual(this.f19377f, c5674c0.f19377f) && Intrinsics.areEqual(this.f19378g, c5674c0.f19378g) && Intrinsics.areEqual(this.f19379h, c5674c0.f19379h) && Intrinsics.areEqual(this.f19380i, c5674c0.f19380i) && Intrinsics.areEqual(this.f19381j, c5674c0.f19381j) && Intrinsics.areEqual(this.f19382k, c5674c0.f19382k) && Intrinsics.areEqual(this.f19383l, c5674c0.f19383l) && Intrinsics.areEqual(this.f19384m, c5674c0.f19384m) && Intrinsics.areEqual(this.f19385n, c5674c0.f19385n) && Intrinsics.areEqual(this.f19386o, c5674c0.f19386o) && Intrinsics.areEqual(this.f19387p, c5674c0.f19387p);
    }

    /* renamed from: f */
    public final String m22895f() {
        return this.f19378g;
    }

    /* renamed from: g */
    public final String m22896g() {
        return this.f19386o;
    }

    /* renamed from: h */
    public final String m22897h() {
        return this.f19374c;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((this.f19372a.hashCode() * 31) + this.f19373b.hashCode()) * 31) + this.f19374c.hashCode()) * 31) + this.f19375d.hashCode()) * 31) + this.f19376e.hashCode()) * 31) + this.f19377f.hashCode()) * 31) + this.f19378g.hashCode()) * 31) + this.f19379h.hashCode()) * 31) + this.f19380i.hashCode()) * 31) + this.f19381j.hashCode()) * 31) + this.f19382k.hashCode()) * 31) + this.f19383l.hashCode()) * 31) + this.f19384m.hashCode()) * 31) + this.f19385n.hashCode()) * 31) + this.f19386o.hashCode()) * 31) + this.f19387p.hashCode();
    }

    /* renamed from: i */
    public final String m22898i() {
        return this.f19377f;
    }

    /* renamed from: j */
    public final String m22899j() {
        return this.f19382k;
    }

    /* renamed from: k */
    public final String m22900k() {
        return this.f19376e;
    }

    /* renamed from: l */
    public final String m22901l() {
        return this.f19373b;
    }

    /* renamed from: m */
    public final String m22902m() {
        return this.f19379h;
    }

    /* renamed from: n */
    public final String m22903n() {
        return this.f19380i;
    }

    /* renamed from: o */
    public final String m22904o() {
        return this.f19372a;
    }

    public String toString() {
        return "LoginLayout(title=" + this.f19372a + ", subtitle=" + this.f19373b + ", placeholder=" + this.f19374c + ", ctaButton=" + this.f19375d + ", snsTitle=" + this.f19376e + ", secondaryButton=" + this.f19377f + ", helpButton=" + this.f19378g + ", termsAgreement=" + this.f19379h + ", termsAgreementDetail=" + this.f19380i + ", forgotPassword=" + this.f19381j + ", snsHint=" + this.f19382k + ", changeAccount=" + this.f19383l + ", createAccount=" + this.f19384m + ", emptyInputError=" + this.f19385n + ", invalidCredentialsError=" + this.f19386o + ", iconUrl=" + this.f19387p + ")";
    }

    public /* synthetic */ C5674c0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? "" : str4, (i11 & 16) != 0 ? "" : str5, (i11 & 32) != 0 ? "" : str6, (i11 & 64) != 0 ? "" : str7, (i11 & 128) != 0 ? "" : str8, (i11 & 256) != 0 ? "" : str9, (i11 & 512) != 0 ? "" : str10, (i11 & 1024) != 0 ? "" : str11, (i11 & 2048) != 0 ? "" : str12, (i11 & 4096) != 0 ? "" : str13, (i11 & 8192) != 0 ? "" : str14, (i11 & 16384) != 0 ? "" : str15, (i11 & 32768) != 0 ? "" : str16);
    }
}
