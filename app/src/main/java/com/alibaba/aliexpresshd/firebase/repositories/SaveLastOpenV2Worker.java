package com.alibaba.aliexpresshd.firebase.repositories;

import android.content.Context;
import android.util.Log;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import dk.C14060b;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p416mi.C19182f;
import p488p8.C20102g;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0002*+B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J:\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0017\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ:\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0017\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006,"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/firebase/repositories/SaveLastOpenV2Worker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "", "message", "", "throwable", "", "o", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Landroidx/work/l$a;", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceId", "", "time", "country", DictionaryKeys.V2_UMID, "firebaseId", "", "r", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "s", "q", "()V", "Lcom/aliexpress/aer/aernetwork/core/compatibility/ClientCompat;", "l", "()Lcom/aliexpress/aer/aernetwork/core/compatibility/ClientCompat;", "client", "Ldk/b;", "n", "()Ldk/b;", "preferenceManager", "Lcom/alibaba/aliexpresshd/firebase/repositories/c;", "m", "()Lcom/alibaba/aliexpresshd/firebase/repositories/c;", "firebaseTokenRepository", "SaveLastOpenWorkerException", "a", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class SaveLastOpenV2Worker extends CoroutineWorker {

    /* renamed from: e */
    public static final long f14198e = TimeUnit.HOURS.toMillis(3);

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/firebase/repositories/SaveLastOpenV2Worker$SaveLastOpenWorkerException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class SaveLastOpenWorkerException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SaveLastOpenWorkerException(@NotNull String message, @Nullable Throwable th2) {
            super(message, th2);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveLastOpenV2Worker(@NotNull Context appContext, @NotNull WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* renamed from: l */
    private final ClientCompat m17478l() {
        return AbstractC4595a.m19235a(C19182f.f55912a.m61489f());
    }

    /* renamed from: m */
    private final InterfaceC4165c m17479m() {
        return C20102g.m64460r();
    }

    /* renamed from: n */
    private final C14060b m17480n() {
        return C20102g.m64461s();
    }

    /* renamed from: o */
    private final void m17481o(String message, Throwable throwable) {
        Log.e("FBDataLastOpen", message, throwable);
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, new SaveLastOpenWorkerException(message, throwable), null, 2, null);
    }

    /* renamed from: p */
    public static /* synthetic */ void m17482p(SaveLastOpenV2Worker saveLastOpenV2Worker, String str, Throwable th2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            th2 = null;
        }
        saveLastOpenV2Worker.m17481o(str, th2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f0, code lost:
    
        if (r11 == r0) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // androidx.work.CoroutineWorker
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo13708d(kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenV2Worker.mo13708d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: q */
    public final void m17483q() {
        m17480n().m49728j("last_submit_time_key", System.currentTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m17484r(java.lang.String r13, long r14, java.lang.String r16, java.lang.String r17, java.lang.String r18, kotlin.coroutines.Continuation r19) {
        /*
            r12 = this;
            r0 = r19
            boolean r1 = r0 instanceof com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenV2Worker$sendWithNewNetworkLayer$1
            if (r1 == 0) goto L15
            r1 = r0
            com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenV2Worker$sendWithNewNetworkLayer$1 r1 = (com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenV2Worker$sendWithNewNetworkLayer$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenV2Worker$sendWithNewNetworkLayer$1 r1 = new com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenV2Worker$sendWithNewNetworkLayer$1
            r1.<init>(r12, r0)
        L1a:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L33
            if (r3 != r4) goto L2b
            kotlin.ResultKt.throwOnFailure(r0)
            goto L55
        L2b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L33:
            kotlin.ResultKt.throwOnFailure(r0)
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r0 = r12.m17478l()
            com.alibaba.aliexpresshd.firebase.request.NewSaveLastOpenRequest r3 = new com.alibaba.aliexpresshd.firebase.request.NewSaveLastOpenRequest
            com.alibaba.aliexpresshd.firebase.request.NewSaveLastOpenRequest$RequestBody r5 = new com.alibaba.aliexpresshd.firebase.request.NewSaveLastOpenRequest$RequestBody
            r6 = r13
            r7 = r14
            r9 = r16
            r10 = r17
            r11 = r18
            r5.<init>(r6, r7, r9, r10, r11)
            r3.<init>(r5)
            r1.label = r4
            java.lang.Object r0 = r0.m19228g(r3, r1)
            if (r0 != r2) goto L55
            return r2
        L55:
            com.aliexpress.aer.core.network.pojo.Response r0 = (com.aliexpress.aer.core.network.pojo.Response) r0
            com.aliexpress.aer.core.network.pojo.Result r13 = r0.getResult()
            boolean r13 = r13 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r13)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenV2Worker.m17484r(java.lang.String, long, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m17485s(java.lang.String r13, long r14, java.lang.String r16, java.lang.String r17, java.lang.String r18, kotlin.coroutines.Continuation r19) {
        /*
            r12 = this;
            r0 = r19
            boolean r1 = r0 instanceof com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenV2Worker$sendWithOldNetworkLayer$1
            if (r1 == 0) goto L15
            r1 = r0
            com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenV2Worker$sendWithOldNetworkLayer$1 r1 = (com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenV2Worker$sendWithOldNetworkLayer$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenV2Worker$sendWithOldNetworkLayer$1 r1 = new com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenV2Worker$sendWithOldNetworkLayer$1
            r1.<init>(r12, r0)
        L1a:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L33
            if (r3 != r4) goto L2b
            kotlin.ResultKt.throwOnFailure(r0)
            goto L55
        L2b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L33:
            kotlin.ResultKt.throwOnFailure(r0)
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r0 = r12.m17478l()
            com.alibaba.aliexpresshd.firebase.request.SaveLastOpenRequest r3 = new com.alibaba.aliexpresshd.firebase.request.SaveLastOpenRequest
            com.alibaba.aliexpresshd.firebase.request.SaveLastOpenRequest$RequestBody r5 = new com.alibaba.aliexpresshd.firebase.request.SaveLastOpenRequest$RequestBody
            r6 = r13
            r7 = r14
            r9 = r16
            r10 = r17
            r11 = r18
            r5.<init>(r6, r7, r9, r10, r11)
            r3.<init>(r5)
            r1.label = r4
            java.lang.Object r0 = r0.m19231j(r3, r1)
            if (r0 != r2) goto L55
            return r2
        L55:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r0 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r0
            boolean r13 = r0.isSuccessful()
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r13)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenV2Worker.m17485s(java.lang.String, long, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
