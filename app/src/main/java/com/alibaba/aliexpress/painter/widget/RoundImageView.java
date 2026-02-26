package com.alibaba.aliexpress.painter.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.image.shape.PainterShapeType;

/* loaded from: classes4.dex */
public class RoundImageView extends RemoteImageView {
    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView
    /* renamed from: g */
    public PainterScaleType mo17332g(int i11) {
        PainterScaleType painterScaleTypeMo17332g = super.mo17332g(i11);
        return painterScaleTypeMo17332g == PainterScaleType.NONE ? PainterScaleType.CENTER_CROP : painterScaleTypeMo17332g;
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView
    /* renamed from: h */
    public PainterShapeType mo17333h(int i11) {
        return PainterShapeType.CIRCLE;
    }
}
