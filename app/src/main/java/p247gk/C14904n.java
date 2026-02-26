package p247gk;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.login.data.models.ActionVerificationByPhoneAttemptRequestBody;
import com.aliexpress.aer.login.tools.data.models.MessageResponse;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: gk.n */
/* loaded from: classes4.dex */
public final class C14904n extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f44049d;

    /* renamed from: e */
    public final Class f44050e;

    /* renamed from: gk.n$a */
    public static final class a implements Function1 {

        /* renamed from: gk.n$a$a, reason: collision with other inner class name */
        public static final class C23747a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/v2/bx/auth/v1/app/action/verification-phone/attempt";
            }
        }

        /* renamed from: a */
        public final void m52241a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23747a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m52241a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C14904n(ActionVerificationByPhoneAttemptRequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f44049d = AbstractC20196j.m64681f(this, body);
        this.f44050e = MessageResponse.class;
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f44049d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f44050e;
    }
}
