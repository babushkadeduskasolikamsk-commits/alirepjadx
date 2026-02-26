package com.aliexpress.module.push.service;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.Map;
import p548r9.AbstractC20694c;

/* loaded from: classes.dex */
public abstract class IPushService extends AbstractC20694c {
    public static final String INTENT_KEY_DATA_TYPE = "NotificationDispatcherActivity_intent_key_data_type";

    public abstract void showPushPermissionRequestDialog(Context context);

    public abstract void simpleCallNotification(@NonNull Context context, String str, String str2, String str3, Map<String, String> map);

    @Deprecated
    public abstract void trackNotificationStatus();
}
