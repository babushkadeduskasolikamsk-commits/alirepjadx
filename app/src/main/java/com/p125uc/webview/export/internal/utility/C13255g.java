package com.p125uc.webview.export.internal.utility;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import java.lang.reflect.Method;

/* renamed from: com.uc.webview.export.internal.utility.g */
/* loaded from: classes5.dex */
public final class C13255g extends BroadcastReceiver {

    /* renamed from: c */
    private static String f39479c = "ScreenObserver";

    /* renamed from: d */
    private static Method f39480d;

    /* renamed from: a */
    public Context f39481a;

    /* renamed from: b */
    public a f39482b;

    /* renamed from: com.uc.webview.export.internal.utility.g$a */
    public interface a {
        /* renamed from: a */
        void mo47160a();

        /* renamed from: b */
        void mo47161b();

        /* renamed from: c */
        void mo47162c();
    }

    public C13255g(Context context) {
        this.f39481a = context.getApplicationContext();
        try {
            f39480d = PowerManager.class.getMethod("isScreenOn", null);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static boolean m47298a(PowerManager powerManager) {
        try {
            return ((Boolean) f39480d.invoke(powerManager, null)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
            this.f39482b.mo47160a();
        } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
            this.f39482b.mo47161b();
        } else if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
            this.f39482b.mo47162c();
        }
    }

    /* renamed from: a */
    public static final boolean m47297a(Context context) {
        return ((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
    }
}
