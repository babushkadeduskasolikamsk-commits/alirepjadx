package p274ho;

import android.net.Uri;
import com.aliexpress.aer.webview.data.pojo.Whitelist;
import com.aliexpress.aer.webview.domain.usecase.C7556m;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ho.a */
/* loaded from: classes4.dex */
public abstract class AbstractC15186a {
    /* renamed from: a */
    public static final boolean m52988a(Whitelist whitelist, String url) {
        Intrinsics.checkNotNullParameter(whitelist, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        C7556m c7556m = new C7556m();
        Uri uri = Uri.parse(url);
        boolean zContains = CollectionsKt.contains(whitelist.getSchemes(), uri.getScheme());
        String host = uri.getHost();
        if (host == null) {
            host = "";
        }
        return c7556m.m28615a(host, whitelist.getHosts()) && zContains;
    }
}
