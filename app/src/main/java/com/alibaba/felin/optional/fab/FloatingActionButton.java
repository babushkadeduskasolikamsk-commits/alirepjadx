package com.alibaba.felin.optional.fab;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.Shape;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import p549ra.AbstractC20711a;
import p549ra.AbstractC20715e;
import p549ra.AbstractC20717g;
import p549ra.AbstractC20721k;

/* loaded from: classes4.dex */
public class FloatingActionButton extends ImageButton {

    /* renamed from: c0 */
    public static final Xfermode f15576c0 = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);

    /* renamed from: A */
    public boolean f15577A;

    /* renamed from: B */
    public RectF f15578B;

    /* renamed from: C */
    public Paint f15579C;

    /* renamed from: D */
    public Paint f15580D;

    /* renamed from: E */
    public boolean f15581E;

    /* renamed from: F */
    public long f15582F;

    /* renamed from: G */
    public float f15583G;

    /* renamed from: H */
    public long f15584H;

    /* renamed from: I */
    public double f15585I;

    /* renamed from: J */
    public boolean f15586J;

    /* renamed from: K */
    public int f15587K;

    /* renamed from: L */
    public float f15588L;

    /* renamed from: M */
    public float f15589M;

    /* renamed from: N */
    public float f15590N;

    /* renamed from: O */
    public int f15591O;

    /* renamed from: P */
    public boolean f15592P;

    /* renamed from: Q */
    public boolean f15593Q;

    /* renamed from: R */
    public boolean f15594R;

    /* renamed from: S */
    public int f15595S;

    /* renamed from: V */
    public boolean f15596V;

    /* renamed from: W */
    public GestureDetector f15597W;

    /* renamed from: a */
    public int f15598a;

    /* renamed from: b */
    public boolean f15599b;

    /* renamed from: c */
    public int f15600c;

    /* renamed from: d */
    public int f15601d;

    /* renamed from: e */
    public int f15602e;

    /* renamed from: f */
    public int f15603f;

    /* renamed from: g */
    public int f15604g;

    /* renamed from: h */
    public int f15605h;

    /* renamed from: i */
    public int f15606i;

    /* renamed from: j */
    public int f15607j;

    /* renamed from: k */
    public Drawable f15608k;

    /* renamed from: l */
    public int f15609l;

    /* renamed from: m */
    public Animation f15610m;

    /* renamed from: n */
    public Animation f15611n;

    /* renamed from: o */
    public String f15612o;

    /* renamed from: p */
    public View.OnClickListener f15613p;

    /* renamed from: q */
    public Drawable f15614q;

    /* renamed from: r */
    public boolean f15615r;

    /* renamed from: s */
    public boolean f15616s;

    /* renamed from: t */
    public boolean f15617t;

    /* renamed from: u */
    public int f15618u;

    /* renamed from: v */
    public int f15619v;

    /* renamed from: w */
    public int f15620w;

    /* renamed from: x */
    public boolean f15621x;

    /* renamed from: y */
    public float f15622y;

    /* renamed from: z */
    public float f15623z;

    public static class ProgressSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<ProgressSavedState> CREATOR = new C4430a();

        /* renamed from: a */
        public float f15624a;

        /* renamed from: b */
        public float f15625b;

        /* renamed from: c */
        public float f15626c;

        /* renamed from: d */
        public int f15627d;

        /* renamed from: e */
        public int f15628e;

        /* renamed from: f */
        public int f15629f;

        /* renamed from: g */
        public int f15630g;

        /* renamed from: h */
        public boolean f15631h;

        /* renamed from: i */
        public boolean f15632i;

        /* renamed from: j */
        public boolean f15633j;

        /* renamed from: k */
        public boolean f15634k;

        /* renamed from: l */
        public boolean f15635l;

        /* renamed from: m */
        public boolean f15636m;

        /* renamed from: n */
        public boolean f15637n;

        /* renamed from: com.alibaba.felin.optional.fab.FloatingActionButton$ProgressSavedState$a */
        public static class C4430a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ProgressSavedState createFromParcel(Parcel parcel) {
                return new ProgressSavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ProgressSavedState[] newArray(int i11) {
                return new ProgressSavedState[i11];
            }
        }

        public /* synthetic */ ProgressSavedState(Parcel parcel, C4431a c4431a) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeFloat(this.f15624a);
            parcel.writeFloat(this.f15625b);
            parcel.writeInt(this.f15631h ? 1 : 0);
            parcel.writeFloat(this.f15626c);
            parcel.writeInt(this.f15627d);
            parcel.writeInt(this.f15628e);
            parcel.writeInt(this.f15629f);
            parcel.writeInt(this.f15630g);
            parcel.writeInt(this.f15632i ? 1 : 0);
            parcel.writeInt(this.f15633j ? 1 : 0);
            parcel.writeInt(this.f15634k ? 1 : 0);
            parcel.writeInt(this.f15635l ? 1 : 0);
            parcel.writeInt(this.f15636m ? 1 : 0);
            parcel.writeInt(this.f15637n ? 1 : 0);
        }

        public ProgressSavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public ProgressSavedState(Parcel parcel) {
            super(parcel);
            this.f15624a = parcel.readFloat();
            this.f15625b = parcel.readFloat();
            this.f15631h = parcel.readInt() != 0;
            this.f15626c = parcel.readFloat();
            this.f15627d = parcel.readInt();
            this.f15628e = parcel.readInt();
            this.f15629f = parcel.readInt();
            this.f15630g = parcel.readInt();
            this.f15632i = parcel.readInt() != 0;
            this.f15633j = parcel.readInt() != 0;
            this.f15634k = parcel.readInt() != 0;
            this.f15635l = parcel.readInt() != 0;
            this.f15636m = parcel.readInt() != 0;
            this.f15637n = parcel.readInt() != 0;
        }
    }

    /* renamed from: com.alibaba.felin.optional.fab.FloatingActionButton$a */
    public class C4431a extends ViewOutlineProvider {
        public C4431a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setOval(0, 0, view.getWidth(), view.getHeight());
        }
    }

    /* renamed from: com.alibaba.felin.optional.fab.FloatingActionButton$b */
    public class C4432b extends GestureDetector.SimpleOnGestureListener {
        public C4432b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            Label label = (Label) FloatingActionButton.this.getTag(AbstractC20717g.f61033h);
            if (label != null) {
                label.m18656s();
            }
            FloatingActionButton.this.m18584A();
            return super.onDown(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            Label label = (Label) FloatingActionButton.this.getTag(AbstractC20717g.f61033h);
            if (label != null) {
                label.m18657t();
            }
            FloatingActionButton.this.m18585B();
            return super.onSingleTapUp(motionEvent);
        }
    }

    /* renamed from: com.alibaba.felin.optional.fab.FloatingActionButton$c */
    public class ViewOnClickListenerC4433c implements View.OnClickListener {
        public ViewOnClickListenerC4433c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (FloatingActionButton.this.f15613p != null) {
                FloatingActionButton.this.f15613p.onClick(FloatingActionButton.this);
            }
        }
    }

    /* renamed from: com.alibaba.felin.optional.fab.FloatingActionButton$d */
    public class C4434d extends ShapeDrawable {

        /* renamed from: a */
        public int f15641a;

        /* renamed from: b */
        public int f15642b;

        public /* synthetic */ C4434d(FloatingActionButton floatingActionButton, Shape shape, C4431a c4431a) {
            this(shape);
        }

        @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            setBounds(this.f15641a, this.f15642b, FloatingActionButton.this.m18600n() - this.f15641a, FloatingActionButton.this.m18599m() - this.f15642b);
            super.draw(canvas);
        }

        public C4434d(Shape shape) {
            super(shape);
            this.f15641a = FloatingActionButton.this.m18607u() ? FloatingActionButton.this.f15601d + Math.abs(FloatingActionButton.this.f15602e) : 0;
            this.f15642b = FloatingActionButton.this.m18607u() ? Math.abs(FloatingActionButton.this.f15603f) + FloatingActionButton.this.f15601d : 0;
            if (FloatingActionButton.this.f15617t) {
                this.f15641a += FloatingActionButton.this.f15618u;
                this.f15642b += FloatingActionButton.this.f15618u;
            }
        }
    }

    /* renamed from: com.alibaba.felin.optional.fab.FloatingActionButton$e */
    public class C4435e extends Drawable {

        /* renamed from: a */
        public Paint f15644a;

        /* renamed from: b */
        public Paint f15645b;

        /* renamed from: c */
        public float f15646c;

        public /* synthetic */ C4435e(FloatingActionButton floatingActionButton, C4431a c4431a) {
            this();
        }

        /* renamed from: a */
        public final void m18615a() {
            FloatingActionButton.this.setLayerType(1, null);
            this.f15644a.setStyle(Paint.Style.FILL);
            this.f15644a.setColor(FloatingActionButton.this.f15604g);
            this.f15645b.setXfermode(FloatingActionButton.f15576c0);
            if (!FloatingActionButton.this.isInEditMode()) {
                this.f15644a.setShadowLayer(r1.f15601d, r1.f15602e, r1.f15603f, FloatingActionButton.this.f15600c);
            }
            this.f15646c = FloatingActionButton.this.getCircleSize() / 2;
            if (FloatingActionButton.this.f15617t && FloatingActionButton.this.f15596V) {
                this.f15646c += FloatingActionButton.this.f15618u;
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            canvas.drawCircle(FloatingActionButton.this.m18597k(), FloatingActionButton.this.m18598l(), this.f15646c, this.f15644a);
            canvas.drawCircle(FloatingActionButton.this.m18597k(), FloatingActionButton.this.m18598l(), this.f15646c, this.f15645b);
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

        public C4435e() {
            this.f15644a = new Paint(1);
            this.f15645b = new Paint(1);
            m18615a();
        }
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    private int getShadowX() {
        return this.f15601d + Math.abs(this.f15602e);
    }

    private int getShadowY() {
        return this.f15601d + Math.abs(this.f15603f);
    }

    @TargetApi(16)
    private void setBackgroundCompat(Drawable drawable) {
        if (AbstractC4448a.m18665b()) {
            setBackground(drawable);
        } else {
            setBackgroundDrawable(drawable);
        }
    }

    /* renamed from: A */
    public void m18584A() {
        Drawable drawable = this.f15614q;
        if (drawable instanceof StateListDrawable) {
            ((StateListDrawable) drawable).setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
        } else if (AbstractC4448a.m18666c()) {
            RippleDrawable rippleDrawable = (RippleDrawable) this.f15614q;
            rippleDrawable.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
            rippleDrawable.setHotspot(m18597k(), m18598l());
            rippleDrawable.setVisible(true, true);
        }
    }

    /* renamed from: B */
    public void m18585B() {
        Drawable drawable = this.f15614q;
        if (drawable instanceof StateListDrawable) {
            ((StateListDrawable) drawable).setState(new int[]{R.attr.state_enabled});
        } else if (AbstractC4448a.m18666c()) {
            RippleDrawable rippleDrawable = (RippleDrawable) this.f15614q;
            rippleDrawable.setState(new int[]{R.attr.state_enabled});
            rippleDrawable.setHotspot(m18597k(), m18598l());
            rippleDrawable.setVisible(true, true);
        }
    }

    /* renamed from: C */
    public void m18586C() {
        this.f15610m.cancel();
        startAnimation(this.f15611n);
    }

    /* renamed from: D */
    public void m18587D() {
        this.f15611n.cancel();
        startAnimation(this.f15610m);
    }

    /* renamed from: E */
    public final void m18588E() {
        if (this.f15577A) {
            return;
        }
        if (this.f15622y == -1.0f) {
            this.f15622y = getX();
        }
        if (this.f15623z == -1.0f) {
            this.f15623z = getY();
        }
        this.f15577A = true;
    }

    /* renamed from: F */
    public void m18589F(int i11, int i12, int i13) {
        this.f15604g = i11;
        this.f15605h = i12;
        this.f15607j = i13;
    }

    /* renamed from: G */
    public synchronized void m18590G(int i11, boolean z11) {
        if (this.f15581E) {
            return;
        }
        this.f15591O = i11;
        this.f15592P = z11;
        if (!this.f15577A) {
            this.f15594R = true;
            return;
        }
        this.f15617t = true;
        this.f15621x = true;
        m18592I();
        m18588E();
        m18594K();
        if (i11 < 0) {
            i11 = 0;
        } else {
            int i12 = this.f15595S;
            if (i11 > i12) {
                i11 = i12;
            }
        }
        float f11 = i11;
        if (f11 == this.f15590N) {
            return;
        }
        int i13 = this.f15595S;
        this.f15590N = i13 > 0 ? (f11 / i13) * 360.0f : 0.0f;
        this.f15582F = SystemClock.uptimeMillis();
        if (!z11) {
            this.f15589M = this.f15590N;
        }
        invalidate();
    }

    /* renamed from: H */
    public final void m18591H() {
        this.f15579C.setColor(this.f15620w);
        Paint paint = this.f15579C;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f15579C.setStrokeWidth(this.f15618u);
        this.f15580D.setColor(this.f15619v);
        this.f15580D.setStyle(style);
        this.f15580D.setStrokeWidth(this.f15618u);
    }

    /* renamed from: I */
    public final void m18592I() {
        int shadowX = m18607u() ? getShadowX() : 0;
        int shadowY = m18607u() ? getShadowY() : 0;
        int i11 = this.f15618u;
        this.f15578B = new RectF((i11 / 2) + shadowX, (i11 / 2) + shadowY, (m18600n() - shadowX) - (this.f15618u / 2), (m18599m() - shadowY) - (this.f15618u / 2));
    }

    /* renamed from: J */
    public void m18593J(boolean z11) {
        if (m18612z()) {
            if (z11) {
                m18587D();
            }
            super.setVisibility(0);
        }
    }

    /* renamed from: K */
    public void m18594K() {
        int iM18606t;
        int iM18605s;
        LayerDrawable layerDrawable = m18607u() ? new LayerDrawable(new Drawable[]{new C4435e(this, null), m18604r(), getIconDrawable()}) : new LayerDrawable(new Drawable[]{m18604r(), getIconDrawable()});
        if (getIconDrawable() != null) {
            int intrinsicWidth = getIconDrawable().getIntrinsicWidth();
            int intrinsicHeight = getIconDrawable().getIntrinsicHeight();
            int i11 = this.f15609l;
            iM18606t = m18606t(intrinsicWidth, intrinsicHeight, i11, i11);
            int i12 = this.f15609l;
            iM18605s = m18605s(intrinsicWidth, intrinsicHeight, i12, i12);
        } else {
            iM18606t = -1;
            iM18605s = -1;
        }
        int circleSize = getCircleSize();
        if (iM18606t <= 0) {
            iM18606t = this.f15609l;
        }
        int i13 = (circleSize - iM18606t) / 2;
        int circleSize2 = getCircleSize();
        if (iM18605s <= 0) {
            iM18605s = this.f15609l;
        }
        int i14 = (circleSize2 - iM18605s) / 2;
        int iAbs = m18607u() ? this.f15601d + Math.abs(this.f15602e) : 0;
        int iAbs2 = m18607u() ? this.f15601d + Math.abs(this.f15603f) : 0;
        if (this.f15617t) {
            int i15 = this.f15618u;
            iAbs += i15;
            iAbs2 += i15;
        }
        int i16 = iAbs + i13;
        int i17 = iAbs2 + i14;
        layerDrawable.setLayerInset(m18607u() ? 2 : 1, i16, i17, i16, i17);
        setBackgroundCompat(layerDrawable);
    }

    /* renamed from: L */
    public final void m18595L() {
        float x11;
        float y11;
        if (this.f15617t) {
            x11 = this.f15622y > getX() ? getX() + this.f15618u : getX() - this.f15618u;
            y11 = this.f15623z > getY() ? getY() + this.f15618u : getY() - this.f15618u;
        } else {
            x11 = this.f15622y;
            y11 = this.f15623z;
        }
        setX(x11);
        setY(y11);
    }

    /* renamed from: M */
    public final void m18596M(long j11) {
        long j12 = this.f15584H;
        if (j12 < 200) {
            this.f15584H = j12 + j11;
            return;
        }
        double d11 = this.f15585I + j11;
        this.f15585I = d11;
        if (d11 > 500.0d) {
            this.f15585I = d11 - 500.0d;
            this.f15584H = 0L;
            this.f15586J = !this.f15586J;
        }
        float fCos = (((float) Math.cos(((this.f15585I / 500.0d) + 1.0d) * 3.141592653589793d)) / 2.0f) + 0.5f;
        float f11 = 270 - this.f15587K;
        if (this.f15586J) {
            this.f15588L = fCos * f11;
            return;
        }
        float f12 = f11 * (1.0f - fCos);
        this.f15589M += this.f15588L - f12;
        this.f15588L = f12;
    }

    public int getButtonSize() {
        return this.f15598a;
    }

    public int getCircleSize() {
        return getResources().getDimensionPixelSize(this.f15598a == 0 ? AbstractC20715e.f61020m : AbstractC20715e.f61019l);
    }

    public int getColorDisabled() {
        return this.f15606i;
    }

    public int getColorNormal() {
        return this.f15604g;
    }

    public int getColorPressed() {
        return this.f15605h;
    }

    public int getColorRipple() {
        return this.f15607j;
    }

    public Animation getHideAnimation() {
        return this.f15611n;
    }

    public Drawable getIconDrawable() {
        Drawable drawable = this.f15608k;
        return drawable != null ? drawable : new ColorDrawable(0);
    }

    public String getLabelText() {
        return this.f15612o;
    }

    public Label getLabelView() {
        return (Label) getTag(AbstractC20717g.f61033h);
    }

    public int getLabelVisibility() {
        Label labelView = getLabelView();
        if (labelView != null) {
            return labelView.getVisibility();
        }
        return -1;
    }

    public synchronized int getMax() {
        return this.f15595S;
    }

    public View.OnClickListener getOnClickListener() {
        return this.f15613p;
    }

    public synchronized int getProgress() {
        return this.f15581E ? 0 : this.f15591O;
    }

    public int getShadowColor() {
        return this.f15600c;
    }

    public int getShadowRadius() {
        return this.f15601d;
    }

    public int getShadowXOffset() {
        return this.f15602e;
    }

    public int getShadowYOffset() {
        return this.f15603f;
    }

    public Animation getShowAnimation() {
        return this.f15610m;
    }

    /* renamed from: k */
    public final float m18597k() {
        return getMeasuredWidth() / 2;
    }

    /* renamed from: l */
    public final float m18598l() {
        return getMeasuredHeight() / 2;
    }

    /* renamed from: m */
    public final int m18599m() {
        int circleSize = getCircleSize() + m18601o();
        return this.f15617t ? circleSize + (this.f15618u * 2) : circleSize;
    }

    /* renamed from: n */
    public final int m18600n() {
        int circleSize = getCircleSize() + m18602p();
        return this.f15617t ? circleSize + (this.f15618u * 2) : circleSize;
    }

    /* renamed from: o */
    public int m18601o() {
        if (m18607u()) {
            return getShadowY() * 2;
        }
        return 0;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f11;
        float f12;
        super.onDraw(canvas);
        if (this.f15617t) {
            if (this.f15596V) {
                canvas.drawArc(this.f15578B, 360.0f, 360.0f, false, this.f15579C);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            boolean z11 = true;
            if (this.f15581E) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.f15582F;
                float f13 = (jUptimeMillis * this.f15583G) / 1000.0f;
                m18596M(jUptimeMillis);
                float f14 = this.f15589M + f13;
                this.f15589M = f14;
                if (f14 > 360.0f) {
                    this.f15589M = f14 - 360.0f;
                }
                this.f15582F = SystemClock.uptimeMillis();
                float f15 = this.f15589M - 90.0f;
                float f16 = this.f15587K + this.f15588L;
                if (isInEditMode()) {
                    f11 = 0.0f;
                    f12 = 135.0f;
                } else {
                    f11 = f15;
                    f12 = f16;
                }
                canvas2.drawArc(this.f15578B, f11, f12, false, this.f15580D);
            } else {
                if (this.f15589M != this.f15590N) {
                    float fUptimeMillis = ((SystemClock.uptimeMillis() - this.f15582F) / 1000.0f) * this.f15583G;
                    float f17 = this.f15589M;
                    float f18 = this.f15590N;
                    if (f17 > f18) {
                        this.f15589M = Math.max(f17 - fUptimeMillis, f18);
                    } else {
                        this.f15589M = Math.min(f17 + fUptimeMillis, f18);
                    }
                    this.f15582F = SystemClock.uptimeMillis();
                } else {
                    z11 = false;
                }
                canvas2.drawArc(this.f15578B, -90.0f, this.f15589M, false, this.f15580D);
            }
            if (z11) {
                invalidate();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i11, int i12) {
        setMeasuredDimension(m18600n(), m18599m());
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ProgressSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ProgressSavedState progressSavedState = (ProgressSavedState) parcelable;
        super.onRestoreInstanceState(progressSavedState.getSuperState());
        this.f15589M = progressSavedState.f15624a;
        this.f15590N = progressSavedState.f15625b;
        this.f15583G = progressSavedState.f15626c;
        this.f15618u = progressSavedState.f15628e;
        this.f15619v = progressSavedState.f15629f;
        this.f15620w = progressSavedState.f15630g;
        this.f15593Q = progressSavedState.f15634k;
        this.f15594R = progressSavedState.f15635l;
        this.f15591O = progressSavedState.f15627d;
        this.f15592P = progressSavedState.f15636m;
        this.f15596V = progressSavedState.f15637n;
        this.f15582F = SystemClock.uptimeMillis();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        ProgressSavedState progressSavedState = new ProgressSavedState(super.onSaveInstanceState());
        progressSavedState.f15624a = this.f15589M;
        progressSavedState.f15625b = this.f15590N;
        progressSavedState.f15626c = this.f15583G;
        progressSavedState.f15628e = this.f15618u;
        progressSavedState.f15629f = this.f15619v;
        progressSavedState.f15630g = this.f15620w;
        boolean z11 = this.f15581E;
        progressSavedState.f15634k = z11;
        progressSavedState.f15635l = this.f15617t && this.f15591O > 0 && !z11;
        progressSavedState.f15627d = this.f15591O;
        progressSavedState.f15636m = this.f15592P;
        progressSavedState.f15637n = this.f15596V;
        return progressSavedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        m18588E();
        if (this.f15593Q) {
            setIndeterminate(true);
            this.f15593Q = false;
        } else if (this.f15594R) {
            m18590G(this.f15591O, this.f15592P);
            this.f15594R = false;
        } else if (this.f15621x) {
            m18595L();
            this.f15621x = false;
        }
        super.onSizeChanged(i11, i12, i13, i14);
        m18592I();
        m18591H();
        m18594K();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f15613p != null && isEnabled()) {
            Label label = (Label) getTag(AbstractC20717g.f61033h);
            if (label == null) {
                return super.onTouchEvent(motionEvent);
            }
            int action = motionEvent.getAction();
            if (action == 1 || action == 3) {
                label.m18657t();
                m18585B();
            }
            this.f15597W.onTouchEvent(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: p */
    public int m18602p() {
        if (m18607u()) {
            return getShadowX() * 2;
        }
        return 0;
    }

    /* renamed from: q */
    public final Drawable m18603q(int i11) {
        C4434d c4434d = new C4434d(this, new OvalShape(), null);
        c4434d.getPaint().setColor(i11);
        return c4434d;
    }

    /* renamed from: r */
    public final Drawable m18604r() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, m18603q(this.f15606i));
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, m18603q(this.f15605h));
        stateListDrawable.addState(new int[0], m18603q(this.f15604g));
        if (!AbstractC4448a.m18666c()) {
            this.f15614q = stateListDrawable;
            return stateListDrawable;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{this.f15607j}), stateListDrawable, null);
        setOutlineProvider(new C4431a());
        setClipToOutline(true);
        this.f15614q = rippleDrawable;
        return rippleDrawable;
    }

    /* renamed from: s */
    public final int m18605s(int i11, int i12, int i13, int i14) {
        float f11 = i12 * 1.0f;
        return (int) (f11 / Math.max((i11 * 1.0f) / i13, f11 / i14));
    }

    public void setButtonSize(int i11) {
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("Use @FabSize constants only!");
        }
        if (this.f15598a != i11) {
            this.f15598a = i11;
            m18594K();
        }
    }

    public void setColorDisabled(int i11) {
        if (i11 != this.f15606i) {
            this.f15606i = i11;
            m18594K();
        }
    }

    public void setColorDisabledResId(int i11) {
        setColorDisabled(getResources().getColor(i11));
    }

    public void setColorNormal(int i11) {
        if (this.f15604g != i11) {
            this.f15604g = i11;
            m18594K();
        }
    }

    public void setColorNormalResId(int i11) {
        setColorNormal(getResources().getColor(i11));
    }

    public void setColorPressed(int i11) {
        if (i11 != this.f15605h) {
            this.f15605h = i11;
            m18594K();
        }
    }

    public void setColorPressedResId(int i11) {
        setColorPressed(getResources().getColor(i11));
    }

    public void setColorRipple(int i11) {
        if (i11 != this.f15607j) {
            this.f15607j = i11;
            m18594K();
        }
    }

    public void setColorRippleResId(int i11) {
        setColorRipple(getResources().getColor(i11));
    }

    @Override // android.view.View
    public void setElevation(float f11) {
        if (!AbstractC4448a.m18666c() || f11 <= 0.0f) {
            return;
        }
        super.setElevation(f11);
        if (!isInEditMode()) {
            this.f15615r = true;
            this.f15599b = false;
        }
        m18594K();
    }

    @TargetApi(21)
    public void setElevationCompat(float f11) {
        this.f15600c = 637534208;
        float f12 = f11 / 2.0f;
        this.f15601d = Math.round(f12);
        this.f15602e = 0;
        if (this.f15598a == 0) {
            f12 = f11;
        }
        this.f15603f = Math.round(f12);
        if (!AbstractC4448a.m18666c()) {
            this.f15599b = true;
            m18594K();
            return;
        }
        super.setElevation(f11);
        this.f15616s = true;
        this.f15599b = false;
        m18594K();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            setLayoutParams(layoutParams);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        Label label = (Label) getTag(AbstractC20717g.f61033h);
        if (label != null) {
            label.setEnabled(z11);
        }
    }

    public void setHideAnimation(Animation animation) {
        this.f15611n = animation;
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f15608k != drawable) {
            this.f15608k = drawable;
            m18594K();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i11) throws Resources.NotFoundException {
        Drawable drawable = getResources().getDrawable(i11);
        if (this.f15608k != drawable) {
            this.f15608k = drawable;
            m18594K();
        }
    }

    public synchronized void setIndeterminate(boolean z11) {
        if (!z11) {
            try {
                this.f15589M = 0.0f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f15617t = z11;
        this.f15621x = true;
        this.f15581E = z11;
        this.f15582F = SystemClock.uptimeMillis();
        m18592I();
        m18588E();
        m18594K();
    }

    public void setLabelText(String str) {
        this.f15612o = str;
        Label labelView = getLabelView();
        if (labelView != null) {
            labelView.setText(str);
        }
    }

    public void setLabelVisibility(int i11) {
        Label labelView = getLabelView();
        if (labelView != null) {
            labelView.setVisibility(i11);
            labelView.setHandleVisibilityChanges(i11 == 0);
        }
    }

    @Override // android.view.View
    @TargetApi(21)
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && this.f15616s) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin += getShadowX();
            marginLayoutParams.topMargin += getShadowY();
            marginLayoutParams.rightMargin += getShadowX();
            marginLayoutParams.bottomMargin += getShadowY();
        }
        super.setLayoutParams(layoutParams);
    }

    public synchronized void setMax(int i11) {
        this.f15595S = i11;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.f15613p = onClickListener;
        View view = (View) getTag(AbstractC20717g.f61033h);
        if (view != null) {
            view.setOnClickListener(new ViewOnClickListenerC4433c());
        }
    }

    public void setShadowColor(int i11) {
        if (this.f15600c != i11) {
            this.f15600c = i11;
            m18594K();
        }
    }

    public void setShadowColorResource(int i11) throws Resources.NotFoundException {
        int color = getResources().getColor(i11);
        if (this.f15600c != color) {
            this.f15600c = color;
            m18594K();
        }
    }

    public void setShadowRadius(int i11) throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i11);
        if (this.f15601d != dimensionPixelSize) {
            this.f15601d = dimensionPixelSize;
            requestLayout();
            m18594K();
        }
    }

    public void setShadowXOffset(int i11) throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i11);
        if (this.f15602e != dimensionPixelSize) {
            this.f15602e = dimensionPixelSize;
            requestLayout();
            m18594K();
        }
    }

    public void setShadowYOffset(int i11) throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i11);
        if (this.f15603f != dimensionPixelSize) {
            this.f15603f = dimensionPixelSize;
            requestLayout();
            m18594K();
        }
    }

    public void setShowAnimation(Animation animation) {
        this.f15610m = animation;
    }

    public synchronized void setShowProgressBackground(boolean z11) {
        this.f15596V = z11;
    }

    public void setShowShadow(boolean z11) {
        if (this.f15599b != z11) {
            this.f15599b = z11;
            m18594K();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        Label label = (Label) getTag(AbstractC20717g.f61033h);
        if (label != null) {
            label.setVisibility(i11);
        }
    }

    /* renamed from: t */
    public final int m18606t(int i11, int i12, int i13, int i14) {
        float f11 = i11 * 1.0f;
        return (int) (f11 / Math.max(f11 / i13, (i12 * 1.0f) / i14));
    }

    /* renamed from: u */
    public boolean m18607u() {
        return !this.f15615r && this.f15599b;
    }

    /* renamed from: v */
    public void m18608v(boolean z11) {
        if (m18612z()) {
            return;
        }
        if (z11) {
            m18586C();
        }
        super.setVisibility(4);
    }

    /* renamed from: w */
    public final void m18609w(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC20721k.f61262r0, i11, 0);
        this.f15604g = typedArrayObtainStyledAttributes.getColor(AbstractC20721k.f61270t0, -2473162);
        this.f15605h = typedArrayObtainStyledAttributes.getColor(AbstractC20721k.f61274u0, -1617853);
        this.f15606i = typedArrayObtainStyledAttributes.getColor(AbstractC20721k.f61266s0, -5592406);
        this.f15607j = typedArrayObtainStyledAttributes.getColor(AbstractC20721k.f61278v0, -1711276033);
        this.f15599b = typedArrayObtainStyledAttributes.getBoolean(AbstractC20721k.f61118K0, true);
        this.f15600c = typedArrayObtainStyledAttributes.getColor(AbstractC20721k.f61098F0, 1711276032);
        this.f15601d = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC20721k.f61102G0, this.f15601d);
        this.f15602e = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC20721k.f61106H0, this.f15602e);
        this.f15603f = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC20721k.f61110I0, this.f15603f);
        this.f15598a = typedArrayObtainStyledAttributes.getInt(AbstractC20721k.f61122L0, 0);
        this.f15612o = typedArrayObtainStyledAttributes.getString(AbstractC20721k.f61290y0);
        this.f15593Q = typedArrayObtainStyledAttributes.getBoolean(AbstractC20721k.f61086C0, false);
        this.f15619v = typedArrayObtainStyledAttributes.getColor(AbstractC20721k.f61082B0, -16738680);
        this.f15620w = typedArrayObtainStyledAttributes.getColor(AbstractC20721k.f61078A0, 1291845632);
        this.f15595S = typedArrayObtainStyledAttributes.getInt(AbstractC20721k.f61090D0, this.f15595S);
        this.f15596V = typedArrayObtainStyledAttributes.getBoolean(AbstractC20721k.f61094E0, true);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC20721k.f61294z0)) {
            this.f15591O = typedArrayObtainStyledAttributes.getInt(AbstractC20721k.f61294z0, 0);
            this.f15594R = true;
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC20721k.f61282w0)) {
            float dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC20721k.f61282w0, 0);
            if (isInEditMode()) {
                setElevation(dimensionPixelOffset);
            } else {
                setElevationCompat(dimensionPixelOffset);
            }
        }
        m18611y(typedArrayObtainStyledAttributes);
        m18610x(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        if (isInEditMode()) {
            if (this.f15593Q) {
                setIndeterminate(true);
            } else if (this.f15594R) {
                m18588E();
                m18590G(this.f15591O, false);
            }
        }
        setClickable(true);
    }

    /* renamed from: x */
    public final void m18610x(TypedArray typedArray) {
        this.f15611n = AnimationUtils.loadAnimation(getContext(), typedArray.getResourceId(AbstractC20721k.f61286x0, AbstractC20711a.f60971a));
    }

    /* renamed from: y */
    public final void m18611y(TypedArray typedArray) {
        this.f15610m = AnimationUtils.loadAnimation(getContext(), typedArray.getResourceId(AbstractC20721k.f61114J0, AbstractC20711a.f60972b));
    }

    /* renamed from: z */
    public boolean m18612z() {
        return getVisibility() == 4;
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15601d = AbstractC4448a.m18664a(getContext(), 4.0f);
        this.f15602e = AbstractC4448a.m18664a(getContext(), 1.0f);
        this.f15603f = AbstractC4448a.m18664a(getContext(), 3.0f);
        this.f15609l = AbstractC4448a.m18664a(getContext(), 24.0f);
        this.f15618u = AbstractC4448a.m18664a(getContext(), 6.0f);
        this.f15622y = -1.0f;
        this.f15623z = -1.0f;
        this.f15578B = new RectF();
        this.f15579C = new Paint(1);
        this.f15580D = new Paint(1);
        this.f15583G = 195.0f;
        this.f15584H = 0L;
        this.f15586J = true;
        this.f15587K = 16;
        this.f15595S = 100;
        this.f15597W = new GestureDetector(getContext(), new C4432b());
        m18609w(context, attributeSet, i11);
    }

    public void setShadowRadius(float f11) {
        this.f15601d = AbstractC4448a.m18664a(getContext(), f11);
        requestLayout();
        m18594K();
    }

    public void setShadowXOffset(float f11) {
        this.f15602e = AbstractC4448a.m18664a(getContext(), f11);
        requestLayout();
        m18594K();
    }

    public void setShadowYOffset(float f11) {
        this.f15603f = AbstractC4448a.m18664a(getContext(), f11);
        requestLayout();
        m18594K();
    }
}
