package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.internal.measurement.InterfaceC9599x1;
import d00.AbstractC13910m;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import m00.C19009a;

/* renamed from: com.google.android.gms.measurement.internal.oc */
/* loaded from: classes5.dex */
public final class C10598oc extends AbstractC10367a5 {

    /* renamed from: c */
    public final ServiceConnectionC10502ic f32019c;

    /* renamed from: d */
    public InterfaceC10383b5 f32020d;

    /* renamed from: e */
    public volatile Boolean f32021e;

    /* renamed from: f */
    public final AbstractC10697v f32022f;

    /* renamed from: g */
    public ScheduledExecutorService f32023g;

    /* renamed from: h */
    public final C10519jd f32024h;

    /* renamed from: i */
    public final List f32025i;

    /* renamed from: j */
    public final AbstractC10697v f32026j;

    public C10598oc(C10433e7 c10433e7) {
        super(c10433e7);
        this.f32025i = new ArrayList();
        this.f32024h = new C10519jd(c10433e7.mo36891e());
        this.f32019c = new ServiceConnectionC10502ic(this);
        this.f32022f = new C10597ob(this, c10433e7);
        this.f32026j = new C10661sb(this, c10433e7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public final void m37352J() {
        mo36698h();
        this.f32024h.m37118a();
        this.f31753a.m36904w();
        this.f32022f.m37594b(((Long) AbstractC10734x4.f32370Z.m37656b(null)).longValue());
    }

    /* renamed from: A */
    public final void m37343A() {
        mo36698h();
        m36686j();
        ServiceConnectionC10502ic serviceConnectionC10502ic = this.f32019c;
        serviceConnectionC10502ic.m37096b();
        try {
            C19009a.m60967b().m60972c(this.f31753a.mo36890d(), serviceConnectionC10502ic);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f32020d = null;
    }

    /* renamed from: B */
    public final void m37344B(InterfaceC9599x1 interfaceC9599x1, zzbg zzbgVar, String str) {
        mo36698h();
        m36686j();
        C10433e7 c10433e7 = this.f31753a;
        if (c10433e7.m36874C().m37424X(12451000) == 0) {
            m37361T(new RunnableC10645rb(this, zzbgVar, str, interfaceC9599x1));
        } else {
            c10433e7.mo36887a().m37583r().m37556a("Not bundling data. Service unavailable or out of date");
            c10433e7.m36874C().m37430d0(interfaceC9599x1, new byte[0]);
        }
    }

    /* renamed from: C */
    public final boolean m37345C() {
        mo36698h();
        m36686j();
        return !m37390y() || this.f31753a.m36874C().m37423W() >= ((Integer) AbstractC10734x4.f32341K0.m37656b(null)).intValue();
    }

    /* renamed from: D */
    public final boolean m37346D() {
        mo36698h();
        m36686j();
        return !m37390y() || this.f31753a.m36874C().m37423W() >= 241200;
    }

    /* renamed from: E */
    public final /* synthetic */ void m37347E() {
        InterfaceC10383b5 interfaceC10383b5 = this.f32020d;
        if (interfaceC10383b5 == null) {
            this.f31753a.mo36887a().m37580o().m37556a("Failed to send storage consent settings to service");
            return;
        }
        try {
            zzr zzrVarM37363V = m37363V(false);
            AbstractC13910m.m49335l(zzrVarM37363V);
            interfaceC10383b5.mo36723T(zzrVarM37363V);
            m37352J();
        } catch (RemoteException e11) {
            this.f31753a.mo36887a().m37580o().m37557b("Failed to send storage consent settings to the service", e11);
        }
    }

    /* renamed from: F */
    public final /* synthetic */ void m37348F() {
        InterfaceC10383b5 interfaceC10383b5 = this.f32020d;
        if (interfaceC10383b5 == null) {
            this.f31753a.mo36887a().m37580o().m37556a("Failed to send Dma consent settings to service");
            return;
        }
        try {
            zzr zzrVarM37363V = m37363V(false);
            AbstractC13910m.m49335l(zzrVarM37363V);
            interfaceC10383b5.mo36730b0(zzrVarM37363V);
            m37352J();
        } catch (RemoteException e11) {
            this.f31753a.mo36887a().m37580o().m37557b("Failed to send Dma consent settings to the service", e11);
        }
    }

    /* renamed from: G */
    public final /* synthetic */ void m37349G(AtomicReference atomicReference, zzr zzrVar, Bundle bundle) {
        InterfaceC10383b5 interfaceC10383b5;
        synchronized (atomicReference) {
            try {
                interfaceC10383b5 = this.f32020d;
            } catch (RemoteException e11) {
                this.f31753a.mo36887a().m37580o().m37557b("Failed to request trigger URIs; remote exception", e11);
                atomicReference.notifyAll();
            }
            if (interfaceC10383b5 == null) {
                this.f31753a.mo36887a().m37580o().m37556a("Failed to request trigger URIs; not connected to service");
                return;
            }
            AbstractC13910m.m49335l(zzrVar);
            interfaceC10383b5.mo36741t1(zzrVar, bundle, new BinderC10469gb(this, atomicReference));
            m37352J();
        }
    }

    /* renamed from: H */
    public final /* synthetic */ void m37350H(AtomicReference atomicReference, zzr zzrVar, zzon zzonVar) {
        InterfaceC10383b5 interfaceC10383b5;
        synchronized (atomicReference) {
            try {
                interfaceC10383b5 = this.f32020d;
            } catch (RemoteException e11) {
                this.f31753a.mo36887a().m37580o().m37557b("[sgtm] Failed to get upload batches; remote exception", e11);
                atomicReference.notifyAll();
            }
            if (interfaceC10383b5 == null) {
                this.f31753a.mo36887a().m37580o().m37556a("[sgtm] Failed to get upload batches; not connected to service");
                return;
            }
            AbstractC13910m.m49335l(zzrVar);
            interfaceC10383b5.mo36743z0(zzrVar, zzonVar, new BinderC10485hb(this, atomicReference));
            m37352J();
        }
    }

    /* renamed from: I */
    public final /* synthetic */ void m37351I(zzr zzrVar, zzaf zzafVar) {
        InterfaceC10383b5 interfaceC10383b5 = this.f32020d;
        if (interfaceC10383b5 == null) {
            this.f31753a.mo36887a().m37580o().m37556a("[sgtm] Discarding data. Failed to update batch upload status.");
            return;
        }
        try {
            interfaceC10383b5.mo36720J1(zzrVar, zzafVar);
            m37352J();
        } catch (RemoteException e11) {
            this.f31753a.mo36887a().m37580o().m37558c("[sgtm] Failed to update batch upload status, rowId, exception", Long.valueOf(zzafVar.f32536a), e11);
        }
    }

    /* renamed from: K */
    public final /* synthetic */ void m37353K(ComponentName componentName) {
        mo36698h();
        if (this.f32020d != null) {
            this.f32020d = null;
            this.f31753a.mo36887a().m37588w().m37557b("Disconnected from device MeasurementService", componentName);
            mo36698h();
            m37388w();
        }
    }

    /* renamed from: M */
    public final /* synthetic */ ServiceConnectionC10502ic m37355M() {
        return this.f32019c;
    }

    /* renamed from: N */
    public final /* synthetic */ InterfaceC10383b5 m37356N() {
        return this.f32020d;
    }

    /* renamed from: O */
    public final /* synthetic */ void m37357O(InterfaceC10383b5 interfaceC10383b5) {
        this.f32020d = null;
    }

    /* renamed from: P */
    public final /* synthetic */ ScheduledExecutorService m37358P() {
        return this.f32023g;
    }

    /* renamed from: Q */
    public final /* synthetic */ void m37359Q(ScheduledExecutorService scheduledExecutorService) {
        this.f32023g = scheduledExecutorService;
    }

    /* renamed from: R */
    public final boolean m37360R() {
        this.f31753a.mo36889c();
        return true;
    }

    /* renamed from: T */
    public final void m37361T(Runnable runnable) {
        mo36698h();
        if (m37364W()) {
            runnable.run();
            return;
        }
        List list = this.f32025i;
        long size = list.size();
        C10433e7 c10433e7 = this.f31753a;
        c10433e7.m36904w();
        if (size >= 1000) {
            c10433e7.mo36887a().m37580o().m37556a("Discarding data. Max runnable queue size reached");
            return;
        }
        list.add(runnable);
        this.f32026j.m37594b(60000L);
        m37388w();
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public final void m37354L() {
        mo36698h();
        C10655s5 c10655s5M37588w = this.f31753a.mo36887a().m37588w();
        List list = this.f32025i;
        c10655s5M37588w.m37557b("Processing queued up service tasks", Integer.valueOf(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e11) {
                this.f31753a.mo36887a().m37580o().m37557b("Task exception while flushing queue", e11);
            }
        }
        this.f32025i.clear();
        this.f32026j.m37596d();
    }

    /* renamed from: V */
    public final zzr m37363V(boolean z11) {
        Pair pairM36940b;
        C10433e7 c10433e7 = this.f31753a;
        c10433e7.mo36889c();
        C10495i5 c10495i5M36883L = this.f31753a.m36883L();
        String string = null;
        if (z11) {
            C10433e7 c10433e72 = c10433e7.mo36887a().f31753a;
            if (c10433e72.m36905x().f31788e != null && (pairM36940b = c10433e72.m36905x().f31788e.m36940b()) != null && pairM36940b != C10496i6.f31785A) {
                String strValueOf = String.valueOf(pairM36940b.second);
                String str = (String) pairM36940b.first;
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + String.valueOf(str).length());
                sb2.append(strValueOf);
                sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
                sb2.append(str);
                string = sb2.toString();
            }
        }
        return c10495i5M36883L.m37067o(string);
    }

    /* renamed from: W */
    public final boolean m37364W() {
        mo36698h();
        m36686j();
        return this.f32020d != null;
    }

    /* renamed from: X */
    public final void m37365X() {
        mo36698h();
        m36686j();
        m37361T(new RunnableC10677tb(this, m37363V(true)));
    }

    /* renamed from: Y */
    public final void m37366Y(boolean z11) {
        mo36698h();
        m36686j();
        if (m37345C()) {
            m37361T(new RunnableC10693ub(this, m37363V(false)));
        }
    }

    /* renamed from: Z */
    public final void m37367Z(boolean z11) {
        mo36698h();
        m36686j();
        m37361T(new Runnable() { // from class: com.google.android.gms.measurement.internal.nc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31990a.m37347E();
            }
        });
    }

    /* renamed from: a0 */
    public final void m37368a0() {
        mo36698h();
        m36686j();
        m37361T(new Runnable() { // from class: com.google.android.gms.measurement.internal.jc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31853a.m37348F();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00ff  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37369b0(com.google.android.gms.measurement.internal.InterfaceC10383b5 r59, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable r60, com.google.android.gms.measurement.internal.zzr r61) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10598oc.m37369b0(com.google.android.gms.measurement.internal.b5, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable, com.google.android.gms.measurement.internal.zzr):void");
    }

    /* renamed from: c0 */
    public final void m37370c0(zzbg zzbgVar, String str) {
        AbstractC13910m.m49335l(zzbgVar);
        mo36698h();
        m36686j();
        m37360R();
        m37361T(new RunnableC10709vb(this, true, m37363V(true), this.f31753a.m36876E().m37177p(zzbgVar), zzbgVar, str));
    }

    /* renamed from: d0 */
    public final void m37371d0(zzah zzahVar) {
        AbstractC13910m.m49335l(zzahVar);
        mo36698h();
        m36686j();
        this.f31753a.mo36889c();
        m37361T(new RunnableC10725wb(this, true, m37363V(true), this.f31753a.m36876E().m37179r(zzahVar), new zzah(zzahVar), zzahVar));
    }

    /* renamed from: e0 */
    public final void m37372e0(AtomicReference atomicReference, String str, String str2, String str3) {
        mo36698h();
        m36686j();
        m37361T(new RunnableC10741xb(this, atomicReference, null, str2, str3, m37363V(false)));
    }

    /* renamed from: f0 */
    public final void m37373f0(InterfaceC9599x1 interfaceC9599x1, String str, String str2) {
        mo36698h();
        m36686j();
        m37361T(new RunnableC10757yb(this, str, str2, m37363V(false), interfaceC9599x1));
    }

    /* renamed from: g0 */
    public final void m37374g0(AtomicReference atomicReference, String str, String str2, String str3, boolean z11) {
        mo36698h();
        m36686j();
        m37361T(new RunnableC10772zb(this, atomicReference, null, str2, str3, m37363V(false), z11));
    }

    /* renamed from: h0 */
    public final void m37375h0(InterfaceC9599x1 interfaceC9599x1, String str, String str2, boolean z11) {
        mo36698h();
        m36686j();
        m37361T(new RunnableC10453fb(this, str, str2, m37363V(false), z11, interfaceC9599x1));
    }

    /* renamed from: i0 */
    public final void m37376i0(final AtomicReference atomicReference, final Bundle bundle) {
        mo36698h();
        m36686j();
        final zzr zzrVarM37363V = m37363V(false);
        m37361T(new Runnable() { // from class: com.google.android.gms.measurement.internal.kc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31888a.m37349G(atomicReference, zzrVarM37363V, bundle);
            }
        });
    }

    /* renamed from: j0 */
    public final void m37377j0(final AtomicReference atomicReference, final zzon zzonVar) {
        mo36698h();
        m36686j();
        final zzr zzrVarM37363V = m37363V(false);
        m37361T(new Runnable() { // from class: com.google.android.gms.measurement.internal.lc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31917a.m37350H(atomicReference, zzrVarM37363V, zzonVar);
            }
        });
    }

    /* renamed from: k0 */
    public final void m37378k0(final zzaf zzafVar) {
        mo36698h();
        m36686j();
        final zzr zzrVarM37363V = m37363V(true);
        AbstractC13910m.m49335l(zzrVarM37363V);
        m37361T(new Runnable() { // from class: com.google.android.gms.measurement.internal.mc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31939a.m37351I(zzrVarM37363V, zzafVar);
            }
        });
    }

    /* renamed from: l0 */
    public final zzao m37379l0() {
        mo36698h();
        m36686j();
        InterfaceC10383b5 interfaceC10383b5 = this.f32020d;
        if (interfaceC10383b5 == null) {
            m37388w();
            this.f31753a.mo36887a().m37587v().m37556a("Failed to get consents; not connected to service yet.");
            return null;
        }
        zzr zzrVarM37363V = m37363V(false);
        AbstractC13910m.m49335l(zzrVarM37363V);
        try {
            zzao zzaoVarMo36725W1 = interfaceC10383b5.mo36725W1(zzrVarM37363V);
            m37352J();
            return zzaoVarMo36725W1;
        } catch (RemoteException e11) {
            this.f31753a.mo36887a().m37580o().m37557b("Failed to get consents; remote exception", e11);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10367a5
    /* renamed from: m */
    public final boolean mo36689m() {
        return false;
    }

    /* renamed from: o */
    public final void m37380o(zzpk zzpkVar) {
        mo36698h();
        m36686j();
        m37360R();
        m37361T(new RunnableC10501ib(this, m37363V(true), this.f31753a.m36876E().m37178q(zzpkVar), zzpkVar));
    }

    /* renamed from: p */
    public final void m37381p() {
        mo36698h();
        m36686j();
        zzr zzrVarM37363V = m37363V(false);
        m37360R();
        this.f31753a.m36876E().m37176o();
        m37361T(new RunnableC10517jb(this, zzrVarM37363V));
    }

    /* renamed from: q */
    public final void m37382q(AtomicReference atomicReference) {
        mo36698h();
        m36686j();
        m37361T(new RunnableC10533kb(this, atomicReference, m37363V(false)));
    }

    /* renamed from: r */
    public final void m37383r(InterfaceC9599x1 interfaceC9599x1) {
        mo36698h();
        m36686j();
        m37361T(new RunnableC10549lb(this, m37363V(false), interfaceC9599x1));
    }

    /* renamed from: s */
    public final void m37384s() {
        mo36698h();
        m36686j();
        zzr zzrVarM37363V = m37363V(true);
        m37360R();
        this.f31753a.m36904w().m37142H(null, AbstractC10734x4.f32383d1);
        this.f31753a.m36876E().m37182u();
        m37361T(new RunnableC10565mb(this, zzrVarM37363V, true));
    }

    /* renamed from: t */
    public final void m37385t() {
        mo36698h();
        m36686j();
        m37361T(new RunnableC10581nb(this, m37363V(true)));
    }

    /* renamed from: u */
    public final void m37386u(C10724wa c10724wa) {
        mo36698h();
        m36686j();
        m37361T(new RunnableC10613pb(this, c10724wa));
    }

    /* renamed from: v */
    public final void m37387v(Bundle bundle) {
        mo36698h();
        m36686j();
        zzbe zzbeVar = new zzbe(bundle);
        m37360R();
        m37361T(new RunnableC10629qb(this, true, m37363V(false), this.f31753a.m36904w().m37142H(null, AbstractC10734x4.f32383d1) && this.f31753a.m36876E().m37180s(zzbeVar), zzbeVar, bundle));
    }

    /* renamed from: w */
    public final void m37388w() {
        mo36698h();
        m36686j();
        if (m37364W()) {
            return;
        }
        if (m37390y()) {
            this.f32019c.m37097c();
            return;
        }
        C10433e7 c10433e7 = this.f31753a;
        if (c10433e7.m36904w().m37157m()) {
            return;
        }
        c10433e7.mo36889c();
        List<ResolveInfo> listQueryIntentServices = c10433e7.mo36890d().getPackageManager().queryIntentServices(new Intent().setClassName(c10433e7.mo36890d(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            c10433e7.mo36887a().m37580o().m37556a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        Context contextMo36890d = c10433e7.mo36890d();
        c10433e7.mo36889c();
        intent.setComponent(new ComponentName(contextMo36890d, "com.google.android.gms.measurement.AppMeasurementService"));
        this.f32019c.m37095a(intent);
    }

    /* renamed from: x */
    public final Boolean m37389x() {
        return this.f32021e;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0111  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m37390y() {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10598oc.m37390y():boolean");
    }

    /* renamed from: z */
    public final void m37391z(InterfaceC10383b5 interfaceC10383b5) {
        mo36698h();
        AbstractC13910m.m49335l(interfaceC10383b5);
        this.f32020d = interfaceC10383b5;
        m37352J();
        m37354L();
    }
}
