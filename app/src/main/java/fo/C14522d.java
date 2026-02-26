package fo;

import android.webkit.WebResourceRequest;
import com.aliexpress.aer.webview.data.pojo.Whitelist;
import com.aliexpress.aer.webview.domain.usecase.C7556m;
import com.aliexpress.aer.webview.domain.usecase.C7566w;
import fo.AbstractC14523e;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fo.d */
/* loaded from: classes4.dex */
public final class C14522d implements InterfaceC14529k {

    /* renamed from: a */
    public final C7566w f42905a;

    /* renamed from: b */
    public final C7556m f42906b;

    public C14522d(C7566w whitelistProvider) {
        Intrinsics.checkNotNullParameter(whitelistProvider, "whitelistProvider");
        this.f42905a = whitelistProvider;
        this.f42906b = new C7556m();
    }

    @Override // fo.InterfaceC14529k
    /* renamed from: a */
    public AbstractC14523e mo51089a(WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Whitelist whitelistM28629a = this.f42905a.m28629a();
        String host = request.getUrl().getHost();
        if (host != null && this.f42906b.m28615a(host, whitelistM28629a.getHosts())) {
            return AbstractC14523e.d.f42911a;
        }
        String string = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new AbstractC14523e.e("Host not in whitelist", string);
    }
}
