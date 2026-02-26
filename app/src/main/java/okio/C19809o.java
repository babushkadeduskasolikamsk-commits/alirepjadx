package okio;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.o */
/* loaded from: classes6.dex */
public class C19809o extends C19804l0 {

    /* renamed from: f */
    public C19804l0 f58534f;

    public C19809o(C19804l0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f58534f = delegate;
    }

    @Override // okio.C19804l0
    /* renamed from: a */
    public C19804l0 mo63975a() {
        return this.f58534f.mo63975a();
    }

    @Override // okio.C19804l0
    /* renamed from: b */
    public C19804l0 mo63976b() {
        return this.f58534f.mo63976b();
    }

    @Override // okio.C19804l0
    /* renamed from: c */
    public long mo63977c() {
        return this.f58534f.mo63977c();
    }

    @Override // okio.C19804l0
    /* renamed from: d */
    public C19804l0 mo63978d(long j11) {
        return this.f58534f.mo63978d(j11);
    }

    @Override // okio.C19804l0
    /* renamed from: e */
    public boolean mo63979e() {
        return this.f58534f.mo63979e();
    }

    @Override // okio.C19804l0
    /* renamed from: f */
    public void mo63980f() throws InterruptedIOException {
        this.f58534f.mo63980f();
    }

    @Override // okio.C19804l0
    /* renamed from: g */
    public C19804l0 mo63981g(long j11, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return this.f58534f.mo63981g(j11, unit);
    }

    /* renamed from: i */
    public final C19804l0 m63989i() {
        return this.f58534f;
    }

    /* renamed from: j */
    public final C19809o m63990j(C19804l0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f58534f = delegate;
        return this;
    }
}
