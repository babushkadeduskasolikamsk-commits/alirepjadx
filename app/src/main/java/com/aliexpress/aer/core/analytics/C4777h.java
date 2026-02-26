package com.aliexpress.aer.core.analytics;

import android.app.Activity;
import android.content.Context;
import com.alibaba.aliexpress.masonry.track.AbstractC4084c;
import com.alibaba.aliexpress.masonry.track.C4086e;
import com.alibaba.aliexpress.masonry.track.InterfaceC4085d;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.core.analytics.C4777h;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p156df.C14024b;
import p364kf.C17759a;
import p546r7.AbstractC20679a;
import p645ue.AbstractC22211b;
import pe.C20167d;

/* renamed from: com.aliexpress.aer.core.analytics.h */
/* loaded from: classes.dex */
public class C4777h {

    /* renamed from: a */
    public String f17166a;

    /* renamed from: b */
    public final Map f17167b;

    /* renamed from: c */
    public final Map f17168c;

    /* renamed from: d */
    public boolean f17169d;

    /* renamed from: e */
    public String f17170e;

    /* renamed from: f */
    public Function0 f17171f;

    /* renamed from: g */
    public Function0 f17172g;

    /* renamed from: h */
    public String f17173h;

    /* renamed from: i */
    public InterfaceC18369w0 f17174i;

    /* renamed from: j */
    public final InterfaceC18308h1 f17175j;

    /* renamed from: k */
    public final Lazy f17176k;

    /* renamed from: com.aliexpress.aer.core.analytics.h$a */
    public static final class a implements InterfaceC4085d {

