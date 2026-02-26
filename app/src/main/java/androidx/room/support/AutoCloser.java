package androidx.room.support;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import p050c4.InterfaceC3594d;
import p050c4.InterfaceC3595e;

/* loaded from: classes3.dex */
public final class AutoCloser {

    /* renamed from: l */
    public static final C2698a f9830l = new C2698a(null);

    /* renamed from: a */
    public final InterfaceC2699b f9831a;

    /* renamed from: b */
    public InterfaceC3595e f9832b;

    /* renamed from: c */
    public InterfaceC18448n0 f9833c;

    /* renamed from: d */
    public Function0 f9834d;

    /* renamed from: e */
    public final Object f9835e;

    /* renamed from: f */
    public final long f9836f;

    /* renamed from: g */
    public final AtomicInteger f9837g;

    /* renamed from: h */
    public AtomicLong f9838h;

    /* renamed from: i */
    public InterfaceC3594d f9839i;

    /* renamed from: j */
    public boolean f9840j;

    /* renamed from: k */
    public InterfaceC18512v1 f9841k;

    /* renamed from: androidx.room.support.AutoCloser$a */
    public static final class C2698a {
        public /* synthetic */ C2698a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C2698a() {
        }
    }

    /* renamed from: androidx.room.support.AutoCloser$b */
    public interface InterfaceC2699b {
        /* renamed from: a */
        long mo12930a();
    }

    public AutoCloser(long j11, TimeUnit timeUnit, InterfaceC2699b watch) {
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        Intrinsics.checkNotNullParameter(watch, "watch");
        this.f9831a = watch;
        this.f9835e = new Object();
        this.f9836f = timeUnit.toMillis(j11);
        this.f9837g = new AtomicInteger(0);
        this.f9838h = new AtomicLong(watch.mo12930a());
    }

    /* renamed from: b */
    public static final long m12918b() {
        return SystemClock.uptimeMillis();
    }

    /* renamed from: e */
    public final void m12921e() {
        synchronized (this.f9835e) {
            try {
                if (this.f9831a.mo12930a() - this.f9838h.get() < this.f9836f) {
                    return;
                }
                if (this.f9837g.get() != 0) {
                    return;
                }
                Function0 function0 = this.f9834d;
                if (function0 == null) {
                    throw new IllegalStateException("onAutoCloseCallback is null but it should  have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                function0.invoke();
                InterfaceC3594d interfaceC3594d = this.f9839i;
                if (interfaceC3594d != null && interfaceC3594d.isOpen()) {
                    interfaceC3594d.close();
                }
                this.f9839i = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public final void m12922f() {
        synchronized (this.f9835e) {
            try {
                this.f9840j = true;
                InterfaceC18512v1 interfaceC18512v1 = this.f9841k;
                if (interfaceC18512v1 != null) {
                    InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
                }
                this.f9841k = null;
                InterfaceC3594d interfaceC3594d = this.f9839i;
                if (interfaceC3594d != null) {
                    interfaceC3594d.close();
                }
                this.f9839i = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public final void m12923g() {
        InterfaceC18448n0 interfaceC18448n0;
        int iDecrementAndGet = this.f9837g.decrementAndGet();
        if (iDecrementAndGet < 0) {
            throw new IllegalStateException("Unbalanced reference count.");
        }
        this.f9838h.set(this.f9831a.mo12930a());
        if (iDecrementAndGet == 0) {
            InterfaceC18448n0 interfaceC18448n02 = this.f9833c;
            if (interfaceC18448n02 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
                interfaceC18448n0 = null;
            } else {
                interfaceC18448n0 = interfaceC18448n02;
            }
            this.f9841k = AbstractC18431j.m59116d(interfaceC18448n0, null, null, new AutoCloser$decrementCountAndScheduleClose$2(this, null), 3, null);
        }
    }

    /* renamed from: h */
    public final Object m12924h(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return block.invoke(m12926j());
        } finally {
            m12923g();
        }
    }

    /* renamed from: i */
    public final InterfaceC3594d m12925i() {
        return this.f9839i;
    }

    /* renamed from: j */
    public final InterfaceC3594d m12926j() {
        InterfaceC18512v1 interfaceC18512v1 = this.f9841k;
        InterfaceC3595e interfaceC3595e = null;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        this.f9841k = null;
        this.f9837g.incrementAndGet();
        if (this.f9840j) {
            throw new IllegalStateException("Attempting to open already closed database.");
        }
        synchronized (this.f9835e) {
            InterfaceC3594d interfaceC3594d = this.f9839i;
            if (interfaceC3594d != null && interfaceC3594d.isOpen()) {
                return interfaceC3594d;
            }
            InterfaceC3595e interfaceC3595e2 = this.f9832b;
            if (interfaceC3595e2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegateOpenHelper");
            } else {
                interfaceC3595e = interfaceC3595e2;
            }
            InterfaceC3594d interfaceC3594dMo12932o1 = interfaceC3595e.mo12932o1();
            this.f9839i = interfaceC3594dMo12932o1;
            return interfaceC3594dMo12932o1;
        }
    }

    /* renamed from: k */
    public final void m12927k(InterfaceC18448n0 coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.f9833c = coroutineScope;
    }

    /* renamed from: l */
    public final void m12928l(InterfaceC3595e delegateOpenHelper) {
        Intrinsics.checkNotNullParameter(delegateOpenHelper, "delegateOpenHelper");
        if (delegateOpenHelper instanceof AutoClosingRoomOpenHelper) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f9832b = delegateOpenHelper;
    }

    /* renamed from: m */
    public final void m12929m(Function0 onAutoClose) {
        Intrinsics.checkNotNullParameter(onAutoClose, "onAutoClose");
        this.f9834d = onAutoClose;
    }

    public /* synthetic */ AutoCloser(long j11, TimeUnit timeUnit, InterfaceC2699b interfaceC2699b, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, timeUnit, (i11 & 4) != 0 ? new InterfaceC2699b() { // from class: androidx.room.support.a
            @Override // androidx.room.support.AutoCloser.InterfaceC2699b
            /* renamed from: a */
            public final long mo12930a() {
                return AutoCloser.m12918b();
            }
        } : interfaceC2699b);
    }
}
