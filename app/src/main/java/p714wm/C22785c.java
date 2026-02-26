package p714wm;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.reviews.delivery.data.pojo.GetDeliveryReviewConfigResponse;
import gh.AbstractC14850c;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20193g;
import ph.AbstractC20196j;

/* renamed from: wm.c */
/* loaded from: classes4.dex */
public final class C22785c extends AbstractC14850c {

    /* renamed from: d */
    public final Class f67649d = GetDeliveryReviewConfigResponse.class;

    /* renamed from: e */
    public final Task.Get f67650e = AbstractC20196j.m64677b(this);

    /* renamed from: wm.c$a */
    public static final class a implements Function1 {

        /* renamed from: wm.c$a$a, reason: collision with other inner class name */
        public static final class C23854a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "review/v1/mobile/get-order-delivery-review-config";
            }
        }

        /* renamed from: a */
        public final void m72440a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new C23854a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m72440a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C22785c(long j11) {
        m52098a(new a());
        AbstractC20193g.m64673j(this, TuplesKt.m57998to("order_id", Long.valueOf(j11)));
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Get getTask() {
        return this.f67650e;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f67649d;
    }
}
