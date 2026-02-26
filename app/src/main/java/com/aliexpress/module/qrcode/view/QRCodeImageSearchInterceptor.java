package com.aliexpress.module.qrcode.view;

import android.net.Uri;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.module.qrcode.view.QRCodeImageSearchInterceptor;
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
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;

@Metadata(m57990d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u00150\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u0019¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/module/qrcode/view/QRCodeImageSearchInterceptor;", "Lnd0/a;", "Lsg/a;", "<init>", "()V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "c", "Ljava/util/List;", "()Ljava/util/List;", "activitiesClassList", "Lrg/d;", "d", "a", "filters", "module-search_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nQRCodeImageSearchInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QRCodeImageSearchInterceptor.kt\ncom/aliexpress/module/qrcode/view/QRCodeImageSearchInterceptor\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,42:1\n29#2:43\n*S KotlinDebug\n*F\n+ 1 QRCodeImageSearchInterceptor.kt\ncom/aliexpress/module/qrcode/view/QRCodeImageSearchInterceptor\n*L\n39#1:43\n*E\n"})
/* loaded from: classes.dex */
public final class QRCodeImageSearchInterceptor implements InterfaceC19430a, InterfaceC21534a {

    /* renamed from: c, reason: from kotlin metadata */
    public final List activitiesClassList = CollectionsKt.listOf(QRCodeImageSearchActivity.class);

    /* renamed from: d, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69134b(this, new Function1() { // from class: ws.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return QRCodeImageSearchInterceptor.m30263f((InterfaceC20813e) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final Unit m30263f(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: ws.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QRCodeImageSearchInterceptor.m30264g((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final Unit m30264g(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("https");
        filter.mo66656a("m\\.aliexpress\\.com");
        filter.mo66657b("/app/search/imageSearch\\.html");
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
        Map mutableMap = MapsKt.toMutableMap(params);
        mutableMap.put("openType", "fullscreen_migration");
        return chain.mo69127a(Uri.parse("https://m.aliexpress.com/aer/search/image.html"), mutableMap, presenter, screenCloseCallbackList);
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c, reason: from getter */
    public List getActivitiesClassList() {
        return this.activitiesClassList;
    }
}
