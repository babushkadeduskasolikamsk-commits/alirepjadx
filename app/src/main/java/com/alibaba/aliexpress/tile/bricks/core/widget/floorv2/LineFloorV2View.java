package com.alibaba.aliexpress.tile.bricks.core.widget.floorv2;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;

/* loaded from: classes4.dex */
public class LineFloorV2View extends BaseFloorV2View {
    public static final String TAG = "ae.tile.common.line";

    public LineFloorV2View(Context context) {
        this(context, null);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.floorv2.BaseFloorV2View
    public View onInflateView(LayoutInflater layoutInflater) {
        return null;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView, androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode == 1073741824) {
            setMeasuredDimension(size2, size);
        }
    }

    public LineFloorV2View(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LineFloorV2View(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
