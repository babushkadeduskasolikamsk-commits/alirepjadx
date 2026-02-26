package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;

/* renamed from: io.appmetrica.analytics.impl.li */
/* loaded from: classes6.dex */
public final class C16411li {

    /* renamed from: a */
    public final Revenue f48103a;

    /* renamed from: b */
    public final C16240em f48104b;

    /* renamed from: c */
    public final C16440mm f48105c;

    /* renamed from: d */
    public final C16440mm f48106d;

    /* renamed from: e */
    public final C16408lf f48107e;

    public C16411li(Revenue revenue, C16408lf c16408lf) {
        this.f48107e = c16408lf;
        this.f48103a = revenue;
        this.f48104b = new C16240em(30720, "revenue payload", c16408lf);
        this.f48105c = new C16440mm(new C16240em(184320, "receipt data", c16408lf), "<truncated data was not sent, exceeded the limit of 180kb>");
        this.f48106d = new C16440mm(new C16290gm(1000, "receipt signature", c16408lf), "<truncated data was not sent, exceeded the limit of 180kb>");
    }
}
