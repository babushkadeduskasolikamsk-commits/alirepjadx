package ru.mail.libverify.p573h;

import hh0.AbstractC15131a;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import ru.mail.libverify.p573h.C21136f;

/* renamed from: ru.mail.libverify.h.h */
/* loaded from: classes6.dex */
public final class C21138h extends TimerTask {

    /* renamed from: a */
    public final /* synthetic */ C21136f f62833a;

    public C21138h(C21136f c21136f) {
        this.f62833a = c21136f;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        synchronized (this.f62833a) {
            try {
                try {
                    AbstractC15131a.m52861j("IpcMessageClient", "startTimer connection timeout expired");
                    C21136f c21136f = this.f62833a;
                    AbstractC15131a.m52855d("IpcMessageClient", "unbind %d connections", Integer.valueOf(c21136f.f62826d.size()));
                    Iterator it = c21136f.f62826d.keySet().iterator();
                    while (it.hasNext()) {
                        ((C21136f.d) it.next()).m67988b();
                    }
                    this.f62833a.m67985m(true);
                    C21136f c21136f2 = this.f62833a;
                    Timer timer = c21136f2.f62827e;
                    if (timer != null) {
                        timer.cancel();
                        c21136f2.f62827e = null;
                    }
                } catch (Throwable th2) {
                    C21136f c21136f3 = this.f62833a;
                    Timer timer2 = c21136f3.f62827e;
                    if (timer2 != null) {
                        timer2.cancel();
                        c21136f3.f62827e = null;
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
