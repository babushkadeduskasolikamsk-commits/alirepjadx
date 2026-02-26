package com.aliexpress.aer.login.data.repositories;

import android.content.Context;
import com.aliexpress.aer.login.data.repositories.AbstractC5708w;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class LoginByEmailRepositoryImpl implements InterfaceC5706u {

    /* renamed from: a */
    public final Context f19339a;

    /* renamed from: b */
    public final InterfaceC23407a f19340b;

    public LoginByEmailRepositoryImpl(Context context, InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19339a = context;
        this.f19340b = networkClient;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0092, code lost:
    
        if (r15 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5706u
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22850a(java.lang.String r13, java.lang.String r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LoginByEmailRepositoryImpl.mo22850a(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: c */
    public final AbstractC5708w m22851c(String str, String str2) {
        return Intrinsics.areEqual(str, "NOT_AER_ACCOUNT") ? new AbstractC5708w.e(null, 1, null) : new AbstractC5708w.a(null, str2, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m22852d(java.lang.String r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.aliexpress.aer.login.data.repositories.LoginByEmailRepositoryImpl$identifyByPasswordAttempt$1
            if (r0 == 0) goto L13
            r0 = r11
            com.aliexpress.aer.login.data.repositories.LoginByEmailRepositoryImpl$identifyByPasswordAttempt$1 r0 = (com.aliexpress.aer.login.data.repositories.LoginByEmailRepositoryImpl$identifyByPasswordAttempt$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.LoginByEmailRepositoryImpl$identifyByPasswordAttempt$1 r0 = new com.aliexpress.aer.login.data.repositories.LoginByEmailRepositoryImpl$identifyByPasswordAttempt$1
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r11)
            goto L5c
        L2a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L32:
            kotlin.ResultKt.throwOnFailure(r11)
            zg.a r11 = r9.f19340b
            gk.a r2 = new gk.a
            com.aliexpress.aer.login.data.models.ActionIdentifyByPasswordAttemptBody r5 = new com.aliexpress.aer.login.data.models.ActionIdentifyByPasswordAttemptBody
            com.aliexpress.aer.login.tools.utils.b r6 = com.aliexpress.aer.login.tools.utils.C5789b.f19857a
            j$.util.concurrent.ConcurrentHashMap r6 = r6.m23356a()
            java.lang.String r6 = com.aliexpress.aer.login.tools.utils.AbstractC5790c.m23364d(r6, r4, r3, r4)
            com.aliexpress.aer.login.data.models.Environment$a r7 = com.aliexpress.aer.login.data.models.Environment.INSTANCE
            android.content.Context r8 = r9.f19339a
            com.aliexpress.aer.login.data.models.Environment r7 = r7.m22723a(r8)
            r5.<init>(r6, r10, r7)
            r2.<init>(r5)
            r0.label = r3
            java.lang.Object r11 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r11, r2, r0)
            if (r11 != r1) goto L5c
            return r1
        L5c:
            com.aliexpress.aer.core.network.pojo.Result r11 = (com.aliexpress.aer.core.network.pojo.Result) r11
            boolean r10 = r11 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r10 == 0) goto L9f
            com.aliexpress.aer.core.network.pojo.Result$Success r11 = (com.aliexpress.aer.core.network.pojo.Result.Success) r11
            java.lang.Object r10 = r11.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r10 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r10
            if (r10 == 0) goto L71
            java.lang.String r10 = r10.getCode()
            goto L72
        L71:
            r10 = r4
        L72:
            java.lang.String r0 = "OK"
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r0)
            if (r10 == 0) goto L80
            com.aliexpress.aer.login.data.repositories.w$c r10 = new com.aliexpress.aer.login.data.repositories.w$c
            r10.<init>(r4, r3, r4)
            return r10
        L80:
            java.lang.Object r10 = r11.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r10 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r10
            if (r10 == 0) goto L8d
            java.lang.String r10 = r10.getCode()
            goto L8e
        L8d:
            r10 = r4
        L8e:
            java.lang.Object r11 = r11.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r11 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r11
            if (r11 == 0) goto L9a
            java.lang.String r4 = r11.getMessage()
        L9a:
            com.aliexpress.aer.login.data.repositories.w r10 = r9.m22851c(r10, r4)
            return r10
        L9f:
            boolean r10 = r11 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r10 == 0) goto Lc5
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r11 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r11
            java.lang.Object r10 = r11.getError()
            boolean r11 = r10 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r11 == 0) goto Lb0
            r4 = r10
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r4 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r4
        Lb0:
            if (r4 == 0) goto Lc2
            java.lang.String r10 = r4.getCode()
            java.lang.String r11 = r4.getMessage()
            com.aliexpress.aer.login.data.repositories.w r10 = r9.m22851c(r10, r11)
            if (r10 != 0) goto Lc1
            goto Lc2
        Lc1:
            return r10
        Lc2:
            com.aliexpress.aer.login.data.repositories.w$d r10 = com.aliexpress.aer.login.data.repositories.AbstractC5708w.d.f19506a
            return r10
        Lc5:
            boolean r10 = r11 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r10 == 0) goto Ld0
            com.aliexpress.aer.login.data.repositories.w$f r10 = new com.aliexpress.aer.login.data.repositories.w$f
            r11 = 3
            r10.<init>(r4, r4, r11, r4)
            return r10
        Ld0:
            com.aliexpress.aer.login.data.repositories.w$d r10 = com.aliexpress.aer.login.data.repositories.AbstractC5708w.d.f19506a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LoginByEmailRepositoryImpl.m22852d(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
