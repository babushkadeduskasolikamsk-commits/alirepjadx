package ua;

import com.alibaba.felin.optional.gestrueimageview.GestureImageView;
import java.lang.ref.WeakReference;

/* renamed from: ua.b */
/* loaded from: classes4.dex */
public class C22064b extends Thread {

    /* renamed from: a */
    public WeakReference f65574a;

    /* renamed from: b */
    public InterfaceC22063a f65575b;

    /* renamed from: c */
    public boolean f65576c;

    /* renamed from: d */
    public boolean f65577d;

    /* renamed from: e */
    public long f65578e;

    public C22064b(GestureImageView gestureImageView, String str) {
        super(str);
        this.f65576c = false;
        this.f65577d = false;
        this.f65578e = -1L;
        this.f65574a = new WeakReference(gestureImageView);
    }

    /* renamed from: a */
    public synchronized void m70346a() {
        this.f65578e = System.currentTimeMillis();
        this.f65577d = true;
        notifyAll();
    }

    /* renamed from: b */
    public void m70347b() {
        this.f65577d = false;
    }

    /* renamed from: c */
    public synchronized void m70348c() {
        this.f65576c = false;
        this.f65577d = false;
        notifyAll();
    }

    /* renamed from: d */
    public void m70349d(InterfaceC22063a interfaceC22063a) {
        if (this.f65577d) {
            m70347b();
        }
        this.f65575b = interfaceC22063a;
        m70346a();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.f65576c = true;
        while (this.f65576c) {
            while (this.f65577d && this.f65575b != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                GestureImageView gestureImageView = (GestureImageView) this.f65574a.get();
                if (gestureImageView == null) {
                    break;
                }
                this.f65577d = this.f65575b.mo70345a(gestureImageView, jCurrentTimeMillis - this.f65578e);
                gestureImageView.m18671C();
                this.f65578e = jCurrentTimeMillis;
                while (this.f65577d) {
                    try {
                    } catch (InterruptedException unused) {
                        this.f65577d = false;
                    }
                    if (gestureImageView.m18675G(32L)) {
                        break;
                    }
                }
            }
            synchronized (this) {
                if (this.f65576c) {
                    try {
                        wait();
                    } catch (InterruptedException unused2) {
                    }
                }
            }
        }
    }
}
