package p714wm;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.reviews.delivery.data.pojo.CreateDeliveryReviewResponse;
import com.aliexpress.aer.reviews.delivery.data.request.CreateDeliveryReviewRequestBody;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: wm.a */
/* loaded from: classes4.dex */
public final class C22783a extends AbstractC14850c {

    /* renamed from: d */
    public final Class f67639d;

    /* renamed from: e */
    public final Task.Post f67640e;

    /* renamed from: wm.a$a */
    public static final class a implements Function1 {

        /* renamed from: wm.a$a$a, reason: collision with other inner class name */
        public static final class C23853a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "review/v1/mobile/create-order-delivery-review";
            }
        }

        /* renamed from: a */
        public final void m72436a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new C23853a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m72436a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C22783a(CreateDeliveryReviewRequestBody requestBody) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        this.f67639d = CreateDeliveryReviewResponse.class;
        this.f67640e = AbstractC20196j.m64681f(this, requestBody);
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f67640e;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f67639d;
    }
}
