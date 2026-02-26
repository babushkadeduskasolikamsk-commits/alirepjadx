package com.alibaba.aliexpresshd.home;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.view.menu.C0545d;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpresshd.C4145R;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.service.eventcenter.EventCenter;
import com.google.android.material.bottomnavigation.BottomNavigationItemView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import od0.C19636a;
import p271hi.AbstractC15144h;
import p364kf.C17759a;
import p365kj.AbstractC17781e;
import p452o8.AbstractC19593h;
import p462oi.AbstractC19675b;
import p676vh.C22507h;
import p676vh.InterfaceC22506g;
import p676vh.InterfaceC22508i;
import p745xh.C22991a;
import p781yh.C23222b;
import s30.C21415i;

/* loaded from: classes.dex */
public final class BottomNavigationConfigurator {

    /* renamed from: d */
    public static final C4180a f14240d = new C4180a(null);

    /* renamed from: a */
    public final BottomNavigationView f14241a;

    /* renamed from: b */
    public InterfaceC22508i f14242b;

    /* renamed from: c */
    public Runnable f14243c;

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/home/BottomNavigationConfigurator$ComboImageAlreadyExistsException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class ComboImageAlreadyExistsException extends Exception {
    }

    /* renamed from: com.alibaba.aliexpresshd.home.BottomNavigationConfigurator$a */
    public static final class C4180a {
        public /* synthetic */ C4180a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4180a() {
        }
    }

    public BottomNavigationConfigurator(BottomNavigationView bottomNavigation) {
        Intrinsics.checkNotNullParameter(bottomNavigation, "bottomNavigation");
        this.f14241a = bottomNavigation;
    }

    /* renamed from: f */
    public static final void m17551f(BottomNavigationView bottomNavigationView, BottomNavigationConfigurator bottomNavigationConfigurator, int i11) {
        View viewFindViewById = bottomNavigationView.findViewById(C4145R.c.f14124c);
        if (viewFindViewById != null) {
            C21415i c21415iM68740b = C21415i.m68740b();
            Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
            AbstractC4882b.m20318f(c21415iM68740b, new ComboImageAlreadyExistsException(), null, 2, null);
        }
        if (viewFindViewById != null) {
            AbstractC19675b.m62813a(viewFindViewById);
        }
        ((BottomNavigationItemView) bottomNavigationView.findViewById(C4145R.c.f14134m)).addView(bottomNavigationConfigurator.m17560k(bottomNavigationView, i11));
    }

    /* renamed from: o */
    public static final void m17552o(BottomNavigationConfigurator bottomNavigationConfigurator, InterfaceC22506g interfaceC22506g, C22507h update) {
        Intrinsics.checkNotNullParameter(interfaceC22506g, "<unused var>");
        Intrinsics.checkNotNullParameter(update, "update");
        if (update.m71821a().contains("choice_deeplink") || CollectionsKt.contains(update.m71821a(), C17759a.f52695a.m57878p())) {
            AbstractC18431j.m59116d(AbstractC15144h.m52879b(bottomNavigationConfigurator.f14241a), null, null, new BottomNavigationConfigurator$registerUpdateListener$1$1(bottomNavigationConfigurator, null), 3, null);
        }
    }

    /* renamed from: c */
    public final void m17553c(BottomNavigationView bottomNavigationView, boolean z11, boolean z12) {
        if (z11) {
            m17557h(bottomNavigationView, C4145R.c.f14131j, AbstractC19593h.m62603a());
        } else if (z12) {
            m17557h(bottomNavigationView, C4145R.c.f14137p, AbstractC19593h.m62605c());
        } else {
            m17557h(bottomNavigationView, C4145R.c.f14135n, AbstractC19593h.m62604b());
        }
    }

    /* renamed from: d */
    public final void m17554d(BottomNavigationView bottomNavigationView) {
        m17557h(bottomNavigationView, C4145R.c.f14132k, new C19636a(AbstractC17781e.f52850z, C4145R.e.f14155h, "cart", "https://shoppingcart.aliexpress.ru/shopcart/shopcartDetail.htm"));
    }

    /* renamed from: e */
    public final void m17555e(final BottomNavigationView bottomNavigationView, boolean z11) {
        if (!z11) {
            m17557h(bottomNavigationView, C4145R.c.f14133l, new C19636a(AbstractC17781e.f52813A, C4145R.e.f14150c, "categories", "https://aliexpress.ru/categories"));
            return;
        }
        C23222b c23222b = C23222b.f69200c;
        String strM57878p = C17759a.f52695a.m57878p();
        Intrinsics.checkNotNull(strM57878p);
        String string = c23222b.getString(strM57878p, "");
        if (string == null || !StringsKt.startsWith$default(string, "threshold", false, 2, (Object) null)) {
            String strFindLocaleWrapped = Env.findLocaleWrapped();
            Intrinsics.checkNotNullExpressionValue(strFindLocaleWrapped, "findLocaleWrapped(...)");
            String upperCase = strFindLocaleWrapped.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            final int iM17561l = m17561l(upperCase);
            m17557h(bottomNavigationView, C4145R.c.f14134m, new C19636a(iM17561l, C4145R.e.f14151d, "combo", "aecmd://choiceDeeplink")).setIcon((Drawable) null);
            Runnable runnable = new Runnable() { // from class: com.alibaba.aliexpresshd.home.b
                @Override // java.lang.Runnable
                public final void run() {
                    BottomNavigationConfigurator.m17551f(bottomNavigationView, this, iM17561l);
                }
            };
            this.f14243c = runnable;
            bottomNavigationView.post(runnable);
        }
    }

