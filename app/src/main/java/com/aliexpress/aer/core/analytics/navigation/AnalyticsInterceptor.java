package com.aliexpress.aer.core.analytics.navigation;

import android.app.Activity;
import android.net.Uri;
import cf.C3677c;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import p186ef.C14230c;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;
import va0.AbstractC22443a;
import ve.C22491a;

@Metadata(m57990d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001c2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001c\u001a\u00020\u00102\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/navigation/AnalyticsInterceptor;", "Lsg/a;", "<init>", "()V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "Landroid/app/Activity;", "activity", "e", "(Landroid/app/Activity;Ljava/util/Map;)Ljava/lang/String;", "", "f", "(Landroid/net/Uri;Ljava/util/Map;)V", "c", "(Landroid/net/Uri;)Z", "d", "(Ljava/util/Map;)Z", "Lrg/d;", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "core-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAnalyticsInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsInterceptor.kt\ncom/aliexpress/aer/core/analytics/navigation/AnalyticsInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n*L\n1#1,85:1\n1#2:86\n147#3:87\n*S KotlinDebug\n*F\n+ 1 AnalyticsInterceptor.kt\ncom/aliexpress/aer/core/analytics/navigation/AnalyticsInterceptor\n*L\n68#1:87\n*E\n"})
/* loaded from: classes.dex */
public final class AnalyticsInterceptor implements InterfaceC21534a {

    /* renamed from: c, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69133a(this);

    @Override // sg.InterfaceC21534a
    /* renamed from: a, reason: from getter */
    public List getFilters() {
        return this.filters;
    }

    @Override // sg.InterfaceC21534a
    /* renamed from: b */
    public boolean mo16852b(InterfaceC21536c chain, Uri uri, Map params, InterfaceC5141d presenter, InterfaceC21536c.a screenCloseCallbackList) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(screenCloseCallbackList, "screenCloseCallbackList");
        Map mutableMap = MapsKt.toMutableMap(params);
        if (!Intrinsics.areEqual(mutableMap.remove("navigationFromIntent"), Boolean.TRUE)) {
            String strM19976e = m19976e(PresenterExtensionsKt.m20984j(presenter), params);
            if (strM19976e != null) {
                mutableMap.put("spm", strM19976e);
            }
            m19977f(uri, params);
            TrackUtil.needTrackPageLeave = m19974c(uri);
            TrackUtil.needTrackPageLeave = m19975d(params);
            TrackUtil.injectSpmUrlToParams(uri, mutableMap, PresenterExtensionsKt.m20984j(presenter));
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return chain.mo69127a(uri, MapsKt.toMap(mutableMap), new C22491a(presenter, string), screenCloseCallbackList);
    }

    /* renamed from: c */
    public final boolean m19974c(Uri uri) {
        String queryParameter = uri.getQueryParameter("params");
        if (queryParameter == null) {
            return true;
        }
        AbstractC22443a.a aVar = AbstractC22443a.f66721d;
        aVar.mo65355a();
        Object obj = ((JsonObject) aVar.mo65389c(JsonObject.INSTANCE.serializer(), queryParameter)).get("analyticsNeedTrackPage");
        if ((obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null) == null) {
            return true;
        }
        return !Intrinsics.areEqual(StringsKt.toBooleanStrictOrNull(r4.mo59971b()), Boolean.FALSE);
    }

    /* renamed from: d */
    public final boolean m19975d(Map params) {
        return !Intrinsics.areEqual(params.get("analyticsNeedTrackPage") instanceof Boolean ? (Boolean) r2 : null, Boolean.FALSE);
    }

    /* renamed from: e */
    public final String m19976e(Activity activity, Map params) {
        String strM50295a = C14230c.f42043a.m50295a(activity, params);
        if (strM50295a == null) {
            return null;
        }
        TrackUtil.tryUpdateNextPageSpmUrl(strM50295a);
        return strM50295a;
    }

    /* renamed from: f */
    public final void m19977f(Uri uri, Map params) {
        String queryParameter;
        Object obj = params.get("bizCode");
        if ((obj == null || (queryParameter = obj.toString()) == null) && (queryParameter = uri.getQueryParameter("bizCode")) == null) {
            return;
        }
        C3677c.f12547a.m15908e(MapsKt.mapOf(TuplesKt.m57998to("bizCode", queryParameter)));
    }
}
