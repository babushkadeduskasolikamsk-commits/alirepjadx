package p716wo;

import com.aliexpress.aer.core.mixer.experimental.presentation.C4969e;
import com.aliexpress.aer.core.utils.C5294f;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mixer.data.C20900a;
import ru.aliexpress.mixer.data.MixerRequestMeta;
import ru.aliexpress.mixer.experimental.MetaTemplateFetcher;

/* renamed from: wo.u */
/* loaded from: classes4.dex */
public final class C22811u extends C4969e {
    public C22811u() {
        super(null);
    }

    /* renamed from: d */
    public static final Unit m72453d(MixerRequestMeta request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String strM21517b = C5294f.m21560m().m21517b();
        request.m66889o(MixerRequestMeta.ErrorPolicy.IGNORE_CANCELLATION);
        request.m66891q("/mobile-layout/" + strM21517b);
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.presentation.C4969e
    /* renamed from: a */
    public C20900a mo20573a() {
        C20900a c20900a = new C20900a();
        c20900a.m66896a(new Function1() { // from class: wo.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C22811u.m72453d((MixerRequestMeta) obj);
            }
        });
        return c20900a;
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.presentation.C4969e
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public C22809s mo20574b(C20900a requestInterceptor, MetaTemplateFetcher metaTemplateFetcher) {
        Intrinsics.checkNotNullParameter(requestInterceptor, "requestInterceptor");
        return new C22809s(requestInterceptor, metaTemplateFetcher);
    }
}
