package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import k10.AbstractC17644l;
import k10.AbstractC17645m;

@RestrictTo
/* loaded from: classes5.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {

    /* renamed from: a */
    public Drawable f33630a;

    /* renamed from: b */
    public Rect f33631b;

    /* renamed from: c */
    public Rect f33632c;

    /* renamed from: d */
    public boolean f33633d;

    /* renamed from: e */
    public boolean f33634e;

    /* renamed from: f */
    public boolean f33635f;

    /* renamed from: g */
    public boolean f33636g;

    /* renamed from: com.google.android.material.internal.ScrimInsetsFrameLayout$a */
    public class C10936a implements InterfaceC1706u {
        public C10936a() {
        }

        @Override // androidx.core.view.InterfaceC1706u
        /* renamed from: x0 */
        public WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
            if (scrimInsetsFrameLayout.f33631b == null) {
                scrimInsetsFrameLayout.f33631b = new Rect();
            }
            ScrimInsetsFrameLayout.this.f33631b.set(windowInsetsCompat.m7464j(), windowInsetsCompat.m7466l(), windowInsetsCompat.m7465k(), windowInsetsCompat.m7463i());
            ScrimInsetsFrameLayout.this.mo38967e(windowInsetsCompat);
            ScrimInsetsFrameLayout.this.setWillNotDraw(!windowInsetsCompat.m7467m() || ScrimInsetsFrameLayout.this.f33630a == null);
            ViewCompat.m7284p0(ScrimInsetsFrameLayout.this);
            return windowInsetsCompat.m7457c();
        }
    }

    public ScrimInsetsFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f33632c = new Rect();
        this.f33633d = true;
        this.f33634e = true;
        this.f33635f = true;
        this.f33636g = true;
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context, attributeSet, AbstractC17645m.f51785m8, i11, AbstractC17644l.f51238o, new int[0]);
        this.f33630a = typedArrayM39242i.getDrawable(AbstractC17645m.f51799n8);
        typedArrayM39242i.recycle();
        setWillNotDraw(true);
        ViewCompat.m7230R0(this, new C10936a());
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f33631b == null || this.f33630a == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.f33633d) {
            this.f33632c.set(0, 0, width, this.f33631b.top);
            this.f33630a.setBounds(this.f33632c);
            this.f33630a.draw(canvas);
        }
        if (this.f33634e) {
            this.f33632c.set(0, height - this.f33631b.bottom, width, height);
            this.f33630a.setBounds(this.f33632c);
            this.f33630a.draw(canvas);
        }
        if (this.f33635f) {
            Rect rect = this.f33632c;
            Rect rect2 = this.f33631b;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.f33630a.setBounds(this.f33632c);
            this.f33630a.draw(canvas);
        }
        if (this.f33636g) {
            Rect rect3 = this.f33632c;
            Rect rect4 = this.f33631b;
            rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
            this.f33630a.setBounds(this.f33632c);
            this.f33630a.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    /* renamed from: e */
    public void mo38967e(WindowInsetsCompat windowInsetsCompat) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f33630a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f33630a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z11) {
        this.f33634e = z11;
    }

    public void setDrawLeftInsetForeground(boolean z11) {
        this.f33635f = z11;
    }

    public void setDrawRightInsetForeground(boolean z11) {
        this.f33636g = z11;
    }

    public void setDrawTopInsetForeground(boolean z11) {
        this.f33633d = z11;
    }

    public void setScrimInsetForeground(@Nullable Drawable drawable) {
        this.f33630a = drawable;
    }
}
