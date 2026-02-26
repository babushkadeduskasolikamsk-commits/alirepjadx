package androidx.view;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Landroid/view/View;", "it", "Landroidx/activity/w;", "invoke", "(Landroid/view/View;)Landroidx/activity/w;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 8, 0})
/* renamed from: androidx.activity.ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$2, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes3.dex */
final class C23875x8c7c000b extends Lambda implements Function1<View, InterfaceC0475w> {
    public static final C23875x8c7c000b INSTANCE = new C23875x8c7c000b();

    public C23875x8c7c000b() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final InterfaceC0475w invoke(@NotNull View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object tag = it.getTag(AbstractC0431a0.f1193b);
        if (tag instanceof InterfaceC0475w) {
            return (InterfaceC0475w) tag;
        }
        return null;
    }
}
