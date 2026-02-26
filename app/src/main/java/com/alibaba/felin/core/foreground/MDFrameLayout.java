package com.alibaba.felin.core.foreground;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alibaba.felin.core.foreground.AbstractC4294a;
import com.alibaba.wireless.security.SecExceptionCode;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class MDFrameLayout extends FrameLayout {
    public MDFrameLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64689h3);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC21819l.f64696i3);
        typedArrayObtainStyledAttributes.recycle();
        if (drawable != null) {
            setForeground(drawable);
            setForegroundGravity(SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C4291a generateDefaultLayoutParams() {
        return new C4291a(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C4291a generateLayoutParams(AttributeSet attributeSet) {
        return new C4291a(getContext(), attributeSet);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C4291a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        AbstractC4294a.m18122a(this, canvas);
    }

    /* renamed from: com.alibaba.felin.core.foreground.MDFrameLayout$a */
    public static class C4291a extends FrameLayout.LayoutParams implements AbstractC4294a.a {

        /* renamed from: a */
        public int f14711a;

        /* renamed from: b */
        public Drawable f14712b;

        public C4291a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64802x4);
            this.f14712b = typedArrayObtainStyledAttributes.getDrawable(AbstractC21819l.f64809y4);
            this.f14711a = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64816z4, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // com.alibaba.felin.core.foreground.AbstractC4294a.a
        /* renamed from: a */
        public Drawable mo18116a() {
            return this.f14712b;
        }

        @Override // com.alibaba.felin.core.foreground.AbstractC4294a.a
        /* renamed from: b */
        public int mo18117b() {
            return this.f14711a;
        }

        public C4291a(int i11, int i12) {
            super(i11, i12);
        }
    }
}
