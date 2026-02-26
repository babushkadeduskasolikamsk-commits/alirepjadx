package p483p3;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: p3.f */
/* loaded from: classes.dex */
public final class C20047f {

    /* renamed from: a */
    public final Class f58781a;

    /* renamed from: b */
    public final Function1 f58782b;

    public C20047f(Class clazz, Function1 initializer) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.f58781a = clazz;
        this.f58782b = initializer;
    }

    /* renamed from: a */
    public final Class m64331a() {
        return this.f58781a;
    }

    /* renamed from: b */
    public final Function1 m64332b() {
        return this.f58782b;
    }
}
