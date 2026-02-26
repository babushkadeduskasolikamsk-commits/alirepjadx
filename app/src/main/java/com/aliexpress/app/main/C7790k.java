package com.aliexpress.app.main;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.aliexpresshd.C4145R;
import com.google.android.material.bottomnavigation.BottomNavigationItemView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p321j4.InterfaceC17429a;
import p462oi.AbstractC19675b;

/* renamed from: com.aliexpress.app.main.k */
/* loaded from: classes4.dex */
public final class C7790k {

    /* renamed from: a */
    public final Map f23904a = new LinkedHashMap();

    /* renamed from: a */
    public final void m29333a(View view) {
        view.measure(0, 0);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(view.getResources().getDimensionPixelSize(C4145R.b.f14121a) + (view.getMeasuredWidth() / 2));
        view.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: b */
    public final void m29334b() {
        this.f23904a.clear();
    }

    /* renamed from: c */
    public final InterfaceC17429a m29335c(BottomNavigationView bottomNavigationView, int i11, Function2 function2) {
        BottomNavigationItemView bottomNavigationItemView = (BottomNavigationItemView) bottomNavigationView.findViewById(i11);
        InterfaceC17429a interfaceC17429a = (InterfaceC17429a) function2.invoke(bottomNavigationView, Boolean.FALSE);
        if (bottomNavigationItemView != null) {
            bottomNavigationItemView.addView(interfaceC17429a.getRoot());
        }
        return interfaceC17429a;
    }

    /* renamed from: d */
    public final void m29336d(int i11) {
        View root;
        InterfaceC17429a interfaceC17429a = (InterfaceC17429a) this.f23904a.remove(Integer.valueOf(i11));
        if (interfaceC17429a == null || (root = interfaceC17429a.getRoot()) == null) {
            return;
        }
        AbstractC19675b.m62813a(root);
    }

    /* renamed from: e */
    public final void m29337e(BottomNavigationView bottomNavigation, int i11, Function2 inflate, Function1 action) {
        Intrinsics.checkNotNullParameter(bottomNavigation, "bottomNavigation");
        Intrinsics.checkNotNullParameter(inflate, "inflate");
        Intrinsics.checkNotNullParameter(action, "action");
        Map map = this.f23904a;
        Integer numValueOf = Integer.valueOf(i11);
        Object objM29335c = map.get(numValueOf);
        if (objM29335c == null) {
            objM29335c = m29335c(bottomNavigation, i11, inflate);
            map.put(numValueOf, objM29335c);
        }
        Intrinsics.checkNotNull(objM29335c, "null cannot be cast to non-null type T of com.aliexpress.app.main.TabBadgeHelper.updateBadge");
        InterfaceC17429a interfaceC17429a = (InterfaceC17429a) objM29335c;
        action.invoke(interfaceC17429a);
        View root = interfaceC17429a.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        m29333a(root);
    }
}
