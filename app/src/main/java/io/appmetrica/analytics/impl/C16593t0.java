package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.StartupParamsCallback;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.t0 */
/* loaded from: classes6.dex */
public final class C16593t0 implements InterfaceC16653va {

    /* renamed from: a */
    public final C16065Xk f48596a;

    /* renamed from: b */
    public final C15700If f48597b;

    /* renamed from: c */
    public final C16035We f48598c;

    /* renamed from: d */
    public final C15702Ih f48599d;

    /* renamed from: e */
    public final C15990Uh f48600e;

    /* renamed from: f */
    public final C15567D7 f48601f;

    /* renamed from: g */
    public final C16070Y1 f48602g;

    /* renamed from: h */
    public final C16288gk f48603h;

    /* renamed from: i */
    public volatile C16080Yb f48604i;

    public C16593t0(Context context, InterfaceC16628ua interfaceC16628ua, C16557re c16557re) {
        this(context, interfaceC16628ua, c16557re, new C16618u0(), C16647v4.m55487h());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    @WorkerThread
    /* renamed from: a */
    public final void mo55411a(@NonNull AppMetricaConfig appMetricaConfig, @NonNull AppMetricaConfig appMetricaConfig2) {
        C16408lf c16408lfM54012a = AbstractC15793Mb.m54012a(appMetricaConfig2.apiKey);
        boolean z11 = this.f48601f.f45993f;
        if (this.f48604i != null) {
            if (c16408lfM54012a.f46585b) {
                c16408lfM54012a.m54080a(5, "Appmetrica already has been activated!");
                return;
            }
            return;
        }
        this.f48597b.m53895a();
        C16065Xk c16065Xk = this.f48596a;
        c16065Xk.f47110e = c16408lfM54012a;
        c16065Xk.m54468b(appMetricaConfig2.customHosts);
        C16065Xk c16065Xk2 = this.f48596a;
        Object obj = appMetricaConfig2.additionalConfig.get("YMM_clids");
        c16065Xk2.m54463a(obj instanceof Map ? (Map) obj : null);
        String str = (String) appMetricaConfig2.additionalConfig.get("YMM_distributionReferrer");
        this.f48596a.m54461a(str);
        if (str != null) {
            this.f48596a.m54467b(MtopJSBridge.MtopJSParam.API);
        }
        C16035We c16035We = this.f48598c;
        synchronized (c16035We) {
            c16035We.m54388b(appMetricaConfig2);
            c16035We.m54386a(appMetricaConfig2);
            c16035We.m54390c(appMetricaConfig2);
        }
        m55416b(appMetricaConfig2, z11);
        AbstractC16391kn.m55068a(appMetricaConfig2.apiKey);
        if (Boolean.TRUE.equals(appMetricaConfig2.logs)) {
            c16408lfM54012a.f46585b = true;
            C16408lf.f48101e.f46585b = true;
        } else {
            c16408lfM54012a.f46585b = false;
            C16408lf.f48101e.f46585b = false;
        }
    }

    /* renamed from: b */
    public final void m55416b(AppMetricaConfig appMetricaConfig, boolean z11) {
        C15990Uh c15990Uh = this.f48600e;
        Boolean bool = appMetricaConfig.locationTracking;
        Boolean bool2 = appMetricaConfig.dataSendingEnabled;
        if (AbstractC16391kn.m55072a(bool)) {
            c15990Uh.f46936a.f47799b.setLocationTracking(bool.booleanValue());
        }
        if (AbstractC16391kn.m55072a(bool2)) {
            c15990Uh.f46936a.f47799b.setDataSendingEnabled(bool2.booleanValue());
        } else {
            c15990Uh.getClass();
        }
        C15954T5 c15954t5M54247a = C15954T5.m54247a();
        C16025W4 c16025w4 = c15990Uh.f46936a;
        c15990Uh.m54322a(C15990Uh.m54321a(c15954t5M54247a, c16025w4), c16025w4, 1, null);
        C16056Xb c16056XbMo53899a = this.f48599d.mo53899a(appMetricaConfig, z11);
        this.f48604i = new C16080Yb(c16056XbMo53899a, new C16750z7(c16056XbMo53899a));
        this.f48602g.m54480a(this.f48604i.f47138b);
        C16573s5 c16573s5 = this.f48603h.f47776b;
        synchronized (c16573s5) {
            try {
                c16573s5.f48522a = c16056XbMo53899a;
                Iterator it = c16573s5.f48524c.iterator();
                while (it.hasNext()) {
                    ((InterfaceC16706xd) it.next()).consume(c16056XbMo53899a);
                }
                c16573s5.f48524c.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f48596a.m54475i();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    @NonNull
    @WorkerThread
    /* renamed from: c */
    public final InterfaceC15744Ka mo55417c(@NonNull ReporterConfig reporterConfig) {
        return this.f48599d.mo53904b(reporterConfig);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va, io.appmetrica.analytics.impl.InterfaceC16580sc
    @WorkerThread
    public final void clearAppEnvironment() {
        this.f48604i.f47137a.clearAppEnvironment();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    @Nullable
    @AnyThread
    /* renamed from: d */
    public final String mo55418d() {
        return this.f48596a.m54469c();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    @Nullable
    @AnyThread
    /* renamed from: f */
    public final Map<String, String> mo55419f() {
        return this.f48596a.m54464b();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    @NonNull
    @AnyThread
    /* renamed from: g */
    public final AdvIdentifiersResult mo55420g() {
        return this.f48596a.m54454a();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    @NonNull
    @AnyThread
    public final C15910R9 getFeatures() {
        return this.f48596a.m54470d();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    @Nullable
    @AnyThread
    /* renamed from: h */
    public final C16080Yb mo55421h() {
        return this.f48604i;
    }

    @NonNull
    @AnyThread
    /* renamed from: i */
    public final C15702Ih m55422i() {
        return this.f48599d;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va, io.appmetrica.analytics.impl.InterfaceC16580sc
    @WorkerThread
    public final void putAppEnvironmentValue(String str, String str2) {
        this.f48604i.f47137a.putAppEnvironmentValue(str, str2);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va, io.appmetrica.analytics.impl.InterfaceC16580sc
    @WorkerThread
    public final void setDataSendingEnabled(boolean z11) {
        this.f48604i.f47137a.setDataSendingEnabled(z11);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va, io.appmetrica.analytics.impl.InterfaceC16580sc
    @WorkerThread
    public final void setUserProfileID(@Nullable String str) {
        this.f48604i.f47137a.setUserProfileID(str);
    }

    public C16593t0(Context context, InterfaceC16628ua interfaceC16628ua, C16557re c16557re, C16618u0 c16618u0, C16647v4 c16647v4) {
        Handler handlerMo54969d = interfaceC16628ua.mo54969d();
        C16035We c16035WeM55462a = C16618u0.m55462a(context, C16618u0.m55458a(handlerMo54969d, this));
        this.f48598c = c16035WeM55462a;
        C15567D7 c15567d7M55495g = c16647v4.m55495g();
        this.f48601f = c15567d7M55495g;
        C15990Uh c15990UhM55461a = C16618u0.m55461a(c16035WeM55462a, context, interfaceC16628ua.mo54968c());
        this.f48600e = c15990UhM55461a;
        c15567d7M55495g.m53730a(c15990UhM55461a);
        C16065Xk c16065XkM55463a = C16618u0.m55463a(context, c15990UhM55461a, c16557re, handlerMo54969d);
        this.f48596a = c16065XkM55463a;
        this.f48602g = interfaceC16628ua.mo54967b();
        c15990UhM55461a.m54324a(c16065XkM55463a);
        this.f48597b = C16618u0.m55459a(c15990UhM55461a, c16557re, handlerMo54969d);
        this.f48599d = C16618u0.m55460a(context, c16035WeM55462a, c15990UhM55461a, handlerMo54969d, c16065XkM55463a);
        this.f48603h = c16647v4.m55498k();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va, io.appmetrica.analytics.impl.InterfaceC15516B6
    @AnyThread
    /* renamed from: a */
    public final void mo53660a(int i11, @NonNull Bundle bundle) {
        this.f48596a.m54466b(bundle, null);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    @WorkerThread
    /* renamed from: a */
    public final void mo55413a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        this.f48597b.m53897a(deferredDeeplinkParametersListener);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    @WorkerThread
    /* renamed from: a */
    public final void mo55412a(DeferredDeeplinkListener deferredDeeplinkListener) {
        this.f48597b.m53896a(deferredDeeplinkListener);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    @WorkerThread
    /* renamed from: a */
    public final void mo55414a(@NonNull ReporterConfig reporterConfig) {
        this.f48599d.mo53902a(reporterConfig);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    @WorkerThread
    /* renamed from: a */
    public final void mo55415a(@NonNull StartupParamsCallback startupParamsCallback, @NonNull List<String> list) {
        this.f48596a.m54459a(startupParamsCallback, list, AbstractC16055Xa.m54439c(this.f48598c.f47023a.getAsString("PROCESS_CFG_CLIDS")));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va, io.appmetrica.analytics.impl.InterfaceC15792Ma
    @NonNull
    @AnyThread
    /* renamed from: a */
    public final InterfaceC15768La mo53900a() {
        return this.f48599d;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va, io.appmetrica.analytics.impl.InterfaceC16580sc
    @WorkerThread
    /* renamed from: a */
    public final void mo53670a(String str, String str2) {
        this.f48604i.f47137a.mo53670a(str, str2);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va, io.appmetrica.analytics.impl.InterfaceC16580sc
    @WorkerThread
    /* renamed from: a */
    public final void mo53664a(@Nullable Location location) {
        this.f48604i.f47137a.mo53664a(location);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va, io.appmetrica.analytics.impl.InterfaceC16580sc
    @WorkerThread
    /* renamed from: a */
    public final void mo53672a(boolean z11) {
        this.f48604i.f47137a.mo53672a(z11);
    }
}
