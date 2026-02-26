package by.kirich1409.viewbindingdelegate;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p321j4.InterfaceC17429a;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001a\u00028\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m57991d2 = {"Landroidx/recyclerview/widget/RecyclerView$z;", "VH", "Lj4/a;", "T", "viewHolder", "invoke", "(Landroidx/recyclerview/widget/RecyclerView$z;)Lj4/a;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
/* loaded from: classes3.dex */
public final class ViewHolderBindings$viewBinding$3 extends Lambda implements Function1<RecyclerView.AbstractC2584z, InterfaceC17429a> {
    final /* synthetic */ Function1 $vbFactory;
    final /* synthetic */ int $viewBindingRootId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderBindings$viewBinding$3(Function1 function1, int i11) {
        super(1);
        this.$vbFactory = function1;
        this.$viewBindingRootId = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final InterfaceC17429a invoke(@NotNull RecyclerView.AbstractC2584z viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Function1 function1 = this.$vbFactory;
        View view = viewHolder.f9228a;
        Intrinsics.checkNotNullExpressionValue(view, "viewHolder.itemView");
        View viewM7298w0 = ViewCompat.m7298w0(view, this.$viewBindingRootId);
        Intrinsics.checkNotNullExpressionValue(viewM7298w0, "ViewCompat.requireViewById(this, id)");
        return (InterfaceC17429a) function1.invoke(viewM7298w0);
    }
}
