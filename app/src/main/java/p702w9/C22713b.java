package p702w9;

import android.animation.ArgbEvaluator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import android.view.Window;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;

/* renamed from: w9.b */
/* loaded from: classes.dex */
public class C22713b {

    /* renamed from: d */
    public static float f67489d = 25.0f;

    /* renamed from: e */
    public static C22713b f67490e;

    /* renamed from: f */
    public static final TypeEvaluator f67491f = new ArgbEvaluator();

    /* renamed from: a */
    public int f67492a = -1;

    /* renamed from: b */
    public int f67493b = -1;

    /* renamed from: c */
    public int f67494c = -1;

    /* renamed from: w9.b$a */
    /* loaded from: classes4.dex */
    public static class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ Window f67495a;

        public a(Window window) {
            this.f67495a = window;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f67495a.setStatusBarColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* renamed from: a */
    public static int m72315a(int i11) {
        float[] fArr = new float[3];
        Color.colorToHSV(i11, fArr);
        fArr[2] = fArr[2] * 0.8f;
        return Color.HSVToColor(fArr);
    }

    /* renamed from: b */
    public static int m72316b(Context context, float f11) {
        float f12 = context != null ? context.getResources().getDisplayMetrics().density : Resources.getSystem().getDisplayMetrics().density;
        if (f12 <= 0.0f) {
            f12 = 160.0f;
        }
        return (int) ((f11 * f12) + 0.5f);
    }

    /* renamed from: d */
    public static C22713b m72317d() {
        if (f67490e == null) {
            synchronized (C22713b.class) {
                try {
                    if (f67490e == null) {
                        f67490e = new C22713b();
                    }
                } finally {
                }
            }
        }
        return f67490e;
    }

    /* renamed from: f */
    public static boolean m72318f() {
        return true;
    }

    /* renamed from: g */
    public static void m72319g(Activity activity, int i11, int i12) {
        Window window;
        int statusBarColor;
        if (activity == null || !m72318f() || (window = activity.getWindow()) == null || (statusBarColor = window.getStatusBarColor()) == i11) {
            return;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(f67491f, Integer.valueOf(statusBarColor), Integer.valueOf(i11));
        valueAnimatorOfObject.addUpdateListener(new a(window));
        valueAnimatorOfObject.setDuration(i12);
        valueAnimatorOfObject.setInterpolator(AbstractC22712a.f67485a);
        valueAnimatorOfObject.start();
    }

    /* renamed from: h */
    public static void m72320h(Activity activity, int i11) {
        Window window;
        if (!m72318f() || activity == null || (window = activity.getWindow()) == null || window.getStatusBarColor() == i11) {
            return;
        }
        window.setStatusBarColor(i11);
    }

    /* renamed from: i */
    public static void m72321i(Activity activity) {
        Window window;
        View decorView;
        if (activity == null || !m72318f() || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setSystemUiVisibility(1280);
    }

    /* renamed from: c */
    public void m72322c(View view, Context context) {
        if (view != null) {
            view.setPadding(0, m72323e(context), 0, 0);
        }
    }

    /* renamed from: e */
    public int m72323e(Context context) {
        int i11 = this.f67492a;
        if (i11 >= 0) {
            return i11;
        }
        if (!m72318f()) {
            this.f67492a = 0;
            return 0;
        }
        Resources resources = context != null ? context.getResources() : Resources.getSystem();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", ConstantDeviceInfo.APP_PLATFORM);
        int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
        if (dimensionPixelSize <= 0) {
            dimensionPixelSize = m72316b(context, f67489d);
        }
        if (dimensionPixelSize < 0) {
            return 0;
        }
        this.f67492a = dimensionPixelSize;
        return dimensionPixelSize;
    }
}
