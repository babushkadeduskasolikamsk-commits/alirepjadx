package cm;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.DataType;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.notifications.onboarding.data.model.NotificationOnboardingResult;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19771z;
import p364kf.C17759a;
import ph.C20195i;

/* renamed from: cm.a */
/* loaded from: classes4.dex */
public final class C3715a extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f12647d;

    /* renamed from: e */
    public final Class f12648e;

    /* renamed from: f */
    public final String f12649f;

    /* renamed from: cm.a$a */
    public static final class a implements Function1 {

        /* renamed from: cm.a$a$a, reason: collision with other inner class name */
        public static final class C23533a implements Function0 {

            /* renamed from: a */
            public final /* synthetic */ C3715a f12651a;

            public C23533a(C3715a c3715a) {
                this.f12651a = c3715a;
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return this.f12651a.f12649f + "/" + AbstractC3717c.f12661a;
            }
        }

        public a() {
        }

        /* renamed from: a */
        public final void m16040a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new C23533a(C3715a.this));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m16040a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C3715a() {
        new C20195i();
        this.f12647d = new Task.Post(new DataType.RequestBody(AbstractC19771z.a.m63680i(AbstractC19771z.Companion, "{}", null, 1, null)));
        this.f12648e = NotificationOnboardingResult.class;
        this.f12649f = C17759a.m57820P() ? "api/v1/np" : "v2/bx/auth";
        m52098a(new a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f12647d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f12648e;
    }
}
