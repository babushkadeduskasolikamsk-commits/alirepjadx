package com.alibaba.felin.core.step.vertical;

import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import ma.AbstractC19069c;
import p620t9.AbstractC21812e;
import p620t9.AbstractC21814g;
import p620t9.AbstractC21816i;
import p620t9.AbstractC21818k;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class FelinVerticalStepperItemView extends FrameLayout {

    /* renamed from: A */
    public int f15080A;

    /* renamed from: B */
    public int f15081B;

    /* renamed from: C */
    public Drawable f15082C;

    /* renamed from: D */
    public boolean f15083D;

    /* renamed from: E */
    public final int f15084E;

    /* renamed from: a */
    public View f15085a;

    /* renamed from: b */
    public View f15086b;

    /* renamed from: c */
    public TextView f15087c;

    /* renamed from: d */
    public TextView f15088d;

    /* renamed from: e */
    public TextView f15089e;

    /* renamed from: f */
    public FrameLayout f15090f;

    /* renamed from: g */
    public FrameLayout f15091g;

    /* renamed from: h */
    public LinearLayout f15092h;

    /* renamed from: i */
    public ImageView f15093i;

    /* renamed from: j */
    public ImageView f15094j;

    /* renamed from: k */
    public View f15095k;

    /* renamed from: l */
    public ValueAnimator f15096l;

    /* renamed from: m */
    public ValueAnimator f15097m;

    /* renamed from: n */
    public ValueAnimator f15098n;

    /* renamed from: o */
    public ViewPropertyAnimator f15099o;

    /* renamed from: p */
    public ViewPropertyAnimator f15100p;

    /* renamed from: q */
    public String f15101q;

    /* renamed from: r */
    public String f15102r;

    /* renamed from: s */
    public String f15103s;

    /* renamed from: t */
    public int f15104t;

    /* renamed from: u */
    public boolean f15105u;

    /* renamed from: v */
    public int f15106v;

    /* renamed from: w */
    public String f15107w;

    /* renamed from: x */
    public int f15108x;

    /* renamed from: y */
    public int f15109y;

    /* renamed from: z */
    public int f15110z;

    public static class ItemViewState extends View.BaseSavedState {

        /* renamed from: n */
        public static final String f15111n = FelinVerticalStepperItemView.class.getSimpleName() + ".STATE";

        /* renamed from: a */
        public String f15112a;

        /* renamed from: b */
        public String f15113b;

        /* renamed from: c */
        public String f15114c;

        /* renamed from: d */
        public int f15115d;

        /* renamed from: e */
        public boolean f15116e;

        /* renamed from: f */
        public int f15117f;

        /* renamed from: g */
        public String f15118g;

        /* renamed from: h */
        public int f15119h;

        /* renamed from: i */
        public int f15120i;

        /* renamed from: j */
        public int f15121j;

        /* renamed from: k */
        public int f15122k;

        /* renamed from: l */
        public int f15123l;

        /* renamed from: m */
        public Drawable f15124m;

        public ItemViewState(Parcelable parcelable) {
            super(parcelable);
            this.f15115d = 1;
            this.f15116e = false;
            this.f15117f = 0;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    /* renamed from: com.alibaba.felin.core.step.vertical.FelinVerticalStepperItemView$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC4372a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC4372a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int measuredHeight = FelinVerticalStepperItemView.this.f15088d.getMeasuredHeight();
            ((ViewGroup.MarginLayoutParams) FelinVerticalStepperItemView.this.f15088d.getLayoutParams()).topMargin = (FelinVerticalStepperItemView.this.f15091g.getMeasuredHeight() - measuredHeight) / 2;
        }
    }

    public FelinVerticalStepperItemView(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public static boolean m18316c() {
        return false;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (view.getId() == AbstractC21814g.f64412V) {
            super.addView(view, i11, layoutParams);
        } else {
            this.f15090f.addView(view, i11, layoutParams);
        }
    }

    /* renamed from: d */
    public final void m18317d(Context context) {
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(AbstractC21816i.f64453l, (ViewGroup) null);
        this.f15085a = viewInflate.findViewById(AbstractC21814g.f64404N);
        this.f15086b = viewInflate.findViewById(AbstractC21814g.f64401K);
        this.f15087c = (TextView) viewInflate.findViewById(AbstractC21814g.f64403M);
        this.f15088d = (TextView) viewInflate.findViewById(AbstractC21814g.f64408R);
        this.f15089e = (TextView) viewInflate.findViewById(AbstractC21814g.f64407Q);
        this.f15090f = (FrameLayout) viewInflate.findViewById(AbstractC21814g.f64398H);
        this.f15091g = (FrameLayout) viewInflate.findViewById(AbstractC21814g.f64405O);
        this.f15092h = (LinearLayout) viewInflate.findViewById(AbstractC21814g.f64406P);
        this.f15093i = (ImageView) viewInflate.findViewById(AbstractC21814g.f64399I);
        this.f15095k = viewInflate.findViewById(AbstractC21814g.f64402L);
        this.f15094j = (ImageView) viewInflate.findViewById(AbstractC21814g.f64400J);
        addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
        this.f15088d.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC4372a());
    }

    /* renamed from: e */
    public final void m18318e() {
        this.f15095k.getLayoutParams().height = (!this.f15105u ? this.f15106v != 1 ? 28 : 36 : 0) * this.f15084E;
    }

    /* renamed from: f */
    public final void m18319f() {
        TextView textView = this.f15089e;
        String str = this.f15107w;
        if (str == null && ((str = this.f15103s) == null || this.f15106v != 2)) {
            str = this.f15102r;
        }
        textView.setText(str);
        TextView textView2 = this.f15089e;
        textView2.setVisibility((this.f15106v == 1 || TextUtils.isEmpty(textView2.getText())) ? 8 : 0);
    }

    @ColorInt
    public int getActivatedColor() {
        return this.f15110z;
    }

    public int getAnimationDuration() {
        return this.f15108x;
    }

    public FrameLayout getCustomView() {
        return this.f15090f;
    }

    public Drawable getDoneIcon() {
        return this.f15082C;
    }

    @ColorInt
    public int getErrorColor() {
        return this.f15081B;
    }

    @Nullable
    public String getErrorText() {
        return this.f15107w;
    }

    public int getIndex() {
        return this.f15104t;
    }

    @ColorInt
    public int getLineColor() {
        return this.f15080A;
    }

    @ColorInt
    public int getNormalColor() {
        return this.f15109y;
    }

    public int getState() {
        return this.f15106v;
    }

    public String getSummary() {
        return this.f15102r;
    }

    public String getSummaryFinished() {
        return this.f15103s;
    }

    public String getTitle() {
        return this.f15101q;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(View.BaseSavedState.EMPTY_STATE);
            return;
        }
        ItemViewState itemViewState = (ItemViewState) ((Bundle) parcelable).getParcelable(ItemViewState.f15111n);
        super.onRestoreInstanceState(itemViewState.getSuperState());
        setTitle(itemViewState.f15112a);
        setSummary(itemViewState.f15113b);
        setSummaryFinished(itemViewState.f15114c);
        setIndex(itemViewState.f15115d);
        setIsLastStep(itemViewState.f15116e);
        setState(itemViewState.f15117f);
        setAnimationDuration(itemViewState.f15119h);
        setNormalColor(itemViewState.f15120i);
        setActivatedColor(itemViewState.f15121j);
        setDoneIcon(itemViewState.f15124m);
        setErrorText(itemViewState.f15118g);
        setLineColor(itemViewState.f15122k);
        setErrorColor(itemViewState.f15123l);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        ItemViewState itemViewState = new ItemViewState(super.onSaveInstanceState());
        itemViewState.f15112a = this.f15101q;
        itemViewState.f15113b = this.f15102r;
        itemViewState.f15114c = this.f15103s;
        itemViewState.f15115d = this.f15104t;
        itemViewState.f15116e = this.f15105u;
        itemViewState.f15117f = this.f15106v;
        itemViewState.f15119h = this.f15108x;
        itemViewState.f15120i = this.f15109y;
        itemViewState.f15121j = this.f15110z;
        itemViewState.f15124m = this.f15082C;
        itemViewState.f15118g = this.f15107w;
        itemViewState.f15122k = this.f15080A;
        itemViewState.f15123l = this.f15081B;
        bundle.putParcelable(ItemViewState.f15111n, itemViewState);
        return bundle;
    }

    public void setActivatedColor(@ColorInt int i11) {
        this.f15110z = i11;
        if (this.f15106v != 0) {
            this.f15085a.setBackgroundColor(i11);
        }
    }

    public void setActivatedColorResource(@ColorRes int i11) {
        setActivatedColor(getResources().getColor(i11));
    }

    public void setAnimationDuration(int i11) {
        this.f15108x = i11;
    }

    public void setAnimationEnabled(boolean z11) {
        this.f15083D = z11;
        if (z11) {
            this.f15092h.setLayoutTransition(new LayoutTransition());
        } else {
            this.f15092h.setLayoutTransition(null);
        }
    }

    public void setDoneIcon(Drawable drawable) {
        this.f15082C = drawable;
        this.f15093i.setImageDrawable(drawable);
    }

    public void setDoneIconResource(@DrawableRes int i11) {
        setDoneIcon(getResources().getDrawable(i11));
    }

    public void setErrorColor(@ColorInt int i11) {
        if (m18316c()) {
            this.f15094j.getDrawable().setColorFilter(i11, PorterDuff.Mode.DST_IN);
        } else {
            this.f15094j.getDrawable().setTint(i11);
        }
        if (this.f15107w != null && i11 != this.f15081B) {
            ValueAnimator valueAnimator = this.f15096l;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f15096l.cancel();
            }
            ValueAnimator valueAnimator2 = this.f15097m;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f15097m.cancel();
            }
            this.f15088d.setTextColor(i11);
            this.f15089e.setTextColor(i11);
        }
        this.f15081B = i11;
    }

    public void setErrorColorResource(@ColorRes int i11) {
        setErrorColor(getResources().getColor(i11));
    }

    public void setErrorText(@Nullable String str) {
        this.f15107w = str;
        TextView textView = this.f15089e;
        if (str == null) {
            str = this.f15102r;
        }
        textView.setText(str);
        setState(this.f15106v);
    }

    public void setIndex(int i11) {
        this.f15104t = i11;
        this.f15087c.setText(String.valueOf(i11));
    }

    public void setIsLastStep(boolean z11) {
        this.f15105u = z11;
        this.f15086b.setVisibility(z11 ? 4 : 0);
        m18318e();
    }

    public void setLineColor(@ColorInt int i11) {
        this.f15080A = i11;
        this.f15086b.setBackgroundColor(i11);
    }

    public void setLineColorResource(@ColorRes int i11) {
        setLineColor(getResources().getColor(i11));
    }

    public void setNormalColor(@ColorInt int i11) {
        this.f15109y = i11;
        if (this.f15106v == 0) {
            this.f15085a.setBackgroundColor(i11);
        }
    }

    public void setNormalColorResource(@ColorRes int i11) {
        setNormalColor(getResources().getColor(i11));
    }

    public synchronized void setState(int i11) {
        try {
            ValueAnimator valueAnimator = this.f15098n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (i11 != 0 && this.f15106v == 0) {
                ObjectAnimator objectAnimatorM61154a = AbstractC19069c.m61154a(this.f15085a, "backgroundColor", this.f15109y, this.f15110z);
                this.f15098n = objectAnimatorM61154a;
                objectAnimatorM61154a.setDuration(this.f15108x);
                this.f15098n.start();
            } else if (i11 != 0 || this.f15106v == 0) {
                this.f15085a.setBackgroundColor(i11 == 0 ? this.f15109y : this.f15110z);
            } else {
                ObjectAnimator objectAnimatorM61154a2 = AbstractC19069c.m61154a(this.f15085a, "backgroundColor", this.f15110z, this.f15109y);
                this.f15098n = objectAnimatorM61154a2;
                objectAnimatorM61154a2.setDuration(this.f15108x);
                this.f15098n.start();
            }
            if (i11 == 2 && this.f15106v != 2) {
                this.f15093i.animate().alpha(1.0f).setDuration(this.f15108x).start();
                this.f15087c.animate().alpha(0.0f).setDuration(this.f15108x).start();
            } else if (i11 == 2 || this.f15106v != 2) {
                this.f15093i.setAlpha(i11 == 2 ? 1.0f : 0.0f);
                this.f15087c.setAlpha(i11 == 2 ? 0.0f : 1.0f);
            } else {
                this.f15093i.animate().alpha(0.0f).setDuration(this.f15108x).start();
                this.f15087c.animate().alpha(1.0f).setDuration(this.f15108x).start();
            }
            int currentTextColor = this.f15088d.getCurrentTextColor();
            ValueAnimator valueAnimator2 = this.f15096l;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.f15088d.setTextAppearance(getContext(), i11 == 2 ? AbstractC21818k.f64467d : i11 == 0 ? AbstractC21818k.f64468e : AbstractC21818k.f64469f);
            if (this.f15107w != null) {
                ObjectAnimator objectAnimatorM61154a3 = AbstractC19069c.m61154a(this.f15088d, "textColor", currentTextColor, this.f15081B);
                this.f15096l = objectAnimatorM61154a3;
                objectAnimatorM61154a3.setDuration(this.f15108x);
                this.f15096l.start();
                ValueAnimator valueAnimator3 = this.f15097m;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                TextView textView = this.f15089e;
                ObjectAnimator objectAnimatorM61154a4 = AbstractC19069c.m61154a(textView, "textColor", textView.getCurrentTextColor(), this.f15081B);
                this.f15097m = objectAnimatorM61154a4;
                objectAnimatorM61154a4.setDuration(this.f15108x);
                this.f15097m.start();
                if (this.f15094j.getAlpha() < 1.0f) {
                    ViewPropertyAnimator viewPropertyAnimator = this.f15099o;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    ViewPropertyAnimator duration = this.f15091g.animate().alpha(0.0f).setDuration(this.f15108x);
                    this.f15099o = duration;
                    duration.start();
                    this.f15094j.setScaleX(0.6f);
                    this.f15094j.setScaleY(0.6f);
                    ViewPropertyAnimator viewPropertyAnimator2 = this.f15100p;
                    if (viewPropertyAnimator2 != null) {
                        viewPropertyAnimator2.cancel();
                    }
                    ViewPropertyAnimator interpolator = this.f15094j.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(this.f15108x).setInterpolator(new OvershootInterpolator());
                    this.f15100p = interpolator;
                    interpolator.start();
                }
            } else {
                ValueAnimator valueAnimator4 = this.f15097m;
                if (valueAnimator4 != null) {
                    valueAnimator4.cancel();
                }
                TextView textView2 = this.f15089e;
                ObjectAnimator objectAnimatorM61154a5 = AbstractC19069c.m61154a(textView2, "textColor", textView2.getCurrentTextColor(), this.f15080A);
                this.f15097m = objectAnimatorM61154a5;
                objectAnimatorM61154a5.setDuration(this.f15108x);
                this.f15097m.start();
                if (this.f15091g.getAlpha() < 1.0f) {
                    this.f15091g.setScaleX(0.6f);
                    this.f15091g.setScaleY(0.6f);
                    ViewPropertyAnimator viewPropertyAnimator3 = this.f15099o;
                    if (viewPropertyAnimator3 != null) {
                        viewPropertyAnimator3.cancel();
                    }
                    ViewPropertyAnimator duration2 = this.f15091g.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(this.f15108x);
                    this.f15099o = duration2;
                    duration2.start();
                    ViewPropertyAnimator viewPropertyAnimator4 = this.f15100p;
                    if (viewPropertyAnimator4 != null) {
                        viewPropertyAnimator4.cancel();
                    }
                    ViewPropertyAnimator duration3 = this.f15094j.animate().alpha(0.0f).setDuration(this.f15108x);
                    this.f15100p = duration3;
                    duration3.start();
                }
            }
            this.f15089e.setVisibility((i11 == 1 || TextUtils.isEmpty(this.f15102r)) ? 8 : 0);
            this.f15090f.setVisibility(i11 == 1 ? 0 : 8);
            this.f15106v = i11;
            m18318e();
            m18319f();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void setSummary(@Nullable String str) {
        this.f15102r = str;
        m18319f();
    }

    public void setSummaryFinished(@Nullable String str) {
        this.f15103s = str;
        m18319f();
    }

    public void setTitle(String str) {
        this.f15101q = str;
        this.f15088d.setText(str);
    }

    public FelinVerticalStepperItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FelinVerticalStepperItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15103s = null;
        this.f15104t = 1;
        this.f15105u = false;
        this.f15106v = 0;
        this.f15107w = null;
        this.f15083D = true;
        m18317d(context);
        this.f15084E = getResources().getDimensionPixelSize(AbstractC21812e.f64371y);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64482B2, i11, AbstractC21818k.f64471h);
            this.f15101q = typedArrayObtainStyledAttributes.getString(AbstractC21819l.f64567O2);
            this.f15102r = typedArrayObtainStyledAttributes.getString(AbstractC21819l.f64555M2);
            this.f15103s = typedArrayObtainStyledAttributes.getString(AbstractC21819l.f64561N2);
            this.f15104t = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64524H2, 1);
            this.f15106v = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64549L2, 0);
            this.f15105u = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64531I2, false);
            this.f15109y = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64543K2, this.f15109y);
            this.f15110z = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64489C2, this.f15110z);
            this.f15108x = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64496D2, this.f15108x);
            this.f15083D = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64510F2, true);
            this.f15080A = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64537J2, this.f15080A);
            this.f15081B = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64517G2, this.f15081B);
            if (typedArrayObtainStyledAttributes.hasValue(AbstractC21819l.f64503E2)) {
                this.f15082C = typedArrayObtainStyledAttributes.getDrawable(AbstractC21819l.f64503E2);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        setTitle(this.f15101q);
        m18319f();
        setIndex(this.f15104t);
        setState(this.f15106v);
        setIsLastStep(this.f15105u);
        setDoneIcon(this.f15082C);
        setAnimationEnabled(this.f15083D);
        setLineColor(this.f15080A);
        setErrorColor(this.f15081B);
    }

    public void setSummary(@StringRes int i11) {
        setSummary(getResources().getString(i11));
    }

    public void setSummaryFinished(@StringRes int i11) {
        setSummaryFinished(getResources().getString(i11));
    }

    public void setTitle(@StringRes int i11) {
        setTitle(getResources().getString(i11));
    }

    public void setErrorText(@StringRes int i11) {
        if (i11 != 0) {
            setErrorText(getResources().getString(i11));
        } else {
            setErrorText((String) null);
        }
    }
}
