package com.taobao.tao.log.godeye.core.control;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.taobao.android.tlog.protocol.model.joint.point.EventJointPoint;
import com.taobao.android.tlog.protocol.model.joint.point.JointPoint;
import com.taobao.android.tlog.protocol.model.joint.point.LifecycleJointPoint;
import com.taobao.android.tlog.protocol.model.joint.point.NotificationJointPoint;
import com.taobao.android.tlog.protocol.model.joint.point.TimerJointPoint;
import com.taobao.process.interaction.utils.MonitorContants;
import com.taobao.tao.log.godeye.api.control.IGodeyeJointPointCenter;
import com.taobao.tao.log.godeye.protocol.model.ClientEvent;
import io.appmetrica.analytics.impl.C15856P2;
import io.appmetrica.analytics.impl.C16127aa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes5.dex */
public class GodeyeJointPointCenter implements IGodeyeJointPointCenter {
    private String lastVisitedPage;
    private final Application mApplication;
    private ConcurrentHashMap<String, List<IGodeyeJointPointCenter.GodeyeJointPointCallback>> mActivityLifecycleJointPointHandlers = new ConcurrentHashMap<>();
    private Vector<IGodeyeJointPointCenter.GodeyeJointPointCallback> mEnterBackgroundJointPointHandlers = new Vector<>();
    private Vector<IGodeyeJointPointCenter.GodeyeJointPointCallback> mEnterForegroundJointPointHandlers = new Vector<>();
    private ConcurrentHashMap<String, List<IGodeyeJointPointCenter.GodeyeJointPointCallback>> mCustomEventJointPointHandlers = new ConcurrentHashMap<>();

    public static class DelayStopHandler extends Handler {
        private final IGodeyeJointPointCenter.GodeyeJointPointCallback mGodeyeJointPointCallback;

        public DelayStopHandler(IGodeyeJointPointCenter.GodeyeJointPointCallback godeyeJointPointCallback) {
            this.mGodeyeJointPointCallback = godeyeJointPointCallback;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            this.mGodeyeJointPointCallback.doCallback();
        }
    }

    @TargetApi(14)
    public class GodeyeAppLifecycleCallback implements Application.ActivityLifecycleCallbacks {
        private int mActivityCounter = 0;

