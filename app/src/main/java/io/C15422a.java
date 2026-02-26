package io;

import android.net.Uri;
import com.aliexpress.aer.core.analytics.C4777h;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Locale;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p194eo.C14280e;

/* renamed from: io.a */
/* loaded from: classes4.dex */
public final class C15422a extends C4777h {

    /* renamed from: o */
    public static final a f45511o = new a(null);

    /* renamed from: l */
    public boolean f45512l;

    /* renamed from: m */
    public String f45513m;

    /* renamed from: n */
    public final Map f45514n;

    /* renamed from: io.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final String m53536a(Uri uri) {
            Uri uri2;
            Intrinsics.checkNotNullParameter(uri, "uri");
            if (uri.isOpaque()) {
                return "AERWV_" + uri.getScheme() + StringUtils.PROCESS_POSTFIX_DELIMITER + uri.getSchemeSpecificPart();
            }
            String strM53537b = m53537b(uri);
            if (strM53537b != null) {
                return strM53537b;
            }
            String queryParameter = uri.getQueryParameter("url");
            if (queryParameter != null && (uri2 = Uri.parse(queryParameter)) != null) {
                uri = uri2;
            }
            return "AERWV_" + uri.getScheme() + "://" + uri.getHost() + uri.getPath();
        }

        /* renamed from: b */
        public final String m53537b(Uri uri) {
            if (uri.isHierarchical()) {
                return uri.getQueryParameter(DictionaryKeys.V2_PAGENAME);
            }
            return null;
        }

        /* renamed from: c */
        public final String m53538c(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            String strM53537b = m53537b(uri);
            if (strM53537b == null) {
                return "newwebview";
            }
            String lowerCase = strM53537b.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase == null ? "newwebview" : lowerCase;
        }

        public a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C15422a(Uri sourceUri) {
        Intrinsics.checkNotNullParameter(sourceUri, "sourceUri");
        a aVar = f45511o;
        super(aVar.m53536a(sourceUri));
        this.f45513m = "";
        mo19494G(false);
        m19960K(aVar.m53538c(sourceUri));
        this.f45514n = MapsKt.mutableMapOf(TuplesKt.m57998to("url", sourceUri.toString()));
    }

    /* renamed from: O */
    public final void m53532O(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        mo19494G(true);
        if (Intrinsics.areEqual(this.f45513m, url)) {
            return;
        }
        this.f45513m = url;
        if (this.f45512l) {
            Uri uri = Uri.parse(url);
            a aVar = f45511o;
            Intrinsics.checkNotNull(uri);
            m19958I(aVar.m53536a(uri));
            m19960K(aVar.m53538c(uri));
        }
        mo19968y().put("url", url);
        m53534Q();
    }

    /* renamed from: P */
    public final void m53533P() {
        this.f45512l = mo19495v();
        m19955E();
    }

    /* renamed from: Q */
    public final void m53534Q() {
        m19961L(mo19968y());
        m19962N();
    }

    /* renamed from: R */
    public final void m53535R(C14280e pageAnalyticsParams) {
        Intrinsics.checkNotNullParameter(pageAnalyticsParams, "pageAnalyticsParams");
        m19958I(pageAnalyticsParams.m50415a());
        String strM50417c = pageAnalyticsParams.m50417c();
        if (strM50417c == null) {
            strM50417c = m19967x().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(strM50417c, "toLowerCase(...)");
        }
        m19960K(strM50417c);
        Map mapM50416b = pageAnalyticsParams.m50416b();
        if (mapM50416b != null) {
            mo19968y().putAll(mapM50416b);
        }
        this.f45512l = false;
        m53534Q();
    }

    @Override // com.aliexpress.aer.core.analytics.C4777h
    /* renamed from: y */
    public Map mo19968y() {
        return this.f45514n;
    }
}
