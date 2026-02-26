package p220fh;

import com.aliexpress.aer.core.network.model.request.Request;
import com.aliexpress.aer.core.network.pojo.Response;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import p744xg.InterfaceC22988d;
import p744xg.InterfaceC22989e;

/* renamed from: fh.c */
/* loaded from: classes4.dex */
public final class C14494c implements InterfaceC22989e {

    /* renamed from: a */
    public static final C14494c f42853a = new C14494c();

    @Override // p744xg.InterfaceC22989e
    /* renamed from: a */
    public Response mo51005a(InterfaceC22988d interfaceC22988d, Request request, C19687a0 okResponse) {
        Intrinsics.checkNotNullParameter(interfaceC22988d, "<this>");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(okResponse, "okResponse");
        return interfaceC22988d.mo50997a(request, okResponse, null);
    }
}
