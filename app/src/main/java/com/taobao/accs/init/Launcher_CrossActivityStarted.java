package com.taobao.accs.init;

import android.app.Application;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import java.io.Serializable;
import java.util.HashMap;
import p601s5.AbstractC21428a;

/* loaded from: classes5.dex */
public class Launcher_CrossActivityStarted implements Serializable {
    public void init(Application application, HashMap<String, Object> map) {
        try {
            if (ALog.isPrintLog(ALog.Level.I)) {
                ALog.m46596i("Launcher_CrossActivityStarted", "onStarted", new Object[0]);
            }
            AbstractC21428a.m68795e();
            if (!TextUtils.isEmpty(Launcher_InitAccs.mAppkey) && Launcher_InitAccs.mContext != null) {
                if (Launcher_InitAccs.mIsInited) {
                    ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.init.Launcher_CrossActivityStarted.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ACCSManager.bindApp(Launcher_InitAccs.mContext, Launcher_InitAccs.mAppkey, Launcher_InitAccs.mTtid, Launcher_InitAccs.mAppReceiver);
                        }
                    });
                    return;
                }
                return;
            }
            ALog.m46595e("Launcher_CrossActivityStarted", "params null!!!", "appkey", Launcher_InitAccs.mAppkey, "context", Launcher_InitAccs.mContext);
        } catch (Throwable th2) {
            ALog.m46594e("Launcher_CrossActivityStarted", "onStarted", th2, new Object[0]);
            th2.printStackTrace();
        }
    }
}
