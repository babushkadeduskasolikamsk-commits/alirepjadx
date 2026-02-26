package b00;

import a00.C0013d;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC8910d;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC8917a;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.zabs;
import d00.AbstractC13910m;
import d00.C13881c0;
import d00.C13883d;
import d00.InterfaceC13878b0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import n00.AbstractC19271e;

/* renamed from: b00.s0 */
/* loaded from: classes5.dex */
public final class C3203s0 extends AbstractC8910d implements InterfaceC3176l1 {

    /* renamed from: b */
    public final Lock f11535b;

    /* renamed from: c */
    public final C13881c0 f11536c;

    /* renamed from: e */
    public final int f11538e;

    /* renamed from: f */
    public final Context f11539f;

    /* renamed from: g */
    public final Looper f11540g;

    /* renamed from: i */
    public volatile boolean f11542i;

    /* renamed from: j */
    public long f11543j;

    /* renamed from: k */
    public long f11544k;

    /* renamed from: l */
    public final HandlerC3195q0 f11545l;

    /* renamed from: m */
    public final C0013d f11546m;

    /* renamed from: n */
    public zabs f11547n;

    /* renamed from: o */
    public final Map f11548o;

    /* renamed from: p */
    public Set f11549p;

    /* renamed from: q */
    public final C13883d f11550q;

    /* renamed from: r */
    public final Map f11551r;

    /* renamed from: s */
    public final C8907a.a f11552s;

    /* renamed from: t */
    public final C3174l f11553t;

    /* renamed from: u */
    public final ArrayList f11554u;

    /* renamed from: v */
    public Integer f11555v;

    /* renamed from: w */
    public Set f11556w;

    /* renamed from: x */
    public final C3141c2 f11557x;

    /* renamed from: y */
    public final InterfaceC13878b0 f11558y;

    /* renamed from: d */
    public InterfaceC3180m1 f11537d = null;

    /* renamed from: h */
    public final Queue f11541h = new LinkedList();

