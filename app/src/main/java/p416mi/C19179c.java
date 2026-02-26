package p416mi;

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
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import okhttp3.C19687a0;
import p185ed.InterfaceC14221a;
import p426n7.AbstractC19397a;

/* renamed from: mi.c */
/* loaded from: classes.dex */
public final class C19179c implements InterfaceC14814c {
    /* renamed from: e */
    private final Throwable m61480e(int i11) {
        return i11 / 100 == 5 ? new AkServerStatusException(i11, "Server error", "") : i11 == 401 ? new AeNeedLoginException("Unauthorized") : new AkException("Unknown error");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final void m61481f(InterfaceC4604e interfaceC4604e, AERBusinessResult aERBusinessResult) {
        InterfaceC14221a callback = ((InterfaceC0180a) interfaceC4604e).getCallback();
        if (callback != null) {
            callback.mo17466a(aERBusinessResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final void m61482g(InterfaceC4604e interfaceC4604e, AERBusinessResult aERBusinessResult) {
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
        String strM62895k = null;
        if (response.m62863g() >= 400) {
            aERBusinessResult.mResultCode = 1;
            aERBusinessResult.setData(m61480e(response.m62863g()));
        } else {
            aERBusinessResult.mResultCode = 0;
            try {
                strM62895k = response.m62853G(LongCompanionObject.MAX_VALUE).m62895k();
                aERBusinessResult.setData(AbstractC19397a.m62158b(strM62895k, ((InterfaceC0180a) request).getResponseClass()));
            } catch (Exception unused) {
                aERBusinessResult.mResultCode = 1;
                aERBusinessResult.setData(new AkInvokeException(1004, "Could not process JSON", interfaceC0180a.getUrl()));
            }
        }
        aERBusinessResult.setRawData(strM62895k);
        aERBusinessResult.setOkResponse(response);
        aERBusinessResult.setResponseCode(response.m62863g());
        aERBusinessResult.setResponseHeaders(MapsKt.toMap(response.m62868n()));
        Log.e("AERNetworkClient", "invoking success callback");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: mi.a
            @Override // java.lang.Runnable
            public final void run() {
                C19179c.m61482g(request, aERBusinessResult);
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
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: mi.b
            @Override // java.lang.Runnable
            public final void run() {
                C19179c.m61481f(request, aERBusinessResult);
            }
        });
    }
}
