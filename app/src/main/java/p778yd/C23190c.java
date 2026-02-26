package p778yd;

import com.aliexpress.aer.change.data.models.ChangeEmailInitOldRequestBody;
import com.aliexpress.aer.change.data.models.ChangeEmailInitOldResponse;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: yd.c */
/* loaded from: classes4.dex */
public final class C23190c extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f69124d;

    /* renamed from: e */
    public final Class f69125e;

    /* renamed from: yd.c$a */
    public static final class a implements Function1 {

        /* renamed from: yd.c$a$a, reason: collision with other inner class name */
        public static final class C23860a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/v2/bx/auth/v2/app/change-email/init-old";
            }
        }

        /* renamed from: a */
        public final void m73493a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23860a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m73493a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C23190c(ChangeEmailInitOldRequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f69124d = AbstractC20196j.m64681f(this, body);
        this.f69125e = ChangeEmailInitOldResponse.class;
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f69124d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f69125e;
    }
}
