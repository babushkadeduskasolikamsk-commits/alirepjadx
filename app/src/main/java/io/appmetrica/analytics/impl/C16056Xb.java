package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import io.appmetrica.analytics.AnrListener;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ExternalAttribution;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.p305io.FileUtils;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashClientConfig;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashClientModule;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.appmetrica.analytics.impl.Xb */
/* loaded from: classes6.dex */
public final class C16056Xb extends AbstractC16095Z2 implements InterfaceC15520Ba {

    /* renamed from: u */
    public static final C15582Dm f47082u = new C15582Dm(new C16681wd("Referral url"));

    /* renamed from: v */
    public static final Long f47083v = Long.valueOf(TimeUnit.SECONDS.toMillis(5));

    /* renamed from: o */
    public final C16395l2 f47084o;

    /* renamed from: p */
    public final C16242f f47085p;

    /* renamed from: q */
    public final C16567s f47086q;

    /* renamed from: r */
    public final AtomicBoolean f47087r;

    /* renamed from: s */
    public final C15557Cm f47088s;

    /* renamed from: t */
    public final C16231ed f47089t;

    @WorkerThread
    public C16056Xb(@NonNull Context context, @NonNull C16035We c16035We, @NonNull AppMetricaConfig appMetricaConfig, @NonNull C15990Uh c15990Uh, @NonNull C16065Xk c16065Xk, @NonNull C16019Vm c16019Vm, @NonNull C16019Vm c16019Vm2) {
        this(context, c16035We, appMetricaConfig, c15990Uh, new C16231ed(c16035We), c16019Vm, c16019Vm2, C16647v4.m55487h(), new C15644G9(context));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: a */
    public final void mo53671a(@NonNull String str, boolean z11) {
        if (this.f47167c.f46585b) {
            this.f47167c.m54080a(4, "App opened via deeplink: " + WrapUtils.wrapToTag(str));
        }
        C15990Uh c15990Uh = this.f47172h;
        C16408lf c16408lf = this.f47167c;
        Set set = AbstractC16577s9.f48544a;
        HashMap map = new HashMap();
        map.put("type", "open");
        map.put("link", str);
        map.put("auto", Boolean.valueOf(z11));
        String strM54437b = AbstractC16055Xa.m54437b(map);
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4(strM54437b, "", 8208, 0, c16408lf);
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16285gh), c16285gh, 1, null);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: b */
    public final void mo53674b(@NonNull String str) {
        f47082u.mo53754a(str);
        C15990Uh c15990Uh = this.f47172h;
        C16408lf c16408lf = this.f47167c;
        Set set = AbstractC16577s9.f48544a;
        HashMap map = new HashMap();
        map.put("type", "referral");
        map.put("link", str);
        map.put("auto", Boolean.FALSE);
        String strM54437b = AbstractC16055Xa.m54437b(map);
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4(strM54437b, "", 8208, 0, c16408lf);
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16285gh), c16285gh, 1, null);
        if (this.f47167c.f46585b) {
            this.f47167c.m54080a(4, "Referral URL received: " + WrapUtils.wrapToTag(str));
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: c */
    public final void mo53677c() {
        if (this.f47087r.compareAndSet(false, true)) {
            C16242f c16242f = this.f47085p;
            c16242f.getClass();
            try {
                c16242f.f47634d.setName(C16242f.f47630h);
            } catch (SecurityException unused) {
            }
            c16242f.f47634d.start();
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: e */
    public final List<String> mo53678e() {
        return this.f47166b.f47798a.m54387b();
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16095Z2
    /* renamed from: i */
    public final String mo54446i() {
        return "[MainReporter]";
    }

    /* renamed from: k */
    public final void m54447k() {
        C15990Uh c15990Uh = this.f47172h;
        c15990Uh.f46938c.m54352a(this.f47166b.f47798a);
        C16395l2 c16395l2 = this.f47084o;
        C16008Vb c16008Vb = new C16008Vb(this);
        long jLongValue = f47083v.longValue();
        synchronized (c16395l2) {
            c16395l2.m55076a(c16008Vb, jLongValue);
        }
    }

    public C16056Xb(Context context, C16035We c16035We, AppMetricaConfig appMetricaConfig, C15990Uh c15990Uh, C16231ed c16231ed, C16019Vm c16019Vm, C16019Vm c16019Vm2, C16647v4 c16647v4, C15644G9 c15644g9) {
        this(context, appMetricaConfig, c15990Uh, c16231ed, new C16285gh(c16035We, new CounterConfiguration(appMetricaConfig, EnumC15906R5.f46763b), appMetricaConfig.userProfileID), new C16395l2(m54442b(appMetricaConfig)), new C16529qb(), c16647v4.m55497j(), c16019Vm, c16019Vm2, c16647v4.m55491c(), c15644g9, new C16567s(), new C16232ee(c15644g9), new C15900Qm(), new C16209dg(), new C16674w6(), new C16143b0());
    }

    public C16056Xb(Context context, AppMetricaConfig appMetricaConfig, C15990Uh c15990Uh, C16231ed c16231ed, C16285gh c16285gh, C16395l2 c16395l2, C16529qb c16529qb, C15936Sb c15936Sb, C16019Vm c16019Vm, C16019Vm c16019Vm2, ICommonExecutor iCommonExecutor, C15644G9 c15644g9, C16567s c16567s, C16232ee c16232ee, C15900Qm c15900Qm, C16209dg c16209dg, C16674w6 c16674w6, C16143b0 c16143b0) {
        super(context, c15990Uh, c16285gh, c15644g9, c15936Sb, c15900Qm, c16209dg, c16674w6, c16143b0, c16232ee);
        this.f47087r = new AtomicBoolean(false);
        this.f47088s = new C15557Cm();
        this.f47166b.m54886a(m54443a(appMetricaConfig));
        this.f47084o = c16395l2;
        this.f47089t = c16231ed;
        this.f47086q = c16567s;
        m54445a(appMetricaConfig.nativeCrashReporting);
        this.f47085p = m54444a(iCommonExecutor, c16529qb, c16019Vm, c16019Vm2, appMetricaConfig.anrMonitoringTimeout);
        if (AbstractC16721y3.m55577a(appMetricaConfig.anrMonitoring)) {
            mo53677c();
        }
        m54447k();
        C16647v4.m55487h().getClass();
        if (this.f47167c.m54089b()) {
            this.f47167c.m54087b("Actual sessions timeout is " + m54442b(appMetricaConfig));
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: a */
    public final void mo53668a(@NonNull EnumC16492p enumC16492p) {
        if (enumC16492p == EnumC16492p.f48313b) {
            if (this.f47167c.f46585b) {
                this.f47167c.m54080a(4, "Enable activity auto tracking");
            }
        } else if (this.f47167c.f46585b) {
            this.f47167c.m54080a(5, "Could not enable activity auto tracking. " + enumC16492p.f48317a);
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: b */
    public final void mo53673b(@Nullable Activity activity) {
        if (this.f47086q.m55368a(activity, EnumC16542r.PAUSED)) {
            if (this.f47167c.f46585b) {
                this.f47167c.m54080a(4, "Pause session");
            }
            m54502c(activity != null ? activity.getClass().getSimpleName() : null);
            C16395l2 c16395l2 = this.f47084o;
            synchronized (c16395l2) {
                Iterator it = c16395l2.f48079b.iterator();
                while (it.hasNext()) {
                    C16370k2 c16370k2 = (C16370k2) it.next();
                    if (!c16370k2.f48034d) {
                        c16370k2.f48034d = true;
                        c16370k2.f48031a.executeDelayed(c16370k2.f48035e, c16370k2.f48033c);
                    }
                }
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: a */
    public final void mo53663a(@Nullable Activity activity) {
        if (this.f47086q.m55368a(activity, EnumC16542r.RESUMED)) {
            if (this.f47167c.f46585b) {
                this.f47167c.m54080a(4, "Resume session");
            }
            m54504d(activity != null ? activity.getClass().getSimpleName() : null);
            C16395l2 c16395l2 = this.f47084o;
            synchronized (c16395l2) {
                Iterator it = c16395l2.f48079b.iterator();
                while (it.hasNext()) {
                    C16370k2 c16370k2 = (C16370k2) it.next();
                    if (c16370k2.f48034d) {
                        c16370k2.f48034d = false;
                        c16370k2.f48031a.remove(c16370k2.f48035e);
                        C16056Xb c16056Xb = c16370k2.f48032b.f46967a;
                        c16056Xb.f47172h.f46938c.m54354b(c16056Xb.f47166b.f47798a);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public static long m54442b(AppMetricaConfig appMetricaConfig) {
        if (appMetricaConfig.sessionTimeout == null) {
            return TimeUnit.SECONDS.toMillis(10L);
        }
        return r2.intValue();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba, io.appmetrica.analytics.impl.InterfaceC16580sc
    /* renamed from: a */
    public final void mo53664a(@Nullable Location location) {
        this.f47166b.f47799b.setManualLocation(location);
        if (this.f47167c.f46585b) {
            this.f47167c.m54081a(4, "Set location: %s", location);
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba, io.appmetrica.analytics.impl.InterfaceC16580sc
    /* renamed from: a */
    public final void mo53672a(boolean z11) {
        this.f47166b.f47799b.setLocationTracking(z11);
    }

    /* renamed from: a */
    public final C16242f m54444a(ICommonExecutor iCommonExecutor, C16529qb c16529qb, C16019Vm c16019Vm, C16019Vm c16019Vm2, Integer num) {
        return new C16242f(new C15984Ub(this, iCommonExecutor, c16529qb, c16019Vm, c16019Vm2), num);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: a */
    public final void mo53667a(@NonNull C15683Hn c15683Hn) {
        C16408lf c16408lf = this.f47167c;
        synchronized (c15683Hn) {
            c15683Hn.f46225b = c16408lf;
        }
        Iterator it = c15683Hn.f46224a.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).consume(c16408lf);
        }
        c15683Hn.f46224a.clear();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: a */
    public final void mo53665a(@NonNull AnrListener anrListener) {
        this.f47085p.f47631a.add(new C16032Wb(anrListener));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15520Ba
    /* renamed from: a */
    public final void mo53666a(@NonNull ExternalAttribution externalAttribution) {
        if (this.f47167c.f46585b) {
            this.f47167c.m54081a(4, "External attribution received: %s", externalAttribution);
        }
        C15990Uh c15990Uh = this.f47172h;
        byte[] bytes = externalAttribution.toBytes();
        C16408lf c16408lf = this.f47167c;
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4(bytes, "", 42, c16408lf);
        C16285gh c16285gh = this.f47166b;
        c15990Uh.getClass();
        c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16285gh), c16285gh, 1, null);
    }

    /* renamed from: a */
    public final void m54445a(Boolean bool) {
        Boolean bool2 = (Boolean) WrapUtils.getOrDefault(bool, Boolean.TRUE);
        boolean zBooleanValue = bool2.booleanValue();
        if (this.f47167c.f46585b) {
            this.f47167c.m54081a(4, "native crash reporting enabled: %b", bool2);
        }
        if (zBooleanValue) {
            C16231ed c16231ed = this.f47089t;
            Context context = this.f47165a;
            c16231ed.f47612d = new C16693x0(this.f47166b.f47799b.getApiKey(), c16231ed.f47609a.f47023a.getAsString("PROCESS_CFG_PACKAGE_NAME"), EnumC15906R5.f46763b, c16231ed.f47609a.f47023a.getAsInteger("PROCESS_CFG_PROCESS_ID").intValue(), c16231ed.f47609a.f47023a.getAsString("PROCESS_CFG_PROCESS_SESSION_ID"), this.f47166b.m54888d());
            File nativeCrashDirectory = FileUtils.getNativeCrashDirectory(context);
            C16693x0 c16693x0 = null;
            String absolutePath = nativeCrashDirectory != null ? nativeCrashDirectory.getAbsolutePath() : null;
            if (absolutePath == null) {
                return;
            }
            NativeCrashClientModule nativeCrashClientModule = c16231ed.f47610b;
            C16718y0 c16718y0 = c16231ed.f47611c;
            C16693x0 c16693x02 = c16231ed.f47612d;
            if (c16693x02 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nativeCrashMetadata");
            } else {
                c16693x0 = c16693x02;
            }
            c16718y0.getClass();
            nativeCrashClientModule.initHandling(context, new NativeCrashClientConfig(absolutePath, C16718y0.m55576a(c16693x0)));
        }
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16095Z2, io.appmetrica.analytics.impl.InterfaceC15520Ba, io.appmetrica.analytics.impl.InterfaceC16580sc
    /* renamed from: a */
    public final void mo53670a(String str, String str2) {
        super.mo53670a(str, str2);
        C16231ed c16231ed = this.f47089t;
        String strM54888d = this.f47166b.m54888d();
        C16693x0 c16693x0 = c16231ed.f47612d;
        if (c16693x0 != null) {
            C16693x0 c16693x02 = new C16693x0(c16693x0.f48836a, c16693x0.f48837b, c16693x0.f48838c, c16693x0.f48839d, c16693x0.f48840e, strM54888d);
            c16231ed.f47612d = c16693x02;
            NativeCrashClientModule nativeCrashClientModule = c16231ed.f47610b;
            c16231ed.f47611c.getClass();
            nativeCrashClientModule.updateAppMetricaMetadata(C16718y0.m55576a(c16693x02));
        }
    }

    /* renamed from: a */
    public final C15892Qe m54443a(AppMetricaConfig appMetricaConfig) {
        return new C15892Qe(appMetricaConfig.preloadInfo, this.f47167c, ((Boolean) WrapUtils.getOrDefault((Boolean) appMetricaConfig.additionalConfig.get("YMM_preloadInfoAutoTracking"), Boolean.FALSE)).booleanValue());
    }
}
