package uf0;

import android.os.HandlerThread;
import hh0.AbstractC15131a;
import java.lang.Thread;
import ug0.HandlerC22240a;
import ug0.InterfaceC22243d;

/* renamed from: uf0.m */
/* loaded from: classes6.dex */
public final class C22234m implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    public final InterfaceC22243d f65934a;

    /* renamed from: b */
    public final Thread.UncaughtExceptionHandler f65935b;

    /* renamed from: c */
    public final String f65936c;

    /* renamed from: d */
    public volatile HandlerThread f65937d;

    /* renamed from: e */
    public volatile HandlerC22240a f65938e;

    /* renamed from: f */
    public int f65939f = 0;

    public C22234m(String str, InterfaceC22243d interfaceC22243d, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f65936c = str;
        this.f65934a = interfaceC22243d;
        this.f65935b = uncaughtExceptionHandler;
    }

    /* renamed from: a */
    public final HandlerC22240a m70867a() {
        if (this.f65938e == null) {
            synchronized (this) {
                try {
                    if (this.f65938e == null) {
                        this.f65937d = new HandlerThread(this.f65936c);
                        this.f65937d.setUncaughtExceptionHandler(this);
                        this.f65937d.start();
                        this.f65938e = new HandlerC22240a(this.f65937d.getLooper(), this.f65934a);
                    }
                } finally {
                }
            }
        }
        return this.f65938e;
    }

    /* renamed from: b */
    public final void m70868b() {
        HandlerThread handlerThread = this.f65937d;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
    }

    /* renamed from: c */
    public final void m70869c() {
        HandlerC22240a handlerC22240a = this.f65938e;
        if (handlerC22240a != null) {
            handlerC22240a.removeCallbacksAndMessages(null);
        }
    }

    public final String toString() {
        return "ComponentDispatcher{name='" + this.f65936c + "'}";
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        AbstractC15131a.m52859h("ComponentDispatcher", "Crashed thread %s(%d) for dispatcher %s with error: %s", thread, Long.valueOf(thread.getId()), this.f65938e, th2);
        synchronized (this) {
            try {
                if (this.f65939f < 10) {
                    m70868b();
                    this.f65938e = null;
                    this.f65937d = null;
                    m70867a();
                    AbstractC15131a.m52863l("ComponentDispatcher", "Restored thread %s(%d) for dispatcher %s (restart count: %d)", this.f65937d, Long.valueOf(this.f65937d.getId()), this.f65938e, Integer.valueOf(this.f65939f));
                    this.f65939f++;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.f65935b.uncaughtException(thread, th2);
    }
}
