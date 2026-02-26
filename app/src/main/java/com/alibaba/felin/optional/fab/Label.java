package com.alibaba.felin.optional.fab;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.animation.Animation;
import android.widget.TextView;

/* loaded from: classes4.dex */
public class Label extends TextView {

    /* renamed from: s */
    public static final Xfermode f15723s = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);

    /* renamed from: a */
    public int f15724a;

    /* renamed from: b */
    public int f15725b;

    /* renamed from: c */
    public int f15726c;

    /* renamed from: d */
    public int f15727d;

    /* renamed from: e */
    public Drawable f15728e;

    /* renamed from: f */
    public boolean f15729f;

    /* renamed from: g */
    public int f15730g;

    /* renamed from: h */
    public int f15731h;

    /* renamed from: i */
    public int f15732i;

    /* renamed from: j */
    public int f15733j;

    /* renamed from: k */
    public int f15734k;

    /* renamed from: l */
    public int f15735l;

    /* renamed from: m */
    public FloatingActionButton f15736m;

    /* renamed from: n */
    public Animation f15737n;

    /* renamed from: o */
    public Animation f15738o;

    /* renamed from: p */
    public boolean f15739p;

    /* renamed from: q */
    public boolean f15740q;

    /* renamed from: r */
    public GestureDetector f15741r;

    /* renamed from: com.alibaba.felin.optional.fab.Label$a */
    public class C4445a extends ViewOutlineProvider {
        public C4445a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setOval(0, 0, view.getWidth(), view.getHeight());
        }
    }

    /* renamed from: com.alibaba.felin.optional.fab.Label$b */
    public class C4446b extends GestureDetector.SimpleOnGestureListener {
        public C4446b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            Label.this.m18656s();
            if (Label.this.f15736m != null) {
                Label.this.f15736m.m18584A();
            }
            return super.onDown(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            Label.this.m18657t();
            if (Label.this.f15736m != null) {
                Label.this.f15736m.m18585B();
            }
            return super.onSingleTapUp(motionEvent);
        }
    }

    /* renamed from: com.alibaba.felin.optional.fab.Label$c */
    public class C4447c extends Drawable {

        /* renamed from: a */
        public Paint f15744a;

        /* renamed from: b */
        public Paint f15745b;

        public /* synthetic */ C4447c(Label label, C4445a c4445a) {
            this();
        }

        /* renamed from: a */
        public final void m18663a() {
            Label.this.setLayerType(1, null);
            this.f15744a.setStyle(Paint.Style.FILL);
            this.f15744a.setColor(Label.this.f15732i);
            this.f15745b.setXfermode(Label.f15723s);
            if (Label.this.isInEditMode()) {
                return;
            }
            this.f15744a.setShadowLayer(Label.this.f15724a, Label.this.f15725b, Label.this.f15726c, Label.this.f15727d);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            RectF rectF = new RectF(Label.this.f15724a + Math.abs(Label.this.f15725b), Label.this.f15724a + Math.abs(Label.this.f15726c), Label.this.f15730g, Label.this.f15731h);
            canvas.drawRoundRect(rectF, Label.this.f15735l, Label.this.f15735l, this.f15744a);
            canvas.drawRoundRect(rectF, Label.this.f15735l, Label.this.f15735l, this.f15745b);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i11) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }

        public C4447c() {
            this.f15744a = new Paint(1);
            this.f15745b = new Paint(1);
            m18663a();
        }
    }

    public Label(Context context) {
        super(context);
        this.f15729f = true;
        this.f15740q = true;
        this.f15741r = new GestureDetector(getContext(), new C4446b());
    }

    @TargetApi(21)
    private void setBackgroundCompat(Drawable drawable) {
        if (AbstractC4448a.m18665b()) {
            setBackground(drawable);
        } else {
            setBackgroundDrawable(drawable);
        }
    }

    private void setShadow(FloatingActionButton floatingActionButton) {
        this.f15727d = floatingActionButton.getShadowColor();
        this.f15724a = floatingActionButton.getShadowRadius();
        this.f15725b = floatingActionButton.getShadowXOffset();
        this.f15726c = floatingActionButton.getShadowYOffset();
        this.f15729f = floatingActionButton.m18607u();
    }

    /* renamed from: k */
    public final int m18648k() {
        if (this.f15731h == 0) {
            this.f15731h = getMeasuredHeight();
        }
        return getMeasuredHeight() + m18650m();
    }

    /* renamed from: l */
    public final int m18649l() {
        if (this.f15730g == 0) {
            this.f15730g = getMeasuredWidth();
        }
        return getMeasuredWidth() + m18651n();
    }

    /* renamed from: m */
    public int m18650m() {
        if (this.f15729f) {
            return this.f15724a + Math.abs(this.f15726c);
        }
        return 0;
    }

    /* renamed from: n */
    public int m18651n() {
        if (this.f15729f) {
            return this.f15724a + Math.abs(this.f15725b);
        }
        return 0;
    }

    /* renamed from: o */
    public final Drawable m18652o() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, m18653p(this.f15733j));
        stateListDrawable.addState(new int[0], m18653p(this.f15732i));
        if (!AbstractC4448a.m18666c()) {
            this.f15728e = stateListDrawable;
            return stateListDrawable;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{this.f15734k}), stateListDrawable, null);
        setOutlineProvider(new C4445a());
        setClipToOutline(true);
        this.f15728e = rippleDrawable;
        return rippleDrawable;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        setMeasuredDimension(m18649l(), m18648k());
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        FloatingActionButton floatingActionButton = this.f15736m;
        if (floatingActionButton == null || floatingActionButton.getOnClickListener() == null || !this.f15736m.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            m18657t();
            this.f15736m.m18585B();
        }
        this.f15741r.onTouchEvent(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: p */
    public final Drawable m18653p(int i11) {
        int i12 = this.f15735l;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{i12, i12, i12, i12, i12, i12, i12, i12}, null, null));
        shapeDrawable.getPaint().setColor(i11);
        return shapeDrawable;
    }

    /* renamed from: q */
    public void m18654q(boolean z11) {
        if (z11) {
            m18658u();
        }
        setVisibility(4);
    }

    /* renamed from: r */
    public boolean m18655r() {
        return this.f15740q;
    }

    /* renamed from: s */
    public void m18656s() {
        if (this.f15739p) {
            this.f15728e = getBackground();
        }
        Drawable drawable = this.f15728e;
        if (drawable instanceof StateListDrawable) {
            ((StateListDrawable) drawable).setState(new int[]{R.attr.state_pressed});
        } else if (AbstractC4448a.m18666c()) {
            Drawable drawable2 = this.f15728e;
            if (drawable2 instanceof RippleDrawable) {
                RippleDrawable rippleDrawable = (RippleDrawable) drawable2;
                rippleDrawable.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
                rippleDrawable.setHotspot(getMeasuredWidth() / 2, getMeasuredHeight() / 2);
                rippleDrawable.setVisible(true, true);
            }
        }
        setPressed(true);
    }

    public void setCornerRadius(int i11) {
        this.f15735l = i11;
    }

    public void setFab(FloatingActionButton floatingActionButton) {
        this.f15736m = floatingActionButton;
        setShadow(floatingActionButton);
    }

    public void setHandleVisibilityChanges(boolean z11) {
        this.f15740q = z11;
    }

    public void setHideAnimation(Animation animation) {
        this.f15738o = animation;
    }

    public void setShowAnimation(Animation animation) {
        this.f15737n = animation;
    }

    public void setShowShadow(boolean z11) {
        this.f15729f = z11;
    }

    public void setUsingStyle(boolean z11) {
        this.f15739p = z11;
    }

    /* renamed from: t */
    public void m18657t() {
        if (this.f15739p) {
            this.f15728e = getBackground();
        }
        Drawable drawable = this.f15728e;
        if (drawable instanceof StateListDrawable) {
            ((StateListDrawable) drawable).setState(new int[0]);
        } else if (AbstractC4448a.m18666c()) {
            Drawable drawable2 = this.f15728e;
            if (drawable2 instanceof RippleDrawable) {
                RippleDrawable rippleDrawable = (RippleDrawable) drawable2;
                rippleDrawable.setState(new int[0]);
                rippleDrawable.setHotspot(getMeasuredWidth() / 2, getMeasuredHeight() / 2);
                rippleDrawable.setVisible(true, true);
            }
        }
        setPressed(false);
    }

    /* renamed from: u */
    public final void m18658u() {
        if (this.f15738o != null) {
            this.f15737n.cancel();
            startAnimation(this.f15738o);
        }
    }

    /* renamed from: v */
    public final void m18659v() {
        if (this.f15737n != null) {
            this.f15738o.cancel();
            startAnimation(this.f15737n);
        }
    }

    /* renamed from: w */
    public void m18660w(int i11, int i12, int i13) {
        this.f15732i = i11;
        this.f15733j = i12;
        this.f15734k = i13;
    }

    /* renamed from: x */
    public void m18661x(boolean z11) {
        if (z11) {
            m18659v();
        }
        setVisibility(0);
    }

    /* renamed from: y */
    public void m18662y() {
        LayerDrawable layerDrawable;
        if (this.f15729f) {
            layerDrawable = new LayerDrawable(new Drawable[]{new C4447c(this, null), m18652o()});
            layerDrawable.setLayerInset(1, this.f15724a + Math.abs(this.f15725b), this.f15724a + Math.abs(this.f15726c), this.f15724a + Math.abs(this.f15725b), this.f15724a + Math.abs(this.f15726c));
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{m18652o()});
        }
        setBackgroundCompat(layerDrawable);
    }

    public Label(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15729f = true;
        this.f15740q = true;
        this.f15741r = new GestureDetector(getContext(), new C4446b());
    }
}
