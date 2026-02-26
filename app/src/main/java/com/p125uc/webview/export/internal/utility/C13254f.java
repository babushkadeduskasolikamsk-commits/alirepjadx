package com.p125uc.webview.export.internal.utility;

import java.io.File;
import java.io.IOException;

/* renamed from: com.uc.webview.export.internal.utility.f */
/* loaded from: classes5.dex */
public final class C13254f {
    /* renamed from: a */
    public static boolean m47293a(File file) {
        if (file != null) {
            try {
                if (!file.exists() || m47295c(file)) {
                    return true;
                }
                return file.setReadable(true, false);
            } catch (Exception e11) {
                Log.m47244e("FileUtils", "setReadable failed", e11);
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m47294b(File file) {
        if (file != null) {
            try {
                if (!file.exists() || m47295c(file)) {
                    return true;
                }
                return file.setExecutable(true, false);
            } catch (Exception e11) {
                Log.m47244e("FileUtils", "setExecutable", e11);
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    private static boolean m47295c(File file) throws IOException {
        try {
            String canonicalPath = file.getCanonicalPath();
            if (canonicalPath.contains("/data/app/")) {
                return true;
            }
            return canonicalPath.contains("/system/");
        } catch (IOException e11) {
            Log.m47244e("FileUtils", "isSystemFile failed", e11);
            return false;
        }
    }

    /* renamed from: d */
    private static void m47296d(File file) {
        try {
            boolean zExists = file.exists();
            if (zExists) {
                file.delete();
            }
            StringBuilder sb2 = new StringBuilder("delete ");
            sb2.append(file.getAbsolutePath());
            sb2.append(zExists ? ", exists" : ", not exists");
            Log.m47241d("FileUtils", sb2.toString());
        } catch (Throwable th2) {
            Log.m47248w("FileUtils", "delete " + file.getAbsolutePath() + ", failed", th2);
        }
    }

    /* renamed from: a */
    public static final void m47291a(String str) {
        m47296d(new File(str));
    }

    /* renamed from: a */
    public static final void m47292a(String str, String str2) {
        m47296d(new File(str, str2));
    }
}
