package p799z;

import java.lang.Thread;

/* renamed from: z.d */
/* loaded from: classes3.dex */
public class C23286d extends Thread implements InterfaceC23285c {

    /* renamed from: a */
    public C23284b f69321a;

    public C23286d(String str, InterfaceC23283a interfaceC23283a, int i11, Object obj) {
        this.f69321a = null;
        C23284b c23284b = new C23284b(str, interfaceC23283a, i11, obj, true);
        this.f69321a = c23284b;
        c23284b.isTBDownloaderEnabled = false;
    }

    @Override // p799z.InterfaceC23285c
    public Thread.State getDownLoaderStatus() {
        return Thread.currentThread().getState();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        C23284b c23284b = this.f69321a;
        if (c23284b != null) {
            c23284b.doTask();
        }
    }

    @Override // p799z.InterfaceC23285c
    public void cancelTask(boolean z11) {
    }
}
