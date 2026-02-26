package com.bumptech.glide;

import p591rv.C21304c;
import p591rv.C21307f;
import p591rv.C21308g;
import p591rv.InterfaceC21306e;
import tv.AbstractC21945k;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.k */
/* loaded from: classes.dex */
public abstract class AbstractC8309k implements Cloneable {

    /* renamed from: a */
    public InterfaceC21306e f25595a = C21304c.m68509c();

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final AbstractC8309k clone() {
        try {
            return (AbstractC8309k) super.clone();
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: c */
    public final AbstractC8309k m31336c() {
        return m31339f(C21304c.m68509c());
    }

    /* renamed from: d */
    public final InterfaceC21306e m31337d() {
        return this.f25595a;
    }

    /* renamed from: e */
    public final AbstractC8309k m31338e() {
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC8309k) {
            return AbstractC21946l.m70059e(this.f25595a, ((AbstractC8309k) obj).f25595a);
        }
        return false;
    }

    /* renamed from: f */
    public final AbstractC8309k m31339f(InterfaceC21306e interfaceC21306e) {
        this.f25595a = (InterfaceC21306e) AbstractC21945k.m70053d(interfaceC21306e);
        return m31338e();
    }

    /* renamed from: h */
    public final AbstractC8309k m31340h(C21308g.a aVar) {
        return m31339f(new C21307f(aVar));
    }

    public int hashCode() {
        InterfaceC21306e interfaceC21306e = this.f25595a;
        if (interfaceC21306e != null) {
            return interfaceC21306e.hashCode();
        }
        return 0;
    }
}
