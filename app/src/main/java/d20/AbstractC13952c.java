package d20;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import androidx.appcompat.widget.C0663o0;
import k10.AbstractC17645m;
import p404m0.AbstractC19008a;

/* renamed from: d20.c */
/* loaded from: classes.dex */
public abstract class AbstractC13952c {
    /* renamed from: a */
    public static ColorStateList m49397a(Context context, TypedArray typedArray, int i11) {
        int resourceId;
        ColorStateList colorStateListM60965a;
        return (!typedArray.hasValue(i11) || (resourceId = typedArray.getResourceId(i11, 0)) == 0 || (colorStateListM60965a = AbstractC19008a.m60965a(context, resourceId)) == null) ? typedArray.getColorStateList(i11) : colorStateListM60965a;
    }

    /* renamed from: b */
    public static ColorStateList m49398b(Context context, C0663o0 c0663o0, int i11) {
        int iM2360n;
        ColorStateList colorStateListM60965a;
        return (!c0663o0.m2365s(i11) || (iM2360n = c0663o0.m2360n(i11, 0)) == 0 || (colorStateListM60965a = AbstractC19008a.m60965a(context, iM2360n)) == null) ? c0663o0.m2349c(i11) : colorStateListM60965a;
    }

    /* renamed from: c */
    public static int m49399c(TypedValue typedValue) {
        return Build.VERSION.SDK_INT >= 22 ? typedValue.getComplexUnit() : typedValue.data & 15;
    }

    /* renamed from: d */
    public static int m49400d(Context context, TypedArray typedArray, int i11, int i12) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i11, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i11, i12);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i12);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    /* renamed from: e */
    public static Drawable m49401e(Context context, TypedArray typedArray, int i11) {
        int resourceId;
        Drawable drawableM60966b;
        return (!typedArray.hasValue(i11) || (resourceId = typedArray.getResourceId(i11, 0)) == 0 || (drawableM60966b = AbstractC19008a.m60966b(context, resourceId)) == null) ? typedArray.getDrawable(i11) : drawableM60966b;
    }

    /* renamed from: f */
    public static float m49402f(Context context) {
        return context.getResources().getConfiguration().fontScale;
    }

    /* renamed from: g */
    public static int m49403g(TypedArray typedArray, int i11, int i12) {
        return typedArray.hasValue(i11) ? i11 : i12;
    }

    /* renamed from: h */
    public static C13953d m49404h(Context context, TypedArray typedArray, int i11) {
        int resourceId;
        if (!typedArray.hasValue(i11) || (resourceId = typedArray.getResourceId(i11, 0)) == 0) {
            return null;
        }
        return new C13953d(context, resourceId);
    }

    /* renamed from: i */
    public static int m49405i(Context context, int i11, int i12) throws Resources.NotFoundException {
        if (i11 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i11, AbstractC17645m.f51457Oa);
            TypedValue typedValue = new TypedValue();
            boolean value = typedArrayObtainStyledAttributes.getValue(AbstractC17645m.f51471Pa, typedValue);
            typedArrayObtainStyledAttributes.recycle();
            if (value) {
                return m49399c(typedValue) == 2 ? Math.round(TypedValue.complexToFloat(typedValue.data) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
            }
        }
        return i12;
    }

    /* renamed from: j */
    public static boolean m49406j(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    /* renamed from: k */
    public static boolean m49407k(Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }
}
