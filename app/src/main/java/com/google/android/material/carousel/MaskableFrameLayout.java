package com.google.android.material.carousel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.google.android.material.carousel.MaskableFrameLayout;
import com.google.android.material.shape.C11020a;
import g20.AbstractC14706o;
import g20.C14692a;
import g20.C14694c;
import g20.InterfaceC14695d;
import g20.InterfaceC14705n;
import l10.AbstractC18834a;
import p10.AbstractC20008a;
import p695w2.AbstractC22626a;
import r10.InterfaceC20610g;
import r10.InterfaceC20614k;

/* loaded from: classes5.dex */
public class MaskableFrameLayout extends FrameLayout implements InterfaceC20610g, InterfaceC14705n {

    /* renamed from: a */
    public float f33077a;

    /* renamed from: b */
    public final RectF f33078b;

    /* renamed from: c */
    public C11020a f33079c;

    /* renamed from: d */
    public final AbstractC14706o f33080d;

    /* renamed from: e */
    public Boolean f33081e;

    public MaskableFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f33077a = -1.0f;
        this.f33078b = new RectF();
        this.f33080d = AbstractC14706o.m51803a(this);
        this.f33081e = null;
        setShapeAppearanceModel(C11020a.m39498f(context, attributeSet, i11, 0, 0).m39541m());
    }

    /* renamed from: a */
    public static /* synthetic */ InterfaceC14695d m38396a(InterfaceC14695d interfaceC14695d) {
        return interfaceC14695d instanceof C14692a ? C14694c.m51791b((C14692a) interfaceC14695d) : interfaceC14695d;
    }

    /* renamed from: c */
    public final void m38398c() {
        this.f33080d.m51808f(this, this.f33078b);
    }

    /* renamed from: d */
    public final void m38399d() {
        if (this.f33077a != -1.0f) {
            float fM60535b = AbstractC18834a.m60535b(0.0f, getWidth() / 2.0f, 0.0f, 1.0f, this.f33077a);
            setMaskRectF(new RectF(fM60535b, 0.0f, getWidth() - fM60535b, getHeight()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.f33080d.m51807e(canvas, new AbstractC20008a.a() { // from class: r10.i
            @Override // p10.AbstractC20008a.a
            /* renamed from: a */
            public final void mo39304a(Canvas canvas2) {
                super/*android.widget.FrameLayout*/.dispatchDraw(canvas2);
            }
        });
    }

    @Override // android.view.View
    public void getFocusedRect(Rect rect) {
        RectF rectF = this.f33078b;
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    @NonNull
    public RectF getMaskRectF() {
        return this.f33078b;
    }

    @Deprecated
    public float getMaskXPercentage() {
        return this.f33077a;
    }

    @Override // g20.InterfaceC14705n
    @NonNull
    public C11020a getShapeAppearanceModel() {
        return this.f33079c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Boolean bool = this.f33081e;
        if (bool != null) {
            this.f33080d.m51810h(this, bool.booleanValue());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.f33081e = Boolean.valueOf(this.f33080d.m51805c());
        this.f33080d.m51810h(this, true);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (this.f33077a != -1.0f) {
            m38399d();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f33078b.isEmpty() && motionEvent.getAction() == 0) {
            if (!this.f33078b.contains(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @RestrictTo
    @VisibleForTesting
    public void setForceCompatClipping(boolean z11) {
        this.f33080d.m51810h(this, z11);
    }

    @Override // r10.InterfaceC20610g
    public void setMaskRectF(@NonNull RectF rectF) {
        this.f33078b.set(rectF);
        m38398c();
    }

    @Deprecated
    public void setMaskXPercentage(float f11) {
        float fM72047b = AbstractC22626a.m72047b(f11, 0.0f, 1.0f);
        if (this.f33077a != fM72047b) {
            this.f33077a = fM72047b;
            m38399d();
        }
    }

    @Override // g20.InterfaceC14705n
    public void setShapeAppearanceModel(@NonNull C11020a c11020a) {
        C11020a c11020aM39517y = c11020a.m39517y(new C11020a.c() { // from class: r10.h
            @Override // com.google.android.material.shape.C11020a.c
            /* renamed from: a */
            public final InterfaceC14695d mo39492a(InterfaceC14695d interfaceC14695d) {
                return MaskableFrameLayout.m38396a(interfaceC14695d);
            }
        });
        this.f33079c = c11020aM39517y;
        this.f33080d.m51809g(this, c11020aM39517y);
    }

    public void setOnMaskChangedListener(@Nullable InterfaceC20614k interfaceC20614k) {
    }
}
