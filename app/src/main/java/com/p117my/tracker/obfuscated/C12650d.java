package com.p117my.tracker.obfuscated;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* renamed from: com.my.tracker.obfuscated.d */
/* loaded from: classes.dex */
public class C12650d {

    /* renamed from: a */
    public static final Handler f37947a;

    /* renamed from: b */
    public static final Executor f37948b;

    /* renamed from: c */
    public static final Executor f37949c;

    /* renamed from: d */
    private static final Executor f37950d;

    /* renamed from: e */
    private static final a f37951e;

    /* renamed from: com.my.tracker.obfuscated.d$a */
    public static final class a {

        /* renamed from: a */
        private final ArrayDeque<RunnableC23700a> f37952a = new ArrayDeque<>();

        /* renamed from: com.my.tracker.obfuscated.d$a$a, reason: collision with other inner class name */
        public static final class RunnableC23700a implements Runnable {

            /* renamed from: a */
            final a f37953a;

            /* renamed from: b */
            volatile Runnable f37954b;

            public RunnableC23700a(a aVar) {
                this.f37953a = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Runnable runnable = this.f37954b;
                    if (runnable != null) {
                        runnable.run();
                    }
                    a aVar = this.f37953a;
                    if (aVar == null) {
                    }
                } catch (Throwable th2) {
                    try {
                        C12728v0.m46444b("RunnableThrowableDecorator: exception has been caught", th2);
                    } finally {
                        a aVar2 = this.f37953a;
                        if (aVar2 != null) {
                            aVar2.m45998a(this);
                        }
                    }
                }
            }
        }

        public a() {
            for (int i11 = 0; i11 < 64; i11++) {
                this.f37952a.add(new RunnableC23700a(this));
            }
        }

        /* renamed from: a */
        public Runnable m45997a(Runnable runnable) {
            RunnableC23700a runnableC23700aPollFirst;
            synchronized (this) {
                runnableC23700aPollFirst = this.f37952a.pollFirst();
            }
            if (runnableC23700aPollFirst == null) {
                runnableC23700aPollFirst = new RunnableC23700a(null);
            }
            runnableC23700aPollFirst.f37954b = runnable;
            return runnableC23700aPollFirst;
        }

        /* renamed from: a */
        public void m45998a(RunnableC23700a runnableC23700a) {
            synchronized (this) {
                runnableC23700a.f37954b = null;
                this.f37952a.add(runnableC23700a);
            }
        }
    }

    static {
        final Handler handler = new Handler(Looper.getMainLooper());
        f37947a = handler;
        f37948b = Executors.newSingleThreadExecutor();
        f37949c = Executors.newSingleThreadExecutor();
        f37950d = new Executor() { // from class: com.my.tracker.obfuscated.e1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
        f37951e = new a();
    }

    /* renamed from: a */
    public static void m45994a(Runnable runnable) {
        f37948b.execute(f37951e.m45997a(runnable));
    }

    /* renamed from: b */
    public static void m45995b(Runnable runnable) {
        f37949c.execute(f37951e.m45997a(runnable));
    }

    /* renamed from: c */
    public static void m45996c(Runnable runnable) {
        Runnable runnableM45997a = f37951e.m45997a(runnable);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnableM45997a.run();
        } else {
            f37950d.execute(runnableM45997a);
        }
    }
}
