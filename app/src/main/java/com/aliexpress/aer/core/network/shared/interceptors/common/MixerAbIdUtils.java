package com.aliexpress.aer.core.network.shared.interceptors.common;

import android.net.Uri;
import android.webkit.CookieManager;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.aer.core.cookie.AerCookieManager;
import com.aliexpress.aer.core.cookie.C4855e;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18445m1;
import kotlinx.coroutines.AbstractC18466r2;
import kotlinx.coroutines.C18457p1;
import p364kf.C17759a;
import p460og.C19661b;
import p745xh.C22991a;
import pg.InterfaceC20182a;

/* loaded from: classes.dex */
public final class MixerAbIdUtils {

    /* renamed from: a */
    public static final MixerAbIdUtils f18055a = new MixerAbIdUtils();

    /* renamed from: b */
    public static final ReentrantLock f18056b = new ReentrantLock();

    /* renamed from: c */
    public static final AbstractC18445m1 f18057c = AbstractC18466r2.m59216b("webViewCoroutineContext");

    /* renamed from: d */
    public static final Regex f18058d = new Regex("aer_abid=([^;]*)");

    /* renamed from: e */
    public static final List f18059e = CollectionsKt.listOf((Object[]) new String[]{"aliexpress.ru", "wapi.aliexpress.ru", "m.aliexpress.ru"});

    /* renamed from: f */
    public static final void m21197f(String url, Function0 action) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(action, "action");
        if (C17759a.m57850k0()) {
            MixerAbIdUtils mixerAbIdUtils = f18055a;
            if (mixerAbIdUtils.m21205i(url) && mixerAbIdUtils.m21200b(url) == null) {
                AbstractC18431j.m59116d(C18457p1.f53675a, f18057c, null, new MixerAbIdUtils$lockLoadingIfNoAbIdCookie$1(action, null), 2, null);
                return;
            }
        }
        action.invoke();
    }

    /* renamed from: g */
    public static final void m21198g(String str) {
        String strM21200b;
        if (str == null || (strM21200b = f18055a.m21200b(str)) == null) {
            return;
        }
        C19661b.f57648a.m62785d().mo64655a(strM21200b);
        m21199j();
    }

    /* renamed from: j */
    public static final void m21199j() {
        AbstractC18431j.m59116d(C18457p1.f53675a, f18057c, null, new MixerAbIdUtils$unlockLoadingSafely$1(null), 2, null);
    }

    /* renamed from: b */
    public final String m21200b(String str) {
        MatchResult matchResultFind$default;
        List<String> groupValues;
        String cookie = CookieManager.getInstance().getCookie(str);
        if (cookie == null || (matchResultFind$default = Regex.find$default(f18058d, cookie, 0, 2, null)) == null || (groupValues = matchResultFind$default.getGroupValues()) == null) {
            return null;
        }
        return groupValues.get(1);
    }

    /* renamed from: c */
    public final List m21201c() {
        Object objM74317constructorimpl;
        Object jSONArray;
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObjectM72853l = C22991a.f68269m.m72853l("abid_sync_domains");
            if (jSONObjectM72853l == null || (jSONArray = jSONObjectM72853l.getJSONArray("domains")) == null) {
                jSONArray = f18059e;
            }
            objM74317constructorimpl = Result.m74317constructorimpl(jSONArray);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        List list = f18059e;
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = list;
        }
        return (List) objM74317constructorimpl;
    }

    /* renamed from: d */
    public final ReentrantLock m21202d() {
        return f18056b;
    }

    /* renamed from: e */
    public final InterfaceC20182a m21203e() {
        return C19661b.f57648a.m62785d();
    }

    /* renamed from: h */
    public final void m21204h(String abid) {
        Intrinsics.checkNotNullParameter(abid, "abid");
        Iterator it = m21201c().iterator();
        while (it.hasNext()) {
            String string = it.next().toString();
            AerCookieManager aerCookieManagerM20250g = C4855e.f17346a.m20250g();
            aerCookieManagerM20250g.m20232n("https://" + string, "aer_abid=" + abid + "; Path=/; Domain=" + string);
        }
    }

    /* renamed from: i */
    public final boolean m21205i(String str) {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(Uri.parse(str));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        Uri uri = (Uri) objM74317constructorimpl;
        if (uri == null) {
            return false;
        }
        return m21201c().contains(uri.getHost());
    }
}
