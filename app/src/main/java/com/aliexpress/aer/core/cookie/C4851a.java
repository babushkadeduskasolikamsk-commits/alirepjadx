package com.aliexpress.aer.core.cookie;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.C19721l;
import okhttp3.C19730t;
import okhttp3.InterfaceC19723m;
import p364kf.C17759a;

/* renamed from: com.aliexpress.aer.core.cookie.a */
/* loaded from: classes.dex */
public final class C4851a implements InterfaceC19723m {

    /* renamed from: c */
    public static final C4851a f17343c = new C4851a();

    @Override // okhttp3.InterfaceC19723m
    /* renamed from: a */
    public List mo20240a(C19730t url) {
        List listSplit$default;
        Intrinsics.checkNotNullParameter(url, "url");
        AerCookieManager aerCookieManagerM20250g = C4855e.f17346a.m20250g();
        String string = url.m63312x().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strM20228i = aerCookieManagerM20250g.m20228i(string);
        if (strM20228i == null || (listSplit$default = StringsKt.split$default((CharSequence) strM20228i, new String[]{"; "}, false, 0, 6, (Object) null)) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            C19721l c19721lM63207c = C19721l.f58115n.m63207c(url, (String) it.next());
            if (c19721lM63207c != null) {
                arrayList.add(c19721lM63207c);
            }
        }
        return arrayList;
    }

    @Override // okhttp3.InterfaceC19723m
    /* renamed from: b */
    public void mo20241b(C19730t url, List cookies) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        Iterator it = cookies.iterator();
        while (it.hasNext()) {
            C19721l c19721l = (C19721l) it.next();
            AerCookieManager aerCookieManagerM20250g = C4855e.f17346a.m20250g();
            String string = url.m63312x().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            aerCookieManagerM20250g.m20232n(string, m20242c(c19721l).toString());
        }
    }

    /* renamed from: c */
    public final C19721l m20242c(C19721l c19721l) {
        return (Intrinsics.areEqual(c19721l.m63194f(), "x5sec") && C17759a.m57824T()) ? new C19721l.a().m63202e(c19721l.m63194f()).m63204g(c19721l.m63197i()).m63201d(c19721l.m63193e()).m63203f(c19721l.m63195g()).m63199b("aliexpress.ru").m63198a() : c19721l;
    }
}
