package okhttp3;

import java.util.concurrent.TimeUnit;
import jc0.C17489e;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.connection.C19715g;

/* renamed from: okhttp3.j */
/* loaded from: classes3.dex */
public final class C19719j {

    /* renamed from: a */
    public final C19715g f58095a;

    public C19719j(C19715g delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f58095a = delegate;
    }

    /* renamed from: a */
    public final void m63172a() {
        this.f58095a.m63153d();
    }

    /* renamed from: b */
    public final C19715g m63173b() {
        return this.f58095a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C19719j(int i11, long j11, TimeUnit timeUnit) {
        this(new C19715g(C17489e.f50554h, i11, j11, timeUnit));
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
    }

    public C19719j() {
        this(5, 5L, TimeUnit.MINUTES);
    }
}
