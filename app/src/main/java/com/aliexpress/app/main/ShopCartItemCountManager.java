package com.aliexpress.app.main;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.view.AbstractC2180w;
import androidx.view.InterfaceC2178v;
import com.alibaba.aliexpresshd.C4145R;
import com.aliexpress.android.aerShopcartService.AerShopcartService;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import p024ap.C3079a;

/* loaded from: classes4.dex */
public final class ShopCartItemCountManager {

    /* renamed from: g */
    public static final C7778a f23885g = new C7778a(null);

    /* renamed from: a */
    public final AerShopcartService f23886a;

    /* renamed from: b */
    public final InterfaceC2178v f23887b;

    /* renamed from: c */
    public final LayoutInflater f23888c;

    /* renamed from: d */
    public final BottomNavigationView f23889d;

    /* renamed from: e */
    public final C7790k f23890e;

    /* renamed from: f */
    public final InterfaceC18308h1 f23891f;

    /* renamed from: com.aliexpress.app.main.ShopCartItemCountManager$a */
    public static final class C7778a {
        public /* synthetic */ C7778a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7778a() {
        }
    }

    public ShopCartItemCountManager(AerShopcartService shopCartService, InterfaceC2178v lifecycleOwner, LayoutInflater layoutInflater, BottomNavigationView navigation, C7790k tabBadgeHelper, InterfaceC18308h1 shopCartItemCountFlow) {
        Intrinsics.checkNotNullParameter(shopCartService, "shopCartService");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(navigation, "navigation");
        Intrinsics.checkNotNullParameter(tabBadgeHelper, "tabBadgeHelper");
        Intrinsics.checkNotNullParameter(shopCartItemCountFlow, "shopCartItemCountFlow");
        this.f23886a = shopCartService;
        this.f23887b = lifecycleOwner;
        this.f23888c = layoutInflater;
        this.f23889d = navigation;
        this.f23890e = tabBadgeHelper;
        this.f23891f = shopCartItemCountFlow;
    }

    /* renamed from: m */
    public static final C3079a m29314m(ShopCartItemCountManager shopCartItemCountManager, ViewGroup parent, boolean z11) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return C3079a.m14444c(shopCartItemCountManager.f23888c, parent, z11);
    }

    /* renamed from: n */
    public static final Unit m29315n(int i11, C3079a updateBadge) {
        Intrinsics.checkNotNullParameter(updateBadge, "$this$updateBadge");
        if (i11 > 0) {
            updateBadge.getRoot().setVisibility(0);
            updateBadge.f11228b.setText(i11 > 99 ? "99+" : String.valueOf(i11));
        } else {
            updateBadge.getRoot().setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: g */
    public final ShopCartItemCountManager m29316g() {
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this.f23887b), null, null, new ShopCartItemCountManager$listenShopCartItemCount$1$1(this, null), 3, null);
        return this;
    }

    /* renamed from: h */
    public final void m29317h() {
        this.f23890e.m29336d(C4145R.c.f14132k);
    }

    /* renamed from: i */
    public final void m29318i() {
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this.f23887b), null, null, new ShopCartItemCountManager$requestItemCount$1(this, null), 3, null);
    }

    /* renamed from: j */
    public final void m29319j(int i11) {
        this.f23886a.setLocalShopcartCount(i11);
    }

    /* renamed from: k */
    public final void m29320k() {
        m29321l(((Number) this.f23891f.getValue()).intValue());
    }

    /* renamed from: l */
    public final void m29321l(final int i11) {
        this.f23890e.m29337e(this.f23889d, C4145R.c.f14132k, new Function2() { // from class: com.aliexpress.app.main.h
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ShopCartItemCountManager.m29314m(this.f23901a, (ViewGroup) obj, ((Boolean) obj2).booleanValue());
            }
        }, new Function1() { // from class: com.aliexpress.app.main.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShopCartItemCountManager.m29315n(i11, (C3079a) obj);
            }
        });
    }
}
