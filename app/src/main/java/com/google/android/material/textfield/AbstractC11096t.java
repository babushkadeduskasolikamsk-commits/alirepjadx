package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.CheckableImageButton;
import e20.AbstractC14121b;
import java.util.Arrays;
import p613t2.AbstractC21672a;

/* renamed from: com.google.android.material.textfield.t */
/* loaded from: classes5.dex */
public abstract class AbstractC11096t {
    /* renamed from: a */
    public static void m40217a(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = AbstractC21672a.m69447r(drawable).mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                AbstractC21672a.m69444o(drawable, colorStateList);
            } else {
                AbstractC21672a.m69444o(drawable, ColorStateList.valueOf(colorStateList.getColorForState(m40219c(textInputLayout, checkableImageButton), colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                AbstractC21672a.m69445p(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* renamed from: b */
    public static ImageView.ScaleType m40218b(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 5 ? i11 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_XY;
    }

    /* renamed from: c */
    public static int[] m40219c(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton) {
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        return iArrCopyOf;
    }

    /* renamed from: d */
    public static void m40220d(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int colorForState = colorStateList.getColorForState(m40219c(textInputLayout, checkableImageButton), colorStateList.getDefaultColor());
        Drawable drawableMutate = AbstractC21672a.m69447r(drawable).mutate();
        AbstractC21672a.m69444o(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    /* renamed from: e */
    public static void m40221e(CheckableImageButton checkableImageButton) {
        if (Build.VERSION.SDK_INT <= 22) {
            checkableImageButton.setBackground(AbstractC14121b.m49894b(checkableImageButton.getContext(), (int) AbstractC10946e0.m39120g(checkableImageButton.getContext(), 4)));
        }
    }

    /* renamed from: f */
    public static void m40222f(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zM7243Y = ViewCompat.m7243Y(checkableImageButton);
        boolean z11 = onLongClickListener != null;
        boolean z12 = zM7243Y || z11;
        checkableImageButton.setFocusable(z12);
        checkableImageButton.setClickable(zM7243Y);
        checkableImageButton.setPressable(zM7243Y);
        checkableImageButton.setLongClickable(z11);
        ViewCompat.m7220M0(checkableImageButton, z12 ? 1 : 2);
    }

    /* renamed from: g */
    public static void m40223g(CheckableImageButton checkableImageButton, int i11) {
        checkableImageButton.setMinimumWidth(i11);
        checkableImageButton.setMinimumHeight(i11);
    }

    /* renamed from: h */
    public static void m40224h(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        m40222f(checkableImageButton, onLongClickListener);
    }

    /* renamed from: i */
    public static void m40225i(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        m40222f(checkableImageButton, onLongClickListener);
    }

    /* renamed from: j */
    public static void m40226j(CheckableImageButton checkableImageButton, ImageView.ScaleType scaleType) {
        checkableImageButton.setScaleType(scaleType);
    }
}
