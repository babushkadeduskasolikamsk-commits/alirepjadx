package com.alibaba.aliexpresshd.firebase.repositories;

import android.content.Context;
import android.util.Log;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.alibaba.aliexpresshd.firebase.dto.FirebaseMobileData;
import com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.taobao.accs.common.Constants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import dk.C14060b;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.InterfaceC18443m;
import okhttp3.C19687a0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p185ed.InterfaceC14221a;
import p416mi.C19182f;
import p488p8.C20102g;
import p511q8.C20400b;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u000389:B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\r*\u00060\u0013j\u0002`\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010&\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\r2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u0006;"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/firebase/repositories/MobileStateV2Worker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/l$a;", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/alibaba/aliexpresshd/firebase/dto/FirebaseMobileData;", "data", "", Constants.KEY_SID, "Lcom/alibaba/aliexpresshd/firebase/repositories/MobileStateV2Worker$b;", "x", "(Lcom/alibaba/aliexpresshd/firebase/dto/FirebaseMobileData;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y", "Lokhttp3/a0;", "Lcom/aliexpress/aer/core/network/network/OkResponse;", "z", "(Lokhttp3/a0;)Ljava/lang/String;", "", "w", "(Lcom/alibaba/aliexpresshd/firebase/dto/FirebaseMobileData;)V", "message", MtopJSBridge.MtopJSParam.f38572V, "(Ljava/lang/String;)V", "u", "()V", "q", "()Lcom/alibaba/aliexpresshd/firebase/dto/FirebaseMobileData;", "", "r", "()J", "", "throwable", "s", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Lcom/alibaba/aliexpresshd/firebase/repositories/c;", "o", "()Lcom/alibaba/aliexpresshd/firebase/repositories/c;", "firebaseTokenRepository", "Lcom/alibaba/aliexpresshd/firebase/repositories/a;", "n", "()Lcom/alibaba/aliexpresshd/firebase/repositories/a;", "firebaseMobileDataRepository", "Lcom/aliexpress/aer/aernetwork/core/compatibility/ClientCompat;", "m", "()Lcom/aliexpress/aer/aernetwork/core/compatibility/ClientCompat;", "client", "Ldk/b;", "p", "()Ldk/b;", "preferenceManager", "MobileStateWorkerException", "b", "a", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nMobileStateV2Worker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileStateV2Worker.kt\ncom/alibaba/aliexpresshd/firebase/repositories/MobileStateV2Worker\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,195:1\n426#2,11:196\n*S KotlinDebug\n*F\n+ 1 MobileStateV2Worker.kt\ncom/alibaba/aliexpresshd/firebase/repositories/MobileStateV2Worker\n*L\n116#1:196,11\n*E\n"})
/* loaded from: classes.dex */
public final class MobileStateV2Worker extends CoroutineWorker {

    /* renamed from: e */
    public static final long f14187e = TimeUnit.HOURS.toMillis(3);

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/firebase/repositories/MobileStateV2Worker$MobileStateWorkerException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class MobileStateWorkerException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MobileStateWorkerException(@NotNull String message, @Nullable Throwable th2) {
            super(message, th2);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* renamed from: com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker$b */
    public interface InterfaceC4153b {

        /* renamed from: com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker$b$a */
        /* loaded from: classes4.dex */
        public static final class a implements InterfaceC4153b {

            /* renamed from: a */
            public final String f14188a;

            public a(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.f14188a = message;
            }

            /* renamed from: a */
            public final String m17465a() {
                return this.f14188a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f14188a, ((a) obj).f14188a);
            }

            public int hashCode() {
                return this.f14188a.hashCode();
            }

            public String toString() {
                return "Failure(message=" + this.f14188a + ")";
            }
        }

        /* renamed from: com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker$b$b */
        public static final class b implements InterfaceC4153b {

            /* renamed from: a */
            public static final b f14189a = new b();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 2145761720;
            }

            public String toString() {
                return "Success";
            }
        }
    }

    /* renamed from: com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker$c */
    /* loaded from: classes4.dex */
    public static final class C4154c implements InterfaceC14221a {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC18443m f14191b;

        public C4154c(InterfaceC18443m interfaceC18443m) {
            this.f14191b = interfaceC18443m;
        }

        @Override // p185ed.InterfaceC14221a
        /* renamed from: a */
        public void mo17466a(AERBusinessResult result) {
            Object aVar;
            Intrinsics.checkNotNullParameter(result, "result");
            int i11 = result.mResultCode;
            if (i11 == 0) {
                aVar = InterfaceC4153b.b.f14189a;
            } else if (i11 != 2) {
                Object data = result.getData();
                Exception exc = data instanceof Exception ? (Exception) data : null;
                String message = exc != null ? exc.getMessage() : null;
                C19687a0 okResponse = result.getOkResponse();
                aVar = new InterfaceC4153b.a(message + " / " + (okResponse != null ? MobileStateV2Worker.this.m17464z(okResponse) : null));
            } else {
                aVar = new InterfaceC4153b.a("Cancelled");
            }
            this.f14191b.mo59132p(aVar, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileStateV2Worker(@NotNull Context appContext, @NotNull WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* renamed from: t */
    public static /* synthetic */ void m17451t(MobileStateV2Worker mobileStateV2Worker, String str, Throwable th2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            th2 = null;
        }
        mobileStateV2Worker.m17458s(str, th2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo13708d(kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker.mo13708d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: m */
    public final ClientCompat m17452m() {
        return AbstractC4595a.m19235a(C19182f.f55912a.m61489f());
    }

    /* renamed from: n */
    public final InterfaceC4163a m17453n() {
        return C20102g.m64459q();
    }

    /* renamed from: o */
    public final InterfaceC4165c m17454o() {
        return C20102g.m64460r();
    }

    /* renamed from: p */
    public final C14060b m17455p() {
        return C20102g.m64461s();
    }

    /* renamed from: q */
    public final FirebaseMobileData m17456q() {
        return (FirebaseMobileData) m17455p().m49722d("successfully_submitted_data", FirebaseMobileData.class);
    }

    /* renamed from: r */
    public final long m17457r() {
        return m17455p().m49723e("successfully_submitted_time", 0L);
    }

    /* renamed from: s */
    public final void m17458s(String message, Throwable throwable) {
        Log.e("FBDataMobileState", message, throwable);
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, new MobileStateWorkerException(message, throwable), null, 2, null);
    }

    /* renamed from: u */
    public final void m17459u() {
        String strM49724f = m17455p().m49724f("submit_failure_message", "Missing failure message");
        m17455p().m49730l("submit_failure_message");
        m17451t(this, "Max retry count exceeded. Last failure: " + strM49724f, null, 2, null);
    }

    /* renamed from: v */
    public final void m17460v(String message) {
        m17455p().m49729k("submit_failure_message", message);
    }

    /* renamed from: w */
    public final void m17461w(FirebaseMobileData data) {
        m17455p().m49727i("successfully_submitted_data", data);
        m17455p().m49728j("successfully_submitted_time", System.currentTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m17462x(com.alibaba.aliexpresshd.firebase.dto.FirebaseMobileData r5, java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker$sendWithNewNetworkLayer$1
            if (r0 == 0) goto L13
            r0 = r7
            com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker$sendWithNewNetworkLayer$1 r0 = (com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker$sendWithNewNetworkLayer$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker$sendWithNewNetworkLayer$1 r0 = new com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker$sendWithNewNetworkLayer$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L46
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r7 = r4.m17452m()
            q8.a r2 = new q8.a
            r2.<init>(r5, r6)
            r0.label = r3
            java.lang.Object r7 = r7.m19228g(r2, r0)
            if (r7 != r1) goto L46
            return r1
        L46:
            com.aliexpress.aer.core.network.pojo.Response r7 = (com.aliexpress.aer.core.network.pojo.Response) r7
            com.aliexpress.aer.core.network.pojo.Result r5 = r7.getResult()
            boolean r6 = r5 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r6 == 0) goto L53
            com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker$b$b r5 = com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker.InterfaceC4153b.b.f14189a
            return r5
        L53:
            boolean r6 = r5 instanceof com.aliexpress.aer.core.network.pojo.Result.Other.Cancelled
            if (r6 == 0) goto L5f
            com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker$b$a r5 = new com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker$b$a
            java.lang.String r6 = "Cancelled"
            r5.<init>(r6)
            return r5
        L5f:
            boolean r6 = r5 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto L77
            com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker$b$a r6 = new com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker$b$a
            com.aliexpress.aer.core.network.pojo.Result$Error$SomethingWentWrong r5 = (com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong) r5
            java.lang.Throwable r5 = r5.getReason()
            java.lang.String r5 = r5.getMessage()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r6.<init>(r5)
            return r6
        L77:
            com.aliexpress.aer.core.network.pojo.Raw r5 = r7.getRaw()
            okhttp3.a0 r5 = r5.getOkResponse()
            if (r5 == 0) goto L87
            java.lang.String r5 = r4.m17464z(r5)
            if (r5 != 0) goto L89
        L87:
            java.lang.String r5 = "Unknown problem"
        L89:
            com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker$b$a r6 = new com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker$b$a
            r6.<init>(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpresshd.firebase.repositories.MobileStateV2Worker.m17462x(com.alibaba.aliexpresshd.firebase.dto.FirebaseMobileData, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: y */
    public final Object m17463y(FirebaseMobileData firebaseMobileData, String str, Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        m17452m().m19229h(new C20400b(firebaseMobileData, str, new C4154c(c18451o)));
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }

    /* renamed from: z */
    public final String m17464z(C19687a0 c19687a0) {
        String strJoinToString$default = CollectionsKt.joinToString$default(c19687a0.m62867m("X-Aer-Trace-Id"), null, null, null, 0, null, null, 63, null);
        return "Response code: " + c19687a0.m62863g() + "; X-Aer-Trace-Id: " + strJoinToString$default;
    }
}
