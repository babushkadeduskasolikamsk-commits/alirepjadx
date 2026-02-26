package com.taobao.accs.dispatch;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.Utils;

/* loaded from: classes.dex */
public class IntentDispatch {
    public static final String TAG = "IntentDispatch";

    public static void dispatchIntent(Context context, final Intent intent, final boolean z11) {
        if (context == null || intent == null) {
            ALog.m46595e(TAG, "dispatchIntent context or intent is null", new Object[0]);
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        try {
            if (Utils.isTarget26(applicationContext)) {
                ALog.m46596i(TAG, "dispatchIntent bind service start", "intent", intent.toString());
                applicationContext.bindService(intent, new ServiceConnection() { // from class: com.taobao.accs.dispatch.IntentDispatch.1
                    @Override // android.content.ServiceConnection
                    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                        ALog.m46593d(IntentDispatch.TAG, "bindService connected", "componentName", componentName.toString());
                        Messenger messenger = new Messenger(iBinder);
                        Message message = new Message();
                        message.getData().putParcelable("intent", intent);
                        try {
                            try {
                                messenger.send(message);
                                if (z11) {
                                    applicationContext.unbindService(this);
                                }
                            } catch (RemoteException e11) {
                                ALog.m46595e(IntentDispatch.TAG, "dispatch intent with exception", e11.toString());
                                e11.printStackTrace();
                                if (z11) {
                                    applicationContext.unbindService(this);
                                }
                            }
                        } catch (Throwable th2) {
                            if (z11) {
                                applicationContext.unbindService(this);
                            }
                            throw th2;
                        }
                    }

                    @Override // android.content.ServiceConnection
                    public void onServiceDisconnected(ComponentName componentName) {
                        ALog.m46593d(IntentDispatch.TAG, "bindService on disconnect", "componentName", componentName.toString());
                    }
                }, 1);
            } else {
                ALog.m46596i(TAG, "dispatchIntent start service ", new Object[0]);
                applicationContext.startService(intent);
            }
        } catch (Exception e11) {
            ALog.m46595e(TAG, "dispatchIntent method call with exception ", e11.toString());
            e11.printStackTrace();
        }
    }
}
