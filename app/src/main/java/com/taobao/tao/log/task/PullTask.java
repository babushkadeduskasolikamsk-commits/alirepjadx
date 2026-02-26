package com.taobao.tao.log.task;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.taobao.tao.log.CommandDataCenter;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.message.MessageReponse;
import com.taobao.tao.log.message.SendMessage;
import com.taobao.tao.log.monitor.TLogStage;

/* loaded from: classes5.dex */
public class PullTask {
    private static final int PULL_MSG = 0;
    private static String TAG = "TLOG.PullTask";
    private Handler mHandler;
    private HandlerThread mHandlerThread;

    @TargetApi(14)
    public class AdapterActivityLifeCycle implements Application.ActivityLifecycleCallbacks {
        private int mActivitiesActive;
        private boolean mIsInForeground;

        private AdapterActivityLifeCycle() {
            this.mActivitiesActive = 0;
            this.mIsInForeground = false;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            this.mActivitiesActive++;
            if (!this.mIsInForeground) {
                PullTask.this.mHandler.sendEmptyMessage(0);
            }
            this.mIsInForeground = true;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            int i11 = this.mActivitiesActive - 1;
            this.mActivitiesActive = i11;
            if (i11 == 0) {
                this.mIsInForeground = false;
                PullTask.this.mHandler.sendEmptyMessage(0);
            }
        }
    }

    public static class CreateInstance {
        private static PullTask instance = new PullTask();

        private CreateInstance() {
        }
    }

    public static PullTask getInstance() {
        return CreateInstance.instance;
    }

    public void handle(MessageReponse messageReponse) {
        CommandDataCenter.getInstance().onData(messageReponse.serviceId, messageReponse.userId, messageReponse.dataId, messageReponse.result.getBytes());
    }

    public void pull() {
        try {
            this.mHandler.sendEmptyMessage(0);
        } catch (Exception e11) {
            Log.e(TAG, "pull task error", e11);
        }
    }

    public void start() {
        HandlerThread handlerThread = new HandlerThread("tlog_pull_msg", 19);
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.mHandlerThread.getLooper()) { // from class: com.taobao.tao.log.task.PullTask.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 0) {
                    return;
                }
                TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, PullTask.TAG, "消息拉取：主动发送消息，拉取任务");
                SendMessage.pull(TLogInitializer.getInstance().getContext());
            }
        };
        this.mHandler = handler;
        handler.sendEmptyMessage(0);
        Application application = TLogInitializer.getInstance().getApplication();
        if (application != null) {
            application.registerActivityLifecycleCallbacks(new AdapterActivityLifeCycle());
        }
    }

    private PullTask() {
    }
}
