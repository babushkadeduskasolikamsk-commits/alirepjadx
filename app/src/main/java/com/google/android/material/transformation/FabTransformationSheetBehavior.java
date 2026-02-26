package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.transformation.FabTransformationBehavior;
import java.util.HashMap;
import java.util.Map;
import k10.AbstractC17634b;
import l10.C18840g;
import l10.C18842i;

@Deprecated
/* loaded from: classes5.dex */
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: i */
    public Map f34763i;

    public FabTransformationSheetBehavior() {
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    /* renamed from: L */
    public boolean mo40362L(View view, View view2, boolean z11, boolean z12) {
        m40383f0(view2, z11);
        return super.mo40362L(view, view2, z11, z12);
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    /* renamed from: d0 */
    public FabTransformationBehavior.C11122b mo40380d0(Context context, boolean z11) {
        int i11 = z11 ? AbstractC17634b.f50831h : AbstractC17634b.f50830g;
        FabTransformationBehavior.C11122b c11122b = new FabTransformationBehavior.C11122b();
        c11122b.f34756a = C18840g.m60546d(context, i11);
        c11122b.f34757b = new C18842i(17, 0.0f, 0.0f);
        return c11122b;
    }

    /* renamed from: f0 */
    public final void m40383f0(View view, boolean z11) {
        ViewParent parent = view.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z11) {
                this.f34763i = new HashMap(childCount);
            }
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = coordinatorLayout.getChildAt(i11);
                boolean z12 = (childAt.getLayoutParams() instanceof CoordinatorLayout.C1502e) && (((CoordinatorLayout.C1502e) childAt.getLayoutParams()).m6560f() instanceof FabTransformationScrimBehavior);
                if (childAt != view && !z12) {
                    if (z11) {
                        this.f34763i.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        ViewCompat.m7220M0(childAt, 4);
                    } else {
                        Map map = this.f34763i;
                        if (map != null && map.containsKey(childAt)) {
                            ViewCompat.m7220M0(childAt, ((Integer) this.f34763i.get(childAt)).intValue());
                        }
                    }
                }
            }
            if (z11) {
                return;
            }
            this.f34763i = null;
        }
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
