package io.appmetrica.analytics.impl;

import android.content.Intent;
import android.os.RemoteException;
import io.appmetrica.analytics.internal.IAppMetricaService;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.Zg */
/* loaded from: classes6.dex */
public abstract class AbstractCallableC16109Zg implements Callable {

    /* renamed from: d */
    @NotNull
    public static final C16085Yg f47255d = new C16085Yg();

    /* renamed from: a */
    public final C16318i0 f47256a;

    /* renamed from: b */
    public final InterfaceC16338ik f47257b;

    /* renamed from: c */
    public boolean f47258c;

    public AbstractCallableC16109Zg(C16318i0 c16318i0, InterfaceC16338ik interfaceC16338ik) {
        this.f47256a = c16318i0;
        this.f47257b = interfaceC16338ik;
    }

    /* renamed from: a */
    public abstract void mo54072a(IAppMetricaService iAppMetricaService);

    /* renamed from: a */
    public void mo54535a(@Nullable Throwable th2) {
    }

    @NotNull
    /* renamed from: b */
    public final C16318i0 m54537b() {
        return this.f47256a;
    }

    /* renamed from: c */
    public boolean mo54538c() throws InterruptedException {
        C16318i0 c16318i0 = this.f47256a;
        synchronized (c16318i0) {
            try {
                if (c16318i0.f47861d == null) {
                    c16318i0.f47862e = new CountDownLatch(1);
                    Intent intentM53810a = AbstractC15629Fj.m53810a(c16318i0.f47858a);
                    try {
                        c16318i0.f47864g.m53959b(c16318i0.f47858a);
                        c16318i0.f47858a.bindService(intentM53810a, c16318i0.f47866i, 1);
                    } catch (Throwable unused) {
                    }
                }
            } finally {
            }
        }
        this.f47256a.m54943a(5000L);
        return true;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        mo54534a();
        return Unit.INSTANCE;
    }

    /* renamed from: d */
    public final boolean m54539d() {
        return this.f47258c;
    }

    /* renamed from: a */
    public final void m54536a(boolean z11) {
        this.f47258c = z11;
    }

    /* renamed from: a */
    public void mo54534a() {
        IAppMetricaService iAppMetricaService;
        try {
            if (this.f47258c) {
                return;
            }
            this.f47258c = true;
            int i11 = 0;
            do {
                C16318i0 c16318i0 = this.f47256a;
                synchronized (c16318i0) {
                    iAppMetricaService = c16318i0.f47861d;
                }
                if (iAppMetricaService != null) {
                    try {
                        mo54072a(iAppMetricaService);
                        InterfaceC16338ik interfaceC16338ik = this.f47257b;
                        if (interfaceC16338ik != null && !((C15677Hh) interfaceC16338ik).m53865a()) {
                            return;
                        }
                        this.f47256a.m54946c();
                        return;
                    } catch (RemoteException unused) {
                    }
                }
                i11++;
                if (!mo54538c() || C15974U1.f46915f.get()) {
                    return;
                }
            } while (i11 < 3);
        } catch (Throwable th2) {
            mo54535a(th2);
        }
    }
}
