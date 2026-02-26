package com.alibaba.aliexpresshd.channels;

import android.net.Uri;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.alibaba.aliexpresshd.channels.ChannelGlobalInterceptor;
import com.alibaba.aliexpresshd.home.p059ui.RealMainActivity;
import com.taobao.orange.OConstant;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd0.InterfaceC19430a;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;

@Metadata(m57990d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0001\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004JE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0019\u001a\u00020\u0011*\u00020\u00072\u0012\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0017\"\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR \u0010!\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b \u0010\u0004\u001a\u0004\b\u001e\u0010\u001fR\"\u0010%\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020$0#0\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001f¨\u0006'"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/channels/ChannelGlobalInterceptor;", "Lsg/a;", "Lnd0/a;", "<init>", "()V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "authority", "k", "(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;", "", "segments", "j", "(Landroid/net/Uri;[Ljava/lang/String;)Z", "Lrg/d;", "c", "Ljava/util/List;", "a", "()Ljava/util/List;", "getFilters-9_BxmbA$annotations", "filters", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "activitiesClassList", "d", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nChannelGlobalInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelGlobalInterceptor.kt\ncom/alibaba/aliexpresshd/channels/ChannelGlobalInterceptor\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,79:1\n29#2:80\n12637#3,2:81\n*S KotlinDebug\n*F\n+ 1 ChannelGlobalInterceptor.kt\ncom/alibaba/aliexpresshd/channels/ChannelGlobalInterceptor\n*L\n54#1:80\n59#1:81,2\n*E\n"})
/* loaded from: classes.dex */
public final class ChannelGlobalInterceptor implements InterfaceC21534a, InterfaceC19430a {

    /* renamed from: e */
    public static final String[] f14161e = {"aliexpress.ru", "aliexpress.com"};

    /* renamed from: f */
    public static final String[] f14162f = {"/top.*", "/combo.*"};

    /* renamed from: g */
    public static final String[] f14163g = {"top", "combo"};

    /* renamed from: c, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69134b(this, new Function1() { // from class: o8.c
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ChannelGlobalInterceptor.m17408g((InterfaceC20813e) obj);
        }
    });

    /* renamed from: g */
    public static final Unit m17408g(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: o8.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChannelGlobalInterceptor.m17409h((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: o8.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChannelGlobalInterceptor.m17410i((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: h */
    public static final Unit m17409h(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c(OConstant.HTTP, "https");
        String[] strArr = f14161e;
        filter.mo66656a((String[]) Arrays.copyOf(strArr, strArr.length));
        filter.mo66657b("/one-price.*");
        return Unit.INSTANCE;
    }

    /* renamed from: i */
    public static final Unit m17410i(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c(OConstant.HTTP, "https");
        String[] strArr = f14161e;
        filter.mo66656a((String[]) Arrays.copyOf(strArr, strArr.length));
        String[] strArr2 = f14162f;
        filter.mo66657b((String[]) Arrays.copyOf(strArr2, strArr2.length));
        return Unit.INSTANCE;
    }

    @Override // sg.InterfaceC21534a
    /* renamed from: a, reason: from getter */
    public List getFilters() {
        return this.filters;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    @Override // sg.InterfaceC21534a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo16852b(sg.InterfaceC21536c r3, android.net.Uri r4, java.util.Map r5, com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d r6, sg.InterfaceC21536c.a r7) {
        /*
            r2 = this;
            java.lang.String r0 = "chain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "presenter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "screenCloseCallbackList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "one-price"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            boolean r0 = r2.m17411j(r4, r0)
            if (r0 == 0) goto L2c
            java.lang.String r0 = "1pnn"
            android.net.Uri r4 = r2.m17412k(r4, r0)
            goto L49
        L2c:
            boolean r0 = p364kf.C17759a.m57802C0()
            if (r0 == 0) goto L48
            java.lang.String[] r0 = com.alibaba.aliexpresshd.channels.ChannelGlobalInterceptor.f14163g
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String[] r0 = (java.lang.String[]) r0
            boolean r0 = r2.m17411j(r4, r0)
            if (r0 == 0) goto L48
            java.lang.String r0 = "choiceDeeplink"
            android.net.Uri r4 = r2.m17412k(r4, r0)
            goto L49
        L48:
            r4 = 0
        L49:
            if (r4 != 0) goto L4d
            r3 = 0
            return r3
        L4d:
            boolean r3 = r3.mo69127a(r4, r5, r6, r7)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpresshd.channels.ChannelGlobalInterceptor.mo16852b(sg.c, android.net.Uri, java.util.Map, com.aliexpress.aer.core.navigation.presenter.d, sg.c$a):boolean");
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c */
    public List getActivitiesClassList() {
        return CollectionsKt.listOf(RealMainActivity.class);
    }

    /* renamed from: j */
    public final boolean m17411j(Uri uri, String... strArr) {
        List<String> pathSegments = uri.getPathSegments();
        Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
        String str = (String) CollectionsKt.firstOrNull((List) pathSegments);
        if (str == null) {
            return false;
        }
        for (String str2 : strArr) {
            if (Intrinsics.areEqual(str2, str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public final Uri m17412k(Uri uri, String str) {
        String query = uri.getQuery();
        if (query == null) {
            query = "";
        }
        return Uri.parse("aliexpress://" + str + WVUtils.URL_DATA_CHAR + query);
    }
}
