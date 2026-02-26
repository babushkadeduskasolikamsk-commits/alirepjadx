package com.taobao.accs.internal;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.base.IBaseService;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.net.BaseConnection;
import com.taobao.accs.net.SpdyConnection;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.accs.utl.Utils;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes5.dex */
public abstract class ElectionServiceImpl implements IBaseService {
    private static final String TAG = "ElectionServiceImpl";
    protected static ConcurrentHashMap<String, BaseConnection> mConnections = new ConcurrentHashMap<>(2);
    private Service mBaseService;
    private Context mContext;

    public ElectionServiceImpl(Service service) {
        this.mBaseService = service;
        this.mContext = service.getApplicationContext();
    }

    public static BaseConnection getConnection(Context context, String str, boolean z11, int i11) {
        BaseConnection baseConnection = null;
        try {
            if (TextUtils.isEmpty(str)) {
                ALog.m46599w(TAG, "getConnection configTag null or env invalid", "conns.size", Integer.valueOf(mConnections.size()));
                if (mConnections.size() > 0) {
                    return mConnections.elements().nextElement();
                }
                return null;
            }
            ALog.m46596i(TAG, "getConnection", Constants.KEY_CONFIG_TAG, str, "start", Boolean.valueOf(z11));
            AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str);
            if (configByTag != null && configByTag.getDisableChannel()) {
                ALog.m46595e(TAG, "getConnection channel disabled!", Constants.KEY_CONFIG_TAG, str);
                return null;
            }
            int mode = Utils.getMode(context);
            String str2 = str + "|" + mode;
            BaseConnection baseConnection2 = mConnections.get(str2);
            if (baseConnection2 != null) {
                return baseConnection2;
            }
            try {
                AccsClientConfig.mEnv = mode;
                SpdyConnection spdyConnection = new SpdyConnection(context, 0, str);
                if (z11) {
                    spdyConnection.start();
                }
                if (mConnections.size() < 10) {
                    mConnections.put(str2, spdyConnection);
                    return spdyConnection;
                }
                ALog.m46595e(TAG, "getConnection fail as exist too many conns!!!", new Object[0]);
                return spdyConnection;
            } catch (Throwable th2) {
                th = th2;
                baseConnection = baseConnection2;
                ALog.m46594e(TAG, "getConnection", th, new Object[0]);
                return baseConnection;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleStartCommand(Intent intent) {
        try {
            String stringExtra = intent.getStringExtra(Constants.KEY_PACKAGE_NAME);
            String stringExtra2 = intent.getStringExtra("appKey");
            String stringExtra3 = intent.getStringExtra("ttid");
            String stringExtra4 = intent.getStringExtra("app_sercet");
            String stringExtra5 = intent.getStringExtra(Constants.KEY_CONFIG_TAG);
            int intExtra = intent.getIntExtra(Constants.KEY_MODE, 0);
            ALog.m46596i(TAG, "handleStartCommand", Constants.KEY_CONFIG_TAG, stringExtra5, "appkey", stringExtra2, "appSecret", stringExtra4, "ttid", stringExtra3, "pkg", stringExtra);
            if (TextUtils.isEmpty(stringExtra) || TextUtils.isEmpty(stringExtra2) || !stringExtra.equals(this.mContext.getPackageName())) {
                return;
            }
            Utils.setMode(this.mContext, intExtra);
            BaseConnection connection = getConnection(this.mContext, stringExtra5, false, -1);
            if (connection != null) {
                connection.mTtid = stringExtra3;
            } else {
                ALog.m46595e(TAG, "handleStartCommand start action, no connection", Constants.KEY_CONFIG_TAG, stringExtra5);
            }
            UtilityImpl.saveAppKey(this.mContext, stringExtra2, stringExtra4);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "handleStartCommand", th2, new Object[0]);
        }
    }

    @Override // com.taobao.accs.base.IBaseService
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // com.taobao.accs.base.IBaseService
    public void onCreate() {
        ALog.m46596i(TAG, "onCreate,", Constants.KEY_SDK_VERSION, Integer.valueOf(Constants.SDK_VERSION_CODE));
    }

    @Override // com.taobao.accs.base.IBaseService
    public void onDestroy() {
        ALog.m46595e(TAG, "Service onDestroy", new Object[0]);
        this.mContext = null;
        this.mBaseService = null;
    }

    public abstract int onHostStartCommand(Intent intent, int i11, int i12);

    @Override // com.taobao.accs.base.IBaseService
    public int onStartCommand(final Intent intent, int i11, int i12) {
        if (intent == null) {
            return 2;
        }
        String action = intent.getAction();
        ALog.m46596i(TAG, "onStartCommand begin", "action", action);
        if (TextUtils.equals(action, Constants.ACTION_START_SERVICE)) {
            ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.internal.ElectionServiceImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    ElectionServiceImpl.this.handleStartCommand(intent);
                }
            });
        }
        return onHostStartCommand(intent, i11, i12);
    }

    @Override // com.taobao.accs.base.IBaseService
    public boolean onUnbind(Intent intent) {
        return false;
    }

    public abstract void onVotedHost();
}
