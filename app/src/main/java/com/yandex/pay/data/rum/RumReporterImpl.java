package com.yandex.pay.data.rum;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.yandex.pay.core.network.exceptions.NetworkException;
import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.InterfaceC18443m;
import o60.InterfaceC19581d;
import okhttp3.AbstractC19771z;
import okhttp3.C19687a0;
import okhttp3.C19767v;
import okhttp3.C19769x;
import okhttp3.C19770y;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19694f;
import q70.InterfaceC20393a;

/* loaded from: classes4.dex */
public final class RumReporterImpl implements InterfaceC19581d {

    /* renamed from: e */
    public static final C13733a f40968e = new C13733a(null);

    /* renamed from: a */
    public final InterfaceC20393a f40969a;

    /* renamed from: b */
    public final C19769x f40970b;

    /* renamed from: c */
    public final C13736a f40971c;

    /* renamed from: d */
    public volatile C13737b f40972d;

    /* renamed from: com.yandex.pay.data.rum.RumReporterImpl$a */
    public static final class C13733a {
        public /* synthetic */ C13733a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C13733a() {
        }
    }

    /* renamed from: com.yandex.pay.data.rum.RumReporterImpl$b */
    public static final class C13734b implements InterfaceC19694f {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC18443m f40973a;

        public C13734b(InterfaceC18443m interfaceC18443m) {
            this.f40973a = interfaceC18443m;
        }

        @Override // okhttp3.InterfaceC19694f
        /* renamed from: a */
        public void mo15947a(InterfaceC19693e call, IOException e11) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e11, "e");
            InterfaceC18443m interfaceC18443m = this.f40973a;
            Result.Companion companion = Result.INSTANCE;
            interfaceC18443m.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(new NetworkException.OkHttpCommonException("rum request", null, null, 4, null))));
        }

        @Override // okhttp3.InterfaceC19694f
        /* renamed from: b */
        public void mo15948b(InterfaceC19693e call, C19687a0 response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            this.f40973a.resumeWith(Result.m74317constructorimpl(response));
        }
    }

    /* renamed from: com.yandex.pay.data.rum.RumReporterImpl$c */
    public static final class C13735c implements Function1 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC19693e f40974a;

        public C13735c(InterfaceC19693e interfaceC19693e) {
            this.f40974a = interfaceC19693e;
        }

        /* renamed from: a */
        public final void m48843a(Throwable th2) {
            try {
                this.f40974a.cancel();
            } catch (Throwable unused) {
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m48843a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    public RumReporterImpl(InterfaceC20393a dispatchers) {
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        this.f40969a = dispatchers;
        this.f40970b = new C19769x.a().m63630d();
        this.f40971c = new C13736a();
        this.f40972d = C13737b.f40978h.m48859a();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // o60.InterfaceC19581d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo48841a(o60.AbstractC19579b r6, java.util.Map r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.yandex.pay.data.rum.RumReporterImpl$sendEvent$1
            if (r0 == 0) goto L13
            r0 = r8
            com.yandex.pay.data.rum.RumReporterImpl$sendEvent$1 r0 = (com.yandex.pay.data.rum.RumReporterImpl$sendEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.yandex.pay.data.rum.RumReporterImpl$sendEvent$1 r0 = new com.yandex.pay.data.rum.RumReporterImpl$sendEvent$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r8)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            q70.a r8 = r5.f40969a
            kotlinx.coroutines.i0 r8 = r8.mo65288a()
            com.yandex.pay.data.rum.RumReporterImpl$sendEvent$2 r2 = new com.yandex.pay.data.rum.RumReporterImpl$sendEvent$2
            r4 = 0
            r2.<init>(r7, r6, r5, r4)
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.AbstractC18380h.m58946g(r8, r2, r0)
            if (r8 != r1) goto L49
            return r1
        L49:
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r6 = r8.getValue()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.data.rum.RumReporterImpl.mo48841a(o60.b, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: f */
    public final Object m48842f(String str, Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        InterfaceC19693e interfaceC19693eMo62955a = this.f40970b.mo62955a(new C19770y.a().m63678l("https://pay.yandex.ru/cl/click").m63667a("Content-Type", "text/plain; charset=utf-8").m63667a("Connection", "keep-alive").m63674h(AbstractC19771z.Companion.m63684b(str, C19767v.f58299g.m63552a("text/plain; charset=utf-8"))).m63668b());
        FirebasePerfOkHttpClient.enqueue(interfaceC19693eMo62955a, new C13734b(c18451o));
        c18451o.mo59129l(new C13735c(interfaceC19693eMo62955a));
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }
}
