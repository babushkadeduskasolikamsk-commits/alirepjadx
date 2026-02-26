package com.aliexpress.aer.home.fusion.column;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ud0.AbstractC22208a;

/* renamed from: com.aliexpress.aer.home.fusion.column.a0 */
/* loaded from: classes.dex */
public final class C5508a0 extends SwipeRefreshLayout {

    /* renamed from: R */
    public boolean f18913R;

    /* renamed from: S */
    public final Lazy f18914S;

    public /* synthetic */ C5508a0(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* renamed from: C */
    public static final HomeVerticalScrollView m22286C(Context context) {
        HomeVerticalScrollView homeVerticalScrollView = new HomeVerticalScrollView(context, null, 2, null);
        homeVerticalScrollView.setId(AbstractC22208a.f65906b);
        return homeVerticalScrollView;
    }

    /* renamed from: D */
    public final void m22287D(boolean z11) {
        if (m13236l() != z11) {
            setRefreshing(z11);
        }
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout
    /* renamed from: d */
    public boolean mo13230d() {
        if (this.f18913R) {
            return super.mo13230d();
        }
        return true;
    }

    @NotNull
    public final HomeVerticalScrollView getScrollView$module_aer_home_fusion_release() {
        return (HomeVerticalScrollView) this.f18914S.getValue();
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        setOnRefreshListener(null);
        super.onDetachedFromWindow();
    }

    public final void setPullToRefreshEnabled(boolean z11) {
        this.f18913R = z11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5508a0(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f18914S = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.home.fusion.column.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5508a0.m22286C(context);
            }
        });
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        addView(getScrollView$module_aer_home_fusion_release());
    }
}
