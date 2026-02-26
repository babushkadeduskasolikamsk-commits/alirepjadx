package p778yd;

import com.aliexpress.aer.change.data.models.ChangeEmailInitNewRequestBody;
import com.aliexpress.aer.change.data.models.ChangeEmailInitNewResponse;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: yd.b */
/* loaded from: classes4.dex */
public final class C23189b extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f69122d;

    /* renamed from: e */
    public final Class f69123e;

    /* renamed from: yd.b$a */
    public static final class a implements Function1 {

        /* renamed from: yd.b$a$a, reason: collision with other inner class name */
        public static final class C23859a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/v2/bx/auth/v2/app/change-email/init-new";
            }
        }

        /* renamed from: a */
        public final void m73490a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23859a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m73490a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C23189b(ChangeEmailInitNewRequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f69122d = AbstractC20196j.m64681f(this, body);
        this.f69123e = ChangeEmailInitNewResponse.class;
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f69122d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f69123e;
    }
}
