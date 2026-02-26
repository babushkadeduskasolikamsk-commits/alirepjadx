package fo;

import android.content.Context;
import android.webkit.WebResourceRequest;
import com.aliexpress.service.nav.Nav;
import fo.AbstractC14523e;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fo.f */
/* loaded from: classes4.dex */
public final class C14524f implements InterfaceC14529k {

    /* renamed from: a */
    public final Context f42915a;

    public C14524f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f42915a = context;
    }

    @Override // fo.InterfaceC14529k
    /* renamed from: a */
    public AbstractC14523e mo51089a(WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return Nav.m30740h(this.f42915a).m30758b().m30751E(request.getUrl().toString(), true) ? AbstractC14523e.b.f42909a : AbstractC14523e.d.f42911a;
    }
}
