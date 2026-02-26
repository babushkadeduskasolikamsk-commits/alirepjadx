package p366kk;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.login.tools.data.models.ProcessIdRequestBody;
import com.aliexpress.aer.login.tools.data.models.ProcessStateResponse;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: kk.i */
/* loaded from: classes4.dex */
public final class C17795i extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f53114d;

    /* renamed from: e */
    public final Class f53115e;

    /* renamed from: kk.i$a */
    public static final class a implements Function1 {

        /* renamed from: kk.i$a$a, reason: collision with other inner class name */
        public static final class C23774a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/v2/bx/auth/v1/app/process/next-action";
            }
        }

        /* renamed from: a */
        public final void m57960a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23774a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m57960a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C17795i(ProcessIdRequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f53114d = AbstractC20196j.m64681f(this, body);
        this.f53115e = ProcessStateResponse.class;
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f53114d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f53115e;
    }
}
