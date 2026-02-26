package p247gk;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.login.data.models.ReloginLayoutBody;
import com.aliexpress.aer.login.data.models.ReloginLayoutResponse;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: gk.j0 */
/* loaded from: classes4.dex */
public final class C14897j0 extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f44035d;

    /* renamed from: e */
    public final Class f44036e;

    /* renamed from: gk.j0$a */
    public static final class a implements Function1 {

        /* renamed from: gk.j0$a$a, reason: collision with other inner class name */
        public static final class C23740a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/v2/bx/auth/v2/app/layout/get-relogin-phone-layout";
            }
        }

        /* renamed from: a */
        public final void m52220a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23740a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m52220a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C14897j0(ReloginLayoutBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f44035d = AbstractC20196j.m64681f(this, body);
        this.f44036e = ReloginLayoutResponse.class;
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f44035d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f44036e;
    }
}
