package p778yd;

import com.aliexpress.aer.change.data.models.ChangePhonePrepareChangeRequestBody;
import com.aliexpress.aer.change.data.models.ChangePhonePrepareChangeResponse;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ph.AbstractC20196j;

/* renamed from: yd.j */
/* loaded from: classes4.dex */
public final class C23197j extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f69138d;

    /* renamed from: e */
    public final Class f69139e;

    /* renamed from: yd.j$a */
    public static final class a implements Function1 {

        /* renamed from: yd.j$a$a, reason: collision with other inner class name */
        public static final class C23867a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/v2/bx/auth/v2/app/change-phone/prepare-change";
            }
        }

        /* renamed from: a */
        public final void m73514a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new C23867a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m73514a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C23197j(ChangePhonePrepareChangeRequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f69138d = AbstractC20196j.m64681f(this, body);
        this.f69139e = ChangePhonePrepareChangeResponse.class;
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f69138d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f69139e;
    }
}
