package b00;

import a00.C0015e;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.common.api.internal.AbstractC8917a;
import d00.AbstractC13910m;
import d00.C13883d;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* renamed from: b00.w0 */
/* loaded from: classes5.dex */
public final class C3219w0 implements InterfaceC3180m1, InterfaceC3201r2 {

    /* renamed from: a */
    public final Lock f11592a;

    /* renamed from: g */
    public final Condition f11593g;

    /* renamed from: h */
    public final Context f11594h;

    /* renamed from: i */
    public final C0015e f11595i;

    /* renamed from: j */
    public final HandlerC3215v0 f11596j;

    /* renamed from: k */
    public final Map f11597k;

    /* renamed from: m */
    public final C13883d f11599m;

    /* renamed from: n */
    public final Map f11600n;

    /* renamed from: o */
    public final C8907a.a f11601o;

    /* renamed from: p */
    public volatile InterfaceC3207t0 f11602p;

    /* renamed from: r */
    public int f11604r;

    /* renamed from: s */
    public final C3203s0 f11605s;

    /* renamed from: t */
    public final InterfaceC3176l1 f11606t;

    /* renamed from: l */
    public final Map f11598l = new HashMap();

    /* renamed from: q */
    public ConnectionResult f11603q = null;

    public C3219w0(Context context, C3203s0 c3203s0, Lock lock, Looper looper, C0015e c0015e, Map map, C13883d c13883d, Map map2, C8907a.a aVar, ArrayList arrayList, InterfaceC3176l1 interfaceC3176l1) {
        this.f11594h = context;
        this.f11592a = lock;
        this.f11595i = c0015e;
        this.f11597k = map;
        this.f11599m = c13883d;
        this.f11600n = map2;
        this.f11601o = aVar;
        this.f11605s = c3203s0;
        this.f11606t = interfaceC3176l1;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((C3197q2) arrayList.get(i11)).m14815a(this);
        }
        this.f11596j = new HandlerC3215v0(this, looper);
        this.f11593g = lock.newCondition();
        this.f11602p = new C3187o0(this);
    }

    @Override // b00.InterfaceC3180m1
    /* renamed from: a */
    public final void mo14757a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.f11602p);
        for (C8907a c8907a : this.f11600n.keySet()) {
            String strValueOf = String.valueOf(str);
            printWriter.append((CharSequence) str).append((CharSequence) c8907a.m34018d()).println(StringUtils.PROCESS_POSTFIX_DELIMITER);
            ((C8907a.f) AbstractC13910m.m49335l((C8907a.f) this.f11597k.get(c8907a.m34017c()))).m34033o(strValueOf.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override // b00.InterfaceC3180m1
    /* renamed from: b */
    public final void mo14758b() {
        this.f11602p.mo14612b();
    }

    @Override // b00.InterfaceC3180m1
    /* renamed from: c */
    public final AbstractC8917a mo14759c(AbstractC8917a abstractC8917a) {
        abstractC8917a.m34080m();
        return this.f11602p.mo14613c(abstractC8917a);
    }

    @Override // b00.InterfaceC3180m1
    /* renamed from: d */
    public final boolean mo14760d(InterfaceC3194q interfaceC3194q) {
        return false;
    }

    @Override // b00.InterfaceC3180m1
    /* renamed from: e */
    public final void mo14761e() {
        if (this.f11602p.mo14611a()) {
            this.f11598l.clear();
        }
    }

    @Override // b00.InterfaceC3180m1
    /* renamed from: g */
    public final boolean mo14763g() {
        return this.f11602p instanceof C3139c0;
    }

    /* renamed from: h */
    public final void m14869h() throws Throwable {
        C3219w0 c3219w0;
        Lock lock = this.f11592a;
        lock.lock();
        try {
            c3219w0 = this;
        } catch (Throwable th2) {
            th = th2;
            c3219w0 = this;
        }
        try {
            c3219w0.f11602p = new C3183n0(c3219w0, this.f11599m, this.f11600n, this.f11595i, this.f11601o, lock, this.f11594h);
            c3219w0.f11602p.mo14615e();
            c3219w0.f11593g.signalAll();
            c3219w0.f11592a.unlock();
        } catch (Throwable th3) {
            th = th3;
            c3219w0.f11592a.unlock();
            throw th;
        }
    }

    /* renamed from: i */
    public final void m14870i() {
        this.f11592a.lock();
        try {
            this.f11605s.m14827p();
            this.f11602p = new C3139c0(this);
            this.f11602p.mo14615e();
            this.f11593g.signalAll();
        } finally {
            this.f11592a.unlock();
        }
    }

    /* renamed from: j */
    public final void m14871j(ConnectionResult connectionResult) {
        this.f11592a.lock();
        try {
            this.f11603q = connectionResult;
            this.f11602p = new C3187o0(this);
            this.f11602p.mo14615e();
            this.f11593g.signalAll();
        } finally {
            this.f11592a.unlock();
        }
    }

    /* renamed from: k */
    public final void m14872k(AbstractC3211u0 abstractC3211u0) {
        HandlerC3215v0 handlerC3215v0 = this.f11596j;
        handlerC3215v0.sendMessage(handlerC3215v0.obtainMessage(1, abstractC3211u0));
    }

    /* renamed from: l */
    public final void m14873l(RuntimeException runtimeException) {
        HandlerC3215v0 handlerC3215v0 = this.f11596j;
        handlerC3215v0.sendMessage(handlerC3215v0.obtainMessage(2, runtimeException));
    }

    /* renamed from: m */
    public final /* synthetic */ Lock m14874m() {
        return this.f11592a;
    }

    /* renamed from: n */
    public final /* synthetic */ InterfaceC3207t0 m14875n() {
        return this.f11602p;
    }

    @Override // b00.InterfaceC3146e
    public final void onConnected(Bundle bundle) {
        this.f11592a.lock();
        try {
            this.f11602p.mo14614d(bundle);
        } finally {
            this.f11592a.unlock();
        }
    }

    @Override // b00.InterfaceC3146e
    public final void onConnectionSuspended(int i11) {
        this.f11592a.lock();
        try {
            this.f11602p.mo14616f(i11);
        } finally {
            this.f11592a.unlock();
        }
    }

    @Override // b00.InterfaceC3201r2
    /* renamed from: u */
    public final void mo14654u(ConnectionResult connectionResult, C8907a c8907a, boolean z11) {
        this.f11592a.lock();
        try {
            this.f11602p.mo14617g(connectionResult, c8907a, z11);
        } finally {
            this.f11592a.unlock();
        }
    }

    @Override // b00.InterfaceC3180m1
    /* renamed from: f */
    public final void mo14762f() {
    }
}
