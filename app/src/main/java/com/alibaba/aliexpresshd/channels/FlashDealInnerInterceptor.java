package com.alibaba.aliexpresshd.channels;

import android.net.Uri;
import com.alibaba.aliexpresshd.channels.FlashDealInnerInterceptor;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.utils.C5296h;
import com.aliexpress.common.util.AbstractC7863e;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;
import s30.C21415i;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;

@Metadata(m57990d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJE\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J?\u0010\u001b\u001a\u00020\b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u00072\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\"\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006$"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/channels/FlashDealInnerInterceptor;", "Lsg/a;", "<init>", "()V", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder$ScreenType;", "i", "()Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder$ScreenType;", "", "", "bodyParams", "", "f", "(Ljava/util/Map;)Ljava/util/Map;", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", AgooConstants.MESSAGE_BODY, "screenType", "e", "(Ljava/util/Map;Ljava/util/Map;Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder$ScreenType;)Ljava/lang/String;", "Lrg/d;", "c", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "d", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nFlashDealInnerInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlashDealInnerInterceptor.kt\ncom/alibaba/aliexpresshd/channels/FlashDealInnerInterceptor\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n29#2:76\n1#3:77\n*S KotlinDebug\n*F\n+ 1 FlashDealInnerInterceptor.kt\ncom/alibaba/aliexpresshd/channels/FlashDealInnerInterceptor\n*L\n38#1:76\n*E\n"})
/* loaded from: classes4.dex */
public final class FlashDealInnerInterceptor implements InterfaceC21534a {

    /* renamed from: c, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69134b(this, new Function1() { // from class: o8.m
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return FlashDealInnerInterceptor.m17435g((InterfaceC20813e) obj);
        }
    });

    /* renamed from: f */
    private final Map m17434f(Map bodyParams) {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.putAll(bodyParams);
        mapCreateMapBuilder.put("analyticsPageName", "tm800052918");
        mapCreateMapBuilder.put("isNeedDisplayTabbar", Boolean.FALSE);
        return MapsKt.build(mapCreateMapBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final Unit m17435g(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: o8.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlashDealInnerInterceptor.m17436h((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static final Unit m17436h(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aecmd", "aliexpress");
        filter.mo66656a("flashdeal");
        return Unit.INSTANCE;
    }

    /* renamed from: i */
    private final MixerArgs.Builder.ScreenType m17437i() {
        return MixerArgs.Builder.ScreenType.FULLSCREEN;
    }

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
        try {
            Map mapM29441c = AbstractC7863e.m29441c(uri.toString());
            if (mapM29441c == null) {
                mapM29441c = MapsKt.emptyMap();
            }
            return chain.mo69127a(Uri.parse(m17438e(m17434f(mapM29441c), mapM29441c, m17437i())), params, presenter, screenCloseCallbackList);
        } catch (Exception e11) {
            C21415i c21415iM68740b = C21415i.m68740b();
            Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
            AbstractC4882b.m20318f(c21415iM68740b, new OpenChannelException("flashdeal", e11), null, 2, null);
            return false;
        }
    }

    /* renamed from: e */
    public final String m17438e(Map params, Map body, MixerArgs.Builder.ScreenType screenType) {
        C5296h c5296h = new C5296h("aliexpress://mixer/open/" + screenType.getPathUrl());
        Object obj = params.get("spmC");
        if (obj != null) {
            C5296h.m21563b(c5296h, "spmC", obj.toString(), false, 4, null);
        }
        Object obj2 = params.get("spmD");
        if (obj2 != null) {
            C5296h.m21563b(c5296h, "spmD", obj2.toString(), false, 4, null);
        }
        C5296h c5296hM21563b = C5296h.m21563b(C5296h.m21563b(C5296h.m21563b(c5296h, "path", "mobile-layout/flashdeal", false, 4, null), "interceptors", "[\"mtop\",\"mixer\"]", false, 4, null), "method", "post", false, 4, null);
        String string = new JSONObject(params).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C5296h c5296hM21563b2 = C5296h.m21563b(c5296hM21563b, "params", string, false, 4, null);
        String string2 = new JSONObject(body).toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return C5296h.m21563b(c5296hM21563b2, AgooConstants.MESSAGE_BODY, string2, false, 4, null).m21565c();
    }
}
