package rd0;

import android.content.Context;
import android.os.Build;
import android.view.View;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import kotlin.jvm.internal.Intrinsics;
import p364kf.C17759a;
import p598s2.C21374c;

/* renamed from: rd0.e */
/* loaded from: classes6.dex */
public abstract class AbstractC20765e {
    /* renamed from: b */
    public static final void m66493b(View root, final View view, final View view2) {
        Intrinsics.checkNotNullParameter(root, "root");
        ViewCompat.m7230R0(root, new InterfaceC1706u() { // from class: rd0.d
            @Override // androidx.core.view.InterfaceC1706u
            /* renamed from: x0 */
            public final WindowInsetsCompat mo1472x0(View view3, WindowInsetsCompat windowInsetsCompat) {
                return AbstractC20765e.m66495d(view, view2, view3, windowInsetsCompat);
            }
        });
        ViewCompat.m7296v0(root);
    }

    /* renamed from: c */
    public static /* synthetic */ void m66494c(View view, View view2, View view3, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            view2 = null;
        }
        if ((i11 & 4) != 0) {
            view3 = null;
        }
        m66493b(view, view2, view3);
    }

    /* renamed from: d */
    public static final WindowInsetsCompat m66495d(View view, View view2, View view3, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view3, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        C21374c c21374cM7460f = insets.m7460f(WindowInsetsCompat.Type.m7483g());
        Intrinsics.checkNotNullExpressionValue(c21374cM7460f, "getInsets(...)");
        if (view != null) {
            view.setPadding(view.getPaddingLeft(), c21374cM7460f.f63317b, view.getPaddingRight(), view.getPaddingBottom());
        }
        if (view2 != null) {
            view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), c21374cM7460f.f63319d);
        }
        WindowInsetsCompat.C1653b c1653b = new WindowInsetsCompat.C1653b(insets);
        if (view != null) {
            int iM7482f = WindowInsetsCompat.Type.m7482f();
            C21374c c21374c = C21374c.f63315e;
            c1653b.m7486b(iM7482f, c21374c);
            c1653b.m7486b(WindowInsetsCompat.Type.m7477a(), c21374c);
        }
        if (view2 != null) {
            c1653b.m7486b(WindowInsetsCompat.Type.m7481e(), C21374c.f63315e);
        }
        WindowInsetsCompat windowInsetsCompatM7485a = c1653b.m7485a();
        Intrinsics.checkNotNullExpressionValue(windowInsetsCompatM7485a, "build(...)");
        return windowInsetsCompatM7485a;
    }

    /* renamed from: e */
    public static final boolean m66496e(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (C17759a.m57860r()) {
            return true;
        }
        return Build.VERSION.SDK_INT >= 35 && context.getApplicationInfo().targetSdkVersion >= 35;
    }
}
