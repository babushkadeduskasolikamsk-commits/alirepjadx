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

/* renamed from: gk.v */
/* loaded from: classes4.dex */
public final class C14913v extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f44074d;

    /* renamed from: e */
    public final Class f44075e;

    /* renamed from: gk.v$a */
    public static final class a implements Function1 {

        /* renamed from: gk.v$a$a, reason: collision with other inner class name */
        public static final class C23755a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/v2/bx/auth/v2/app/entry-by-phone/login";
            }
        }

        /* renamed from: a */
        public final void m52266a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23755a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m52266a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C14913v(FlowSessionIdRequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f44074d = AbstractC20196j.m64681f(this, body);
        this.f44075e = TokenDataResult.class;
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f44074d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f44075e;
    }
}