    /* renamed from: g */
    public final void m17556g(BottomNavigationView bottomNavigationView) {
        m17557h(bottomNavigationView, C4145R.c.f14136o, new C19636a(AbstractC17781e.f52817E, C4145R.e.f14153f, "home", "https://aliexpress.ru"));
    }

    /* renamed from: h */
    public final MenuItem m17557h(BottomNavigationView bottomNavigationView, int i11, C19636a c19636a) {
        MenuItem icon = bottomNavigationView.getMenu().add(0, i11, 0, c19636a.m62720d()).setIcon(c19636a.m62718b());
        Intent intent = new Intent();
        intent.setPackage(bottomNavigationView.getContext().getPackageName());
        intent.setAction("ru.aliexpress.buyer.action.not.existent");
        intent.setData(Uri.parse(c19636a.m62717a()));
        intent.putExtra("tag", c19636a.m62719c());
        MenuItem intent2 = icon.setIntent(intent);
        Intrinsics.checkNotNullExpressionValue(intent2, "setIntent(...)");
        return intent2;
    }

    /* renamed from: i */
    public final void m17558i(BottomNavigationView bottomNavigationView) {
        m17557h(bottomNavigationView, C4145R.c.f14138q, new C19636a(AbstractC17781e.f52819G, C4145R.e.f14148a, "profile", "https://aliexpress.ru/account"));
    }

    /* renamed from: j */
    public final void m17559j() {
        EventCenter.m30731d("BOTTOM_NAVIGATION_PRE_INIT_EVENT", 0, true);
        BottomNavigationView bottomNavigationView = this.f14241a;
        bottomNavigationView.setItemIconTintList(ContextCompat.m6901e(bottomNavigationView.getContext(), C4145R.a.f14120a));
        bottomNavigationView.getPresenter().m39250m(true);
        Menu menu = bottomNavigationView.getMenu();
        Intrinsics.checkNotNull(menu, "null cannot be cast to non-null type androidx.appcompat.view.menu.MenuBuilder");
        ((C0545d) menu).m1742i0();
        m17564p(bottomNavigationView);
        m17562m(bottomNavigationView);
        Menu menu2 = bottomNavigationView.getMenu();
        Intrinsics.checkNotNull(menu2, "null cannot be cast to non-null type androidx.appcompat.view.menu.MenuBuilder");
        ((C0545d) menu2).m1740h0();
        bottomNavigationView.getPresenter().m39250m(false);
        bottomNavigationView.getPresenter().mo1654i(true);
        EventCenter.m30731d("BOTTOM_NAVIGATION_INIT_EVENT", 0, true);
    }

    /* renamed from: k */
    public final View m17560k(BottomNavigationView bottomNavigationView, int i11) {
        View viewInflate = LayoutInflater.from(bottomNavigationView.getContext()).inflate(C4145R.d.f14144c, (ViewGroup) bottomNavigationView, false);
        ((ImageView) viewInflate.findViewById(C4145R.c.f14123b)).setImageResource(i11);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    /* renamed from: l */
    public final int m17561l(String str) {
        int iHashCode = str.hashCode();
        return (iHashCode == 78354879 ? str.equals("RU_RU") : iHashCode == 794843786 ? str.equals("UZ_CYRL") : iHashCode == 795088905 && str.equals("UZ_LATN")) ? AbstractC17781e.f52814B : AbstractC17781e.f52815C;
    }

    /* renamed from: m */
    public final void m17562m(BottomNavigationView bottomNavigationView) {
        boolean z11 = Boolean.parseBoolean(C17759a.m57804D0());
        boolean zM57802C0 = C17759a.m57802C0();
        boolean zM57813I = C17759a.m57813I();
        boolean zM57849k = C17759a.m57849k();
        boolean z12 = zM57802C0 && z11;
        m17556g(bottomNavigationView);
        m17555e(bottomNavigationView, z12);
        m17553c(bottomNavigationView, zM57849k, zM57813I);
        m17554d(bottomNavigationView);
        m17558i(bottomNavigationView);
    }

    /* renamed from: n */
    public final void m17563n() {
        InterfaceC22508i interfaceC22508i = new InterfaceC22508i() { // from class: com.alibaba.aliexpresshd.home.a
            @Override // p676vh.InterfaceC22508i
            /* renamed from: a */
            public final void mo17566a(InterfaceC22506g interfaceC22506g, C22507h c22507h) {
                BottomNavigationConfigurator.m17552o(this.f14244a, interfaceC22506g, c22507h);
            }
        };
        C22991a.f68269m.m71813c(interfaceC22508i);
        C23222b.f69200c.m71813c(interfaceC22508i);
        this.f14242b = interfaceC22508i;
    }

    /* renamed from: p */
    public final void m17564p(BottomNavigationView bottomNavigationView) {
        bottomNavigationView.removeCallbacks(this.f14243c);
        View viewFindViewById = bottomNavigationView.findViewById(C4145R.c.f14124c);
        if (viewFindViewById != null) {
            AbstractC19675b.m62813a(viewFindViewById);
        }
        bottomNavigationView.getMenu().clear();
    }

    /* renamed from: q */
    public final void m17565q() {
        InterfaceC22508i interfaceC22508i = this.f14242b;
        if (interfaceC22508i != null) {
            C22991a.f68269m.m71815e(interfaceC22508i);
            C23222b.f69200c.m71815e(interfaceC22508i);
        }
    }
}
