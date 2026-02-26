package p634u2;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;
import android.view.View;
import androidx.core.view.AbstractC1668b;

/* renamed from: u2.b */
/* loaded from: classes.dex */
public interface InterfaceMenuItemC21973b extends MenuItem {
    /* renamed from: a */
    AbstractC1668b mo1764a();

    /* renamed from: b */
    InterfaceMenuItemC21973b mo1765b(AbstractC1668b abstractC1668b);

    @Override // android.view.MenuItem
    boolean collapseActionView();

    @Override // android.view.MenuItem
    boolean expandActionView();

    @Override // android.view.MenuItem
    View getActionView();

    @Override // android.view.MenuItem
    int getAlphabeticModifiers();

    @Override // android.view.MenuItem
    CharSequence getContentDescription();

    @Override // android.view.MenuItem
    ColorStateList getIconTintList();

    @Override // android.view.MenuItem
    PorterDuff.Mode getIconTintMode();

    @Override // android.view.MenuItem
    int getNumericModifiers();

    @Override // android.view.MenuItem
    CharSequence getTooltipText();

    @Override // android.view.MenuItem
    boolean isActionViewExpanded();

    @Override // android.view.MenuItem
    MenuItem setActionView(int i11);

    @Override // android.view.MenuItem
    MenuItem setActionView(View view);

    @Override // android.view.MenuItem
    MenuItem setAlphabeticShortcut(char c11, int i11);

    @Override // android.view.MenuItem
    InterfaceMenuItemC21973b setContentDescription(CharSequence charSequence);

    @Override // android.view.MenuItem
    MenuItem setIconTintList(ColorStateList colorStateList);

    @Override // android.view.MenuItem
    MenuItem setIconTintMode(PorterDuff.Mode mode);

    @Override // android.view.MenuItem
    MenuItem setNumericShortcut(char c11, int i11);

    @Override // android.view.MenuItem
    MenuItem setShortcut(char c11, char c12, int i11, int i12);

    @Override // android.view.MenuItem
    void setShowAsAction(int i11);

    @Override // android.view.MenuItem
    MenuItem setShowAsActionFlags(int i11);

    @Override // android.view.MenuItem
    InterfaceMenuItemC21973b setTooltipText(CharSequence charSequence);
}
