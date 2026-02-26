package b00;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.support.v4.media.AbstractC0272a;
import android.util.Log;
import androidx.collection.C1377a;
import b00.C3170k;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.AbstractC8909c;
import com.google.android.gms.common.api.AbstractC8910d;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import f00.C14338e;
import i10.C15270j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import n00.AbstractC19268b;
import p315j$.util.Objects;
import p764y.C23082f;

/* renamed from: b00.d1 */
/* loaded from: classes.dex */
public final class C3144d1 implements AbstractC8910d.b, AbstractC8910d.c, InterfaceC3201r2 {

    /* renamed from: a */
    public final Queue f11386a;

    /* renamed from: g */
    public final C8907a.f f11387g;

    /* renamed from: h */
    public final C3133b f11388h;

    /* renamed from: i */
    public final C3222x f11389i;

    /* renamed from: j */
    public final Set f11390j;

    /* renamed from: k */
    public final Map f11391k;

    /* renamed from: l */
    public final int f11392l;

    /* renamed from: m */
    public final BinderC3232z1 f11393m;

    /* renamed from: n */
    public boolean f11394n;

    /* renamed from: o */
    public final List f11395o;

    /* renamed from: p */
    public ConnectionResult f11396p;

    /* renamed from: q */
    public int f11397q;

    /* renamed from: r */
    public final /* synthetic */ C3150f f11398r;

    public C3144d1(C3150f c3150f, AbstractC8909c abstractC8909c) {
        Objects.requireNonNull(c3150f);
        this.f11398r = c3150f;
        this.f11386a = new LinkedList();
        this.f11390j = new HashSet();
        this.f11391k = new HashMap();
        this.f11395o = new ArrayList();
        this.f11396p = null;
        this.f11397q = 0;
        C8907a.f fVarM34053v = abstractC8909c.m34053v(c3150f.m14685g().getLooper(), this);
        this.f11387g = fVarM34053v;
        this.f11388h = abstractC8909c.mo34040a();
        this.f11389i = new C3222x();
        this.f11392l = abstractC8909c.m34054w();
        if (fVarM34053v.mo34030k()) {
            this.f11393m = abstractC8909c.m34055x(c3150f.m14679H(), c3150f.m14685g());
        } else {
            this.f11393m = null;
        }
    }

    /* renamed from: A */
    public final void m14623A() {
        C3150f c3150f = this.f11398r;
        AbstractC13910m.m49327d(c3150f.m14685g());
        C8907a.f fVar = this.f11387g;
        if (fVar.m34023b() || fVar.m34026f()) {
            return;
        }
        try {
            int iM49267a = c3150f.m14681c().m49267a(c3150f.m14679H(), fVar);
            if (iM49267a != 0) {
                ConnectionResult connectionResult = new ConnectionResult(iM49267a, null);
                new StringBuilder(this.f11387g.getClass().getName().length() + 35 + connectionResult.toString().length());
                m14650q(connectionResult, null);
                return;
            }
            C3156g1 c3156g1 = new C3156g1(c3150f, fVar, this.f11388h);
            if (fVar.mo34030k()) {
                ((BinderC3232z1) AbstractC13910m.m49335l(this.f11393m)).m14890C2(c3156g1);
            }
            try {
                fVar.m34037s(c3156g1);
            } catch (SecurityException e11) {
                m14650q(new ConnectionResult(10), e11);
            }
        } catch (IllegalStateException e12) {
            m14650q(new ConnectionResult(10), e12);
        }
    }

    /* renamed from: B */
    public final boolean m14624B() {
        return this.f11387g.mo34030k();
    }

    /* renamed from: C */
    public final int m14625C() {
        return this.f11392l;
    }

    /* renamed from: D */
    public final int m14626D() {
        return this.f11397q;
    }

    /* renamed from: E */
    public final void m14627E() {
        this.f11397q++;
    }

