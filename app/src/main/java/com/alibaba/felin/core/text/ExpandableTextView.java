package com.alibaba.felin.core.text;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseBooleanArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import p620t9.AbstractC21813f;
import p620t9.AbstractC21814g;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class ExpandableTextView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f15269a;

    /* renamed from: b */
    public ImageButton f15270b;

    /* renamed from: c */
    public boolean f15271c;

    /* renamed from: d */
    public boolean f15272d;

    /* renamed from: e */
    public int f15273e;

    /* renamed from: f */
    public int f15274f;

    /* renamed from: g */
    public int f15275g;

    /* renamed from: h */
    public int f15276h;

    /* renamed from: i */
    public Drawable f15277i;

    /* renamed from: j */
    public Drawable f15278j;

    /* renamed from: k */
    public int f15279k;

    /* renamed from: l */
    public float f15280l;

    /* renamed from: m */
    public boolean f15281m;

    /* renamed from: n */
    public SparseBooleanArray f15282n;

    /* renamed from: o */
    public int f15283o;

    /* renamed from: com.alibaba.felin.core.text.ExpandableTextView$a */
    public class AnimationAnimationListenerC4388a implements Animation.AnimationListener {
        public AnimationAnimationListenerC4388a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ExpandableTextView.this.clearAnimation();
            ExpandableTextView.this.f15281m = false;
            ExpandableTextView.m18394d(ExpandableTextView.this);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            ExpandableTextView expandableTextView = ExpandableTextView.this;
            ExpandableTextView.m18398h(expandableTextView.f15269a, expandableTextView.f15280l);
        }
    }

    /* renamed from: com.alibaba.felin.core.text.ExpandableTextView$b */
    public class RunnableC4389b implements Runnable {
        public RunnableC4389b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ExpandableTextView expandableTextView = ExpandableTextView.this;
            expandableTextView.f15276h = expandableTextView.getHeight() - ExpandableTextView.this.f15269a.getHeight();
        }
    }

    /* renamed from: com.alibaba.felin.core.text.ExpandableTextView$c */
    public class C4390c extends Animation {

        /* renamed from: a */
        public final View f15286a;

        /* renamed from: b */
        public final int f15287b;

        /* renamed from: c */
        public final int f15288c;

        public C4390c(View view, int i11, int i12) {
            this.f15286a = view;
            this.f15287b = i11;
            this.f15288c = i12;
            setDuration(ExpandableTextView.this.f15279k);
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f11, Transformation transformation) {
            int i11 = this.f15288c;
            int i12 = (int) (((i11 - r0) * f11) + this.f15287b);
            ExpandableTextView expandableTextView = ExpandableTextView.this;
            expandableTextView.f15269a.setMaxHeight(i12 - expandableTextView.f15276h);
            if (Float.compare(ExpandableTextView.this.f15280l, 1.0f) != 0) {
                ExpandableTextView expandableTextView2 = ExpandableTextView.this;
                ExpandableTextView.m18398h(expandableTextView2.f15269a, expandableTextView2.f15280l + (f11 * (1.0f - ExpandableTextView.this.f15280l)));
            }
            this.f15286a.getLayoutParams().height = i12;
            this.f15286a.requestLayout();
        }

        @Override // android.view.animation.Animation
        public void initialize(int i11, int i12, int i13, int i14) {
            super.initialize(i11, i12, i13, i14);
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }

    /* renamed from: com.alibaba.felin.core.text.ExpandableTextView$d */
    public interface InterfaceC4391d {
    }

    @TargetApi(11)
    public ExpandableTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15272d = true;
        m18404l(attributeSet);
    }

    /* renamed from: d */
    public static /* synthetic */ InterfaceC4391d m18394d(ExpandableTextView expandableTextView) {
        expandableTextView.getClass();
        return null;
    }

    /* renamed from: h */
    public static void m18398h(View view, float f11) {
        if (m18401m()) {
            view.setAlpha(f11);
            return;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f11, f11);
        alphaAnimation.setDuration(0L);
        alphaAnimation.setFillAfter(true);
        view.startAnimation(alphaAnimation);
    }

    /* renamed from: j */
    public static Drawable m18399j(Context context, int i11) {
        Resources resources = context.getResources();
        return m18402n() ? resources.getDrawable(i11, context.getTheme()) : resources.getDrawable(i11);
    }

    /* renamed from: k */
    public static int m18400k(TextView textView) {
        return textView.getLayout().getLineTop(textView.getLineCount()) + textView.getCompoundPaddingTop() + textView.getCompoundPaddingBottom();
    }

    /* renamed from: m */
    public static boolean m18401m() {
        return true;
    }

    /* renamed from: n */
    public static boolean m18402n() {
        return true;
    }

    @Nullable
    public CharSequence getText() {
        TextView textView = this.f15269a;
        return textView == null ? "" : textView.getText();
    }

    /* renamed from: i */
    public final void m18403i() {
        TextView textView = (TextView) findViewById(AbstractC21814g.f64422i);
        this.f15269a = textView;
        textView.setOnClickListener(this);
        ImageButton imageButton = (ImageButton) findViewById(AbstractC21814g.f64421h);
        this.f15270b = imageButton;
        imageButton.setImageDrawable(this.f15272d ? this.f15277i : this.f15278j);
        this.f15270b.setOnClickListener(this);
    }

    /* renamed from: l */
    public final void m18404l(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC21819l.f64813z1);
        this.f15275g = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64502E1, 8);
        this.f15279k = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64481B1, 300);
        this.f15280l = typedArrayObtainStyledAttributes.getFloat(AbstractC21819l.f64474A1, 0.7f);
        this.f15277i = typedArrayObtainStyledAttributes.getDrawable(AbstractC21819l.f64495D1);
        this.f15278j = typedArrayObtainStyledAttributes.getDrawable(AbstractC21819l.f64488C1);
        if (this.f15277i == null) {
            this.f15277i = m18399j(getContext(), AbstractC21813f.f64380h);
        }
        if (this.f15278j == null) {
            this.f15278j = m18399j(getContext(), AbstractC21813f.f64379g);
        }
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f15270b.getVisibility() != 0) {
            return;
        }
        boolean z11 = this.f15272d;
        this.f15272d = !z11;
        this.f15270b.setImageDrawable(!z11 ? this.f15277i : this.f15278j);
        SparseBooleanArray sparseBooleanArray = this.f15282n;
        if (sparseBooleanArray != null) {
            sparseBooleanArray.put(this.f15283o, this.f15272d);
        }
        this.f15281m = true;
        C4390c c4390c = this.f15272d ? new C4390c(this, getHeight(), this.f15273e) : new C4390c(this, getHeight(), (getHeight() + this.f15274f) - this.f15269a.getHeight());
        c4390c.setFillAfter(true);
        c4390c.setAnimationListener(new AnimationAnimationListenerC4388a());
        clearAnimation();
        startAnimation(c4390c);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m18403i();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f15281m;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        if (!this.f15271c || getVisibility() == 8) {
            super.onMeasure(i11, i12);
            return;
        }
        this.f15271c = false;
        this.f15270b.setVisibility(8);
        this.f15269a.setMaxLines(Integer.MAX_VALUE);
        super.onMeasure(i11, i12);
        if (this.f15269a.getLineCount() <= this.f15275g) {
            return;
        }
        this.f15274f = m18400k(this.f15269a);
        if (this.f15272d) {
            this.f15269a.setMaxLines(this.f15275g);
        }
        this.f15270b.setVisibility(0);
        super.onMeasure(i11, i12);
        if (this.f15272d) {
            this.f15269a.post(new RunnableC4389b());
            this.f15273e = getMeasuredHeight();
        }
    }

    public void setOnExpandStateChangeListener(@Nullable InterfaceC4391d interfaceC4391d) {
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i11) {
        if (i11 == 0) {
            throw new IllegalArgumentException("ExpandableTextView only supports Vertical Orientation.");
        }
        super.setOrientation(i11);
    }

    public void setText(@Nullable CharSequence charSequence) {
        this.f15271c = true;
        this.f15269a.setText(charSequence);
        setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }
}
