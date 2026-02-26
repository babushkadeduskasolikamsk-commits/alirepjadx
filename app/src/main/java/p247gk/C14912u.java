package p247gk;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.login.data.models.EntryByPhoneInitRequestBody;
import com.aliexpress.aer.login.data.models.EntryByPhoneInitResponse;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: gk.u */
/* loaded from: classes4.dex */
public final class C14912u extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f44072d;

    /* renamed from: e */
    public final Class f44073e;

    /* renamed from: gk.u$a */
    public static final class a implements Function1 {

        /* renamed from: gk.u$a$a, reason: collision with other inner class name */
        public static final class C23754a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/v2/bx/auth/v2/app/entry-by-phone/init";
            }
        }

        /* renamed from: a */
        public final void m52263a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23754a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m52263a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C14912u(EntryByPhoneInitRequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f44072d = AbstractC20196j.m64681f(this, body);
        this.f44073e = EntryByPhoneInitResponse.class;
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f44072d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f44073e;
    }
}
