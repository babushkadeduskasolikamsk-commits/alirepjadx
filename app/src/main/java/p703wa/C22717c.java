package p703wa;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase$Mode;
import com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase$Orientation;
import p549ra.AbstractC20716f;
import p549ra.AbstractC20721k;

/* renamed from: wa.c */
/* loaded from: classes4.dex */
public class C22717c extends AbstractC22716b {

    /* renamed from: n */
    public final Animation f67514n;

    /* renamed from: o */
    public final Matrix f67515o;

    /* renamed from: p */
    public float f67516p;

    /* renamed from: q */
    public float f67517q;

    /* renamed from: r */
    public final boolean f67518r;

    public C22717c(Context context, PullToRefreshBase$Mode pullToRefreshBase$Mode, PullToRefreshBase$Orientation pullToRefreshBase$Orientation, TypedArray typedArray) {
        super(context, pullToRefreshBase$Mode, pullToRefreshBase$Orientation, typedArray);
        this.f67518r = typedArray.getBoolean(AbstractC20721k.f61100F2, true);
        this.f67501b.setScaleType(ImageView.ScaleType.MATRIX);
        Matrix matrix = new Matrix();
        this.f67515o = matrix;
        this.f67501b.setImageMatrix(matrix);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 720.0f, 1, 0.5f, 1, 0.5f);
        this.f67514n = rotateAnimation;
        rotateAnimation.setInterpolator(AbstractC22716b.f67499m);
        rotateAnimation.setDuration(1200L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setRepeatMode(1);
    }

    @Override // p703wa.AbstractC22716b
    /* renamed from: a */
    public void mo72327a(Drawable drawable) {
        if (drawable != null) {
            this.f67516p = Math.round(drawable.getIntrinsicWidth() / 2.0f);
            this.f67517q = Math.round(drawable.getIntrinsicHeight() / 2.0f);
        }
    }

    @Override // p703wa.AbstractC22716b
    /* renamed from: c */
    public void mo72328c() {
        this.f67501b.clearAnimation();
        m72330d();
    }

    /* renamed from: d */
    public final void m72330d() {
        Matrix matrix = this.f67515o;
        if (matrix != null) {
            matrix.reset();
            this.f67501b.setImageMatrix(this.f67515o);
        }
    }

    @Override // p703wa.AbstractC22716b
    public int getDefaultDrawableResId() {
        return AbstractC20716f.f61025d;
    }
}
