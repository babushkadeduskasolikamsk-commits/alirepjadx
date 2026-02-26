package androidx.core.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.view.MenuItem;
import p634u2.InterfaceMenuItemC21973b;

/* renamed from: androidx.core.view.l */
/* loaded from: classes3.dex */
public abstract class AbstractC1688l {

    /* renamed from: androidx.core.view.l$a */
    public class a implements MenuItem.OnActionExpandListener {

        /* renamed from: a */
        public final /* synthetic */ c f6416a;

        public a(c cVar) {
            this.f6416a = cVar;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f6416a.onMenuItemActionCollapse(menuItem);
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f6416a.onMenuItemActionExpand(menuItem);
        }
    }

    /* renamed from: androidx.core.view.l$b */
    public static class b {
        /* renamed from: a */
        public static MenuItem m7651a(MenuItem menuItem, char c11, int i11) {
            return menuItem.setAlphabeticShortcut(c11, i11);
        }

        /* renamed from: b */
        public static MenuItem m7652b(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setContentDescription(charSequence);
        }

        /* renamed from: c */
        public static MenuItem m7653c(MenuItem menuItem, ColorStateList colorStateList) {
            return menuItem.setIconTintList(colorStateList);
        }

        /* renamed from: d */
        public static MenuItem m7654d(MenuItem menuItem, PorterDuff.Mode mode) {
            return menuItem.setIconTintMode(mode);
        }

        /* renamed from: e */
        public static MenuItem m7655e(MenuItem menuItem, char c11, int i11) {
            return menuItem.setNumericShortcut(c11, i11);
        }

        /* renamed from: f */
        public static MenuItem m7656f(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setTooltipText(charSequence);
        }
    }

    /* renamed from: androidx.core.view.l$c */
    public interface c {
        boolean onMenuItemActionCollapse(MenuItem menuItem);

        boolean onMenuItemActionExpand(MenuItem menuItem);
    }

    /* renamed from: a */
    public static MenuItem m7643a(MenuItem menuItem, AbstractC1668b abstractC1668b) {
        return menuItem instanceof InterfaceMenuItemC21973b ? ((InterfaceMenuItemC21973b) menuItem).mo1765b(abstractC1668b) : menuItem;
    }

    /* renamed from: b */
    public static void m7644b(MenuItem menuItem, char c11, int i11) {
        if (menuItem instanceof InterfaceMenuItemC21973b) {
            ((InterfaceMenuItemC21973b) menuItem).setAlphabeticShortcut(c11, i11);
        } else if (Build.VERSION.SDK_INT >= 26) {
            b.m7651a(menuItem, c11, i11);
        }
    }

    /* renamed from: c */
    public static void m7645c(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof InterfaceMenuItemC21973b) {
            ((InterfaceMenuItemC21973b) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            b.m7652b(menuItem, charSequence);
        }
    }

    /* renamed from: d */
    public static void m7646d(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof InterfaceMenuItemC21973b) {
            ((InterfaceMenuItemC21973b) menuItem).setIconTintList(colorStateList);
        } else if (Build.VERSION.SDK_INT >= 26) {
            b.m7653c(menuItem, colorStateList);
        }
    }

    /* renamed from: e */
    public static void m7647e(MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof InterfaceMenuItemC21973b) {
            ((InterfaceMenuItemC21973b) menuItem).setIconTintMode(mode);
        } else if (Build.VERSION.SDK_INT >= 26) {
            b.m7654d(menuItem, mode);
        }
    }

    /* renamed from: f */
    public static void m7648f(MenuItem menuItem, char c11, int i11) {
        if (menuItem instanceof InterfaceMenuItemC21973b) {
            ((InterfaceMenuItemC21973b) menuItem).setNumericShortcut(c11, i11);
        } else if (Build.VERSION.SDK_INT >= 26) {
            b.m7655e(menuItem, c11, i11);
        }
    }

    /* renamed from: g */
    public static MenuItem m7649g(MenuItem menuItem, c cVar) {
        return menuItem.setOnActionExpandListener(new a(cVar));
    }

    /* renamed from: h */
    public static void m7650h(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof InterfaceMenuItemC21973b) {
            ((InterfaceMenuItemC21973b) menuItem).setTooltipText(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            b.m7656f(menuItem, charSequence);
        }
    }
}
