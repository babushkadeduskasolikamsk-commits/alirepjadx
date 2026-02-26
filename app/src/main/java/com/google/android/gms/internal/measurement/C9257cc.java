package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.cc */
/* loaded from: classes5.dex */
public final class C9257cc implements Iterator {

    /* renamed from: a */
    public int f28968a;

    /* renamed from: b */
    public boolean f28969b;

    /* renamed from: c */
    public Iterator f28970c;

    /* renamed from: d */
    public final /* synthetic */ AbstractC9291ec f28971d;

    public /* synthetic */ C9257cc(AbstractC9291ec abstractC9291ec, byte[] bArr) {
        Objects.requireNonNull(abstractC9291ec);
        this.f28971d = abstractC9291ec;
        this.f28968a = -1;
    }

    /* renamed from: a */
    public final Iterator m34832a() {
        if (this.f28970c == null) {
            this.f28970c = this.f28971d.m34905k().entrySet().iterator();
        }
        return this.f28970c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i11 = this.f28968a + 1;
        AbstractC9291ec abstractC9291ec = this.f28971d;
        if (i11 >= abstractC9291ec.m34904j()) {
            return !abstractC9291ec.m34905k().isEmpty() && m34832a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f28969b = true;
        int i11 = this.f28968a + 1;
        this.f28968a = i11;
        AbstractC9291ec abstractC9291ec = this.f28971d;
        return i11 < abstractC9291ec.m34904j() ? (C9240bc) abstractC9291ec.m34903i()[i11] : (Map.Entry) m34832a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f28969b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f28969b = false;
        AbstractC9291ec abstractC9291ec = this.f28971d;
        abstractC9291ec.m34902h();
        int i11 = this.f28968a;
        if (i11 >= abstractC9291ec.m34904j()) {
            m34832a().remove();
        } else {
            this.f28968a = i11 - 1;
            abstractC9291ec.m34901g(i11);
        }
    }
}
