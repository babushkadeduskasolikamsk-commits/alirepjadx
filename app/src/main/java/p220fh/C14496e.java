package p220fh;

import com.aliexpress.aer.core.network.model.request.Request;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19729s;
import okhttp3.C19770y;
import p519qh.AbstractC20482e;
import p555rh.C20821e;
import ph.AbstractC20188b;

/* renamed from: fh.e */
/* loaded from: classes.dex */
public final class C14496e {

    /* renamed from: a */
    public final C20821e f42855a;

    public C14496e(C20821e requestBodyBuilder) {
        Intrinsics.checkNotNullParameter(requestBodyBuilder, "requestBodyBuilder");
        this.f42855a = requestBodyBuilder;
    }

    /* renamed from: a */
    public final C19770y m51015a(Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return m51016b(request);
    }

    /* renamed from: b */
    public final C19770y m51016b(Request request) {
        return AbstractC20188b.m64661b(AbstractC20188b.m64663d(this.f42855a, AbstractC20188b.m64662c(AbstractC20188b.m64660a(new C19770y.a().m63678l(AbstractC20482e.m65485b(request)).m63672f(C19729s.f58158b.m63287g(request.getHeaders())), request.getCachePolicy()), request.getRetryPolicy()), request.getTask()), request.getOptions()).m63668b();
    }
}
