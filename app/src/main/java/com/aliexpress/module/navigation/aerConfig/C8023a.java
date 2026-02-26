package com.aliexpress.module.navigation.aerConfig;

import com.aliexpress.module.navigation.aerConfig.C8023a;
import com.aliexpress.module.navigation.aerConfig.CategoriesSplitRedirectConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import p364kf.C17759a;
import p745xh.C22991a;

/* renamed from: com.aliexpress.module.navigation.aerConfig.a */
/* loaded from: classes4.dex */
public final class C8023a {

    /* renamed from: a */
    public static final C8023a f24748a = new C8023a();

    /* renamed from: b */
    public static final Lazy f24749b = LazyKt.lazy(new Function0() { // from class: os.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C8023a.m30186i();
        }
    });

    /* renamed from: c */
    public static final Lazy f24750c = LazyKt.lazy(new Function0() { // from class: os.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C8023a.m30184c();
        }
    });

    /* renamed from: c */
    public static final Map m30184c() {
        C8023a c8023a = f24748a;
        CategoriesSplitRedirectConfig categoriesSplitRedirectConfigM30189f = c8023a.m30189f();
        return c8023a.m30188e(categoriesSplitRedirectConfigM30189f != null ? categoriesSplitRedirectConfigM30189f.getCategoriesIdAndRedirectUrls() : null);
    }

    /* renamed from: g */
    public static final String m30185g(String str) {
        C8023a c8023a = f24748a;
        if (!c8023a.m30190h() || str == null || str.length() <= 0) {
            return null;
        }
        return (String) c8023a.m30187d().get(str);
    }

    /* renamed from: i */
    public static final CategoriesSplitRedirectConfig m30186i() {
        Object objM72854m;
        C22991a c22991a = C22991a.f68269m;
        boolean zM72878M = c22991a.m72878M();
        if (zM72878M) {
            c22991a.m72852k().mo65355a();
            objM72854m = c22991a.m72854m("CategoriesSplitRedirectFirebaseConfigV2", CategoriesSplitRedirectConfig.class, CategoriesSplitRedirectConfig.INSTANCE.serializer());
        } else {
            if (zM72878M) {
                throw new NoWhenBranchMatchedException();
            }
            objM72854m = null;
        }
        return (CategoriesSplitRedirectConfig) objM72854m;
    }

    /* renamed from: d */
    public final Map m30187d() {
        return (Map) f24750c.getValue();
    }

    /* renamed from: e */
    public final Map m30188e(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CategoriesSplitRedirectConfig.CategoryIdAndRedirectUrl categoryIdAndRedirectUrl = (CategoriesSplitRedirectConfig.CategoryIdAndRedirectUrl) it.next();
                linkedHashMap.put(categoryIdAndRedirectUrl.getId(), categoryIdAndRedirectUrl.getUrl());
            }
        }
        return linkedHashMap;
    }

    /* renamed from: f */
    public final CategoriesSplitRedirectConfig m30189f() {
        return (CategoriesSplitRedirectConfig) f24749b.getValue();
    }

    /* renamed from: h */
    public final boolean m30190h() {
        return StringsKt.equals$default(C17759a.m57851l(), "test", false, 2, null) && C17759a.m57853m();
    }
}
