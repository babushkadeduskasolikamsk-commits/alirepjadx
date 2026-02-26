package by.kirich1409.viewbindingdelegate;

import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p321j4.InterfaceC17429a;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m57991d2 = {"Lj4/a;", "T", "Landroid/view/ViewGroup;", "viewGroup", "invoke", "(Landroid/view/ViewGroup;)Lj4/a;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
/* loaded from: classes3.dex */
public final class ViewGroupBindingsKt$viewBinding$3 extends Lambda implements Function1<ViewGroup, InterfaceC17429a> {
    final /* synthetic */ Function1 $vbFactory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewGroupBindingsKt$viewBinding$3(Function1 function1) {
        super(1);
        this.$vbFactory = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final InterfaceC17429a invoke(@NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return (InterfaceC17429a) this.$vbFactory.invoke(viewGroup);
    }
}
