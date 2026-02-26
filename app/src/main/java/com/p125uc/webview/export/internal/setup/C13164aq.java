package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.CDParamKeys;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.utility.C13258j;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.aq */
/* loaded from: classes5.dex */
public class C13164aq extends C13182bh {

    /* renamed from: b */
    private static String f39201b = "aq";

    /* renamed from: c */
    private static long f39202c = 1;

    /* renamed from: d */
    private static long f39203d = 2;

    /* renamed from: e */
    private static long f39204e = 4;

    /* renamed from: f */
    private static long f39205f = 8;

    /* renamed from: g */
    private static long f39206g = 16;

    /* renamed from: h */
    private static long f39207h = 32;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p125uc.webview.export.internal.setup.C13182bh, com.p125uc.webview.export.internal.setup.UCAsyncTask, java.lang.Runnable
    public void run() {
        String str;
        StringBuilder sb2;
        long j11 = f39203d;
        try {
            IWaStat.WaStat.stat(IWaStat.SHARE_CORE_SDCARD_SETUP_TASK_RUN);
            if (C13264p.m47391a(UCSetupTask.getTotalLoadedUCM())) {
                String strM47327d = (String) getOption(UCCore.OPTION_LOCAL_DIR);
                if (C13264p.m47395a(strM47327d)) {
                    strM47327d = C13258j.m47327d(getContext().getApplicationContext());
                }
                Log.m47241d(f39201b, ".run locationDecDir: " + strM47327d);
                if (C13264p.m47395a(strM47327d)) {
                    ValueCallback<CALLBACK_TYPE> callback = getCallback(UCCore.EVENT_DELAY_SEARCH_CORE_FILE);
                    Log.m47241d(f39201b, ".run delaySeareCoreFileCB: " + callback);
                    if (callback != 0) {
                        long j12 = f39207h;
                        IWaStat.WaStat.stat(IWaStat.SHARE_CORE_SDCARD_SETUP_DELAY_SEARCH_CORE_FILE);
                        callback.onReceiveValue(this);
                        throw new UCSetupException(3035, f39201b + " delay search sdcard core file.");
                    }
                    String strM47328e = (String) getOption(UCCore.OPTION_DEC_FILE);
                    if (C13264p.m47395a(strM47328e)) {
                        strM47328e = C13258j.m47328e(getContext().getApplicationContext());
                    }
                    Log.m47241d(f39201b, ".run sdCoreDecFilePath: " + strM47328e);
                    if (C13264p.m47395a(strM47328e)) {
                        long j13 = f39206g;
                        IWaStat.WaStat.stat(IWaStat.SHARE_CORE_SDCARD_SETUP_TASK_EXCEPTION);
                        throw new UCSetupException(3022, f39201b + " not found uc core");
                    }
                    j11 = f39205f;
                    Integer numValueOf = (Integer) this.mOptions.get(UCCore.OPTION_VERIFY_POLICY);
                    String param = UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_VERIFY_POLICY);
                    if (CDParamKeys.CD_VALUE_VERIFY_ALL_HASH_ASYNC.equals(param)) {
                        numValueOf = Integer.valueOf(numValueOf.intValue() | UCCore.VERIFY_POLICY_ALL_FULL_HASH);
                    } else if (CDParamKeys.CD_VALUE_VERIFY_ALL_HASH_SYNC.equals(param)) {
                        numValueOf = Integer.valueOf((numValueOf.intValue() | UCCore.VERIFY_POLICY_ALL_FULL_HASH) & Integer.MAX_VALUE);
                    }
                    IWaStat.WaStat.stat(IWaStat.SHARE_CORE_SDCARD_SETUP_TASK_SDCARD);
                    AbstractC13213l abstractC13213l = (AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) new C13174b().setParent(this)).setCallbacks(this.mCallbacks)).setOptions(this.mOptions)).setup(UCCore.OPTION_VERIFY_POLICY, (Object) numValueOf)).setup(UCCore.OPTION_DEX_FILE_PATH, (Object) null)).setup(UCCore.OPTION_SO_FILE_PATH, (Object) null)).setup(UCCore.OPTION_RES_FILE_PATH, (Object) null)).setup(UCCore.OPTION_UCM_CFG_FILE, (Object) null)).setup(UCCore.OPTION_UCM_KRL_DIR, (Object) null)).setup(UCCore.OPTION_UCM_ZIP_FILE, (Object) strM47328e);
                    this.mCallbacks = null;
                    resetCrashFlag();
                    abstractC13213l.start();
                } else {
                    j11 = f39204e;
                    IWaStat.WaStat.stat(IWaStat.SHARE_CORE_SDCARD_SETUP_TASK_LOCATION_DEC);
                    ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) setup(UCCore.OPTION_DEX_FILE_PATH, (Object) null)).setup(UCCore.OPTION_SO_FILE_PATH, (Object) null)).setup(UCCore.OPTION_RES_FILE_PATH, (Object) null)).setup(UCCore.OPTION_UCM_LIB_DIR, (Object) null)).setup(UCCore.OPTION_UCM_CFG_FILE, (Object) null)).setup(UCCore.OPTION_UCM_KRL_DIR, (Object) strM47327d);
                    super.run();
                }
                str = f39201b;
                sb2 = new StringBuilder(".run stat: ");
            } else {
                IWaStat.WaStat.stat(IWaStat.SHARE_CORE_SDCARD_SETUP_TASK_HAD_INIT);
                str = f39201b;
                sb2 = new StringBuilder(".run stat: ");
            }
            sb2.append(j11);
            Log.m47241d(str, sb2.toString());
        } catch (Throwable th2) {
            Log.m47241d(f39201b, ".run stat: " + j11);
            throw th2;
        }
    }
}
