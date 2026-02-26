package com.p125uc.sandboxExport.helper;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.UserHandle;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;

/* renamed from: com.uc.sandboxExport.helper.a */
/* loaded from: classes5.dex */
public final class C13071a {

    /* renamed from: a */
    private static Method f38771a;

    /* renamed from: b */
    private static Method f38772b;

    static {
        try {
            C13074d c13074dM46839a = C13074d.m46839a();
            try {
                declaredMethod = C13076f.m46848b() ? Context.class.getDeclaredMethod("bindIsolatedService", Intent.class, Integer.TYPE, String.class, Executor.class, ServiceConnection.class) : null;
                c13074dM46839a.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    try {
                        c13074dM46839a.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        } catch (Exception unused) {
        } finally {
            f38771a = null;
        }
    }

    /* renamed from: a */
    public static boolean m46828a(Context context, Intent intent, ServiceConnection serviceConnection, Handler handler) {
        if (Build.VERSION.SDK_INT < 24) {
            C13073c.m46833a(5, "BindService", "doBindService - bindService A", null);
            return context.bindService(intent, serviceConnection, 65);
        }
        try {
            C13073c.m46833a(5, "BindService", "doBindService - bindServiceByReflection", null);
            if (f38772b == null) {
                f38772b = Context.class.getDeclaredMethod("bindServiceAsUser", Intent.class, ServiceConnection.class, Integer.TYPE, Handler.class, UserHandle.class);
            }
            Context baseContext = context;
            while (baseContext instanceof ContextWrapper) {
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            return ((Boolean) f38772b.invoke(baseContext, intent, serviceConnection, 65, handler, Process.myUserHandle())).booleanValue();
        } catch (Throwable unused) {
            C13073c.m46833a(5, "BindService", "doBindService - bindService B", null);
            return context.bindService(intent, serviceConnection, 65);
        }
    }
}
