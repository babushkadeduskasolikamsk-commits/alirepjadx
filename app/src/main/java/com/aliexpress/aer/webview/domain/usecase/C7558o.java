package com.aliexpress.aer.webview.domain.usecase;

import android.net.Uri;
import com.aliexpress.aer.webview.domain.entity.PullToRefreshBlacklistConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p745xh.C22991a;

/* renamed from: com.aliexpress.aer.webview.domain.usecase.o */
/* loaded from: classes4.dex */
public final class C7558o {

    /* renamed from: b */
    public static final a f23429b = new a(null);

    /* renamed from: a */
    public final Lazy f23430a = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.webview.domain.usecase.n
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C7558o.m28618d();
        }
    });

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.o$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: d */
    public static final List m28618d() {
        Object objM72854m;
        List urls;
        C22991a c22991a = C22991a.f68269m;
        boolean zM72878M = c22991a.m72878M();
        if (zM72878M) {
            c22991a.m72852k().mo65355a();
            objM72854m = c22991a.m72854m("pull_to_refresh_blacklist", PullToRefreshBlacklistConfig.class, PullToRefreshBlacklistConfig.INSTANCE.serializer());
        } else {
            if (zM72878M) {
                throw new NoWhenBranchMatchedException();
            }
            objM72854m = null;
        }
        PullToRefreshBlacklistConfig pullToRefreshBlacklistConfig = (PullToRefreshBlacklistConfig) objM72854m;
        return (pullToRefreshBlacklistConfig == null || (urls = pullToRefreshBlacklistConfig.getUrls()) == null) ? CollectionsKt.emptyList() : urls;
    }

    /* renamed from: b */
    public final List m28619b() {
        return (List) this.f23430a.getValue();
    }

    /* renamed from: c */
    public final boolean m28620c(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        String str = uri.getHost() + uri.getPath();
        List listM28619b = m28619b();
        if ((listM28619b instanceof Collection) && listM28619b.isEmpty()) {
            return false;
        }
        Iterator it = listM28619b.iterator();
        while (it.hasNext()) {
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
