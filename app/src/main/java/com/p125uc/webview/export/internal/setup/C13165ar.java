package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.CDParamKeys;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.utility.C13258j;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.ar */
/* loaded from: classes5.dex */
public class C13165ar extends C13182bh {

    /* renamed from: b */
    private static String f39208b = "ar";

    /* renamed from: c */
    private static long f39209c = 1;

    /* renamed from: d */
    private static long f39210d = 2;

    /* renamed from: e */
    private static long f39211e = 4;

    /* renamed from: f */
    private static long f39212f = 8;

    /* renamed from: g */
    private static long f39213g = 16;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p125uc.webview.export.internal.setup.C13182bh, com.p125uc.webview.export.internal.setup.UCAsyncTask, java.lang.Runnable
    public void run() {
        String str;
        StringBuilder sb2;
        long j11 = f39210d;
        try {
            IWaStat.WaStat.stat(IWaStat.SHARE_CORE_SEARCH_CORE_FILE_TASK_RUN);
            if ("0".equals((String) UCCore.getGlobalOption(UCCore.PROCESS_PRIVATE_DATA_DIR_SUFFIX_OPTION))) {
                ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) onEvent("success", (ValueCallback) new C13169av(this))).onEvent(UCCore.EVENT_EXCEPTION, (ValueCallback) new C13168au(this))).onEvent(UCCore.LEGACY_EVENT_SETUP, (ValueCallback) new C13167at(this))).onEvent(UCCore.LEGACY_EVENT_SWITCH, (ValueCallback) new C13166as(this));
                String strM47328e = C13258j.m47328e(getContext().getApplicationContext());
                Log.m47241d(f39208b, ".run sdCoreDecFilePath: " + strM47328e);
                if (C13264p.m47395a(strM47328e)) {
                    long j12 = f39212f;
                    IWaStat.WaStat.stat(IWaStat.SHARE_CORE_SEARCH_CORE_FILE_EXCEPTION);
                    throw new UCSetupException(3036, f39208b + " not found uc core");
                }
                j11 = f39211e;
                Integer numValueOf = (Integer) this.mOptions.get(UCCore.OPTION_VERIFY_POLICY);
                String param = UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_VERIFY_POLICY);
                if (CDParamKeys.CD_VALUE_VERIFY_ALL_HASH_ASYNC.equals(param)) {
                    numValueOf = Integer.valueOf(numValueOf.intValue() | UCCore.VERIFY_POLICY_ALL_FULL_HASH);
                } else if (CDParamKeys.CD_VALUE_VERIFY_ALL_HASH_SYNC.equals(param)) {
                    numValueOf = Integer.valueOf((numValueOf.intValue() | UCCore.VERIFY_POLICY_ALL_FULL_HASH) & Integer.MAX_VALUE);
                }
                IWaStat.WaStat.stat(IWaStat.SHARE_CORE_SEARCH_CORE_FILE_SDCARD);
                AbstractC13213l abstractC13213l = (AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) new C13174b().setParent(this)).setCallbacks(this.mCallbacks)).setOptions(this.mOptions)).setup(UCCore.OPTION_VERIFY_POLICY, (Object) numValueOf)).setup(UCCore.OPTION_DEX_FILE_PATH, (Object) null)).setup(UCCore.OPTION_SO_FILE_PATH, (Object) null)).setup(UCCore.OPTION_RES_FILE_PATH, (Object) null)).setup(UCCore.OPTION_UCM_CFG_FILE, (Object) null)).setup(UCCore.OPTION_UCM_KRL_DIR, (Object) null)).setup(UCCore.OPTION_UCM_ZIP_FILE, (Object) strM47328e)).setup(UCCore.OPTION_SHARE_CORE_SETUP_TASK_FLAG, (Object) Boolean.TRUE)).setup(UCCore.OPTION_ENABLE_LOAD_CLASS, (Object) Boolean.FALSE);
                this.mCallbacks = null;
                resetCrashFlag();
                abstractC13213l.start();
                str = f39208b;
                sb2 = new StringBuilder(".run stat: ");
            } else {
                j11 = f39213g;
                str = f39208b;
                sb2 = new StringBuilder(".run stat: ");
            }
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
                str = f39208b;
                sb2 = new StringBuilder(".run stat: ");
            } catch (Throwable th3) {
                Log.m47241d(f39208b, ".run stat: " + j11);
                throw th3;
            }
        }
        sb2.append(j11);
        Log.m47241d(str, sb2.toString());
    }
}
