package by.kirich1409.viewbindingdelegate;

import androidx.view.ComponentActivity;
import androidx.view.InterfaceC2178v;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: by.kirich1409.viewbindingdelegate.a */
/* loaded from: classes3.dex */
public final class C3464a extends LifecycleViewBindingProperty {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3464a(Function1 viewBinder) {
        super(viewBinder);
        Intrinsics.checkNotNullParameter(viewBinder, "viewBinder");
    }

    @Override // by.kirich1409.viewbindingdelegate.LifecycleViewBindingProperty
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC2178v mo15358b(ComponentActivity thisRef) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        return thisRef;
    }
}
