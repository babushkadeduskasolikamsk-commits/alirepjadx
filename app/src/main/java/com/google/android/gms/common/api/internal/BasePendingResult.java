package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.support.v4.media.AbstractC0272a;
import android.util.Log;
import android.util.Pair;
import b00.C3136b2;
import b00.C3193p2;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.AbstractC8910d;
import com.google.android.gms.common.api.AbstractC8912f;
import com.google.android.gms.common.api.InterfaceC8914h;
import com.google.android.gms.common.api.Status;
import d00.AbstractC13910m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import y00.HandlerC23096i;

@KeepForSdk
@KeepName
/* loaded from: classes5.dex */
public abstract class BasePendingResult<R extends InterfaceC8914h> extends AbstractC8912f {

    /* renamed from: m */
    public static final ThreadLocal f28184m = new C3193p2();

    /* renamed from: b */
    public final HandlerC8916a f28186b;

    /* renamed from: c */
    public final WeakReference f28187c;

    /* renamed from: g */
    public InterfaceC8914h f28191g;

    /* renamed from: h */
    public Status f28192h;

    /* renamed from: i */
    public volatile boolean f28193i;

    /* renamed from: j */
    public boolean f28194j;

    /* renamed from: k */
    public boolean f28195k;

    /* renamed from: a */
    public final Object f28185a = new Object();

    /* renamed from: d */
    public final CountDownLatch f28188d = new CountDownLatch(1);

    /* renamed from: e */
    public final ArrayList f28189e = new ArrayList();

    /* renamed from: f */
    public final AtomicReference f28190f = new AtomicReference();

    /* renamed from: l */
    public boolean f28196l = false;

    /* renamed from: com.google.android.gms.common.api.internal.BasePendingResult$a */
    public static class HandlerC8916a extends HandlerC23096i {
        public HandlerC8916a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i11 = message.what;
            if (i11 == 1) {
                Pair pair = (Pair) message.obj;
                AbstractC0272a.m854a(pair.first);
                InterfaceC8914h interfaceC8914h = (InterfaceC8914h) pair.second;
                try {
                    throw null;
                } catch (RuntimeException e11) {
                    BasePendingResult.m34071n(interfaceC8914h);
                    throw e11;
                }
            }
            if (i11 == 2) {
                ((BasePendingResult) message.obj).m34073f(Status.f28136i);
                return;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 34);
            sb2.append("Don't know how to handle message: ");
            sb2.append(i11);
            Log.wtf("BasePendingResult", sb2.toString(), new Exception());
        }
    }

    public BasePendingResult(AbstractC8910d abstractC8910d) {
        this.f28186b = new HandlerC8916a(abstractC8910d != null ? abstractC8910d.mo14733i() : Looper.getMainLooper());
        this.f28187c = new WeakReference(abstractC8910d);
    }

    /* renamed from: n */
    public static void m34071n(InterfaceC8914h interfaceC8914h) {
    }

    @Override // com.google.android.gms.common.api.AbstractC8912f
    /* renamed from: b */
    public final void mo34067b(AbstractC8912f.a aVar) {
        AbstractC13910m.m49325b(aVar != null, "Callback cannot be null.");
        synchronized (this.f28185a) {
            try {
                if (m34075h()) {
                    aVar.mo14876a(this.f28192h);
                } else {
                    this.f28189e.add(aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC8912f
    /* renamed from: c */
    public final InterfaceC8914h mo34068c(long j11, TimeUnit timeUnit) {
        if (j11 > 0) {
            AbstractC13910m.m49334k("await must not be called on the UI thread when time is greater than zero.");
        }
        AbstractC13910m.m49340q(!this.f28193i, "Result has already been consumed.");
        AbstractC13910m.m49340q(true, "Cannot await if then() has been called.");
        try {
            if (!this.f28188d.await(j11, timeUnit)) {
                m34073f(Status.f28136i);
            }
        } catch (InterruptedException unused) {
            m34073f(Status.f28134g);
        }
        AbstractC13910m.m49340q(m34075h(), "Result is not ready.");
        return m34077j();
    }

    /* renamed from: d */
    public void m34072d() {
        synchronized (this.f28185a) {
            try {
                if (!this.f28194j && !this.f28193i) {
                    m34071n(this.f28191g);
                    this.f28194j = true;
                    m34078k(mo14833e(Status.f28137j));
                }
            } finally {
            }
        }
    }

    /* renamed from: e */
    public abstract InterfaceC8914h mo14833e(Status status);

    /* renamed from: f */
    public final void m34073f(Status status) {
        synchronized (this.f28185a) {
            try {
                if (!m34075h()) {
                    m34076i(mo14833e(status));
                    this.f28195k = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public final boolean m34074g() {
        boolean z11;
        synchronized (this.f28185a) {
            z11 = this.f28194j;
        }
        return z11;
    }

    /* renamed from: h */
    public final boolean m34075h() {
        return this.f28188d.getCount() == 0;
    }

    /* renamed from: i */
    public final void m34076i(InterfaceC8914h interfaceC8914h) {
        synchronized (this.f28185a) {
            try {
                if (this.f28195k || this.f28194j) {
                    m34071n(interfaceC8914h);
                    return;
                }
                m34075h();
                AbstractC13910m.m49340q(!m34075h(), "Results have already been set");
                AbstractC13910m.m49340q(!this.f28193i, "Result has already been consumed");
                m34078k(interfaceC8914h);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: j */
    public final InterfaceC8914h m34077j() {
        InterfaceC8914h interfaceC8914h;
        synchronized (this.f28185a) {
            AbstractC13910m.m49340q(!this.f28193i, "Result has already been consumed.");
            AbstractC13910m.m49340q(m34075h(), "Result is not ready.");
            interfaceC8914h = this.f28191g;
            this.f28191g = null;
            this.f28193i = true;
        }
        C3136b2 c3136b2 = (C3136b2) this.f28190f.getAndSet(null);
        if (c3136b2 != null) {
            c3136b2.f11371a.f11383a.remove(this);
        }
        return (InterfaceC8914h) AbstractC13910m.m49335l(interfaceC8914h);
    }

    /* renamed from: k */
    public final void m34078k(InterfaceC8914h interfaceC8914h) {
        this.f28191g = interfaceC8914h;
        this.f28192h = interfaceC8914h.getStatus();
        this.f28188d.countDown();
        ArrayList arrayList = this.f28189e;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((AbstractC8912f.a) arrayList.get(i11)).mo14876a(this.f28192h);
        }
        arrayList.clear();
    }

    /* renamed from: l */
    public final boolean m34079l() {
        boolean zM34074g;
        synchronized (this.f28185a) {
            try {
                if (((AbstractC8910d) this.f28187c.get()) == null || !this.f28196l) {
                    m34072d();
                }
                zM34074g = m34074g();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zM34074g;
    }

    /* renamed from: m */
    public final void m34080m() {
        boolean z11 = true;
        if (!this.f28196l && !((Boolean) f28184m.get()).booleanValue()) {
            z11 = false;
        }
        this.f28196l = z11;
    }

    /* renamed from: o */
    public final void m34081o(C3136b2 c3136b2) {
        this.f28190f.set(c3136b2);
    }
}
