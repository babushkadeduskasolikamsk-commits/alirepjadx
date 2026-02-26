package com.p125uc.webview.export.business.setup;

import android.os.Bundle;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.CDParamKeys;
import com.p125uc.webview.export.business.C13082a;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.setup.AbstractC13213l;
import com.p125uc.webview.export.internal.setup.C13174b;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;
import com.p125uc.webview.export.utility.SetupTask;
import java.io.File;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

/* renamed from: com.uc.webview.export.business.setup.p */
/* loaded from: classes5.dex */
public class C13098p extends SetupTask {

    /* renamed from: a */
    private static final String f38942a = "p";

    /* renamed from: c */
    private static String f38943c = "_odex_ready";

    /* renamed from: b */
    private C13082a f38944b = new C13082a();

    /* renamed from: b */
    public static boolean m46908b(String str, String str2) {
        try {
            File file = new File(UCCore.getExtractDirPath(str, str2));
            if (file.exists()) {
                return C13264p.m47383a(file, f38943c, false) != null;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p125uc.webview.export.internal.setup.UCAsyncTask, java.lang.Runnable
    public void run() {
        long j11;
        try {
            try {
                this.f38944b.m46862a(C13082a.c.f38886a);
                if (C13264p.m47424h() && C13264p.m47395a((String) UCCore.getGlobalOption(UCCore.PROCESS_PRIVATE_DATA_DIR_SUFFIX_OPTION))) {
                    UCCore.setGlobalOption(UCCore.PROCESS_PRIVATE_DATA_DIR_SUFFIX_OPTION, "1");
                    SDKFactory.m46935c(getContext());
                }
                String str = (String) UCCore.getGlobalOption(UCCore.PROCESS_PRIVATE_DATA_DIR_SUFFIX_OPTION);
                if (str == null || "0".equals(str) || (C13264p.m47424h() && "1".equals(str))) {
                    String str2 = (String) getOption(UCCore.OPTION_UCM_ZIP_FILE);
                    String str3 = (String) getOption(UCCore.OPTION_DECOMPRESS_ROOT_DIR);
                    String str4 = f38942a;
                    Log.m47241d(str4, ".run decFilePath: " + str2 + " decRootDirPath: " + str3);
                    if (C13264p.m47395a(str2) || C13264p.m47395a(str3)) {
                        this.f38944b.m46862a(C13082a.c.f38890e);
                        Log.m47241d(str4, ".run stat: " + this.f38944b.f38852a);
                        j11 = this.f38944b.f38852a;
                    } else if (m46908b(str3, str2)) {
                        Log.m47241d(str4, "readyDecompressAndODex");
                        this.f38944b.m46862a(C13082a.c.f38891f);
                        Log.m47241d(str4, ".run stat: " + this.f38944b.f38852a);
                        j11 = this.f38944b.f38852a;
                    } else {
                        AbstractC13213l abstractC13213l = (AbstractC13213l) new C13174b().setParent(this);
                        AbstractMap abstractMap = this.mCallbacks;
                        if (abstractMap != null) {
                            for (Map.Entry entry : abstractMap.entrySet()) {
                                abstractC13213l.onEvent((String) entry.getKey(), (ValueCallback) new C13099q(this, entry));
                            }
                        }
                        ((AbstractC13213l) ((AbstractC13213l) abstractC13213l.onEvent(UCCore.EVENT_EXCEPTION, (ValueCallback) new C13102t(this))).onEvent(UCCore.EVENT_DIE, (ValueCallback) new C13101s(this))).onEvent(UCCore.LEGACY_EVENT_SETUP, (ValueCallback) new C13100r(this, str3, str2));
                        this.f38944b.m46862a(C13082a.c.f38887b);
                        Integer numValueOf = (Integer) getOption(UCCore.OPTION_VERIFY_POLICY);
                        String param = UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_VERIFY_POLICY);
                        if (CDParamKeys.CD_VALUE_VERIFY_ALL_HASH_ASYNC.equals(param)) {
                            numValueOf = Integer.valueOf(numValueOf.intValue() | UCCore.VERIFY_POLICY_ALL_FULL_HASH);
                        } else if (CDParamKeys.CD_VALUE_VERIFY_ALL_HASH_SYNC.equals(param)) {
                            numValueOf = Integer.valueOf((numValueOf.intValue() | UCCore.VERIFY_POLICY_ALL_FULL_HASH) & Integer.MAX_VALUE);
                        }
                        ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) abstractC13213l.setOptions(this.mOptions)).setup(UCCore.OPTION_VERIFY_POLICY, (Object) numValueOf)).setup(UCCore.OPTION_DEX_FILE_PATH, (Object) null)).setup(UCCore.OPTION_SO_FILE_PATH, (Object) null)).setup(UCCore.OPTION_RES_FILE_PATH, (Object) null)).setup(UCCore.OPTION_UCM_CFG_FILE, (Object) null)).setup(UCCore.OPTION_UCM_KRL_DIR, (Object) null)).setup(UCCore.OPTION_USE_SDK_SETUP, (Object) Boolean.valueOf(!C13264p.m47424h()))).setup(UCCore.OPTION_CHECK_MULTI_CORE, (Object) Boolean.TRUE)).setup(UCCore.OPTION_ENABLE_LOAD_CLASS, (Object) Boolean.FALSE);
                        this.mCallbacks = null;
                        abstractC13213l.start();
                        Log.m47241d(f38942a, ".run stat: " + this.f38944b.f38852a);
                        j11 = this.f38944b.f38852a;
                    }
                } else {
                    this.f38944b.m46862a(C13082a.c.f38889d);
                    Log.m47241d(f38942a, ".run stat: " + this.f38944b.f38852a);
                    j11 = this.f38944b.f38852a;
                }
            } catch (Throwable th2) {
                Log.m47241d(f38942a, ".run stat: " + this.f38944b.f38852a);
                IWaStat.WaStat.stat(IWaStat.BUSINESS_DECOMPRESS_AND_ODEX, Long.toString(this.f38944b.f38852a));
                throw th2;
            }
        } catch (Throwable unused) {
            this.f38944b.m46862a(C13082a.c.f38888c);
            Log.m47241d(f38942a, ".run stat: " + this.f38944b.f38852a);
            j11 = this.f38944b.f38852a;
        }
        IWaStat.WaStat.stat(IWaStat.BUSINESS_DECOMPRESS_AND_ODEX, Long.toString(j11));
    }

    /* renamed from: a */
    public static void m46907a(String str, String str2) throws IOException {
        try {
            String extractDirPath = UCCore.getExtractDirPath(str, str2);
            File file = new File(str2);
            new File(extractDirPath, UCCyclone.getDecompressSourceHash(str2, file.length(), file.lastModified(), false) + f38943c).createNewFile();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m46906a(C13098p c13098p, AbstractC13213l abstractC13213l) {
        ValueCallback valueCallback = (ValueCallback) c13098p.getOption(UCCore.OPTION_DECOMPRESS_AND_ODEX_CALLBACK);
        if (valueCallback != null) {
            String event = abstractC13213l.getEvent();
            Bundle bundle = new Bundle();
            bundle.putString("event", event);
            if (abstractC13213l.getException() != null) {
                bundle.putInt("errorCode", abstractC13213l.getException().errCode());
                bundle.putString("msg", abstractC13213l.getException().getMessage());
            }
            Log.m47241d(f38942a, "decompressAndODex bundle: " + bundle);
            valueCallback.onReceiveValue(bundle);
        }
    }
}
