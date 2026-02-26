package com.aliexpress.aer.core.redirect;

import android.net.Uri;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.redirect.q */
/* loaded from: classes4.dex */
public final class C5262q {

    /* renamed from: a */
    public static final C5262q f18199a = new C5262q();

    /* renamed from: b */
    public static final List f18200b = CollectionsKt.listOf((Object[]) new String[]{"ali.click", "trk.mail.ru", "aliclick.shop", "sl.aliexpress.ru", "vyxy.adj.st"});

    /* renamed from: a */
    public final void m21439a(String originalUrl, String targetUrl) {
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        if (CollectionsKt.contains(f18200b, Uri.parse(originalUrl).getHost())) {
            TrackUtil.externalUrl = targetUrl;
            AbstractC4750c.m19865a().m19831v(targetUrl);
        }
    }
}
