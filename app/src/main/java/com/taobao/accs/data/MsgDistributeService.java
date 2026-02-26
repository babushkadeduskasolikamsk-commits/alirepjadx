package com.taobao.accs.data;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Messenger;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;

/* loaded from: classes.dex */
public class MsgDistributeService extends Service {
    private static final String TAG = "MsgDistributeService";
    private Messenger messenger = new Messenger(new Handler() { // from class: com.taobao.accs.data.MsgDistributeService.1
        @Override // android.os.Handler
        public void handleMessage(android.os.Message message) {
            if (message != null) {
                ALog.m46596i(MsgDistributeService.TAG, "handleMessage on receive msg", "msg", message.toString());
                Intent intent = (Intent) message.getData().getParcelable("intent");
                if (intent != null) {
                    ALog.m46596i(MsgDistributeService.TAG, "handleMessage get intent success", "intent", intent.toString());
                    MsgDistributeService.this.onStartCommand(intent, 0, 0);
                }
            }
        }
    });

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.messenger.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        try {
            ALog.m46596i(TAG, "onStartCommand", "action", intent.getAction());
            if (TextUtils.isEmpty(intent.getAction()) || !TextUtils.equals(intent.getAction(), Constants.ACTION_SEND)) {
                ALog.m46596i(TAG, "onStartCommand distribute message", new Object[0]);
                MsgDistribute.distribMessage(getApplicationContext(), intent);
            } else {
                ALog.m46596i(TAG, "onStartCommand send message", new Object[0]);
                ACCSManager.AccsRequest accsRequest = (ACCSManager.AccsRequest) intent.getSerializableExtra(Constants.KEY_SEND_REQDATA);
                String stringExtra = intent.getStringExtra(Constants.KEY_PACKAGE_NAME);
                String stringExtra2 = intent.getStringExtra("appKey");
                String stringExtra3 = intent.getStringExtra(Constants.KEY_CONFIG_TAG);
                if (TextUtils.isEmpty(stringExtra3)) {
                    stringExtra3 = stringExtra2;
                }
                ACCSManager.getAccsInstance(getApplicationContext(), stringExtra2, stringExtra3).sendRequest(getApplicationContext(), accsRequest, stringExtra, false);
            }
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "onStartCommand", th2, new Object[0]);
        }
        return 2;
    }
}
