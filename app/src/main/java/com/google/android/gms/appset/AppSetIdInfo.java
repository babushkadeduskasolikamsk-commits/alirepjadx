package com.google.android.gms.appset;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class AppSetIdInfo {

    /* renamed from: a */
    public final String f27862a;

    /* renamed from: b */
    public final int f27863b;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface Scope {
    }

    public AppSetIdInfo(String str, int i11) {
        this.f27862a = str;
        this.f27863b = i11;
    }

    /* renamed from: a */
    public String m33833a() {
        return this.f27862a;
    }

    /* renamed from: b */
    public int m33834b() {
        return this.f27863b;
    }
}
