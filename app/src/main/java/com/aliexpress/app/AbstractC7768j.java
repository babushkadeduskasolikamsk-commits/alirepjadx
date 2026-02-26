package com.aliexpress.app;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.aliexpress.aer.core.analytics.aer.AbstractC4733g;
import com.aliexpress.aer.core.analytics.aer.C4736j;
import com.aliexpress.aer.core.analytics.aer.InterfaceC4743n;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import com.aliexpress.aer.core.cookie.AerCookieManager;
import com.aliexpress.aer.core.cookie.C4855e;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import com.aliexpress.service.nav.C8174c;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p000.C0000a;
import pe.AbstractC20164a;
import pe.C20167d;
import pe.C20168e;

/* renamed from: com.aliexpress.app.j */
/* loaded from: classes.dex */
public abstract class AbstractC7768j {
    /* renamed from: e */
    public static final void m29251e(Application application) {
        ActivityManager.RecentTaskInfo taskInfo;
        Intrinsics.checkNotNullParameter(application, "<this>");
        Object objM6908l = ContextCompat.m6908l(application, ActivityManager.class);
        Intrinsics.checkNotNull(objM6908l);
        List<ActivityManager.AppTask> appTasks = ((ActivityManager) objM6908l).getAppTasks();
        Intrinsics.checkNotNull(appTasks);
        ActivityManager.AppTask appTask = (ActivityManager.AppTask) CollectionsKt.singleOrNull((List) appTasks);
        Intent intent = null;
        if (appTask != null && (taskInfo = appTask.getTaskInfo()) != null) {
            Intent intent2 = taskInfo.baseIntent;
            if (m29252f(taskInfo)) {
                intent = intent2;
            }
        }
        if (intent != null) {
            C0000a.f0a.m0a(intent);
        }
    }

    /* renamed from: f */
    public static final boolean m29252f(ActivityManager.RecentTaskInfo recentTaskInfo) {
        return Build.VERSION.SDK_INT >= 29 ? recentTaskInfo.isRunning : recentTaskInfo.id != -1;
    }

    /* renamed from: g */
    public static final void m29253g() {
        C4736j.f17066a.m19785a(AbstractC4733g.a.f17057b, new InterfaceC4743n() { // from class: com.aliexpress.app.g
            @Override // com.aliexpress.aer.core.analytics.aer.InterfaceC4743n
            /* renamed from: a */
            public final void mo19777a(AbstractC20164a abstractC20164a, boolean z11) {
                AbstractC7768j.m29254h((C20168e) abstractC20164a, z11);
            }
        });
    }

    /* renamed from: h */
    public static final void m29254h(C20168e event, boolean z11) {
        Intrinsics.checkNotNullParameter(event, "event");
        AbstractC4750c.m19865a().m19813c(event);
    }

    /* renamed from: i */
    public static final void m29255i() {
        C4736j.f17066a.m19785a(AbstractC4733g.a.f17057b, new InterfaceC4743n() { // from class: com.aliexpress.app.h
            @Override // com.aliexpress.aer.core.analytics.aer.InterfaceC4743n
            /* renamed from: a */
            public final void mo19777a(AbstractC20164a abstractC20164a, boolean z11) {
                AbstractC7768j.m29256j((C20168e) abstractC20164a, z11);
            }
        });
    }

    /* renamed from: j */
    public static final void m29256j(C20168e event, boolean z11) {
        Intrinsics.checkNotNullParameter(event, "event");
        String actionType = event.getActionType();
        if (Intrinsics.areEqual(actionType, "page_view")) {
            C8174c.m30780b(String.valueOf(C20167d.m75819getNameimpl(event.m75833getPagerSyTqfU())));
        } else if (Intrinsics.areEqual(actionType, "page_leave")) {
            C8174c.m30781c(String.valueOf(C20167d.m75819getNameimpl(event.m75833getPagerSyTqfU())));
        }
    }

    /* renamed from: k */
    public static final void m29257k() {
        EventCenter.m30729a().m30735g(new InterfaceC8163a() { // from class: com.aliexpress.app.i
            @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
            public final void onEventHandler(EventBean eventBean) {
                AbstractC7768j.m29258l(eventBean);
            }
        }, EventType.build("APP_SETTING_CHANGE", 400));
    }

    /* renamed from: l */
    public static final void m29258l(EventBean eventBean) {
        List listM30689f = BaseApplication.m30689f();
        Intrinsics.checkNotNullExpressionValue(listM30689f, "allActivities(...)");
        Iterator it = listM30689f.iterator();
        while (it.hasNext()) {
            ((Activity) it.next()).recreate();
        }
    }

    /* renamed from: m */
    public static final void m29259m() {
        m29260n();
    }

    /* renamed from: n */
    public static final void m29260n() {
        InterfaceC8163a interfaceC8163a = new InterfaceC8163a() { // from class: com.aliexpress.app.f
            @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
            public final void onEventHandler(EventBean eventBean) {
                AbstractC7768j.m29261o(eventBean);
            }
        };
        for (Pair pair : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m57998to("APP_SETTING_CHANGE", 500), TuplesKt.m57998to("SettingsEvent", 1000), TuplesKt.m57998to("SettingsEvent", 1002), TuplesKt.m57998to("SettingsEvent", 1001)})) {
            EventCenter.m30729a().m30735g(interfaceC8163a, EventType.build((String) pair.getFirst(), ((Number) pair.getSecond()).intValue()));
        }
    }

    /* renamed from: o */
    public static final void m29261o(EventBean eventBean) {
        AerCookieManager.m20223l(C4855e.f17346a.m20250g(), null, 1, null);
    }
}
