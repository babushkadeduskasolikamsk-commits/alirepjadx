package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.collection.C1377a;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.measurement.AbstractBinderC9534t1;
import com.google.android.gms.internal.measurement.InterfaceC9213a2;
import com.google.android.gms.internal.measurement.InterfaceC9264d2;
import com.google.android.gms.internal.measurement.InterfaceC9298f2;
import com.google.android.gms.internal.measurement.InterfaceC9599x1;
import com.google.android.gms.internal.measurement.zzdd;
import com.google.android.gms.internal.measurement.zzdf;
import d00.AbstractC13910m;
import java.net.MalformedURLException;
import java.util.Map;
import q00.BinderC20341b;
import q00.InterfaceC20340a;

@DynamiteApi
/* loaded from: classes.dex */
public class AppMeasurementDynamiteService extends AbstractBinderC9534t1 {

    /* renamed from: a */
    public C10433e7 f31391a = null;

    /* renamed from: g */
    public final Map f31392g = new C1377a();

    /* renamed from: B2 */
    public final void m36680B2() {
        if (this.f31391a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    /* renamed from: C2 */
    public final void m36681C2(InterfaceC9599x1 interfaceC9599x1, String str) {
        m36680B2();
        this.f31391a.m36874C().m37427a0(interfaceC9599x1, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void beginAdUnitExposure(@NonNull String str, long j11) throws RemoteException {
        m36680B2();
        this.f31391a.m36884M().m37680i(str, j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void clearConditionalUserProperty(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) throws RemoteException {
        m36680B2();
        this.f31391a.m36873B().m37282O(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void clearMeasurementEnabled(long j11) throws RemoteException {
        m36680B2();
        this.f31391a.m36873B().m37306m0(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void endAdUnitExposure(@NonNull String str, long j11) throws RemoteException {
        m36680B2();
        this.f31391a.m36884M().m37681j(str, j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void generateEventId(InterfaceC9599x1 interfaceC9599x1) throws RemoteException {
        m36680B2();
        long jM37440p0 = this.f31391a.m36874C().m37440p0();
        m36680B2();
        this.f31391a.m36874C().m37428b0(interfaceC9599x1, jM37440p0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void getAppInstanceId(InterfaceC9599x1 interfaceC9599x1) throws RemoteException {
        m36680B2();
        this.f31391a.mo36888b().m36705t(new RunnableC10401c7(this, interfaceC9599x1));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void getCachedAppInstanceId(InterfaceC9599x1 interfaceC9599x1) throws RemoteException {
        m36680B2();
        m36681C2(interfaceC9599x1, this.f31391a.m36873B().m37271D());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void getConditionalUserProperties(String str, String str2, InterfaceC9599x1 interfaceC9599x1) throws RemoteException {
        m36680B2();
        this.f31391a.mo36888b().m36705t(new RunnableC10421db(this, interfaceC9599x1, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void getCurrentScreenClass(InterfaceC9599x1 interfaceC9599x1) throws RemoteException {
        m36680B2();
        m36681C2(interfaceC9599x1, this.f31391a.m36873B().m37285R());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void getCurrentScreenName(InterfaceC9599x1 interfaceC9599x1) throws RemoteException {
        m36680B2();
        m36681C2(interfaceC9599x1, this.f31391a.m36873B().m37284Q());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void getGmpAppId(InterfaceC9599x1 interfaceC9599x1) throws RemoteException {
        String strM37635a;
        m36680B2();
        C10580na c10580naM36873B = this.f31391a.m36873B();
        try {
            strM37635a = AbstractC10708va.m37635a(c10580naM36873B.f31753a.mo36890d(), "google_app_id", c10580naM36873B.f31753a.m36879H());
        } catch (IllegalStateException e11) {
            c10580naM36873B.f31753a.mo36887a().m37580o().m37557b("getGoogleAppId failed with exception", e11);
            strM37635a = null;
        }
        m36681C2(interfaceC9599x1, strM37635a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void getMaxUserProperties(String str, InterfaceC9599x1 interfaceC9599x1) throws RemoteException {
        m36680B2();
        this.f31391a.m36873B().m37279L(str);
        m36680B2();
        this.f31391a.m36874C().m37429c0(interfaceC9599x1, 25);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void getSessionId(InterfaceC9599x1 interfaceC9599x1) throws RemoteException {
        m36680B2();
        C10580na c10580naM36873B = this.f31391a.m36873B();
        c10580naM36873B.f31753a.mo36888b().m36705t(new RunnableC10563m9(c10580naM36873B, interfaceC9599x1));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void getTestFlag(InterfaceC9599x1 interfaceC9599x1, int i11) throws RemoteException {
        m36680B2();
        if (i11 == 0) {
            this.f31391a.m36874C().m37427a0(interfaceC9599x1, this.f31391a.m36873B().m37302i0());
            return;
        }
        if (i11 == 1) {
            this.f31391a.m36874C().m37428b0(interfaceC9599x1, this.f31391a.m36873B().m37303j0().longValue());
            return;
        }
        if (i11 != 2) {
            if (i11 == 3) {
                this.f31391a.m36874C().m37429c0(interfaceC9599x1, this.f31391a.m36873B().m37304k0().intValue());
                return;
            } else {
                if (i11 != 4) {
                    return;
                }
                this.f31391a.m36874C().m37431e0(interfaceC9599x1, this.f31391a.m36873B().m37301h0().booleanValue());
                return;
            }
        }
        C10616pe c10616peM36874C = this.f31391a.m36874C();
        double dDoubleValue = this.f31391a.m36873B().m37305l0().doubleValue();
        Bundle bundle = new Bundle();
        bundle.putDouble("r", dDoubleValue);
        try {
            interfaceC9599x1.mo35477a(bundle);
        } catch (RemoteException e11) {
            c10616peM36874C.f31753a.mo36887a().m37583r().m37557b("Error returning double value to wrapper", e11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void getUserProperties(String str, String str2, boolean z11, InterfaceC9599x1 interfaceC9599x1) throws RemoteException {
        m36680B2();
        this.f31391a.mo36888b().m36705t(new RunnableC10387b9(this, interfaceC9599x1, str, str2, z11));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void initForTests(@NonNull Map map) throws RemoteException {
        m36680B2();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void initialize(InterfaceC20340a interfaceC20340a, zzdd zzddVar, long j11) throws RemoteException {
        C10433e7 c10433e7 = this.f31391a;
        if (c10433e7 == null) {
            this.f31391a = C10433e7.m36866O((Context) AbstractC13910m.m49335l((Context) BinderC20341b.m65072C2(interfaceC20340a)), zzddVar, Long.valueOf(j11));
        } else {
            c10433e7.mo36887a().m37583r().m37556a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void isDataCollectionEnabled(InterfaceC9599x1 interfaceC9599x1) throws RemoteException {
        m36680B2();
        this.f31391a.mo36888b().m36705t(new RunnableC10422dc(this, interfaceC9599x1));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void logEvent(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle, boolean z11, boolean z12, long j11) throws RemoteException {
        m36680B2();
        this.f31391a.m36873B().m37312q(str, str2, bundle, z11, z12, j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC9599x1 interfaceC9599x1, long j11) throws RemoteException {
        m36680B2();
        AbstractC13910m.m49329f(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.f31391a.mo36888b().m36705t(new RunnableC10418d8(this, interfaceC9599x1, new zzbg(str2, new zzbe(bundle), "app", j11), str));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void logHealthData(int i11, @NonNull String str, @NonNull InterfaceC20340a interfaceC20340a, @NonNull InterfaceC20340a interfaceC20340a2, @NonNull InterfaceC20340a interfaceC20340a3) throws RemoteException {
        m36680B2();
        this.f31391a.mo36887a().m37589y(i11, true, false, str, interfaceC20340a == null ? null : BinderC20341b.m65072C2(interfaceC20340a), interfaceC20340a2 == null ? null : BinderC20341b.m65072C2(interfaceC20340a2), interfaceC20340a3 != null ? BinderC20341b.m65072C2(interfaceC20340a3) : null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void onActivityCreated(@NonNull InterfaceC20340a interfaceC20340a, @NonNull Bundle bundle, long j11) throws RemoteException {
        m36680B2();
        onActivityCreatedByScionActivityInfo(zzdf.m36251i((Activity) AbstractC13910m.m49335l((Activity) BinderC20341b.m65072C2(interfaceC20340a))), bundle, j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void onActivityCreatedByScionActivityInfo(zzdf zzdfVar, Bundle bundle, long j11) {
        m36680B2();
        C10755y9 c10755y9 = this.f31391a.m36873B().f31967c;
        if (c10755y9 != null) {
            this.f31391a.m36873B().m37300g0();
            c10755y9.mo37665e(zzdfVar, bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void onActivityDestroyed(@NonNull InterfaceC20340a interfaceC20340a, long j11) throws RemoteException {
        m36680B2();
        onActivityDestroyedByScionActivityInfo(zzdf.m36251i((Activity) AbstractC13910m.m49335l((Activity) BinderC20341b.m65072C2(interfaceC20340a))), j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void onActivityDestroyedByScionActivityInfo(zzdf zzdfVar, long j11) throws RemoteException {
        m36680B2();
        C10755y9 c10755y9 = this.f31391a.m36873B().f31967c;
        if (c10755y9 != null) {
            this.f31391a.m36873B().m37300g0();
            c10755y9.mo37662b(zzdfVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void onActivityPaused(@NonNull InterfaceC20340a interfaceC20340a, long j11) throws RemoteException {
        m36680B2();
        onActivityPausedByScionActivityInfo(zzdf.m36251i((Activity) AbstractC13910m.m49335l((Activity) BinderC20341b.m65072C2(interfaceC20340a))), j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void onActivityPausedByScionActivityInfo(zzdf zzdfVar, long j11) throws RemoteException {
        m36680B2();
        C10755y9 c10755y9 = this.f31391a.m36873B().f31967c;
        if (c10755y9 != null) {
            this.f31391a.m36873B().m37300g0();
            c10755y9.mo37661a(zzdfVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void onActivityResumed(@NonNull InterfaceC20340a interfaceC20340a, long j11) throws RemoteException {
        m36680B2();
        onActivityResumedByScionActivityInfo(zzdf.m36251i((Activity) AbstractC13910m.m49335l((Activity) BinderC20341b.m65072C2(interfaceC20340a))), j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void onActivityResumedByScionActivityInfo(zzdf zzdfVar, long j11) throws RemoteException {
        m36680B2();
        C10755y9 c10755y9 = this.f31391a.m36873B().f31967c;
        if (c10755y9 != null) {
            this.f31391a.m36873B().m37300g0();
            c10755y9.mo37664d(zzdfVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void onActivitySaveInstanceState(InterfaceC20340a interfaceC20340a, InterfaceC9599x1 interfaceC9599x1, long j11) throws RemoteException {
        m36680B2();
        onActivitySaveInstanceStateByScionActivityInfo(zzdf.m36251i((Activity) AbstractC13910m.m49335l((Activity) BinderC20341b.m65072C2(interfaceC20340a))), interfaceC9599x1, j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void onActivitySaveInstanceStateByScionActivityInfo(zzdf zzdfVar, InterfaceC9599x1 interfaceC9599x1, long j11) throws RemoteException {
        m36680B2();
        C10755y9 c10755y9 = this.f31391a.m36873B().f31967c;
        Bundle bundle = new Bundle();
        if (c10755y9 != null) {
            this.f31391a.m36873B().m37300g0();
            c10755y9.mo37663c(zzdfVar, bundle);
        }
        try {
            interfaceC9599x1.mo35477a(bundle);
        } catch (RemoteException e11) {
            this.f31391a.mo36887a().m37583r().m37557b("Error returning bundle value to wrapper", e11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void onActivityStarted(@NonNull InterfaceC20340a interfaceC20340a, long j11) throws RemoteException {
        m36680B2();
        onActivityStartedByScionActivityInfo(zzdf.m36251i((Activity) AbstractC13910m.m49335l((Activity) BinderC20341b.m65072C2(interfaceC20340a))), j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void onActivityStartedByScionActivityInfo(zzdf zzdfVar, long j11) throws RemoteException {
        m36680B2();
        if (this.f31391a.m36873B().f31967c != null) {
            this.f31391a.m36873B().m37300g0();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void onActivityStopped(@NonNull InterfaceC20340a interfaceC20340a, long j11) throws RemoteException {
        m36680B2();
        onActivityStoppedByScionActivityInfo(zzdf.m36251i((Activity) AbstractC13910m.m49335l((Activity) BinderC20341b.m65072C2(interfaceC20340a))), j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void onActivityStoppedByScionActivityInfo(zzdf zzdfVar, long j11) throws RemoteException {
        m36680B2();
        if (this.f31391a.m36873B().f31967c != null) {
            this.f31391a.m36873B().m37300g0();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void performAction(Bundle bundle, InterfaceC9599x1 interfaceC9599x1, long j11) throws RemoteException {
        m36680B2();
        interfaceC9599x1.mo35477a(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void registerOnMeasurementEventListener(InterfaceC9264d2 interfaceC9264d2) throws RemoteException {
        InterfaceC10626q8 c10632qe;
        m36680B2();
        Map map = this.f31392g;
        synchronized (map) {
            try {
                c10632qe = (InterfaceC10626q8) map.get(Integer.valueOf(interfaceC9264d2.mo34739f()));
                if (c10632qe == null) {
                    c10632qe = new C10632qe(this, interfaceC9264d2);
                    map.put(Integer.valueOf(interfaceC9264d2.mo34739f()), c10632qe);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f31391a.m36873B().m37277J(c10632qe);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void resetAnalyticsData(long j11) throws RemoteException {
        m36680B2();
        this.f31391a.m36873B().m37274G(j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void retrieveAndUploadBatches(final InterfaceC9213a2 interfaceC9213a2) throws MalformedURLException {
        m36680B2();
        this.f31391a.m36873B().m37313q0(new Runnable() { // from class: com.google.android.gms.measurement.internal.ed
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                try {
                    interfaceC9213a2.mo34704e();
                } catch (RemoteException e11) {
                    ((C10433e7) AbstractC13910m.m49335l(this.f31649a.f31391a)).mo36887a().m37583r().m37557b("Failed to call IDynamiteUploadBatchesCallback", e11);
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void setConditionalUserProperty(@NonNull Bundle bundle, long j11) throws RemoteException {
        m36680B2();
        if (bundle == null) {
            this.f31391a.mo36887a().m37580o().m37556a("Conditional user property must not be null");
        } else {
            this.f31391a.m36873B().m37281N(bundle, j11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void setConsent(@NonNull Bundle bundle, long j11) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void setConsentThirdParty(@NonNull Bundle bundle, long j11) throws RemoteException {
        m36680B2();
        this.f31391a.m36873B().m37307n0(bundle, -20, j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void setCurrentScreen(@NonNull InterfaceC20340a interfaceC20340a, @NonNull String str, @NonNull String str2, long j11) throws RemoteException {
        m36680B2();
        setCurrentScreenByScionActivityInfo(zzdf.m36251i((Activity) AbstractC13910m.m49335l((Activity) BinderC20341b.m65072C2(interfaceC20340a))), str, str2, j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void setCurrentScreenByScionActivityInfo(zzdf zzdfVar, String str, String str2, long j11) throws RemoteException {
        m36680B2();
        this.f31391a.m36880I().m36920t(zzdfVar, str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void setDataCollectionEnabled(boolean z11) throws RemoteException {
        m36680B2();
        C10580na c10580naM36873B = this.f31391a.m36873B();
        c10580naM36873B.m36686j();
        c10580naM36873B.f31753a.mo36888b().m36705t(new RunnableC10754y8(c10580naM36873B, z11));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void setDefaultEventParameters(@NonNull Bundle bundle) {
        m36680B2();
        final C10580na c10580naM36873B = this.f31391a.m36873B();
        final Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        c10580naM36873B.f31753a.mo36888b().m36705t(new Runnable() { // from class: com.google.android.gms.measurement.internal.ga
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                c10580naM36873B.m37287T(bundle2);
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void setEventInterceptor(InterfaceC9264d2 interfaceC9264d2) throws RemoteException {
        m36680B2();
        C10376ae c10376ae = new C10376ae(this, interfaceC9264d2);
        if (this.f31391a.mo36888b().m36701p()) {
            this.f31391a.m36873B().m37276I(c10376ae);
        } else {
            this.f31391a.mo36888b().m36705t(new RunnableC10388ba(this, c10376ae));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void setInstanceIdProvider(InterfaceC9298f2 interfaceC9298f2) throws RemoteException {
        m36680B2();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void setMeasurementEnabled(boolean z11, long j11) throws RemoteException {
        m36680B2();
        this.f31391a.m36873B().m37306m0(Boolean.valueOf(z11));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void setMinimumSessionDuration(long j11) throws RemoteException {
        m36680B2();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void setSessionTimeoutDuration(long j11) throws RemoteException {
        m36680B2();
        C10580na c10580naM36873B = this.f31391a.m36873B();
        c10580naM36873B.f31753a.mo36888b().m36705t(new RunnableC10371a9(c10580naM36873B, j11));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void setSgtmDebugInfo(@NonNull Intent intent) throws RemoteException {
        m36680B2();
        C10580na c10580naM36873B = this.f31391a.m36873B();
        Uri data = intent.getData();
        if (data == null) {
            c10580naM36873B.f31753a.mo36887a().m37586u().m37556a("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter == null || !queryParameter.equals("1")) {
            C10433e7 c10433e7 = c10580naM36873B.f31753a;
            c10433e7.mo36887a().m37586u().m37556a("[sgtm] Preview Mode was not enabled.");
            c10433e7.m36904w().m37151Q(null);
        } else {
            String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
            if (TextUtils.isEmpty(queryParameter2)) {
                return;
            }
            C10433e7 c10433e72 = c10580naM36873B.f31753a;
            c10433e72.mo36887a().m37586u().m37557b("[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ", queryParameter2);
            c10433e72.m36904w().m37151Q(queryParameter2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void setUserId(@NonNull final String str, long j11) throws RemoteException {
        m36680B2();
        final C10580na c10580naM36873B = this.f31391a.m36873B();
        if (str != null && TextUtils.isEmpty(str)) {
            c10580naM36873B.f31753a.mo36887a().m37583r().m37556a("User ID must be non-empty or null");
        } else {
            c10580naM36873B.f31753a.mo36888b().m36705t(new Runnable() { // from class: com.google.android.gms.measurement.internal.ha
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    C10433e7 c10433e7 = c10580naM36873B.f31753a;
                    if (c10433e7.m36883L().m37076x(str)) {
                        c10433e7.m36883L().m37068p();
                    }
                }
            });
            c10580naM36873B.m37328z(null, "_id", str, true, j11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void setUserProperty(@NonNull String str, @NonNull String str2, @NonNull InterfaceC20340a interfaceC20340a, boolean z11, long j11) throws SecurityException, RemoteException {
        m36680B2();
        this.f31391a.m36873B().m37328z(str, str2, BinderC20341b.m65072C2(interfaceC20340a), z11, j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public void unregisterOnMeasurementEventListener(InterfaceC9264d2 interfaceC9264d2) throws RemoteException {
        InterfaceC10626q8 c10632qe;
        m36680B2();
        Map map = this.f31392g;
        synchronized (map) {
            c10632qe = (InterfaceC10626q8) map.remove(Integer.valueOf(interfaceC9264d2.mo34739f()));
        }
        if (c10632qe == null) {
            c10632qe = new C10632qe(this, interfaceC9264d2);
        }
        this.f31391a.m36873B().m37278K(c10632qe);
    }
}
