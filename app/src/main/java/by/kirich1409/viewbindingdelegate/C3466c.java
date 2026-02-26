package by.kirich1409.viewbindingdelegate;

import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import androidx.view.InterfaceC2178v;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: by.kirich1409.viewbindingdelegate.c */
/* loaded from: classes3.dex */
public final class C3466c extends LifecycleViewBindingProperty {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3466c(Function1 viewBinder) {
        super(viewBinder);
        Intrinsics.checkNotNullParameter(viewBinder, "viewBinder");
    }

    @Override // by.kirich1409.viewbindingdelegate.LifecycleViewBindingProperty
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC2178v mo15358b(DialogInterfaceOnCancelListenerC2066k thisRef) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        if (thisRef.m9959T4()) {
            return thisRef;
        }
        try {
            InterfaceC2178v interfaceC2178vM9551T2 = thisRef.m9551T2();
            Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "thisRef.viewLifecycleOwner");
            return interfaceC2178vM9551T2;
        } catch (IllegalStateException unused) {
            throw new IllegalStateException("Fragment doesn't have view associated with it or the view has been destroyed");
        }
    }
}
