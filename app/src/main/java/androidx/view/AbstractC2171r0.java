package androidx.view;

import androidx.view.C2169q0;
import kotlin.jvm.internal.Intrinsics;
import p483p3.AbstractC20042a;

/* renamed from: androidx.lifecycle.r0 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2171r0 {
    /* renamed from: a */
    public static AbstractC2165o0 m10416a(C2169q0.b bVar, Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }

    /* renamed from: b */
    public static AbstractC2165o0 m10417b(C2169q0.b bVar, Class modelClass, AbstractC20042a extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return bVar.create(modelClass);
    }
}
