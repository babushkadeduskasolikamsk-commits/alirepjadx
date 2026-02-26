package by.kirich1409.viewbindingdelegate;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;
import org.jetbrains.annotations.Nullable;

@Metadata(m57989bv = {1, 0, 3}, m57992k = 3, m57993mv = {1, 4, 2})
/* loaded from: classes3.dex */
public final /* synthetic */ class ViewHolderBindings$viewBinding$1 extends PropertyReference1Impl {
    public static final KProperty1 INSTANCE = new ViewHolderBindings$viewBinding$1();

    public ViewHolderBindings$viewBinding$1() {
        super(RecyclerView.AbstractC2584z.class, "itemView", "getItemView()Landroid/view/View;", 0);
    }

    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
    @Nullable
    public Object get(@Nullable Object obj) {
        return ((RecyclerView.AbstractC2584z) obj).f9228a;
    }
}
