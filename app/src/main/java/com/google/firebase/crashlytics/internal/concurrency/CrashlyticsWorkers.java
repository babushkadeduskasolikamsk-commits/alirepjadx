package com.google.firebase.crashlytics.internal.concurrency;

import android.os.Build;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import t30.C21734g;

/* loaded from: classes5.dex */
public final class CrashlyticsWorkers {

    /* renamed from: e */
    public static final Companion f36364e = new Companion(null);

    /* renamed from: f */
    public static boolean f36365f;

    /* renamed from: a */
    public final ExecutorC12034e f36366a;

    /* renamed from: b */
    public final ExecutorC12034e f36367b;

    /* renamed from: c */
    public final ExecutorC12034e f36368c;

    /* renamed from: d */
    public final ExecutorC12034e f36369d;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: e */
        public final void m43380e() {
            m43383h(new CrashlyticsWorkers$Companion$checkBackgroundThread$1(this), new Function0<String>() { // from class: com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers$Companion$checkBackgroundThread$2
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Must be called on a background thread, was called on " + CrashlyticsWorkers.f36364e.m43385j() + '.';
                }
            });
        }

        /* renamed from: f */
        public final void m43381f() {
            m43383h(new CrashlyticsWorkers$Companion$checkBlockingThread$1(this), new Function0<String>() { // from class: com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers$Companion$checkBlockingThread$2
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Must be called on a blocking thread, was called on " + CrashlyticsWorkers.f36364e.m43385j() + '.';
                }
            });
        }

        /* renamed from: g */
        public final void m43382g() {
            m43383h(new CrashlyticsWorkers$Companion$checkNotMainThread$1(this), new Function0<String>() { // from class: com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers$Companion$checkNotMainThread$2
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Must not be called on a main thread, was called on " + CrashlyticsWorkers.f36364e.m43385j() + '.';
                }
            });
        }

        /* renamed from: h */
        public final void m43383h(Function0 function0, Function0 function02) {
            if (((Boolean) function0.invoke()).booleanValue()) {
                return;
            }
            C21734g.m69545f().m69547b((String) function02.invoke());
            m43384i();
        }

        /* renamed from: i */
        public final boolean m43384i() {
            return CrashlyticsWorkers.f36365f;
        }

        /* renamed from: j */
        public final String m43385j() {
            return Thread.currentThread().getName();
        }

        /* renamed from: k */
        public final boolean m43386k() {
            String threadName = m43385j();
            Intrinsics.checkNotNullExpressionValue(threadName, "threadName");
            return StringsKt.contains$default((CharSequence) threadName, (CharSequence) "Firebase Background Thread #", false, 2, (Object) null);
        }

        /* renamed from: l */
        public final boolean m43387l() {
            String threadName = m43385j();
            Intrinsics.checkNotNullExpressionValue(threadName, "threadName");
            return StringsKt.contains$default((CharSequence) threadName, (CharSequence) "Firebase Blocking Thread #", false, 2, (Object) null);
        }

        /* renamed from: m */
        public final boolean m43388m() {
            return Build.VERSION.SDK_INT >= 23 ? !Looper.getMainLooper().isCurrentThread() : !Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper());
        }

        /* renamed from: n */
        public final void m43389n(boolean z11) {
            CrashlyticsWorkers.f36365f = z11;
        }

        public Companion() {
        }
    }

    public CrashlyticsWorkers(ExecutorService backgroundExecutorService, ExecutorService blockingExecutorService) {
        Intrinsics.checkNotNullParameter(backgroundExecutorService, "backgroundExecutorService");
        Intrinsics.checkNotNullParameter(blockingExecutorService, "blockingExecutorService");
        this.f36366a = new ExecutorC12034e(backgroundExecutorService);
        this.f36367b = new ExecutorC12034e(backgroundExecutorService);
        this.f36368c = new ExecutorC12034e(backgroundExecutorService);
        this.f36369d = new ExecutorC12034e(blockingExecutorService);
    }

    /* renamed from: c */
    public static final void m43372c() {
        f36364e.m43380e();
    }

    /* renamed from: d */
    public static final void m43373d() {
        f36364e.m43381f();
    }

    /* renamed from: e */
    public static final void m43374e() {
        f36364e.m43382g();
    }

    /* renamed from: f */
    public static final void m43375f(boolean z11) {
        f36364e.m43389n(z11);
    }
}
