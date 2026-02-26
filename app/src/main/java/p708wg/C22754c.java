package p708wg;

import com.aliexpress.aer.core.network.demo.requests.ResponseAbTestingBody;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import gh.AbstractC14850c;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20193g;
import ph.AbstractC20196j;

/* renamed from: wg.c */
/* loaded from: classes4.dex */
public final class C22754c extends AbstractC14850c {

    /* renamed from: d */
    public final Class f67608d = ResponseAbTestingBody.class;

    /* renamed from: e */
    public final Task.Get f67609e = AbstractC20196j.m64677b(this);

    /* renamed from: wg.c$a */
    public static final class a implements Function1 {

        /* renamed from: wg.c$a$a, reason: collision with other inner class name */
        public static final class C23851a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "mobile-layout/mixer-abs";
            }
        }

        /* renamed from: a */
        public final void m72405a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23851a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m72405a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C22754c() {
        m52098a(new a());
        AbstractC20193g.m64669f(this, TuplesKt.m57998to("Accept", MimeType.JSON));
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Get getTask() {
        return this.f67609e;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f67608d;
    }
}
