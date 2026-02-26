package com.alibaba.aliexpress.tile.bricks.core.widget.floorv1;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.view.ViewCompat;
import com.alibaba.aliexpress.tile.bricks.core.FloorOperationCallback;
import com.alibaba.aliexpress.tile.bricks.core.pojo.FloorV1;
import com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView;
import com.alibaba.aliexpress.tile.bricks.core.widget.C4127c;
import p325j8.AbstractC17447a;

@Deprecated
/* loaded from: classes4.dex */
public abstract class BaseFloorV1View extends BaseAreaView<FloorV1> implements View.OnClickListener {
    FloorOperationCallback mFloorOperationCallbackCompat;

    public BaseFloorV1View(Context context) {
        super(context);
        clearCardStyle();
    }

    public abstract void bindData(FloorV1 floorV1);

    public void bindFloor(FloorV1 floorV1) {
        this.mArea = floorV1;
        bindData(floorV1);
    }

    public void clearCardStyle() {
        setUseCompatPadding(false);
        setPreventCornerOverlap(false);
        setCardElevation(0.0f);
        setMaxCardElevation(0.0f);
        setRadius(0.0f);
        setContentPadding(0, 0, 0, 0);
        ViewCompat.m7206F0(this, null);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    @NonNull
    public View getContainerView() {
        return this;
    }

    public FloorV1 getFloor() {
        return getArea();
    }

    public FloorOperationCallback getFloorOpCallback() {
        return null;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public boolean handleClick(View view, AbstractC17447a abstractC17447a) {
        return false;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public boolean handleLongClick(View view, AbstractC17447a abstractC17447a) {
        return false;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void init() {
    }

    public boolean isExpandable() {
        T t11 = this.mArea;
        if (t11 == 0 || ((FloorV1) t11).controls == null || ((FloorV1) t11).controls.foldingEnabled == null) {
            return true;
        }
        return ((FloorV1) t11).controls.foldingEnabled.equals("1");
    }

    public boolean isExpanded() {
        return false;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void onMeasureAttribute(C4127c c4127c, boolean z11) {
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void postBind() {
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void preBind(FloorV1 floorV1, int i11, int i12, boolean z11) {
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void renderStyle(FloorV1 floorV1) {
    }

    public void setFloorOpCallback(FloorOperationCallback floorOperationCallback) {
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void bindDataItSelf(FloorV1 floorV1) {
        bindFloor(floorV1);
    }

    public BaseFloorV1View(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        clearCardStyle();
    }

    public BaseFloorV1View(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        clearCardStyle();
    }

    public void clearCardStyle(CardView cardView) {
        cardView.setUseCompatPadding(false);
        cardView.setPreventCornerOverlap(false);
        cardView.setCardElevation(0.0f);
        cardView.setMaxCardElevation(0.0f);
        cardView.setRadius(0.0f);
        cardView.setContentPadding(0, 0, 0, 0);
        ViewCompat.m7206F0(cardView, null);
    }
}
