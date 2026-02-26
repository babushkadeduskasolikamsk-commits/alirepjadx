package zm;

import com.aliexpress.aer.core.mixer.experimental.presentation.C4969e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mixer.data.C20900a;
import ru.aliexpress.mixer.data.MixerRequestMeta;

/* renamed from: zm.b */
/* loaded from: classes4.dex */
public final class C23428b extends C4969e {

    /* renamed from: b */
    public final String f69818b;

    /* renamed from: c */
    public final String f69819c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23428b(String productId, String productSource) {
        super(null);
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productSource, "productSource");
        this.f69818b = productId;
        this.f69819c = productSource;
    }

    /* renamed from: d */
    public static final Unit m74146d(C23428b c23428b, MixerRequestMeta request) {
        Intrinsics.checkNotNullParameter(request, "request");
        request.m66891q("mobile-layout/product-reviews-list");
        request.m66876b("productId", c23428b.f69818b);
        request.m66876b("productSource", c23428b.f69819c);
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.presentation.C4969e
    /* renamed from: a */
    public C20900a mo20573a() {
        C20900a c20900a = new C20900a();
        c20900a.m66896a(new Function1() { // from class: zm.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C23428b.m74146d(this.f69817a, (MixerRequestMeta) obj);
            }
        });
        return c20900a;
    }
}
