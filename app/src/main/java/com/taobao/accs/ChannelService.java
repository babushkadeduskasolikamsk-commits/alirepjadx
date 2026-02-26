package com.taobao.accs;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.taobao.accs.base.BaseService;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;

/* loaded from: classes5.dex */
public class ChannelService extends BaseService {
    public static final int DEFAULT_FORGROUND_V = 24;
    static final int NOTIFY_ID = 9371;
    public static int SDK_VERSION_CODE = 221;
    public static final String SUPPORT_FOREGROUND_VERSION_KEY = "support_foreground_v";
    static final String TAG = "ChannelService";
    private static ChannelService mInstance;
    private boolean mFristStarted = true;

    public static class KernelService extends Service {
        private static KernelService instance;
        private Context mContext;

        public static KernelService getInstance() {
            return instance;
        }

        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            return null;
        }

        @Override // android.app.Service
        public void onCreate() {
            super.onCreate();
            instance = this;
            this.mContext = getApplicationContext();
        }

        @Override // android.app.Service
        public void onDestroy() {
            try {
                stopForeground(true);
            } catch (Throwable th2) {
                ALog.m46594e(ChannelService.TAG, "onDestroy", th2, new Object[0]);
            }
            instance = null;
            super.onDestroy();
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i11, int i12) {
            try {
                ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.ChannelService.KernelService.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            ChannelService channelService = ChannelService.getInstance();
                            int i13 = KernelService.this.mContext.getPackageManager().getPackageInfo(KernelService.this.getPackageName(), 0).applicationInfo.icon;
                            if (i13 != 0) {
                                Notification.Builder builder = new Notification.Builder(KernelService.this.mContext);
                                builder.setSmallIcon(i13);
                                channelService.startForeground(ChannelService.NOTIFY_ID, builder.build());
                                Notification.Builder builder2 = new Notification.Builder(KernelService.this.mContext);
                                builder2.setSmallIcon(i13);
                                KernelService.instance.startForeground(ChannelService.NOTIFY_ID, builder2.build());
                                KernelService.instance.stopForeground(true);
                            }
                            KernelService.instance.stopSelf();
                        } catch (Throwable th2) {
                            ALog.m46594e(ChannelService.TAG, " onStartCommand run", th2, new Object[0]);
                        }
                    }
                });
            } catch (Throwable th2) {
                ALog.m46594e(ChannelService.TAG, " onStartCommand", th2, new Object[0]);
            }
            return super.onStartCommand(intent, i11, i12);
        }
    }

    public static ChannelService getInstance() {
        return mInstance;
    }

    public static int getSupportForegroundVer(Context context) {
        try {
            return context.getSharedPreferences(Constants.SP_FILE_NAME, 0).getInt(SUPPORT_FOREGROUND_VERSION_KEY, 24);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "getSupportForegroundVer fail:", th2, ExperimentGroupDO.COLUMN_KEY, SUPPORT_FOREGROUND_VERSION_KEY);
            return 24;
        }
    }

    public static void startKernel(Context context) {
        try {
            if (Build.VERSION.SDK_INT < getSupportForegroundVer(context)) {
                Intent intent = new Intent(context, (Class<?>) KernelService.class);
                intent.setPackage(context.getPackageName());
                context.startService(intent);
            }
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "startKernel", th2, new Object[0]);
        }
    }

    public static void stopKernel(Context context) {
        try {
            if (Build.VERSION.SDK_INT < getSupportForegroundVer(context)) {
                Intent intent = new Intent(context, (Class<?>) KernelService.class);
                intent.setPackage(context.getPackageName());
                context.stopService(intent);
            }
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "stopKernel", th2, new Object[0]);
        }
    }

    @Override // com.taobao.accs.base.BaseService, android.app.Service
    public void onCreate() {
        super.onCreate();
        mInstance = this;
    }

    @Override // com.taobao.accs.base.BaseService, android.app.Service
    public void onDestroy() {
        stopKernel(getApplicationContext());
        super.onDestroy();
    }

    @Override // com.taobao.accs.base.BaseService, android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        if (this.mFristStarted) {
            this.mFristStarted = false;
            startKernel(getApplicationContext());
        }
        return super.onStartCommand(intent, i11, i12);
    }
}
