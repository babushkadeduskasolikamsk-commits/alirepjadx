package cd;

import ad.InterfaceC0180a;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult;
import com.aliexpress.aer.aernetwork.businessresult.data.MixerResponseBody;
import com.aliexpress.aer.aernetwork.core.InterfaceC4604e;
import com.aliexpress.aer.core.network.shared.util.NetworkRequestError;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.p085io.net.akita.exception.AkException;
import com.aliexpress.common.p085io.net.akita.exception.AkInvokeException;
import gd.InterfaceC14814c;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;

/* renamed from: cd.i */
/* loaded from: classes.dex */
public final class C3664i implements InterfaceC14814c {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final void m15868f(InterfaceC4604e interfaceC4604e, AERBusinessResult aERBusinessResult) {
        InterfaceC14221a callback = ((InterfaceC0180a) interfaceC4604e).getCallback();
        if (callback != null) {
            callback.mo17466a(aERBusinessResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final void m15869g(InterfaceC4604e interfaceC4604e, AERBusinessResult aERBusinessResult) {
        InterfaceC14221a callback = ((InterfaceC0180a) interfaceC4604e).getCallback();
        if (callback != null) {
            callback.mo17466a(aERBusinessResult);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ac  */
    @Override // gd.InterfaceC14814c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo15856a(final com.aliexpress.aer.aernetwork.core.InterfaceC4604e r12, okhttp3.C19687a0 r13) {
        /*
            r11 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            boolean r0 = r12 instanceof ad.InterfaceC0180a
            if (r0 == 0) goto Led
            r0 = r12
            ad.a r0 = (ad.InterfaceC0180a) r0
            int r1 = r0.getBusinessId()
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r2 = new com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult
            r2.<init>(r1)
            qh.d r1 = p519qh.C20481d.f60224a
            int r3 = r13.m62863g()
            boolean r1 = r1.m65483a(r3)
            r3 = 1
            r4 = 0
            r5 = 0
            if (r1 == 0) goto L3a
            r2.mResultCode = r4
            okhttp3.s r1 = r13.m62868n()
            java.lang.String r6 = "Location"
            java.lang.String r1 = r1.m63262b(r6)
            r2.setData(r1)
            r1 = r5
            goto L92
        L3a:
            okhttp3.b0 r1 = r13.m62859a()     // Catch: java.lang.Exception -> L45
            if (r1 == 0) goto L48
            java.lang.String r1 = r1.m62895k()     // Catch: java.lang.Exception -> L45
            goto L49
        L45:
            r1 = move-exception
            r6 = r5
            goto L65
        L48:
            r1 = r5
        L49:
            if (r1 == 0) goto L56
            java.io.StringReader r6 = new java.io.StringReader     // Catch: java.lang.Exception -> L51
            r6.<init>(r1)     // Catch: java.lang.Exception -> L51
            goto L57
        L51:
            r6 = move-exception
            r10 = r6
            r6 = r1
            r1 = r10
            goto L65
        L56:
            r6 = r5
        L57:
            fd.a r7 = p216fd.C14468a.f42813a     // Catch: java.lang.Exception -> L51
            r8 = r12
            ad.a r8 = (ad.InterfaceC0180a) r8     // Catch: java.lang.Exception -> L51
            java.lang.Class r8 = r8.getResponseClass()     // Catch: java.lang.Exception -> L51
            com.aliexpress.aer.aernetwork.businessresult.data.MixerResponseBody r5 = r7.m50935c(r6, r8)     // Catch: java.lang.Exception -> L51
            goto L92
        L65:
            com.aliexpress.aer.aernetwork.core.Method r7 = r0.getMethod()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Failed to parse JSON for result of "
            r8.append(r9)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.String r8 = "MixerProcessor"
            android.util.Log.e(r8, r7, r1)
            r2.mResultCode = r3
            com.aliexpress.common.io.net.akita.exception.AkInvokeException r1 = new com.aliexpress.common.io.net.akita.exception.AkInvokeException
            java.lang.String r7 = "Could not process JSON"
            java.lang.String r8 = r0.getUrl()
            r9 = 1004(0x3ec, float:1.407E-42)
            r1.<init>(r9, r7, r8)
            r2.setData(r1)
            r1 = r6
        L92:
            r2.setRawData(r1)
            r2.setOkResponse(r13)
            int r1 = r13.m62863g()
            r2.setResponseCode(r1)
            okhttp3.s r1 = r13.m62868n()
            java.util.Map r1 = kotlin.collections.MapsKt.toMap(r1)
            r2.setResponseHeaders(r1)
            if (r5 == 0) goto Ldb
            int r1 = r13.m62863g()
            r6 = 400(0x190, float:5.6E-43)
            if (r1 < r6) goto Ld2
            r2.mResultCode = r3
            com.aliexpress.aer.aernetwork.businessresult.data.MixerResponseBody$Error r1 = r5.getError()
            java.lang.String r0 = r0.getUrl()
            int r13 = r13.m62863g()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.util.Map r3 = r2.getResponseHeaders()
            com.aliexpress.common.io.net.akita.exception.AkException r13 = r11.m15870e(r1, r0, r13, r3)
            r2.setData(r13)
            goto Ldb
        Ld2:
            r2.mResultCode = r4
            java.lang.Object r13 = r5.getData()
            r2.setData(r13)
        Ldb:
            android.os.Handler r13 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r13.<init>(r0)
            cd.g r0 = new cd.g
            r0.<init>()
            r13.post(r0)
            return
        Led:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "Only BusinessResultRequest is allowed with this result processor"
            r12.<init>(r13)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: cd.C3664i.mo15856a(com.aliexpress.aer.aernetwork.core.e, okhttp3.a0):void");
    }

    @Override // gd.InterfaceC14814c
    /* renamed from: b */
    public void mo15857b(final InterfaceC4604e request, Throwable throwable) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (!(request instanceof InterfaceC0180a)) {
            throw new IllegalStateException("Only BusinessResultRequest is allowed with this result processor");
        }
        InterfaceC0180a interfaceC0180a = (InterfaceC0180a) request;
        final AERBusinessResult aERBusinessResult = new AERBusinessResult(interfaceC0180a.getBusinessId());
        aERBusinessResult.mResultCode = 1;
        aERBusinessResult.setData(new AkInvokeException(65530, "Internet connection problems", interfaceC0180a.getUrl()));
        aERBusinessResult.setResponseCode(65530);
        Log.e("MixerProcessor", "invoking fail callback for " + interfaceC0180a.getUrl());
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: cd.h
            @Override // java.lang.Runnable
            public final void run() {
                C3664i.m15868f(request, aERBusinessResult);
            }
        });
    }

    /* renamed from: e */
    public final AkException m15870e(MixerResponseBody.Error error, String str, Integer num, Map map) {
        return new AeResultException(error != null ? error.getCode() : null, error != null ? error.getMessage() : null, num != null ? num.toString() : null, map != null ? (String) map.get(NetworkRequestError.TRACE_ID_HEADER) : null, str);
    }
}
