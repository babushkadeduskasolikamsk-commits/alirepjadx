package p366kk;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.login.tools.data.models.ActionVerificationResendRequestBody;
import com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: kk.d */
/* loaded from: classes4.dex */
public final class C17790d extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f53104d;

    /* renamed from: e */
    public final Class f53105e;

    /* renamed from: kk.d$a */
    public static final class a implements Function1 {

        /* renamed from: kk.d$a$a, reason: collision with other inner class name */
        public static final class C23769a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/v2/bx/auth/v1/app/action/verification/resend";
            }
        }

        /* renamed from: a */
        public final void m57945a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23769a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m57945a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C17790d(ActionVerificationResendRequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f53104d = AbstractC20196j.m64681f(this, body);
        this.f53105e = ActionVerificationResponse.class;
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f53104d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f53105e;
    }
}
