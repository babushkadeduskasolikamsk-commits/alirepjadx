package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* renamed from: io.appmetrica.analytics.impl.j0 */
/* loaded from: classes6.dex */
public final class C16343j0 implements InterfaceC16628ua {

    /* renamed from: a */
    public final Context f47934a;

    /* renamed from: b */
    public final Handler f47935b;

    /* renamed from: c */
    public final C16672w4 f47936c;

    /* renamed from: d */
    public final C15972U f47937d;

    /* renamed from: e */
    public final IHandlerExecutor f47938e;

    /* renamed from: f */
    public final C16070Y1 f47939f;

    /* renamed from: g */
    public volatile C15974U1 f47940g;

    /* renamed from: h */
    public boolean f47941h;

    public C16343j0(Context context, IHandlerExecutor iHandlerExecutor, ICommonExecutor iCommonExecutor) {
        this(context, new C15972U(new C15781M(), new C15829O(), new C15829O(), iHandlerExecutor, "Client"), iHandlerExecutor, new C16672w4(), new C16070Y1(iCommonExecutor));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16628ua
    /* renamed from: a */
    public final synchronized void mo54966a(@NonNull AppMetricaConfig appMetricaConfig, @NonNull InterfaceC15792Ma interfaceC15792Ma) {
        try {
            if (!this.f47941h) {
                if (((Boolean) WrapUtils.getOrDefault(appMetricaConfig.crashReporting, Boolean.TRUE)).booleanValue() && this.f47940g == null) {
                    Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                    C16474o6 c16474o6 = C16647v4.m55487h().f48754i;
                    Context context = this.f47934a;
                    List list = c16474o6.f48273a;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((InterfaceC16449n6) it.next()).mo53689a(context, appMetricaConfig, interfaceC15792Ma));
                    }
                    this.f47940g = new C15974U1(defaultUncaughtExceptionHandler, arrayList, C16647v4.m55487h().f48746a, new C16549r6(), new C15557Cm());
                    Thread.setDefaultUncaughtExceptionHandler(this.f47940g);
                }
                if (((Boolean) WrapUtils.getOrDefault(appMetricaConfig.appOpenTrackingEnabled, Boolean.TRUE)).booleanValue()) {
                    this.f47939f.m54481b();
                }
                this.f47941h = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16628ua
    @NonNull
    /* renamed from: b */
    public final C16070Y1 mo54967b() {
        return this.f47939f;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16628ua
    @NonNull
    /* renamed from: c */
    public final ICommonExecutor mo54968c() {
        return this.f47938e;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16628ua
    @NonNull
    /* renamed from: d */
    public final Handler mo54969d() {
        return this.f47935b;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16628ua
    @NonNull
    /* renamed from: e */
    public final InterfaceC16603ta mo54970e() {
        return this.f47937d;
    }

    /* renamed from: f */
    public final void m54971f() {
        this.f47938e.execute(new RunnableC16305hc(this.f47934a));
    }

    @NonNull
    /* renamed from: g */
    public final C15972U m54972g() {
        return this.f47937d;
    }

    public C16343j0(Context context, C15972U c15972u, IHandlerExecutor iHandlerExecutor, C16672w4 c16672w4, C16070Y1 c16070y1) {
        this.f47941h = false;
        this.f47934a = context;
        this.f47938e = iHandlerExecutor;
        this.f47939f = c16070y1;
        AbstractC15817Nb.m54078a(context);
        AbstractC15603Ei.m53783b();
        this.f47937d = c15972u;
        c15972u.mo54309c(context);
        this.f47935b = iHandlerExecutor.getHandler();
        this.f47936c = c16672w4;
        c16672w4.m55534a();
        m54971f();
        AbstractC16247f4.m54784a().onCreate();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16628ua
    @NonNull
    /* renamed from: a */
    public final C16672w4 mo54965a() {
        return this.f47936c;
    }
}
