package com.alibaba.aliexpress.tile.bricks.core.widget.container;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.tile.bricks.core.pojo.Section;
import com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView;
import com.alibaba.aliexpress.tile.bricks.core.widget.C4127c;
import com.alibaba.fastjson.JSONObject;
import p243g8.AbstractC14776c;
import p243g8.AbstractC14778e;
import p412m8.AbstractC19052c;
import p412m8.AbstractC19054e;

/* loaded from: classes4.dex */
public class OnePlusNSectionView extends BaseSectionView {
    public static final String TAG = "ae.section.common.oneplusn";
    int itemSpace;
    FrameLayout mainContainer;
    LinearLayout subContainer;

    public OnePlusNSectionView(Context context) {
        super(context);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public void addChildView(int i11, BaseAreaView baseAreaView, C4127c c4127c) {
        if (baseAreaView == null || i11 < 0) {
            return;
        }
        if (i11 == 0) {
            this.mainContainer.addView(baseAreaView);
        } else {
            this.subContainer.addView(baseAreaView, i11 - 1);
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public int calculateItemWidth(int i11) {
        int iM17359e;
        if (i11 == 0) {
            if (this.mLayoutAttributes.m17359e() <= 0) {
                return -2;
            }
            iM17359e = (((this.mLayoutAttributes.m17359e() - this.mLayoutAttributes.m17361h()) - this.itemSpace) / 3) * 2;
        } else {
            if (this.mLayoutAttributes.m17359e() <= 0) {
                return -2;
            }
            iM17359e = ((this.mLayoutAttributes.m17359e() - this.mLayoutAttributes.m17361h()) - this.itemSpace) / 3;
        }
        return (int) (iM17359e + 0.5f);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public void clearBeforeAddChildView() {
        this.mainContainer.removeAllViews();
        this.subContainer.removeAllViews();
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public void measureChildAttributes(@NonNull BaseAreaView baseAreaView, int i11, @Nullable C4127c c4127c, boolean z11) {
        C4127c c4127cM17353r = C4127c.m17353r(c4127c);
        JSONObject style = baseAreaView.getArea().getStyle();
        C4127c.m17354s(c4127cM17353r, baseAreaView, style);
        C4127c.m17355u(c4127cM17353r, baseAreaView, style);
        int iCalculateItemWidth = calculateItemWidth(i11);
        int iM61096g = AbstractC19054e.m61096g(getContext(), style, "width", iCalculateItemWidth, iCalculateItemWidth);
        int iM61096g2 = AbstractC19054e.m61096g(getContext(), style, "height", -2, -2);
        if (iM61096g != -1 || iCalculateItemWidth <= 0) {
            iCalculateItemWidth = iM61096g;
        }
        if (iCalculateItemWidth > 0) {
            iCalculateItemWidth -= c4127cM17353r.m17360f();
        }
        if (iM61096g2 > 0) {
            iM61096g2 -= c4127cM17353r.m17362j();
        }
        float fM61094e = AbstractC19054e.m61094e(style, "aspect-ratio", Float.NaN);
        if (!Float.isNaN(fM61094e) && iM61096g2 == -2) {
            iM61096g2 = (int) ((iCalculateItemWidth / fM61094e) + 0.5f);
        }
        c4127cM17353r.m17369w(iCalculateItemWidth);
        c4127cM17353r.m17371y(iCalculateItemWidth);
        c4127cM17353r.m17368v(iM61096g2);
        c4127cM17353r.m17370x(iM61096g2);
        super.measureChildAttributes(baseAreaView, i11, c4127cM17353r, z11);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public ViewGroup onInflateView(LayoutInflater layoutInflater) {
        LinearLayout linearLayout = (LinearLayout) View.inflate(getContext(), AbstractC14778e.f43695c, null);
        FrameLayout frameLayout = (FrameLayout) linearLayout.findViewById(AbstractC14776c.f43683b);
        this.mainContainer = frameLayout;
        frameLayout.setClipToPadding(false);
        LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(AbstractC14776c.f43684c);
        this.subContainer = linearLayout2;
        linearLayout2.setClipToPadding(false);
        return linearLayout;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView, com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void onMeasureAttribute(C4127c c4127c, boolean z11) {
        T t11 = this.mArea;
        if (t11 != 0 && ((Section) t11).style != null) {
            this.itemSpace = AbstractC19052c.m61088b(getContext(), AbstractC19054e.m61093d(((Section) this.mArea).style, "column-gap"), 0);
        }
        super.onMeasureAttribute(c4127c, z11);
    }

    public OnePlusNSectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public OnePlusNSectionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
