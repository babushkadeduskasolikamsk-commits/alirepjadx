package com.taobao.android.launcher.common.api;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes.dex */
public interface OnDemandReceiver {
    void onAppCreated(Context context);

    void onBackground(Activity activity);

    void onBootFinished();

    void onColdLogin();

    void onFirstActivityCreated(Activity activity);

    void onFirstActivityDestroyed(Activity activity);

    void onFirstActivityStarted(Activity activity);

    void onFirstActivityStopped(Activity activity);

    void onForeground(Activity activity);

    void onIdle();

    void onLogin();

    void onLogout();

    void onSchemaWaked(Activity activity);
}
