package com.alibaba.aliexpresshd.firebase.repositories;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import dk.C14060b;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p416mi.C19182f;
import p488p8.C20102g;

@Metadata(m57990d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0011\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, m57991d2 = {"Lcom/alibaba/aliexpresshd/firebase/repositories/SaveLastOpenWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "", "p", "()V", "Landroidx/work/l$a;", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "tag", "Lcom/aliexpress/aer/aernetwork/core/compatibility/ClientCompat;", "m", "()Lcom/aliexpress/aer/aernetwork/core/compatibility/ClientCompat;", "client", "Ldk/b;", "o", "()Ldk/b;", "preferenceManager", "Lcom/alibaba/aliexpresshd/firebase/repositories/c;", "n", "()Lcom/alibaba/aliexpresshd/firebase/repositories/c;", "firebaseTokenRepository", "e", "a", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class SaveLastOpenWorker extends CoroutineWorker {

    /* renamed from: f */
    public static final long f14200f = TimeUnit.DAYS.toMillis(1);

    /* renamed from: d, reason: from kotlin metadata */
    public final String tag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveLastOpenWorker(@NotNull Context appContext, @NotNull WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        this.tag = SaveLastOpenWorker.class.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public final ClientCompat m17489m() {
        return AbstractC4595a.m19235a(C19182f.f55912a.m61489f());
    }

    /* renamed from: n */
    private final InterfaceC4165c m17490n() {
        return C20102g.m64460r();
    }

    /* renamed from: o */
    private final C14060b m17491o() {
        return C20102g.m64461s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public final void m17492p() {
        m17491o().m49728j("last_submit_time_key", System.currentTimeMillis());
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
            boolean r0 = r10 instanceof com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenWorker$doWork$1
            if (r0 == 0) goto L13
            r0 = r10
            com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenWorker$doWork$1 r0 = (com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenWorker$doWork$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenWorker$doWork$1 r0 = new com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenWorker$doWork$1
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r10)
            goto L8a
        L29:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L31:
            kotlin.ResultKt.throwOnFailure(r10)
            int r10 = r9.getRunAttemptCount()
            r2 = 3
            java.lang.String r4 = "failure(...)"
            if (r10 <= r2) goto L45
            androidx.work.l$a r10 = androidx.work.AbstractC2994l.a.m14041a()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r4)
            return r10
        L45:
            com.alibaba.aliexpresshd.firebase.repositories.c r10 = r9.m17490n()
            java.lang.String r10 = r10.mo17532a()
            r2 = 0
            if (r10 == 0) goto L90
            int r5 = r10.length()
            if (r5 != 0) goto L57
            goto L90
        L57:
            dk.b r4 = r9.m17491o()
            java.lang.String r5 = "last_submit_time_key"
            r6 = 0
            long r4 = r4.m49723e(r5, r6)
            long r6 = java.lang.System.currentTimeMillis()
            long r6 = r6 - r4
            long r4 = com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenWorker.f14200f
            int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r8 >= 0) goto L78
            androidx.work.l$a r10 = androidx.work.AbstractC2994l.a.m14043c()
            java.lang.String r0 = "success(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
            return r10
        L78:
            kotlinx.coroutines.i0 r4 = kotlinx.coroutines.C18527z0.m59437b()
            com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenWorker$doWork$2 r5 = new com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenWorker$doWork$2
            r5.<init>(r9, r10, r2)
            r0.label = r3
            java.lang.Object r10 = kotlinx.coroutines.AbstractC18380h.m58946g(r4, r5, r0)
            if (r10 != r1) goto L8a
            return r1
        L8a:
            java.lang.String r0 = "withContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
            return r10
        L90:
            java.lang.String r10 = "Firebase mobile data error - firebaseToken is empty"
            r0 = 2
            p488p8.AbstractC20103h.m64473b(r10, r2, r0, r2)
            androidx.work.l$a r10 = androidx.work.AbstractC2994l.a.m14041a()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r4)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenWorker.mo13708d(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
