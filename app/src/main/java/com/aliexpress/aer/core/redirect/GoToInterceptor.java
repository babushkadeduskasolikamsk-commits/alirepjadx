package com.aliexpress.aer.core.redirect;

import android.net.Uri;
import android.util.Log;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.taobao.orange.OConstant;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;
import s30.C21415i;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/aer/core/redirect/GoToInterceptor;", "Lsg/a;", "<init>", "()V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "g", "(Landroid/net/Uri;)Ljava/util/Map;", "Lrg/d;", "c", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "d", "redirect_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nGoToInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GoToInterceptor.kt\ncom/aliexpress/aer/core/redirect/GoToInterceptor\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,69:1\n29#2:70\n1617#3,9:71\n1869#3:80\n1870#3:82\n1626#3:83\n1#4:81\n*S KotlinDebug\n*F\n+ 1 GoToInterceptor.kt\ncom/aliexpress/aer/core/redirect/GoToInterceptor\n*L\n48#1:70\n56#1:71,9\n56#1:80\n56#1:82\n56#1:83\n56#1:81\n*E\n"})
/* loaded from: classes.dex */
public final class GoToInterceptor implements InterfaceC21534a {

    /* renamed from: c, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69134b(this, new Function1() { // from class: com.aliexpress.aer.core.redirect.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return GoToInterceptor.m21360e((InterfaceC20813e) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final Unit m21360e(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: com.aliexpress.aer.core.redirect.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoToInterceptor.m21361f((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final Unit m21361f(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aliexpress");
        filter.mo66656a("goto");
        return Unit.INSTANCE;
    }

    @Override // sg.InterfaceC21534a
    /* renamed from: a, reason: from getter */
    public List getFilters() {
        return this.filters;
    }

    @Override // sg.InterfaceC21534a
    /* renamed from: b */
    public boolean mo16852b(InterfaceC21536c chain, Uri uri, Map params, InterfaceC5141d presenter, InterfaceC21536c.a screenCloseCallbackList) throws UnsupportedEncodingException {
        Uri uri2;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(screenCloseCallbackList, "screenCloseCallbackList");
        Map mapM21362g = m21362g(uri);
        String strDecode = null;
        try {
            String str = (String) mapM21362g.get("url");
            if (str == null) {
                str = (String) mapM21362g.get("target_url");
            }
            if (str != null) {
                strDecode = URLDecoder.decode(str, OConstant.UTF_8);
            }
        } catch (UnsupportedEncodingException e11) {
            Log.e("GoToInterceptor", "url error");
            C21415i c21415iM68740b = C21415i.m68740b();
            Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
            AbstractC4882b.m20318f(c21415iM68740b, e11, null, 2, null);
        }
        if (strDecode == null || (uri2 = Uri.parse(strDecode)) == null) {
            return false;
        }
        return chain.mo69127a(uri2, MapsKt.plus(params, mapM21362g), presenter, screenCloseCallbackList);
    }

    /* renamed from: g */
    public final Map m21362g(Uri uri) {
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        ArrayList arrayList = new ArrayList();
        for (String str : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(str);
            Pair pairM57998to = queryParameter != null ? TuplesKt.m57998to(str, queryParameter) : null;
            if (pairM57998to != null) {
                arrayList.add(pairM57998to);
            }
        }
        return MapsKt.toMap(arrayList);
    }
}
