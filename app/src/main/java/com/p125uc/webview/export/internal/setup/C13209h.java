package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import com.p125uc.webview.export.cyclone.ErrorCode;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.cyclone.UCElapseTime;
import com.p125uc.webview.export.cyclone.UCLogger;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.utility.C13260l;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.C13271w;
import com.p125uc.webview.export.internal.utility.Log;
import com.taobao.accs.common.Constants;
import java.io.File;
import java.io.IOException;
import java.util.Locale;

/* renamed from: com.uc.webview.export.internal.setup.h */
/* loaded from: classes5.dex */
public final class C13209h {

    /* renamed from: a */
    private static final int f39322a = -1;

    /* renamed from: a */
    private static String m47103a(int i11) {
        return i11 != 2 ? i11 != 3 ? i11 != 4 ? "SHA1(default)" : "SHA256" : "SHA1" : "MD5";
    }

    /* renamed from: b */
    public static void m47107b(Context context, String str, String[][] strArr, Integer num) throws IOException, UCSetupException {
        if (context == null || C13264p.m47395a(str) || strArr == null || strArr.length <= 0 || num == null) {
            return;
        }
        m47105a(context, str, strArr, num, ((num.intValue() & UCCore.VERIFY_POLICY_QUICK) != 0) || ((num.intValue() & UCCore.VERIFY_POLICY_PAK_QUICK) != 0), false);
    }

    /* renamed from: a */
    public static UCElapseTime m47102a(Context context, Integer num, String str) {
        UCElapseTime uCElapseTime = new UCElapseTime();
        if ((num.intValue() & UCCore.VERIFY_POLICY_QUICK) != 0 && C13271w.m47430a(str, context)) {
            return uCElapseTime;
        }
        if (C13260l.m47332a(str, context, context, new C13260l.b("cd_cvsv"), null)) {
            Log.m47241d("FileVerifier", "组件校验 Dex Success [" + str + "]");
            C13271w.m47429a(str, context, true);
            return uCElapseTime;
        }
        Log.m47241d("FileVerifier", "组件校验 Dex Failed [" + str + "]");
        C13271w.m47429a(str, context, false);
        throw new UCSetupException(3005, String.format("[%s] verify failed", str));
    }

    /* renamed from: a */
    public static void m47104a(Context context, String str, String[][] strArr, Integer num) throws IOException, UCSetupException {
        if (context == null || C13264p.m47395a(str) || strArr == null || strArr.length <= 0 || num == null) {
            return;
        }
        C13233b.m47169a(37);
        boolean z11 = ((num.intValue() & UCCore.VERIFY_POLICY_QUICK) != 0) || ((num.intValue() & 268435456) != 0);
        boolean z12 = z11 && !SDKFactory.m46921a(context).exists();
        UCLogger.print(f39322a, "ignoreQuickFlagFile : " + z12, new Throwable[0]);
        m47105a(context, str, strArr, num, z11, z12);
        C13233b.m47169a(Constants.SDK_VERSION_CODE);
    }

    /* renamed from: a */
    private static void m47105a(Context context, String str, String[][] strArr, Integer num, boolean z11, boolean z12) throws IOException, UCSetupException {
        char c11;
        long jCurrentTimeMillis;
        String strHashFileContents;
        char c12 = 0;
        int i11 = 2;
        int i12 = strArr[0].length > 3 ? 3 : 2;
        if ((num.intValue() & UCCore.VERIFY_POLICY_WITH_MD5) != 0) {
            i12 = 2;
        } else if ((num.intValue() & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 && strArr[0].length > 4) {
            i12 = 4;
        }
        int length = strArr.length;
        int i13 = 0;
        while (i13 < length) {
            String[] strArr2 = strArr[i13];
            String str2 = strArr2[c12];
            String str3 = strArr2[i12];
            File file = new File(str, str2);
            try {
                if (!z11 || z12) {
                    c11 = 0;
                } else {
                    c11 = 0;
                    if (C13271w.m47430a(file.getAbsolutePath(), context)) {
                        continue;
                    }
                    int i14 = f39322a;
                    Locale locale = Locale.CHINA;
                    Object[] objArr = new Object[1];
                    objArr[c11] = file;
                    UCLogger.print(i14, String.format(locale, "Check file hash ok [%s].", objArr), new Throwable[0]);
                    i13++;
                    c12 = 0;
                    i11 = 2;
                }
                if (!C13264p.m47395a(str3) && !str3.equals(strHashFileContents)) {
                    String str4 = i12 == i11 ? "md5" : "sha";
                    Object[] objArr2 = new Object[4];
                    objArr2[c11] = file;
                    objArr2[1] = str4;
                    objArr2[i11] = strHashFileContents;
                    objArr2[3] = str3;
                    throw new UCSetupException(ErrorCode.SO_FILE_HASH_MISMATCH, String.format("file [%s] with [%s] [%s] mismatch to predefined [%s].", objArr2));
                }
                if (z11) {
                    C13271w.m47429a(file.getAbsolutePath(), context, true);
                }
                Log.m47241d("FileVerifier", "组件校验(" + m47103a(i12) + ") Pass:true [" + file.getAbsolutePath() + "] time[" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
                int i142 = f39322a;
                Locale locale2 = Locale.CHINA;
                Object[] objArr3 = new Object[1];
                objArr3[c11] = file;
                UCLogger.print(i142, String.format(locale2, "Check file hash ok [%s].", objArr3), new Throwable[0]);
                i13++;
                c12 = 0;
                i11 = 2;
            } catch (Throwable th2) {
                if (z11) {
                    C13271w.m47429a(file.getAbsolutePath(), context, false);
                }
                Log.m47241d("FileVerifier", "组件校验(" + m47103a(i12) + ") Pass:false [" + file.getAbsolutePath() + "] time[" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
                throw th2;
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            if (i12 == i11) {
                strHashFileContents = UCCyclone.hashFileContents(file, UCCyclone.MessageDigestType.MD5);
            } else if (i12 == 4) {
                strHashFileContents = UCCyclone.hashFileContents(file, UCCyclone.MessageDigestType.SHA256);
            } else {
                strHashFileContents = UCCyclone.hashFileContents(file, UCCyclone.MessageDigestType.SHA1);
            }
        }
    }

    /* renamed from: a */
    public static boolean m47106a(Context context) {
        return SDKFactory.m46921a(context).exists();
    }
}
