package p524qm;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.notifications.settings.platform.data.mixer.MixerUpdateSettingBody;
import com.aliexpress.aer.notifications.settings.platform.data.model.UpdateSettingResponse;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p560rm.AbstractC20849a;
import ph.AbstractC20193g;
import ph.AbstractC20196j;

/* renamed from: qm.c */
/* loaded from: classes4.dex */
public final class C20495c extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f60261d;

    /* renamed from: e */
    public final Class f60262e;

    /* renamed from: qm.c$a */
    public static final class a implements Function1 {

        /* renamed from: qm.c$a$a, reason: collision with other inner class name */
        public static final class C23816a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "api/v2/np/subscription/update";
            }
        }

        /* renamed from: a */
        public final void m65502a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new C23816a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m65502a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C20495c(MixerUpdateSettingBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f60261d = AbstractC20196j.m64681f(this, body);
        this.f60262e = UpdateSettingResponse.class;
        m52098a(new a());
        AbstractC20193g.m64668e(this, AbstractC20849a.m66729a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f60261d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f60262e;
    }
}
