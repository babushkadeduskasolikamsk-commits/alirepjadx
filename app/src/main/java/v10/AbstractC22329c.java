package v10;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParserException;
import p613t2.AbstractC21672a;

/* renamed from: v10.c */
/* loaded from: classes.dex */
public abstract class AbstractC22329c {
    /* renamed from: a */
    public static Drawable m71216a(Drawable drawable, Drawable drawable2) {
        return m71217b(drawable, drawable2, -1, -1);
    }

    /* renamed from: b */
    public static Drawable m71217b(Drawable drawable, Drawable drawable2, int i11, int i12) {
        Drawable c22330d = drawable2;
        int iM71224i = i11;
        int intrinsicHeight = i12;
        if (drawable == null) {
            return c22330d;
        }
        if (c22330d == null) {
            return drawable;
        }
        boolean z11 = (iM71224i == -1 || intrinsicHeight == -1) ? false : true;
        if (iM71224i == -1) {
            iM71224i = m71224i(drawable, drawable2);
        }
        if (intrinsicHeight == -1) {
            intrinsicHeight = m71223h(drawable, drawable2);
        }
        if (iM71224i > drawable.getIntrinsicWidth() || intrinsicHeight > drawable.getIntrinsicHeight()) {
            float f11 = iM71224i / intrinsicHeight;
            if (f11 >= drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                intrinsicHeight = (int) (intrinsicWidth / f11);
                iM71224i = intrinsicWidth;
            } else {
                intrinsicHeight = drawable.getIntrinsicHeight();
                iM71224i = (int) (f11 * intrinsicHeight);
            }
        }
        if (Build.VERSION.SDK_INT >= 23) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable, c22330d});
            layerDrawable.setLayerSize(1, iM71224i, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            return layerDrawable;
        }
        if (z11) {
            c22330d = new C22330d(c22330d, iM71224i, intrinsicHeight);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{drawable, c22330d});
        int iMax = Math.max((drawable.getIntrinsicWidth() - iM71224i) / 2, 0);
        int iMax2 = Math.max((drawable.getIntrinsicHeight() - intrinsicHeight) / 2, 0);
        layerDrawable2.setLayerInset(1, iMax, iMax2, iMax, iMax2);
        return layerDrawable2;
    }

    /* renamed from: c */
    public static Drawable m71218c(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        return m71220e(drawable, colorStateList, mode, false);
    }

    /* renamed from: d */
    public static Drawable m71219d(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        return m71220e(drawable, colorStateList, mode, Build.VERSION.SDK_INT < 23);
    }

    /* renamed from: e */
    public static Drawable m71220e(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode, boolean z11) {
        if (drawable == null) {
            return null;
        }
        if (colorStateList == null) {
            if (z11) {
                drawable.mutate();
            }
            return drawable;
        }
        Drawable drawableMutate = AbstractC21672a.m69447r(drawable).mutate();
        if (mode != null) {
            AbstractC21672a.m69445p(drawableMutate, mode);
        }
        return drawableMutate;
    }

    /* renamed from: f */
    public static int[] m71221f(int[] iArr) {
        for (int i11 = 0; i11 < iArr.length; i11++) {
            int i12 = iArr[i11];
            if (i12 == 16842912) {
                return iArr;
            }
            if (i12 == 0) {
                int[] iArr2 = (int[]) iArr.clone();
                iArr2[i11] = 16842912;
                return iArr2;
            }
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length + 1);
        iArrCopyOf[iArr.length] = 16842912;
        return iArrCopyOf;
    }

    /* renamed from: g */
    public static ColorStateList m71222g(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !C22327a.m71214a(drawable)) {
            return null;
        }
        return C22328b.m71215a(drawable).getColorStateList();
    }

    /* renamed from: h */
    public static int m71223h(Drawable drawable, Drawable drawable2) {
        int intrinsicHeight = drawable2.getIntrinsicHeight();
        return intrinsicHeight != -1 ? intrinsicHeight : drawable.getIntrinsicHeight();
    }

    /* renamed from: i */
    public static int m71224i(Drawable drawable, Drawable drawable2) {
        int intrinsicWidth = drawable2.getIntrinsicWidth();
        return intrinsicWidth != -1 ? intrinsicWidth : drawable.getIntrinsicWidth();
    }

    /* renamed from: j */
    public static int[] m71225j(int[] iArr) {
        int[] iArr2 = new int[iArr.length];
        int i11 = 0;
        for (int i12 : iArr) {
            if (i12 != 16842912) {
                iArr2[i11] = i12;
                i11++;
            }
        }
        return iArr2;
    }

    /* renamed from: k */
    public static AttributeSet m71226k(Context context, int i11, CharSequence charSequence) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int next;
        try {
            XmlResourceParser xml = context.getResources().getXml(i11);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            if (TextUtils.equals(xml.getName(), charSequence)) {
                return Xml.asAttributeSet(xml);
            }
            throw new XmlPullParserException("Must have a <" + ((Object) charSequence) + "> start tag");
        } catch (IOException e11) {
            e = e11;
            Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i11));
            notFoundException.initCause(e);
            throw notFoundException;
        } catch (XmlPullParserException e12) {
            e = e12;
            Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i11));
            notFoundException2.initCause(e);
            throw notFoundException2;
        }
    }

    /* renamed from: l */
    public static void m71227l(Outline outline, Path path) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 30) {
            outline.setPath(path);
            return;
        }
        if (i11 >= 29) {
            try {
                outline.setConvexPath(path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            outline.setConvexPath(path);
        }
    }

    /* renamed from: m */
    public static void m71228m(RippleDrawable rippleDrawable, int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 23) {
            rippleDrawable.setRadius(i11);
            return;
        }
        try {
            try {
                RippleDrawable.class.getDeclaredMethod("setMaxRadius", Integer.TYPE).invoke(rippleDrawable, Integer.valueOf(i11));
            } catch (IllegalAccessException e11) {
                e = e11;
                throw new IllegalStateException("Couldn't set RippleDrawable radius", e);
            } catch (InvocationTargetException e12) {
                e = e12;
                throw new IllegalStateException("Couldn't set RippleDrawable radius", e);
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e13) {
            e = e13;
            throw new IllegalStateException("Couldn't set RippleDrawable radius", e);
        }
    }

    /* renamed from: n */
    public static void m71229n(Drawable drawable, int i11) {
        boolean z11 = i11 != 0;
        if (Build.VERSION.SDK_INT == 21) {
            if (z11) {
                drawable.setColorFilter(i11, PorterDuff.Mode.SRC_IN);
                return;
            } else {
                drawable.setColorFilter(null);
                return;
            }
        }
        if (z11) {
            AbstractC21672a.m69443n(drawable, i11);
        } else {
            AbstractC21672a.m69444o(drawable, null);
        }
    }

    /* renamed from: o */
    public static PorterDuffColorFilter m71230o(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(drawable.getState(), 0), mode);
    }
}