        public GodeyeAppLifecycleCallback() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (Godeye.sharedInstance().isDebugMode()) {
                String strBuildLifecycleKey = GodeyeJointPointCenter.buildLifecycleKey(activity.getClass().getName(), "onActivityCreated");
                GodeyeJointPointCenter godeyeJointPointCenter = GodeyeJointPointCenter.this;
                godeyeJointPointCenter.executeAndClearCallbacks((List) godeyeJointPointCenter.mActivityLifecycleJointPointHandlers.get(strBuildLifecycleKey));
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (Godeye.sharedInstance().isDebugMode()) {
                String strBuildLifecycleKey = GodeyeJointPointCenter.buildLifecycleKey(activity.getClass().getName(), "onActivityDestroyed");
                GodeyeJointPointCenter godeyeJointPointCenter = GodeyeJointPointCenter.this;
                godeyeJointPointCenter.executeAndClearCallbacks((List) godeyeJointPointCenter.mActivityLifecycleJointPointHandlers.get(strBuildLifecycleKey));
                Godeye.sharedInstance().addClientEvent(new ClientEvent(Long.valueOf(System.currentTimeMillis()), strBuildLifecycleKey, null));
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (Godeye.sharedInstance().isDebugMode()) {
                String strBuildLifecycleKey = GodeyeJointPointCenter.buildLifecycleKey(activity.getClass().getName(), "onActivityPaused");
                GodeyeJointPointCenter godeyeJointPointCenter = GodeyeJointPointCenter.this;
                godeyeJointPointCenter.executeAndClearCallbacks((List) godeyeJointPointCenter.mActivityLifecycleJointPointHandlers.get(strBuildLifecycleKey));
                Godeye.sharedInstance().addClientEvent(new ClientEvent(Long.valueOf(System.currentTimeMillis()), strBuildLifecycleKey, null));
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (Godeye.sharedInstance().isDebugMode()) {
                String name = activity.getClass().getName();
                GodeyeJointPointCenter.this.lastVisitedPage = name;
                String strBuildLifecycleKey = GodeyeJointPointCenter.buildLifecycleKey(name, "onActivityResumed");
                GodeyeJointPointCenter godeyeJointPointCenter = GodeyeJointPointCenter.this;
                godeyeJointPointCenter.executeAndClearCallbacks((List) godeyeJointPointCenter.mActivityLifecycleJointPointHandlers.get(strBuildLifecycleKey));
                Godeye.sharedInstance().addClientEvent(new ClientEvent(Long.valueOf(System.currentTimeMillis()), strBuildLifecycleKey, null));
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            if (Godeye.sharedInstance().isDebugMode()) {
                String strBuildLifecycleKey = GodeyeJointPointCenter.buildLifecycleKey(activity.getClass().getName(), "onActivitySaveInstanceState");
                GodeyeJointPointCenter godeyeJointPointCenter = GodeyeJointPointCenter.this;
                godeyeJointPointCenter.executeAndClearCallbacks((List) godeyeJointPointCenter.mActivityLifecycleJointPointHandlers.get(strBuildLifecycleKey));
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            this.mActivityCounter++;
            if (Godeye.sharedInstance().isDebugMode()) {
                String strBuildLifecycleKey = GodeyeJointPointCenter.buildLifecycleKey(activity.getClass().getName(), "onActivityStarted");
                GodeyeJointPointCenter godeyeJointPointCenter = GodeyeJointPointCenter.this;
                godeyeJointPointCenter.executeAndClearCallbacks((List) godeyeJointPointCenter.mActivityLifecycleJointPointHandlers.get(strBuildLifecycleKey));
                Godeye.sharedInstance().addClientEvent(new ClientEvent(Long.valueOf(System.currentTimeMillis()), strBuildLifecycleKey, null));
                if (this.mActivityCounter == 1) {
                    GodeyeJointPointCenter godeyeJointPointCenter2 = GodeyeJointPointCenter.this;
                    godeyeJointPointCenter2.executeAndClearCallbacks(godeyeJointPointCenter2.mEnterForegroundJointPointHandlers);
                    Godeye.sharedInstance().addClientEvent(new ClientEvent(Long.valueOf(System.currentTimeMillis()), "enter_foreground", null));
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            this.mActivityCounter--;
            if (Godeye.sharedInstance().isDebugMode()) {
                String strBuildLifecycleKey = GodeyeJointPointCenter.buildLifecycleKey(activity.getClass().getName(), "onActivityStopped");
                GodeyeJointPointCenter godeyeJointPointCenter = GodeyeJointPointCenter.this;
                godeyeJointPointCenter.executeAndClearCallbacks((List) godeyeJointPointCenter.mActivityLifecycleJointPointHandlers.get(strBuildLifecycleKey));
                Godeye.sharedInstance().addClientEvent(new ClientEvent(Long.valueOf(System.currentTimeMillis()), strBuildLifecycleKey, null));
                if (this.mActivityCounter == 0) {
                    GodeyeJointPointCenter godeyeJointPointCenter2 = GodeyeJointPointCenter.this;
                    godeyeJointPointCenter2.executeAndClearCallbacks(godeyeJointPointCenter2.mEnterBackgroundJointPointHandlers);
                    Godeye.sharedInstance().addClientEvent(new ClientEvent(Long.valueOf(System.currentTimeMillis()), "enter_background", null));
                }
            }
        }
    }

    public static class GodeyeBroadcastReceiver extends BroadcastReceiver {
        private final Context mContext;
        private final IGodeyeJointPointCenter.GodeyeJointPointCallback mGodeyeJointPointCallback;

        public GodeyeBroadcastReceiver(Context context, IGodeyeJointPointCenter.GodeyeJointPointCallback godeyeJointPointCallback) {
            this.mContext = context;
            this.mGodeyeJointPointCallback = godeyeJointPointCallback;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            this.mGodeyeJointPointCallback.doCallback();
            if (this.mGodeyeJointPointCallback.isDisposable()) {
                this.mContext.unregisterReceiver(this);
            }
        }
    }

    public static class GodeyeJointPointCallbackWithStartHook extends IGodeyeJointPointCenter.GodeyeJointPointCallback {
        private final IGodeyeJointPointCenter.GodeyeJointPointCallback mGodeyeJointPointCallback;

        public GodeyeJointPointCallbackWithStartHook(IGodeyeJointPointCenter.GodeyeJointPointCallback godeyeJointPointCallback) {
            this.mGodeyeJointPointCallback = godeyeJointPointCallback;
        }

        @Override // com.taobao.tao.log.godeye.api.control.IGodeyeJointPointCenter.GodeyeJointPointCallback
        public void doCallback() {
            this.mGodeyeJointPointCallback.doCallback();
            Godeye.sharedInstance().addClientEvent(new ClientEvent(Long.valueOf(System.currentTimeMillis()), "global_start", null));
        }

        @Override // com.taobao.tao.log.godeye.api.control.IGodeyeJointPointCenter.GodeyeJointPointCallback
        public boolean isDisposable() {
            return this.mGodeyeJointPointCallback.isDisposable();
        }
    }

    public static class GodeyeJointPointCallbackWithStopHook extends IGodeyeJointPointCenter.GodeyeJointPointCallback {
        private final IGodeyeJointPointCenter.GodeyeJointPointCallback mGodeyeJointPointCallback;

        public GodeyeJointPointCallbackWithStopHook(IGodeyeJointPointCenter.GodeyeJointPointCallback godeyeJointPointCallback) {
            this.mGodeyeJointPointCallback = godeyeJointPointCallback;
        }

        @Override // com.taobao.tao.log.godeye.api.control.IGodeyeJointPointCenter.GodeyeJointPointCallback
        public void doCallback() {
            Godeye.sharedInstance().addClientEvent(new ClientEvent(Long.valueOf(System.currentTimeMillis()), "global_end", null));
            this.mGodeyeJointPointCallback.doCallback();
        }

        @Override // com.taobao.tao.log.godeye.api.control.IGodeyeJointPointCenter.GodeyeJointPointCallback
        public boolean isDisposable() {
            return this.mGodeyeJointPointCallback.isDisposable();
        }
    }

    public static class GodeyeStartJointPointCallbackWithDelayStop extends IGodeyeJointPointCenter.GodeyeJointPointCallback {
        private final long mDelayStopMilliSeconds;
        private final IGodeyeJointPointCenter.GodeyeJointPointCallback mGodeyeJointPointCallbackStart;
        private final IGodeyeJointPointCenter.GodeyeJointPointCallback mGodeyeJointPointCallbackStop;

        public GodeyeStartJointPointCallbackWithDelayStop(long j11, IGodeyeJointPointCenter.GodeyeJointPointCallback godeyeJointPointCallback, IGodeyeJointPointCenter.GodeyeJointPointCallback godeyeJointPointCallback2) {
            this.mDelayStopMilliSeconds = j11;
            this.mGodeyeJointPointCallbackStart = godeyeJointPointCallback;
            this.mGodeyeJointPointCallbackStop = godeyeJointPointCallback2;
        }

        @Override // com.taobao.tao.log.godeye.api.control.IGodeyeJointPointCenter.GodeyeJointPointCallback
        public void doCallback() {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.tao.log.godeye.core.control.GodeyeJointPointCenter.GodeyeStartJointPointCallbackWithDelayStop.1
                @Override // java.lang.Runnable
                public void run() {
                    GodeyeStartJointPointCallbackWithDelayStop.this.mGodeyeJointPointCallbackStart.doCallback();
                }
            });
            if (this.mDelayStopMilliSeconds > 0) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.taobao.tao.log.godeye.core.control.GodeyeJointPointCenter.GodeyeStartJointPointCallbackWithDelayStop.2
                    @Override // java.lang.Runnable
                    public void run() {
                        GodeyeStartJointPointCallbackWithDelayStop.this.mGodeyeJointPointCallbackStop.doCallback();
                    }
                }, this.mDelayStopMilliSeconds);
            }
        }
    }

