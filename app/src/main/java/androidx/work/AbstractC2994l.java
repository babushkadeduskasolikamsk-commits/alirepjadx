package androidx.work;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.work.impl.utils.futures.C2986a;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p732x4.InterfaceC22905c;

/* renamed from: androidx.work.l */
/* loaded from: classes.dex */
public abstract class AbstractC2994l {

    @NonNull
    private Context mAppContext;
    private volatile boolean mStopped;
    private boolean mUsed;

    @NonNull
    private WorkerParameters mWorkerParams;

    /* renamed from: androidx.work.l$a */
    public static abstract class a {

        /* renamed from: androidx.work.l$a$a, reason: collision with other inner class name */
        public static final class C23516a extends a {

            /* renamed from: a */
            public final C2926e f10874a;

            public C23516a() {
                this(C2926e.f10614c);
            }

            /* renamed from: e */
            public C2926e m14045e() {
                return this.f10874a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C23516a.class != obj.getClass()) {
                    return false;
                }
                return this.f10874a.equals(((C23516a) obj).f10874a);
            }

            public int hashCode() {
                return (C23516a.class.getName().hashCode() * 31) + this.f10874a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f10874a + '}';
            }

            public C23516a(C2926e c2926e) {
                this.f10874a = c2926e;
            }
        }

        /* renamed from: androidx.work.l$a$b */
        public static final class b extends a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        /* renamed from: androidx.work.l$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public final C2926e f10875a;

            public c() {
                this(C2926e.f10614c);
            }

            /* renamed from: e */
            public C2926e m14046e() {
                return this.f10875a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                return this.f10875a.equals(((c) obj).f10875a);
            }

            public int hashCode() {
                return (c.class.getName().hashCode() * 31) + this.f10875a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f10875a + '}';
            }

            public c(C2926e c2926e) {
                this.f10875a = c2926e;
            }
        }

        /* renamed from: a */
        public static a m14041a() {
            return new C23516a();
        }

        /* renamed from: b */
        public static a m14042b() {
            return new b();
        }

        /* renamed from: c */
        public static a m14043c() {
            return new c();
        }

        /* renamed from: d */
        public static a m14044d(C2926e c2926e) {
            return new c(c2926e);
        }
    }

    public AbstractC2994l(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    @NonNull
    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    @NonNull
    @RestrictTo
    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.m13725a();
    }

    public InterfaceFutureC11769o getForegroundInfoAsync() {
        C2986a c2986aM14013t = C2986a.m14013t();
        c2986aM14013t.mo14004q(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return c2986aM14013t;
    }

    @NonNull
    public final UUID getId() {
        return this.mWorkerParams.m13727c();
    }

    @NonNull
    public final C2926e getInputData() {
        return this.mWorkerParams.m13728d();
    }

    @Nullable
    @RequiresApi
    public final Network getNetwork() {
        return this.mWorkerParams.m13729e();
    }

    @IntRange
    public final int getRunAttemptCount() {
        return this.mWorkerParams.m13731g();
    }

    @NonNull
    public final Set<String> getTags() {
        return this.mWorkerParams.m13732h();
    }

    @NonNull
    @RestrictTo
    public InterfaceC22905c getTaskExecutor() {
        return this.mWorkerParams.m13733i();
    }

    @NonNull
    @RequiresApi
    public final List<String> getTriggeredContentAuthorities() {
        return this.mWorkerParams.m13734j();
    }

    @NonNull
    @RequiresApi
    public final List<Uri> getTriggeredContentUris() {
        return this.mWorkerParams.m13735k();
    }

    @NonNull
    @RestrictTo
    public AbstractC3004v getWorkerFactory() {
        return this.mWorkerParams.m13736l();
    }

    public final boolean isStopped() {
        return this.mStopped;
    }

    @RestrictTo
    public final boolean isUsed() {
        return this.mUsed;
    }

    public void onStopped() {
    }

    @NonNull
    public final InterfaceFutureC11769o setForegroundAsync(@NonNull C2927f c2927f) {
        return this.mWorkerParams.m13726b().mo13795a(getApplicationContext(), getId(), c2927f);
    }

    @NonNull
    public InterfaceFutureC11769o setProgressAsync(@NonNull C2926e c2926e) {
        return this.mWorkerParams.m13730f().mo14068a(getApplicationContext(), getId(), c2926e);
    }

    @RestrictTo
    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract InterfaceFutureC11769o startWork();

    @RestrictTo
    public final void stop() {
        this.mStopped = true;
        onStopped();
    }
}
