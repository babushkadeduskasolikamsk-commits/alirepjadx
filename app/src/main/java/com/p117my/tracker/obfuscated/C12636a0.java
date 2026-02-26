package com.p117my.tracker.obfuscated;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.my.tracker.obfuscated.a0 */
/* loaded from: classes.dex */
public final class C12636a0 {

    /* renamed from: a */
    private static final Integer f37876a = 1;

    /* renamed from: b */
    private static final AtomicBoolean f37877b = new AtomicBoolean();

    /* renamed from: a */
    public static boolean m45910a(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            if ("debug_phone".equals(Settings.Secure.getString(contentResolver, "bluetooth_name"))) {
                return true;
            }
        } catch (Throwable unused) {
            C12728v0.m46443b("LoggingHandler: case 0 failure");
        }
        try {
            if ("debug_phone".equals(Settings.System.getString(contentResolver, "bluetooth_name"))) {
                return true;
            }
        } catch (Throwable unused2) {
            C12728v0.m46443b("LoggingHandler: case 1 failure");
        }
        try {
            return "debug_phone".equals(Settings.Global.getString(contentResolver, "device_name"));
        } catch (Throwable unused3) {
            C12728v0.m46443b("LoggingHandler: case 2 failure");
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m45911b(Context context) {
        if (String.valueOf(f37876a).equals(C12720t0.m46426a(String.format("%s_mytracker_debug", context.getPackageName())))) {
            C12728v0.m46439a("LoggingHandler: debug data in SystemProperties has been found");
            return true;
        }
        C12728v0.m46439a("LoggingHandler: no debug data in SystemProperties");
        return false;
    }

    /* renamed from: c */
    public static void m45912c(final Context context) {
        if (!f37877b.compareAndSet(false, true)) {
            C12728v0.m46439a("LoggingHandler: instance has already been initialized");
        } else if (C12728v0.m46442a()) {
            C12728v0.m46439a("LoggingHandler: tracing has already been enabled");
        } else {
            C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.c1
                @Override // java.lang.Runnable
                public final void run() {
                    C12636a0.m45913d(context);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static /* synthetic */ void m45913d(Context context) {
        String str;
        if (m45910a(context)) {
            C12728v0.m46441a(true);
            str = "LoggingHandler: debug mode is enabled by device name";
        } else {
            if (f37876a.equals((Integer) C12720t0.m46425a(context, "com.my.tracker.debugMode", Integer.class))) {
                C12728v0.m46441a(true);
                str = "LoggingHandler: debug mode is enabled by manifest metadata";
            } else {
                if (!m45911b(context)) {
                    return;
                }
                C12728v0.m46441a(true);
                str = "LoggingHandler: debug mode is enabled by system properties";
            }
        }
        C12728v0.m46439a(str);
    }
}
