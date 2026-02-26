package p259h6;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: h6.a */
/* loaded from: classes3.dex */
public abstract class AbstractC15050a {
    /* renamed from: a */
    public static final View m52595a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        if (viewGroup == null) {
            throw new IllegalStateException("Activity has no content view");
        }
        int childCount = viewGroup.getChildCount();
        if (childCount == 0) {
            throw new IllegalStateException("Content view has no children. Provide root view explicitly");
        }
        if (childCount != 1) {
            throw new IllegalStateException("More than one child view found in Activity content view");
        }
        View childAt = viewGroup.getChildAt(0);
        Intrinsics.checkNotNullExpressionValue(childAt, "contentView.getChildAt(0)");
        return childAt;
    }

    /* renamed from: b */
    public static final View m52596b(DialogInterfaceOnCancelListenerC2066k getRootView, int i11) {
        Intrinsics.checkNotNullParameter(getRootView, "$this$getRootView");
        Dialog dialogM9958S4 = getRootView.m9958S4();
        if (dialogM9958S4 == null) {
            throw new IllegalStateException("DialogFragment doesn't have dialog. Use viewBinding delegate after onCreateDialog");
        }
        Window window = dialogM9958S4.getWindow();
        if (window == null) {
            throw new IllegalStateException("Fragment's Dialog has no window");
        }
        View decorView = window.getDecorView();
        if (i11 != 0) {
            decorView = ViewCompat.m7298w0(decorView, i11);
            Intrinsics.checkNotNullExpressionValue(decorView, "ViewCompat.requireViewById(this, id)");
        } else {
            Intrinsics.checkNotNullExpressionValue(decorView, "this");
        }
        Intrinsics.checkNotNullExpressionValue(decorView, "with(window.decorView) {…indingRootId) else this }");
        return decorView;
    }
}
