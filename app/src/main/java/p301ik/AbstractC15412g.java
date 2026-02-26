package p301ik;

import androidx.fragment.app.FragmentActivity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ik.g */
/* loaded from: classes4.dex */
public abstract class AbstractC15412g {
    /* renamed from: c */
    public static final Lazy m53514c(final Function0 activityProvider) {
        Intrinsics.checkNotNullParameter(activityProvider, "activityProvider");
        return LazyKt.lazy(new Function0() { // from class: ik.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC15412g.m53515d(activityProvider);
            }
        });
    }

    /* renamed from: d */
    public static final C15407b m53515d(Function0 function0) {
        return new C15407b((FragmentActivity) function0.invoke());
    }

    /* renamed from: e */
    public static final Lazy m53516e(final Function0 activityProvider) {
        Intrinsics.checkNotNullParameter(activityProvider, "activityProvider");
        return LazyKt.lazy(new Function0() { // from class: ik.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC15412g.m53517f(activityProvider);
            }
        });
    }

    /* renamed from: f */
    public static final C15416k m53517f(Function0 function0) {
        return new C15416k((FragmentActivity) function0.invoke());
    }
}
