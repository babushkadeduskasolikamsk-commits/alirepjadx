package by.kirich1409.viewbindingdelegate;

import androidx.view.ComponentActivity;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: by.kirich1409.viewbindingdelegate.b */
/* loaded from: classes3.dex */
public abstract class AbstractC3465b {
    /* renamed from: a */
    public static final InterfaceC3469f m15362a(ComponentActivity viewBinding, Function1 viewBinder) {
        Intrinsics.checkNotNullParameter(viewBinding, "$this$viewBinding");
        Intrinsics.checkNotNullParameter(viewBinder, "viewBinder");
        return new C3464a(viewBinder);
    }
}
