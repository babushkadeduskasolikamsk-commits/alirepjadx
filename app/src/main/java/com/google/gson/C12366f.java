package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.gson.f */
/* loaded from: classes.dex */
public final class C12366f extends AbstractC12373i implements Iterable {

    /* renamed from: a */
    public final ArrayList f37165a = new ArrayList();

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C12366f) && ((C12366f) obj).f37165a.equals(this.f37165a);
        }
        return true;
    }

    public int hashCode() {
        return this.f37165a.hashCode();
    }

    @Override // com.google.gson.AbstractC12373i
    /* renamed from: i */
    public long mo44625i() {
        return m44628s().mo44625i();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f37165a.iterator();
    }

    @Override // com.google.gson.AbstractC12373i
    /* renamed from: k */
    public String mo44626k() {
        return m44628s().mo44626k();
    }

    /* renamed from: r */
    public void m44627r(AbstractC12373i abstractC12373i) {
        if (abstractC12373i == null) {
            abstractC12373i = C12444j.f37409a;
        }
        this.f37165a.add(abstractC12373i);
    }

    /* renamed from: s */
    public final AbstractC12373i m44628s() {
        int size = this.f37165a.size();
        if (size == 1) {
            return (AbstractC12373i) this.f37165a.get(0);
        }
        throw new IllegalStateException("Array must have size 1, but has size " + size);
    }
}
