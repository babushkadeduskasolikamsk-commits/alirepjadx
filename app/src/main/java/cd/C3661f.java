package cd;

import ad.InterfaceC0180a;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult;
import com.aliexpress.aer.aernetwork.businessresult.AERErrorResult;
import com.aliexpress.aer.aernetwork.core.InterfaceC4604e;
import com.aliexpress.common.p085io.net.akita.exception.AkInvokeException;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import gd.InterfaceC14814c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;

/* renamed from: cd.f */
/* loaded from: classes.dex */
public final class C3661f implements InterfaceC14814c {

    /* renamed from: a */
    public static final a f12517a = new a(null);

    /* renamed from: cd.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: h */
    public static final void m15861h(InterfaceC4604e interfaceC4604e, AERBusinessResult aERBusinessResult) {
        InterfaceC14221a callback = ((InterfaceC0180a) interfaceC4604e).getCallback();
        if (callback != null) {
            callback.mo17466a(aERBusinessResult);
        }
    }

    /* renamed from: i */
    public static final void m15862i(InterfaceC4604e interfaceC4604e, AERBusinessResult aERBusinessResult) {
        InterfaceC14221a callback = ((InterfaceC0180a) interfaceC4604e).getCallback();
        if (callback != null) {
            callback.mo17466a(aERBusinessResult);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    @Override // gd.InterfaceC14814c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo15856a(final com.aliexpress.aer.aernetwork.core.InterfaceC4604e r9, okhttp3.C19687a0 r10) {
        /*
            r8 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            boolean r0 = r9 instanceof ad.InterfaceC0180a
            if (r0 == 0) goto L8c
            r0 = r9
            ad.a r0 = (ad.InterfaceC0180a) r0
            int r1 = r0.getBusinessId()
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r3 = new com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult
            r3.<init>(r1)
            r1 = 0
            okhttp3.b0 r2 = r10.m62859a()     // Catch: java.lang.Exception -> L26
            if (r2 == 0) goto L28
            java.lang.String r2 = r2.m62895k()     // Catch: java.lang.Exception -> L26
            goto L29
        L26:
            r2 = r1
            goto L36
        L28:
            r2 = r1
        L29:
            r4 = r9
            ad.a r4 = (ad.InterfaceC0180a) r4     // Catch: java.lang.Exception -> L36
            java.lang.Class r4 = r4.getResponseClass()     // Catch: java.lang.Exception -> L36
            java.lang.Object r1 = r8.m15865g(r2, r4)     // Catch: java.lang.Exception -> L36
        L34:
            r7 = r2
            goto L3e
        L36:
            java.lang.String r4 = r0.getUrl()
            r8.m15864f(r3, r4)
            goto L34
        L3e:
            if (r1 == 0) goto L62
            int r2 = r10.m62863g()
            r4 = 400(0x190, float:5.6E-43)
            if (r2 < r4) goto L5c
            r1 = 1
            r3.mResultCode = r1
            int r4 = r10.m62863g()
            java.lang.String r5 = r10.m62869s()
            java.lang.String r6 = r0.getUrl()
            r2 = r8
            r2.m15863e(r3, r4, r5, r6, r7)
            goto L62
        L5c:
            r0 = 0
            r3.mResultCode = r0
            r3.setData(r1)
        L62:
            r3.setRawData(r7)
            r3.setOkResponse(r10)
            int r0 = r10.m62863g()
            r3.setResponseCode(r0)
            okhttp3.s r10 = r10.m62868n()
            java.util.Map r10 = kotlin.collections.MapsKt.toMap(r10)
            r3.setResponseHeaders(r10)
            android.os.Handler r10 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r10.<init>(r0)
            cd.d r0 = new cd.d
            r0.<init>()
            r10.post(r0)
            return
        L8c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Only BusinessResultRequest is allowed with this result processor"
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: cd.C3661f.mo15856a(com.aliexpress.aer.aernetwork.core.e, okhttp3.a0):void");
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
        Log.e("CustomResultProcessor", "invoking fail callback for " + interfaceC0180a.getUrl(), throwable);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: cd.e
            @Override // java.lang.Runnable
            public final void run() {
                C3661f.m15861h(request, aERBusinessResult);
            }
        });
    }

    /* renamed from: e */
    public final void m15863e(AERBusinessResult aERBusinessResult, int i11, String str, String str2, String str3) {
        aERBusinessResult.setData(new AERErrorResult(String.valueOf(i11), str, str2, str3));
    }

    /* renamed from: f */
    public final void m15864f(AERBusinessResult aERBusinessResult, String str) {
        aERBusinessResult.mResultCode = 1;
        aERBusinessResult.setData(new AkInvokeException(1004, "Could not process JSON", str));
    }

    /* renamed from: g */
    public final Object m15865g(String str, Class cls) {
        if (Intrinsics.areEqual(cls, String.class)) {
            return str;
        }
        return new Gson().m44586o(str, TypeToken.m44860a(cls).m44864e());
    }
}
