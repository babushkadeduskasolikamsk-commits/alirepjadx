package com.taobao.accs.base;

import android.content.Intent;
import android.os.IBinder;

/* loaded from: classes5.dex */
public interface IBaseService {
    IBinder onBind(Intent intent);

    void onCreate();

    void onDestroy();

    int onStartCommand(Intent intent, int i11, int i12);

    boolean onUnbind(Intent intent);
}
