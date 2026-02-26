package androidx.camera.core.impl;

import androidx.camera.core.impl.InterfaceC1124w1;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p254h1.AbstractC15002n;

/* renamed from: androidx.camera.core.impl.p0 */
/* loaded from: classes3.dex */
public final class C1068p0 implements InterfaceC1124w1 {

    /* renamed from: b */
    public static final C1068p0 f3800b = new C1068p0(null);

    /* renamed from: a */
    public final InterfaceFutureC11769o f3801a;

    public C1068p0(Object obj) {
        this.f3801a = AbstractC15002n.m52420p(obj);
    }

    /* renamed from: a */
    public static /* synthetic */ void m4232a(C1068p0 c1068p0, InterfaceC1124w1.a aVar) {
        c1068p0.getClass();
        try {
            aVar.mo4082a(c1068p0.f3801a.get());
        } catch (InterruptedException | ExecutionException e11) {
            aVar.onError(e11);
        }
    }

    /* renamed from: e */
    public static InterfaceC1124w1 m4233e(Object obj) {
        return obj == null ? f3800b : new C1068p0(obj);
    }

    @Override // androidx.camera.core.impl.InterfaceC1124w1
    /* renamed from: b */
    public InterfaceFutureC11769o mo4222b() {
        return this.f3801a;
    }

    @Override // androidx.camera.core.impl.InterfaceC1124w1
    /* renamed from: c */
    public void mo4223c(Executor executor, final InterfaceC1124w1.a aVar) {
        this.f3801a.mo5612b(new Runnable() { // from class: androidx.camera.core.impl.o0
            @Override // java.lang.Runnable
            public final void run() {
                C1068p0.m4232a(this.f3781a, aVar);
            }
        }, executor);
    }

    @Override // androidx.camera.core.impl.InterfaceC1124w1
    /* renamed from: d */
    public void mo4224d(InterfaceC1124w1.a aVar) {
    }
}
