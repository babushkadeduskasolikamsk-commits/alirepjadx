package by.kirich1409.viewbindingdelegate;

import android.view.View;
import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007"}, m57991d2 = {"Landroidx/fragment/app/Fragment;", "F", "Lj4/a;", "T", "p1", "Landroid/view/View;", "invoke", "(Landroidx/fragment/app/Fragment;)Landroid/view/View;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
/* loaded from: classes3.dex */
public final /* synthetic */ class FragmentViewBindings$viewBinding$1 extends FunctionReferenceImpl implements Function1<Fragment, View> {
    public static final FragmentViewBindings$viewBinding$1 INSTANCE = new FragmentViewBindings$viewBinding$1();

    public FragmentViewBindings$viewBinding$1() {
        super(1, Fragment.class, "requireView", "requireView()Landroid/view/View;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final View invoke(@NotNull Fragment p12) {
        Intrinsics.checkNotNullParameter(p12, "p1");
        return p12.m9628u4();
    }
}
