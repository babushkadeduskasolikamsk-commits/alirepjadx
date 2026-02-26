package p703wa;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase$Mode;
import com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase$Orientation;
import p549ra.AbstractC20716f;

/* renamed from: wa.a */
/* loaded from: classes4.dex */
public class C22715a extends AbstractC22716b {

    /* renamed from: n */
    public final Animation f67496n;

    /* renamed from: o */
    public final Animation f67497o;

    /* renamed from: wa.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f67498a;

        static {
            int[] iArr = new int[PullToRefreshBase$Mode.values().length];
            f67498a = iArr;
            try {
                iArr[PullToRefreshBase$Mode.PULL_FROM_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f67498a[PullToRefreshBase$Mode.PULL_FROM_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C22715a(Context context, PullToRefreshBase$Mode pullToRefreshBase$Mode, PullToRefreshBase$Orientation pullToRefreshBase$Orientation, TypedArray typedArray) {
        super(context, pullToRefreshBase$Mode, pullToRefreshBase$Orientation, typedArray);
        float f11 = pullToRefreshBase$Mode == PullToRefreshBase$Mode.PULL_FROM_START ? -180 : 180;
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, f11, 1, 0.5f, 1, 0.5f);
        this.f67496n = rotateAnimation;
        Interpolator interpolator = AbstractC22716b.f67499m;
        rotateAnimation.setInterpolator(interpolator);
        rotateAnimation.setDuration(150L);
        rotateAnimation.setFillAfter(true);
        RotateAnimation rotateAnimation2 = new RotateAnimation(f11, 0.0f, 1, 0.5f, 1, 0.5f);
        this.f67497o = rotateAnimation2;
        rotateAnimation2.setInterpolator(interpolator);
        rotateAnimation2.setDuration(150L);
        rotateAnimation2.setFillAfter(true);
    }

    private float getDrawableRotationAngle() {
        int i11 = a.f67498a[this.f67507h.ordinal()];
        return i11 != 1 ? (i11 == 2 && this.f67508i == PullToRefreshBase$Orientation.HORIZONTAL) ? 270.0f : 0.0f : this.f67508i == PullToRefreshBase$Orientation.HORIZONTAL ? 90.0f : 180.0f;
    }

    @Override // p703wa.AbstractC22716b
    /* renamed from: a */
    public void mo72327a(Drawable drawable) {
        if (drawable != null) {
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            ViewGroup.LayoutParams layoutParams = this.f67501b.getLayoutParams();
            int iMax = Math.max(intrinsicHeight, intrinsicWidth);
            layoutParams.height = iMax;
            layoutParams.width = iMax;
            this.f67501b.requestLayout();
            this.f67501b.setScaleType(ImageView.ScaleType.MATRIX);
            Matrix matrix = new Matrix();
            matrix.postTranslate((layoutParams.width - intrinsicWidth) / 2.0f, (layoutParams.height - intrinsicHeight) / 2.0f);
            matrix.postRotate(getDrawableRotationAngle(), layoutParams.width / 2.0f, layoutParams.height / 2.0f);
            this.f67501b.setImageMatrix(matrix);
        }
    }

    @Override // p703wa.AbstractC22716b
    /* renamed from: c */
    public void mo72328c() {
        this.f67501b.clearAnimation();
        this.f67503d.setVisibility(8);
        this.f67501b.setVisibility(0);
    }

    @Override // p703wa.AbstractC22716b
    public int getDefaultDrawableResId() {
        return AbstractC20716f.f61024c;
    }
}
