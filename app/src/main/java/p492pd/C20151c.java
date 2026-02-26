package p492pd;

import com.aliexpress.aer.binding.data.models.BindingVerifyInitResponse;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p457od.InterfaceC19635a;
import ph.AbstractC20196j;

/* renamed from: pd.c */
/* loaded from: classes4.dex */
public final class C20151c extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f59107d;

    /* renamed from: e */
    public final Class f59108e;

    /* renamed from: pd.c$a */
    public static final class a implements Function1 {

        /* renamed from: pd.c$a$a, reason: collision with other inner class name */
        public static final class C23811a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/v2/bx/auth/v2/app/bind/init";
            }
        }

        /* renamed from: a */
        public final void m64591a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23811a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m64591a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C20151c(InterfaceC19635a body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f59107d = AbstractC20196j.m64681f(this, body);
        this.f59108e = BindingVerifyInitResponse.class;
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f59107d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f59108e;
    }
}
