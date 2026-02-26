package com.aliexpress.aer.core.analytics.aer.page;

import com.p125uc.webview.export.extension.UCCore;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import pe.C20167d;

/* renamed from: com.aliexpress.aer.core.analytics.aer.page.d */
/* loaded from: classes.dex */
public abstract class AbstractC4751d {
    /* renamed from: a */
    public static final Map m19866a(C4749b pageParameters, Map map) {
        Intrinsics.checkNotNullParameter(pageParameters, "pageParameters");
        String strM19853k = pageParameters.m19853k();
        String strM19847e = pageParameters.m19847e();
        String strM19848f = pageParameters.m19848f();
        Integer numM19851i = pageParameters.m19851i();
        String strM19852j = pageParameters.m19852j();
        String strM19856n = pageParameters.m19856n();
        String strM19854l = pageParameters.m19854l();
        String strM19859q = pageParameters.m19859q();
        String strM19849g = pageParameters.m19849g();
        String strM19861s = pageParameters.m19861s();
        Map mapM19850h = pageParameters.m19850h();
        return C20167d.m75809constructorimpl(strM19853k, (2097150 & 2) != 0 ? null : map != null ? C20167d.m75819getNameimpl(map) : null, (2097150 & 4) != 0 ? null : strM19847e, (2097150 & 8) != 0 ? null : map != null ? C20167d.m75816getChinaNameimpl(map) : null, (2097150 & 16) != 0 ? null : strM19848f, (2097150 & 32) != 0 ? null : map != null ? C20167d.m75817getCurrentUrlimpl$core_analytics_release(map) : null, (2097150 & 64) != 0 ? null : null, (2097150 & 128) != 0 ? null : null, (2097150 & 256) != 0 ? null : numM19851i, (2097150 & 512) != 0 ? null : strM19852j, (2097150 & 1024) != 0 ? null : strM19856n, (2097150 & 2048) != 0 ? null : map != null ? C20167d.m75821getPageLoadIdimpl(map) : null, (2097150 & 4096) != 0 ? null : strM19854l, (2097150 & 8192) != 0 ? null : map != null ? C20167d.m75820getPageEnterIdimpl$core_analytics_release(map) : null, (2097150 & 16384) != 0 ? null : strM19859q, (2097150 & 32768) != 0 ? null : strM19849g, (2097150 & 65536) != 0 ? null : strM19861s, (2097150 & 131072) != 0 ? null : pageParameters.m19858p(), (2097150 & 262144) != 0 ? null : Boolean.valueOf(pageParameters.m19863u()), (2097150 & 524288) == 0 ? Boolean.valueOf(pageParameters.m19862t()) : null, (2097150 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? MapsKt.emptyMap() : mapM19850h);
    }

    /* renamed from: b */
    public static final Map m19867b(C4749b pageParameters, Map map) {
        Intrinsics.checkNotNullParameter(pageParameters, "pageParameters");
        if (map == null) {
            return null;
        }
        String strM19853k = pageParameters.m19853k();
        String strM19847e = pageParameters.m19847e();
        String strM19848f = pageParameters.m19848f();
        Integer numM19851i = pageParameters.m19851i();
        String strM19852j = pageParameters.m19852j();
        String strM19856n = pageParameters.m19856n();
        String strM19854l = pageParameters.m19854l();
        String strM19859q = pageParameters.m19859q();
        String strM19849g = pageParameters.m19849g();
        String strM19861s = pageParameters.m19861s();
        Map mapM19850h = pageParameters.m19850h();
        return C20167d.m75812copyrBeSY1c$core_analytics_release(map, (1048383 & 1) != 0 ? null : strM19853k, (1048383 & 2) != 0 ? null : C20167d.m75823getPreviousNameimpl$core_analytics_release(map), (1048383 & 4) != 0 ? null : strM19847e, (1048383 & 8) != 0 ? null : C20167d.m75822getPreviousChinaNameimpl$core_analytics_release(map), (1048383 & 16) != 0 ? null : strM19848f, (1048383 & 32) != 0 ? null : C20167d.m75826getReferralUrlimpl$core_analytics_release(map), (1048383 & 64) != 0 ? null : null, (1048383 & 128) != 0 ? null : null, (1048383 & 256) != 0 ? null : numM19851i, (1048383 & 512) != 0 ? null : strM19852j, (1048383 & 1024) != 0 ? null : strM19856n, (1048383 & 2048) != 0 ? null : C20167d.m75825getPreviousPageLoadIdimpl(map), (1048383 & 4096) != 0 ? null : strM19854l, (1048383 & 8192) != 0 ? null : C20167d.m75824getPreviousPageEnterIdimpl$core_analytics_release(map), (1048383 & 16384) != 0 ? null : strM19859q, (1048383 & 32768) != 0 ? null : strM19849g, (1048383 & 65536) != 0 ? null : strM19861s, (1048383 & 131072) != 0 ? null : pageParameters.m19858p(), (1048383 & 262144) != 0 ? null : Boolean.valueOf(pageParameters.m19863u()), (1048383 & 524288) != 0 ? null : Boolean.valueOf(pageParameters.m19862t()), (1048383 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? MapsKt.emptyMap() : mapM19850h);
    }
}
