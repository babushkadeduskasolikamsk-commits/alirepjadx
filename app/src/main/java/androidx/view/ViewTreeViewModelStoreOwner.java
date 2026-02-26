package androidx.view;

import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p483p3.AbstractC20046e;

/* loaded from: classes.dex */
public abstract class ViewTreeViewModelStoreOwner {
    /* renamed from: a */
    public static final InterfaceC2179v0 m10311a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return (InterfaceC2179v0) SequencesKt.firstOrNull(SequencesKt.mapNotNull(SequencesKt.generateSequence(view, new Function1<View, View>() { // from class: androidx.lifecycle.ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final View invoke(@NotNull View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Object parent = view2.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            }
        }), new Function1<View, InterfaceC2179v0>() { // from class: androidx.lifecycle.ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final InterfaceC2179v0 invoke(@NotNull View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Object tag = view2.getTag(AbstractC20046e.f58780a);
                if (tag instanceof InterfaceC2179v0) {
                    return (InterfaceC2179v0) tag;
                }
                return null;
            }
        }));
    }

    /* renamed from: b */
    public static final void m10312b(View view, InterfaceC2179v0 interfaceC2179v0) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(AbstractC20046e.f58780a, interfaceC2179v0);
    }
}
