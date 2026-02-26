package by.kirich1409.viewbindingdelegate;

import androidx.fragment.app.Fragment;
import androidx.view.InterfaceC2178v;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: by.kirich1409.viewbindingdelegate.d */
/* loaded from: classes3.dex */
public final class C3467d extends LifecycleViewBindingProperty {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3467d(Function1 viewBinder) {
        super(viewBinder);
        Intrinsics.checkNotNullParameter(viewBinder, "viewBinder");
    }

    @Override // by.kirich1409.viewbindingdelegate.LifecycleViewBindingProperty
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC2178v mo15358b(Fragment thisRef) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        try {
            InterfaceC2178v interfaceC2178vM9551T2 = thisRef.m9551T2();
            Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "thisRef.viewLifecycleOwner");
            return interfaceC2178vM9551T2;
        } catch (IllegalStateException unused) {
            throw new IllegalStateException("Fragment doesn't have view associated with it or the view has been destroyed");
        }
    }
}
