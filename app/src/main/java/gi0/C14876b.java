package gi0;

import gi0.C14876b;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.p590ok.tracer.lite.TracerLite;

/* renamed from: gi0.b */
/* loaded from: classes6.dex */
public final class C14876b {

    /* renamed from: b */
    public static final a f43995b = new a(null);

    /* renamed from: a */
    public final Executor f43996a;

    /* renamed from: gi0.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: d */
        public static final Thread m52159d(AtomicInteger atomicTid, String libraryPackageName, Runnable runnable) {
            Intrinsics.checkNotNullParameter(atomicTid, "$atomicTid");
            Intrinsics.checkNotNullParameter(libraryPackageName, "$libraryPackageName");
            return new Thread(runnable, "tracer-io-" + libraryPackageName + '-' + atomicTid.getAndIncrement());
        }

        /* renamed from: c */
        public final Executor m52160c(final String str) {
            final AtomicInteger atomicInteger = new AtomicInteger(0);
            ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(new ThreadFactory() { // from class: gi0.a
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return C14876b.a.m52159d(atomicInteger, str, runnable);
                }
            });
            Intrinsics.checkNotNullExpressionValue(executorServiceNewCachedThreadPool, "newCachedThreadPool {\n  …Name-$tid\")\n            }");
            return executorServiceNewCachedThreadPool;
        }

        /* renamed from: e */
        public final C14876b m52161e(TracerLite tracer) {
            Intrinsics.checkNotNullParameter(tracer, "tracer");
            return tracer.m68439d();
        }

        public a() {
        }
    }

    public C14876b(Executor executor, String libraryPackageName) {
        Intrinsics.checkNotNullParameter(libraryPackageName, "libraryPackageName");
        this.f43996a = executor == null ? f43995b.m52160c(libraryPackageName) : executor;
    }

    /* renamed from: a */
    public final Executor m52156a() {
        return this.f43996a;
    }
}
