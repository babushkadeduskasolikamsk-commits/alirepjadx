package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult;
import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.login.data.models.UserAuthInfoResponse;
import com.aliexpress.aer.login.data.repositories.InterfaceC5698o0;
import com.aliexpress.common.p085io.net.akita.exception.AkException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.InterfaceC18443m;
import p185ed.InterfaceC14221a;
import p247gk.C14905n0;

/* renamed from: com.aliexpress.aer.login.data.repositories.p0 */
/* loaded from: classes4.dex */
public final class C5700p0 implements InterfaceC5698o0 {

    /* renamed from: com.aliexpress.aer.login.data.repositories.p0$a */
    public static final class a implements InterfaceC14221a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC18443m f19489a;

        public a(InterfaceC18443m interfaceC18443m) {
            this.f19489a = interfaceC18443m;
        }

        @Override // p185ed.InterfaceC14221a
        /* renamed from: a */
        public void mo17466a(AERBusinessResult result) {
            Object cVar;
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.isSuccessful() && result.getData() != null && (result.getData() instanceof UserAuthInfoResponse)) {
                Object data = result.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.aliexpress.aer.login.data.models.UserAuthInfoResponse");
                InterfaceC18443m interfaceC18443m = this.f19489a;
                Result.Companion companion = Result.INSTANCE;
                interfaceC18443m.resumeWith(Result.m74317constructorimpl(new InterfaceC5698o0.a.d((UserAuthInfoResponse) data)));
                return;
            }
            if (result.getData() == null || !(result.getData() instanceof AkException)) {
                InterfaceC18443m interfaceC18443m2 = this.f19489a;
                Result.Companion companion2 = Result.INSTANCE;
                interfaceC18443m2.resumeWith(Result.m74317constructorimpl(InterfaceC5698o0.a.b.f19484a));
                return;
            }
            int responseCode = result.getResponseCode();
            if (400 > responseCode || responseCode >= 500) {
                int responseCode2 = result.getResponseCode();
                Object data2 = result.getData();
                Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type com.aliexpress.common.io.net.akita.exception.AkException");
                cVar = new InterfaceC5698o0.a.c(responseCode2, ((AkException) data2).getMessage());
            } else {
                int responseCode3 = result.getResponseCode();
                Object data3 = result.getData();
                Intrinsics.checkNotNull(data3, "null cannot be cast to non-null type com.aliexpress.common.io.net.akita.exception.AkException");
                cVar = new InterfaceC5698o0.a.C23600a(responseCode3, ((AkException) data3).getMessage());
            }
            this.f19489a.resumeWith(Result.m74317constructorimpl(cVar));
        }
    }

    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5698o0
    /* renamed from: a */
    public Object mo22983a(Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        Unit unit = null;
        AERNetworkClient.m19198p(C4603d.f16735t.m19291n(), new C14905n0(unit, new a(c18451o), 1, 0 == true ? 1 : 0), false, 2, null);
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }
}
