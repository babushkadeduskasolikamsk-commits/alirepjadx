package e20;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.StateSet;
import k10.AbstractC17635c;
import kotlin.KotlinVersion;
import p598s2.AbstractC21373b;
import t10.AbstractC21671a;

/* renamed from: e20.b */
/* loaded from: classes.dex */
public abstract class AbstractC14121b {

    /* renamed from: a */
    public static final boolean f41721a = true;

    /* renamed from: b */
    public static final int[] f41722b = {R.attr.state_pressed};

    /* renamed from: c */
    public static final int[] f41723c = {R.attr.state_hovered, R.attr.state_focused};

    /* renamed from: d */
    public static final int[] f41724d = {R.attr.state_focused};

    /* renamed from: e */
    public static final int[] f41725e = {R.attr.state_hovered};

    /* renamed from: f */
    public static final int[] f41726f = {R.attr.state_selected, R.attr.state_pressed};

    /* renamed from: g */
    public static final int[] f41727g = {R.attr.state_selected, R.attr.state_hovered, R.attr.state_focused};

    /* renamed from: h */
    public static final int[] f41728h = {R.attr.state_selected, R.attr.state_focused};

    /* renamed from: i */
    public static final int[] f41729i = {R.attr.state_selected, R.attr.state_hovered};

    /* renamed from: j */
    public static final int[] f41730j = {R.attr.state_selected};

    /* renamed from: k */
    public static final int[] f41731k = {R.attr.state_enabled, R.attr.state_pressed};

    /* renamed from: l */
    public static final String f41732l = AbstractC14121b.class.getSimpleName();

    /* renamed from: e20.b$a */
    /* loaded from: classes5.dex */
    public static class a {
        /* renamed from: b */
        public static Drawable m49900b(Context context, int i11) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setShape(1);
            return new RippleDrawable(AbstractC21671a.m69422g(context, AbstractC17635c.f50880l, ColorStateList.valueOf(0)), null, new InsetDrawable((Drawable) gradientDrawable, i11, i11, i11, i11));
        }
    }

    /* renamed from: a */
    public static ColorStateList m49893a(ColorStateList colorStateList) {
        if (f41721a) {
            int[] iArr = f41724d;
            return new ColorStateList(new int[][]{f41730j, iArr, StateSet.NOTHING}, new int[]{m49896d(colorStateList, f41726f), m49896d(colorStateList, iArr), m49896d(colorStateList, f41722b)});
        }
        int[] iArr2 = f41726f;
        int[] iArr3 = f41727g;
        int[] iArr4 = f41728h;
        int[] iArr5 = f41729i;
        int[] iArr6 = f41722b;
        int[] iArr7 = f41723c;
        int[] iArr8 = f41724d;
        int[] iArr9 = f41725e;
        return new ColorStateList(new int[][]{iArr2, iArr3, iArr4, iArr5, f41730j, iArr6, iArr7, iArr8, iArr9, StateSet.NOTHING}, new int[]{m49896d(colorStateList, iArr2), m49896d(colorStateList, iArr3), m49896d(colorStateList, iArr4), m49896d(colorStateList, iArr5), 0, m49896d(colorStateList, iArr6), m49896d(colorStateList, iArr7), m49896d(colorStateList, iArr8), m49896d(colorStateList, iArr9), 0});
    }

    /* renamed from: b */
    public static Drawable m49894b(Context context, int i11) {
        return a.m49900b(context, i11);
    }

    /* renamed from: c */
    public static int m49895c(int i11) {
        return AbstractC21373b.m68586k(i11, Math.min(Color.alpha(i11) * 2, KotlinVersion.MAX_COMPONENT_VALUE));
    }

    /* renamed from: d */
    public static int m49896d(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f41721a ? m49895c(colorForState) : colorForState;
    }

    /* renamed from: e */
    public static ColorStateList m49897e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 22 && i11 <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0) {
            Color.alpha(colorStateList.getColorForState(f41731k, 0));
        }
        return colorStateList;
    }

    /* renamed from: f */
    public static boolean m49898f(int[] iArr) {
        boolean z11 = false;
        boolean z12 = false;
        for (int i11 : iArr) {
            if (i11 == 16842910) {
                z11 = true;
            } else if (i11 == 16842908 || i11 == 16842919 || i11 == 16843623) {
                z12 = true;
            }
        }
        return z11 && z12;
    }
}
