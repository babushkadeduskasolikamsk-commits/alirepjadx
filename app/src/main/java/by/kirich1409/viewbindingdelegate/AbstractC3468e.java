package by.kirich1409.viewbindingdelegate;

import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: by.kirich1409.viewbindingdelegate.e */
/* loaded from: classes3.dex */
public abstract class AbstractC3468e {
    /* renamed from: a */
    public static final InterfaceC3469f m15365a(Fragment viewBinding, Function1 viewBinder) {
        Intrinsics.checkNotNullParameter(viewBinding, "$this$viewBinding");
        Intrinsics.checkNotNullParameter(viewBinder, "viewBinder");
        return viewBinding instanceof DialogInterfaceOnCancelListenerC2066k ? new C3466c(viewBinder) : new C3467d(viewBinder);
    }
}
