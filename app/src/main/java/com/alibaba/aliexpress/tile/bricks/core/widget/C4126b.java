package com.alibaba.aliexpress.tile.bricks.core.widget;

import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* renamed from: com.alibaba.aliexpress.tile.bricks.core.widget.b */
/* loaded from: classes4.dex */
public class C4126b extends AbstractC4125a {

    /* renamed from: d */
    public final float f14076d;

    /* renamed from: e */
    public final float f14077e;

    /* renamed from: f */
    public float f14078f;

    /* renamed from: g */
    public final float f14079g;

    /* renamed from: h */
    public final float f14080h;

    /* renamed from: i */
    public float f14081i;

    public C4126b(float f11, float f12, ViewPager viewPager) {
        super(viewPager);
        this.f14076d = 0.5f;
        this.f14077e = 1.0f;
        this.f14078f = 1.0f;
        this.f14079g = 0.5f;
        this.f14080h = 1.0f;
        this.f14081i = 1.0f;
        if (f11 < 0.5f) {
            this.f14078f = 0.5f;
        } else if (f11 > 1.0f) {
            this.f14078f = 1.0f;
        } else {
            this.f14078f = f11;
        }
        if (f12 < 0.5f) {
            this.f14081i = 0.5f;
        } else if (f12 > 1.0f) {
            this.f14081i = 1.0f;
        } else {
            this.f14081i = f12;
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.AbstractC4125a
    /* renamed from: f */
    public boolean mo17348f() {
        return (this.f14078f == 1.0f && this.f14081i == 1.0f) ? false : true;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.AbstractC4125a
    /* renamed from: g */
    public void mo17349g(View view, float f11) {
        float fAbs = Math.abs(f11);
        float f12 = this.f14078f;
        if (f12 != 1.0f) {
            view.setScaleY(((f12 - 1.0f) * fAbs) + 1.0f);
        }
        if (this.f14081i != 1.0f) {
            view.setAlpha((fAbs * (-0.5f)) + 1.0f);
        }
    }
}
