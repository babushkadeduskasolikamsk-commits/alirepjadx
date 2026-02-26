package p031b3;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* renamed from: b3.a */
/* loaded from: classes.dex */
public abstract class AbstractC3280a {

    /* renamed from: b3.a$a */
    public static class a {
        /* renamed from: a */
        public static Interpolator m14923a(float f11, float f12, float f13, float f14) {
            return new PathInterpolator(f11, f12, f13, f14);
        }

        /* renamed from: b */
        public static Interpolator m14924b(Path path) {
            return new PathInterpolator(path);
        }
    }

    /* renamed from: a */
    public static Interpolator m14921a(float f11, float f12, float f13, float f14) {
        return a.m14923a(f11, f12, f13, f14);
    }

    /* renamed from: b */
    public static Interpolator m14922b(Path path) {
        return a.m14924b(path);
    }
}
