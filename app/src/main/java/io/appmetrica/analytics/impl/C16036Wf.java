package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceReferrer;

/* renamed from: io.appmetrica.analytics.impl.Wf */
/* loaded from: classes6.dex */
public final class C16036Wf {

    /* renamed from: a */
    public final String f47025a;

    /* renamed from: b */
    public final String f47026b;

    /* renamed from: c */
    public final C16761zi f47027c;

    public C16036Wf(ECommerceReferrer eCommerceReferrer) {
        this(eCommerceReferrer.getType(), eCommerceReferrer.getIdentifier(), eCommerceReferrer.getScreen() == null ? null : new C16761zi(eCommerceReferrer.getScreen()));
    }

    public final String toString() {
        return "ReferrerWrapper{type='" + this.f47025a + "', identifier='" + this.f47026b + "', screen=" + this.f47027c + '}';
    }

    public C16036Wf(String str, String str2, C16761zi c16761zi) {
        this.f47025a = str;
        this.f47026b = str2;
        this.f47027c = c16761zi;
    }
}
