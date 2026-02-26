package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.nc */
/* loaded from: classes6.dex */
public final class C16455nc {

    /* renamed from: a */
    public final C16290gm f48238a;

    /* renamed from: b */
    public final C16290gm f48239b;

    /* renamed from: c */
    public final C15564D4 f48240c;

    /* renamed from: d */
    public final C16408lf f48241d;

    /* renamed from: e */
    public final String f48242e;

    public C16455nc(String str, C16408lf c16408lf) {
        this(new C15564D4(30), new C16290gm(50, str.concat("map key"), c16408lf), new C16290gm(4000, str.concat("map value"), c16408lf), str, c16408lf);
    }

    public C16455nc(C15564D4 c15564d4, C16290gm c16290gm, C16290gm c16290gm2, String str, C16408lf c16408lf) {
        this.f48240c = c15564d4;
        this.f48238a = c16290gm;
        this.f48239b = c16290gm2;
        this.f48242e = str;
        this.f48241d = c16408lf;
    }
}
