package com.google.firebase.perf.util;

import java.net.URL;
import java.net.URLConnection;

/* renamed from: com.google.firebase.perf.util.j */
/* loaded from: classes5.dex */
public class C12207j {

    /* renamed from: a */
    public final URL f36715a;

    public C12207j(URL url) {
        this.f36715a = url;
    }

    /* renamed from: a */
    public URLConnection m43886a() {
        return this.f36715a.openConnection();
    }

    public String toString() {
        return this.f36715a.toString();
    }
}
