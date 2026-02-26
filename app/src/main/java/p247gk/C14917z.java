package p247gk;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.login.data.models.FlowSessionIdRequestBody;
import com.aliexpress.aer.login.data.models.TokenDataResult;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: gk.z */
/* loaded from: classes4.dex */
public final class C14917z extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f44082d;

    /* renamed from: e */
    public final Class f44083e;

    /* renamed from: gk.z$a */
    public static final class a implements Function1 {

        /* renamed from: gk.z$a$a, reason: collision with other inner class name */
        public static final class C23759a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/v2/bx/auth/v3/app/entry-by-sns/login";
            }
        }

        /* renamed from: a */
        public final void m52278a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23759a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m52278a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C14917z(FlowSessionIdRequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f44082d = AbstractC20196j.m64681f(this, body);
        this.f44083e = TokenDataResult.class;
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f44082d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f44083e;
    }
}
