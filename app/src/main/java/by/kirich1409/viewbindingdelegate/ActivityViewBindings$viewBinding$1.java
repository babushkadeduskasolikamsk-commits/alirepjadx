package by.kirich1409.viewbindingdelegate;

import android.app.Activity;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p259h6.AbstractC15050a;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\f\u001a\u00020\t\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0015\u0010\b\u001a\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007¢\u0006\u0004\b\n\u0010\u000b"}, m57991d2 = {"Landroidx/activity/ComponentActivity;", "A", "Lj4/a;", "T", "Landroid/app/Activity;", "Lkotlin/ParameterName;", "name", "activity", "p1", "Landroid/view/View;", "invoke", "(Landroid/app/Activity;)Landroid/view/View;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 4, 2})
/* loaded from: classes3.dex */
public final /* synthetic */ class ActivityViewBindings$viewBinding$1 extends FunctionReferenceImpl implements Function1<Activity, View> {
    public static final ActivityViewBindings$viewBinding$1 INSTANCE = new ActivityViewBindings$viewBinding$1();

    public ActivityViewBindings$viewBinding$1() {
        super(1, AbstractC15050a.class, "findRootView", "findRootView(Landroid/app/Activity;)Landroid/view/View;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final View invoke(@NotNull Activity p12) {
        Intrinsics.checkNotNullParameter(p12, "p1");
        return AbstractC15050a.m52595a(p12);
    }
}
