package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.SQLException;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.measurement.C9227b;
import com.google.android.gms.internal.measurement.C9263d1;
import com.google.android.gms.internal.measurement.C9505r6;
import com.google.android.gms.internal.measurement.C9556u6;
import com.google.android.gms.internal.measurement.C9572v6;
import com.google.android.gms.internal.measurement.zzd;
import com.google.android.gms.internal.measurement.zzmq;
import com.google.firebase.messaging.Constants;
import d00.AbstractC13910m;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: com.google.android.gms.measurement.internal.g8 */
/* loaded from: classes.dex */
public final class BinderC10466g8 extends AbstractBinderC10765z4 {

    /* renamed from: a */
    public final C10472ge f31692a;

    /* renamed from: g */
    public Boolean f31693g;

    /* renamed from: h */
    public String f31694h;

    public BinderC10466g8(C10472ge c10472ge, String str) {
        AbstractC13910m.m49335l(c10472ge);
        this.f31692a = c10472ge;
        this.f31694h = null;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: B1 */
    public final void mo36718B1(zzpk zzpkVar, zzr zzrVar) {
        AbstractC13910m.m49335l(zzpkVar);
        m36952K2(zzrVar, false);
        m36956O2(new RunnableC10721w7(this, zzpkVar, zzrVar));
    }

    /* renamed from: B2 */
    public final void m36943B2(Runnable runnable) {
        AbstractC13910m.m49335l(runnable);
        C10472ge c10472ge = this.f31692a;
        if (c10472ge.mo36888b().m36701p()) {
            runnable.run();
        } else {
            c10472ge.mo36888b().m36707v(runnable);
        }
    }

    /* renamed from: C2 */
    public final /* synthetic */ void m36944C2(zzr zzrVar) {
        C10472ge c10472ge = this.f31692a;
        c10472ge.m36980D();
        c10472ge.m37002P0(zzrVar);
    }

    /* renamed from: D2 */
    public final /* synthetic */ void m36945D2(zzr zzrVar) {
        C10472ge c10472ge = this.f31692a;
        c10472ge.m36980D();
        c10472ge.m37004Q0(zzrVar);
    }

    /* renamed from: E2 */
    public final /* synthetic */ void m36946E2(zzr zzrVar, Bundle bundle, InterfaceC10431e5 interfaceC10431e5, String str) {
        C10472ge c10472ge = this.f31692a;
        c10472ge.m36980D();
        try {
            interfaceC10431e5.mo36844F0(c10472ge.m37038p0(zzrVar, bundle));
        } catch (RemoteException e11) {
            this.f31692a.mo36887a().m37580o().m37558c("Failed to return trigger URIs for app", str, e11);
        }
    }

    /* renamed from: F2 */
    public final /* synthetic */ void m36947F2(String str, zzon zzonVar, InterfaceC10479h5 interfaceC10479h5) {
        C10472ge c10472ge = this.f31692a;
        c10472ge.m36980D();
        c10472ge.mo36888b().mo36698h();
        c10472ge.m37001O0();
        List<C10520je> listM37535o = c10472ge.m36984F0().m37535o(str, zzonVar, ((Integer) AbstractC10734x4.f32322B.m37656b(null)).intValue());
        ArrayList arrayList = new ArrayList();
        for (C10520je c10520je : listM37535o) {
            if (c10472ge.m37045t(str, c10520je.m37125e())) {
                int iM37129i = c10520je.m37129i();
                if (iM37129i > 0) {
                    if (iM37129i <= ((Integer) AbstractC10734x4.f32433z.m37656b(null)).intValue()) {
                        if (c10472ge.mo36891e().currentTimeMillis() >= c10520je.m37128h() + Math.min(((Long) AbstractC10734x4.f32429x.m37656b(null)).longValue() * (1 << (iM37129i - 1)), ((Long) AbstractC10734x4.f32431y.m37656b(null)).longValue())) {
                        }
                    }
                    c10472ge.mo36887a().m37588w().m37559d("[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis", str, Long.valueOf(c10520je.m37123c()), Long.valueOf(c10520je.m37128h()));
                }
                zzol zzolVarM37122b = c10520je.m37122b();
                try {
                    C9505r6 c9505r6 = (C9505r6) C10552le.m37219W(C9556u6.m35620J(), zzolVarM37122b.f32560b);
                    for (int i11 = 0; i11 < c9505r6.m35529w(); i11++) {
                        C9572v6 c9572v6 = (C9572v6) c9505r6.m35530x(i11).m35342p();
                        c9572v6.m35810i1(c10472ge.mo36891e().currentTimeMillis());
                        c9505r6.m35531y(i11, c9572v6);
                    }
                    zzolVarM37122b.f32560b = ((C9556u6) c9505r6.m35209r()).m35036b();
                    if (Log.isLoggable(c10472ge.mo36887a().m37590z(), 2)) {
                        zzolVarM37122b.f32565g = c10472ge.m36993K0().m37236K((C9556u6) c9505r6.m35209r());
                    }
                    arrayList.add(zzolVarM37122b);
                } catch (zzmq unused) {
                    c10472ge.mo36887a().m37583r().m37557b("Failed to parse queued batch. appId", str);
                }
            } else {
                c10472ge.mo36887a().m37588w().m37559d("[sgtm] batch skipped due to destination in backoff. appId, rowId, url", str, Long.valueOf(c10520je.m37123c()), c10520je.m37125e());
            }
        }
        zzop zzopVar = new zzop(arrayList);
        try {
            interfaceC10479h5.mo36932m2(zzopVar);
            this.f31692a.mo36887a().m37588w().m37558c("[sgtm] Sending queued upload batches to client. appId, count", str, Integer.valueOf(zzopVar.f32567a.size()));
        } catch (RemoteException e11) {
            this.f31692a.mo36887a().m37580o().m37558c("[sgtm] Failed to return upload batches for app", str, e11);
        }
    }

    /* renamed from: G2 */
    public final /* synthetic */ void m36948G2(zzr zzrVar, zzaf zzafVar) {
        C10472ge c10472ge = this.f31692a;
        c10472ge.m36980D();
        c10472ge.m37040q0((String) AbstractC13910m.m49335l(zzrVar.f32580a), zzafVar);
    }

    /* renamed from: H2 */
    public final /* synthetic */ void m36949H2(Bundle bundle, String str, zzr zzrVar) throws SQLException {
        C10472ge c10472ge = this.f31692a;
        boolean zM37142H = c10472ge.m36977B0().m37142H(null, AbstractC10734x4.f32365W0);
        if (bundle.isEmpty() && zM37142H) {
            C10649s c10649sM36984F0 = this.f31692a.m36984F0();
            c10649sM36984F0.mo36698h();
            c10649sM36984F0.m37471j();
            try {
                c10649sM36984F0.m37549w0().execSQL("delete from default_event_params where app_id=?", new String[]{str});
                return;
            } catch (SQLiteException e11) {
                c10649sM36984F0.f31753a.mo36887a().m37580o().m37557b("Error clearing default event params", e11);
                return;
            }
        }
        C10649s c10649sM36984F02 = c10472ge.m36984F0();
        c10649sM36984F02.mo36698h();
        c10649sM36984F02.m37471j();
        byte[] bArrM35036b = c10649sM36984F02.f31991b.m36993K0().m37235J(new C10760z(c10649sM36984F02.f31753a, "", str, "dep", 0L, 0L, bundle)).m35036b();
        C10433e7 c10433e7 = c10649sM36984F02.f31753a;
        c10433e7.mo36887a().m37588w().m37558c("Saving default event parameters, appId, data size", str, Integer.valueOf(bArrM35036b.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put(CommonUrlParts.APP_ID, str);
        contentValues.put("parameters", bArrM35036b);
        try {
            if (c10649sM36984F02.m37549w0().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                c10433e7.mo36887a().m37580o().m37557b("Failed to insert default event parameters (got -1). appId", C10687u5.m37575x(str));
            }
        } catch (SQLiteException e12) {
            c10649sM36984F02.f31753a.mo36887a().m37580o().m37558c("Error storing default event parameters. appId", C10687u5.m37575x(str), e12);
        }
        C10472ge c10472ge2 = this.f31692a;
        C10649s c10649sM36984F03 = c10472ge2.m36984F0();
        long j11 = zzrVar.f32578D;
        if (c10649sM36984F03.m37503J(str, j11)) {
            c10472ge2.m36984F0().m37505K(str, Long.valueOf(j11), null, bundle);
        }
    }

    /* renamed from: I2 */
    public final /* synthetic */ C10472ge m36950I2() {
        return this.f31692a;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: J0 */
    public final String mo36719J0(zzr zzrVar) {
        m36952K2(zzrVar, false);
        return this.f31692a.m37036o0(zzrVar);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: J1 */
    public final void mo36720J1(final zzr zzrVar, final zzaf zzafVar) {
        m36952K2(zzrVar, false);
        m36956O2(new Runnable() { // from class: com.google.android.gms.measurement.internal.c8
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31530a.m36948G2(zzrVar, zzafVar);
            }
        });
    }

    /* renamed from: J2 */
    public final void m36951J2(zzbg zzbgVar, zzr zzrVar) {
        C10472ge c10472ge = this.f31692a;
        c10472ge.m36980D();
        c10472ge.m37027k(zzbgVar, zzrVar);
    }

    /* renamed from: K2 */
    public final void m36952K2(zzr zzrVar, boolean z11) {
        AbstractC13910m.m49335l(zzrVar);
        String str = zzrVar.f32580a;
        AbstractC13910m.m49329f(str);
        m36953L2(str, false);
        this.f31692a.m36999N0().m37437o(zzrVar.f32581b);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* renamed from: L2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m36953L2(java.lang.String r5, boolean r6) {
        /*
            r4 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L91
            r0 = 0
            r1 = 1
            if (r6 == 0) goto L4e
            java.lang.Boolean r6 = r4.f31693g     // Catch: java.lang.SecurityException -> L3e
            if (r6 != 0) goto L46
            java.lang.String r6 = "com.google.android.gms"
            java.lang.String r2 = r4.f31694h     // Catch: java.lang.SecurityException -> L3e
            boolean r6 = r6.equals(r2)     // Catch: java.lang.SecurityException -> L3e
            if (r6 != 0) goto L3a
            com.google.android.gms.measurement.internal.ge r6 = r4.f31692a     // Catch: java.lang.SecurityException -> L3e
            android.content.Context r2 = r6.mo36890d()     // Catch: java.lang.SecurityException -> L3e
            int r3 = android.os.Binder.getCallingUid()     // Catch: java.lang.SecurityException -> L3e
            boolean r2 = n00.AbstractC19284r.m61945a(r2, r3)     // Catch: java.lang.SecurityException -> L3e
            if (r2 != 0) goto L3a
            android.content.Context r6 = r6.mo36890d()     // Catch: java.lang.SecurityException -> L3e
            a00.h r6 = a00.C0021h.m66a(r6)     // Catch: java.lang.SecurityException -> L3e
            int r2 = android.os.Binder.getCallingUid()     // Catch: java.lang.SecurityException -> L3e
            boolean r6 = r6.m70c(r2)     // Catch: java.lang.SecurityException -> L3e
            if (r6 == 0) goto L3c
        L3a:
            r6 = 1
            goto L40
        L3c:
            r6 = 0
            goto L40
        L3e:
            r6 = move-exception
            goto L7d
        L40:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.SecurityException -> L3e
            r4.f31693g = r6     // Catch: java.lang.SecurityException -> L3e
        L46:
            java.lang.Boolean r6 = r4.f31693g     // Catch: java.lang.SecurityException -> L3e
            boolean r6 = r6.booleanValue()     // Catch: java.lang.SecurityException -> L3e
            if (r6 != 0) goto L6c
        L4e:
            java.lang.String r6 = r4.f31694h     // Catch: java.lang.SecurityException -> L3e
            if (r6 != 0) goto L64
            com.google.android.gms.measurement.internal.ge r6 = r4.f31692a     // Catch: java.lang.SecurityException -> L3e
            android.content.Context r6 = r6.mo36890d()     // Catch: java.lang.SecurityException -> L3e
            int r2 = android.os.Binder.getCallingUid()     // Catch: java.lang.SecurityException -> L3e
            boolean r6 = a00.AbstractC0019g.m58m(r6, r2, r5)     // Catch: java.lang.SecurityException -> L3e
            if (r6 == 0) goto L64
            r4.f31694h = r5     // Catch: java.lang.SecurityException -> L3e
        L64:
            java.lang.String r6 = r4.f31694h     // Catch: java.lang.SecurityException -> L3e
            boolean r6 = r5.equals(r6)     // Catch: java.lang.SecurityException -> L3e
            if (r6 == 0) goto L6d
        L6c:
            return
        L6d:
            java.lang.SecurityException r6 = new java.lang.SecurityException     // Catch: java.lang.SecurityException -> L3e
            java.lang.String r2 = "Unknown calling package name '%s'."
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.SecurityException -> L3e
            r1[r0] = r5     // Catch: java.lang.SecurityException -> L3e
            java.lang.String r0 = java.lang.String.format(r2, r1)     // Catch: java.lang.SecurityException -> L3e
            r6.<init>(r0)     // Catch: java.lang.SecurityException -> L3e
            throw r6     // Catch: java.lang.SecurityException -> L3e
        L7d:
            com.google.android.gms.measurement.internal.ge r0 = r4.f31692a
            com.google.android.gms.measurement.internal.u5 r0 = r0.mo36887a()
            com.google.android.gms.measurement.internal.s5 r0 = r0.m37580o()
            java.lang.Object r5 = com.google.android.gms.measurement.internal.C10687u5.m37575x(r5)
            java.lang.String r1 = "Measurement Service called with invalid calling package. appId"
            r0.m37557b(r1, r5)
            throw r6
        L91:
            com.google.android.gms.measurement.internal.ge r5 = r4.f31692a
            com.google.android.gms.measurement.internal.u5 r5 = r5.mo36887a()
            com.google.android.gms.measurement.internal.s5 r5 = r5.m37580o()
            java.lang.String r6 = "Measurement Service called without app package"
            r5.m37556a(r6)
            java.lang.SecurityException r5 = new java.lang.SecurityException
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.BinderC10466g8.m36953L2(java.lang.String, boolean):void");
    }

    /* renamed from: M2 */
    public final void m36954M2(zzbg zzbgVar, zzr zzrVar) {
        C10472ge c10472ge = this.f31692a;
        C10704v6 c10704v6M36981D0 = c10472ge.m36981D0();
        String str = zzrVar.f32580a;
        C9263d1 c9263d1 = TextUtils.isEmpty(str) ? null : (C9263d1) c10704v6M36981D0.f32241j.get(str);
        if (c9263d1 == null) {
            this.f31692a.mo36887a().m37588w().m37557b("EES not loaded for", zzrVar.f32580a);
            m36951J2(zzbgVar, zzrVar);
            return;
        }
        try {
            Map mapM37245Z = c10472ge.m36993K0().m37245Z(zzbgVar.f32553b.m37704Q0(), true);
            String str2 = zzbgVar.f32552a;
            String strM37250a = AbstractC10562m8.m37250a(str2);
            if (strM37250a != null) {
                str2 = strM37250a;
            }
            if (c9263d1.m34837b(new C9227b(str2, zzbgVar.f32555d, mapM37245Z))) {
                if (c9263d1.m34838c()) {
                    C10472ge c10472ge2 = this.f31692a;
                    c10472ge2.mo36887a().m37588w().m37557b("EES edited event", zzbgVar.f32552a);
                    m36951J2(c10472ge2.m36993K0().m37246m(c9263d1.m34840e().m34794c()), zzrVar);
                } else {
                    m36951J2(zzbgVar, zzrVar);
                }
                if (c9263d1.m34839d()) {
                    for (C9227b c9227b : c9263d1.m34840e().m34797f()) {
                        C10472ge c10472ge3 = this.f31692a;
                        c10472ge3.mo36887a().m37588w().m37557b("EES logging created event", c9227b.m34732b());
                        m36951J2(c10472ge3.m36993K0().m37246m(c9227b), zzrVar);
                    }
                    return;
                }
                return;
            }
        } catch (zzd unused) {
            this.f31692a.mo36887a().m37580o().m37558c("EES error. appId, eventName", zzrVar.f32581b, zzbgVar.f32552a);
        }
        this.f31692a.mo36887a().m37588w().m37557b("EES was not applied to event", zzbgVar.f32552a);
        m36951J2(zzbgVar, zzrVar);
    }

    /* renamed from: N2 */
    public final zzbg m36955N2(zzbg zzbgVar, zzr zzrVar) {
        zzbe zzbeVar;
        if (Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(zzbgVar.f32552a) && (zzbeVar = zzbgVar.f32553b) != null && zzbeVar.m37710x0() != 0) {
            String strM37706d0 = zzbeVar.m37706d0("_cis");
            if ("referrer broadcast".equals(strM37706d0) || "referrer API".equals(strM37706d0)) {
                this.f31692a.mo36887a().m37586u().m37557b("Event has been filtered ", zzbgVar.toString());
                return new zzbg("_cmpx", zzbeVar, zzbgVar.f32554c, zzbgVar.f32555d);
            }
        }
        return zzbgVar;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: O */
    public final List mo36721O(String str, String str2, String str3) {
        m36953L2(str, true);
        try {
            return (List) this.f31692a.mo36888b().m36703r(new CallableC10593o7(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e11) {
            this.f31692a.mo36887a().m37580o().m37557b("Failed to get conditional user properties as", e11);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: O0 */
    public final List mo36722O0(zzr zzrVar, boolean z11) {
        m36952K2(zzrVar, false);
        String str = zzrVar.f32580a;
        AbstractC13910m.m49335l(str);
        try {
            List<C10584ne> list = (List) this.f31692a.mo36888b().m36703r(new CallableC10449f7(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C10584ne c10584ne : list) {
                if (z11 || !C10616pe.m37396N(c10584ne.f31994c)) {
                    arrayList.add(new zzpk(c10584ne));
                }
            }
            return arrayList;
        } catch (InterruptedException e11) {
            e = e11;
            this.f31692a.mo36887a().m37580o().m37558c("Failed to get user properties. appId", C10687u5.m37575x(zzrVar.f32580a), e);
            return null;
        } catch (ExecutionException e12) {
            e = e12;
            this.f31692a.mo36887a().m37580o().m37558c("Failed to get user properties. appId", C10687u5.m37575x(zzrVar.f32580a), e);
            return null;
        }
    }

    /* renamed from: O2 */
    public final void m36956O2(Runnable runnable) {
        AbstractC13910m.m49335l(runnable);
        C10472ge c10472ge = this.f31692a;
        if (c10472ge.mo36888b().m36701p()) {
            runnable.run();
        } else {
            c10472ge.mo36888b().m36705t(runnable);
        }
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: T */
    public final void mo36723T(final zzr zzrVar) {
        AbstractC13910m.m49329f(zzrVar.f32580a);
        AbstractC13910m.m49335l(zzrVar.f32598s);
        m36943B2(new Runnable() { // from class: com.google.android.gms.measurement.internal.f8
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31666a.m36944C2(zzrVar);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: V */
    public final List mo36724V(zzr zzrVar, Bundle bundle) {
        m36952K2(zzrVar, false);
        AbstractC13910m.m49335l(zzrVar.f32580a);
        C10472ge c10472ge = this.f31692a;
        if (!c10472ge.m36977B0().m37142H(null, AbstractC10734x4.f32371Z0)) {
            try {
                return (List) this.f31692a.mo36888b().m36703r(new CallableC10753y7(this, zzrVar, bundle)).get();
            } catch (InterruptedException | ExecutionException e11) {
                this.f31692a.mo36887a().m37580o().m37558c("Failed to get trigger URIs. appId", C10687u5.m37575x(zzrVar.f32580a), e11);
                return Collections.EMPTY_LIST;
            }
        }
        try {
            return (List) c10472ge.mo36888b().m36704s(new CallableC10737x7(this, zzrVar, bundle)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e12) {
            this.f31692a.mo36887a().m37580o().m37558c("Failed to get trigger URIs. appId", C10687u5.m37575x(zzrVar.f32580a), e12);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: W1 */
    public final zzao mo36725W1(zzr zzrVar) {
        m36952K2(zzrVar, false);
        AbstractC13910m.m49329f(zzrVar.f32580a);
        try {
            return (zzao) this.f31692a.mo36888b().m36704s(new CallableC10657s7(this, zzrVar)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e11) {
            this.f31692a.mo36887a().m37580o().m37558c("Failed to get consent. appId", C10687u5.m37575x(zzrVar.f32580a), e11);
            return new zzao(null);
        }
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: Y */
    public final void mo36726Y(zzbg zzbgVar, zzr zzrVar) {
        AbstractC13910m.m49335l(zzbgVar);
        m36952K2(zzrVar, false);
        m36956O2(new RunnableC10673t7(this, zzbgVar, zzrVar));
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: Y0 */
    public final void mo36727Y0(zzbg zzbgVar, String str, String str2) {
        AbstractC13910m.m49335l(zzbgVar);
        AbstractC13910m.m49329f(str);
        m36953L2(str, true);
        m36956O2(new RunnableC10689u7(this, zzbgVar, str));
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: Z */
    public final void mo36728Z(zzr zzrVar) {
        m36952K2(zzrVar, false);
        m36956O2(new RunnableC10609p7(this, zzrVar));
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: a2 */
    public final void mo36729a2(final Bundle bundle, final zzr zzrVar) {
        m36952K2(zzrVar, false);
        final String str = zzrVar.f32580a;
        AbstractC13910m.m49335l(str);
        m36956O2(new Runnable() { // from class: com.google.android.gms.measurement.internal.e8
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws SQLException {
                this.f31628a.m36949H2(bundle, str, zzrVar);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: b0 */
    public final void mo36730b0(final zzr zzrVar) {
        AbstractC13910m.m49329f(zzrVar.f32580a);
        AbstractC13910m.m49335l(zzrVar.f32598s);
        m36943B2(new Runnable() { // from class: com.google.android.gms.measurement.internal.z7
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f32518a.m36945D2(zzrVar);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: d1 */
    public final void mo36731d1(long j11, String str, String str2, String str3) {
        m36956O2(new RunnableC10497i7(this, str2, str3, str, j11));
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: e0 */
    public final byte[] mo36732e0(zzbg zzbgVar, String str) {
        AbstractC13910m.m49329f(str);
        AbstractC13910m.m49335l(zzbgVar);
        m36953L2(str, true);
        C10472ge c10472ge = this.f31692a;
        C10655s5 c10655s5M37587v = c10472ge.mo36887a().m37587v();
        C10575n5 c10575n5M36997M0 = c10472ge.m36997M0();
        String str2 = zzbgVar.f32552a;
        c10655s5M37587v.m37557b("Log and bundle. event", c10575n5M36997M0.m37261a(str2));
        long jMo61914a = c10472ge.mo36891e().mo61914a() / 1000000;
        try {
            byte[] bArr = (byte[]) c10472ge.mo36888b().m36704s(new CallableC10705v7(this, zzbgVar, str)).get();
            if (bArr == null) {
                c10472ge.mo36887a().m37580o().m37557b("Log and bundle returned null. appId", C10687u5.m37575x(str));
                bArr = new byte[0];
            }
            c10472ge.mo36887a().m37587v().m37559d("Log and bundle processed. event, size, time_ms", c10472ge.m36997M0().m37261a(str2), Integer.valueOf(bArr.length), Long.valueOf((c10472ge.mo36891e().mo61914a() / 1000000) - jMo61914a));
            return bArr;
        } catch (InterruptedException e11) {
            e = e11;
            C10472ge c10472ge2 = this.f31692a;
            c10472ge2.mo36887a().m37580o().m37559d("Failed to log and bundle. appId, event, error", C10687u5.m37575x(str), c10472ge2.m36997M0().m37261a(zzbgVar.f32552a), e);
            return null;
        } catch (ExecutionException e12) {
            e = e12;
            C10472ge c10472ge22 = this.f31692a;
            c10472ge22.mo36887a().m37580o().m37559d("Failed to log and bundle. appId, event, error", C10687u5.m37575x(str), c10472ge22.m36997M0().m37261a(zzbgVar.f32552a), e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: e1 */
    public final void mo36733e1(zzr zzrVar) {
        String str = zzrVar.f32580a;
        AbstractC13910m.m49329f(str);
        m36953L2(str, false);
        m36956O2(new RunnableC10625q7(this, zzrVar));
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: g0 */
    public final void mo36734g0(zzah zzahVar) {
        AbstractC13910m.m49335l(zzahVar);
        AbstractC13910m.m49335l(zzahVar.f32541c);
        AbstractC13910m.m49329f(zzahVar.f32539a);
        m36953L2(zzahVar.f32539a, true);
        m36956O2(new RunnableC10529k7(this, new zzah(zzahVar)));
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: i2 */
    public final void mo36735i2(zzr zzrVar) {
        m36952K2(zzrVar, false);
        m36956O2(new RunnableC10465g7(this, zzrVar));
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: j2 */
    public final void mo36736j2(zzr zzrVar) {
        m36952K2(zzrVar, false);
        m36956O2(new RunnableC10481h7(this, zzrVar));
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: l2 */
    public final List mo36737l2(String str, String str2, boolean z11, zzr zzrVar) {
        m36952K2(zzrVar, false);
        String str3 = zzrVar.f32580a;
        AbstractC13910m.m49335l(str3);
        try {
            List<C10584ne> list = (List) this.f31692a.mo36888b().m36703r(new CallableC10545l7(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C10584ne c10584ne : list) {
                if (z11 || !C10616pe.m37396N(c10584ne.f31994c)) {
                    arrayList.add(new zzpk(c10584ne));
                }
            }
            return arrayList;
        } catch (InterruptedException e11) {
            e = e11;
            this.f31692a.mo36887a().m37580o().m37558c("Failed to query user properties. appId", C10687u5.m37575x(zzrVar.f32580a), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e12) {
            e = e12;
            this.f31692a.mo36887a().m37580o().m37558c("Failed to query user properties. appId", C10687u5.m37575x(zzrVar.f32580a), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: n */
    public final List mo36738n(String str, String str2, String str3, boolean z11) {
        m36953L2(str, true);
        try {
            List<C10584ne> list = (List) this.f31692a.mo36888b().m36703r(new CallableC10561m7(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C10584ne c10584ne : list) {
                if (z11 || !C10616pe.m37396N(c10584ne.f31994c)) {
                    arrayList.add(new zzpk(c10584ne));
                }
            }
            return arrayList;
        } catch (InterruptedException e11) {
            e = e11;
            this.f31692a.mo36887a().m37580o().m37558c("Failed to get user properties as. appId", C10687u5.m37575x(str), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e12) {
            e = e12;
            this.f31692a.mo36887a().m37580o().m37558c("Failed to get user properties as. appId", C10687u5.m37575x(str), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: q */
    public final void mo36739q(zzah zzahVar, zzr zzrVar) {
        AbstractC13910m.m49335l(zzahVar);
        AbstractC13910m.m49335l(zzahVar.f32541c);
        m36952K2(zzrVar, false);
        zzah zzahVar2 = new zzah(zzahVar);
        zzahVar2.f32539a = zzrVar.f32580a;
        m36956O2(new RunnableC10513j7(this, zzahVar2, zzrVar));
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: q2 */
    public final List mo36740q2(String str, String str2, zzr zzrVar) {
        m36952K2(zzrVar, false);
        String str3 = zzrVar.f32580a;
        AbstractC13910m.m49335l(str3);
        try {
            return (List) this.f31692a.mo36888b().m36703r(new CallableC10577n7(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e11) {
            this.f31692a.mo36887a().m37580o().m37557b("Failed to get conditional user properties", e11);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: t1 */
    public final void mo36741t1(final zzr zzrVar, final Bundle bundle, final InterfaceC10431e5 interfaceC10431e5) {
        m36952K2(zzrVar, false);
        final String str = (String) AbstractC13910m.m49335l(zzrVar.f32580a);
        this.f31692a.mo36888b().m36705t(new Runnable() { // from class: com.google.android.gms.measurement.internal.a8
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31423a.m36946E2(zzrVar, bundle, interfaceC10431e5, str);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: x2 */
    public final void mo36742x2(zzr zzrVar) {
        AbstractC13910m.m49329f(zzrVar.f32580a);
        AbstractC13910m.m49335l(zzrVar.f32598s);
        m36943B2(new RunnableC10641r7(this, zzrVar));
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: z0 */
    public final void mo36743z0(zzr zzrVar, final zzon zzonVar, final InterfaceC10479h5 interfaceC10479h5) {
        m36952K2(zzrVar, false);
        final String str = (String) AbstractC13910m.m49335l(zzrVar.f32580a);
        this.f31692a.mo36888b().m36705t(new Runnable() { // from class: com.google.android.gms.measurement.internal.b8
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31496a.m36947F2(str, zzonVar, interfaceC10479h5);
            }
        });
    }
}
