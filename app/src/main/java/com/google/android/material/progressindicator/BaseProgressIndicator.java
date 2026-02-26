package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import c20.AbstractC3571b;
import c20.AbstractC3575f;
import c20.AbstractC3576g;
import c20.C3570a;
import c20.C3574e;
import c20.C3578i;
import com.google.android.material.internal.AbstractC10968z;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import k10.AbstractC17635c;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import p257h4.AbstractC15033b;
import t10.AbstractC21671a;

/* loaded from: classes5.dex */
public abstract class BaseProgressIndicator extends ProgressBar {

    /* renamed from: o */
    public static final int f33890o = AbstractC17644l.f51218N;

    /* renamed from: a */
    public AbstractC3571b f33891a;

    /* renamed from: b */
    public int f33892b;

    /* renamed from: c */
    public boolean f33893c;

    /* renamed from: d */
    public boolean f33894d;

    /* renamed from: e */
    public final int f33895e;

    /* renamed from: f */
    public final int f33896f;

    /* renamed from: g */
    public long f33897g;

    /* renamed from: h */
    public C3570a f33898h;

    /* renamed from: i */
    public boolean f33899i;

    /* renamed from: j */
    public int f33900j;

    /* renamed from: k */
    public final Runnable f33901k;

    /* renamed from: l */
    public final Runnable f33902l;

    /* renamed from: m */
    public final AbstractC15033b f33903m;

