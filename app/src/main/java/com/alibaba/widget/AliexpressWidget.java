package com.alibaba.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.aliexpresshd.C4145R;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.module.push.service.PendingIntentFlagsKt;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.HashMap;
import p736x8.C22937g;
import s30.C21415i;

/* loaded from: classes4.dex */
public class AliexpressWidget extends AppWidgetProvider {

    /* renamed from: a */
    public static RemoteViews f16345a;

    public static class ChineseLauncherClickTrackException extends Exception {
        private ChineseLauncherClickTrackException() {
        }
    }

    public static class ChineseLauncherWidgetViewTrackException extends Exception {
        private ChineseLauncherWidgetViewTrackException() {
        }
    }

    /* renamed from: c */
    public static void m18953c(Context context, AppWidgetManager appWidgetManager, int i11) {
        f16345a = new RemoteViews(context.getPackageName(), C4145R.d.f14147f);
        Intent intent = new Intent("com.alibaba.aliexpress.widget.icon.click");
        intent.setComponent(new ComponentName(context, (Class<?>) AliexpressWidget.class));
        f16345a.setOnClickPendingIntent(C4145R.c.f14127f, PendingIntent.getBroadcast(context, 0, intent, PendingIntentFlagsKt.withImmutability(0)));
        Intent intent2 = new Intent("com.alibaba.aliexpress.widget.search.click");
        intent2.setComponent(new ComponentName(context, (Class<?>) AliexpressWidget.class));
        f16345a.setOnClickPendingIntent(C4145R.c.f14141t, PendingIntent.getBroadcast(context, 0, intent2, PendingIntentFlagsKt.withImmutability(0)));
        Intent intent3 = new Intent("com.alibaba.aliexpress.widget.qrcode.click");
        intent3.setComponent(new ComponentName(context, (Class<?>) AliexpressWidget.class));
        f16345a.setOnClickPendingIntent(C4145R.c.f14128g, PendingIntent.getBroadcast(context, 0, intent3, PendingIntentFlagsKt.withImmutability(0)));
        appWidgetManager.updateAppWidget(i11, f16345a);
    }

    /* renamed from: a */
    public final void m18954a() {
        AbstractC4882b.m20316d(C21415i.m68740b(), new ChineseLauncherClickTrackException());
    }

    /* renamed from: b */
    public final void m18955b() {
        AbstractC4882b.m20316d(C21415i.m68740b(), new ChineseLauncherWidgetViewTrackException());
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            super.onReceive(context, intent);
        } catch (Throwable th2) {
            AbstractC8190i.m30866d("AliexpressWidget", th2, new Object[0]);
        }
        if (f16345a == null) {
            f16345a = new RemoteViews(context.getPackageName(), C4145R.d.f14147f);
        }
        AbstractC8190i.m30867e("AliexpressWidget", "onReceive action: " + intent.getAction(), new Object[0]);
        if (intent.getAction() != null && intent.getAction().equals("com.alibaba.aliexpress.widget.icon.click")) {
            m18954a();
            Intent intentM72751a = C22937g.m72751a(context);
            intentM72751a.setFlags(268435456);
            context.startActivity(intentM72751a);
            try {
                TrackUtil.onCommitEvent("WidgetIconClick", new HashMap());
            } catch (Exception unused) {
            }
        }
        if (intent.getAction() != null && intent.getAction().equals("com.alibaba.aliexpress.widget.search.click")) {
            m18954a();
            Nav.m30740h(context).m30750D("https://m.aliexpress.com/app/search.htm");
            try {
                TrackUtil.onCommitEvent("WidgetSearchClick", new HashMap());
            } catch (Exception unused2) {
            }
        }
        if (intent.getAction() != null && intent.getAction().equals("com.alibaba.aliexpress.widget.qrcode.click")) {
            m18954a();
            try {
                Nav.m30740h(context).m30756J(268435456).m30750D("https://m.aliexpress.com/app/search/imageSearch.html");
                TrackUtil.onCommitEvent("WidgetQrcodeClick", new HashMap());
            } catch (Exception unused3) {
            }
        }
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        appWidgetManager.updateAppWidget(appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) AliexpressWidget.class)), f16345a);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        AbstractC8190i.m30867e("AliexpressWidget", " onUpdate.........", new Object[0]);
        m18955b();
        for (int i11 : iArr) {
            m18953c(context, appWidgetManager, i11);
        }
    }
}
