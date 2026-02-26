package com.alibaba.aliexpress.gundam.ocean.netscene;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alibaba.aliexpress.gundam.ocean.netscene.c */
/* loaded from: classes.dex */
public class C4075c {

    /* renamed from: a */
    public HashMap f13895a = new HashMap();

    /* renamed from: b */
    public Object f13896b = null;

    /* renamed from: a */
    public synchronized String m17131a(String str) {
        return (String) this.f13895a.get(str);
    }

    /* renamed from: b */
    public synchronized Map m17132b() {
        return (Map) this.f13895a.clone();
    }

    /* renamed from: c */
    public synchronized Map m17133c() {
        return this.f13895a;
    }

    /* renamed from: d */
    public synchronized void m17134d(String str, String str2) {
        this.f13895a.put(str, str2);
    }

    /* renamed from: e */
    public synchronized void m17135e(String str) {
        this.f13895a.remove(str);
    }

    /* renamed from: f */
    public synchronized void m17136f(Object obj) {
        this.f13896b = obj;
    }
}
