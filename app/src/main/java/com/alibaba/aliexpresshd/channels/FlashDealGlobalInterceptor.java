package com.alibaba.aliexpresshd.channels;

import android.net.Uri;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.alibaba.aliexpresshd.channels.FlashDealGlobalInterceptor;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.utils.C5291c;
import com.taobao.orange.OConstant;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;

@Metadata(m57990d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 !2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJE\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R \u0010 \u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, m57991d2 = {"Lcom/alibaba/aliexpresshd/channels/FlashDealGlobalInterceptor;", "Lsg/a;", "<init>", "()V", "Landroid/net/Uri;", "", "authority", "h", "(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;", "Lsg/c;", "chain", "uri", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "firebaseJson", "defaultJson", "e", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lrg/d;", "c", "Ljava/util/List;", "a", "()Ljava/util/List;", "getFilters-9_BxmbA$annotations", "filters", "d", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nFlashDealGlobalInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlashDealGlobalInterceptor.kt\ncom/alibaba/aliexpresshd/channels/FlashDealGlobalInterceptor\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,73:1\n29#2:74\n*S KotlinDebug\n*F\n+ 1 FlashDealGlobalInterceptor.kt\ncom/alibaba/aliexpresshd/channels/FlashDealGlobalInterceptor\n*L\n50#1:74\n*E\n"})
/* loaded from: classes4.dex */
public final class FlashDealGlobalInterceptor implements InterfaceC21534a {

    /* renamed from: e */
    public static final String[] f14174e = {"aliexpress.ru", "aliexpress.com"};

    /* renamed from: c, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69134b(this, new Function1() { // from class: o8.k
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return FlashDealGlobalInterceptor.m17428f((InterfaceC20813e) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final Unit m17428f(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: o8.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlashDealGlobalInterceptor.m17429g((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final Unit m17429g(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c(OConstant.HTTP, "https");
        String[] strArr = f14174e;
        filter.mo66656a((String[]) Arrays.copyOf(strArr, strArr.length));
        filter.mo66657b("/flashdeal.*");
        return Unit.INSTANCE;
    }

    /* renamed from: h */
    private final Uri m17430h(Uri uri, String str) {
        String query = uri.getQuery();
        if (query == null) {
            query = "";
        }
        return Uri.parse("aliexpress://" + str + WVUtils.URL_DATA_CHAR + query);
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
        String path = uri.getPath();
        if (path == null) {
            return false;
        }
        String strM15249f = C5291c.m21526i().m15249f();
        if (strM15249f == null) {
            strM15249f = "";
        }
        if (StringsKt.startsWith$default(strM15249f, AgooConstants.MESSAGE_LOCAL, false, 2, (Object) null) && Intrinsics.areEqual(m17431e(C5291c.m21525h().m15249f(), C5291c.m21525h().m15248e()), path)) {
            return chain.mo69127a(m17430h(uri, "flashdeal"), params, presenter, screenCloseCallbackList);
        }
        return false;
    }

    /* renamed from: e */
    public final String m17431e(String firebaseJson, String defaultJson) throws JSONException {
        try {
            try {
                if (firebaseJson == null) {
                    firebaseJson = "";
                }
                String string = new JSONObject(firebaseJson).getString("path_to_replace");
                Intrinsics.checkNotNull(string);
                return string;
            } catch (Exception unused) {
                if (defaultJson == null) {
                    defaultJson = "";
                }
                String string2 = new JSONObject(defaultJson).getString("path_to_replace");
                Intrinsics.checkNotNull(string2);
                return string2;
            }
        } catch (Exception e11) {
            throw new RuntimeException("Failed to extract Firebase path", e11);
        }
    }
}