        /* renamed from: a */
        public final Lazy f17177a = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.analytics.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4777h.a.m19971c(this.f17165a);
            }
        });

        /* renamed from: b */
        public final Map f17178b;

        public a() {
            Map mapMapOf = MapsKt.mapOf(TuplesKt.m57998to("pageType", C4777h.this.m19967x()), TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, C4777h.this.m19967x()));
            C4824o c4824o = C4824o.f17287a;
            this.f17178b = MapsKt.plus(MapsKt.plus(mapMapOf, c4824o.m20145r()), c4824o.m20139l());
        }

        /* renamed from: c */
        public static final C4086e m19971c(a aVar) {
            return new C4086e(aVar);
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
        /* renamed from: B0 */
        public String mo17154B0() {
            return "a2g2l";
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        /* renamed from: H0 */
        public Map mo17146H0() {
            return AbstractC22211b.m70842a(MapsKt.plus(C4777h.this.mo19968y(), this.f17178b));
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
        /* renamed from: I0 */
        public /* synthetic */ boolean mo17155I0() {
            return AbstractC4084c.m17153c(this);
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        /* renamed from: N1 */
        public Activity mo17147N1() {
            Function0 function0M19965u = C4777h.this.m19965u();
            if (function0M19965u != null) {
                return (Activity) function0M19965u.invoke();
            }
            return null;
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        /* renamed from: S0 */
        public String mo17148S0() {
            return C4777h.this.f17173h;
        }

        /* renamed from: b */
        public final C4086e m19972b() {
            return (C4086e) this.f17177a.getValue();
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        public String getPage() {
            return C4777h.this.m19967x();
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
        public String getSPM_B() {
            return C4777h.this.m19951A();
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        /* renamed from: n1 */
        public Object mo17149n1() {
            Object objInvoke;
            Function0 function0M19969z = C4777h.this.m19969z();
            if (function0M19969z == null || (objInvoke = function0M19969z.invoke()) == null) {
                Function0 function0M19965u = C4777h.this.m19965u();
                objInvoke = function0M19965u != null ? (Activity) function0M19965u.invoke() : null;
            }
            if (objInvoke == null) {
                C14024b.f41548a.m49620f("Null analytics scope");
            }
            return objInvoke;
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        public boolean needTrack() {
            return C4777h.this.mo19495v();
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
        /* renamed from: r1 */
        public C4086e mo17156r1() {
            return m19972b();
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        /* renamed from: w1 */
        public void mo17150w1() {
            C4777h.this.m19963s();
        }
    }

    public C4777h(String initialPageName) {
        Intrinsics.checkNotNullParameter(initialPageName, "initialPageName");
        this.f17166a = initialPageName;
        this.f17167b = new LinkedHashMap();
        this.f17168c = new LinkedHashMap();
        this.f17169d = true;
        String lowerCase = this.f17166a.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.f17170e = lowerCase;
        this.f17173h = C4825p.f17293a.m20158l();
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(null);
        this.f17174i = interfaceC18369w0M58842a;
        this.f17175j = AbstractC18300f.m58811e(interfaceC18369w0M58842a);
        this.f17176k = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.analytics.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4777h.m19948M(this.f17164a);
            }
        });
    }

    /* renamed from: M */
    public static final a m19948M(C4777h c4777h) {
        return c4777h.new a();
    }

    /* renamed from: A */
    public String m19951A() {
        return this.f17170e;
    }

    /* renamed from: B */
    public final InterfaceC4085d m19952B() {
        return (InterfaceC4085d) this.f17176k.getValue();
    }

    /* renamed from: C */
    public final void m19953C() {
        m19955E();
    }

    /* renamed from: D */
    public final void m19954D() {
        m19962N();
    }

    /* renamed from: E */
    public final void m19955E() {
        C4778i c4778i = C4778i.f17180a;
        c4778i.m19973a().remove("spmB");
        c4778i.m19973a().remove(DictionaryKeys.V2_PAGENAME);
        Iterator it = mo19968y().entrySet().iterator();
        while (it.hasNext()) {
            C4778i.f17180a.m19973a().remove((String) ((Map.Entry) it.next()).getKey());
        }
    }

    /* renamed from: F */
    public final void m19956F(Function0 function0) {
        this.f17172g = function0;
    }

    /* renamed from: G */
    public void mo19494G(boolean z11) {
        this.f17169d = z11;
    }

    /* renamed from: H */
    public final void m19957H(Map page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.f17174i.setValue(C20167d.m75808boximpl(page));
    }

    /* renamed from: I */
    public final void m19958I(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.f17166a = pageName;
        m19963s();
        TrackUtil.updatePageId(this.f17173h, m19952B().mo17146H0());
    }

    /* renamed from: J */
    public final void m19959J(Function0 function0) {
        this.f17171f = function0;
    }

    /* renamed from: K */
    public void m19960K(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f17170e = str;
    }

    /* renamed from: L */
    public final void m19961L(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C4824o c4824o = C4824o.f17287a;
        Map mapPlus = MapsKt.plus(c4824o.m20145r(), c4824o.m20139l());
        Map mapM70842a = AbstractC22211b.m70842a(params);
        Map mapPlus2 = MapsKt.plus(MapsKt.plus(mapM70842a, mapPlus), m19964t());
        if (C17759a.m57841f0()) {
            mo19968y().putAll(mapM70842a);
        }
        m19962N();
        TrackUtil.onPageUpdatePageProperties(m19952B(), false, mapPlus2);
    }

    /* renamed from: N */
    public final void m19962N() {
        C4778i c4778i = C4778i.f17180a;
        c4778i.m19973a().putAll(AbstractC22211b.m70842a(mo19968y()));
        Map mapM19973a = c4778i.m19973a();
        String strM19951A = m19951A();
        if (StringsKt.isBlank(strM19951A)) {
            strM19951A = "Extend".toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(strM19951A, "toLowerCase(...)");
        }
        mapM19973a.put("spmB", strM19951A);
        Map mapM19973a2 = c4778i.m19973a();
        String str = this.f17166a;
        mapM19973a2.put(DictionaryKeys.V2_PAGENAME, StringsKt.isBlank(str) ? "Extend" : str);
    }

    /* renamed from: s */
    public final void m19963s() {
        Function0 function0 = this.f17172g;
        if (function0 != null) {
            this.f17173h = this.f17166a + "_" + AbstractC20679a.m66168b((Context) function0.invoke());
        }
    }

    /* renamed from: t */
    public Map m19964t() {
        return this.f17168c;
    }

    /* renamed from: u */
    public final Function0 m19965u() {
        return this.f17172g;
    }

    /* renamed from: v */
    public boolean mo19495v() {
        return this.f17169d;
    }

    /* renamed from: w */
    public final InterfaceC18308h1 m19966w() {
        return this.f17175j;
    }

    /* renamed from: x */
    public final String m19967x() {
        return this.f17166a;
    }

    /* renamed from: y */
    public Map mo19968y() {
        return this.f17167b;
    }

    /* renamed from: z */
    public final Function0 m19969z() {
        return this.f17171f;
    }
}