    public GodeyeJointPointCenter(Application application) {
        this.mApplication = application;
        application.registerActivityLifecycleCallbacks(new GodeyeAppLifecycleCallback());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String buildLifecycleKey(String str, String str2) {
        return str + "." + str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeAndClearCallbacks(List<IGodeyeJointPointCenter.GodeyeJointPointCallback> list) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                IGodeyeJointPointCenter.GodeyeJointPointCallback godeyeJointPointCallback = list.get(size);
                godeyeJointPointCallback.doCallback();
                if (godeyeJointPointCallback.isDisposable()) {
                    list.remove(size);
                }
            }
        }
    }

    private void installStartJointPoint(JointPoint jointPoint, IGodeyeJointPointCenter.GodeyeJointPointCallback godeyeJointPointCallback, boolean z11) {
        if (z11 && jointPoint.type.equals("startup")) {
            godeyeJointPointCallback.doCallback();
            return;
        }
        if (jointPoint.type.equals(MonitorContants.IpcTypeLifeCycle)) {
            LifecycleJointPoint lifecycleJointPoint = (LifecycleJointPoint) jointPoint;
            registerActivityLifecycleCallbackHandler(lifecycleJointPoint.page, lifecycleJointPoint.lifecycleMethod, godeyeJointPointCallback);
            return;
        }
        if (jointPoint.type.equals("notification")) {
            registerBroadcastHandler(((NotificationJointPoint) jointPoint).action, godeyeJointPointCallback);
            return;
        }
        if (jointPoint.type.equals(C15856P2.f46649g)) {
            registerEnterBackgroundCallbackHandler(godeyeJointPointCallback);
        } else if (jointPoint.type.equals(C16127aa.f47294g)) {
            registerEnterForegroundCallbackHandler(godeyeJointPointCallback);
        } else if (jointPoint.type.equals("event")) {
            registerCustomEventHandler(((EventJointPoint) jointPoint).eventName, godeyeJointPointCallback);
        }
    }

