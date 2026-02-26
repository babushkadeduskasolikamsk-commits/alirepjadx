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

/* renamed from: gk.a0 */
/* loaded from: classes4.dex */
public final class C14879a0 extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f43999d;

    /* renamed from: e */
    public final Class f44000e;

    /* renamed from: gk.a0$a */
    public static final class a implements Function1 {

        /* renamed from: gk.a0$a$a, reason: collision with other inner class name */
        public static final class C23722a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/v2/bx/auth/v3/app/entry-by-sns/register";
            }
        }

        /* renamed from: a */
        public final void m52166a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23722a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m52166a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C14879a0(FlowSessionIdRequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f43999d = AbstractC20196j.m64681f(this, body);
        this.f44000e = TokenDataResult.class;
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f43999d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f44000e;
    }
}
