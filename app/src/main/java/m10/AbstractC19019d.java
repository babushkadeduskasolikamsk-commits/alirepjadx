package m10;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC1676f;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.p125uc.webview.export.extension.UCCore;
import java.util.List;
import p695w2.AbstractC22626a;

/* renamed from: m10.d */
/* loaded from: classes5.dex */
public abstract class AbstractC19019d extends AbstractC19020e {

    /* renamed from: d */
    public final Rect f55407d;

    /* renamed from: e */
    public final Rect f55408e;

    /* renamed from: f */
    public int f55409f;

    /* renamed from: g */
    public int f55410g;

    public AbstractC19019d() {
        this.f55407d = new Rect();
        this.f55408e = new Rect();
        this.f55409f = 0;
    }

    /* renamed from: R */
    public static int m60988R(int i11) {
        if (i11 == 0) {
            return 8388659;
        }
        return i11;
    }

    @Override // m10.AbstractC19020e
    /* renamed from: J */
    public void mo60989J(CoordinatorLayout coordinatorLayout, View view, int i11) {
        View viewMo37822L = mo37822L(coordinatorLayout.m6513r(view));
        if (viewMo37822L == null) {
            super.mo60989J(coordinatorLayout, view, i11);
            this.f55409f = 0;
            return;
        }
        CoordinatorLayout.C1502e c1502e = (CoordinatorLayout.C1502e) view.getLayoutParams();
        Rect rect = this.f55407d;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c1502e).leftMargin, viewMo37822L.getBottom() + ((ViewGroup.MarginLayoutParams) c1502e).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c1502e).rightMargin, ((coordinatorLayout.getHeight() + viewMo37822L.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c1502e).bottomMargin);
        WindowInsetsCompat lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && ViewCompat.m7203E(coordinatorLayout) && !ViewCompat.m7203E(view)) {
            rect.left += lastWindowInsets.m7464j();
            rect.right -= lastWindowInsets.m7465k();
        }
        Rect rect2 = this.f55408e;
        AbstractC1676f.m7583a(m60988R(c1502e.f5920c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i11);
        int iM60990M = m60990M(viewMo37822L);
        view.layout(rect2.left, rect2.top - iM60990M, rect2.right, rect2.bottom - iM60990M);
        this.f55409f = rect2.top - viewMo37822L.getBottom();
    }

    /* renamed from: L */
    public abstract View mo37822L(List list);

    /* renamed from: M */
    public final int m60990M(View view) {
        if (this.f55410g == 0) {
            return 0;
        }
        float fMo37823N = mo37823N(view);
        int i11 = this.f55410g;
        return AbstractC22626a.m72048c((int) (fMo37823N * i11), 0, i11);
    }

    /* renamed from: N */
    public abstract float mo37823N(View view);

    /* renamed from: O */
    public final int m60991O() {
        return this.f55410g;
    }

    /* renamed from: P */
    public int mo37824P(View view) {
        return view.getMeasuredHeight();
    }

    /* renamed from: Q */
    public final int m60992Q() {
        return this.f55409f;
    }

    /* renamed from: S */
    public final void m60993S(int i11) {
        this.f55410g = i11;
    }

    /* renamed from: T */
    public boolean mo39356T() {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: q */
    public boolean mo6545q(CoordinatorLayout coordinatorLayout, View view, int i11, int i12, int i13, int i14) {
        View viewMo37822L;
        WindowInsetsCompat lastWindowInsets;
        int i15 = view.getLayoutParams().height;
        if ((i15 != -1 && i15 != -2) || (viewMo37822L = mo37822L(coordinatorLayout.m6513r(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i13);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (ViewCompat.m7203E(viewMo37822L) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.m7466l() + lastWindowInsets.m7463i();
        }
        int iMo37824P = size + mo37824P(viewMo37822L);
        int measuredHeight = viewMo37822L.getMeasuredHeight();
        if (mo39356T()) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            iMo37824P -= measuredHeight;
        }
        coordinatorLayout.m6494J(view, i11, i12, View.MeasureSpec.makeMeasureSpec(iMo37824P, i15 == -1 ? UCCore.VERIFY_POLICY_QUICK : Integer.MIN_VALUE), i14);
        return true;
    }

    public AbstractC19019d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55407d = new Rect();
        this.f55408e = new Rect();
        this.f55409f = 0;
    }
}
