package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.p125uc.webview.export.extension.UCCore;
import i20.InterfaceC15295a;
import k10.AbstractC17635c;
import k10.AbstractC17641i;

/* loaded from: classes5.dex */
public class Snackbar extends BaseTransientBottomBar {

    /* renamed from: I */
    public static final int[] f34321I;

    /* renamed from: J */
    public static final int[] f34322J;

    /* renamed from: G */
    public final AccessibilityManager f34323G;

    /* renamed from: H */
    public boolean f34324H;

    @RestrictTo
    public static final class SnackbarLayout extends BaseTransientBottomBar.C11052r {
        public SnackbarLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C11052r, android.widget.FrameLayout, android.view.View
        public void onMeasure(int i11, int i12) {
            super.onMeasure(i11, i12);
            int childCount = getChildCount();
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                if (childAt.getLayoutParams().width == -1) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), UCCore.VERIFY_POLICY_QUICK));
                }
            }
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C11052r, android.view.View
        public /* bridge */ /* synthetic */ void setBackground(@Nullable Drawable drawable) {
            super.setBackground(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C11052r, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundDrawable(@Nullable Drawable drawable) {
            super.setBackgroundDrawable(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C11052r, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
            super.setBackgroundTintList(colorStateList);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C11052r, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
            super.setBackgroundTintMode(mode);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C11052r, android.view.View
        public /* bridge */ /* synthetic */ void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C11052r, android.view.View
        public /* bridge */ /* synthetic */ void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
            super.setOnClickListener(onClickListener);
        }
    }

    static {
        int i11 = AbstractC17635c.f50863c0;
        f34321I = new int[]{i11};
        f34322J = new int[]{i11, AbstractC17635c.f50867e0};
    }

    public Snackbar(Context context, ViewGroup viewGroup, View view, InterfaceC15295a interfaceC15295a) {
        super(context, viewGroup, view, interfaceC15295a);
        this.f34323G = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    /* renamed from: e0 */
    public static /* synthetic */ void m39839e0(Snackbar snackbar, View.OnClickListener onClickListener, View view) {
        snackbar.getClass();
        onClickListener.onClick(view);
        snackbar.m39825y(1);
    }

    /* renamed from: f0 */
    public static ViewGroup m39840f0(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            if (view != null) {
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }

    /* renamed from: j0 */
    public static boolean m39841j0(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f34322J);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        return (resourceId == -1 || resourceId2 == -1) ? false : true;
    }

    /* renamed from: k0 */
    public static Snackbar m39842k0(View view, CharSequence charSequence, int i11) {
        return m39843l0(null, view, charSequence, i11);
    }

    /* renamed from: l0 */
    public static Snackbar m39843l0(Context context, View view, CharSequence charSequence, int i11) {
        ViewGroup viewGroupM39840f0 = m39840f0(view);
        if (viewGroupM39840f0 == null) {
            throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
        }
        if (context == null) {
            context = viewGroupM39840f0.getContext();
        }
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) LayoutInflater.from(context).inflate(m39841j0(context) ? AbstractC17641i.f51119C : AbstractC17641i.f51130d, viewGroupM39840f0, false);
        Snackbar snackbar = new Snackbar(context, viewGroupM39840f0, snackbarContentLayout, snackbarContentLayout);
        snackbar.m39848n0(charSequence);
        snackbar.m39809S(i11);
        return snackbar;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: B */
    public int mo39792B() {
        int iMo39792B = super.mo39792B();
        if (iMo39792B == -2) {
            return -2;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return this.f34323G.getRecommendedTimeoutMillis(iMo39792B, (this.f34324H ? 4 : 0) | 3);
        }
        if (this.f34324H && this.f34323G.isTouchExplorationEnabled()) {
            return -2;
        }
        return iMo39792B;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: W */
    public void mo39813W() {
        super.mo39813W();
    }

    /* renamed from: g0 */
    public final Button m39844g0() {
        return m39845h0().getActionView();
    }

    /* renamed from: h0 */
    public final SnackbarContentLayout m39845h0() {
        return (SnackbarContentLayout) this.f34270i.getChildAt(0);
    }

    /* renamed from: i0 */
    public final TextView m39846i0() {
        return m39845h0().getMessageView();
    }

    /* renamed from: m0 */
    public Snackbar m39847m0(CharSequence charSequence, final View.OnClickListener onClickListener) {
        Button buttonM39844g0 = m39844g0();
        if (TextUtils.isEmpty(charSequence) || onClickListener == null) {
            buttonM39844g0.setVisibility(8);
            buttonM39844g0.setOnClickListener(null);
            this.f34324H = false;
            return this;
        }
        this.f34324H = true;
        buttonM39844g0.setVisibility(0);
        buttonM39844g0.setText(charSequence);
        buttonM39844g0.setOnClickListener(new View.OnClickListener() { // from class: i20.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Snackbar.m39839e0(this.f45237a, onClickListener, view);
            }
        });
        return this;
    }

    /* renamed from: n0 */
    public Snackbar m39848n0(CharSequence charSequence) {
        m39846i0().setText(charSequence);
        return this;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: x */
    public void mo39824x() {
        super.mo39824x();
    }
}
