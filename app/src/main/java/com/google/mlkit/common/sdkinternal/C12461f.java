package com.google.mlkit.common.sdkinternal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.internal.mlkit_common.HandlerC9645a;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.MlKitException;
import i10.C15270j;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* renamed from: com.google.mlkit.common.sdkinternal.f */
/* loaded from: classes5.dex */
public class C12461f {

    /* renamed from: b */
    public static final Object f37437b = new Object();

    /* renamed from: c */
    public static C12461f f37438c;

    /* renamed from: a */
    public final Handler f37439a;

    public C12461f(Looper looper) {
        this.f37439a = new HandlerC9645a(looper);
    }

    /* renamed from: b */
    public static C12461f m44884b() {
        C12461f c12461f;
        synchronized (f37437b) {
            try {
                if (f37438c == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    f37438c = new C12461f(handlerThread.getLooper());
                }
                c12461f = f37438c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c12461f;
    }

    /* renamed from: e */
    public static Executor m44885e() {
        return zzh.zza;
    }

    /* renamed from: a */
    public Handler m44887a() {
        return this.f37439a;
    }

    /* renamed from: c */
    public Task m44888c(final Callable callable) {
        final C15270j c15270j = new C15270j();
        m44889d(new Runnable() { // from class: com.google.mlkit.common.sdkinternal.o
            @Override // java.lang.Runnable
            public final void run() {
                Callable callable2 = callable;
                C15270j c15270j2 = c15270j;
                try {
                    c15270j2.m53169c(callable2.call());
                } catch (MlKitException e11) {
                    c15270j2.m53168b(e11);
                } catch (Exception e12) {
                    c15270j2.m53168b(new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e12));
                }
            }
        });
        return c15270j.m53167a();
    }

    /* renamed from: d */
    public void m44889d(Runnable runnable) {
        m44885e().execute(runnable);
    }
}
