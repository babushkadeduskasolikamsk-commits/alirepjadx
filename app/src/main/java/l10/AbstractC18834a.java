package l10;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import p422n3.C19369a;
import p422n3.C19370b;
import p422n3.C19371c;

/* renamed from: l10.a */
/* loaded from: classes.dex */
public abstract class AbstractC18834a {

    /* renamed from: a */
    public static final TimeInterpolator f54913a = new LinearInterpolator();

    /* renamed from: b */
    public static final TimeInterpolator f54914b = new C19370b();

    /* renamed from: c */
    public static final TimeInterpolator f54915c = new C19369a();

    /* renamed from: d */
    public static final TimeInterpolator f54916d = new C19371c();

    /* renamed from: e */
    public static final TimeInterpolator f54917e = new DecelerateInterpolator();

    /* renamed from: a */
    public static float m60534a(float f11, float f12, float f13) {
        return f11 + (f13 * (f12 - f11));
    }

    /* renamed from: b */
    public static float m60535b(float f11, float f12, float f13, float f14, float f15) {
        return f15 <= f13 ? f11 : f15 >= f14 ? f12 : m60534a(f11, f12, (f15 - f13) / (f14 - f13));
    }

    /* renamed from: c */
    public static int m60536c(int i11, int i12, float f11) {
        return i11 + Math.round(f11 * (i12 - i11));
    }
}
