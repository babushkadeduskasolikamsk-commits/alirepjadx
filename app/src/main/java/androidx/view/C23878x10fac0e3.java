package androidx.view;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Landroid/view/View;", "view", "Landroidx/savedstate/e;", "invoke", "(Landroid/view/View;)Landroidx/savedstate/e;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 8, 0})
/* renamed from: androidx.savedstate.ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$2, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes3.dex */
final class C23878x10fac0e3 extends Lambda implements Function1<View, InterfaceC2770e> {
    public static final C23878x10fac0e3 INSTANCE = new C23878x10fac0e3();

    public C23878x10fac0e3() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final InterfaceC2770e invoke(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object tag = view.getTag(AbstractC2766a.f9928a);
        if (tag instanceof InterfaceC2770e) {
            return (InterfaceC2770e) tag;
        }
        return null;
    }
}
