package b00;

import a00.C0015e;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.collection.C1377a;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC8917a;
import d00.AbstractC13910m;
import d00.C13883d;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;
import y00.AbstractC23092e;
import y00.HandlerC23096i;

/* renamed from: b00.v2 */
/* loaded from: classes5.dex */
public final class C3217v2 implements InterfaceC3180m1 {

    /* renamed from: a */
    public final Context f11577a;

    /* renamed from: g */
    public final C3203s0 f11578g;

    /* renamed from: h */
    public final Looper f11579h;

    /* renamed from: i */
    public final C3219w0 f11580i;

    /* renamed from: j */
    public final C3219w0 f11581j;

    /* renamed from: k */
    public final Map f11582k;

    /* renamed from: m */
    public final C8907a.f f11584m;

    /* renamed from: n */
    public Bundle f11585n;

    /* renamed from: r */
    public final Lock f11589r;

    /* renamed from: l */
    public final Set f11583l = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: o */
    public ConnectionResult f11586o = null;

    /* renamed from: p */
    public ConnectionResult f11587p = null;

    /* renamed from: q */
    public boolean f11588q = false;

    /* renamed from: s */
    public int f11590s = 0;

    public C3217v2(Context context, C3203s0 c3203s0, Lock lock, Looper looper, C0015e c0015e, Map map, Map map2, C13883d c13883d, C8907a.a aVar, C8907a.f fVar, ArrayList arrayList, ArrayList arrayList2, Map map3, Map map4) {
        byte[] bArr = null;
        this.f11577a = context;
        this.f11578g = c3203s0;
        this.f11589r = lock;
        this.f11579h = looper;
        this.f11584m = fVar;
        this.f11580i = new C3219w0(context, c3203s0, lock, looper, c0015e, map2, null, map4, null, arrayList2, new C3209t2(this, bArr));
        this.f11581j = new C3219w0(context, c3203s0, lock, looper, c0015e, map, c13883d, map3, aVar, arrayList, new C3213u2(this, bArr));
        C1377a c1377a = new C1377a();
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            c1377a.put((C8907a.c) it.next(), this.f11580i);
        }
        Iterator it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            c1377a.put((C8907a.c) it2.next(), this.f11581j);
        }
        this.f11582k = Collections.unmodifiableMap(c1377a);
    }

    /* renamed from: i */
    private final boolean m14849i() {
        ConnectionResult connectionResult = this.f11587p;
        return connectionResult != null && connectionResult.m33986i() == 4;
    }

    /* renamed from: l */
    private static boolean m14850l(ConnectionResult connectionResult) {
        return connectionResult != null && connectionResult.m33989x0();
    }

    /* renamed from: m */
    public static C3217v2 m14851m(Context context, C3203s0 c3203s0, Lock lock, Looper looper, C0015e c0015e, Map map, C13883d c13883d, Map map2, C8907a.a aVar, ArrayList arrayList) {
        C1377a c1377a = new C1377a();
        C1377a c1377a2 = new C1377a();
        C8907a.f fVar = null;
        for (Map.Entry entry : map.entrySet()) {
            C8907a.f fVar2 = (C8907a.f) entry.getValue();
            if (true == fVar2.mo34024c()) {
                fVar = fVar2;
            }
            if (fVar2.mo34030k()) {
                c1377a.put((C8907a.c) entry.getKey(), fVar2);
            } else {
                c1377a2.put((C8907a.c) entry.getKey(), fVar2);
            }
        }
        AbstractC13910m.m49340q(!c1377a.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        C1377a c1377a3 = new C1377a();
        C1377a c1377a4 = new C1377a();
        for (C8907a c8907a : map2.keySet()) {
            C8907a.c cVarM34017c = c8907a.m34017c();
            if (c1377a.containsKey(cVarM34017c)) {
                c1377a3.put(c8907a, (Boolean) map2.get(c8907a));
            } else {
                if (!c1377a2.containsKey(cVarM34017c)) {
                    throw new IllegalStateException("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                }
                c1377a4.put(c8907a, (Boolean) map2.get(c8907a));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C3197q2 c3197q2 = (C3197q2) arrayList.get(i11);
            C8907a c8907a2 = c3197q2.f11527a;
            if (c1377a3.containsKey(c8907a2)) {
                arrayList2.add(c3197q2);
            } else {
                if (!c1377a4.containsKey(c8907a2)) {
                    throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                }
                arrayList3.add(c3197q2);
            }
        }
        return new C3217v2(context, c3203s0, lock, looper, c0015e, c1377a, c1377a2, c13883d, aVar, fVar, arrayList2, arrayList3, c1377a3, c1377a4);
    }

    @Override // b00.InterfaceC3180m1
    /* renamed from: a */
    public final void mo14757a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(StringUtils.PROCESS_POSTFIX_DELIMITER);
        this.f11581j.mo14757a(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(StringUtils.PROCESS_POSTFIX_DELIMITER);
        this.f11580i.mo14757a(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // b00.InterfaceC3180m1
    /* renamed from: b */
    public final void mo14758b() {
        this.f11590s = 2;
        this.f11588q = false;
        this.f11587p = null;
        this.f11586o = null;
        this.f11580i.mo14758b();
        this.f11581j.mo14758b();
    }

    @Override // b00.InterfaceC3180m1
    /* renamed from: c */
    public final AbstractC8917a mo14759c(AbstractC8917a abstractC8917a) {
        if (!m14853j(abstractC8917a)) {
            return this.f11580i.mo14759c(abstractC8917a);
        }
        if (!m14849i()) {
            return this.f11581j.mo14759c(abstractC8917a);
        }
        abstractC8917a.m34088v(new Status(4, (String) null, m14854k()));
        return abstractC8917a;
    }

    @Override // b00.InterfaceC3180m1
    /* renamed from: d */
    public final boolean mo14760d(InterfaceC3194q interfaceC3194q) {
        this.f11589r.lock();
        try {
            boolean z11 = false;
            if (m14855n() || mo14763g()) {
                C3219w0 c3219w0 = this.f11581j;
                if (!c3219w0.mo14763g()) {
                    this.f11583l.add(interfaceC3194q);
                    z11 = true;
                    if (this.f11590s == 0) {
                        this.f11590s = 1;
                    }
                    this.f11587p = null;
                    c3219w0.mo14758b();
                }
            }
            this.f11589r.unlock();
            return z11;
        } catch (Throwable th2) {
            this.f11589r.unlock();
            throw th2;
        }
    }

    @Override // b00.InterfaceC3180m1
    /* renamed from: e */
    public final void mo14761e() {
        this.f11587p = null;
        this.f11586o = null;
        this.f11590s = 0;
        this.f11580i.mo14761e();
        this.f11581j.mo14761e();
        m14852h();
    }

    @Override // b00.InterfaceC3180m1
    /* renamed from: f */
    public final void mo14762f() {
        this.f11589r.lock();
        try {
            boolean zM14855n = m14855n();
            this.f11581j.mo14761e();
            this.f11587p = new ConnectionResult(4);
            if (zM14855n) {
                new HandlerC23096i(this.f11579h).post(new RunnableC3205s2(this));
            } else {
                m14852h();
            }
            this.f11589r.unlock();
        } catch (Throwable th2) {
            this.f11589r.unlock();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    @Override // b00.InterfaceC3180m1
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo14763g() {
        /*
            r3 = this;
            java.util.concurrent.locks.Lock r0 = r3.f11589r
            r0.lock()
            b00.w0 r0 = r3.f11580i     // Catch: java.lang.Throwable -> L23
            boolean r0 = r0.mo14763g()     // Catch: java.lang.Throwable -> L23
            r1 = 0
            if (r0 == 0) goto L25
            b00.w0 r0 = r3.f11581j     // Catch: java.lang.Throwable -> L23
            boolean r0 = r0.mo14763g()     // Catch: java.lang.Throwable -> L23
            r2 = 1
            if (r0 != 0) goto L21
            boolean r0 = r3.m14849i()     // Catch: java.lang.Throwable -> L23
            if (r0 != 0) goto L21
            int r0 = r3.f11590s     // Catch: java.lang.Throwable -> L23
            if (r0 != r2) goto L25
        L21:
            r1 = 1
            goto L25
        L23:
            r0 = move-exception
            goto L2b
        L25:
            java.util.concurrent.locks.Lock r0 = r3.f11589r
            r0.unlock()
            return r1
        L2b:
            java.util.concurrent.locks.Lock r1 = r3.f11589r
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b00.C3217v2.mo14763g():boolean");
    }

    /* renamed from: h */
    public final void m14852h() {
        Set set = this.f11583l;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC3194q) it.next()).onComplete();
        }
        set.clear();
    }

    /* renamed from: j */
    public final boolean m14853j(AbstractC8917a abstractC8917a) {
        C3219w0 c3219w0 = (C3219w0) this.f11582k.get(abstractC8917a.m34084r());
        AbstractC13910m.m49336m(c3219w0, "GoogleApiClient is not configured to use the API required for this call.");
        return c3219w0.equals(this.f11581j);
    }

    /* renamed from: k */
    public final PendingIntent m14854k() {
        C8907a.f fVar = this.f11584m;
        if (fVar == null) {
            return null;
        }
        return PendingIntent.getActivity(this.f11577a, System.identityHashCode(this.f11578g), fVar.mo34038t(), AbstractC23092e.f68470a | 134217728);
    }

    /* renamed from: n */
    public final boolean m14855n() {
        this.f11589r.lock();
        try {
            return this.f11590s == 2;
        } finally {
            this.f11589r.unlock();
        }
    }

    /* renamed from: o */
    public final /* synthetic */ void m14856o() {
        ConnectionResult connectionResult;
        if (!m14850l(this.f11586o)) {
            if (this.f11586o != null && m14850l(this.f11587p)) {
                this.f11581j.mo14761e();
                m14867z((ConnectionResult) AbstractC13910m.m49335l(this.f11586o));
                return;
            }
            ConnectionResult connectionResult2 = this.f11586o;
            if (connectionResult2 == null || (connectionResult = this.f11587p) == null) {
                return;
            }
            if (this.f11581j.f11604r < this.f11580i.f11604r) {
                connectionResult2 = connectionResult;
            }
            m14867z(connectionResult2);
            return;
        }
        if (m14850l(this.f11587p) || m14849i()) {
            int i11 = this.f11590s;
            if (i11 == 1) {
                m14852h();
            } else if (i11 != 2) {
                Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
            } else {
                ((C3203s0) AbstractC13910m.m49335l(this.f11578g)).mo14752a(this.f11585n);
                m14852h();
            }
            this.f11590s = 0;
            return;
        }
        ConnectionResult connectionResult3 = this.f11587p;
        if (connectionResult3 != null) {
            if (this.f11590s == 1) {
                m14852h();
            } else {
                m14867z(connectionResult3);
                this.f11580i.mo14761e();
            }
        }
    }

    /* renamed from: p */
    public final /* synthetic */ void m14857p(int i11, boolean z11) {
        this.f11578g.mo14754c(i11, z11);
        this.f11587p = null;
        this.f11586o = null;
    }

    /* renamed from: q */
    public final /* synthetic */ void m14858q(Bundle bundle) {
        Bundle bundle2 = this.f11585n;
        if (bundle2 == null) {
            this.f11585n = bundle;
        } else if (bundle != null) {
            bundle2.putAll(bundle);
        }
    }

    /* renamed from: r */
    public final /* synthetic */ C3219w0 m14859r() {
        return this.f11580i;
    }

    /* renamed from: s */
    public final /* synthetic */ C3219w0 m14860s() {
        return this.f11581j;
    }

    /* renamed from: t */
    public final /* synthetic */ void m14861t(ConnectionResult connectionResult) {
        this.f11586o = connectionResult;
    }

    /* renamed from: u */
    public final /* synthetic */ ConnectionResult m14862u() {
        return this.f11587p;
    }

    /* renamed from: v */
    public final /* synthetic */ void m14863v(ConnectionResult connectionResult) {
        this.f11587p = connectionResult;
    }

    /* renamed from: w */
    public final /* synthetic */ boolean m14864w() {
        return this.f11588q;
    }

    /* renamed from: x */
    public final /* synthetic */ void m14865x(boolean z11) {
        this.f11588q = z11;
    }

    /* renamed from: y */
    public final /* synthetic */ Lock m14866y() {
        return this.f11589r;
    }

    /* renamed from: z */
    public final void m14867z(ConnectionResult connectionResult) {
        int i11 = this.f11590s;
        if (i11 == 1) {
            m14852h();
        } else if (i11 != 2) {
            Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
        } else {
            this.f11578g.mo14753b(connectionResult);
            m14852h();
        }
        this.f11590s = 0;
    }
}
