package fo;

import android.content.Context;
import com.aliexpress.aer.webview.domain.usecase.C7566w;
import com.aliexpress.module.navigation.service.INavigationService;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p248go.C14936a;
import p548r9.AbstractC20694c;

/* renamed from: fo.g */
/* loaded from: classes4.dex */
public final class C14525g {

    /* renamed from: a */
    public final C7566w f42916a;

    public C14525g(C7566w whitelistProvider) {
        Intrinsics.checkNotNullParameter(whitelistProvider, "whitelistProvider");
        this.f42916a = whitelistProvider;
    }

    /* renamed from: b */
    public static /* synthetic */ List m51096b(C14525g c14525g, boolean z11, Context context, C14936a c14936a, INavigationService iNavigationService, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            iNavigationService = (INavigationService) AbstractC20694c.getServiceInstance(INavigationService.class);
        }
        return c14525g.m51097a(z11, context, c14936a, iNavigationService);
    }

    /* renamed from: a */
    public final List m51097a(boolean z11, Context context, C14936a analyticsService, INavigationService navService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(navService, "navService");
        return CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new InterfaceC14529k[]{new C14521c(), new C14519a(context, navService), new C14528j(), new C14524f(context), new C14527i(context), new C14531m(analyticsService), new C14520b(context)}), (Iterable) (z11 ? CollectionsKt.listOf((Object[]) new InterfaceC14529k[]{new C14522d(this.f42916a), new C14526h(this.f42916a)}) : CollectionsKt.emptyList()));
    }
}
