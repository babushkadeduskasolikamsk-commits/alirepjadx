package com.p125uc.webview.export.utility;

import android.util.Pair;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.p125uc.webview.export.annotations.Api;
import com.p125uc.webview.export.cyclone.UCHashMap;
import com.p125uc.webview.export.cyclone.UCLogger;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.setup.C13194bt;
import com.p125uc.webview.export.internal.setup.UCSetupException;
import com.p125uc.webview.export.internal.setup.UCSetupTask;
import com.p125uc.webview.export.internal.utility.Log;
import java.util.Map;

@Api
/* loaded from: classes5.dex */
public abstract class SetupTask extends UCSetupTask<SetupTask, SetupTask> {
    public static C13194bt sFirstUCM;

    /* renamed from: a */
    private final String f39584a = "SetupTask";

    public void callStatException(String str, UCSetupException uCSetupException) {
        String name;
        String strSubstring = "";
        try {
            try {
                name = uCSetupException.getRootCause().getClass().getName();
                try {
                    String message = uCSetupException.getRootCause().getMessage();
                    int length = 256;
                    if (256 > message.length()) {
                        length = message.length();
                    }
                    strSubstring = message.substring(0, length);
                } catch (Exception unused) {
                }
            } catch (Throwable unused2) {
                return;
            }
        } catch (Exception unused3) {
            name = "";
        }
        callbackStat(new Pair<>(str, new UCHashMap().set("cnt", "1").set("err", String.valueOf(uCSetupException.errCode())).set("cls", name).set("msg", strSubstring)));
    }

    public void callbackFinishStat(String str) {
        UCLogger uCLoggerCreate = UCLogger.create("i", "SetupTask");
        if (uCLoggerCreate != null) {
            uCLoggerCreate.print("finish: core=" + str, new Throwable[0]);
        }
    }

    public String getFirstUCMFileHashs() {
        StringBuilder sb2 = new StringBuilder();
        try {
            C13194bt c13194bt = sFirstUCM;
            if (c13194bt != null) {
                for (Map.Entry<String, String> entry : c13194bt.getFileHashs().entrySet()) {
                    sb2.append(entry.getKey());
                    sb2.append("=");
                    sb2.append(entry.getValue());
                    sb2.append(FixedSizeBlockingDeque.SEPERATOR_1);
                }
            } else {
                sb2.append("first_ucm=null;");
            }
        } catch (Throwable th2) {
            Log.m47242d("SetupTask", "getFirstUCMFileHashs error", th2);
        }
        return sb2.toString();
    }

    @Override // com.p125uc.webview.export.internal.setup.UCAsyncTask
    public int getPercent() {
        return super.getPercent();
    }

    @Override // com.p125uc.webview.export.internal.setup.UCAsyncTask
    public void setException(UCSetupException uCSetupException) {
        setException(uCSetupException, true);
    }

    public void startSync() {
        start();
        try {
            Thread.sleep(200L);
        } catch (Throwable unused) {
        }
        SDKFactory.m46948h();
    }

    @Override // com.p125uc.webview.export.internal.setup.BaseSetupTask
    public SetupTask setAsDefault() {
        SDKFactory.f38996t = this;
        SDKFactory.f38987k = true;
        return this;
    }

    public void setException(UCSetupException uCSetupException, boolean z11) {
        super.setException(uCSetupException);
        callStatException(IWaStat.SETUP_TOTAL_EXCEPTION, uCSetupException);
        callbackFinishStat("0");
        if (z11) {
            SDKFactory.m46925a(uCSetupException.toRunnable());
        }
    }
}
