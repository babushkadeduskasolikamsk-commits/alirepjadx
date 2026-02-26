package androidx.camera.core.impl;

import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.InterfaceC1124w1;
import androidx.core.util.InterfaceC1607b;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: androidx.camera.core.impl.e2 */
/* loaded from: classes3.dex */
public final class C1026e2 {

    /* renamed from: b */
    public static final C1022d2 f3669b = C1022d2.m4064b();

    /* renamed from: c */
    public static final C1026e2 f3670c = new C1026e2();

    /* renamed from: a */
    public final C1089u1 f3671a = C1089u1.m4276h(f3669b);

    /* renamed from: androidx.camera.core.impl.e2$a */
    public static class a implements InterfaceC1124w1.a {

        /* renamed from: a */
        public final InterfaceC1607b f3672a;

        public a(InterfaceC1607b interfaceC1607b) {
            this.f3672a = interfaceC1607b;
        }

        @Override // androidx.camera.core.impl.InterfaceC1124w1.a
        /* renamed from: a */
        public void mo4082a(Object obj) {
            this.f3672a.accept(obj);
        }

        @Override // androidx.camera.core.impl.InterfaceC1124w1.a
        public void onError(Throwable th2) {
            AbstractC0967c1.m3809d("ObserverToConsumerAdapter", "Unexpected error in Observable", th2);
        }
    }

    /* renamed from: b */
    public static C1026e2 m4078b() {
        return f3670c;
    }

    /* renamed from: a */
    public C1022d2 m4079a() {
        try {
            return (C1022d2) this.f3671a.mo4222b().get();
        } catch (InterruptedException | ExecutionException e11) {
            throw new AssertionError("Unexpected error in QuirkSettings StateObservable", e11);
        }
    }

    /* renamed from: c */
    public void m4080c(Executor executor, InterfaceC1607b interfaceC1607b) {
        this.f3671a.mo4223c(executor, new a(interfaceC1607b));
    }

    /* renamed from: d */
    public void m4081d(C1022d2 c1022d2) {
        this.f3671a.m4277g(c1022d2);
    }
}
