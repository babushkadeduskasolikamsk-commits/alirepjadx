package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.gb */
/* loaded from: classes6.dex */
public final class C16279gb extends InterruptionSafeThread {

    /* renamed from: a */
    public final /* synthetic */ C16304hb f47757a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16279gb(C16304hb c16304hb, String str) {
        super(str);
        this.f47757a = c16304hb;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        HashMap map;
        synchronized (this.f47757a.f47817a) {
            C16304hb.m54925a(this.f47757a);
            this.f47757a.f47821e = true;
            this.f47757a.f47817a.notifyAll();
        }
        while (isRunning()) {
            synchronized (this) {
                if (this.f47757a.f47818b.size() == 0) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                }
                map = new HashMap(this.f47757a.f47818b);
                this.f47757a.f47818b.clear();
            }
            if (map.size() > 0) {
                C16304hb.m54926a(this.f47757a, map);
                map.clear();
            }
        }
    }
}
