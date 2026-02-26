package ai;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ai.a */
/* loaded from: classes.dex */
public final class C0237a {

    /* renamed from: a */
    public final Object f590a;

    /* renamed from: b */
    public final Throwable f591b;

    public C0237a(Object obj, Throwable th2) {
        this.f590a = obj;
        this.f591b = th2;
    }

    /* renamed from: a */
    public final C0237a m776a(Function1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Throwable th2 = this.f591b;
        if (th2 != null) {
            action.invoke(th2);
        }
        return this;
    }

    /* renamed from: b */
    public final Object m777b() {
        return this.f590a;
    }

    /* renamed from: c */
    public final Object m778c() throws Throwable {
        Object obj = this.f590a;
        if (obj != null) {
            return obj;
        }
        Throwable th2 = this.f591b;
        if (th2 == null) {
            throw new IllegalStateException("result and throwable is null");
        }
        throw th2;
    }

    public /* synthetic */ C0237a(Object obj, Throwable th2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : obj, (i11 & 2) != 0 ? null : th2);
    }
}
