package p483p3;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: p3.b */
/* loaded from: classes.dex */
public final class C20043b implements C2169q0.b {

    /* renamed from: a */
    public final C20047f[] f58778a;

    public C20043b(C20047f... initializers) {
        Intrinsics.checkNotNullParameter(initializers, "initializers");
        this.f58778a = initializers;
    }

    @Override // androidx.view.C2169q0.b
    public /* synthetic */ AbstractC2165o0 create(Class cls) {
        return AbstractC2171r0.m10416a(this, cls);
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass, AbstractC20042a extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        AbstractC2165o0 abstractC2165o0 = null;
        for (C20047f c20047f : this.f58778a) {
            if (Intrinsics.areEqual(c20047f.m64331a(), modelClass)) {
                Object objInvoke = c20047f.m64332b().invoke(extras);
                abstractC2165o0 = objInvoke instanceof AbstractC2165o0 ? (AbstractC2165o0) objInvoke : null;
            }
        }
        if (abstractC2165o0 != null) {
            return abstractC2165o0;
        }
        throw new IllegalArgumentException("No initializer set for given class " + modelClass.getName());
    }
}
