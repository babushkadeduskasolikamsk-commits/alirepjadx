package com.alibaba.felin.core.progress.horizontal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.Nullable;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class HorizonProgressBar extends ProgressBar {

    /* renamed from: a */
    public C4331b f14918a;

    /* renamed from: com.alibaba.felin.core.progress.horizontal.HorizonProgressBar$b */
    public static class C4331b {

        /* renamed from: a */
        public boolean f14919a;

        /* renamed from: b */
        public ColorStateList f14920b;

        /* renamed from: c */
        public boolean f14921c;

        /* renamed from: d */
        public PorterDuff.Mode f14922d;

        public C4331b() {
        }
    }

    public HorizonProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14918a = new C4331b();
        m18243e(context, attributeSet, 0, 0);
    }

    /* renamed from: a */
    public final void m18239a() {
        Drawable progressDrawable;
        C4331b c4331b = this.f14918a;
        if ((c4331b.f14919a || c4331b.f14921c) && (progressDrawable = getProgressDrawable()) != null) {
            m18242d(progressDrawable, this.f14918a);
        }
    }

    /* renamed from: b */
    public final void m18240b() {
        Drawable indeterminateDrawable;
        C4331b c4331b = this.f14918a;
        if ((c4331b.f14919a || c4331b.f14921c) && (indeterminateDrawable = getIndeterminateDrawable()) != null) {
            m18242d(indeterminateDrawable, this.f14918a);
        }
    }

    /* renamed from: c */
    public final void m18241c() {
        m18239a();
        m18240b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public final void m18242d(Drawable drawable, C4331b c4331b) {
        boolean z11 = c4331b.f14919a;
        if (z11 || c4331b.f14921c) {
            if (z11) {
                if (drawable instanceof InterfaceC4346o) {
                    ((InterfaceC4346o) drawable).setTintList(c4331b.f14920b);
                } else {
                    drawable.setTintList(c4331b.f14920b);
                }
            }
            if (c4331b.f14921c) {
                if (drawable instanceof InterfaceC4346o) {
                    ((InterfaceC4346o) drawable).setTintMode(c4331b.f14922d);
                } else {
                    drawable.setTintMode(c4331b.f14922d);
                }
            }
            if (drawable.isStateful()) {
                drawable.setState(getDrawableState());
            }
        }
    }

    /* renamed from: e */
    public final void m18243e(Context context, AttributeSet attributeSet, int i11, int i12) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64538J3, i11, i12);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64550L3, false);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64568O3, false);
        boolean z13 = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64556M3, true);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC21819l.f64544K3)) {
            this.f14918a.f14920b = typedArrayObtainStyledAttributes.getColorStateList(AbstractC21819l.f64544K3);
            this.f14918a.f14919a = true;
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC21819l.f64562N3)) {
            this.f14918a.f14922d = AbstractC4345n.m18259c(typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64562N3, -1), null);
            this.f14918a.f14921c = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (isIndeterminate() || z11) {
            setIndeterminateDrawable(new IndeterminateHorizontalProgressDrawable(context));
        }
        if (!isIndeterminate() || z11) {
            setProgressDrawable(new C4333b(context));
        }
        setUseIntrinsicPadding(z12);
        setShowPathway(z13);
    }

    public Drawable getDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public ColorStateList getProgressTintList() {
        return this.f14918a.f14920b;
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public PorterDuff.Mode getProgressTintMode() {
        return this.f14918a.f14922d;
    }

    public boolean getShowPathway() {
        Object drawable = getDrawable();
        if (drawable instanceof InterfaceC4343l) {
            return ((InterfaceC4343l) drawable).getShowTrack();
        }
        return false;
    }

    public boolean getUseIntrinsicPadding() {
        Object drawable = getDrawable();
        if (drawable instanceof InterfaceC4339h) {
            return ((InterfaceC4339h) drawable).getUseIntrinsicPadding();
        }
        throw new IllegalStateException("Drawable does not implement IntrinsicPaddingDrawable");
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        super.setIndeterminateDrawable(drawable);
        if (this.f14918a != null) {
            m18240b();
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        super.setProgressDrawable(drawable);
        if (this.f14918a != null) {
            m18239a();
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgressTintList(@Nullable ColorStateList colorStateList) {
        C4331b c4331b = this.f14918a;
        c4331b.f14920b = colorStateList;
        c4331b.f14919a = true;
        m18241c();
    }

    @Override // android.widget.ProgressBar
    public void setProgressTintMode(@Nullable PorterDuff.Mode mode) {
        C4331b c4331b = this.f14918a;
        c4331b.f14922d = mode;
        c4331b.f14921c = true;
        m18241c();
    }

    public void setShowPathway(boolean z11) {
        Object drawable = getDrawable();
        if (drawable instanceof InterfaceC4343l) {
            ((InterfaceC4343l) drawable).setShowTrack(z11);
        } else if (z11) {
            throw new IllegalStateException("Drawable does not implement ShowTrackDrawable");
        }
    }

    public void setUseIntrinsicPadding(boolean z11) {
        Object drawable = getDrawable();
        if (!(drawable instanceof InterfaceC4339h)) {
            throw new IllegalStateException("Drawable does not implement IntrinsicPaddingDrawable");
        }
        ((InterfaceC4339h) drawable).setUseIntrinsicPadding(z11);
    }

    public HorizonProgressBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14918a = new C4331b();
        m18243e(context, attributeSet, i11, 0);
    }
}
