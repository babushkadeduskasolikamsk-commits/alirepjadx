package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.c */
/* loaded from: classes5.dex */
public final class C9244c {

    /* renamed from: a */
    public C9227b f28955a;

    /* renamed from: b */
    public C9227b f28956b;

    /* renamed from: c */
    public final List f28957c;

    public C9244c() {
        this.f28955a = new C9227b("", 0L, null);
        this.f28956b = new C9227b("", 0L, null);
        this.f28957c = new ArrayList();
    }

    /* renamed from: a */
    public final C9227b m34792a() {
        return this.f28955a;
    }

    /* renamed from: b */
    public final void m34793b(C9227b c9227b) {
        this.f28955a = c9227b;
        this.f28956b = c9227b.clone();
        this.f28957c.clear();
    }

    /* renamed from: c */
    public final C9227b m34794c() {
        return this.f28956b;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        C9244c c9244c = new C9244c(this.f28955a.clone());
        Iterator it = this.f28957c.iterator();
        while (it.hasNext()) {
            c9244c.f28957c.add(((C9227b) it.next()).clone());
        }
        return c9244c;
    }

    /* renamed from: d */
    public final void m34795d(C9227b c9227b) {
        this.f28956b = c9227b;
    }

    /* renamed from: e */
    public final void m34796e(String str, long j11, Map map) {
        HashMap map2 = new HashMap();
        for (String str2 : map.keySet()) {
            map2.put(str2, C9227b.m34730h(str2, this.f28955a.m34735e(str2), map.get(str2)));
        }
        this.f28957c.add(new C9227b(str, j11, map2));
    }

    /* renamed from: f */
    public final List m34797f() {
        return this.f28957c;
    }

    public C9244c(C9227b c9227b) {
        this.f28955a = c9227b;
        this.f28956b = c9227b.clone();
        this.f28957c = new ArrayList();
    }
}
