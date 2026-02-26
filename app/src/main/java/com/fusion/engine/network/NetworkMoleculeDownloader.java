package com.fusion.engine.network;

import android.content.Context;
import com.fusion.FailGetMoleculeException;
import com.fusion.FailReadBodyException;
import com.fusion.NoBodyException;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.File;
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
import okhttp3.AbstractC19689b0;
import okhttp3.C19687a0;
import okhttp3.C19690c;
import okhttp3.C19769x;
import okhttp3.C19770y;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19694f;
import org.jetbrains.annotations.Nullable;
import p171dy.C14095a;

/* loaded from: classes.dex */
public final class NetworkMoleculeDownloader implements InterfaceC8648a {

    /* renamed from: c */
    public static final C8646a f26808c = new C8646a(null);

    /* renamed from: a */
    public final C14095a f26809a;

    /* renamed from: b */
    public final C19769x f26810b;

    /* renamed from: com.fusion.engine.network.NetworkMoleculeDownloader$a */
    public static final class C8646a {
        public /* synthetic */ C8646a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C8646a() {
        }
    }

    /* renamed from: com.fusion.engine.network.NetworkMoleculeDownloader$b */
    public static final class C8647b implements InterfaceC19694f {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC18443m f26811a;

        public C8647b(InterfaceC18443m interfaceC18443m) {
            this.f26811a = interfaceC18443m;
        }

        @Override // okhttp3.InterfaceC19694f
        /* renamed from: a */
        public void mo15947a(InterfaceC19693e call, IOException e11) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e11, "e");
            InterfaceC18443m interfaceC18443m = this.f26811a;
            Result.Companion companion = Result.INSTANCE;
            interfaceC18443m.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(new FailGetMoleculeException(null, e11, 1, null))));
        }

        @Override // okhttp3.InterfaceC19694f
        /* renamed from: b */
        public void mo15948b(InterfaceC19693e call, C19687a0 response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            if (!response.m62851B0()) {
                InterfaceC18443m interfaceC18443m = this.f26811a;
                Result.Companion companion = Result.INSTANCE;
                interfaceC18443m.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(new NoBodyException(null, null, 3, null))));
                return;
            }
            try {
                AbstractC19689b0 abstractC19689b0M62859a = response.m62859a();
                byte[] bArrM62892b = abstractC19689b0M62859a != null ? abstractC19689b0M62859a.m62892b() : null;
                if (bArrM62892b != null) {
                    this.f26811a.resumeWith(Result.m74317constructorimpl(bArrM62892b));
                    return;
                }
                InterfaceC18443m interfaceC18443m2 = this.f26811a;
                Result.Companion companion2 = Result.INSTANCE;
                interfaceC18443m2.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(new NoBodyException(null, null, 3, null))));
            } catch (Exception e11) {
                InterfaceC18443m interfaceC18443m3 = this.f26811a;
                Result.Companion companion3 = Result.INSTANCE;
                interfaceC18443m3.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(new FailReadBodyException(null, e11, 1, null))));
            }
        }
    }

    public NetworkMoleculeDownloader(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f26809a = new C14095a();
        this.f26810b = new C19769x.a().m63631e(new C19690c(new File(context.getCacheDir(), "fusion_http_cache"), 52428800L)).m63630d();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0073 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.fusion.engine.network.InterfaceC8648a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo32755a(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.fusion.engine.network.NetworkMoleculeDownloader$download$1
            if (r0 == 0) goto L13
            r0 = r8
            com.fusion.engine.network.NetworkMoleculeDownloader$download$1 r0 = (com.fusion.engine.network.NetworkMoleculeDownloader$download$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.fusion.engine.network.NetworkMoleculeDownloader$download$1 r0 = new com.fusion.engine.network.NetworkMoleculeDownloader$download$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L43
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r8)
            return r8
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r2 = r0.L$0
            com.fusion.engine.network.NetworkMoleculeDownloader r2 = (com.fusion.engine.network.NetworkMoleculeDownloader) r2
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L41
            goto L5c
        L41:
            goto L67
        L43:
            kotlin.ResultKt.throwOnFailure(r8)
            dy.a r8 = r6.f26809a     // Catch: java.lang.Exception -> L5f
            java.lang.String r8 = r8.m49796a(r7)     // Catch: java.lang.Exception -> L5f
            if (r8 == 0) goto L62
            r0.L$0 = r6     // Catch: java.lang.Exception -> L5f
            r0.L$1 = r7     // Catch: java.lang.Exception -> L5f
            r0.label = r4     // Catch: java.lang.Exception -> L5f
            java.lang.Object r8 = r6.m32756d(r8, r0)     // Catch: java.lang.Exception -> L5f
            if (r8 != r1) goto L5b
            goto L73
        L5b:
            r2 = r6
        L5c:
            byte[] r8 = (byte[]) r8     // Catch: java.lang.Exception -> L41
            goto L64
        L5f:
            r2 = r6
            goto L67
        L62:
            r2 = r6
            r8 = r5
        L64:
            if (r8 == 0) goto L67
            return r8
        L67:
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r7 = r2.m32756d(r7, r0)
            if (r7 != r1) goto L74
        L73:
            return r1
        L74:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fusion.engine.network.NetworkMoleculeDownloader.mo32755a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: d */
    public final Object m32756d(String str, Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        final InterfaceC19693e interfaceC19693eMo62955a = this.f26810b.mo62955a(m32757e(str));
        FirebasePerfOkHttpClient.enqueue(interfaceC19693eMo62955a, new C8647b(c18451o));
        c18451o.mo59129l(new Function1<Throwable, Unit>() { // from class: com.fusion.engine.network.NetworkMoleculeDownloader$loadMolecule$2$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Throwable th2) {
                interfaceC19693eMo62955a.cancel();
            }
        });
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }

    /* renamed from: e */
    public final C19770y m32757e(String str) {
        return new C19770y.a().m63678l(str).m63668b();
    }
}
