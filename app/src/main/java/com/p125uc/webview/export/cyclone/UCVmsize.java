package com.p125uc.webview.export.cyclone;

import android.content.Context;

/* loaded from: classes5.dex */
public class UCVmsize implements Runnable {
    private static final String TAG = "UCVmsize";
    private Context mCtx;

    public UCVmsize(Context context) {
        this.mCtx = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.p125uc.webview.export.cyclone.service.UCVmsize uCVmsize = (com.p125uc.webview.export.cyclone.service.UCVmsize) UCService.initImpl(com.p125uc.webview.export.cyclone.service.UCVmsize.class);
        if (uCVmsize != null) {
            try {
                long jSaveChromiumReservedSpace = uCVmsize.saveChromiumReservedSpace(this.mCtx);
                UCLogger uCLoggerCreate = UCLogger.create("i", TAG);
                if (uCLoggerCreate != null) {
                    uCLoggerCreate.print("saveChromiumReservedSpace ok with bytes:" + jSaveChromiumReservedSpace, new Throwable[0]);
                }
            } catch (Exception e11) {
                UCLogger uCLoggerCreate2 = UCLogger.create("w", TAG);
                if (uCLoggerCreate2 != null) {
                    uCLoggerCreate2.print("saveChromiumReservedSpace error", e11);
                }
            }
        }
    }
}
