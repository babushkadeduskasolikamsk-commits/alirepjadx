package androidx.camera.core.impl;

import android.util.Log;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import p254h1.AbstractC15002n;

/* loaded from: classes3.dex */
public abstract class DeferrableSurface {

    /* renamed from: k */
    public static final Size f3560k = new Size(0, 0);

    /* renamed from: l */
    public static final boolean f3561l = AbstractC0967c1.m3811f("DeferrableSurface");

    /* renamed from: m */
    public static final AtomicInteger f3562m = new AtomicInteger(0);

    /* renamed from: n */
    public static final AtomicInteger f3563n = new AtomicInteger(0);

    /* renamed from: a */
    public final Object f3564a;

    /* renamed from: b */
    public int f3565b;

    /* renamed from: c */
    public boolean f3566c;

    /* renamed from: d */
    public CallbackToFutureAdapter.C1421a f3567d;

    /* renamed from: e */
    public final InterfaceFutureC11769o f3568e;

    /* renamed from: f */
    public CallbackToFutureAdapter.C1421a f3569f;

    /* renamed from: g */
    public final InterfaceFutureC11769o f3570g;

    /* renamed from: h */
    public final Size f3571h;

    /* renamed from: i */
    public final int f3572i;

    /* renamed from: j */
    public Class f3573j;

    @RestrictTo
    public static final class SurfaceClosedException extends Exception {
        DeferrableSurface mDeferrableSurface;

        public SurfaceClosedException(@NonNull String str, @NonNull DeferrableSurface deferrableSurface) {
            super(str);
            this.mDeferrableSurface = deferrableSurface;
        }

        @NonNull
        public DeferrableSurface getDeferrableSurface() {
            return this.mDeferrableSurface;
        }
    }

    public static final class SurfaceUnavailableException extends Exception {
        public SurfaceUnavailableException(@NonNull String str) {
            super(str);
        }
    }

    public DeferrableSurface() {
        this(f3560k, 0);
    }

    /* renamed from: a */
    public static /* synthetic */ Object m3906a(DeferrableSurface deferrableSurface, CallbackToFutureAdapter.C1421a c1421a) {
        synchronized (deferrableSurface.f3564a) {
            deferrableSurface.f3567d = c1421a;
        }
        return "DeferrableSurface-termination(" + deferrableSurface + ")";
    }

    /* renamed from: b */
    public static /* synthetic */ Object m3907b(DeferrableSurface deferrableSurface, CallbackToFutureAdapter.C1421a c1421a) {
        synchronized (deferrableSurface.f3564a) {
            deferrableSurface.f3569f = c1421a;
        }
        return "DeferrableSurface-close(" + deferrableSurface + ")";
    }

