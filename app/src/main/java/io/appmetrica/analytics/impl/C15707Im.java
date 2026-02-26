package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.Im */
/* loaded from: classes6.dex */
public class C15707Im implements InterfaceC16211di {

    /* renamed from: a */
    public final int f46298a;

    /* renamed from: b */
    public final int f46299b;

    /* renamed from: c */
    public int f46300c = 0;

    public C15707Im(int i11, int i12) {
        this.f46298a = i11;
        this.f46299b = i12;
    }

    /* renamed from: a */
    public final int m53912a() {
        return this.f46299b;
    }

    /* renamed from: b */
    public final boolean m53913b() {
        int i11 = this.f46300c;
        this.f46300c = i11 + 1;
        return i11 < this.f46298a;
    }

    /* renamed from: c */
    public final void m53914c() {
        this.f46300c = 0;
    }
}
