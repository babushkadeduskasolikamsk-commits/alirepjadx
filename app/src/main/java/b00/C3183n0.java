package b00;

import a00.C0015e;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.media.AbstractC0272a;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.common.api.internal.AbstractC8917a;
import com.google.android.gms.common.internal.InterfaceC8929b;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zak;
import d00.AbstractC13910m;
import d00.C13883d;
import f10.InterfaceC14400e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;

/* renamed from: b00.n0 */
/* loaded from: classes5.dex */
public final class C3183n0 implements InterfaceC3207t0 {

    /* renamed from: a */
    public final C3219w0 f11476a;

    /* renamed from: b */
    public final Lock f11477b;

    /* renamed from: c */
    public final Context f11478c;

    /* renamed from: d */
    public final C0015e f11479d;

    /* renamed from: e */
    public ConnectionResult f11480e;

    /* renamed from: f */
    public int f11481f;

    /* renamed from: h */
    public int f11483h;

    /* renamed from: k */
    public InterfaceC14400e f11486k;

    /* renamed from: l */
    public boolean f11487l;

    /* renamed from: m */
    public boolean f11488m;

    /* renamed from: n */
    public boolean f11489n;

    /* renamed from: o */
    public InterfaceC8929b f11490o;

    /* renamed from: p */
    public boolean f11491p;

    /* renamed from: q */
    public boolean f11492q;

    /* renamed from: r */
    public final C13883d f11493r;

    /* renamed from: s */
    public final Map f11494s;

    /* renamed from: t */
    public final C8907a.a f11495t;

    /* renamed from: g */
    public int f11482g = 0;

    /* renamed from: i */
    public final Bundle f11484i = new Bundle();

    /* renamed from: j */
    public final Set f11485j = new HashSet();

    /* renamed from: u */
    public final ArrayList f11496u = new ArrayList();

    public C3183n0(C3219w0 c3219w0, C13883d c13883d, Map map, C0015e c0015e, C8907a.a aVar, Lock lock, Context context) {
        this.f11476a = c3219w0;
        this.f11493r = c13883d;
        this.f11494s = map;
        this.f11479d = c0015e;
        this.f11495t = aVar;
        this.f11477b = lock;
        this.f11478c = context;
    }

    /* renamed from: q */
    public static final String m14770q(int i11) {
        return i11 != 0 ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
    }

    /* renamed from: A */
    public final /* synthetic */ C3219w0 m14771A() {
        return this.f11476a;
    }

    /* renamed from: B */
    public final /* synthetic */ Lock m14772B() {
        return this.f11477b;
    }

    /* renamed from: C */
    public final /* synthetic */ Context m14773C() {
        return this.f11478c;
    }

    /* renamed from: D */
    public final /* synthetic */ C0015e m14774D() {
        return this.f11479d;
    }

    /* renamed from: E */
    public final /* synthetic */ InterfaceC14400e m14775E() {
        return this.f11486k;
    }

    /* renamed from: F */
    public final /* synthetic */ boolean m14776F() {
        return this.f11488m;
    }

    /* renamed from: G */
    public final /* synthetic */ InterfaceC8929b m14777G() {
        return this.f11490o;
    }