    private void installStopJointPoint(JointPoint jointPoint, IGodeyeJointPointCenter.GodeyeJointPointCallback godeyeJointPointCallback) {
        if (jointPoint.type.equals(MonitorContants.IpcTypeLifeCycle)) {
            LifecycleJointPoint lifecycleJointPoint = (LifecycleJointPoint) jointPoint;
            registerActivityLifecycleCallbackHandler(lifecycleJointPoint.page, lifecycleJointPoint.lifecycleMethod, godeyeJointPointCallback);
            return;
        }
        if (jointPoint.type.equals("notification")) {
            registerBroadcastHandler(((NotificationJointPoint) jointPoint).action, godeyeJointPointCallback);
            return;
        }
        if (jointPoint.type.equals(C15856P2.f46649g)) {
            registerEnterBackgroundCallbackHandler(godeyeJointPointCallback);
        } else if (jointPoint.type.equals(C16127aa.f47294g)) {
            registerEnterForegroundCallbackHandler(godeyeJointPointCallback);
        } else if (jointPoint.type.equals("event")) {
            registerCustomEventHandler(((EventJointPoint) jointPoint).eventName, godeyeJointPointCallback);
        }
    }

    private void registerActivityLifecycleCallbackHandler(String str, String str2, IGodeyeJointPointCenter.GodeyeJointPointCallback godeyeJointPointCallback) {
        String strBuildLifecycleKey = buildLifecycleKey(str, str2);
        List<IGodeyeJointPointCenter.GodeyeJointPointCallback> list = this.mActivityLifecycleJointPointHandlers.get(strBuildLifecycleKey);
        if (list != null) {
            list.add(godeyeJointPointCallback);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(godeyeJointPointCallback);
        this.mActivityLifecycleJointPointHandlers.put(strBuildLifecycleKey, arrayList);
    }

    private void registerBroadcastHandler(String str, IGodeyeJointPointCenter.GodeyeJointPointCallback godeyeJointPointCallback) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(str);
        this.mApplication.registerReceiver(new GodeyeBroadcastReceiver(this.mApplication, godeyeJointPointCallback), intentFilter);
    }

