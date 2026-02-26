package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;

/* renamed from: androidx.core.widget.e */
/* loaded from: classes3.dex */
public abstract class AbstractC1728e {

    /* renamed from: androidx.core.widget.e$a */
    public static class a {
        /* renamed from: a */
        public static ColorStateList m7893a(ImageView imageView) {
            return imageView.getImageTintList();
        }

        /* renamed from: b */
        public static PorterDuff.Mode m7894b(ImageView imageView) {
            return imageView.getImageTintMode();
        }

        /* renamed from: c */
        public static void m7895c(ImageView imageView, ColorStateList colorStateList) {
            imageView.setImageTintList(colorStateList);
        }

        /* renamed from: d */
        public static void m7896d(ImageView imageView, PorterDuff.Mode mode) {
            imageView.setImageTintMode(mode);
        }
    }

    /* renamed from: a */
    public static ColorStateList m7889a(ImageView imageView) {
        return a.m7893a(imageView);
    }

    /* renamed from: b */
    public static PorterDuff.Mode m7890b(ImageView imageView) {
        return a.m7894b(imageView);
    }

    /* renamed from: c */
    public static void m7891c(ImageView imageView, ColorStateList colorStateList) {
        Drawable drawable;
        int i11 = Build.VERSION.SDK_INT;
        a.m7895c(imageView, colorStateList);
        if (i11 != 21 || (drawable = imageView.getDrawable()) == null || a.m7893a(imageView) == null) {
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(imageView.getDrawableState());
        }
        imageView.setImageDrawable(drawable);
    }

    /* renamed from: d */
    public static void m7892d(ImageView imageView, PorterDuff.Mode mode) {
        Drawable drawable;
        int i11 = Build.VERSION.SDK_INT;
        a.m7896d(imageView, mode);
        if (i11 != 21 || (drawable = imageView.getDrawable()) == null || a.m7893a(imageView) == null) {
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(imageView.getDrawableState());
        }
        imageView.setImageDrawable(drawable);
    }
}
