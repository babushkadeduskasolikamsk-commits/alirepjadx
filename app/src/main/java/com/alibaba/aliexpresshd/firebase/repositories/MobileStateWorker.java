package com.alibaba.aliexpresshd.firebase.repositories;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.alibaba.aliexpresshd.firebase.dto.FirebaseMobileData;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import dk.C14060b;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p416mi.C19182f;
import p488p8.C20102g;

@Metadata(m57990d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001%B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006&"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/firebase/repositories/MobileStateWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lcom/alibaba/aliexpresshd/firebase/dto/FirebaseMobileData;", "data", "", "r", "(Lcom/alibaba/aliexpresshd/firebase/dto/FirebaseMobileData;)V", "p", "()Lcom/alibaba/aliexpresshd/firebase/dto/FirebaseMobileData;", "", "q", "()J", "Landroidx/work/l$a;", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/alibaba/aliexpresshd/firebase/repositories/c;", "n", "()Lcom/alibaba/aliexpresshd/firebase/repositories/c;", "firebaseTokenRepository", "Lcom/alibaba/aliexpresshd/firebase/repositories/a;", "m", "()Lcom/alibaba/aliexpresshd/firebase/repositories/a;", "firebaseMobileDataRepository", "Lcom/aliexpress/aer/aernetwork/core/compatibility/ClientCompat;", "l", "()Lcom/aliexpress/aer/aernetwork/core/compatibility/ClientCompat;", "client", "Ldk/b;", "o", "()Ldk/b;", "preferenceManager", "a", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class MobileStateWorker extends CoroutineWorker {

    /* renamed from: e */
    public static final long f14193e = TimeUnit.DAYS.toMillis(1);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileStateWorker(@NotNull Context appContext, @NotNull WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public final ClientCompat m17469l() {
        return AbstractC4595a.m19235a(C19182f.f55912a.m61489f());
    }

    /* renamed from: m */
    private final InterfaceC4163a m17470m() {
        return C20102g.m64459q();
    }

    /* renamed from: n */
    private final InterfaceC4165c m17471n() {
        return C20102g.m64460r();
    }

    /* renamed from: o */
    private final C14060b m17472o() {
        return C20102g.m64461s();
    }

    /* renamed from: p */
    private final FirebaseMobileData m17473p() {
        return (FirebaseMobileData) m17472o().m49722d("successfully_submitted_data", FirebaseMobileData.class);
    }

    /* renamed from: q */
    private final long m17474q() {
        return m17472o().m49723e("successfully_submitted_time", 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public final void m17475r(FirebaseMobileData data) {
        m17472o().m49727i("successfully_submitted_data", data);
        m17472o().m49728j("successfully_submitted_time", System.currentTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo13708d(kotlin.coroutines.Continuation r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.alibaba.aliexpresshd.firebase.repositories.MobileStateWorker$doWork$1
            if (r0 == 0) goto L13
            r0 = r10
            com.alibaba.aliexpresshd.firebase.repositories.MobileStateWorker$doWork$1 r0 = (com.alibaba.aliexpresshd.firebase.repositories.MobileStateWorker$doWork$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.alibaba.aliexpresshd.firebase.repositories.MobileStateWorker$doWork$1 r0 = new com.alibaba.aliexpresshd.firebase.repositories.MobileStateWorker$doWork$1
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L29
            return r10
        L29:
            r10 = move-exception
            goto Lb1
        L2c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L34:
            kotlin.ResultKt.throwOnFailure(r10)
            int r10 = r9.getRunAttemptCount()
            r2 = 3
            java.lang.String r4 = "failure(...)"
            if (r10 < r2) goto L48
            androidx.work.l$a r10 = androidx.work.AbstractC2994l.a.m14041a()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r4)
            return r10
        L48:
            com.alibaba.aliexpresshd.firebase.repositories.c r10 = r9.m17471n()     // Catch: java.lang.Exception -> L29
            java.lang.String r10 = r10.mo17532a()     // Catch: java.lang.Exception -> L29
            r2 = 0
            if (r10 == 0) goto La3
            int r5 = r10.length()     // Catch: java.lang.Exception -> L29
            if (r5 != 0) goto L5a
            goto La3
        L5a:
            com.alibaba.aliexpresshd.firebase.repositories.a r4 = r9.m17470m()     // Catch: java.lang.Exception -> L29
            com.alibaba.aliexpresshd.firebase.dto.FirebaseMobileData r10 = r4.mo17530a(r10)     // Catch: java.lang.Exception -> L29
            com.alibaba.aliexpresshd.firebase.dto.FirebaseMobileData r4 = r9.m17473p()     // Catch: java.lang.Exception -> L29
            if (r4 == 0) goto L70
            long r5 = r10.getTime()     // Catch: java.lang.Exception -> L29
            r4.setTime(r5)     // Catch: java.lang.Exception -> L29
            goto L71
        L70:
            r4 = r2
        L71:
            long r5 = r9.m17474q()     // Catch: java.lang.Exception -> L29
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r4)     // Catch: java.lang.Exception -> L29
            if (r4 == 0) goto L90
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L29
            long r7 = r7 - r5
            long r4 = com.alibaba.aliexpresshd.firebase.repositories.MobileStateWorker.f14193e     // Catch: java.lang.Exception -> L29
            int r6 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r6 > 0) goto L90
            androidx.work.l$a r10 = androidx.work.AbstractC2994l.a.m14043c()     // Catch: java.lang.Exception -> L29
            java.lang.String r0 = "success(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)     // Catch: java.lang.Exception -> L29
            return r10
        L90:
            kotlinx.coroutines.i0 r4 = kotlinx.coroutines.C18527z0.m59437b()     // Catch: java.lang.Exception -> L29
            com.alibaba.aliexpresshd.firebase.repositories.MobileStateWorker$doWork$2 r5 = new com.alibaba.aliexpresshd.firebase.repositories.MobileStateWorker$doWork$2     // Catch: java.lang.Exception -> L29
            r5.<init>(r9, r10, r2)     // Catch: java.lang.Exception -> L29
            r0.label = r3     // Catch: java.lang.Exception -> L29
            java.lang.Object r10 = kotlinx.coroutines.AbstractC18380h.m58946g(r4, r5, r0)     // Catch: java.lang.Exception -> L29
            if (r10 != r1) goto La2
            return r1
        La2:
            return r10
        La3:
            java.lang.String r10 = "Firebase mobile data error - firebaseToken is empty"
            r0 = 2
            p488p8.AbstractC20103h.m64473b(r10, r2, r0, r2)     // Catch: java.lang.Exception -> L29
            androidx.work.l$a r10 = androidx.work.AbstractC2994l.a.m14041a()     // Catch: java.lang.Exception -> L29
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r4)     // Catch: java.lang.Exception -> L29
            return r10
        Lb1:
            java.lang.String r0 = "Firebase mobile data sending error"
            p488p8.AbstractC20103h.m64472a(r0, r10)
            androidx.work.l$a r10 = androidx.work.AbstractC2994l.a.m14042b()
            java.lang.String r0 = "retry(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpresshd.firebase.repositories.MobileStateWorker.mo13708d(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
