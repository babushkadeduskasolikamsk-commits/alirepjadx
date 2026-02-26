package p668v5;

import anetwork.channel.aidl.InterfaceC3068d;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import p010a6.C0123d;
import p033b5.C3288a;

/* renamed from: v5.f */
/* loaded from: classes3.dex */
public class BinderC22399f extends InterfaceC3068d.a {

    /* renamed from: o */
    public static final C3288a f66547o = C3288a.m14930b(0);

    /* renamed from: h */
    public int f66550h;

    /* renamed from: i */
    public int f66551i;

    /* renamed from: j */
    public int f66552j;

    /* renamed from: m */
    public final ReentrantLock f66555m;

    /* renamed from: n */
    public final Condition f66556n;

    /* renamed from: a */
    public final AtomicBoolean f66548a = new AtomicBoolean(false);

    /* renamed from: g */
    public LinkedList f66549g = new LinkedList();

    /* renamed from: k */
    public int f66553k = 10000;

    /* renamed from: l */
    public String f66554l = "";

    public BinderC22399f() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f66555m = reentrantLock;
        this.f66556n = reentrantLock.newCondition();
    }

    /* renamed from: B2 */
    public void m71390B2(C0123d c0123d, int i11) {
        this.f66552j = i11;
        this.f66554l = c0123d.f260i;
        this.f66553k = c0123d.f259h;
    }

    /* renamed from: C2 */
    public final void m71391C2() {
        this.f66555m.lock();
        try {
            ((C3288a) this.f66549g.set(this.f66550h, f66547o)).m14937j();
        } finally {
            this.f66555m.unlock();
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // anetwork.channel.aidl.InterfaceC3068d
    /* renamed from: D1 */
    public int mo14418D1(byte[] bArr, int i11, int i12) {
        int i13;
        if (this.f66548a.get()) {
            throw new RuntimeException("Stream is closed");
        }
        bArr.getClass();
        if (i11 < 0 || i12 < 0 || (i13 = i12 + i11) > bArr.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.f66555m.lock();
        int i14 = i11;
        while (i14 < i13) {
            try {
                try {
                    if (this.f66550h == this.f66549g.size() && !this.f66556n.await(this.f66553k, TimeUnit.MILLISECONDS)) {
                        close();
                        throw new RuntimeException("await timeout.");
                    }
                    C3288a c3288a = (C3288a) this.f66549g.get(this.f66550h);
                    if (c3288a == f66547o) {
                        break;
                    }
                    int iM14935e = c3288a.m14935e() - this.f66551i;
                    int i15 = i13 - i14;
                    if (iM14935e < i15) {
                        System.arraycopy(c3288a.m14934c(), this.f66551i, bArr, i14, iM14935e);
                        i14 += iM14935e;
                        m71391C2();
                        this.f66550h++;
                        this.f66551i = 0;
                    } else {
                        System.arraycopy(c3288a.m14934c(), this.f66551i, bArr, i14, i15);
                        this.f66551i += i15;
                        i14 += i15;
                    }
                } catch (InterruptedException unused) {
                    close();
                    throw new RuntimeException("await interrupt");
                }
            } catch (Throwable th2) {
                this.f66555m.unlock();
                throw th2;
            }
        }
        this.f66555m.unlock();
        int i16 = i14 - i11;
        if (i16 > 0) {
            return i16;
        }
        return -1;
    }

    /* renamed from: D2 */
    public void m71392D2(C3288a c3288a) {
        if (this.f66548a.get()) {
            return;
        }
        this.f66555m.lock();
        try {
            this.f66549g.add(c3288a);
            this.f66556n.signal();
        } finally {
            this.f66555m.unlock();
        }
    }

    /* renamed from: E2 */
    public void m71393E2() {
        m71392D2(f66547o);
    }

    @Override // anetwork.channel.aidl.InterfaceC3068d
    public int available() {
        if (this.f66548a.get()) {
            throw new RuntimeException("Stream is closed");
        }
        this.f66555m.lock();
        try {
            int iM14935e = 0;
            if (this.f66550h != this.f66549g.size()) {
                ListIterator listIterator = this.f66549g.listIterator(this.f66550h);
                while (listIterator.hasNext()) {
                    iM14935e += ((C3288a) listIterator.next()).m14935e();
                }
                iM14935e -= this.f66551i;
            }
            this.f66555m.unlock();
            return iM14935e;
        } catch (Throwable th2) {
            this.f66555m.unlock();
            throw th2;
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // anetwork.channel.aidl.InterfaceC3068d
    /* renamed from: b */
    public long mo14419b(int i11) {
        C3288a c3288a;
        this.f66555m.lock();
        int i12 = 0;
        while (i12 < i11) {
            try {
                if (this.f66550h != this.f66549g.size() && (c3288a = (C3288a) this.f66549g.get(this.f66550h)) != f66547o) {
                    int iM14935e = c3288a.m14935e();
                    int i13 = this.f66551i;
                    int i14 = i11 - i12;
                    if (iM14935e - i13 < i14) {
                        i12 += iM14935e - i13;
                        m71391C2();
                        this.f66550h++;
                        this.f66551i = 0;
                    } else {
                        this.f66551i = i13 + i14;
                        i12 = i11;
                    }
                }
            } catch (Throwable th2) {
                this.f66555m.unlock();
                throw th2;
            }
        }
        this.f66555m.unlock();
        return i12;
    }

    @Override // anetwork.channel.aidl.InterfaceC3068d
    public void close() {
        if (this.f66548a.compareAndSet(false, true)) {
            this.f66555m.lock();
            try {
                Iterator it = this.f66549g.iterator();
                while (it.hasNext()) {
                    C3288a c3288a = (C3288a) it.next();
                    if (c3288a != f66547o) {
                        c3288a.m14937j();
                    }
                }
                this.f66549g.clear();
                this.f66549g = null;
                this.f66550h = -1;
                this.f66551i = -1;
                this.f66552j = 0;
                this.f66555m.unlock();
            } catch (Throwable th2) {
                this.f66555m.unlock();
                throw th2;
            }
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC3068d
    public int length() {
        return this.f66552j;
    }

    @Override // anetwork.channel.aidl.InterfaceC3068d
    public int read(byte[] bArr) {
        return mo14418D1(bArr, 0, bArr.length);
    }

    @Override // anetwork.channel.aidl.InterfaceC3068d
    public int readByte() {
        byte b11;
        if (this.f66548a.get()) {
            throw new RuntimeException("Stream is closed");
        }
        this.f66555m.lock();
        while (true) {
            try {
                try {
                    if (this.f66550h == this.f66549g.size() && !this.f66556n.await(this.f66553k, TimeUnit.MILLISECONDS)) {
                        close();
                        throw new RuntimeException("await timeout.");
                    }
                    C3288a c3288a = (C3288a) this.f66549g.get(this.f66550h);
                    if (c3288a == f66547o) {
                        b11 = -1;
                        break;
                    }
                    if (this.f66551i < c3288a.m14935e()) {
                        byte[] bArrM14934c = c3288a.m14934c();
                        int i11 = this.f66551i;
                        b11 = bArrM14934c[i11];
                        this.f66551i = i11 + 1;
                        break;
                    }
                    m71391C2();
                    this.f66550h++;
                    this.f66551i = 0;
                } catch (InterruptedException unused) {
                    close();
                    throw new RuntimeException("await interrupt");
                }
            } finally {
                this.f66555m.unlock();
            }
        }
        return b11;
    }
}
