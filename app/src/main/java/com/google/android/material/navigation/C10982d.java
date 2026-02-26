package com.google.android.material.navigation;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.view.menu.C0547f;

/* renamed from: com.google.android.material.navigation.d */
/* loaded from: classes.dex */
public final class C10982d extends C0545d {

    /* renamed from: B */
    public final Class f33879B;

    /* renamed from: C */
    public final int f33880C;

    public C10982d(Context context, Class cls, int i11) {
        super(context);
        this.f33879B = cls;
        this.f33880C = i11;
    }

    @Override // androidx.appcompat.view.menu.C0545d
    /* renamed from: a */
    public MenuItem mo1725a(int i11, int i12, int i13, CharSequence charSequence) {
        if (size() + 1 <= this.f33880C) {
            m1742i0();
            MenuItem menuItemMo1725a = super.mo1725a(i11, i12, i13, charSequence);
            if (menuItemMo1725a instanceof C0547f) {
                ((C0547f) menuItemMo1725a).m1782t(true);
            }
            m1740h0();
            return menuItemMo1725a;
        }
        String simpleName = this.f33879B.getSimpleName();
        throw new IllegalArgumentException("Maximum number of items supported by " + simpleName + " is " + this.f33880C + ". Limit can be checked with " + simpleName + "#getMaxItemCount()");
    }

    @Override // androidx.appcompat.view.menu.C0545d, android.view.Menu
    public SubMenu addSubMenu(int i11, int i12, int i13, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f33879B.getSimpleName() + " does not support submenus");
    }
}
