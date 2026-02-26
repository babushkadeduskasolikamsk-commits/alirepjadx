package p778yd;

import com.aliexpress.aer.change.data.models.VerifyRequestBody;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.login.tools.data.models.MessageResponse;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: yd.a */
/* loaded from: classes4.dex */
public final class C23188a extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f69120d;

    /* renamed from: e */
    public final Class f69121e;

    /* renamed from: yd.a$a */
    public static final class a implements Function1 {

        /* renamed from: yd.a$a$a, reason: collision with other inner class name */
        public static final class C23858a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/v2/bx/auth/v2/app/change-email/attempt-old";
            }
        }

        /* renamed from: a */
        public final void m73487a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23858a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m73487a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C23188a(VerifyRequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f69120d = AbstractC20196j.m64681f(this, body);
        this.f69121e = MessageResponse.class;
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f69120d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f69121e;
    }
}
