package com.bumptech.glide.load.engine;

import androidx.core.util.InterfaceC1611f;
import p659uv.AbstractC22287a;
import p659uv.AbstractC22289c;
import tv.AbstractC21945k;

/* renamed from: com.bumptech.glide.load.engine.r */
/* loaded from: classes.dex */
public final class C8364r implements InterfaceC8365s, AbstractC22287a.f {

    /* renamed from: e */
    public static final InterfaceC1611f f25856e = AbstractC22287a.m70962d(20, new a());

    /* renamed from: a */
    public final AbstractC22289c f25857a = AbstractC22289c.m70974a();

    /* renamed from: b */
    public InterfaceC8365s f25858b;

    /* renamed from: c */
    public boolean f25859c;

    /* renamed from: d */
    public boolean f25860d;

    /* renamed from: com.bumptech.glide.load.engine.r$a */
    /* loaded from: classes4.dex */
    public class a implements AbstractC22287a.d {
        @Override // p659uv.AbstractC22287a.d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8364r mo31560a() {
            return new C8364r();
        }
    }

    /* renamed from: c */
    public static C8364r m31600c(InterfaceC8365s interfaceC8365s) {
        C8364r c8364r = (C8364r) AbstractC21945k.m70053d((C8364r) f25856e.mo7160b());
        c8364r.m31602a(interfaceC8365s);
        return c8364r;
    }

    /* renamed from: d */
    private void m31601d() {
        this.f25858b = null;
        f25856e.mo7159a(this);
    }

    /* renamed from: a */
    public final void m31602a(InterfaceC8365s interfaceC8365s) {
        this.f25860d = false;
        this.f25859c = true;
        this.f25858b = interfaceC8365s;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    /* renamed from: b */
    public Class mo31588b() {
        return this.f25858b.mo31588b();
    }

    @Override // p659uv.AbstractC22287a.f
    /* renamed from: e */
    public AbstractC22289c mo31402e() {
        return this.f25857a;
    }

    /* renamed from: f */
    public synchronized void m31603f() {
        this.f25857a.mo70976c();
        if (!this.f25859c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f25859c = false;
        if (this.f25860d) {
            mo31592l();
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    public Object get() {
        return this.f25858b.get();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    public int getSize() {
        return this.f25858b.getSize();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    /* renamed from: l */
    public synchronized void mo31592l() {
        this.f25857a.mo70976c();
        this.f25860d = true;
        if (!this.f25859c) {
            this.f25858b.mo31592l();
            m31601d();
        }
    }
}
