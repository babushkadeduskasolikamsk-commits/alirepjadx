package bn;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.reviews.product.data.pojo.ConfigResult;
import gh.AbstractC14850c;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20193g;
import ph.AbstractC20196j;

/* renamed from: bn.c */
/* loaded from: classes4.dex */
public final class C3434c extends AbstractC14850c {

    /* renamed from: d */
    public final Class f12006d = ConfigResult.class;

    /* renamed from: e */
    public final Task.Get f12007e = AbstractC20196j.m64677b(this);

    /* renamed from: bn.c$a */
    public static final class a implements Function1 {

        /* renamed from: bn.c$a$a, reason: collision with other inner class name */
        public static final class C23526a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "review/v1/mobile/get-create-additional-review-config";
            }
        }

        /* renamed from: a */
        public final void m15303a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new C23526a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m15303a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C3434c(long j11) {
        m52098a(new a());
        AbstractC20193g.m64673j(this, TuplesKt.m57998to("order_line_id", String.valueOf(j11)));
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Get getTask() {
        return this.f12007e;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f12006d;
    }
}