    /* renamed from: I */
    public final /* synthetic */ void m14631I(C3148e1 c3148e1) {
        if (this.f11395o.contains(c3148e1) && !this.f11394n) {
            if (this.f11387g.m34023b()) {
                m14639f();
            } else {
                m14623A();
            }
        }
    }

    /* renamed from: J */
    public final /* synthetic */ void m14632J(C3148e1 c3148e1) {
        Feature[] featureArrMo14703f;
        if (this.f11395o.remove(c3148e1)) {
            C3150f c3150f = this.f11398r;
            c3150f.m14685g().removeMessages(15, c3148e1);
            c3150f.m14685g().removeMessages(16, c3148e1);
            Feature featureM14667b = c3148e1.m14667b();
            Queue<AbstractC3165i2> queue = this.f11386a;
            ArrayList arrayList = new ArrayList(queue.size());
            for (AbstractC3165i2 abstractC3165i2 : queue) {
                if ((abstractC3165i2 instanceof AbstractC3196q1) && (featureArrMo14703f = ((AbstractC3196q1) abstractC3165i2).mo14703f(this)) != null && AbstractC19268b.m61901b(featureArrMo14703f, featureM14667b)) {
                    arrayList.add(abstractC3165i2);
                }
            }
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                AbstractC3165i2 abstractC3165i22 = (AbstractC3165i2) arrayList.get(i11);
                queue.remove(abstractC3165i22);
                abstractC3165i22.mo14661b(new UnsupportedApiCallException(featureM14667b));
            }
        }
    }

    /* renamed from: K */
    public final /* synthetic */ C8907a.f m14633K() {
        return this.f11387g;
    }

    /* renamed from: a */
    public final /* synthetic */ C3133b m14634a() {
        return this.f11388h;
    }

    /* renamed from: b */
    public final /* synthetic */ boolean m14635b() {
        return this.f11394n;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void m14628F() {
        m14656w();
        m14647n(ConnectionResult.f28102e);
        m14644k();
        Iterator it = this.f11391k.values().iterator();
        while (it.hasNext()) {
            AbstractC3182n abstractC3182n = ((C3204s1) it.next()).f11559a;
            if (m14648o(abstractC3182n.m14766c()) != null) {
                it.remove();
            } else {
                try {
                    abstractC3182n.mo14767d(this.f11387g, new C15270j());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    this.f11387g.mo34025e("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException e11) {
                    e = e11;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                } catch (RuntimeException e12) {
                    e = e12;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                }
            }
        }
        m14639f();
        m14645l();
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void m14629G(int i11) {
        m14656w();
        this.f11394n = true;
        this.f11389i.m14881e(i11, this.f11387g.m34036r());
        C3133b c3133b = this.f11388h;
        C3150f c3150f = this.f11398r;
        c3150f.m14685g().sendMessageDelayed(Message.obtain(c3150f.m14685g(), 9, c3133b), 5000L);
        c3150f.m14685g().sendMessageDelayed(Message.obtain(c3150f.m14685g(), 11, c3133b), 120000L);
        c3150f.m14681c().m49269c();
        Iterator it = this.f11391k.values().iterator();
        while (it.hasNext()) {
            ((C3204s1) it.next()).f11561c.run();
        }
    }

    /* renamed from: e */
    public final boolean m14638e(ConnectionResult connectionResult) {
        synchronized (C3150f.f11408r) {
            try {
                C3150f c3150f = this.f11398r;
                if (c3150f.m14683e() == null || !c3150f.m14684f().contains(this.f11388h)) {
                    return false;
                }
                c3150f.m14683e().m14811q(connectionResult, this.f11392l);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public final void m14639f() {
        Queue queue = this.f11386a;
        ArrayList arrayList = new ArrayList(queue);
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC3165i2 abstractC3165i2 = (AbstractC3165i2) arrayList.get(i11);
            if (!this.f11387g.m34023b()) {
                return;
            }
            if (m14640g(abstractC3165i2)) {
                queue.remove(abstractC3165i2);
            }
        }
    }

    /* renamed from: g */
    public final boolean m14640g(AbstractC3165i2 abstractC3165i2) {
        if (!(abstractC3165i2 instanceof AbstractC3196q1)) {
            m14641h(abstractC3165i2);
            return true;
        }
        AbstractC3196q1 abstractC3196q1 = (AbstractC3196q1) abstractC3165i2;
        Feature featureM14648o = m14648o(abstractC3196q1.mo14703f(this));
        if (featureM14648o == null) {
            m14641h(abstractC3165i2);
            return true;
        }
        String name = this.f11387g.getClass().getName();
        String name2 = featureM14648o.getName();
        long jM33990i = featureM14648o.m33990i();
        int length = name.length();
        new StringBuilder(length + 53 + String.valueOf(name2).length() + 2 + String.valueOf(jM33990i).length() + 2);
        C3150f c3150f = this.f11398r;
        if (!c3150f.m14686h() || !abstractC3196q1.mo14704g(this)) {
            abstractC3196q1.mo14661b(new UnsupportedApiCallException(featureM14648o));
            return true;
        }
        C3148e1 c3148e1 = new C3148e1(this.f11388h, featureM14648o, null);
        List list = this.f11395o;
        int iIndexOf = list.indexOf(c3148e1);
        if (iIndexOf >= 0) {
            C3148e1 c3148e12 = (C3148e1) list.get(iIndexOf);
            c3150f.m14685g().removeMessages(15, c3148e12);
            c3150f.m14685g().sendMessageDelayed(Message.obtain(c3150f.m14685g(), 15, c3148e12), 5000L);
            return false;
        }
        list.add(c3148e1);
        c3150f.m14685g().sendMessageDelayed(Message.obtain(c3150f.m14685g(), 15, c3148e1), 5000L);
        c3150f.m14685g().sendMessageDelayed(Message.obtain(c3150f.m14685g(), 16, c3148e1), 120000L);
        ConnectionResult connectionResult = new ConnectionResult(2, null);
        if (m14638e(connectionResult)) {
            String name3 = featureM14648o.getName();
            long jM33990i2 = featureM14648o.m33990i();
            new StringBuilder(String.valueOf(name3).length() + 61 + String.valueOf(jM33990i2).length());
            return false;
        }
        if (!c3150f.m14702z(connectionResult, this.f11392l)) {
            return false;
        }
        String name4 = featureM14648o.getName();
        long jM33990i3 = featureM14648o.m33990i();
        new StringBuilder(String.valueOf(name4).length() + 55 + String.valueOf(jM33990i3).length());
        return false;
    }

    /* renamed from: h */
    public final void m14641h(AbstractC3165i2 abstractC3165i2) {
        abstractC3165i2.mo14668c(this.f11389i, m14624B());
        try {
            abstractC3165i2.mo14662d(this);
        } catch (DeadObjectException unused) {
            onConnectionSuspended(1);
            this.f11387g.mo34025e("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    /* renamed from: i */
    public final void m14642i(Status status, Exception exc, boolean z11) {
        AbstractC13910m.m49327d(this.f11398r.m14685g());
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f11386a.iterator();
        while (it.hasNext()) {
            AbstractC3165i2 abstractC3165i2 = (AbstractC3165i2) it.next();
            if (!z11 || abstractC3165i2.f11450a == 2) {
                if (status != null) {
                    abstractC3165i2.mo14660a(status);
                } else {
                    abstractC3165i2.mo14661b(exc);
                }
                it.remove();
            }
        }
    }

    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final void m14630H(Status status) {
        AbstractC13910m.m49327d(this.f11398r.m14685g());
        m14642i(status, null, false);
    }

    /* renamed from: k */
    public final void m14644k() {
        if (this.f11394n) {
            C3150f c3150f = this.f11398r;
            C3133b c3133b = this.f11388h;
            c3150f.m14685g().removeMessages(11, c3133b);
            c3150f.m14685g().removeMessages(9, c3133b);
            this.f11394n = false;
        }
    }

    /* renamed from: l */
    public final void m14645l() {
        C3133b c3133b = this.f11388h;
        C3150f c3150f = this.f11398r;
        c3150f.m14685g().removeMessages(12, c3133b);
        c3150f.m14685g().sendMessageDelayed(c3150f.m14685g().obtainMessage(12, c3133b), c3150f.m14677E());
    }

    /* renamed from: m */
    public final boolean m14646m(boolean z11) {
        AbstractC13910m.m49327d(this.f11398r.m14685g());
        C8907a.f fVar = this.f11387g;
        if (!fVar.m34023b() || !this.f11391k.isEmpty()) {
            return false;
        }
        if (!this.f11389i.m14879c()) {
            fVar.mo34025e("Timing out service connection.");
            return true;
        }
        if (!z11) {
            return false;
        }
        m14645l();
        return false;
    }

    /* renamed from: n */
    public final void m14647n(ConnectionResult connectionResult) {
        Set set = this.f11390j;
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            set.clear();
            return;
        }
        AbstractC0272a.m854a(it.next());
        if (AbstractC13904k.m49313a(connectionResult, ConnectionResult.f28102e)) {
            this.f11387g.m34027g();
        }
        throw null;
    }

    /* renamed from: o */
    public final Feature m14648o(Feature[] featureArr) {
        if (featureArr != null && featureArr.length != 0) {
            Feature[] featureArrM34035q = this.f11387g.m34035q();
            if (featureArrM34035q == null) {
                featureArrM34035q = new Feature[0];
            }
            C1377a c1377a = new C1377a(featureArrM34035q.length);
            for (Feature feature : featureArrM34035q) {
                c1377a.put(feature.getName(), Long.valueOf(feature.m33990i()));
            }
            for (Feature feature2 : featureArr) {
                Long l11 = (Long) c1377a.get(feature2.getName());
                if (l11 == null || l11.longValue() < feature2.m33990i()) {
                    return feature2;
                }
            }
        }
        return null;
    }

    @Override // b00.InterfaceC3146e
    public final void onConnected(Bundle bundle) {
        C3150f c3150f = this.f11398r;
        if (Looper.myLooper() == c3150f.m14685g().getLooper()) {
            m14628F();
        } else {
            c3150f.m14685g().post(new RunnableC3231z0(this));
        }
    }

    @Override // b00.InterfaceC3178m
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        m14650q(connectionResult, null);
    }

    @Override // b00.InterfaceC3146e
    public final void onConnectionSuspended(int i11) {
        C3150f c3150f = this.f11398r;
        if (Looper.myLooper() == c3150f.m14685g().getLooper()) {
            m14629G(i11);
        } else {
            c3150f.m14685g().post(new RunnableC3130a1(this, i11));
        }
    }

    /* renamed from: p */
    public final void m14649p(ConnectionResult connectionResult) {
        AbstractC13910m.m49327d(this.f11398r.m14685g());
        C8907a.f fVar = this.f11387g;
        String name = fVar.getClass().getName();
        String strValueOf = String.valueOf(connectionResult);
        StringBuilder sb2 = new StringBuilder(name.length() + 25 + strValueOf.length());
        sb2.append("onSignInFailed for ");
        sb2.append(name);
        sb2.append(" with ");
        sb2.append(strValueOf);
        fVar.mo34025e(sb2.toString());
        m14650q(connectionResult, null);
    }

    /* renamed from: q */
    public final void m14650q(ConnectionResult connectionResult, Exception exc) {
        C3150f c3150f = this.f11398r;
        AbstractC13910m.m49327d(c3150f.m14685g());
        BinderC3232z1 binderC3232z1 = this.f11393m;
        if (binderC3232z1 != null) {
            binderC3232z1.m14891D2();
        }
        m14656w();
        c3150f.m14681c().m49269c();
        m14647n(connectionResult);
        if ((this.f11387g instanceof C14338e) && connectionResult.m33986i() != 24) {
            c3150f.m14678F(true);
            c3150f.m14685g().sendMessageDelayed(c3150f.m14685g().obtainMessage(19), C23082f.UPDATE_MAX_AGE);
        }
        if (connectionResult.m33986i() == 4) {
            m14630H(C3150f.f11407q);
            return;
        }
        if (connectionResult.m33986i() == 25) {
            m14630H(C3150f.m14673k(this.f11388h, connectionResult));
            return;
        }
        Queue queue = this.f11386a;
        if (queue.isEmpty()) {
            this.f11396p = connectionResult;
            return;
        }
        if (exc != null) {
            AbstractC13910m.m49327d(c3150f.m14685g());
            m14642i(null, exc, false);
            return;
        }
        if (!c3150f.m14686h()) {
            m14630H(C3150f.m14673k(this.f11388h, connectionResult));
            return;
        }
        C3133b c3133b = this.f11388h;
        m14642i(C3150f.m14673k(c3133b, connectionResult), null, true);
        if (queue.isEmpty() || m14638e(connectionResult) || c3150f.m14702z(connectionResult, this.f11392l)) {
            return;
        }
        if (connectionResult.m33986i() == 18) {
            this.f11394n = true;
        }
        if (this.f11394n) {
            c3150f.m14685g().sendMessageDelayed(Message.obtain(c3150f.m14685g(), 9, c3133b), 5000L);
        } else {
            m14630H(C3150f.m14673k(c3133b, connectionResult));
        }
    }

    /* renamed from: r */
    public final void m14651r(AbstractC3165i2 abstractC3165i2) {
        AbstractC13910m.m49327d(this.f11398r.m14685g());
        if (this.f11387g.m34023b()) {
            if (m14640g(abstractC3165i2)) {
                m14645l();
                return;
            } else {
                this.f11386a.add(abstractC3165i2);
                return;
            }
        }
        this.f11386a.add(abstractC3165i2);
        ConnectionResult connectionResult = this.f11396p;
        if (connectionResult == null || !connectionResult.m33985d0()) {
            m14623A();
        } else {
            m14650q(this.f11396p, null);
        }
    }

    /* renamed from: s */
    public final void m14652s() {
        AbstractC13910m.m49327d(this.f11398r.m14685g());
        m14630H(C3150f.f11406p);
        this.f11389i.m14880d();
        for (C3170k.a aVar : (C3170k.a[]) this.f11391k.keySet().toArray(new C3170k.a[0])) {
            m14651r(new C3161h2(aVar, new C15270j()));
        }
        m14647n(new ConnectionResult(4));
        C8907a.f fVar = this.f11387g;
        if (fVar.m34023b()) {
            fVar.m34028h(new C3140c1(this));
        }
    }

    /* renamed from: t */
    public final C8907a.f m14653t() {
        return this.f11387g;
    }

    @Override // b00.InterfaceC3201r2
    /* renamed from: u */
    public final void mo14654u(ConnectionResult connectionResult, C8907a c8907a, boolean z11) {
        throw null;
    }

    /* renamed from: v */
    public final Map m14655v() {
        return this.f11391k;
    }

    /* renamed from: w */
    public final void m14656w() {
        AbstractC13910m.m49327d(this.f11398r.m14685g());
        this.f11396p = null;
    }

    /* renamed from: x */
    public final void m14657x() {
        AbstractC13910m.m49327d(this.f11398r.m14685g());
        if (this.f11394n) {
            m14623A();
        }
    }

    /* renamed from: y */
    public final void m14658y() {
        C3150f c3150f = this.f11398r;
        AbstractC13910m.m49327d(c3150f.m14685g());
        if (this.f11394n) {
            m14644k();
            m14630H(c3150f.m14680b().mo12i(c3150f.m14679H()) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f11387g.mo34025e("Timing out connection while resuming.");
        }
    }

    /* renamed from: z */
    public final boolean m14659z() {
        return m14646m(true);
    }
}
