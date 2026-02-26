package com.aliexpress.aer.module.push.analytics.presentation;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.InterfaceC1545s;
import androidx.core.util.InterfaceC1607b;
import com.aliexpress.aer.core.utils.AbstractC5289a;
import com.p129ut.mini.UTAnalytics;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pd0.AbstractC20154c;

/* renamed from: com.aliexpress.aer.module.push.analytics.presentation.d */
/* loaded from: classes.dex */
public final class C7052d extends AbstractC20154c {

    /* renamed from: a */
    public static final a f22196a = new a(null);

    /* renamed from: com.aliexpress.aer.module.push.analytics.presentation.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: b */
    public static final void m26900b(C7052d c7052d, Intent intent) {
        c7052d.m26901c(intent);
    }

    /* renamed from: c */
    public final void m26901c(Intent intent) {
        Bundle extras = intent != null ? intent.getExtras() : null;
        String string = extras != null ? extras.getString("pushMsgId") : null;
        if (string == null) {
            return;
        }
        intent.removeExtra("pushMsgId");
        UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("pushMsgId", string);
        C7050b c7050b = C7050b.f22194a;
        c7050b.m26896b();
        c7050b.m26897c(string);
        PushAnalyticsTracker.m26894b("Event_Push_Open", AbstractC5289a.m21515b(extras));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (bundle == null) {
            m26901c(activity.getIntent());
        }
        InterfaceC1545s interfaceC1545s = activity instanceof InterfaceC1545s ? (InterfaceC1545s) activity : null;
        if (interfaceC1545s != null) {
            interfaceC1545s.mo1130M(new InterfaceC1607b() { // from class: com.aliexpress.aer.module.push.analytics.presentation.c
                @Override // androidx.core.util.InterfaceC1607b
                public final void accept(Object obj) {
                    C7052d.m26900b(this.f22195a, (Intent) obj);
                }
            });
        }
    }
}
