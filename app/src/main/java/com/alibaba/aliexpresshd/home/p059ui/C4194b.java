package com.alibaba.aliexpresshd.home.p059ui;

import androidx.view.AbstractC2165o0;
import androidx.view.C2141c0;
import androidx.view.InterfaceC2143d0;
import androidx.view.LiveData;
import com.alibaba.aliexpresshd.home.pojo.PayloadList;
import com.aliexpress.android.aerShopcartService.AerShopcartService;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p548r9.AbstractC20694c;

/* renamed from: com.alibaba.aliexpresshd.home.ui.b */
/* loaded from: classes.dex */
public final class C4194b extends AbstractC2165o0 {

    /* renamed from: h */
    public static final a f14286h = new a(null);

    /* renamed from: d */
    public final C2141c0 f14287d = new C2141c0();

    /* renamed from: e */
    public final C2141c0 f14288e = new C2141c0();

    /* renamed from: f */
    public final C2141c0 f14289f = new C2141c0();

    /* renamed from: g */
    public final InterfaceC2143d0 f14290g = new InterfaceC2143d0() { // from class: com.alibaba.aliexpresshd.home.ui.a
        @Override // androidx.view.InterfaceC2143d0
        /* renamed from: a */
        public final void mo3238a(Object obj) {
            C4194b.m17732S(this.f14285a, ((Integer) obj).intValue());
        }
    };

    /* renamed from: com.alibaba.aliexpresshd.home.ui.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public final PayloadList m17740c() {
            PayloadList payloadList = new PayloadList();
            PayloadList.Payload payload = new PayloadList.Payload();
            payloadList.payload = payload;
            payload.tabs = new ArrayList();
            return payloadList;
        }

        /* renamed from: d */
        public final AerShopcartService m17741d() {
            return (AerShopcartService) AbstractC20694c.getServiceInstance(AerShopcartService.class);
        }

        public a() {
        }
    }

    public C4194b() {
        m17736W();
    }

    /* renamed from: S */
    public static final void m17732S(C4194b c4194b, int i11) {
        c4194b.f14289f.mo10281m(Integer.valueOf(i11));
    }

    @Override // androidx.view.AbstractC2165o0
    /* renamed from: P */
    public void mo9939P() {
        LiveData shopcartCount;
        super.mo9939P();
        AerShopcartService aerShopcartServiceM17741d = f14286h.m17741d();
        if (aerShopcartServiceM17741d == null || (shopcartCount = aerShopcartServiceM17741d.getShopcartCount()) == null) {
            return;
        }
        shopcartCount.mo10282n(this.f14290g);
    }

    /* renamed from: T */
    public final PayloadList m17733T() {
        PayloadList payloadListM17740c = f14286h.m17740c();
        PayloadList.Tab tab = new PayloadList.Tab();
        tab.name = "Home";
        payloadListM17740c.payload.tabs.add(tab);
        PayloadList.Tab tab2 = new PayloadList.Tab();
        tab2.name = "Search";
        payloadListM17740c.payload.tabs.add(tab2);
        PayloadList.Tab tab3 = new PayloadList.Tab();
        tab3.name = "Message";
        payloadListM17740c.payload.tabs.add(tab3);
        PayloadList.Tab tab4 = new PayloadList.Tab();
        tab4.name = "Cart";
        payloadListM17740c.payload.tabs.add(tab4);
        PayloadList.Tab tab5 = new PayloadList.Tab();
        tab5.name = "Profile";
        payloadListM17740c.payload.tabs.add(tab5);
        return payloadListM17740c;
    }

    /* renamed from: U */
    public final C2141c0 m17734U() {
        return this.f14289f;
    }

    /* renamed from: V */
    public final C2141c0 m17735V() {
        return this.f14287d;
    }

    /* renamed from: W */
    public final void m17736W() {
        AerShopcartService aerShopcartServiceM17741d = f14286h.m17741d();
        if (aerShopcartServiceM17741d != null) {
            aerShopcartServiceM17741d.getShopcartCount().m10278j(this.f14290g);
        }
    }

    /* renamed from: X */
    public final void m17737X() {
        LiveData shopcartCount;
        C2141c0 c2141c0 = this.f14289f;
        AerShopcartService aerShopcartServiceM17741d = f14286h.m17741d();
        c2141c0.mo10283o((aerShopcartServiceM17741d == null || (shopcartCount = aerShopcartServiceM17741d.getShopcartCount()) == null) ? null : (Integer) shopcartCount.mo3271f());
    }
}
