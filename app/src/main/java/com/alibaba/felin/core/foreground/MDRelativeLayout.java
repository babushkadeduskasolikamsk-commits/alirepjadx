package com.alibaba.felin.core.foreground;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import ba.C3339c;
import com.alibaba.felin.core.foreground.AbstractC4294a;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class MDRelativeLayout extends RelativeLayout {

    /* renamed from: a */
    public C3339c f14716a;

    public MDRelativeLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64689h3);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC21819l.f64696i3);
        typedArrayObtainStyledAttributes.recycle();
        this.f14716a = new C3339c(this, drawable);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C4293a generateDefaultLayoutParams() {
        return new C4293a(-2, -2);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C4293a generateLayoutParams(AttributeSet attributeSet) {
        return new C4293a(getContext(), attributeSet);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C4293a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        C3339c c3339c = this.f14716a;
        if (c3339c != null) {
            c3339c.m15094b(canvas);
        }
        AbstractC4294a.m18122a(this, canvas);
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f11, float f12) {
        super.drawableHotspotChanged(f11, f12);
        C3339c c3339c = this.f14716a;
        if (c3339c != null) {
            c3339c.m15099g(f11, f12);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C3339c c3339c = this.f14716a;
        if (c3339c != null) {
            c3339c.m15095c();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        C3339c c3339c = this.f14716a;
        if (c3339c != null) {
            c3339c.m15093a();
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C3339c c3339c = this.f14716a;
        return (c3339c == null ? null : c3339c.m15096d()) == drawable || super.verifyDrawable(drawable);
    }

    /* renamed from: com.alibaba.felin.core.foreground.MDRelativeLayout$a */
    public static class C4293a extends RelativeLayout.LayoutParams implements AbstractC4294a.a {

        /* renamed from: a */
        public int f14717a;

        /* renamed from: b */
        public Drawable f14718b;

        public C4293a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64802x4);
            this.f14718b = typedArrayObtainStyledAttributes.getDrawable(AbstractC21819l.f64809y4);
            this.f14717a = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64816z4, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // com.alibaba.felin.core.foreground.AbstractC4294a.a
        /* renamed from: a */
        public Drawable mo18116a() {
            return this.f14718b;
        }

        @Override // com.alibaba.felin.core.foreground.AbstractC4294a.a
        /* renamed from: b */
        public int mo18117b() {
            return this.f14717a;
        }

        public C4293a(int i11, int i12) {
            super(i11, i12);
        }
    }
}