    /* renamed from: c */
    public static /* synthetic */ void m3908c(DeferrableSurface deferrableSurface, String str) throws ExecutionException, InterruptedException {
        deferrableSurface.getClass();
        try {
            deferrableSurface.f3568e.get();
            deferrableSurface.m3919n("Surface terminated", f3563n.decrementAndGet(), f3562m.get());
        } catch (Exception e11) {
            AbstractC0967c1.m3808c("DeferrableSurface", "Unexpected surface termination for " + deferrableSurface + "\nStack Trace:\n" + str);
            synchronized (deferrableSurface.f3564a) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", deferrableSurface, Boolean.valueOf(deferrableSurface.f3566c), Integer.valueOf(deferrableSurface.f3565b)), e11);
            }
        }
    }

    /* renamed from: d */
    public void mo3909d() {
        CallbackToFutureAdapter.C1421a c1421a;
        synchronized (this.f3564a) {
            try {
                if (this.f3566c) {
                    c1421a = null;
                } else {
                    this.f3566c = true;
                    this.f3569f.m5632c(null);
                    if (this.f3565b == 0) {
                        c1421a = this.f3567d;
                        this.f3567d = null;
                    } else {
                        c1421a = null;
                    }
                    if (AbstractC0967c1.m3811f("DeferrableSurface")) {
                        AbstractC0967c1.m3806a("DeferrableSurface", "surface closed,  useCount=" + this.f3565b + " closed=true " + this);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c1421a != null) {
            c1421a.m5632c(null);
        }
    }

    /* renamed from: e */
    public void m3910e() {
        CallbackToFutureAdapter.C1421a c1421a;
        synchronized (this.f3564a) {
            try {
                int i11 = this.f3565b;
                if (i11 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i12 = i11 - 1;
                this.f3565b = i12;
                if (i12 == 0 && this.f3566c) {
                    c1421a = this.f3567d;
                    this.f3567d = null;
                } else {
                    c1421a = null;
                }
                if (AbstractC0967c1.m3811f("DeferrableSurface")) {
                    AbstractC0967c1.m3806a("DeferrableSurface", "use count-1,  useCount=" + this.f3565b + " closed=" + this.f3566c + " " + this);
                    if (this.f3565b == 0) {
                        m3919n("Surface no longer in use", f3563n.get(), f3562m.decrementAndGet());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c1421a != null) {
            c1421a.m5632c(null);
        }
    }

    /* renamed from: f */
    public InterfaceFutureC11769o m3911f() {
        return AbstractC15002n.m52423s(this.f3570g);
    }

    /* renamed from: g */
    public Class m3912g() {
        return this.f3573j;
    }

    /* renamed from: h */
    public Size m3913h() {
        return this.f3571h;
    }

    /* renamed from: i */
    public int m3914i() {
        return this.f3572i;
    }

    /* renamed from: j */
    public final InterfaceFutureC11769o m3915j() {
        synchronized (this.f3564a) {
            try {
                if (this.f3566c) {
                    return AbstractC15002n.m52418n(new SurfaceClosedException("DeferrableSurface already closed.", this));
                }
                return mo3721o();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: k */
    public InterfaceFutureC11769o m3916k() {
        return AbstractC15002n.m52423s(this.f3568e);
    }

    /* renamed from: l */
    public void m3917l() {
        synchronized (this.f3564a) {
            try {
                int i11 = this.f3565b;
                if (i11 == 0 && this.f3566c) {
                    throw new SurfaceClosedException("Cannot begin use on a closed surface.", this);
                }
                this.f3565b = i11 + 1;
                if (AbstractC0967c1.m3811f("DeferrableSurface")) {
                    if (this.f3565b == 1) {
                        m3919n("New surface in use", f3563n.get(), f3562m.incrementAndGet());
                    }
                    AbstractC0967c1.m3806a("DeferrableSurface", "use count+1, useCount=" + this.f3565b + " " + this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: m */
    public boolean m3918m() {
        boolean z11;
        synchronized (this.f3564a) {
            z11 = this.f3566c;
        }
        return z11;
    }

    /* renamed from: n */
    public final void m3919n(String str, int i11, int i12) {
        if (!f3561l && AbstractC0967c1.m3811f("DeferrableSurface")) {
            AbstractC0967c1.m3806a("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        AbstractC0967c1.m3806a("DeferrableSurface", str + "[total_surfaces=" + i11 + ", used_surfaces=" + i12 + "](" + this + "}");
    }

    /* renamed from: o */
    public abstract InterfaceFutureC11769o mo3721o();

    /* renamed from: p */
    public void m3920p(Class cls) {
        this.f3573j = cls;
    }

    public DeferrableSurface(Size size, int i11) {
        this.f3564a = new Object();
        this.f3565b = 0;
        this.f3566c = false;
        this.f3571h = size;
        this.f3572i = i11;
        InterfaceFutureC11769o interfaceFutureC11769oM5629a = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.core.impl.r0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return DeferrableSurface.m3906a(this.f3812a, c1421a);
            }
        });
        this.f3568e = interfaceFutureC11769oM5629a;
        this.f3570g = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.core.impl.s0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return DeferrableSurface.m3907b(this.f3820a, c1421a);
            }
        });
        if (AbstractC0967c1.m3811f("DeferrableSurface")) {
            m3919n("Surface created", f3563n.incrementAndGet(), f3562m.get());
            final String stackTraceString = Log.getStackTraceString(new Exception());
            interfaceFutureC11769oM5629a.mo5612b(new Runnable() { // from class: androidx.camera.core.impl.t0
                @Override // java.lang.Runnable
                public final void run() throws ExecutionException, InterruptedException {
                    DeferrableSurface.m3908c(this.f3823a, stackTraceString);
                }
            }, AbstractC1101a.m4330a());
        }
    }
}
