package cd;

import ad.InterfaceC0180a;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult;
import com.aliexpress.aer.aernetwork.core.InterfaceC4604e;
import com.aliexpress.common.apibase.exception.AeNeedLoginException;
import com.aliexpress.common.p085io.net.akita.exception.AkException;
import com.aliexpress.common.p085io.net.akita.exception.AkInvokeException;
import com.aliexpress.common.p085io.net.akita.exception.AkServerStatusException;
import gd.InterfaceC14814c;
import java.io.StringReader;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19689b0;
import okhttp3.C19687a0;
import p185ed.InterfaceC14221a;
import p216fd.C14468a;

/* renamed from: cd.c */
/* loaded from: classes.dex */
public final class C3658c implements InterfaceC14814c {
    /* renamed from: f */
    public static final void m15854f(InterfaceC4604e interfaceC4604e, AERBusinessResult aERBusinessResult) {
        InterfaceC14221a callback = ((InterfaceC0180a) interfaceC4604e).getCallback();
        if (callback != null) {
            callback.mo17466a(aERBusinessResult);
        }
    }

    /* renamed from: g */
    public static final void m15855g(InterfaceC4604e interfaceC4604e, AERBusinessResult aERBusinessResult) {
        InterfaceC14221a callback = ((InterfaceC0180a) interfaceC4604e).getCallback();
        if (callback != null) {
            callback.mo17466a(aERBusinessResult);
        }
    }

    @Override // gd.InterfaceC14814c
    /* renamed from: a */
    public void mo15856a(final InterfaceC4604e request, C19687a0 response) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        if (!(request instanceof InterfaceC0180a)) {
            throw new IllegalStateException("Only BusinessResultRequest is allowed with this client");
        }
        InterfaceC0180a interfaceC0180a = (InterfaceC0180a) request;
        final AERBusinessResult aERBusinessResult = new AERBusinessResult(interfaceC0180a.getBusinessId());
        String str = null;
        if (response.m62863g() >= 400) {
            aERBusinessResult.mResultCode = 1;
            aERBusinessResult.setData(m15858e(response.m62863g()));
        } else {
            aERBusinessResult.mResultCode = 0;
            AbstractC19689b0 abstractC19689b0M62859a = response.m62859a();
            String strM62895k = abstractC19689b0M62859a != null ? abstractC19689b0M62859a.m62895k() : null;
            aERBusinessResult.setData(C14468a.f42813a.m50934b(strM62895k != null ? new StringReader(strM62895k) : null, interfaceC0180a.getResponseClass()));
            str = strM62895k;
        }
        aERBusinessResult.setRawData(str);
        aERBusinessResult.setOkResponse(response);
        aERBusinessResult.setResponseCode(response.m62863g());
        aERBusinessResult.setResponseHeaders(MapsKt.toMap(response.m62868n()));
        Log.e("AERNetworkClient", "invoking success callback");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: cd.a
            @Override // java.lang.Runnable
            public final void run() {
                C3658c.m15855g(request, aERBusinessResult);
            }
        });
    }

    @Override // gd.InterfaceC14814c
    /* renamed from: b */
    public void mo15857b(final InterfaceC4604e request, Throwable throwable) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (!(request instanceof InterfaceC0180a)) {
            throw new IllegalStateException("Only BusinessResultRequest is allowed with this client");
        }
        final AERBusinessResult aERBusinessResult = new AERBusinessResult(((InterfaceC0180a) request).getBusinessId());
        AkInvokeException akInvokeException = new AkInvokeException(65530, throwable.getMessage(), "");
        aERBusinessResult.mResultCode = 1;
        aERBusinessResult.setData(akInvokeException);
        aERBusinessResult.setResponseCode(65530);
        Log.e("AERNetworkClient", "invoking fail callback");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: cd.b
            @Override // java.lang.Runnable
            public final void run() {
                C3658c.m15854f(request, aERBusinessResult);
            }
        });
    }

    /* renamed from: e */
    public final Throwable m15858e(int i11) {
        return i11 / 100 == 5 ? new AkServerStatusException(i11, "Server error", "") : i11 == 401 ? new AeNeedLoginException("Unauthorized") : new AkException("Unknown error");
    }
}
