package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.alibaba.wireless.security.SecExceptionCode;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.material.snackbar.a */
/* loaded from: classes5.dex */
public class C11053a {

    /* renamed from: e */
    public static C11053a f34329e;

    /* renamed from: a */
    public final Object f34330a = new Object();

    /* renamed from: b */
    public final Handler f34331b = new Handler(Looper.getMainLooper(), new a());

    /* renamed from: c */
    public c f34332c;

    /* renamed from: d */
    public c f34333d;

    /* renamed from: com.google.android.material.snackbar.a$a */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            C11053a.this.m39857d((c) message.obj);
            return true;
        }
    }

    /* renamed from: com.google.android.material.snackbar.a$b */
    public interface b {
        /* renamed from: d */
        void mo39829d();

        /* renamed from: e */
        void mo39830e(int i11);
    }

    /* renamed from: com.google.android.material.snackbar.a$c */
    public static class c {

        /* renamed from: a */
        public final WeakReference f34335a;

        /* renamed from: b */
        public int f34336b;

        /* renamed from: c */
        public boolean f34337c;

        public c(int i11, b bVar) {
            this.f34335a = new WeakReference(bVar);
            this.f34336b = i11;
        }

        /* renamed from: a */
        public boolean m39868a(b bVar) {
            return bVar != null && this.f34335a.get() == bVar;
        }
    }

    /* renamed from: c */
    public static C11053a m39854c() {
        if (f34329e == null) {
            f34329e = new C11053a();
        }
        return f34329e;
    }

    /* renamed from: a */
    public final boolean m39855a(c cVar, int i11) {
        b bVar = (b) cVar.f34335a.get();
        if (bVar == null) {
            return false;
        }
        this.f34331b.removeCallbacksAndMessages(cVar);
        bVar.mo39830e(i11);
        return true;
    }

    /* renamed from: b */
    public void m39856b(b bVar, int i11) {
        synchronized (this.f34330a) {
            try {
                if (m39859f(bVar)) {
                    m39855a(this.f34332c, i11);
                } else if (m39860g(bVar)) {
                    m39855a(this.f34333d, i11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public void m39857d(c cVar) {
        synchronized (this.f34330a) {
            try {
                if (this.f34332c == cVar || this.f34333d == cVar) {
                    m39855a(cVar, 2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public boolean m39858e(b bVar) {
        boolean z11;
        synchronized (this.f34330a) {
            try {
                z11 = m39859f(bVar) || m39860g(bVar);
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: f */
    public final boolean m39859f(b bVar) {
        c cVar = this.f34332c;
        return cVar != null && cVar.m39868a(bVar);
    }

    /* renamed from: g */
    public final boolean m39860g(b bVar) {
        c cVar = this.f34333d;
        return cVar != null && cVar.m39868a(bVar);
    }

    /* renamed from: h */
    public void m39861h(b bVar) {
        synchronized (this.f34330a) {
            try {
                if (m39859f(bVar)) {
                    this.f34332c = null;
                    if (this.f34333d != null) {
                        m39867n();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public void m39862i(b bVar) {
        synchronized (this.f34330a) {
            try {
                if (m39859f(bVar)) {
                    m39865l(this.f34332c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: j */
    public void m39863j(b bVar) {
        synchronized (this.f34330a) {
            try {
                if (m39859f(bVar)) {
                    c cVar = this.f34332c;
                    if (!cVar.f34337c) {
                        cVar.f34337c = true;
                        this.f34331b.removeCallbacksAndMessages(cVar);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: k */
    public void m39864k(b bVar) {
        synchronized (this.f34330a) {
            try {
                if (m39859f(bVar)) {
                    c cVar = this.f34332c;
                    if (cVar.f34337c) {
                        cVar.f34337c = false;
                        m39865l(cVar);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: l */
    public final void m39865l(c cVar) {
        int i11 = cVar.f34336b;
        if (i11 == -2) {
            return;
        }
        if (i11 <= 0) {
            i11 = i11 == -1 ? SecExceptionCode.SEC_ERROR_SIMULATORDETECT : 2750;
        }
        this.f34331b.removeCallbacksAndMessages(cVar);
        Handler handler = this.f34331b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i11);
    }

    /* renamed from: m */
    public void m39866m(int i11, b bVar) {
        synchronized (this.f34330a) {
            try {
                if (m39859f(bVar)) {
                    c cVar = this.f34332c;
                    cVar.f34336b = i11;
                    this.f34331b.removeCallbacksAndMessages(cVar);
                    m39865l(this.f34332c);
                    return;
                }
                if (m39860g(bVar)) {
                    this.f34333d.f34336b = i11;
                } else {
                    this.f34333d = new c(i11, bVar);
                }
                c cVar2 = this.f34332c;
                if (cVar2 == null || !m39855a(cVar2, 4)) {
                    this.f34332c = null;
                    m39867n();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: n */
    public final void m39867n() {
        c cVar = this.f34333d;
        if (cVar != null) {
            this.f34332c = cVar;
            this.f34333d = null;
            b bVar = (b) cVar.f34335a.get();
            if (bVar != null) {
                bVar.mo39829d();
            } else {
                this.f34332c = null;
            }
        }
    }
}
