package com.yandex.runtime.sensors.internal;

import a00.C0013d;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.util.Log;
import c10.AbstractC3527a;
import c10.InterfaceC3531c;
import com.google.android.gms.location.ActivityRecognitionResult;
import com.google.android.gms.location.DetectedActivity;
import com.google.android.gms.tasks.Task;
import com.yandex.runtime.NativeObject;
import com.yandex.runtime.Runtime;
import i10.InterfaceC15262f;
import i10.InterfaceC15264g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes4.dex */
public class ActivityTrackerSubscription {
    private static final String BROADCAST_ACTION = "activityRecognitionAction";
    private static final int FLAG_MUTABLE = 33554432;
    private static final long MS_IN_SEC = 1000;
    private static final String TAG = "com.yandex.runtime.sensors.internal.ActivityTrackerSubscription";
    private BroadcastReceiver broadcastReceiver_;
    private InterfaceC3531c client_;
    private boolean connected_;
    private NativeObject nativeObject_;
    private PendingIntent pendingIntent_;

    public class ActivityTrackerBroadcastReceiver extends BroadcastReceiver {
        private ActivityTrackerBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (ActivityRecognitionResult.m36609t(intent)) {
                ActivityTrackerSubscription.this.handle(ActivityRecognitionResult.m36608i(intent));
            }
        }
    }

    public ActivityTrackerSubscription(NativeObject nativeObject, int i11) {
        this.connected_ = false;
        this.nativeObject_ = nativeObject;
        Intent intent = new Intent();
        intent.setAction(BROADCAST_ACTION);
        intent.setPackage(Runtime.getApplicationContext().getPackageName());
        this.pendingIntent_ = PendingIntent.getBroadcast(Runtime.getApplicationContext(), 0, intent, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        this.client_ = AbstractC3527a.m15507a(Runtime.getApplicationContext());
        this.broadcastReceiver_ = new ActivityTrackerBroadcastReceiver();
        Task taskMo15509i = this.client_.mo15509i(i11 * MS_IN_SEC, this.pendingIntent_);
        taskMo15509i.mo37723g(new InterfaceC15264g() { // from class: com.yandex.runtime.sensors.internal.ActivityTrackerSubscription.1
            @Override // i10.InterfaceC15264g
            public void onSuccess(Object obj) {
                String unused = ActivityTrackerSubscription.TAG;
            }
        });
        taskMo15509i.mo37721e(new InterfaceC15262f() { // from class: com.yandex.runtime.sensors.internal.ActivityTrackerSubscription.2
            @Override // i10.InterfaceC15262f
            public void onFailure(Exception exc) {
                Log.e(ActivityTrackerSubscription.TAG, "ActivityTracker failed to subscribe: " + exc.getMessage());
            }
        });
        Runtime.getApplicationContext().registerReceiver(this.broadcastReceiver_, new IntentFilter(BROADCAST_ACTION));
        this.connected_ = true;
    }

    private void doStop() {
        this.client_.mo15508b(this.pendingIntent_);
        Runtime.getApplicationContext().unregisterReceiver(this.broadcastReceiver_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handle(ActivityRecognitionResult activityRecognitionResult) {
        HashMap map = new HashMap();
        Iterator it = activityRecognitionResult.m36611k().iterator();
        while (it.hasNext()) {
            int iM36623k = ((DetectedActivity) it.next()).m36623k();
            if (iM36623k != 2) {
                map.put(Integer.valueOf(iM36623k), Float.valueOf(r1.m36622i() / 100.0f));
            }
        }
        updateActivity(this.nativeObject_, map);
    }

    public static boolean isActivityTrackerAvailable() {
        return C0013d.m8p().mo12i(Runtime.getApplicationContext()) == 0;
    }

    public static native void updateActivity(NativeObject nativeObject, Map map);

    public void stop() {
        if (this.connected_) {
            doStop();
            this.connected_ = false;
        }
    }
}
