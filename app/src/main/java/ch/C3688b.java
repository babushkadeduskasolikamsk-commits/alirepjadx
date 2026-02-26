package ch;

import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.network.model.request.Request;
import com.aliexpress.aer.core.network.pojo.Response;
import com.aliexpress.aer.core.network.pojo.ResponseFactory;
import com.aliexpress.aer.core.network.pojo.Result;
import com.aliexpress.aer.core.network.shared.util.NetworkRequestError;
import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19694f;
import p431nh.C19464a;
import p519qh.AbstractC20482e;
import p744xg.InterfaceC22987c;
import p744xg.InterfaceC22988d;
import s30.C21415i;

/* renamed from: ch.b */
/* loaded from: classes.dex */
public final class C3688b implements InterfaceC19694f {

    /* renamed from: a */
    public final Continuation f12574a;

    /* renamed from: b */
    public final Request f12575b;

    /* renamed from: c */
    public final InterfaceC22987c f12576c;

    /* renamed from: d */
    public final InterfaceC22988d f12577d;

    /* renamed from: e */
    public final Function0 f12578e;

    public C3688b(Continuation continuation, Request request, InterfaceC22987c readerProvider, InterfaceC22988d mapper, Function0 removeRequestFromInProgress) {
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(readerProvider, "readerProvider");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(removeRequestFromInProgress, "removeRequestFromInProgress");
        this.f12574a = continuation;
        this.f12575b = request;
        this.f12576c = readerProvider;
        this.f12577d = mapper;
        this.f12578e = removeRequestFromInProgress;
    }

    @Override // okhttp3.InterfaceC19694f
    /* renamed from: a */
    public void mo15947a(InterfaceC19693e call, IOException e11) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(e11, "e");
        this.f12578e.invoke();
        if (call.mo62954t()) {
            Continuation continuation = this.f12574a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m74317constructorimpl(ResponseFactory.INSTANCE.cancelled()));
        } else {
            Continuation continuation2 = this.f12574a;
            Result.Companion companion2 = Result.INSTANCE;
            continuation2.resumeWith(Result.m74317constructorimpl(ResponseFactory.INSTANCE.somethingWentWrong(e11)));
        }
    }

    @Override // okhttp3.InterfaceC19694f
    /* renamed from: b */
    public void mo15948b(InterfaceC19693e call, C19687a0 okResponse) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(okResponse, "okResponse");
        this.f12578e.invoke();
        if (call.mo62954t()) {
            Continuation continuation = this.f12574a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m74317constructorimpl(ResponseFactory.INSTANCE.cancelled()));
        } else {
            Response responseMo51005a = this.f12576c.mo62804a(okResponse).mo51005a(this.f12577d, this.f12575b, okResponse);
            m15950d(responseMo51005a, this.f12575b);
            m15949c(call.mo62953b(), responseMo51005a);
            this.f12574a.resumeWith(Result.m74317constructorimpl(responseMo51005a));
        }
    }

    /* renamed from: c */
    public final void m15949c(C19770y c19770y, Response response) {
        NetworkRequestError.Case r02;
        com.aliexpress.aer.core.network.pojo.Result result = response.getResult();
        if (result instanceof Result.Error.DeserializationError) {
            r02 = NetworkRequestError.Case.DECODE;
        } else if (!(result instanceof Result.Error.HasErrorObject)) {
            return;
        } else {
            r02 = NetworkRequestError.Case.MIXER;
        }
        NetworkRequestError.Case r52 = r02;
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, new NetworkRequestError(c19770y, response.getRaw().getHeaders(), response.getRaw().getNetworkCode(), r52, null, 16, null), null, 2, null);
    }

    /* renamed from: d */
    public final Object m15950d(Response response, Request request) {
        try {
            Result.Companion companion = kotlin.Result.INSTANCE;
            C19464a.f57074a.m62400a(response, AbstractC20482e.m65485b(request));
            return kotlin.Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = kotlin.Result.INSTANCE;
            return kotlin.Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
