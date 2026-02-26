package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.concurrent.Callable;

/* renamed from: io.appmetrica.analytics.impl.n0 */
/* loaded from: classes6.dex */
public final class CallableC16443n0 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ C16543r0 f48199a;

    public CallableC16443n0(C16543r0 c16543r0) {
        this.f48199a = c16543r0;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        InterfaceC16653va interfaceC16653va;
        C16543r0 c16543r0 = this.f48199a;
        C16368k0 c16368k0 = c16543r0.f48452b;
        Context context = c16543r0.f48451a;
        InterfaceC16628ua interfaceC16628ua = c16543r0.f48454d;
        synchronized (c16368k0) {
            try {
                if (c16368k0.f48027d == null) {
                    if (c16368k0.m55035a(context)) {
                        c16368k0.f48027d = new C16643v0();
                    } else {
                        c16368k0.f48027d = new C16593t0(context.getApplicationContext(), interfaceC16628ua, new C16557re(C16099Z6.m54513a(context.getApplicationContext()).m54515a()));
                    }
                }
                interfaceC16653va = c16368k0.f48027d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC16653va;
    }
}
