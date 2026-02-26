package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.Fh */
/* loaded from: classes6.dex */
public final class C15627Fh implements InterfaceC15744Ka {

    /* renamed from: a */
    public final C16568s0 f46110a;

    /* renamed from: b */
    public final C16185ch f46111b;

    /* renamed from: c */
    public final ICommonExecutor f46112c;

    /* renamed from: d */
    public final Context f46113d;

    /* renamed from: e */
    public final ReporterConfig f46114e;

    /* renamed from: f */
    public final C15847Oh f46115f;

    /* renamed from: g */
    public final C16332ie f46116g;

    public C15627Fh(@NonNull ICommonExecutor iCommonExecutor, @NonNull Context context, @NonNull String str) {
        this(iCommonExecutor, context.getApplicationContext(), str, new C16568s0());
    }

    /* renamed from: a */
    public static InterfaceC15744Ka m53804a(C16568s0 c16568s0, Context context, ReporterConfig reporterConfig) {
        c16568s0.getClass();
        return C16543r0.m55276a(context).m55300i().mo55417c(reporterConfig);
    }

    /* renamed from: c */
    public final void m53808c(@NonNull String str) {
        ReporterConfig reporterConfigBuild = ReporterConfig.newConfigBuilder(str).build();
        this.f46111b.getClass();
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC16610th(this, reporterConfigBuild));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void clearAppEnvironment() {
        this.f46111b.getClass();
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC15527Bh(this));
    }

    @Override // io.appmetrica.analytics.IReporter
    @NonNull
    public final IPluginReporter getPluginExtension() {
        return this.f46116g;
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void pauseSession() {
        this.f46111b.getClass();
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC16410lh(this));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void putAppEnvironmentValue(@NonNull String str, @Nullable String str2) {
        this.f46111b.getClass();
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC15502Ah(this, str, str2));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportAdRevenue(@NonNull AdRevenue adRevenue) {
        this.f46111b.f47488h.mo53754a(adRevenue);
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC16510ph(this, adRevenue));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
        this.f46111b.f47489i.mo53754a(eCommerceEvent);
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC16535qh(this, eCommerceEvent));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(@NonNull String str, @Nullable Throwable th2) {
        this.f46111b.f47482b.mo53754a(str);
        this.f46115f.getClass();
        if (th2 == null) {
            th2 = new C15950T1();
            th2.fillInStackTrace();
        }
        this.f46112c.execute(new RunnableC16310hh(this, str, th2));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(@NonNull String str) {
        this.f46111b.f47481a.mo53754a(str);
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC15552Ch(this, str));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportRevenue(@NonNull Revenue revenue) {
        this.f46111b.f47487g.mo53754a(revenue);
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC16485oh(this, revenue));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportUnhandledException(@NonNull Throwable th2) {
        this.f46111b.f47485e.mo53754a(th2);
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC16360jh(this, th2));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportUserProfile(@NonNull UserProfile userProfile) {
        this.f46111b.f47486f.mo53754a(userProfile);
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC16460nh(this, userProfile));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void resumeSession() {
        this.f46111b.getClass();
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC16385kh(this));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void sendEventsBuffer() {
        this.f46111b.getClass();
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC16760zh(this));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void setDataSendingEnabled(boolean z11) {
        this.f46111b.getClass();
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC16585sh(this, z11));
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void setSessionExtra(@NonNull String str, @Nullable byte[] bArr) {
        this.f46111b.getClass();
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC16685wh(this, str, bArr));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void setUserProfileID(@Nullable String str) {
        this.f46111b.getClass();
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC16435mh(this, str));
    }

    public C15627Fh(ICommonExecutor iCommonExecutor, Context context, String str, C16568s0 c16568s0) {
        this(iCommonExecutor, context, new C16185ch(), c16568s0, new C15847Oh(), ReporterConfig.newConfigBuilder(str).build());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15744Ka, io.appmetrica.analytics.impl.InterfaceC15816Na
    /* renamed from: a */
    public final void mo53806a(@NonNull C15876Pm c15876Pm) {
        this.f46111b.f47484d.mo53754a(c15876Pm);
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC16710xh(this, c15876Pm));
    }

    public C15627Fh(ICommonExecutor iCommonExecutor, Context context, C16185ch c16185ch, C16568s0 c16568s0, C15847Oh c15847Oh, ReporterConfig reporterConfig) {
        this(iCommonExecutor, context, c16185ch, c16568s0, c15847Oh, reporterConfig, new C16332ie(iCommonExecutor, new C16560rh(c16568s0, context, reporterConfig)));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(@NonNull String str, @Nullable String str2) {
        this.f46111b.f47481a.mo53754a(str);
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC15577Dh(this, str, str2));
    }

    public C15627Fh(ICommonExecutor iCommonExecutor, Context context, C16185ch c16185ch, C16568s0 c16568s0, C15847Oh c15847Oh, ReporterConfig reporterConfig, C16332ie c16332ie) {
        this.f46112c = iCommonExecutor;
        this.f46113d = context;
        this.f46111b = c16185ch;
        this.f46110a = c16568s0;
        this.f46115f = c15847Oh;
        this.f46114e = reporterConfig;
        this.f46116g = c16332ie;
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(@NonNull String str, @Nullable String str2) {
        reportError(str, str2, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
        this.f46111b.f47483c.mo53754a(str);
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC16335ih(this, str, str2, th2));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15744Ka, io.appmetrica.analytics.impl.InterfaceC15816Na
    /* renamed from: a */
    public final void mo53807a(@NonNull C16020W c16020w) {
        this.f46111b.getClass();
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC16735yh(this, c16020w));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(@NonNull String str, @Nullable Map<String, Object> map) {
        this.f46111b.f47481a.mo53754a(str);
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC15602Eh(this, str, CollectionUtils.getListFromMap(map)));
    }

    /* renamed from: a */
    public final void m53805a(@NonNull ReporterConfig reporterConfig) {
        this.f46111b.getClass();
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC16635uh(this, reporterConfig));
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void reportEvent(@NonNull ModuleEvent moduleEvent) {
        this.f46111b.getClass();
        this.f46115f.getClass();
        this.f46112c.execute(new RunnableC16660vh(this, moduleEvent));
    }
}
