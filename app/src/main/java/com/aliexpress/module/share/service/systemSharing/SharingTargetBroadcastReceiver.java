package com.aliexpress.module.share.service.systemSharing;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.RequiresApi;
import com.aliexpress.module.share.service.pojo.AerSystemSharingAnalyticsInfo;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0017¨\u0006\n"}, m57991d2 = {"Lcom/aliexpress/module/share/service/systemSharing/SharingTargetBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "module-share_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class SharingTargetBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    @RequiresApi
    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        ComponentName componentName;
        if (intent == null || (componentName = (ComponentName) intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT")) == null) {
            return;
        }
        String packageName = componentName.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        Bundle extras = intent.getExtras();
        Serializable serializable = extras != null ? extras.getSerializable(AerSystemSharingAnalyticsInfo.USER_TRACK_PARAMS_KEY) : null;
        Map<?, ?> map = serializable instanceof Map ? (Map) serializable : null;
        if (map != null) {
            SharingChooserAnalytics.INSTANCE.trackUtClickEvent(map, packageName);
        }
        Bundle extras2 = intent.getExtras();
        Serializable serializable2 = extras2 != null ? extras2.getSerializable(AerSystemSharingAnalyticsInfo.LOCAL_TRACK_PARAMS_KEY) : null;
        Map<?, ?> map2 = serializable2 instanceof Map ? (Map) serializable2 : null;
        if (map2 != null) {
            SharingChooserAnalytics.INSTANCE.trackLtClickEvent(map2, packageName);
        }
    }
}
