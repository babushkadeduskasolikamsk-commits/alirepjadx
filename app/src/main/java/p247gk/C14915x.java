package p247gk;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.login.data.models.EntryByPhoneVerifyRequestBody;
import com.aliexpress.aer.login.data.models.EntryByPhoneVerifyResponse;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: gk.x */
/* loaded from: classes4.dex */
public final class C14915x extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f44078d;

    /* renamed from: e */
    public final Class f44079e;

    /* renamed from: gk.x$a */
    public static final class a implements Function1 {

        /* renamed from: gk.x$a$a, reason: collision with other inner class name */
        public static final class C23757a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/v2/bx/auth/v2/app/entry-by-phone/verify";
            }
        }

        /* renamed from: a */
        public final void m52272a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23757a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m52272a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C14915x(EntryByPhoneVerifyRequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f44078d = AbstractC20196j.m64681f(this, body);
        this.f44079e = EntryByPhoneVerifyResponse.class;
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f44078d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f44079e;
    }
}
