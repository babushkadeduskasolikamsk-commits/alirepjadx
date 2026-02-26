package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.annotations.concurrent.Lightweight;
import com.google.firebase.annotations.concurrent.UiThread;
import com.google.firebase.components.C11932c;
import com.google.firebase.components.C11950u;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InterfaceC11934e;
import com.google.firebase.components.InterfaceC11937h;
import com.google.firebase.components.Qualified;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import k40.InterfaceC17676b;

@SuppressLint({"ThreadPoolCreation"})
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* renamed from: a */
    public static final C11950u f36128a = new C11950u(new InterfaceC17676b() { // from class: com.google.firebase.concurrent.q
        @Override // k40.InterfaceC17676b
        public final Object get() {
            return ExecutorsRegistrar.m43085m(Executors.newFixedThreadPool(4, ExecutorsRegistrar.m43083k("Firebase Background", 10, ExecutorsRegistrar.m43081i())));
        }
    });

    /* renamed from: b */
    public static final C11950u f36129b = new C11950u(new InterfaceC17676b() { // from class: com.google.firebase.concurrent.r
        @Override // k40.InterfaceC17676b
        public final Object get() {
            return ExecutorsRegistrar.m43085m(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), ExecutorsRegistrar.m43083k("Firebase Lite", 0, ExecutorsRegistrar.m43084l())));
        }
    });

    /* renamed from: c */
    public static final C11950u f36130c = new C11950u(new InterfaceC17676b() { // from class: com.google.firebase.concurrent.s
        @Override // k40.InterfaceC17676b
        public final Object get() {
            return ExecutorsRegistrar.m43085m(Executors.newCachedThreadPool(ExecutorsRegistrar.m43082j("Firebase Blocking", 11)));
        }
    });

    /* renamed from: d */
    public static final C11950u f36131d = new C11950u(new InterfaceC17676b() { // from class: com.google.firebase.concurrent.t
        @Override // k40.InterfaceC17676b
        public final Object get() {
            return Executors.newSingleThreadScheduledExecutor(ExecutorsRegistrar.m43082j("Firebase Scheduler", 0));
        }
    });

    /* renamed from: a */
    public static /* synthetic */ ScheduledExecutorService m43073a(InterfaceC11934e interfaceC11934e) {
        return (ScheduledExecutorService) f36129b.get();
    }

    /* renamed from: e */
    public static /* synthetic */ ScheduledExecutorService m43077e(InterfaceC11934e interfaceC11934e) {
        return (ScheduledExecutorService) f36130c.get();
    }

    /* renamed from: g */
    public static /* synthetic */ ScheduledExecutorService m43079g(InterfaceC11934e interfaceC11934e) {
        return (ScheduledExecutorService) f36128a.get();
    }

    /* renamed from: i */
    public static StrictMode.ThreadPolicy m43081i() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 23) {
            builderDetectNetwork.detectResourceMismatches();
            if (i11 >= 26) {
                builderDetectNetwork.detectUnbufferedIo();
            }
        }
        return builderDetectNetwork.penaltyLog().build();
    }

    /* renamed from: j */
    public static ThreadFactory m43082j(String str, int i11) {
        return new ThreadFactoryC11959b(str, i11, null);
    }

    /* renamed from: k */
    public static ThreadFactory m43083k(String str, int i11, StrictMode.ThreadPolicy threadPolicy) {
        return new ThreadFactoryC11959b(str, i11, threadPolicy);
    }

    /* renamed from: l */
    public static StrictMode.ThreadPolicy m43084l() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    /* renamed from: m */
    public static ScheduledExecutorService m43085m(ExecutorService executorService) {
        return new ScheduledExecutorServiceC11972o(executorService, (ScheduledExecutorService) f36131d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(C11932c.m42971d(Qualified.m42953a(Background.class, ScheduledExecutorService.class), Qualified.m42953a(Background.class, ExecutorService.class), Qualified.m42953a(Background.class, Executor.class)).m42991f(new InterfaceC11937h() { // from class: com.google.firebase.concurrent.u
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return ExecutorsRegistrar.m43079g(interfaceC11934e);
            }
        }).m42989d(), C11932c.m42971d(Qualified.m42953a(Blocking.class, ScheduledExecutorService.class), Qualified.m42953a(Blocking.class, ExecutorService.class), Qualified.m42953a(Blocking.class, Executor.class)).m42991f(new InterfaceC11937h() { // from class: com.google.firebase.concurrent.v
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return ExecutorsRegistrar.m43077e(interfaceC11934e);
            }
        }).m42989d(), C11932c.m42971d(Qualified.m42953a(Lightweight.class, ScheduledExecutorService.class), Qualified.m42953a(Lightweight.class, ExecutorService.class), Qualified.m42953a(Lightweight.class, Executor.class)).m42991f(new InterfaceC11937h() { // from class: com.google.firebase.concurrent.w
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return ExecutorsRegistrar.m43073a(interfaceC11934e);
            }
        }).m42989d(), C11932c.m42970c(Qualified.m42953a(UiThread.class, Executor.class)).m42991f(new InterfaceC11937h() { // from class: com.google.firebase.concurrent.x
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return UiExecutor.INSTANCE;
            }
        }).m42989d());
    }
}
