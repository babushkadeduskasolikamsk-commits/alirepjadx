package p266hd;

import com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor;
import com.aliexpress.aer.affiliate.tracker.repository.pojo.TrafficRedirectResponse;
import fr.InterfaceC14535a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: hd.b */
/* loaded from: classes4.dex */
public final class C15100b {

    /* renamed from: a */
    public final TrafficRedirectProcessor f44689a;

    public C15100b(TrafficRedirectProcessor redirectProcessor) {
        Intrinsics.checkNotNullParameter(redirectProcessor, "redirectProcessor");
        this.f44689a = redirectProcessor;
    }

    /* renamed from: c */
    public static final Unit m52781c(InterfaceC14535a interfaceC14535a, String str, TrafficRedirectResponse trafficRedirectResponse) {
        if (trafficRedirectResponse == null) {
            if (interfaceC14535a != null) {
                interfaceC14535a.onError();
            }
            return Unit.INSTANCE;
        }
        if (interfaceC14535a != null) {
            String targetUrl = trafficRedirectResponse.getTargetUrl();
            if (targetUrl.length() != 0) {
                str = targetUrl;
            }
            interfaceC14535a.mo19312a(str);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: b */
    public final void m52782b(final String url, final InterfaceC14535a interfaceC14535a) {
        Intrinsics.checkNotNullParameter(url, "url");
        TrafficRedirectProcessor.m19320o(this.f44689a, url, null, null, new Function1() { // from class: hd.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C15100b.m52781c(interfaceC14535a, url, (TrafficRedirectResponse) obj);
            }
        }, 6, null);
    }
}
