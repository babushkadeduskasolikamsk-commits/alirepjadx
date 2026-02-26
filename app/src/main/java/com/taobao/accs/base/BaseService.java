package com.taobao.accs.base;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.taobao.accs.common.Constants;
import com.taobao.accs.internal.ServiceImpl;
import com.taobao.accs.update.ACCSClassLoader;
import com.taobao.accs.utl.ALog;

/* loaded from: classes5.dex */
public class BaseService extends Service {
    private static final String TAG = "BaseService";
    IBaseService mBaseService = null;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        ALog.m46593d(TAG, "onBind", "intent", intent);
        return this.mBaseService.onBind(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        IBaseService iBaseService;
        IBaseService iBaseService2;
        IBaseService iBaseService3;
        super.onCreate();
        try {
            try {
                iBaseService3 = (IBaseService) ACCSClassLoader.getInstance().getClassLoader(getApplicationContext()).loadClass(Constants.SERVICE_IMPL_NAME).getDeclaredConstructor(Service.class).newInstance(this);
                this.mBaseService = iBaseService3;
            } catch (Throwable th2) {
                try {
                    th2.printStackTrace();
                    if (iBaseService == null) {
                        int i11 = ServiceImpl.f38530a;
                        iBaseService2 = (IBaseService) ServiceImpl.class.getDeclaredConstructor(Service.class).newInstance(this);
                    }
                } finally {
                    if (this.mBaseService == null) {
                        try {
                            int i12 = ServiceImpl.f38530a;
                            this.mBaseService = (IBaseService) ServiceImpl.class.getDeclaredConstructor(Service.class).newInstance(this);
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
            if (iBaseService3 == null) {
                int i13 = ServiceImpl.f38530a;
                iBaseService2 = (IBaseService) ServiceImpl.class.getDeclaredConstructor(Service.class).newInstance(this);
                this.mBaseService = iBaseService2;
            }
        } catch (Throwable unused2) {
        }
        ALog.m46593d(TAG, "onCreate", new Object[0]);
        IBaseService iBaseService4 = this.mBaseService;
        if (iBaseService4 != null) {
            iBaseService4.onCreate();
        } else {
            ALog.m46595e(TAG, "onCreate cann't start ServiceImpl!", new Object[0]);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        IBaseService iBaseService = this.mBaseService;
        if (iBaseService != null) {
            iBaseService.onDestroy();
            this.mBaseService = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        IBaseService iBaseService = this.mBaseService;
        if (iBaseService != null) {
            return iBaseService.onStartCommand(intent, i11, i12);
        }
        ALog.m46595e(TAG, "onStartCommand mBaseService null", new Object[0]);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return this.mBaseService.onUnbind(intent);
    }
}
