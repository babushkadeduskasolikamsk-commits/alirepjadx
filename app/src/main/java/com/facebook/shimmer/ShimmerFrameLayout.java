package com.facebook.shimmer;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.facebook.shimmer.Shimmer;
import gw.AbstractC14973a;

/* loaded from: classes4.dex */
public class ShimmerFrameLayout extends FrameLayout {

    /* renamed from: a */
    public final Paint f26516a;

    /* renamed from: b */
    public final C8547a f26517b;

    /* renamed from: c */
    public boolean f26518c;

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26516a = new Paint();
        this.f26517b = new C8547a();
        this.f26518c = true;
        m32384a(context, attributeSet);
    }

    /* renamed from: a */
    public final void m32384a(Context context, AttributeSet attributeSet) {
        setWillNotDraw(false);
        this.f26517b.setCallback(this);
        if (attributeSet == null) {
            m32385b(new Shimmer.C8544a().m32361a());
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC14973a.f44259a, 0, 0);
        try {
            m32385b(((typedArrayObtainStyledAttributes.hasValue(AbstractC14973a.f44264f) && typedArrayObtainStyledAttributes.getBoolean(AbstractC14973a.f44264f, false)) ? new Shimmer.C8546c() : new Shimmer.C8544a()).mo32362c(typedArrayObtainStyledAttributes).m32361a());
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* renamed from: b */
    public ShimmerFrameLayout m32385b(Shimmer shimmer) {
        this.f26517b.setShimmer(shimmer);
        if (shimmer == null || !shimmer.f26508o) {
            setLayerType(0, null);
            return this;
        }
        setLayerType(2, this.f26516a);
        return this;
    }

    /* renamed from: c */
    public void m32386c() {
        this.f26517b.m32390d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f26518c) {
            this.f26517b.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f26517b.m32388b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m32386c();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f26517b.setBounds(0, 0, getWidth(), getHeight());
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f26517b;
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f26516a = new Paint();
        this.f26517b = new C8547a();
        this.f26518c = true;
        m32384a(context, attributeSet);
    }
}
