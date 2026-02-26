package gd;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult;
import com.aliexpress.aer.aernetwork.core.InterfaceC4604e;
import com.aliexpress.aer.aernetwork.core.processors.AnalyticsException;
import com.aliexpress.aer.aernetwork.core.processors.AnalyticsNoNetworkException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import p185ed.InterfaceC14221a;

/* renamed from: gd.a */
/* loaded from: classes.dex */
public final class C14812a implements InterfaceC14814c {

    /* renamed from: a */
    public static final a f43797a = new a(null);

    /* renamed from: gd.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Override // gd.InterfaceC14814c
    /* renamed from: a */
    public void mo15856a(InterfaceC4604e request, C19687a0 response) {
        int i11;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        if (!(request instanceof InterfaceC0180a)) {
            throw new IllegalStateException("Only BusinessResultRequest is allowed with this result processor");
        }
        InterfaceC0180a interfaceC0180a = (InterfaceC0180a) request;
        AERBusinessResult aERBusinessResult = new AERBusinessResult(interfaceC0180a.getBusinessId());
        if (response.m62851B0()) {
            i11 = 0;
        } else {
            aERBusinessResult.setData(new AnalyticsException(response.m62868n().m63262b("X-Aer-Trace-Id"), response.m62863g()));
            i11 = 1;
        }
        aERBusinessResult.mResultCode = i11;
        aERBusinessResult.setRawData(null);
        aERBusinessResult.setOkResponse(response);
        aERBusinessResult.setResponseCode(response.m62863g());
        aERBusinessResult.setResponseHeaders(MapsKt.toMap(response.m62868n()));
        InterfaceC14221a callback = interfaceC0180a.getCallback();
        if (callback != null) {
            callback.mo17466a(aERBusinessResult);
        }
    }

    @Override // gd.InterfaceC14814c
    /* renamed from: b */
    public void mo15857b(InterfaceC4604e request, Throwable throwable) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (!(request instanceof InterfaceC0180a)) {
            throw new IllegalStateException("Only BusinessResultRequest is allowed with this result processor");
        }
        InterfaceC0180a interfaceC0180a = (InterfaceC0180a) request;
        AERBusinessResult aERBusinessResult = new AERBusinessResult(interfaceC0180a.getBusinessId());
        aERBusinessResult.mResultCode = 1;
        aERBusinessResult.setData(new AnalyticsNoNetworkException());
        InterfaceC14221a callback = interfaceC0180a.getCallback();
        if (callback != null) {
            callback.mo17466a(aERBusinessResult);
        }
    }
}