    /* renamed from: H */
    public final /* synthetic */ C13883d m14778H() {
        return this.f11493r;
    }

    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public final boolean m14789r() {
        int i11 = this.f11483h - 1;
        this.f11483h = i11;
        if (i11 > 0) {
            return false;
        }
        if (i11 < 0) {
            this.f11476a.f11605s.m14828q();
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            m14795x(new ConnectionResult(8, null));
            return false;
        }
        ConnectionResult connectionResult = this.f11480e;
        if (connectionResult == null) {
            return true;
        }
        this.f11476a.f11604r = this.f11481f;
        m14795x(connectionResult);
        return false;
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: a */
    public final boolean mo14611a() {
        m14787o();
        m14786n(true);
        this.f11476a.m14871j(null);
        return true;
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: c */
    public final AbstractC8917a mo14613c(AbstractC8917a abstractC8917a) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: d */
    public final void mo14614d(Bundle bundle) {
        if (m14788p(1)) {
            if (bundle != null) {
                this.f11484i.putAll(bundle);
            }
            if (m14789r()) {
                m14781i();
            }
        }
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: e */
    public final void mo14615e() {
        C3219w0 c3219w0 = this.f11476a;
        c3219w0.f11598l.clear();
        this.f11488m = false;
        byte[] bArr = null;
        this.f11480e = null;
        this.f11482g = 0;
        this.f11487l = true;
        this.f11489n = false;
        this.f11491p = false;
        HashMap map = new HashMap();
        Map map2 = this.f11494s;
        boolean z11 = false;
        for (C8907a c8907a : map2.keySet()) {
            C8907a.f fVar = (C8907a.f) AbstractC13910m.m49335l((C8907a.f) c3219w0.f11597k.get(c8907a.m34017c()));
            z11 |= c8907a.m34015a().m34022b() == 1;
            boolean zBooleanValue = ((Boolean) map2.get(c8907a)).booleanValue();
            if (fVar.mo34030k()) {
                this.f11488m = true;
                if (zBooleanValue) {
                    this.f11485j.add(c8907a.m34017c());
                } else {
                    this.f11487l = false;
                }
            }
            map.put(fVar, new C3147e0(this, c8907a, zBooleanValue));
        }
        if (z11) {
            this.f11488m = false;
        }
        if (this.f11488m) {
            C13883d c13883d = this.f11493r;
            AbstractC13910m.m49335l(c13883d);
            C8907a.a aVar = this.f11495t;
            AbstractC13910m.m49335l(aVar);
            C3203s0 c3203s0 = c3219w0.f11605s;
            c13883d.m49261l(Integer.valueOf(System.identityHashCode(c3203s0)));
            C3175l0 c3175l0 = new C3175l0(this, bArr);
            this.f11486k = (InterfaceC14400e) aVar.mo34020d(this.f11478c, c3203s0.mo14733i(), c13883d, c13883d.m49259j(), c3175l0, c3175l0);
        }
        this.f11483h = c3219w0.f11597k.size();
        this.f11496u.add(AbstractC3223x0.m14885a().submit(new C3159h0(this, map)));
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: f */
    public final void mo14616f(int i11) {
        m14795x(new ConnectionResult(8, null));
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: g */
    public final void mo14617g(ConnectionResult connectionResult, C8907a c8907a, boolean z11) {
        if (m14788p(1)) {
            m14792u(connectionResult, c8907a, z11);
            if (m14789r()) {
                m14781i();
            }
        }
    }

    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void m14791t() {
        if (this.f11483h != 0) {
            return;
        }
        if (!this.f11488m || this.f11489n) {
            ArrayList arrayList = new ArrayList();
            this.f11482g = 1;
            C3219w0 c3219w0 = this.f11476a;
            Map map = c3219w0.f11597k;
            this.f11483h = map.size();
            for (C8907a.c cVar : map.keySet()) {
                if (!c3219w0.f11598l.containsKey(cVar)) {
                    arrayList.add((C8907a.f) map.get(cVar));
                } else if (m14789r()) {
                    m14781i();
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            this.f11496u.add(AbstractC3223x0.m14885a().submit(new C3163i0(this, arrayList)));
        }
    }

    /* renamed from: i */
    public final void m14781i() {
        C3219w0 c3219w0 = this.f11476a;
        c3219w0.m14870i();
        AbstractC3223x0.m14885a().execute(new RunnableC3143d0(this));
        InterfaceC14400e interfaceC14400e = this.f11486k;
        if (interfaceC14400e != null) {
            if (this.f11491p) {
                interfaceC14400e.mo50771d((InterfaceC8929b) AbstractC13910m.m49335l(this.f11490o), this.f11492q);
            }
            m14786n(false);
        }
        Iterator it = c3219w0.f11598l.keySet().iterator();
        while (it.hasNext()) {
            ((C8907a.f) AbstractC13910m.m49335l((C8907a.f) c3219w0.f11597k.get((C8907a.c) it.next()))).disconnect();
        }
        Bundle bundle = this.f11484i;
        if (true == bundle.isEmpty()) {
            bundle = null;
        }
        c3219w0.f11606t.mo14752a(bundle);
    }

    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final void m14792u(ConnectionResult connectionResult, C8907a c8907a, boolean z11) {
        int iM34022b = c8907a.m34015a().m34022b();
        if ((!z11 || connectionResult.m33985d0() || this.f11479d.m34c(connectionResult.m33986i()) != null) && (this.f11480e == null || iM34022b < this.f11481f)) {
            this.f11480e = connectionResult;
            this.f11481f = iM34022b;
        }
        C3219w0 c3219w0 = this.f11476a;
        c3219w0.f11598l.put(c8907a.m34017c(), connectionResult);
    }

    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final void m14793v() {
        this.f11488m = false;
        C3219w0 c3219w0 = this.f11476a;
        c3219w0.f11605s.f11549p = Collections.EMPTY_SET;
        for (C8907a.c cVar : this.f11485j) {
            Map map = c3219w0.f11598l;
            if (!map.containsKey(cVar)) {
                map.put(cVar, new ConnectionResult(17, null));
            }
        }
    }

    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final boolean m14794w(ConnectionResult connectionResult) {
        return this.f11487l && !connectionResult.m33985d0();
    }

    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void m14795x(ConnectionResult connectionResult) {
        m14787o();
        m14786n(!connectionResult.m33985d0());
        C3219w0 c3219w0 = this.f11476a;
        c3219w0.m14871j(connectionResult);
        c3219w0.f11606t.mo14753b(connectionResult);
    }

    /* renamed from: n */
    public final void m14786n(boolean z11) {
        InterfaceC14400e interfaceC14400e = this.f11486k;
        if (interfaceC14400e != null) {
            if (interfaceC14400e.m34023b() && z11) {
                interfaceC14400e.mo50772i();
            }
            interfaceC14400e.disconnect();
            this.f11490o = null;
        }
    }

    /* renamed from: o */
    public final void m14787o() {
        ArrayList arrayList = this.f11496u;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((Future) arrayList.get(i11)).cancel(true);
        }
        arrayList.clear();
    }

    /* renamed from: p */
    public final boolean m14788p(int i11) {
        if (this.f11482g == i11) {
            return true;
        }
        this.f11476a.f11605s.m14828q();
        "Unexpected callback in ".concat(toString());
        new StringBuilder(String.valueOf(this.f11483h).length() + 22);
        String strM14770q = m14770q(this.f11482g);
        String strM14770q2 = m14770q(i11);
        StringBuilder sb2 = new StringBuilder(strM14770q.length() + 70 + strM14770q2.length());
        sb2.append("GoogleApiClient connecting is in step ");
        sb2.append(strM14770q);
        sb2.append(" but received callback for step ");
        sb2.append(strM14770q2);
        Log.e("GACConnecting", sb2.toString(), new Exception());
        m14795x(new ConnectionResult(8, null));
        return false;
    }

    /* renamed from: s */
    public final /* synthetic */ void m14790s(zak zakVar) {
        if (m14788p(0)) {
            ConnectionResult connectionResultM37714i = zakVar.m37714i();
            if (!connectionResultM37714i.m33989x0()) {
                if (!m14794w(connectionResultM37714i)) {
                    m14795x(connectionResultM37714i);
                    return;
                } else {
                    m14793v();
                    m14791t();
                    return;
                }
            }
            zav zavVar = (zav) AbstractC13910m.m49335l(zakVar.m37715k());
            ConnectionResult connectionResultM34159k = zavVar.m34159k();
            if (!connectionResultM34159k.m33989x0()) {
                String strValueOf = String.valueOf(connectionResultM34159k);
                Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                m14795x(connectionResultM34159k);
                return;
            }
            this.f11489n = true;
            this.f11490o = (InterfaceC8929b) AbstractC13910m.m49335l(zavVar.m34158i());
            this.f11491p = zavVar.m34160t();
            this.f11492q = zavVar.m34157d0();
            m14791t();
        }
    }

    /* renamed from: y */
    public final /* synthetic */ Set m14796y() {
        C13883d c13883d = this.f11493r;
        if (c13883d == null) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(c13883d.m49256g());
        Map mapM49257h = c13883d.m49257h();
        for (C8907a c8907a : mapM49257h.keySet()) {
            C3219w0 c3219w0 = this.f11476a;
            if (!c3219w0.f11598l.containsKey(c8907a.m34017c())) {
                AbstractC0272a.m854a(mapM49257h.get(c8907a));
                throw null;
            }
        }
        return hashSet;
    }

    /* renamed from: z */
    public final /* synthetic */ boolean m14797z(int i11) {
        return m14788p(0);
    }

    @Override // b00.InterfaceC3207t0
    /* renamed from: b */
    public final void mo14612b() {
    }
}
