package p799z;

import android.os.Handler;
import android.os.HandlerThread;
import java.lang.Thread;
import p235g0.AbstractC14671l;

/* renamed from: z.e */
/* loaded from: classes3.dex */
public class RunnableC23287e implements InterfaceC23285c, Runnable {

    /* renamed from: a */
    public C23284b f69322a;

    /* renamed from: b */
    public HandlerThread f69323b;

    /* renamed from: c */
    public Handler f69324c;

    public RunnableC23287e(String str, InterfaceC23283a interfaceC23283a, int i11, Object obj) {
        this.f69322a = null;
        C23284b c23284b = new C23284b(str, interfaceC23283a, i11, obj, false);
        this.f69322a = c23284b;
        c23284b.isTBDownloaderEnabled = true;
        HandlerThread handlerThread = new HandlerThread("Download");
        this.f69323b = handlerThread;
        handlerThread.start();
        this.f69324c = new Handler(this.f69323b.getLooper());
    }

    @Override // p799z.InterfaceC23285c
    public void cancelTask(boolean z11) {
        if (Thread.currentThread().isInterrupted()) {
            return;
        }
        Thread.currentThread().interrupt();
    }

    @Override // p799z.InterfaceC23285c
    public Thread.State getDownLoaderStatus() {
        return Thread.currentThread().getState();
    }

    public Handler getHandler() {
        return this.f69324c;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC14671l.m51727i("WVThread", "current thread = [" + Thread.currentThread().getName() + "]");
        C23284b c23284b = this.f69322a;
        if (c23284b != null) {
            c23284b.doTask();
        }
    }

    public void update(String str, int i11, Object obj) {
        C23284b c23284b = this.f69322a;
        if (c23284b == null) {
            throw new NullPointerException("downloadManager is null");
        }
        c23284b.updateParam(str, i11, obj, false);
    }
}
