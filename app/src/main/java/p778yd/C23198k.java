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

/* renamed from: yd.k */
/* loaded from: classes4.dex */
public final class C23198k extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f69140d;

    /* renamed from: e */
    public final Class f69141e;

    /* renamed from: yd.k$a */
    public static final class a implements Function1 {

        /* renamed from: yd.k$a$a, reason: collision with other inner class name */
        public static final class C23868a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/v2/bx/auth/v2/app/change-phone/verify-account";
            }
        }

        /* renamed from: a */
        public final void m73517a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23868a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m73517a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C23198k(VerifyRequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f69140d = AbstractC20196j.m64681f(this, body);
        this.f69141e = MessageResponse.class;
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f69140d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f69141e;
    }
}
