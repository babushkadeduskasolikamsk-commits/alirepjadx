package p366kk;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.login.tools.data.models.LoginConfigResponse;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: kk.f */
/* loaded from: classes4.dex */
public final class C17792f extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f53108d;

    /* renamed from: e */
    public final Class f53109e;

    /* renamed from: kk.f$a */
    public static final class a implements Function1 {

        /* renamed from: kk.f$a$a, reason: collision with other inner class name */
        public static final class C23771a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/v2/bx/auth/v2/app/login-config/get";
            }
        }

        /* renamed from: a */
        public final void m57951a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23771a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m57951a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C17792f(Object body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f53108d = AbstractC20196j.m64681f(this, body);
        this.f53109e = LoginConfigResponse.class;
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f53108d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f53109e;
    }
}
