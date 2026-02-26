package androidx.view;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Landroid/view/View;", "it", "Landroidx/activity/s;", "invoke", "(Landroid/view/View;)Landroidx/activity/s;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 8, 0})
/* renamed from: androidx.activity.ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$2, reason: from Kotlin metadata */
/* loaded from: classes3.dex */
final class View extends Lambda implements Function1<android.view.View, InterfaceC0471s> {
    public static final View INSTANCE = new View();

    public View() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final InterfaceC0471s invoke(@NotNull android.view.View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object tag = it.getTag(AbstractC0431a0.f1192a);
        if (tag instanceof InterfaceC0471s) {
            return (InterfaceC0471s) tag;
        }
        return null;
    }
}
