package d00;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC8910d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import y00.HandlerC23096i;

/* renamed from: d00.c0 */
/* loaded from: classes5.dex */
public final class C13881c0 implements Handler.Callback {

    /* renamed from: a */
    public final InterfaceC13878b0 f41266a;

    /* renamed from: h */
    public final Handler f41273h;

    /* renamed from: b */
    public final ArrayList f41267b = new ArrayList();

    /* renamed from: c */
    public final ArrayList f41268c = new ArrayList();

    /* renamed from: d */
    public final ArrayList f41269d = new ArrayList();

    /* renamed from: e */
    public volatile boolean f41270e = false;

    /* renamed from: f */
    public final AtomicInteger f41271f = new AtomicInteger(0);

    /* renamed from: g */
    public boolean f41272g = false;

    /* renamed from: i */
    public final Object f41274i = new Object();

    public C13881c0(Looper looper, InterfaceC13878b0 interfaceC13878b0) {
        this.f41266a = interfaceC13878b0;
        this.f41273h = new HandlerC23096i(looper, this);
    }

    /* renamed from: a */
    public final void m49242a() {
        this.f41270e = false;
        this.f41271f.incrementAndGet();
    }

    /* renamed from: b */
    public final void m49243b() {
        this.f41270e = true;
    }

    /* renamed from: c */
    public final void m49244c(Bundle bundle) {
        Handler handler = this.f41273h;
        AbstractC13910m.m49328e(handler, "onConnectionSuccess must only be called on the Handler thread");
        synchronized (this.f41274i) {
            try {
                AbstractC13910m.m49339p(!this.f41272g);
                handler.removeMessages(1);
                this.f41272g = true;
                ArrayList arrayList = this.f41268c;
                AbstractC13910m.m49339p(arrayList.isEmpty());
                ArrayList arrayList2 = new ArrayList(this.f41267b);
                AtomicInteger atomicInteger = this.f41271f;
                int i11 = atomicInteger.get();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    AbstractC8910d.b bVar = (AbstractC8910d.b) it.next();
                    if (!this.f41270e || !this.f41266a.mo14814b() || atomicInteger.get() != i11) {
                        break;
                    } else if (!arrayList.contains(bVar)) {
                        bVar.onConnected(bundle);
                    }
                }
                arrayList.clear();
                this.f41272g = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public final void m49245d(int i11) {
        Handler handler = this.f41273h;
        AbstractC13910m.m49328e(handler, "onUnintentionalDisconnection must only be called on the Handler thread");
        handler.removeMessages(1);
        synchronized (this.f41274i) {
            try {
                this.f41272g = true;
                ArrayList arrayList = this.f41267b;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = this.f41271f;
                int i12 = atomicInteger.get();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    AbstractC8910d.b bVar = (AbstractC8910d.b) it.next();
                    if (!this.f41270e || atomicInteger.get() != i12) {
                        break;
                    } else if (arrayList.contains(bVar)) {
                        bVar.onConnectionSuspended(i11);
                    }
                }
                this.f41268c.clear();
                this.f41272g = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public final void m49246e(ConnectionResult connectionResult) {
        Handler handler = this.f41273h;
        AbstractC13910m.m49328e(handler, "onConnectionFailure must only be called on the Handler thread");
        handler.removeMessages(1);
        synchronized (this.f41274i) {
            try {
                ArrayList arrayList = this.f41269d;
                ArrayList arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = this.f41271f;
                int i11 = atomicInteger.get();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    AbstractC8910d.c cVar = (AbstractC8910d.c) it.next();
                    if (this.f41270e && atomicInteger.get() == i11) {
                        if (arrayList.contains(cVar)) {
                            cVar.onConnectionFailed(connectionResult);
                        }
                    }
                    return;
                }
            } finally {
            }
        }
    }

    /* renamed from: f */
    public final void m49247f(AbstractC8910d.b bVar) {
        AbstractC13910m.m49335l(bVar);
        synchronized (this.f41274i) {
            try {
                ArrayList arrayList = this.f41267b;
                if (arrayList.contains(bVar)) {
                    new StringBuilder(String.valueOf(bVar).length() + 62);
                } else {
                    arrayList.add(bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.f41266a.mo14814b()) {
            Handler handler = this.f41273h;
            handler.sendMessage(handler.obtainMessage(1, bVar));
        }
    }

    /* renamed from: g */
    public final void m49248g(AbstractC8910d.c cVar) {
        AbstractC13910m.m49335l(cVar);
        synchronized (this.f41274i) {
            try {
                ArrayList arrayList = this.f41269d;
                if (arrayList.contains(cVar)) {
                    new StringBuilder(String.valueOf(cVar).length() + 67);
                } else {
                    arrayList.add(cVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: h */
    public final void m49249h(AbstractC8910d.c cVar) {
        AbstractC13910m.m49335l(cVar);
        synchronized (this.f41274i) {
            try {
                if (!this.f41269d.remove(cVar)) {
                    new StringBuilder(String.valueOf(cVar).length() + 57);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i11 = message.what;
        if (i11 != 1) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 34);
            sb2.append("Don't know how to handle message: ");
            sb2.append(i11);
            Log.wtf("GmsClientEvents", sb2.toString(), new Exception());
            return false;
        }
        AbstractC8910d.b bVar = (AbstractC8910d.b) message.obj;
        synchronized (this.f41274i) {
            try {
                if (this.f41270e && this.f41266a.mo14814b() && this.f41267b.contains(bVar)) {
                    bVar.onConnected(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
