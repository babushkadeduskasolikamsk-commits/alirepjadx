package com.aliexpress.aer.login.tools.usecase;

import com.aliexpress.service.utils.AbstractC8190i;
import dk.C14059a;

/* loaded from: classes.dex */
public final class ClearLocalUserDataUseCase {

    /* renamed from: a */
    public final String f19847a = "ClearUserData";

    /* renamed from: a */
    public final void m23329a() {
        try {
            C14059a.m49704b().m49715l("orderStatisticsData");
            C14059a.m49704b().m49715l("myProfileData");
            C14059a.m49704b().m49715l("unRead_msg_cnt");
            C14059a.m49704b().m49715l("wishlist_promotion_msg_cnt");
            C14059a.m49704b().m49715l("SNS_INVERT_FRIENDS");
        } catch (Exception e11) {
            AbstractC8190i.m30866d(this.f19847a, e11, new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23330b(boolean r17, java.lang.String r18, kotlin.coroutines.Continuation r19) {
        /*
            r16 = this;
            r1 = r16
            r0 = r17
            r2 = r19
            boolean r3 = r2 instanceof com.aliexpress.aer.login.tools.usecase.ClearLocalUserDataUseCase$execute$1
            if (r3 == 0) goto L19
            r3 = r2
            com.aliexpress.aer.login.tools.usecase.ClearLocalUserDataUseCase$execute$1 r3 = (com.aliexpress.aer.login.tools.usecase.ClearLocalUserDataUseCase$execute$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.label = r4
            goto L1e
        L19:
            com.aliexpress.aer.login.tools.usecase.ClearLocalUserDataUseCase$execute$1 r3 = new com.aliexpress.aer.login.tools.usecase.ClearLocalUserDataUseCase$execute$1
            r3.<init>(r1, r2)
        L1e:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            r6 = 1
            if (r5 == 0) goto L39
            if (r5 != r6) goto L31
            kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Exception -> L2f
            goto L86
        L2f:
            r0 = move-exception
            goto L9b
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L39:
            kotlin.ResultKt.throwOnFailure(r2)
            android.content.Context r2 = com.aliexpress.service.app.AbstractC8160a.m30717b()     // Catch: java.lang.Exception -> L2f
            com.alibaba.aliexpress.gundam.init.GdmNetConfig.m16969K(r2)     // Catch: java.lang.Exception -> L2f
            r1.m23329a()     // Catch: java.lang.Exception -> L2f
            if (r0 == 0) goto L52
            ab.f$a r2 = p015ab.C0170f.f416g     // Catch: java.lang.Exception -> L2f
            ab.f r2 = r2.m586b()     // Catch: java.lang.Exception -> L2f
            r2.m562B(r6)     // Catch: java.lang.Exception -> L2f
            goto L69
        L52:
            ab.f$a r2 = p015ab.C0170f.f416g     // Catch: java.lang.Exception -> L2f
            ab.f r2 = r2.m586b()     // Catch: java.lang.Exception -> L2f
            com.aliexpress.aer.user.data.models.ReloginConfig r7 = new com.aliexpress.aer.user.data.models.ReloginConfig     // Catch: java.lang.Exception -> L2f
            r14 = 63
            r15 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Exception -> L2f
            r2.m579v(r7)     // Catch: java.lang.Exception -> L2f
        L69:
            com.aliexpress.aer.tokenInfo.memory.AerTokensStorage r2 = com.aliexpress.aer.tokenInfo.memory.AerTokensStorage.f23228a     // Catch: java.lang.Exception -> L2f
            r5 = r18
            r2.m28424g(r5)     // Catch: java.lang.Exception -> L2f
            com.aliexpress.aer.login.user.data.f r2 = com.aliexpress.aer.login.user.data.C7039f.f22165a     // Catch: java.lang.Exception -> L2f
            r2.m26848g()     // Catch: java.lang.Exception -> L2f
            com.aliexpress.aer.core.cookie.e r2 = com.aliexpress.aer.core.cookie.C4855e.f17346a     // Catch: java.lang.Exception -> L2f
            com.aliexpress.aer.core.cookie.AerCookieManager r2 = r2.m20250g()     // Catch: java.lang.Exception -> L2f
            r3.Z$0 = r0     // Catch: java.lang.Exception -> L2f
            r3.label = r6     // Catch: java.lang.Exception -> L2f
            java.lang.Object r0 = r2.m20224e(r3)     // Catch: java.lang.Exception -> L2f
            if (r0 != r4) goto L86
            return r4
        L86:
            ab.f$a r0 = p015ab.C0170f.f416g     // Catch: java.lang.Exception -> L2f
            ab.f r0 = r0.m586b()     // Catch: java.lang.Exception -> L2f
            r0.m572n()     // Catch: java.lang.Exception -> L2f
            mb.e r0 = p414mb.C19085e.m61184c()     // Catch: java.lang.Exception -> L2f
            r0.m61189f()     // Catch: java.lang.Exception -> L2f
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            return r0
        L9b:
            java.lang.String r2 = r1.f19847a
            java.lang.String r3 = "Logout failed"
            android.util.Log.e(r2, r3, r0)
            r0 = 0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.tools.usecase.ClearLocalUserDataUseCase.m23330b(boolean, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
