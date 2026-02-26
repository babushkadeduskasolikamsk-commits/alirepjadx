package jc0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: jc0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC17485a {

    /* renamed from: a */
    public C17488d f50541a;

    /* renamed from: b */
    public long f50542b;

    /* renamed from: c */
    public final String f50543c;

    /* renamed from: d */
    public final boolean f50544d;

    public AbstractC17485a(String name, boolean z11) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f50543c = name;
        this.f50544d = z11;
        this.f50542b = -1L;
    }

    /* renamed from: a */
    public final boolean m57156a() {
        return this.f50544d;
    }

    /* renamed from: b */
    public final String m57157b() {
        return this.f50543c;
    }

    /* renamed from: c */
    public final long m57158c() {
        return this.f50542b;
    }

    /* renamed from: d */
    public final C17488d m57159d() {
        return this.f50541a;
    }

    /* renamed from: e */
    public final void m57160e(C17488d queue) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        C17488d c17488d = this.f50541a;
        if (c17488d == queue) {
            return;
        }
        if (!(c17488d == null)) {
            throw new IllegalStateException("task is in multiple queues");
        }
        this.f50541a = queue;
    }

    /* renamed from: f */
    public abstract long mo57161f();

    /* renamed from: g */
    public final void m57162g(long j11) {
        this.f50542b = j11;
    }

    public String toString() {
        return this.f50543c;
    }

    public /* synthetic */ AbstractC17485a(String str, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? true : z11);
    }
}
