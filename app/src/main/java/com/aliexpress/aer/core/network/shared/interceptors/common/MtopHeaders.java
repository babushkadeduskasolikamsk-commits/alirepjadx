package com.aliexpress.aer.core.network.shared.interceptors.common;

import android.util.Log;
import bc0.C3349c;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.middletier.IUnifiedSecurityComponent;
import com.alibaba.wireless.security.open.middletier.p066fc.IFCComponent;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.app.AbstractC8160a;
import com.taobao.accs.common.Constants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import mh.AbstractC19175f;
import mh.C19173d;
import nb0.AbstractC19420c;
import okhttp3.C19730t;
import org.jetbrains.annotations.NotNull;
import s30.C21415i;

/* loaded from: classes.dex */
public final class MtopHeaders {

    /* renamed from: a */
    public static final MtopHeaders f18060a = new MtopHeaders();

    /* renamed from: b */
    public static final Map f18061b = MapsKt.mapOf(TuplesKt.m57998to("x-app-ver", "x-app-ver"), TuplesKt.m57998to("x-bx-version", "x-bx-version"), TuplesKt.m57998to("x-pv", "pv"), TuplesKt.m57998to("x-appkey", "appKey"), TuplesKt.m57998to("x-sid", Constants.KEY_SID), TuplesKt.m57998to("x-uid", "uid"), TuplesKt.m57998to("x-devid", "deviceId"), TuplesKt.m57998to("x-utdid", "utdid"), TuplesKt.m57998to("x-ttid", "ttid"), TuplesKt.m57998to("x-t", "t"), TuplesKt.m57998to("x-features", "x-features"), TuplesKt.m57998to("x-reqbiz-ext", "reqbiz-ext"), TuplesKt.m57998to("x-mini-wua", "x-mini-wua"), TuplesKt.m57998to("x-sgext", "x-sgext"), TuplesKt.m57998to("x-sign", "x-sign"), TuplesKt.m57998to("x-umt", "x-umt"));

    /* renamed from: c */
    public static final List f18062c;

    /* renamed from: d */
    public static final List f18063d;

    /* renamed from: e */
    public static final Lazy f18064e;

    /* renamed from: f */
    public static final Lazy f18065f;

    /* renamed from: g */
    public static final Lazy f18066g;

    /* renamed from: h */
    public static final Lazy f18067h;

    /* renamed from: i */
    public static final Lazy f18068i;

