package cn;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.reviews.product.data.plain.request.DetailizationBody;
import com.aliexpress.aer.reviews.product.data.pojo.DetailizationResult;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: cn.c */
/* loaded from: classes4.dex */
public final class C3721c extends AbstractC14850c {

    /* renamed from: d */
    public final DetailizationBody f12673d;

    /* renamed from: e */
    public final Class f12674e;

    /* renamed from: f */
    public final Task.Post f12675f;

    /* renamed from: cn.c$a */
    public static final class a implements Function1 {

        /* renamed from: cn.c$a$a, reason: collision with other inner class name */
        public static final class C23535a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "review/v1/mobile/create-review-detailization";
            }
        }

        /* renamed from: a */
        public final void m16050a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new C23535a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m16050a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C3721c(DetailizationBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f12673d = body;
        this.f12674e = DetailizationResult.class;
        this.f12675f = AbstractC20196j.m64681f(this, body);
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f12675f;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f12674e;
    }
}
