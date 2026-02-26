package com.alibaba.aliexpress.tile.bricks.core.widget.container;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import ba.C3338b;
import com.alibaba.aliexpress.tile.bricks.core.pojo.Section;
import com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView;
import com.alibaba.aliexpress.tile.bricks.core.widget.C4127c;
import p412m8.AbstractC19052c;
import p412m8.AbstractC19054e;

/* loaded from: classes4.dex */
public class LinearSectionView extends BaseSectionView {
    LinearLayout ll_container;
    protected int mItemGap;

    public LinearSectionView(Context context) {
        super(context);
        this.mItemGap = -1;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public int generateDefaultChildWidth(BaseAreaView baseAreaView) {
        return super.generateDefaultChildWidth(baseAreaView);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public void measureChildAttributes(@NonNull BaseAreaView baseAreaView, int i11, C4127c c4127c, boolean z11) {
        super.measureChildAttributes(baseAreaView, i11, c4127c, z11);
        if (this.mItemGap >= 0 && baseAreaView.mLayoutAttributes != null) {
            T t11 = this.mArea;
            if (((Section) t11).tiles == null || ((Section) t11).tiles.size() <= 0 || i11 >= ((Section) this.mArea).tiles.size() - 1) {
                return;
            }
            baseAreaView.mLayoutAttributes.f14091i = this.mItemGap;
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public ViewGroup onInflateView(LayoutInflater layoutInflater) {
        C3338b c3338b = new C3338b(getContext());
        this.ll_container = c3338b;
        c3338b.setOrientation(1);
        this.ll_container.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.ll_container.setGravity(8388611);
        this.ll_container.setClipToPadding(false);
        return this.ll_container;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView, com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void onMeasureAttribute(C4127c c4127c, boolean z11) {
        if (this.mArea != 0) {
            this.mItemGap = AbstractC19052c.m61088b(getContext(), AbstractC19054e.m61093d(((Section) this.mArea).style, "column-gap"), -1);
        }
        super.onMeasureAttribute(c4127c, z11);
    }

    public LinearSectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mItemGap = -1;
    }

    public LinearSectionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.mItemGap = -1;
    }
}
