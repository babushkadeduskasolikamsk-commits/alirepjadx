package p266hd;

import com.adjust.sdk.Constants;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor;
import com.aliexpress.aer.affiliate.tracker.repository.pojo.TrafficRedirectResponse;
import com.aliexpress.module.traffic.service.constants.TrafficTrackEventId;
import com.aliexpress.service.app.AbstractC8160a;
import fr.C14536b;
import fr.InterfaceC14535a;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p546r7.AbstractC20679a;

/* renamed from: hd.e */
/* loaded from: classes4.dex */
public final class C15103e {

    /* renamed from: d */
    public static final a f44694d = new a(null);

    /* renamed from: a */
    public final TrafficRedirectProcessor f44695a;

    /* renamed from: b */
    public final C14536b f44696b;

    /* renamed from: c */
    public final InterfaceC14535a f44697c;

    /* renamed from: hd.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C15103e(TrafficRedirectProcessor redirectProcessor, C14536b params, InterfaceC14535a completeCallback) {
        Intrinsics.checkNotNullParameter(redirectProcessor, "redirectProcessor");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(completeCallback, "completeCallback");
        this.f44695a = redirectProcessor;
        this.f44696b = params;
        this.f44697c = completeCallback;
    }

    /* renamed from: d */
    public static final Unit m52792d(C15103e c15103e, TrafficRedirectResponse trafficRedirectResponse) {
        String targetUrl = trafficRedirectResponse != null ? trafficRedirectResponse.getTargetUrl() : null;
        if (targetUrl == null) {
            c15103e.f44697c.onError();
        } else {
            InterfaceC14535a interfaceC14535a = c15103e.f44697c;
            if (targetUrl.length() == 0) {
                targetUrl = c15103e.f44696b.m51100c();
            }
            interfaceC14535a.mo19312a(targetUrl);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: b */
    public final void m52793b(String str, String str2) {
        TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_DEEPLINK_TRAFFIC_REDIRECT, MapsKt.mapOf(TuplesKt.m57998to("url", this.f44696b.m51100c()), TuplesKt.m57998to("adid", str), TuplesKt.m57998to("pageId", this.f44696b.m51098a()), TuplesKt.m57998to(Constants.REFERRER, str2), TuplesKt.m57998to("utdid", AbstractC20679a.m66169c(AbstractC8160a.m30717b()))));
    }

    /* renamed from: c */
    public final void m52794c(String adId, String installReferrer) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(installReferrer, "installReferrer");
        m52793b(adId, installReferrer);
        this.f44695a.m19331n(this.f44696b.m51100c(), installReferrer, this.f44696b.m51101d(), new Function1() { // from class: hd.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C15103e.m52792d(this.f44693a, (TrafficRedirectResponse) obj);
            }
        });
    }
}
