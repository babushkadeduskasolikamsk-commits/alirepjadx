package com.alibaba.aliexpress.painter.util;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.alibaba.aliexpress.painter.util.a */
/* loaded from: classes.dex */
public abstract class AbstractC4096a {

    /* renamed from: a */
    public static AtomicBoolean f13970a = new AtomicBoolean(false);

    /* renamed from: b */
    public static int f13971b = -1;

    /* renamed from: a */
    public static int m17281a(Context context, float f11) {
        try {
            f11 *= context.getResources().getDisplayMetrics().density;
        } catch (Exception unused) {
        }
        return (int) (f11 + 0.5f);
    }

    /* renamed from: b */
    public static boolean m17282b() {
        return f13970a.get();
    }

    /* renamed from: c */
    public static boolean m17283c(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.getType() == 1;
    }

    /* renamed from: d */
    public static void m17284d(String str, Context context) {
        try {
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(Uri.fromFile(new File(str)));
            context.sendBroadcast(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e */
    public static void m17285e(Context context) {
        f13970a.set((context.getApplicationInfo() == null || (context.getApplicationInfo().flags & 2) == 0) ? false : true);
    }
}
