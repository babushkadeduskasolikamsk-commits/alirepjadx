package fo;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import com.aliexpress.aer.webview.domain.interceptors.InterceptionError;
import com.aliexpress.aer.webview.domain.usecase.C7555l;
import fo.AbstractC14523e;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fo.b */
/* loaded from: classes4.dex */
public final class C14520b implements InterfaceC14529k {

    /* renamed from: a */
    public final Context f42899a;

    /* renamed from: b */
    public final C7555l f42900b;

    public C14520b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f42899a = context;
        this.f42900b = new C7555l();
    }

    @Override // fo.InterfaceC14529k
    /* renamed from: a */
    public AbstractC14523e mo51089a(WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Uri url = request.getUrl();
        C7555l c7555l = this.f42900b;
        Intrinsics.checkNotNull(url);
        if (!c7555l.m28613c(url)) {
            return AbstractC14523e.d.f42911a;
        }
        if (m51090b(url)) {
            return AbstractC14523e.b.f42909a;
        }
        String string = url.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new AbstractC14523e.a(string, InterceptionError.CanNotOpenExternalDeeplink);
    }

    /* renamed from: b */
    public final boolean m51090b(Uri uri) {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            this.f42899a.startActivity(new Intent("android.intent.action.VIEW", uri));
            objM74317constructorimpl = Result.m74317constructorimpl(Boolean.TRUE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = bool;
        }
        return ((Boolean) objM74317constructorimpl).booleanValue();
    }
}
