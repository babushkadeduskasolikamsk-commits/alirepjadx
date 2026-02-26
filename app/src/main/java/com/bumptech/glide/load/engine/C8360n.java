package com.bumptech.glide.load.engine;

import p197ev.InterfaceC14298b;
import tv.AbstractC21945k;

/* renamed from: com.bumptech.glide.load.engine.n */
/* loaded from: classes.dex */
public class C8360n implements InterfaceC8365s {

    /* renamed from: a */
    public final boolean f25843a;

    /* renamed from: b */
    public final boolean f25844b;

    /* renamed from: c */
    public final InterfaceC8365s f25845c;

    /* renamed from: d */
    public final a f25846d;

    /* renamed from: e */
    public final InterfaceC14298b f25847e;

    /* renamed from: f */
    public int f25848f;

    /* renamed from: g */
    public boolean f25849g;

    /* renamed from: com.bumptech.glide.load.engine.n$a */
    public interface a {
        /* renamed from: c */
        void mo31550c(InterfaceC14298b interfaceC14298b, C8360n c8360n);
    }

    public C8360n(InterfaceC8365s interfaceC8365s, boolean z11, boolean z12, InterfaceC14298b interfaceC14298b, a aVar) {
        this.f25845c = (InterfaceC8365s) AbstractC21945k.m70053d(interfaceC8365s);
        this.f25843a = z11;
        this.f25844b = z12;
        this.f25847e = interfaceC14298b;
        this.f25846d = (a) AbstractC21945k.m70053d(aVar);
    }

    /* renamed from: a */
    public synchronized void m31587a() {
        if (this.f25849g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f25848f++;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    /* renamed from: b */
    public Class mo31588b() {
        return this.f25845c.mo31588b();
    }

    /* renamed from: c */
    public InterfaceC8365s m31589c() {
        return this.f25845c;
    }

    /* renamed from: d */
    public boolean m31590d() {
        return this.f25843a;
    }

    /* renamed from: e */
    public void m31591e() {
        boolean z11;
        synchronized (this) {
            int i11 = this.f25848f;
            if (i11 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z11 = true;
            int i12 = i11 - 1;
            this.f25848f = i12;
            if (i12 != 0) {
                z11 = false;
            }
        }
        if (z11) {
            this.f25846d.mo31550c(this.f25847e, this);
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    public Object get() {
        return this.f25845c.get();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    public int getSize() {
        return this.f25845c.getSize();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    /* renamed from: l */
    public synchronized void mo31592l() {
        if (this.f25848f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f25849g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f25849g = true;
        if (this.f25844b) {
            this.f25845c.mo31592l();
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f25843a + ", listener=" + this.f25846d + ", key=" + this.f25847e + ", acquired=" + this.f25848f + ", isRecycled=" + this.f25849g + ", resource=" + this.f25845c + '}';
    }
}
