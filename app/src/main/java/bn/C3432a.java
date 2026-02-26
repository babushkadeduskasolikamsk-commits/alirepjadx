package bn;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.reviews.product.data.additional.request.RequestBody;
import com.aliexpress.aer.reviews.product.data.pojo.PublishReviewResult;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: bn.a */
/* loaded from: classes4.dex */
public final class C3432a extends AbstractC14850c {

    /* renamed from: d */
    public final RequestBody f11995d;

    /* renamed from: e */
    public final Class f11996e;

    /* renamed from: f */
    public final Task.Post f11997f;

    /* renamed from: bn.a$a */
    public static final class a implements Function1 {

        /* renamed from: bn.a$a$a, reason: collision with other inner class name */
        public static final class C23525a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "review/v1/mobile/create-additional-review";
            }
        }

        /* renamed from: a */
        public final void m15299a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new C23525a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m15299a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C3432a(RequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f11995d = body;
        this.f11996e = PublishReviewResult.class;
        this.f11997f = AbstractC20196j.m64681f(this, body);
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f11997f;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f11996e;
    }
}
