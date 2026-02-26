package p220fh;

import com.aliexpress.aer.core.network.model.request.Request;
import com.aliexpress.aer.core.network.pojo.Response;
import com.aliexpress.aer.core.network.pojo.ResponseFactory;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19689b0;
import okhttp3.C19687a0;
import p744xg.InterfaceC22988d;
import p744xg.InterfaceC22989e;

/* renamed from: fh.f */
/* loaded from: classes.dex */
public final class C14497f implements InterfaceC22989e {

    /* renamed from: a */
    public static final C14497f f42856a = new C14497f();

    @Override // p744xg.InterfaceC22989e
    /* renamed from: a */
    public Response mo51005a(InterfaceC22988d interfaceC22988d, Request request, C19687a0 okResponse) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(interfaceC22988d, "<this>");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(okResponse, "okResponse");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(f42856a.m51017b(okResponse));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        boolean zM74324isSuccessimpl = Result.m74324isSuccessimpl(objM74317constructorimpl);
        if (zM74324isSuccessimpl) {
            if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
                objM74317constructorimpl = null;
            }
            return interfaceC22988d.mo50997a(request, okResponse, (String) objM74317constructorimpl);
        }
        if (zM74324isSuccessimpl) {
            throw new NoWhenBranchMatchedException();
        }
        return ResponseFactory.INSTANCE.readError(okResponse, Result.m74320exceptionOrNullimpl(objM74317constructorimpl));
    }

    /* renamed from: b */
    public final String m51017b(C19687a0 c19687a0) {
        AbstractC19689b0 abstractC19689b0M62859a = c19687a0.m62859a();
        if (abstractC19689b0M62859a != null) {
            return abstractC19689b0M62859a.m62895k();
        }
        return null;
    }
}
