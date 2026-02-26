package io.appmetrica.analytics.impl;

import android.os.Debug;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.e */
/* loaded from: classes6.dex */
public final class C16217e extends Thread {

    /* renamed from: a */
    public final /* synthetic */ C16242f f47549a;

    public C16217e(C16242f c16242f) {
        this.f47549a = c16242f;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws InterruptedException {
        while (!isInterrupted()) {
            this.f47549a.f47635e.set(false);
            C16242f c16242f = this.f47549a;
            c16242f.f47633c.postAtFrontOfQueue(c16242f.f47636f);
            int i11 = this.f47549a.f47632b;
            while (i11 > 0) {
                try {
                    Thread.sleep(C16242f.f47629g);
                    if (this.f47549a.f47635e.get()) {
                        break;
                    } else {
                        i11--;
                    }
                } catch (InterruptedException unused) {
                    return;
                }
            }
            if (i11 == 0 && !Debug.isDebuggerConnected()) {
                Iterator it = this.f47549a.f47631a.iterator();
                while (it.hasNext()) {
                    ((InterfaceC16192d) it.next()).onAppNotResponding();
                }
            }
            while (!this.f47549a.f47635e.get()) {
                Thread.sleep(C16242f.f47629g);
            }
        }
    }
}