    private void registerCustomEventHandler(String str, IGodeyeJointPointCenter.GodeyeJointPointCallback godeyeJointPointCallback) {
        List<IGodeyeJointPointCenter.GodeyeJointPointCallback> list = this.mCustomEventJointPointHandlers.get(str);
        if (list != null) {
            list.add(godeyeJointPointCallback);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(godeyeJointPointCallback);
        this.mCustomEventJointPointHandlers.put(str, arrayList);
    }

    private void registerEnterBackgroundCallbackHandler(IGodeyeJointPointCenter.GodeyeJointPointCallback godeyeJointPointCallback) {
        this.mEnterBackgroundJointPointHandlers.add(godeyeJointPointCallback);
    }

    private void registerEnterForegroundCallbackHandler(IGodeyeJointPointCenter.GodeyeJointPointCallback godeyeJointPointCallback) {
        this.mEnterForegroundJointPointHandlers.add(godeyeJointPointCallback);
    }

    @Override // com.taobao.tao.log.godeye.api.control.IGodeyeJointPointCenter
    public String getLastVisitedPage() {
        return this.lastVisitedPage;
    }

    @Override // com.taobao.tao.log.godeye.api.control.IGodeyeJointPointCenter
    public void installJointPoints(JointPoint jointPoint, IGodeyeJointPointCenter.GodeyeJointPointCallback godeyeJointPointCallback, JointPoint jointPoint2, IGodeyeJointPointCenter.GodeyeJointPointCallback godeyeJointPointCallback2, boolean z11) {
        boolean z12;
        long j11;
        if (jointPoint2.type.equals("timer")) {
            j11 = ((TimerJointPoint) jointPoint2).waitMilliseconds;
            z12 = true;
        } else {
            z12 = false;
            j11 = -1;
        }
        GodeyeJointPointCallbackWithStartHook godeyeJointPointCallbackWithStartHook = new GodeyeJointPointCallbackWithStartHook(godeyeJointPointCallback);
        GodeyeJointPointCallbackWithStopHook godeyeJointPointCallbackWithStopHook = new GodeyeJointPointCallbackWithStopHook(godeyeJointPointCallback2);
        if (z12 && j11 > 0) {
            installStartJointPoint(jointPoint, new GodeyeStartJointPointCallbackWithDelayStop(j11, godeyeJointPointCallbackWithStartHook, godeyeJointPointCallbackWithStopHook), z11);
        }
        if (z12) {
            return;
        }
        installStartJointPoint(jointPoint, godeyeJointPointCallbackWithStartHook, z11);
        installStopJointPoint(jointPoint2, godeyeJointPointCallbackWithStopHook);
    }

    public void invokeCustomEventJointPointHandlersIfExist(String str) {
        if (Godeye.sharedInstance().isDebugMode()) {
            List<IGodeyeJointPointCenter.GodeyeJointPointCallback> list = this.mCustomEventJointPointHandlers.get(str);
            if (list != null) {
                Iterator<IGodeyeJointPointCenter.GodeyeJointPointCallback> it = list.iterator();
                while (it.hasNext()) {
                    it.next().doCallback();
                }
            }
            this.mCustomEventJointPointHandlers.remove(str);
        }
    }
}
