package com.alibaba.aliexpress.painter.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.alibaba.aliexpress.painter.image.request.RequestParams;

/* loaded from: classes4.dex */
public class ThumbnailImageView extends RemoteImageView {

    /* renamed from: L */
    public String f14067L;

    /* renamed from: M */
    public boolean f14068M;

    /* renamed from: N */
    public boolean f14069N;

    public ThumbnailImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14067L = "ThumbnailImageView";
        this.f14068M = false;
        this.f14069N = false;
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView
    /* renamed from: d */
    public RequestParams mo17329d(String str) {
        return super.mo17329d(str).m17231R(this.f14068M).m17222I(this.f14069N);
    }

    public boolean getMask() {
        return this.f14069N;
    }

    public boolean getRoundCorner() {
        return this.f14068M;
    }

    public void setMask(boolean z11) {
        this.f14069N = z11;
    }

    public void setRoundCorner(boolean z11) {
        this.f14068M = z11;
    }
}