    /* renamed from: n */
    public final AbstractC15033b f33904n;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface HideAnimationBehavior {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ShowAnimationBehavior {
    }

    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$a */
    public class RunnableC10987a implements Runnable {
        public RunnableC10987a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.m39326k();
        }
    }

    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$b */
    public class RunnableC10988b implements Runnable {
        public RunnableC10988b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.m39325j();
            BaseProgressIndicator.this.f33897g = -1L;
        }
    }

    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$c */
    public class C10989c extends AbstractC15033b {
        public C10989c() {
        }

        @Override // p257h4.AbstractC15033b
        /* renamed from: b */
        public void mo38465b(Drawable drawable) {
            BaseProgressIndicator.this.setIndeterminate(false);
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.mo39330o(baseProgressIndicator.f33892b, BaseProgressIndicator.this.f33893c);
        }
    }

    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$d */
    public class C10990d extends AbstractC15033b {
        public C10990d() {
        }

        @Override // p257h4.AbstractC15033b
        /* renamed from: b */
        public void mo38465b(Drawable drawable) {
            super.mo38465b(drawable);
            if (BaseProgressIndicator.this.f33899i) {
                return;
            }
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.setVisibility(baseProgressIndicator.f33900j);
        }
    }

    public BaseProgressIndicator(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(AbstractC17651a.m57529c(context, attributeSet, i11, f33890o), attributeSet, i11);
        this.f33897g = -1L;
        this.f33899i = false;
        this.f33900j = 4;
        this.f33901k = new RunnableC10987a();
        this.f33902l = new RunnableC10988b();
        this.f33903m = new C10989c();
        this.f33904n = new C10990d();
        Context context2 = getContext();
        this.f33891a = mo39324i(context2, attributeSet);
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context2, attributeSet, AbstractC17645m.f51707h0, i11, i12, new int[0]);
        this.f33895e = typedArrayM39242i.getInt(AbstractC17645m.f51777m0, -1);
        this.f33896f = Math.min(typedArrayM39242i.getInt(AbstractC17645m.f51749k0, -1), 1000);
        typedArrayM39242i.recycle();
        this.f33898h = new C3570a();
        this.f33894d = true;
    }

    @Nullable
    private AbstractC3576g getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().getDrawingDelegate();
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().getDrawingDelegate();
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f33891a.f12260f;
    }

    @NonNull
    public int[] getIndicatorColor() {
        return this.f33891a.f12257c;
    }

    public int getShowAnimationBehavior() {
        return this.f33891a.f12259e;
    }

    @ColorInt
    public int getTrackColor() {
        return this.f33891a.f12258d;
    }

    @Px
    public int getTrackCornerRadius() {
        return this.f33891a.f12256b;
    }

    @Px
    public int getTrackThickness() {
        return this.f33891a.f12255a;
    }

    /* renamed from: h */
    public void m39323h(boolean z11) {
        if (this.f33894d) {
            ((AbstractC3575f) getCurrentDrawable()).mo15578o(m39332q(), false, z11);
        }
    }

    /* renamed from: i */
    public abstract AbstractC3571b mo39324i(Context context, AttributeSet attributeSet);

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    /* renamed from: j */
    public final void m39325j() {
        ((AbstractC3575f) getCurrentDrawable()).mo15578o(false, false, true);
        if (m39328m()) {
            setVisibility(4);
        }
    }

    /* renamed from: k */
    public final void m39326k() {
        if (this.f33896f > 0) {
            this.f33897g = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    /* renamed from: l */
    public boolean m39327l() {
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    /* renamed from: m */
    public final boolean m39328m() {
        if (getProgressDrawable() == null || !getProgressDrawable().isVisible()) {
            return getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible();
        }
        return false;
    }

    /* renamed from: n */
    public final void m39329n() {
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().getAnimatorDelegate().mo15554d(this.f33903m);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().mo15577l(this.f33904n);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().mo15577l(this.f33904n);
        }
    }

    /* renamed from: o */
    public void mo39330o(int i11, boolean z11) {
        if (!isIndeterminate()) {
            super.setProgress(i11);
            if (getProgressDrawable() == null || z11) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.f33892b = i11;
            this.f33893c = z11;
            this.f33899i = true;
            if (!getIndeterminateDrawable().isVisible() || this.f33898h.m15533a(getContext().getContentResolver()) == 0.0f) {
                this.f33903m.mo38465b(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().getAnimatorDelegate().mo15555f();
            }
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m39329n();
        if (m39332q()) {
            m39326k();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f33902l);
        removeCallbacks(this.f33901k);
        ((AbstractC3575f) getCurrentDrawable()).mo15574h();
        m39331p();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i11, int i12) {
        try {
            AbstractC3576g currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(currentDrawingDelegate.mo15543e() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i11) : currentDrawingDelegate.mo15543e() + getPaddingLeft() + getPaddingRight(), currentDrawingDelegate.mo15542d() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i12) : currentDrawingDelegate.mo15542d() + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i11) {
        super.onVisibilityChanged(view, i11);
        m39323h(i11 == 0);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i11) {
        super.onWindowVisibilityChanged(i11);
        m39323h(false);
    }

    /* renamed from: p */
    public final void m39331p() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().mo15580q(this.f33904n);
            getIndeterminateDrawable().getAnimatorDelegate().mo15557h();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().mo15580q(this.f33904n);
        }
    }

    /* renamed from: q */
    public boolean m39332q() {
        return ViewCompat.m7254c0(this) && getWindowVisibility() == 0 && m39327l();
    }

    @RestrictTo
    @VisibleForTesting
    public void setAnimatorDurationScaleProvider(@NonNull C3570a c3570a) {
        this.f33898h = c3570a;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f12289c = c3570a;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f12289c = c3570a;
        }
    }

    public void setHideAnimationBehavior(int i11) {
        this.f33891a.f12260f = i11;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z11) {
        try {
            if (z11 == isIndeterminate()) {
                return;
            }
            AbstractC3575f abstractC3575f = (AbstractC3575f) getCurrentDrawable();
            if (abstractC3575f != null) {
                abstractC3575f.mo15574h();
            }
            super.setIndeterminate(z11);
            AbstractC3575f abstractC3575f2 = (AbstractC3575f) getCurrentDrawable();
            if (abstractC3575f2 != null) {
                abstractC3575f2.mo15578o(m39332q(), false, false);
            }
            if ((abstractC3575f2 instanceof C3578i) && m39332q()) {
                ((C3578i) abstractC3575f2).getAnimatorDelegate().mo15556g();
            }
            this.f33899i = false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(@Nullable Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof C3578i)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((AbstractC3575f) drawable).mo15574h();
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(@ColorInt int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{AbstractC21671a.m69417b(getContext(), AbstractC17635c.f50890q, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f33891a.f12257c = iArr;
        getIndeterminateDrawable().getAnimatorDelegate().mo15553c();
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i11) {
        if (isIndeterminate()) {
            return;
        }
        mo39330o(i11, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(@Nullable Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof C3574e)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            C3574e c3574e = (C3574e) drawable;
            c3574e.mo15574h();
            super.setProgressDrawable(c3574e);
            c3574e.setLevelByFraction(getProgress() / getMax());
        }
    }

    public void setShowAnimationBehavior(int i11) {
        this.f33891a.f12259e = i11;
        invalidate();
    }

    public void setTrackColor(@ColorInt int i11) {
        AbstractC3571b abstractC3571b = this.f33891a;
        if (abstractC3571b.f12258d != i11) {
            abstractC3571b.f12258d = i11;
            invalidate();
        }
    }

    public void setTrackCornerRadius(@Px int i11) {
        AbstractC3571b abstractC3571b = this.f33891a;
        if (abstractC3571b.f12256b != i11) {
            abstractC3571b.f12256b = Math.min(i11, abstractC3571b.f12255a / 2);
        }
    }

    public void setTrackThickness(@Px int i11) {
        AbstractC3571b abstractC3571b = this.f33891a;
        if (abstractC3571b.f12255a != i11) {
            abstractC3571b.f12255a = i11;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i11) {
        if (i11 != 0 && i11 != 4 && i11 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.f33900j = i11;
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public C3578i getIndeterminateDrawable() {
        return (C3578i) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public C3574e getProgressDrawable() {
        return (C3574e) super.getProgressDrawable();
    }
}
