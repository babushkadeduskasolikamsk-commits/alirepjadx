package com.alibaba.aliexpresshd.channels;

import android.net.Uri;
import com.alibaba.aliexpresshd.channels.ChannelInnerInterceptor;
import com.alibaba.aliexpresshd.home.p059ui.RealMainActivity;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.utils.C5296h;
import com.aliexpress.common.util.AbstractC7863e;
import com.taobao.accs.common.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd0.InterfaceC19430a;
import od0.C19637b;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;
import s30.C21415i;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;

@Metadata(m57990d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001+B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJE\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJG\u0010 \u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00102\u0006\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010!J%\u0010#\u001a\u00020\"2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010&R\u0014\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&R\u001a\u0010-\u001a\u00020)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010*\u001a\u0004\b+\u0010,R\"\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u0002000/0.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010,¨\u00062"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/channels/ChannelInnerInterceptor;", "Lsg/a;", "Lnd0/a;", "", "channelName", "analyticsName", Constants.KEY_HOST, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder$ScreenType;", "j", "()Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder$ScreenType;", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "bodyParams", "f", "(Ljava/util/Map;)Ljava/util/Map;", "templatePath", AgooConstants.MESSAGE_BODY, "screenType", "k", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder$ScreenType;)Ljava/lang/String;", "", "g", "(Ljava/util/Map;)V", "c", "Ljava/lang/String;", "d", "e", "Lrg/d;", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "activitiesClassList", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nChannelInnerInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelInnerInterceptor.kt\ncom/alibaba/aliexpresshd/channels/ChannelInnerInterceptor\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n29#2:107\n1#3:108\n*S KotlinDebug\n*F\n+ 1 ChannelInnerInterceptor.kt\ncom/alibaba/aliexpresshd/channels/ChannelInnerInterceptor\n*L\n56#1:107\n*E\n"})
/* loaded from: classes.dex */
public abstract class ChannelInnerInterceptor implements InterfaceC21534a, InterfaceC19430a {

    /* renamed from: c, reason: from kotlin metadata */
    public final String channelName;

    /* renamed from: d, reason: from kotlin metadata */
    public final String analyticsName;

    /* renamed from: e, reason: from kotlin metadata */
    public final String host;

    /* renamed from: f, reason: from kotlin metadata */
    public final List filters;

    public ChannelInnerInterceptor(String channelName, String analyticsName, String host) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(analyticsName, "analyticsName");
        Intrinsics.checkNotNullParameter(host, "host");
        this.channelName = channelName;
        this.analyticsName = analyticsName;
        this.host = host;
        this.filters = AbstractC21537d.m69134b(this, new Function1() { // from class: o8.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChannelInnerInterceptor.m17415h(this.f57515a, (InterfaceC20813e) obj);
            }
        });
    }

    /* renamed from: h */
    public static final Unit m17415h(final ChannelInnerInterceptor channelInnerInterceptor, InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: o8.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChannelInnerInterceptor.m17416i(this.f57516a, (InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: i */
    public static final Unit m17416i(ChannelInnerInterceptor channelInnerInterceptor, InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aecmd", "aliexpress");
        filter.mo66656a(channelInnerInterceptor.host);
        return Unit.INSTANCE;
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
            String strM17420k = m17420k("mobile-layout/" + this.channelName, m17417f(mapM29441c), mapM29441c, m17419j());
            m17418g(params);
            return chain.mo69127a(Uri.parse(strM17420k), params, presenter, screenCloseCallbackList);
        } catch (Exception e11) {
            C21415i c21415iM68740b = C21415i.m68740b();
            Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
            AbstractC4882b.m20318f(c21415iM68740b, new OpenChannelException(this.channelName, e11), null, 2, null);
            return false;
        }
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c */
    public List mo16853c() {
        return CollectionsKt.listOf(RealMainActivity.class);
    }

    /* renamed from: f */
    public final Map m17417f(Map bodyParams) {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.putAll(bodyParams);
        mapCreateMapBuilder.put("analyticsPageName", this.analyticsName);
        mapCreateMapBuilder.put("isNeedDisplayTabbar", Boolean.FALSE);
        return MapsKt.build(mapCreateMapBuilder);
    }

    /* renamed from: g */
    public final void m17418g(Map params) {
        Object obj = params.get("tabOptions");
        C19637b c19637b = obj instanceof C19637b ? (C19637b) obj : null;
        if (c19637b != null) {
            c19637b.m62722b(false);
        }
    }

    /* renamed from: j */
    public MixerArgs.Builder.ScreenType m17419j() {
        return MixerArgs.Builder.ScreenType.FULLSCREEN;
    }

    /* renamed from: k */
    public final String m17420k(String templatePath, Map params, Map body, MixerArgs.Builder.ScreenType screenType) {
        C5296h c5296h = new C5296h("aliexpress://mixer/open/" + screenType.getPathUrl());
        Object obj = params.get("spmC");
        if (obj != null) {
            C5296h.m21563b(c5296h, "spmC", obj.toString(), false, 4, null);
        }
        Object obj2 = params.get("spmD");
        if (obj2 != null) {
            C5296h.m21563b(c5296h, "spmD", obj2.toString(), false, 4, null);
        }
        C5296h c5296hM21563b = C5296h.m21563b(C5296h.m21563b(C5296h.m21563b(c5296h, "path", templatePath, false, 4, null), "interceptors", "[\"mtop\",\"mixer\"]", false, 4, null), "method", "post", false, 4, null);
        String string = new JSONObject(params).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C5296h c5296hM21563b2 = C5296h.m21563b(c5296hM21563b, "params", string, false, 4, null);
        String string2 = new JSONObject(body).toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return C5296h.m21563b(c5296hM21563b2, AgooConstants.MESSAGE_BODY, string2, false, 4, null).m21565c();
    }
}
