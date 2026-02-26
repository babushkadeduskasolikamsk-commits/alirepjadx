package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Set;

/* renamed from: com.google.gson.k */
/* loaded from: classes.dex */
public final class C12445k extends AbstractC12373i {

    /* renamed from: a */
    public final LinkedTreeMap f37410a = new LinkedTreeMap(false);

    public Set entrySet() {
        return this.f37410a.entrySet();
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C12445k) && ((C12445k) obj).f37410a.equals(this.f37410a);
        }
        return true;
    }

    public int hashCode() {
        return this.f37410a.hashCode();
    }

    /* renamed from: r */
    public void m44846r(String str, AbstractC12373i abstractC12373i) {
        LinkedTreeMap linkedTreeMap = this.f37410a;
        if (abstractC12373i == null) {
            abstractC12373i = C12444j.f37409a;
        }
        linkedTreeMap.put(str, abstractC12373i);
    }

    /* renamed from: s */
    public void m44847s(String str, String str2) {
        m44846r(str, str2 == null ? C12444j.f37409a : new C12446l(str2));
    }

    /* renamed from: t */
    public AbstractC12373i m44848t(String str) {
        return (AbstractC12373i) this.f37410a.get(str);
    }

    /* renamed from: u */
    public C12446l m44849u(String str) {
        return (C12446l) this.f37410a.get(str);
    }

    /* renamed from: v */
    public boolean m44850v(String str) {
        return this.f37410a.containsKey(str);
    }

    /* renamed from: w */
    public AbstractC12373i m44851w(String str) {
        return (AbstractC12373i) this.f37410a.remove(str);
    }
}
