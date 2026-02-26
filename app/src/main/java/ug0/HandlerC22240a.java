package ug0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: ug0.a */
/* loaded from: classes6.dex */
public final class HandlerC22240a extends Handler {

    /* renamed from: a */
    public final InterfaceC22243d f65952a;

    /* renamed from: ug0.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Message f65953a;

        public a(Message message) {
            this.f65953a = message;
        }

        @Override // java.lang.Runnable
        public final void run() {
            HandlerC22240a.this.f65952a.handleMessage(this.f65953a);
            this.f65953a.recycle();
        }
    }

    /* renamed from: ug0.a$b */
    public static final class b implements Runnable {

        /* renamed from: a */
        public final Runnable f65955a;

        /* renamed from: b */
        public boolean f65956b;

        public b(Runnable runnable) {
            this.f65955a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f65955a.run();
                synchronized (this) {
                    this.f65956b = true;
                    notifyAll();
                }
            } catch (Throwable th2) {
                synchronized (this) {
                    this.f65956b = true;
                    notifyAll();
                    throw th2;
                }
            }
        }
    }

    public HandlerC22240a(Looper looper, InterfaceC22243d interfaceC22243d) {
        super(looper);
        this.f65952a = interfaceC22243d;
    }

    /* renamed from: b */
    public final void m70881b(Message message) {
        b bVar = new b(new a(message));
        if (post(bVar)) {
            synchronized (bVar) {
                while (!bVar.f65956b) {
                    try {
                        bVar.wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public final boolean m70882c() {
        return getLooper().getThread() == Thread.currentThread();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        super.handleMessage(message);
        this.f65952a.handleMessage(message);
    }
}
