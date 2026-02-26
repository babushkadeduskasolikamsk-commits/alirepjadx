package com.aliexpress.aer.core.analytics;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.AbstractC1528b;
import androidx.core.app.InterfaceC1545s;
import androidx.core.util.InterfaceC1607b;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.core.analytics.aer.OpenAppReason;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import com.taobao.orange.OConstant;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import pd0.AbstractC20154c;

/* renamed from: com.aliexpress.aer.core.analytics.y */
/* loaded from: classes.dex */
public final class C4834y extends AbstractC20154c {
    /* renamed from: b */
    public static final void m20179b(C4834y c4834y, Activity activity, Intent intent) {
        c4834y.m20180c(activity, intent);
    }

    /* renamed from: c */
    public final void m20180c(Activity activity, Intent intent) {
        String dataString;
        if (intent == null || !Intrinsics.areEqual(intent.getAction(), "android.intent.action.VIEW") || !intent.getBooleanExtra("handleExternalUrl", true) || (dataString = intent.getDataString()) == null) {
            return;
        }
        Uri uriM6727v = AbstractC1528b.m6727v(activity);
        if (Intrinsics.areEqual(uriM6727v != null ? uriM6727v.getAuthority() : null, activity.getPackageName())) {
            return;
        }
        intent.putExtra("handleExternalUrl", false);
        m20181d(dataString);
        m20182e(dataString);
        AbstractC4750c.m19865a().m19824n(StringsKt.startsWith$default(dataString, OConstant.HTTP, false, 2, (Object) null) ? OpenAppReason.FromUniversalLink : OpenAppReason.FromUrl, dataString);
    }

    /* renamed from: d */
    public final void m20181d(String str) {
        TrackUtil.shortExternalUrl = str;
        TrackUtil.externalUrl = str;
    }

    /* renamed from: e */
    public final void m20182e(String str) {
        Map affMap = TrackUtil.getAffMap();
        if (affMap == null) {
            affMap = new LinkedHashMap();
        }
        affMap.put(TrackUtil.TM_URL_AFF_KEY, str);
        TrackUtil.setAffMap(affMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(final Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (bundle == null) {
            m20180c(activity, activity.getIntent());
        }
        if (activity instanceof InterfaceC1545s) {
            ((InterfaceC1545s) activity).mo1130M(new InterfaceC1607b() { // from class: com.aliexpress.aer.core.analytics.x
                @Override // androidx.core.util.InterfaceC1607b
                public final void accept(Object obj) {
                    C4834y.m20179b(this.f17305a, activity, (Intent) obj);
                }
            });
        }
    }
}
