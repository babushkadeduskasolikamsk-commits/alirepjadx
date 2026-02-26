package p483p3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p483p3.AbstractC20042a;

/* renamed from: p3.d */
/* loaded from: classes.dex */
public final class C20045d extends AbstractC20042a {
    public C20045d() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // p483p3.AbstractC20042a
    /* renamed from: a */
    public Object mo64326a(AbstractC20042a.b key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return m64327b().get(key);
    }

    /* renamed from: c */
    public final void m64330c(AbstractC20042a.b key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        m64327b().put(key, obj);
    }

    public C20045d(AbstractC20042a initialExtras) {
        Intrinsics.checkNotNullParameter(initialExtras, "initialExtras");
        m64327b().putAll(initialExtras.m64327b());
    }

    public /* synthetic */ C20045d(AbstractC20042a abstractC20042a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? AbstractC20042a.a.f58777b : abstractC20042a);
    }
}
