package fo;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import com.aliexpress.aer.webview.domain.usecase.C7560q;
import fo.AbstractC14523e;
import kotlin.jvm.internal.Intrinsics;
import p248go.C14936a;

/* renamed from: fo.m */
/* loaded from: classes4.dex */
public final class C14531m implements InterfaceC14529k {

    /* renamed from: a */
    public final C7560q f42921a;

    public C14531m(C14936a analyticsService) {
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        this.f42921a = new C7560q(analyticsService);
    }

    @Override // fo.InterfaceC14529k
    /* renamed from: a */
    public AbstractC14523e mo51089a(WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Uri url = request.getUrl();
        C7560q c7560q = this.f42921a;
        Intrinsics.checkNotNull(url);
        if (!c7560q.m28624d(url)) {
            return AbstractC14523e.d.f42911a;
        }
        String string = url.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new AbstractC14523e.f(string);
    }
}
