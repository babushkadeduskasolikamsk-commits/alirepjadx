package com.p125uc.webview.export.internal.utility;

import android.content.Context;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.internal.setup.UCSetupException;
import com.taobao.accs.common.Constants;
import java.io.File;

/* renamed from: com.uc.webview.export.internal.utility.w */
/* loaded from: classes5.dex */
public final class C13271w {
    /* renamed from: a */
    public static String m47428a(String str) {
        File file = new File(str);
        return UCCyclone.getSourceHash(UCCyclone.getDecompressSourceHash(str, file.length(), file.lastModified(), false));
    }

    /* renamed from: a */
    public static boolean m47430a(String str, Context context) {
        File fileM47376a = C13264p.m47376a(context, Constants.KEY_FLAGS);
        String strM47428a = m47428a(str);
        Log.m47241d("VerifyUtils", "verifyQuick archiveFilePath:" + str + ", prefix:" + strM47428a);
        if (new File(fileM47376a, strM47428a + "_n").exists()) {
            if (new File(fileM47376a, strM47428a + "_y").exists()) {
                return false;
            }
            Log.m47241d("VerifyUtils", "快速校验 Quick Failed [" + str + "]");
            throw new UCSetupException(3005, String.format("[%s] verifyQuick failed", str));
        }
        if (!new File(fileM47376a, strM47428a + "_y").exists()) {
            return false;
        }
        Log.m47241d("VerifyUtils", "快速校验 Quick Success [" + str + "]");
        return true;
    }

    /* renamed from: a */
    public static void m47429a(String str, Context context, boolean z11) {
        File fileM47376a = C13264p.m47376a(context, Constants.KEY_FLAGS);
        String strM47428a = m47428a(str);
        Log.m47241d("VerifyUtils", "setVerifyQuick archiveFilePath:" + str + ", prefix:" + strM47428a + ", ok:" + z11);
        try {
            File file = new File(fileM47376a, strM47428a + "_y");
            File file2 = new File(fileM47376a, strM47428a + "_n");
            if (z11) {
                file.createNewFile();
                file2.delete();
            } else {
                file.delete();
                file2.createNewFile();
            }
        } catch (Exception unused) {
        }
    }
}
