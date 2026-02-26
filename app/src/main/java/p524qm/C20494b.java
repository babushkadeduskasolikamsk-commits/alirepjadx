package p524qm;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.DataType;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.notifications.settings.platform.data.model.GetNotificationSettingsResponse;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19771z;
import p560rm.AbstractC20849a;
import ph.AbstractC20193g;
import ph.C20195i;

/* renamed from: qm.b */
/* loaded from: classes4.dex */
public final class C20494b extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f60259d;

    /* renamed from: e */
    public final Class f60260e;

    /* renamed from: qm.b$a */
    public static final class a implements Function1 {

        /* renamed from: qm.b$a$a, reason: collision with other inner class name */
        public static final class C23815a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "api/v1/np/subscription/get";
            }
        }

        /* renamed from: a */
        public final void m65499a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new C23815a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m65499a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C20494b() {
        new C20195i();
        this.f60259d = new Task.Post(new DataType.RequestBody(AbstractC19771z.a.m63680i(AbstractC19771z.Companion, "{}", null, 1, null)));
        this.f60260e = GetNotificationSettingsResponse.class;
        m52098a(new a());
        AbstractC20193g.m64668e(this, AbstractC20849a.m66729a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f60259d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f60260e;
    }
}
