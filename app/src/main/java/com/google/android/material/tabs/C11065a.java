package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.tabs.TabLayout;
import l10.AbstractC18834a;

/* renamed from: com.google.android.material.tabs.a */
/* loaded from: classes.dex */
public class C11065a {
    /* renamed from: a */
    public static RectF m39974a(TabLayout tabLayout, View view) {
        return view == null ? new RectF() : (tabLayout.m39880B() || !(view instanceof TabLayout.C11063i)) ? new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) : m39975b((TabLayout.C11063i) view, 24);
    }

    /* renamed from: b */
    public static RectF m39975b(TabLayout.C11063i c11063i, int i11) {
        int contentWidth = c11063i.getContentWidth();
        int contentHeight = c11063i.getContentHeight();
        int iM39120g = (int) AbstractC10946e0.m39120g(c11063i.getContext(), i11);
        if (contentWidth < iM39120g) {
            contentWidth = iM39120g;
        }
        int left = (c11063i.getLeft() + c11063i.getRight()) / 2;
        int top = (c11063i.getTop() + c11063i.getBottom()) / 2;
        int i12 = contentWidth / 2;
        return new RectF(left - i12, top - (contentHeight / 2), i12 + left, top + (left / 2));
    }

    /* renamed from: c */
    public void m39976c(TabLayout tabLayout, View view, Drawable drawable) {
        RectF rectFM39974a = m39974a(tabLayout, view);
        drawable.setBounds((int) rectFM39974a.left, drawable.getBounds().top, (int) rectFM39974a.right, drawable.getBounds().bottom);
    }

    /* renamed from: d */
    public void mo39977d(TabLayout tabLayout, View view, View view2, float f11, Drawable drawable) {
        RectF rectFM39974a = m39974a(tabLayout, view);
        RectF rectFM39974a2 = m39974a(tabLayout, view2);
        drawable.setBounds(AbstractC18834a.m60536c((int) rectFM39974a.left, (int) rectFM39974a2.left, f11), drawable.getBounds().top, AbstractC18834a.m60536c((int) rectFM39974a.right, (int) rectFM39974a2.right, f11), drawable.getBounds().bottom);
    }
}
