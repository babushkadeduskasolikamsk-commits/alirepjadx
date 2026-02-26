package com.taobao.p123uc.service;

import android.content.Intent;
import android.os.IBinder;
import com.p125uc.sandboxExport.SandboxedProcessService;

/* loaded from: classes5.dex */
public class SandboxedProcessService0 extends SandboxedProcessService {
    private static final String TAG = "sandbox";

    @Override // com.p125uc.sandboxExport.SandboxedProcessService, android.app.Service
    public IBinder onBind(Intent intent) {
        intent.toString();
        return super.onBind(intent);
    }

    @Override // com.p125uc.sandboxExport.SandboxedProcessService, android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // com.p125uc.sandboxExport.SandboxedProcessService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }
}
