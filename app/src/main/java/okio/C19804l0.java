package okio;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.l0 */
/* loaded from: classes3.dex */
public class C19804l0 {

    /* renamed from: d */
    public static final b f58521d = new b(null);

    /* renamed from: e */
    public static final C19804l0 f58522e = new a();

    /* renamed from: a */
    public boolean f58523a;

    /* renamed from: b */
    public long f58524b;

    /* renamed from: c */
    public long f58525c;

    /* renamed from: okio.l0$a */
    public static final class a extends C19804l0 {
        @Override // okio.C19804l0
        /* renamed from: d */
        public C19804l0 mo63978d(long j11) {
            return this;
        }

        @Override // okio.C19804l0
        /* renamed from: f */
        public void mo63980f() {
        }

        @Override // okio.C19804l0
        /* renamed from: g */
        public C19804l0 mo63981g(long j11, TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            return this;
        }
    }

    /* renamed from: okio.l0$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* renamed from: a */
    public C19804l0 mo63975a() {
        this.f58523a = false;
        return this;
    }

    /* renamed from: b */
    public C19804l0 mo63976b() {
        this.f58525c = 0L;
        return this;
    }

    /* renamed from: c */
    public long mo63977c() {
        if (this.f58523a) {
            return this.f58524b;
        }
        throw new IllegalStateException("No deadline");
    }

    /* renamed from: d */
    public C19804l0 mo63978d(long j11) {
        this.f58523a = true;
        this.f58524b = j11;
        return this;
    }

    /* renamed from: e */
    public boolean mo63979e() {
        return this.f58523a;
    }

    /* renamed from: f */
    public void mo63980f() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f58523a && this.f58524b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* renamed from: g */
    public C19804l0 mo63981g(long j11, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j11 >= 0) {
            this.f58525c = unit.toNanos(j11);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j11).toString());
    }

    /* renamed from: h */
    public long m63982h() {
        return this.f58525c;
    }
}
