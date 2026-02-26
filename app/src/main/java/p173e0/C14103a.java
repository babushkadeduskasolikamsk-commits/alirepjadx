package p173e0;

/* renamed from: e0.a */
/* loaded from: classes3.dex */
public class C14103a {

    /* renamed from: a */
    public int f41680a = 0;

    /* renamed from: b */
    public boolean f41681b = true;

    /* renamed from: a */
    public synchronized void m49815a() {
        if (this.f41681b) {
            this.f41681b = false;
            notify();
        }
    }

    /* renamed from: b */
    public synchronized void m49816b() {
        while (this.f41681b) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }
}
