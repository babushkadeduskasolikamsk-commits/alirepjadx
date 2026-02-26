package com.taobao.accs.base;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.taobao.accs.common.Constants;
import com.taobao.accs.internal.ReceiverImpl;
import com.taobao.accs.update.ACCSClassLoader;
import com.taobao.accs.utl.ALog;

/* loaded from: classes5.dex */
public class BaseReceiver extends BroadcastReceiver {
    private static final String TAG = "BaseReceiver";
    private IBaseReceiver baseReceiver;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.baseReceiver == null) {
            try {
                this.baseReceiver = (IBaseReceiver) ACCSClassLoader.getInstance().getClassLoader(context.getApplicationContext()).loadClass(Constants.RECEIVER_IMPL_NAME).getDeclaredConstructor(null).newInstance(null);
            } catch (Exception e11) {
                e11.printStackTrace();
                try {
                    this.baseReceiver = (IBaseReceiver) ReceiverImpl.class.newInstance();
                } catch (Exception e12) {
                    ALog.m46594e(TAG, "onReceive1", e12, new Object[0]);
                }
                ALog.m46594e(TAG, "onReceive", e11, new Object[0]);
            }
            if (this.baseReceiver == null) {
                ALog.m46595e(TAG, "onReceive baseReceiver NULL", new Object[0]);
            } else {
                ALog.m46593d(TAG, "onReceive", new Object[0]);
                this.baseReceiver.onReceive(context, intent);
            }
        }
    }
}
