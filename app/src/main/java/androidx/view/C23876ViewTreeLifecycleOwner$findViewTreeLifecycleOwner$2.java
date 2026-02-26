package androidx.view;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p447o3.AbstractC19560a;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Landroid/view/View;", "viewParent", "Landroidx/lifecycle/v;", "invoke", "(Landroid/view/View;)Landroidx/lifecycle/v;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 8, 0})
/* renamed from: androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes3.dex */
final class C23876ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2 extends Lambda implements Function1<View, InterfaceC2178v> {
    public static final C23876ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2 INSTANCE = new C23876ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2();

    public C23876ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final InterfaceC2178v invoke(@NotNull View viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Object tag = viewParent.getTag(AbstractC19560a.f57463a);
        if (tag instanceof InterfaceC2178v) {
            return (InterfaceC2178v) tag;
        }
        return null;
    }
}