    /* renamed from: j */
    public static final Lazy f18069j;

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/shared/interceptors/common/MtopHeaders$GetBXVersionException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "core-network-shared_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class GetBXVersionException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetBXVersionException(@NotNull String message, @NotNull Throwable cause) {
            super(message, cause);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/shared/interceptors/common/MtopHeaders$GetSecurityHeadersException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "core-network-shared_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class GetSecurityHeadersException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetSecurityHeadersException(@NotNull String message, @NotNull Throwable cause) {
            super(message, cause);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/shared/interceptors/common/MtopHeaders$HeaderException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "core-network-shared_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class HeaderException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeaderException(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    static {
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"x-app-ver", "x-bx-version", "x-pv", "x-appkey", "x-devid", "x-utdid", "x-ttid", "x-t", "x-mini-wua", "x-sgext", "x-sign", "x-umt"});
        f18062c = listListOf;
        f18063d = CollectionsKt.plus((Collection) listListOf, (Iterable) CollectionsKt.listOf((Object[]) new String[]{"x-sid", "x-uid"}));
        f18064e = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.network.shared.interceptors.common.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MtopHeaders.m21214u();
            }
        });
        f18065f = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.network.shared.interceptors.common.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MtopHeaders.m21217x();
            }
        });
        f18066g = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.network.shared.interceptors.common.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MtopHeaders.m21215v();
            }
        });
        f18067h = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.network.shared.interceptors.common.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MtopHeaders.m21212i();
            }
        });
        f18068i = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.network.shared.interceptors.common.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MtopHeaders.m21213j();
            }
        });
        f18069j = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.network.shared.interceptors.common.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MtopHeaders.m21216w();
            }
        });
    }

    /* renamed from: i */
    public static final String m21212i() {
        return ((IFCComponent) f18060a.m21225p().getInterface(IFCComponent.class)).getFCPluginVersion();
    }

    /* renamed from: j */
    public static final String m21213j() {
        return AbstractC19175f.m61474a(AbstractC8160a.m30717b());
    }

    /* renamed from: u */
    public static final SecurityGuardManager m21214u() {
        return SecurityGuardManager.getInstance(AbstractC8160a.m30717b());
    }

    /* renamed from: v */
    public static final C3349c m21215v() {
        return new C3349c();
    }

    /* renamed from: w */
    public static final String m21216w() {
        return C19173d.f55896a.m61463a();
    }

    /* renamed from: x */
    public static final IUnifiedSecurityComponent m21217x() {
        return (IUnifiedSecurityComponent) f18060a.m21225p().getInterface(IUnifiedSecurityComponent.class);
    }

    /* renamed from: g */
    public final Map m21218g(C19730t httpUrl, String str) {
        Intrinsics.checkNotNullParameter(httpUrl, "httpUrl");
        Map mapM21229t = m21229t(m21219h(str));
        List listM21224o = m21224o();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM21224o) {
            CharSequence charSequence = (CharSequence) mapM21229t.get((String) obj);
            if (charSequence == null || charSequence.length() == 0) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            String str2 = "Miss headers " + CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null) + " for url " + httpUrl.m63298i() + httpUrl.m63294d();
            C21415i.m68740b().m68743e(new HeaderException(str2));
            Log.e("AuthHeaders", str2);
        }
        return mapM21229t;
    }

    /* renamed from: h */
    public final Map m21219h(String str) {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("appKey", "30172683");
        mapCreateMapBuilder.put("pv", "6.3");
        LoginInfo loginInfoM26851j = C7039f.f22165a.m26851j();
        if (loginInfoM26851j != null && loginInfoM26851j.memberSeq > 0) {
            mapCreateMapBuilder.put(Constants.KEY_SID, loginInfoM26851j.accessToken);
            mapCreateMapBuilder.put("uid", String.valueOf(loginInfoM26851j.memberSeq));
        }
        MtopHeaders mtopHeaders = f18060a;
        mapCreateMapBuilder.put("deviceId", mtopHeaders.m21223n());
        mapCreateMapBuilder.put("utdid", mtopHeaders.m21223n());
        mapCreateMapBuilder.put("ttid", mtopHeaders.m21227r());
        mapCreateMapBuilder.put("t", String.valueOf(AbstractC19420c.m62239a()));
        mapCreateMapBuilder.put("x-features", "27");
        if (str == null) {
            str = "";
        }
        mapCreateMapBuilder.put("reqbiz-ext", str);
        mapCreateMapBuilder.put("data", "{}");
        mapCreateMapBuilder.put(MtopJSBridge.MtopJSParam.API, "mtop.aliexpress.ru.bx.cookie.context");
        mapCreateMapBuilder.put(MtopJSBridge.MtopJSParam.f38572V, "1.0");
        HashMap<String, Object> map = new HashMap<>();
        Object obj = mtopHeaders.m21226q().m15125m(mapCreateMapBuilder, "30172683", true).get("INPUT");
        Intrinsics.checkNotNull(obj);
        map.put("data", obj);
        map.put("appkey", "30172683");
        map.put(MtopJSBridge.MtopJSParam.API, "mtop.aliexpress.ru.bx.cookie.context");
        map.put("env", 0);
        map.put("useWua", Boolean.FALSE);
        try {
            Map securityFactors = mtopHeaders.m21228s().getSecurityFactors(map);
            if (securityFactors == null) {
                securityFactors = MapsKt.emptyMap();
            }
            mapCreateMapBuilder.putAll(securityFactors);
        } catch (SecException e11) {
            String str2 = "Get security headers failed with code " + e11.getErrorCode();
            C21415i.m68740b().m68743e(new GetSecurityHeadersException(str2, e11));
            Log.e("AuthHeaders", str2);
        } catch (Throwable th2) {
            C21415i.m68740b().m68743e(new GetSecurityHeadersException("Get security headers failed with code exception", th2));
            Log.e("AuthHeaders", "Get security headers failed with code exception");
        }
        mapCreateMapBuilder.put("x-app-ver", C19173d.a.f55898a.m61472f());
        mapCreateMapBuilder.put("x-bx-version", f18060a.m21221l());
        return MapsKt.build(mapCreateMapBuilder);
    }

    /* renamed from: k */
    public final String m21220k(String str) {
        if (str == null) {
            str = "";
        }
        return URLEncoder.encode(str, Charsets.UTF_8.name());
    }

    /* renamed from: l */
    public final String m21221l() {
        try {
            return m21222m();
        } catch (SecException e11) {
            String str = "Get bxVersion failed with code " + e11.getErrorCode();
            C21415i.m68740b().m68743e(new GetBXVersionException(str, e11));
            Log.e("AuthHeaders", str);
            return null;
        } catch (Throwable th2) {
            C21415i.m68740b().m68743e(new GetBXVersionException("Get bxVersion failed with code exception", th2));
            Log.e("AuthHeaders", "Get bxVersion failed with code exception");
            return null;
        }
    }

    /* renamed from: m */
    public final String m21222m() {
        return (String) f18067h.getValue();
    }

    /* renamed from: n */
    public final String m21223n() {
        return (String) f18068i.getValue();
    }

    /* renamed from: o */
    public final List m21224o() {
        LoginInfo loginInfoM26851j = C7039f.f22165a.m26851j();
        return (loginInfoM26851j != null ? loginInfoM26851j.memberSeq : 0L) > 0 ? f18063d : f18062c;
    }

    /* renamed from: p */
    public final SecurityGuardManager m21225p() {
        return (SecurityGuardManager) f18064e.getValue();
    }

    /* renamed from: q */
    public final C3349c m21226q() {
        return (C3349c) f18066g.getValue();
    }

    /* renamed from: r */
    public final String m21227r() {
        return (String) f18069j.getValue();
    }

    /* renamed from: s */
    public final IUnifiedSecurityComponent m21228s() {
        return (IUnifiedSecurityComponent) f18065f.getValue();
    }

    /* renamed from: t */
    public final Map m21229t(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : f18061b.entrySet()) {
            String str = (String) map.get(entry.getValue());
            if (str != null && (!StringsKt.isBlank(str))) {
                linkedHashMap.put(entry.getKey(), f18060a.m21220k(str));
            }
        }
        String strM30716a = AbstractC8160a.m30716a();
        if (strM30716a != null) {
            linkedHashMap.put("dia", strM30716a);
        }
        return linkedHashMap;
    }
}
