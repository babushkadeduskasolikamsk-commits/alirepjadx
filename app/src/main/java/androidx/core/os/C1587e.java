package androidx.core.os;

import android.os.CancellationSignal;

/* renamed from: androidx.core.os.e */
/* loaded from: classes3.dex */
public final class C1587e {

    /* renamed from: a */
    public boolean f6220a;

    /* renamed from: b */
    public b f6221b;

    /* renamed from: c */
    public Object f6222c;

    /* renamed from: d */
    public boolean f6223d;

    /* renamed from: androidx.core.os.e$a */
    public static class a {
        /* renamed from: a */
        public static void m7073a(Object obj) {
            ((CancellationSignal) obj).cancel();
        }

        /* renamed from: b */
        public static CancellationSignal m7074b() {
            return new CancellationSignal();
        }
    }

    /* renamed from: androidx.core.os.e$b */
    public interface b {
        void onCancel();
    }

    /* renamed from: a */
    public void m7069a() {
        synchronized (this) {
            try {
                if (this.f6220a) {
                    return;
                }
                this.f6220a = true;
                this.f6223d = true;
                b bVar = this.f6221b;
                Object obj = this.f6222c;
                if (bVar != null) {
                    try {
                        bVar.onCancel();
                    } catch (Throwable th2) {
                        synchronized (this) {
                            this.f6223d = false;
                            notifyAll();
                            throw th2;
                        }
                    }
                }
                if (obj != null) {
                    a.m7073a(obj);
                }
                synchronized (this) {
                    this.f6223d = false;
                    notifyAll();
                }
            } finally {
            }
        }
    }

    /* renamed from: b */
    public Object m7070b() {
        Object obj;
        synchronized (this) {
            try {
                if (this.f6222c == null) {
                    CancellationSignal cancellationSignalM7074b = a.m7074b();
                    this.f6222c = cancellationSignalM7074b;
                    if (this.f6220a) {
                        a.m7073a(cancellationSignalM7074b);
                    }
                }
                obj = this.f6222c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    /* renamed from: c */
    public void m7071c(b bVar) {
        synchronized (this) {
            try {
                m7072d();
                if (this.f6221b == bVar) {
                    return;
                }
                this.f6221b = bVar;
                if (this.f6220a && bVar != null) {
                    bVar.onCancel();
                }
            } finally {
            }
        }
    }

    /* renamed from: d */
    public final void m7072d() throws InterruptedException {
        while (this.f6223d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }
}