    public C3203s0(Context context, Lock lock, Looper looper, C13883d c13883d, C0013d c0013d, C8907a.a aVar, Map map, List list, List list2, Map map2, int i11, int i12, ArrayList arrayList) {
        this.f11543j = true != AbstractC19271e.m61913a() ? 120000L : 10000L;
        this.f11544k = 5000L;
        this.f11549p = new HashSet();
        this.f11553t = new C3174l();
        this.f11555v = null;
        this.f11556w = null;
        C3191p0 c3191p0 = new C3191p0(this);
        this.f11558y = c3191p0;
        this.f11539f = context;
        this.f11535b = lock;
        this.f11536c = new C13881c0(looper, c3191p0);
        this.f11540g = looper;
        this.f11545l = new HandlerC3195q0(this, looper);
        this.f11546m = c0013d;
        this.f11538e = i11;
        if (i11 >= 0) {
            this.f11555v = Integer.valueOf(i12);
        }
        this.f11551r = map;
        this.f11548o = map2;
        this.f11554u = arrayList;
        this.f11557x = new C3141c2();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f11536c.m49247f((AbstractC8910d.b) it.next());
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            this.f11536c.m49248g((AbstractC8910d.c) it2.next());
        }
        this.f11550q = c13883d;
        this.f11552s = aVar;
    }

    /* renamed from: r */
    public static int m14817r(Iterable iterable, boolean z11) {
        Iterator it = iterable.iterator();
        boolean zMo34030k = false;
        boolean zMo34024c = false;
        while (it.hasNext()) {
            C8907a.f fVar = (C8907a.f) it.next();
            zMo34030k |= fVar.mo34030k();
            zMo34024c |= fVar.mo34024c();
        }
        if (zMo34030k) {
            return (zMo34024c && z11) ? 2 : 1;
        }
        return 3;
    }

    /* renamed from: s */
    public static String m14818s(int i11) {
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? "UNKNOWN" : "SIGN_IN_MODE_NONE" : "SIGN_IN_MODE_OPTIONAL" : "SIGN_IN_MODE_REQUIRED";
    }

    @Override // b00.InterfaceC3176l1
    /* renamed from: a */
    public final void mo14752a(Bundle bundle) {
        while (true) {
            Queue queue = this.f11541h;
            if (queue.isEmpty()) {
                this.f11536c.m49244c(bundle);
                return;
            }
            mo14732g((AbstractC8917a) queue.remove());
        }
    }

    @Override // b00.InterfaceC3176l1
    /* renamed from: b */
    public final void mo14753b(ConnectionResult connectionResult) {
        if (!this.f11546m.m36k(this.f11539f, connectionResult.m33986i())) {
            m14827p();
        }
        if (this.f11542i) {
            return;
        }
        C13881c0 c13881c0 = this.f11536c;
        c13881c0.m49246e(connectionResult);
        c13881c0.m49242a();
    }

    @Override // b00.InterfaceC3176l1
    /* renamed from: c */
    public final void mo14754c(int i11, boolean z11) {
        if (i11 == 1) {
            if (!z11 && !this.f11542i) {
                this.f11542i = true;
                if (this.f11547n == null && !AbstractC19271e.m61913a()) {
                    try {
                        this.f11547n = this.f11546m.m24x(this.f11539f.getApplicationContext(), new C3199r0(this));
                    } catch (SecurityException unused) {
                    }
                }
                HandlerC3195q0 handlerC3195q0 = this.f11545l;
                handlerC3195q0.sendMessageDelayed(handlerC3195q0.obtainMessage(1), this.f11543j);
                handlerC3195q0.sendMessageDelayed(handlerC3195q0.obtainMessage(2), this.f11544k);
            }
            i11 = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.f11557x.f11383a.toArray(new BasePendingResult[0])) {
            basePendingResult.m34073f(C3141c2.f11382c);
        }
        C13881c0 c13881c0 = this.f11536c;
        c13881c0.m49245d(i11);
        c13881c0.m49242a();
        if (i11 == 2) {
            m14832w();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC8910d
    /* renamed from: d */
    public final void mo14819d() {
        Lock lock = this.f11535b;
        lock.lock();
        try {
            int i11 = 2;
            boolean z11 = false;
            if (this.f11538e >= 0) {
                AbstractC13910m.m49340q(this.f11555v != null, "Sign-in mode should have been set explicitly by auto-manage.");
            } else {
                Integer num = this.f11555v;
                if (num == null) {
                    this.f11555v = Integer.valueOf(m14817r(this.f11548o.values(), false));
                } else if (num.intValue() == 2) {
                    throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
            }
            int iIntValue = ((Integer) AbstractC13910m.m49335l(this.f11555v)).intValue();
            lock.lock();
            try {
                if (iIntValue != 3 && iIntValue != 1) {
                    if (iIntValue != 2) {
                        i11 = iIntValue;
                    }
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 22);
                    sb2.append("Illegal sign-in mode: ");
                    sb2.append(i11);
                    AbstractC13910m.m49325b(z11, sb2.toString());
                    m14831v(i11);
                    m14832w();
                    this.f11535b.unlock();
                    return;
                }
                i11 = iIntValue;
                StringBuilder sb22 = new StringBuilder(String.valueOf(i11).length() + 22);
                sb22.append("Illegal sign-in mode: ");
                sb22.append(i11);
                AbstractC13910m.m49325b(z11, sb22.toString());
                m14831v(i11);
                m14832w();
                this.f11535b.unlock();
                return;
            } finally {
                this.f11535b.unlock();
            }
            z11 = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC8910d
    /* renamed from: e */
    public final void mo14820e() {
        Lock lock = this.f11535b;
        lock.lock();
        try {
            this.f11557x.m14621b();
            InterfaceC3180m1 interfaceC3180m1 = this.f11537d;
            if (interfaceC3180m1 != null) {
                interfaceC3180m1.mo14761e();
            }
            this.f11553t.m14751c();
            Queue<AbstractC8917a> queue = this.f11541h;
            for (AbstractC8917a abstractC8917a : queue) {
                abstractC8917a.m34081o(null);
                abstractC8917a.m34072d();
            }
            queue.clear();
            if (this.f11537d != null) {
                m14827p();
                this.f11536c.m49242a();
            }
            lock.unlock();
        } catch (Throwable th2) {
            this.f11535b.unlock();
            throw th2;
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC8910d
    /* renamed from: f */
    public final void mo14821f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mContext=").println(this.f11539f);
        printWriter.append((CharSequence) str).append("mResuming=").print(this.f11542i);
        printWriter.append(" mWorkQueue.size()=").print(this.f11541h.size());
        printWriter.append(" mUnconsumedApiCalls.size()=").println(this.f11557x.f11383a.size());
        InterfaceC3180m1 interfaceC3180m1 = this.f11537d;
        if (interfaceC3180m1 != null) {
            interfaceC3180m1.mo14757a(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC8910d
    /* renamed from: g */
    public final AbstractC8917a mo14732g(AbstractC8917a abstractC8917a) {
        Map map = this.f11548o;
        C8907a c8907aM34083q = abstractC8917a.m34083q();
        boolean zContainsKey = map.containsKey(abstractC8917a.m34084r());
        String strM34018d = c8907aM34083q != null ? c8907aM34083q.m34018d() : "the API";
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM34018d).length() + 65);
        sb2.append("GoogleApiClient is not configured to use ");
        sb2.append(strM34018d);
        sb2.append(" required for this call.");
        AbstractC13910m.m49325b(zContainsKey, sb2.toString());
        Lock lock = this.f11535b;
        lock.lock();
        try {
            InterfaceC3180m1 interfaceC3180m1 = this.f11537d;
            if (interfaceC3180m1 == null) {
                throw new IllegalStateException("GoogleApiClient is not connected yet.");
            }
            if (!this.f11542i) {
                return interfaceC3180m1.mo14759c(abstractC8917a);
            }
            Queue queue = this.f11541h;
            queue.add(abstractC8917a);
            while (!queue.isEmpty()) {
                AbstractC8917a abstractC8917a2 = (AbstractC8917a) queue.remove();
                this.f11557x.m14620a(abstractC8917a2);
                abstractC8917a2.m34088v(Status.f28135h);
            }
            lock.unlock();
            return abstractC8917a;
        } finally {
            this.f11535b.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC8910d
    /* renamed from: i */
    public final Looper mo14733i() {
        return this.f11540g;
    }

    @Override // com.google.android.gms.common.api.AbstractC8910d
    /* renamed from: j */
    public final boolean mo14822j(InterfaceC3194q interfaceC3194q) {
        InterfaceC3180m1 interfaceC3180m1 = this.f11537d;
        return interfaceC3180m1 != null && interfaceC3180m1.mo14760d(interfaceC3194q);
    }

    @Override // com.google.android.gms.common.api.AbstractC8910d
    /* renamed from: k */
    public final void mo14823k() {
        InterfaceC3180m1 interfaceC3180m1 = this.f11537d;
        if (interfaceC3180m1 != null) {
            interfaceC3180m1.mo14762f();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC8910d
    /* renamed from: l */
    public final void mo14824l(AbstractC8910d.c cVar) {
        this.f11536c.m49248g(cVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC8910d
    /* renamed from: m */
    public final void mo14825m(AbstractC8910d.c cVar) {
        this.f11536c.m49249h(cVar);
    }

    /* renamed from: o */
    public final boolean m14826o() {
        InterfaceC3180m1 interfaceC3180m1 = this.f11537d;
        return interfaceC3180m1 != null && interfaceC3180m1.mo14763g();
    }

    /* renamed from: p */
    public final boolean m14827p() {
        if (!this.f11542i) {
            return false;
        }
        this.f11542i = false;
        HandlerC3195q0 handlerC3195q0 = this.f11545l;
        handlerC3195q0.removeMessages(2);
        handlerC3195q0.removeMessages(1);
        zabs zabsVar = this.f11547n;
        if (zabsVar != null) {
            zabsVar.m34090b();
            this.f11547n = null;
        }
        return true;
    }

    /* renamed from: q */
    public final String m14828q() {
        StringWriter stringWriter = new StringWriter();
        mo14821f("", null, new PrintWriter(stringWriter), null);
        return stringWriter.toString();
    }

    /* renamed from: t */
    public final /* synthetic */ void m14829t() {
        this.f11535b.lock();
        try {
            if (this.f11542i) {
                m14832w();
            }
        } finally {
            this.f11535b.unlock();
        }
    }

    /* renamed from: u */
    public final /* synthetic */ void m14830u() {
        this.f11535b.lock();
        try {
            if (m14827p()) {
                m14832w();
            }
        } finally {
            this.f11535b.unlock();
        }
    }

    /* renamed from: v */
    public final void m14831v(int i11) {
        C3203s0 c3203s0;
        Integer num = this.f11555v;
        if (num == null) {
            this.f11555v = Integer.valueOf(i11);
        } else if (num.intValue() != i11) {
            String strM14818s = m14818s(this.f11555v.intValue());
            String strM14818s2 = m14818s(i11);
            StringBuilder sb2 = new StringBuilder(strM14818s2.length() + 51 + strM14818s.length());
            sb2.append("Cannot use sign-in mode: ");
            sb2.append(strM14818s2);
            sb2.append(". Mode was already set to ");
            sb2.append(strM14818s);
            throw new IllegalStateException(sb2.toString());
        }
        if (this.f11537d != null) {
            return;
        }
        Map map = this.f11548o;
        boolean zMo34030k = false;
        boolean zMo34024c = false;
        for (C8907a.f fVar : map.values()) {
            zMo34030k |= fVar.mo34030k();
            zMo34024c |= fVar.mo34024c();
        }
        int iIntValue = this.f11555v.intValue();
        if (iIntValue == 1) {
            c3203s0 = this;
            if (!zMo34030k) {
                throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
            }
            if (zMo34024c) {
                throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
        } else {
            if (iIntValue == 2 && zMo34030k) {
                this.f11537d = C3217v2.m14851m(this.f11539f, this, this.f11535b, this.f11540g, this.f11546m, map, this.f11550q, this.f11551r, this.f11552s, this.f11554u);
                return;
            }
            c3203s0 = this;
        }
        c3203s0.f11537d = new C3219w0(c3203s0.f11539f, c3203s0, c3203s0.f11535b, c3203s0.f11540g, c3203s0.f11546m, map, c3203s0.f11550q, c3203s0.f11551r, c3203s0.f11552s, c3203s0.f11554u, this);
    }

    /* renamed from: w */
    public final void m14832w() {
        this.f11536c.m49243b();
        ((InterfaceC3180m1) AbstractC13910m.m49335l(this.f11537d)).mo14758b();
    }
}
