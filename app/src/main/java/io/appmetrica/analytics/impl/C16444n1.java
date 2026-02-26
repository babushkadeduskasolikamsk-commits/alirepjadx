package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.AnrListener;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.ExternalAttribution;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.internal.IdentifiersResult;
import io.appmetrica.analytics.internal.p306js.AppMetricaInitializerJsInterface;
import io.appmetrica.analytics.internal.p306js.AppMetricaJsInterface;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.n1 */
/* loaded from: classes6.dex */
public final class C16444n1 {

    /* renamed from: a */
    public final C16568s0 f48200a;

    /* renamed from: b */
    public final ICommonExecutor f48201b;

    /* renamed from: c */
    public final C15683Hn f48202c;

    /* renamed from: d */
    public final C15823Nh f48203d;

    /* renamed from: e */
    public final C15567D7 f48204e;

    /* renamed from: f */
    public final C16513pk f48205f;

    /* renamed from: g */
    public final C15880Q2 f48206g;

    /* renamed from: h */
    public final C16490om f48207h;

    /* renamed from: i */
    public final C16288gk f48208i;

    public C16444n1(C16568s0 c16568s0, ICommonExecutor iCommonExecutor, C15880Q2 c15880q2, C16513pk c16513pk, C15683Hn c15683Hn, C16490om c16490om, C15823Nh c15823Nh, C15567D7 c15567d7, C16288gk c16288gk) {
        this.f48200a = c16568s0;
        this.f48201b = iCommonExecutor;
        this.f48202c = c15683Hn;
        this.f48203d = c15823Nh;
        this.f48204e = c15567d7;
        this.f48206g = c15880q2;
        this.f48207h = c16490om;
        this.f48205f = c16513pk;
        this.f48208i = c16288gk;
    }

