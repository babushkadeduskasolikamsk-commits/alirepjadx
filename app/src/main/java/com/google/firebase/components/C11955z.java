package com.google.firebase.components;

import k40.InterfaceC17675a;
import k40.InterfaceC17676b;

/* renamed from: com.google.firebase.components.z */
/* loaded from: classes.dex */
public class C11955z implements InterfaceC17676b, InterfaceC17675a {

    /* renamed from: c */
    public static final InterfaceC17675a.a f36124c = new InterfaceC17675a.a() { // from class: com.google.firebase.components.w
        @Override // k40.InterfaceC17675a.a
        /* renamed from: a */
        public final void mo43065a(InterfaceC17676b interfaceC17676b) {
            C11955z.m43068d(interfaceC17676b);
        }
    };

    /* renamed from: d */
    public static final InterfaceC17676b f36125d = new InterfaceC17676b() { // from class: com.google.firebase.components.x
        @Override // k40.InterfaceC17676b
        public final Object get() {
            return C11955z.m43066b();
        }
    };

    /* renamed from: a */
    public InterfaceC17675a.a f36126a;

    /* renamed from: b */
    public volatile InterfaceC17676b f36127b;

    public C11955z(InterfaceC17675a.a aVar, InterfaceC17676b interfaceC17676b) {
        this.f36126a = aVar;
        this.f36127b = interfaceC17676b;
    }

    /* renamed from: b */
    public static /* synthetic */ Object m43066b() {
        return null;
    }

    /* renamed from: c */
    public static /* synthetic */ void m43067c(InterfaceC17675a.a aVar, InterfaceC17675a.a aVar2, InterfaceC17676b interfaceC17676b) {
        aVar.mo43065a(interfaceC17676b);
        aVar2.mo43065a(interfaceC17676b);
    }

    /* renamed from: d */
    public static /* synthetic */ void m43068d(InterfaceC17676b interfaceC17676b) {
    }

    /* renamed from: e */
    public static C11955z m43069e() {
        return new C11955z(f36124c, f36125d);
    }

    /* renamed from: f */
    public static C11955z m43070f(InterfaceC17676b interfaceC17676b) {
        return new C11955z(null, interfaceC17676b);
    }

    @Override // k40.InterfaceC17675a
    /* renamed from: a */
    public void mo43071a(final InterfaceC17675a.a aVar) {
        InterfaceC17676b interfaceC17676b;
        InterfaceC17676b interfaceC17676b2;
        InterfaceC17676b interfaceC17676b3 = this.f36127b;
        InterfaceC17676b interfaceC17676b4 = f36125d;
        if (interfaceC17676b3 != interfaceC17676b4) {
            aVar.mo43065a(interfaceC17676b3);
            return;
        }
        synchronized (this) {
            interfaceC17676b = this.f36127b;
            if (interfaceC17676b != interfaceC17676b4) {
                interfaceC17676b2 = interfaceC17676b;
            } else {
                final InterfaceC17675a.a aVar2 = this.f36126a;
                this.f36126a = new InterfaceC17675a.a() { // from class: com.google.firebase.components.y
                    @Override // k40.InterfaceC17675a.a
                    /* renamed from: a */
                    public final void mo43065a(InterfaceC17676b interfaceC17676b5) {
                        C11955z.m43067c(aVar2, aVar, interfaceC17676b5);
                    }
                };
                interfaceC17676b2 = null;
            }
        }
        if (interfaceC17676b2 != null) {
            aVar.mo43065a(interfaceC17676b);
        }
    }

    /* renamed from: g */
    public void m43072g(InterfaceC17676b interfaceC17676b) {
        InterfaceC17675a.a aVar;
        if (this.f36127b != f36125d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            aVar = this.f36126a;
            this.f36126a = null;
            this.f36127b = interfaceC17676b;
        }
        aVar.mo43065a(interfaceC17676b);
    }

    @Override // k40.InterfaceC17676b
    public Object get() {
        return this.f36127b.get();
    }
}
