package p366kk;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.login.tools.data.models.VerificationResendCodeRequestBody;
import com.aliexpress.aer.login.tools.data.models.VerificationResendCodeResponse;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: kk.k */
/* loaded from: classes4.dex */
public final class C17797k extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f53118d;

    /* renamed from: e */
    public final Class f53119e;

    /* renamed from: kk.k$a */
    public static final class a implements Function1 {

        /* renamed from: kk.k$a$a, reason: collision with other inner class name */
        public static final class C23776a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/v2/bx/auth/v2/app/verification/resend-code";
            }
        }

        /* renamed from: a */
        public final void m57966a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23776a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m57966a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C17797k(VerificationResendCodeRequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f53118d = AbstractC20196j.m64681f(this, body);
        this.f53119e = VerificationResendCodeResponse.class;
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f53118d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f53119e;
    }
}