    /* renamed from: a */
    public final void m55118a(@NonNull Context context, @NonNull AppMetricaConfig appMetricaConfig) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46708f.mo53754a(context);
        c15880q2.f46704b.mo53754a(appMetricaConfig);
        C16490om c16490om = this.f48207h;
        Context applicationContext = context.getApplicationContext();
        c16490om.f48312e.m53919a(applicationContext);
        C16408lf c16408lfM54012a = AbstractC15793Mb.m54012a(appMetricaConfig.apiKey);
        if (((Boolean) WrapUtils.getOrDefault(appMetricaConfig.sessionsAutoTrackingEnabled, Boolean.TRUE)).booleanValue()) {
            if (c16408lfM54012a.f46585b) {
                c16408lfM54012a.m54080a(4, "Session auto tracking enabled");
            }
            C16288gk c16288gk = c16490om.f48311d;
            c16288gk.f47775a.m55244a(c16288gk.f47777c, EnumC16442n.RESUMED);
            c16288gk.f47775a.m55244a(c16288gk.f47778d, EnumC16442n.PAUSED);
            EnumC16492p enumC16492p = c16288gk.f47775a.f48368b;
        } else if (c16408lfM54012a.f46585b) {
            c16408lfM54012a.m54080a(4, "Session auto tracking disabled");
        }
        c16490om.f48308a.getClass();
        C16543r0 c16543r0M55276a = C16543r0.m55276a(applicationContext);
        c16543r0M55276a.f48454d.mo54966a(appMetricaConfig, c16543r0M55276a);
        this.f48201b.execute(new RunnableC15854P0(this, context, appMetricaConfig));
        this.f48200a.getClass();
        synchronized (C16543r0.class) {
            C16543r0.f48450g = true;
        }
    }

    @Nullable
    /* renamed from: b */
    public final String m55139b() {
        this.f48200a.getClass();
        C16543r0 c16543r0 = C16543r0.f48449f;
        if (c16543r0 == null) {
            return null;
        }
        return c16543r0.m55300i().mo55418d();
    }

    /* renamed from: c */
    public final C16080Yb m55144c() {
        this.f48200a.getClass();
        return C16543r0.f48449f.m55300i().mo55421h();
    }

    /* renamed from: d */
    public final void m55148d() {
        this.f48206g.f46703a.mo53754a(null);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC16118a1(this));
    }

    /* renamed from: e */
    public final void m55151e(@Nullable String str) {
        this.f48206g.getClass();
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC15830O0(this, str));
    }

    /* renamed from: b */
    public final void m55141b(@NonNull String str) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46721s.mo53754a(str);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC16344j1(this, str));
    }

    /* renamed from: c */
    public final void m55145c(@Nullable Activity activity) {
        this.f48206g.f46703a.mo53754a(null);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC16269g1(this, activity));
    }

    /* renamed from: d */
    public final void m55149d(@NonNull String str) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46712j.mo53754a(str);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC15734K0(this, str));
    }

    public C16444n1(@NonNull ICommonExecutor iCommonExecutor) {
        this(new C16568s0(), iCommonExecutor, new C15683Hn());
    }

    public C16444n1(C16568s0 c16568s0, ICommonExecutor iCommonExecutor, C15683Hn c15683Hn) {
        this(c16568s0, iCommonExecutor, new C15880Q2(c16568s0), new C16513pk(c16568s0), c15683Hn, new C16490om(c16568s0, c15683Hn), C15823Nh.m54108a(), C16647v4.m55487h().m55495g(), C16647v4.m55487h().m55498k());
    }

    /* renamed from: b */
    public final void m55140b(@NonNull Activity activity) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46705c.mo53754a(activity);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC15660H0(this, (Intent) SystemServiceUtils.accessSystemServiceSafely(activity, "getting intent", "activity", C16465nm.f48248a)));
    }

    /* renamed from: c */
    public final void m55147c(@NonNull String str, @Nullable String str2) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46721s.mo53754a(str);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC16369k1(this, str, str2));
    }

    /* renamed from: d */
    public final void m55150d(@NonNull String str, @Nullable String str2) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        if (c15880q2.f46717o.mo53754a(str).f48365a) {
            this.f48207h.getClass();
            this.f48201b.execute(new RunnableC16069Y0(this, str, str2));
        }
    }

    /* renamed from: c */
    public final void m55146c(@NonNull String str) {
        if (this.f48205f.mo53754a((Void) null).f48365a && this.f48206g.f46716n.mo53754a(str).f48365a) {
            this.f48207h.getClass();
            this.f48201b.execute(new RunnableC16093Z0(this, str));
        }
    }

    /* renamed from: b */
    public final void m55143b(boolean z11) {
        this.f48206g.getClass();
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC15782M0(this, z11));
    }

    /* renamed from: b */
    public final void m55142b(@NonNull String str, @Nullable String str2) {
        this.f48206g.f46714l.mo53754a(str);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC16021W0(this, str, str2));
    }

    /* renamed from: a */
    public final void m55116a(@Nullable Activity activity) {
        this.f48206g.f46703a.mo53754a(null);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC16294h1(this, activity));
    }

    /* renamed from: a */
    public final void m55117a(@NonNull Application application) {
        this.f48206g.f46707e.mo53754a(application);
        C16490om c16490om = this.f48207h;
        c16490om.f48310c.m55242a(application);
        C16288gk c16288gk = c16490om.f48311d;
        c16288gk.f47775a.m55244a(c16288gk.f47777c, EnumC16442n.RESUMED);
        c16288gk.f47775a.m55244a(c16288gk.f47778d, EnumC16442n.PAUSED);
        this.f48201b.execute(new RunnableC16319i1(this, c16288gk.f47775a.f48368b));
    }

    /* renamed from: a */
    public final void m55136a(@NonNull String str, @Nullable Map<String, Object> map) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46721s.mo53754a(str);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC16394l1(this, str, CollectionUtils.getListFromMap(map)));
    }

    /* renamed from: a */
    public final void m55135a(@NonNull String str, @Nullable Throwable th2) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46722t.mo53754a(str);
        this.f48207h.getClass();
        if (th2 == null) {
            th2 = new C15950T1();
            th2.fillInStackTrace();
        }
        this.f48201b.execute(new RunnableC16419m1(this, str, th2));
    }

    /* renamed from: a */
    public final void m55134a(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46723u.mo53754a(str);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC15610F0(this, str, str2, th2));
    }

    /* renamed from: a */
    public final void m55137a(@NonNull Throwable th2) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46724v.mo53754a(th2);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC15635G0(this, th2));
    }

    /* renamed from: a */
    public final void m55132a(@NonNull String str) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46711i.mo53754a(str);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC15685I0(this, str));
    }

    /* renamed from: a */
    public final void m55121a(@NonNull Intent intent) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46706d.mo53754a(intent);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC15710J0(this, intent));
    }

    /* renamed from: a */
    public final void m55122a(@Nullable Location location) {
        this.f48206g.getClass();
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC15758L0(this, location));
    }

    /* renamed from: a */
    public final void m55138a(boolean z11) {
        this.f48206g.getClass();
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC15806N0(this, z11));
    }

    /* renamed from: a */
    public final void m55131a(@NonNull UserProfile userProfile) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46725w.mo53754a(userProfile);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC15878Q0(this, userProfile));
    }

    /* renamed from: a */
    public final void m55129a(@NonNull Revenue revenue) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46726x.mo53754a(revenue);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC15901R0(this, revenue));
    }

    /* renamed from: a */
    public final void m55124a(@NonNull AdRevenue adRevenue) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46727y.mo53754a(adRevenue);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC15925S0(this, adRevenue));
    }

    /* renamed from: a */
    public final void m55130a(@NonNull ECommerceEvent eCommerceEvent) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46728z.mo53754a(eCommerceEvent);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC15949T0(this, eCommerceEvent));
    }

    /* renamed from: a */
    public final void m55127a(@NonNull DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46709g.mo53754a(deferredDeeplinkParametersListener);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC15973U0(this, deferredDeeplinkParametersListener));
    }

    /* renamed from: a */
    public final void m55126a(@NonNull DeferredDeeplinkListener deferredDeeplinkListener) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46709g.mo53754a(deferredDeeplinkListener);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC15997V0(this, deferredDeeplinkListener));
    }

    @NonNull
    /* renamed from: a */
    public final InterfaceC15744Ka m55113a(@NonNull Context context, @NonNull String str) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46708f.mo53754a(context);
        c15880q2.f46713k.mo53754a(str);
        C16490om c16490om = this.f48207h;
        c16490om.f48312e.m53919a(context.getApplicationContext());
        return this.f48203d.m54109a(context.getApplicationContext(), str);
    }

    /* renamed from: a */
    public final void m55119a(@NonNull Context context, @NonNull ReporterConfig reporterConfig) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46708f.mo53754a(context);
        c15880q2.f46710h.mo53754a(reporterConfig);
        C16490om c16490om = this.f48207h;
        c16490om.f48312e.m53919a(context.getApplicationContext());
        C15823Nh c15823Nh = this.f48203d;
        Context applicationContext = context.getApplicationContext();
        if (((C15627Fh) c15823Nh.f46603a.get(reporterConfig.apiKey)) == null) {
            synchronized (c15823Nh.f46603a) {
                try {
                    if (((C15627Fh) c15823Nh.f46603a.get(reporterConfig.apiKey)) == null) {
                        String str = reporterConfig.apiKey;
                        c15823Nh.f46604b.getClass();
                        if (C16543r0.f48449f == null) {
                            c15823Nh.f46605c.execute(new RunnableC15775Lh(c15823Nh, applicationContext));
                        }
                        C15627Fh c15627Fh = new C15627Fh(c15823Nh.f46605c, applicationContext.getApplicationContext(), str, new C16568s0());
                        c15823Nh.f46603a.put(str, c15627Fh);
                        c15627Fh.m53805a(reporterConfig);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: a */
    public final void m55123a(@NonNull WebView webView) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46715m.mo53754a(webView);
        C15683Hn c15683Hn = this.f48207h.f48309b;
        c15683Hn.getClass();
        if (AndroidUtils.isApiAchieved(17)) {
            try {
                if (webView.getSettings().getJavaScriptEnabled()) {
                    webView.addJavascriptInterface(new AppMetricaJsInterface(this), "AppMetrica");
                    webView.addJavascriptInterface(new AppMetricaInitializerJsInterface(this), "AppMetricaInitializer");
                    C15608En c15608En = new C15608En();
                    synchronized (c15683Hn) {
                        try {
                            C16408lf c16408lf = c15683Hn.f46225b;
                            if (c16408lf == null) {
                                c15683Hn.f46224a.add(c15608En);
                            } else {
                                c15608En.consume(c16408lf);
                            }
                        } finally {
                        }
                    }
                } else {
                    c15683Hn.m53875a(new C15633Fn("WebView interface setup failed because javascript is disabled for the WebView."));
                }
            } catch (Throwable th2) {
                c15683Hn.m53875a(new C15658Gn(th2));
            }
        } else {
            c15683Hn.m53875a(new C15633Fn("WebView interface is not available on Android < 17."));
        }
        this.f48201b.execute(new RunnableC16045X0(this));
    }

    @NonNull
    /* renamed from: a */
    public final IdentifiersResult m55114a(@NonNull Context context) {
        this.f48206g.f46718p.mo53754a(context);
        C16490om c16490om = this.f48207h;
        c16490om.f48312e.m53919a(context.getApplicationContext());
        return C16647v4.m55487h().m55488a(context.getApplicationContext()).m54496a();
    }

    /* renamed from: a */
    public final void m55133a(@NonNull String str, @Nullable String str2) {
        this.f48206g.getClass();
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC16144b1(this, str, str2));
    }

    /* renamed from: a */
    public final void m55115a() {
        this.f48206g.getClass();
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC16169c1(this));
    }

    /* renamed from: a */
    public final void m55120a(@NonNull Context context, @NonNull StartupParamsCallback startupParamsCallback, @NonNull List<String> list) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46708f.mo53754a(context);
        c15880q2.f46718p.mo53754a(startupParamsCallback);
        C16490om c16490om = this.f48207h;
        c16490om.f48312e.m53919a(context.getApplicationContext());
        this.f48201b.execute(new RunnableC16194d1(this, context, startupParamsCallback, list));
    }

    /* renamed from: a */
    public final void m55125a(@NonNull AnrListener anrListener) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46719q.mo53754a(anrListener);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC16219e1(this, anrListener));
    }

    /* renamed from: a */
    public final void m55128a(@NonNull ExternalAttribution externalAttribution) {
        C15880Q2 c15880q2 = this.f48206g;
        c15880q2.f46703a.mo53754a(null);
        c15880q2.f46720r.mo53754a(externalAttribution);
        this.f48207h.getClass();
        this.f48201b.execute(new RunnableC16244f1(this, externalAttribution));
    }

    /* renamed from: a */
    public static InterfaceC15520Ba m55112a(C16444n1 c16444n1) {
        return c16444n1.m55144c().f47137a;
    }
}
