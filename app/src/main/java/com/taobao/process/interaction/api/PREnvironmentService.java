package com.taobao.process.interaction.api;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.taobao.process.interaction.annotation.DefaultImpl;
import com.taobao.process.interaction.common.Proxiable;
import java.lang.ref.WeakReference;

@DefaultImpl("com.taobao.process.interaction.DefaultEnvironmentImpl")
/* loaded from: classes.dex */
public interface PREnvironmentService extends Proxiable {
    String defaultPlatform();

    Application getApplicationContext();

    int getLpid();

    String getProcessName();

    WeakReference<Activity> getTopActivity();

    boolean isForeground(Context context);
}
