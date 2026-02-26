package p778yd;

import com.aliexpress.aer.change.data.models.ChangePasswordAttemptResponse;
import com.aliexpress.aer.change.data.models.VerifyRequestBody;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: yd.e */
/* loaded from: classes4.dex */
public final class C23192e extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f69128d;

    /* renamed from: e */
    public final Class f69129e;

    /* renamed from: yd.e$a */
    public static final class a implements Function1 {

        /* renamed from: yd.e$a$a, reason: collision with other inner class name */
        public static final class C23862a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/v2/bx/auth/v2/app/change-password/attempt";
            }
        }

        /* renamed from: a */
        public final void m73499a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23862a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m73499a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C23192e(VerifyRequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f69128d = AbstractC20196j.m64681f(this, body);
        this.f69129e = ChangePasswordAttemptResponse.class;
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f69128d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f69129e;
    }
}
