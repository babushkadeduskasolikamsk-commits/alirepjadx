package com.alibaba.aliexpress.tile.bricks.core.widget.floorv2;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.alibaba.aliexpress.tile.bricks.core.pojo.Area;
import com.alibaba.aliexpress.tile.bricks.core.pojo.FloorV2;
import com.alibaba.felin.optional.draweetext.DraweeTextView;
import com.p125uc.webview.export.extension.UCExtension;
import p412m8.AbstractC19050a;

/* loaded from: classes4.dex */
public class SimpleTextFloorV2 extends BaseFloorV2View {
    public static final String TAG = "ae.tile.common.text";
    DraweeTextView textView;

    public SimpleTextFloorV2(Context context) {
        super(context);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public boolean extShouldHostExist(Area area) {
        if ((area instanceof FloorV2) && area.getStyle() != null && ((FloorV2) area).fields == null) {
            return (area.getStyle().get("width") == null && area.getStyle().get("height") == null && area.getStyle().get("aspect-ratio") == null) ? false : true;
        }
        return false;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public boolean isBindFieldWithAnnotation() {
        return false;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.floorv2.BaseFloorV2View
    public View onInflateView(LayoutInflater layoutInflater) {
        DraweeTextView draweeTextView = new DraweeTextView(getContext());
        this.textView = draweeTextView;
        draweeTextView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
        this.textView.setTextSize(AbstractC19050a.m61076b(getContext(), 12.0f));
        this.textView.setTextColor(UCExtension.EXTEND_INPUT_TYPE_MASK);
        setFieldViewIndex(this.textView, 0);
        return this.textView;
    }

    public SimpleTextFloorV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void bindDataToView(FloorV2 floorV2) {
        super.bindDataToView((SimpleTextFloorV2) floorV2);
    }

    public SimpleTextFloorV2(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
