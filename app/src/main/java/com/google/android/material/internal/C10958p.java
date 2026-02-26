package com.google.android.material.internal;

import android.content.Context;
import android.view.SubMenu;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.view.menu.C0547f;

/* renamed from: com.google.android.material.internal.p */
/* loaded from: classes5.dex */
public class C10958p extends C0545d {
    public C10958p(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.view.menu.C0545d, android.view.Menu
    public SubMenu addSubMenu(int i11, int i12, int i13, CharSequence charSequence) {
        C0547f c0547f = (C0547f) mo1725a(i11, i12, i13, charSequence);
        C10960r c10960r = new C10960r(m1755w(), this, c0547f);
        c0547f.m1786x(c10960r);
        return c10960r;
    }
}
