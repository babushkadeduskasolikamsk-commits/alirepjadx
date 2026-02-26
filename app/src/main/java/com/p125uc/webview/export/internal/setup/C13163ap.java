package com.p125uc.webview.export.internal.setup;

import android.util.Pair;
import com.p125uc.webview.export.CDParamKeys;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.ap */
/* loaded from: classes5.dex */
public class C13163ap extends C13182bh {

    /* renamed from: b */
    private static String f39195b = "ap";

    /* renamed from: c */
    private static long f39196c = 1;

    /* renamed from: d */
    private static long f39197d = 2;

    /* renamed from: e */
    private static long f39198e = 4;

    /* renamed from: f */
    private static long f39199f = 8;

    /* renamed from: g */
    private static long f39200g = 4 << 1;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p125uc.webview.export.internal.setup.C13182bh, com.p125uc.webview.export.internal.setup.UCAsyncTask, java.lang.Runnable
    public void run() {
        long j11;
        Log.m47241d(f39195b, "==run.");
        long j12 = f39197d;
        callbackStat(new Pair<>(IWaStat.SHARE_CORE_FAULTTOLERANCE_SETUP_TASK_RUN, null));
        try {
            if (!C13264p.m47395a(UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_BAK_KRL_DIR))) {
                j11 = f39198e;
                Log.m47241d(f39195b, ".run bak krl dir: " + UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_BAK_KRL_DIR));
                callbackStat(new Pair<>(IWaStat.SHARE_CORE_FAULTTOLERANCE_SETUP_TASK_KRL, null));
                ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) setup(UCCore.OPTION_DEX_FILE_PATH, (Object) null)).setup(UCCore.OPTION_SO_FILE_PATH, (Object) null)).setup(UCCore.OPTION_RES_FILE_PATH, (Object) null)).setup(UCCore.OPTION_UCM_LIB_DIR, (Object) null)).setup(UCCore.OPTION_UCM_KRL_DIR, (Object) UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_BAK_KRL_DIR))).setup(UCCore.OPTION_UCM_CFG_FILE, (Object) null);
                super.run();
            } else {
                if (C13264p.m47395a(UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_BAK_ZIP_FPATH))) {
                    long j13 = f39200g;
                    callbackStat(new Pair<>(IWaStat.SHARE_CORE_FAULTTOLERANCE_SETUP_TASK_EXCEPTION, null));
                    throw new UCSetupException(3033, String.format(f39195b + " not config (%s or %s)", CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_BAK_KRL_DIR, CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_BAK_ZIP_FPATH));
                }
                j11 = f39199f;
                Log.m47241d(f39195b, ".run bak core file: " + UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_BAK_ZIP_FPATH));
                callbackStat(new Pair<>(IWaStat.SHARE_CORE_FAULTTOLERANCE_SETUP_TASK_ZIP, null));
                AbstractC13213l abstractC13213l = (AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) new C13174b().setParent(this)).setCallbacks(this.mCallbacks)).setOptions(this.mOptions)).setup(UCCore.OPTION_DEX_FILE_PATH, (Object) null)).setup(UCCore.OPTION_SO_FILE_PATH, (Object) null)).setup(UCCore.OPTION_RES_FILE_PATH, (Object) null)).setup(UCCore.OPTION_UCM_CFG_FILE, (Object) null)).setup(UCCore.OPTION_UCM_KRL_DIR, (Object) null)).setup(UCCore.OPTION_UCM_ZIP_FILE, (Object) UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_BAK_ZIP_FPATH));
                this.mCallbacks = null;
                resetCrashFlag();
                abstractC13213l.start();
            }
            Log.m47241d(f39195b, ".run stat: " + j11);
        } catch (Throwable th2) {
            Log.m47241d(f39195b, ".run stat: " + j12);
            throw th2;
        }
    }
}
