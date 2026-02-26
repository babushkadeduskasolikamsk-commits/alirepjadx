package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;

/* renamed from: androidx.core.widget.b */
/* loaded from: classes3.dex */
public abstract class AbstractC1725b {

    /* renamed from: androidx.core.widget.b$a */
    public static class a {
        /* renamed from: a */
        public static Drawable m7868a(CheckedTextView checkedTextView) {
            return checkedTextView.getCheckMarkDrawable();
        }
    }

    /* renamed from: androidx.core.widget.b$b */
    public static class b {
        /* renamed from: a */
        public static void m7869a(CheckedTextView checkedTextView, ColorStateList colorStateList) {
            checkedTextView.setCheckMarkTintList(colorStateList);
        }

        /* renamed from: b */
        public static void m7870b(CheckedTextView checkedTextView, PorterDuff.Mode mode) {
            checkedTextView.setCheckMarkTintMode(mode);
        }
    }

    /* renamed from: a */
    public static Drawable m7865a(CheckedTextView checkedTextView) {
        return a.m7868a(checkedTextView);
    }

    /* renamed from: b */
    public static void m7866b(CheckedTextView checkedTextView, ColorStateList colorStateList) {
        b.m7869a(checkedTextView, colorStateList);
    }

    /* renamed from: c */
    public static void m7867c(CheckedTextView checkedTextView, PorterDuff.Mode mode) {
        b.m7870b(checkedTextView, mode);
    }
}
