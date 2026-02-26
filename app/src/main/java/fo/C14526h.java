package fo;

import android.webkit.WebResourceRequest;
import com.aliexpress.aer.webview.domain.usecase.C7566w;
import fo.AbstractC14523e;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fo.h */
/* loaded from: classes4.dex */
public final class C14526h implements InterfaceC14529k {

    /* renamed from: a */
    public final C7566w f42917a;

    public C14526h(C7566w whitelistProvider) {
        Intrinsics.checkNotNullParameter(whitelistProvider, "whitelistProvider");
        this.f42917a = whitelistProvider;
    }

    @Override // fo.InterfaceC14529k
    /* renamed from: a */
    public AbstractC14523e mo51089a(WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Set<String> schemes = this.f42917a.m28629a().getSchemes();
        String scheme = request.getUrl().getScheme();
        Intrinsics.checkNotNull(scheme);
        if (schemes.contains(scheme)) {
            return AbstractC14523e.d.f42911a;
        }
        String string = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new AbstractC14523e.e("Scheme not in whitelist", string);
    }
}
