package com.alibaba.felin.core.viewgroup;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ScrollView;
import androidx.core.view.ViewCompat;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class FelinScrimInsetsScrollView extends ScrollView {

    /* renamed from: a */
    public Drawable f15294a;

    /* renamed from: b */
    public Rect f15295b;

    /* renamed from: c */
    public Rect f15296c;

    /* renamed from: com.alibaba.felin.core.viewgroup.FelinScrimInsetsScrollView$a */
    public interface InterfaceC4394a {
    }

    public FelinScrimInsetsScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15296c = new Rect();
        m18409a(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m18409a(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64744p2, i11, 0);
        if (typedArrayObtainStyledAttributes == null) {
            return;
        }
        this.f15294a = typedArrayObtainStyledAttributes.getDrawable(AbstractC21819l.f64751q2);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(true);
    }

    @Override // android.widget.ScrollView, android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f15295b == null || this.f15294a == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        this.f15296c.set(0, 0, width, this.f15295b.top);
        this.f15294a.setBounds(this.f15296c);
        this.f15294a.draw(canvas);
        this.f15296c.set(0, height - this.f15295b.bottom, width, height);
        this.f15294a.setBounds(this.f15296c);
        this.f15294a.draw(canvas);
        Rect rect = this.f15296c;
        Rect rect2 = this.f15295b;
        rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
        this.f15294a.setBounds(this.f15296c);
        this.f15294a.draw(canvas);
        Rect rect3 = this.f15296c;
        Rect rect4 = this.f15295b;
        rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
        this.f15294a.setBounds(this.f15296c);
        this.f15294a.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        this.f15295b = new Rect(rect);
        setWillNotDraw(this.f15294a == null);
        ViewCompat.m7284p0(this);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f15294a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f15294a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setOnInsetsCallback(InterfaceC4394a interfaceC4394a) {
    }

    public FelinScrimInsetsScrollView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15296c = new Rect();
        m18409a(context, attributeSet, i11);
    }
}
