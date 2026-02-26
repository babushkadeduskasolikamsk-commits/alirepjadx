package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import p207f4.AbstractC14422a;

/* renamed from: androidx.swiperefreshlayout.widget.a */
/* loaded from: classes.dex */
public class C2818a extends ImageView {

    /* renamed from: a */
    public Animation.AnimationListener f10127a;

    /* renamed from: b */
    public int f10128b;

    /* renamed from: c */
    public int f10129c;

    /* renamed from: androidx.swiperefreshlayout.widget.a$a */
    /* loaded from: classes3.dex */
    public static class a extends OvalShape {

        /* renamed from: a */
        public Paint f10130a = new Paint();

        /* renamed from: b */
        public int f10131b;

        /* renamed from: c */
        public C2818a f10132c;

        public a(C2818a c2818a, int i11) {
            this.f10132c = c2818a;
            this.f10131b = i11;
            m13252a((int) rect().width());
        }

        /* renamed from: a */
        public final void m13252a(int i11) {
            float f11 = i11 / 2;
            this.f10130a.setShader(new RadialGradient(f11, f11, this.f10131b, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            float width = this.f10132c.getWidth() / 2;
            float height = this.f10132c.getHeight() / 2;
            canvas.drawCircle(width, height, width, this.f10130a);
            canvas.drawCircle(width, height, r0 - this.f10131b, paint);
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void onResize(float f11, float f12) {
            super.onResize(f11, f12);
            m13252a((int) f11);
        }
    }

    public C2818a(Context context) {
        ShapeDrawable shapeDrawable;
        super(context);
        float f11 = getContext().getResources().getDisplayMetrics().density;
        int i11 = (int) (1.75f * f11);
        int i12 = (int) (0.0f * f11);
        this.f10128b = (int) (3.5f * f11);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(AbstractC14422a.f42679f);
        this.f10129c = typedArrayObtainStyledAttributes.getColor(AbstractC14422a.f42680g, -328966);
        typedArrayObtainStyledAttributes.recycle();
        if (m13250a()) {
            shapeDrawable = new ShapeDrawable(new OvalShape());
            ViewCompat.m7214J0(this, f11 * 4.0f);
        } else {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new a(this, this.f10128b));
            setLayerType(1, shapeDrawable2.getPaint());
            shapeDrawable2.getPaint().setShadowLayer(this.f10128b, i12, i11, 503316480);
            int i13 = this.f10128b;
            setPadding(i13, i13, i13, i13);
            shapeDrawable = shapeDrawable2;
        }
        shapeDrawable.getPaint().setColor(this.f10129c);
        ViewCompat.m7206F0(this, shapeDrawable);
    }

    /* renamed from: a */
    public final boolean m13250a() {
        return true;
    }

    /* renamed from: b */
    public void m13251b(Animation.AnimationListener animationListener) {
        this.f10127a = animationListener;
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.f10127a;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.f10127a;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (m13250a()) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth() + (this.f10128b * 2), getMeasuredHeight() + (this.f10128b * 2));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i11);
            this.f10129c = i11;
        }
    }
}
