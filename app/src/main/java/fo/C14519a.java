package fo;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import com.aliexpress.module.navigation.service.INavigationService;
import fo.AbstractC14523e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: fo.a */
/* loaded from: classes4.dex */
public final class C14519a implements InterfaceC14529k {

    /* renamed from: c */
    public static final a f42896c = new a(null);

    /* renamed from: a */
    public final Context f42897a;

    /* renamed from: b */
    public final INavigationService f42898b;

    /* renamed from: fo.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C14519a(Context context, INavigationService navService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(navService, "navService");
        this.f42897a = context;
        this.f42898b = navService;
    }

    @Override // fo.InterfaceC14529k
    /* renamed from: a */
    public AbstractC14523e mo51089a(WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Uri url = request.getUrl();
        String scheme = url.getScheme();
        if (scheme != null && StringsKt.contains$default((CharSequence) scheme, (CharSequence) "aecmd", false, 2, (Object) null)) {
            INavigationService iNavigationService = this.f42898b;
            Context context = this.f42897a;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            if (iNavigationService.dispatch((Activity) context, null, null, url.toString())) {
                return AbstractC14523e.b.f42909a;
            }
        }
        return AbstractC14523e.d.f42911a;
    }
}
