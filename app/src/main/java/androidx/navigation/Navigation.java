package androidx.navigation;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes3.dex */
public final class Navigation {

    /* renamed from: a */
    public static final Navigation f8134a = new Navigation();

    /* renamed from: b */
    public static final NavController m10720b(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        NavController navControllerM10722c = f8134a.m10722c(view);
        if (navControllerM10722c != null) {
            return navControllerM10722c;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }

    /* renamed from: e */
    public static final void m10721e(View view, NavController navController) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTag(AbstractC2267v.f8267a, navController);
    }

    /* renamed from: c */
    public final NavController m10722c(View view) {
        return (NavController) SequencesKt.firstOrNull(SequencesKt.mapNotNull(SequencesKt.generateSequence(view, new Function1<View, View>() { // from class: androidx.navigation.Navigation$findViewNavController$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final View invoke(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object parent = it.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            }
        }), new Function1<View, NavController>() { // from class: androidx.navigation.Navigation$findViewNavController$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final NavController invoke(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Navigation.f8134a.m10723d(it);
            }
        }));
    }

    /* renamed from: d */
    public final NavController m10723d(View view) {
        Object tag = view.getTag(AbstractC2267v.f8267a);
        if (tag instanceof WeakReference) {
            return (NavController) ((WeakReference) tag).get();
        }
        if (tag instanceof NavController) {
            return (NavController) tag;
        }
        return null;
    }
}
