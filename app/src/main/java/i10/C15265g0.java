package i10;

import com.google.android.gms.tasks.Task;
import java.util.ArrayDeque;
import java.util.Queue;

/* renamed from: i10.g0 */
/* loaded from: classes.dex */
public final class C15265g0 {

    /* renamed from: a */
    public final Object f45182a = new Object();

    /* renamed from: b */
    public Queue f45183b;

    /* renamed from: c */
    public boolean f45184c;

    /* renamed from: a */
    public final void m53164a(InterfaceC15263f0 interfaceC15263f0) {
        synchronized (this.f45182a) {
            try {
                if (this.f45183b == null) {
                    this.f45183b = new ArrayDeque();
                }
                this.f45183b.add(interfaceC15263f0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public final void m53165b(Task task) {
        InterfaceC15263f0 interfaceC15263f0;
        synchronized (this.f45182a) {
            if (this.f45183b != null && !this.f45184c) {
                this.f45184c = true;
                while (true) {
                    synchronized (this.f45182a) {
                        try {
                            interfaceC15263f0 = (InterfaceC15263f0) this.f45183b.poll();
                            if (interfaceC15263f0 == null) {
                                this.f45184c = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    interfaceC15263f0.mo53157b(task);
                }
            }
        }
    }
}
