package com.aliexpress.aer.login.tools.data.repositories;

import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5767l;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class VerificationByPhoneInitRepositoryImpl implements InterfaceC5767l {

    /* renamed from: a */
    public final InterfaceC23407a f19776a;

    public VerificationByPhoneInitRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19776a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.tools.data.repositories.InterfaceC5767l
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo23231a(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl$identify$1
            if (r0 == 0) goto L13
            r0 = r9
            com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl$identify$1 r0 = (com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl$identify$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl$identify$1 r0 = new com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl$identify$1
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r9)
            goto L55
        L2a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L32:
            kotlin.ResultKt.throwOnFailure(r9)
            zg.a r9 = r8.f19776a
            kk.a r2 = new kk.a
            com.aliexpress.aer.login.tools.data.models.ActionVerificationByPhoneInitRequestBody r5 = new com.aliexpress.aer.login.tools.data.models.ActionVerificationByPhoneInitRequestBody
            com.aliexpress.aer.login.tools.utils.b r6 = com.aliexpress.aer.login.tools.utils.C5789b.f19857a
            j$.util.concurrent.ConcurrentHashMap r6 = r6.m23356a()
            java.lang.String r6 = com.aliexpress.aer.login.tools.utils.AbstractC5790c.m23364d(r6, r4, r3, r4)
            r7 = 2
            r5.<init>(r6, r4, r7, r4)
            r2.<init>(r5)
            r0.label = r3
            java.lang.Object r9 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r9, r2, r0)
            if (r9 != r1) goto L55
            return r1
        L55:
            com.aliexpress.aer.core.network.pojo.Result r9 = (com.aliexpress.aer.core.network.pojo.Result) r9
            boolean r0 = r9 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r0 == 0) goto L90
            com.aliexpress.aer.core.network.pojo.Result$Success r9 = (com.aliexpress.aer.core.network.pojo.Result.Success) r9
            java.lang.Object r0 = r9.getData()
            com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse r0 = (com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse) r0
            if (r0 == 0) goto L71
            com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData r0 = r0.getResult()
            if (r0 == 0) goto L71
            com.aliexpress.aer.login.tools.data.repositories.l$a$b r9 = new com.aliexpress.aer.login.tools.data.repositories.l$a$b
            r9.<init>(r0)
            return r9
        L71:
            java.lang.Object r0 = r9.getData()
            com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse r0 = (com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse) r0
            if (r0 == 0) goto L7e
            java.lang.String r0 = r0.getCode()
            goto L7f
        L7e:
            r0 = r4
        L7f:
            java.lang.Object r9 = r9.getData()
            com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse r9 = (com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse) r9
            if (r9 == 0) goto L8b
            java.lang.String r4 = r9.getMessage()
        L8b:
            com.aliexpress.aer.login.tools.data.repositories.l$a$a r9 = r8.m23233c(r0, r4)
            return r9
        L90:
            boolean r0 = r9 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r0 == 0) goto Lba
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r9 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r9
            java.lang.Object r9 = r9.getError()
            boolean r0 = r9 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r0 == 0) goto La1
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r9 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r9
            goto La2
        La1:
            r9 = r4
        La2:
            if (r9 == 0) goto Lb4
            java.lang.String r0 = r9.getCode()
            java.lang.String r9 = r9.getMessage()
            com.aliexpress.aer.login.tools.data.repositories.l$a$a r9 = r8.m23233c(r0, r9)
            if (r9 != 0) goto Lb3
            goto Lb4
        Lb3:
            return r9
        Lb4:
            com.aliexpress.aer.login.tools.data.repositories.l$a$a$c r9 = new com.aliexpress.aer.login.tools.data.repositories.l$a$a$c
            r9.<init>(r4, r3, r4)
            return r9
        Lba:
            boolean r9 = r9 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r9 == 0) goto Lc4
            com.aliexpress.aer.login.tools.data.repositories.l$a$a$b r9 = new com.aliexpress.aer.login.tools.data.repositories.l$a$a$b
            r9.<init>(r4, r3, r4)
            return r9
        Lc4:
            com.aliexpress.aer.login.tools.data.repositories.l$a$a$c r9 = new com.aliexpress.aer.login.tools.data.repositories.l$a$a$c
            r9.<init>(r4, r3, r4)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl.mo23231a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.tools.data.repositories.InterfaceC5767l
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo23232b(java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl$verification$1
            if (r0 == 0) goto L13
            r0 = r9
            com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl$verification$1 r0 = (com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl$verification$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl$verification$1 r0 = new com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl$verification$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r9)
            goto L54
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            kotlin.ResultKt.throwOnFailure(r9)
            zg.a r9 = r7.f19776a
            kk.c r2 = new kk.c
            com.aliexpress.aer.login.tools.data.models.ActionVerificationByPhoneInitRequestBody r5 = new com.aliexpress.aer.login.tools.data.models.ActionVerificationByPhoneInitRequestBody
            com.aliexpress.aer.login.tools.utils.b r6 = com.aliexpress.aer.login.tools.utils.C5789b.f19857a
            j$.util.concurrent.ConcurrentHashMap r6 = r6.m23356a()
            java.lang.String r6 = com.aliexpress.aer.login.tools.utils.AbstractC5790c.m23364d(r6, r4, r3, r4)
            r5.<init>(r6, r8)
            r2.<init>(r5)
            r0.label = r3
            java.lang.Object r9 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r9, r2, r0)
            if (r9 != r1) goto L54
            return r1
        L54:
            com.aliexpress.aer.core.network.pojo.Result r9 = (com.aliexpress.aer.core.network.pojo.Result) r9
            boolean r8 = r9 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r8 == 0) goto L8f
            com.aliexpress.aer.core.network.pojo.Result$Success r9 = (com.aliexpress.aer.core.network.pojo.Result.Success) r9
            java.lang.Object r8 = r9.getData()
            com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse r8 = (com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse) r8
            if (r8 == 0) goto L70
            com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData r8 = r8.getResult()
            if (r8 == 0) goto L70
            com.aliexpress.aer.login.tools.data.repositories.l$a$b r9 = new com.aliexpress.aer.login.tools.data.repositories.l$a$b
            r9.<init>(r8)
            return r9
        L70:
            java.lang.Object r8 = r9.getData()
            com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse r8 = (com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse) r8
            if (r8 == 0) goto L7d
            java.lang.String r8 = r8.getCode()
            goto L7e
        L7d:
            r8 = r4
        L7e:
            java.lang.Object r9 = r9.getData()
            com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse r9 = (com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse) r9
            if (r9 == 0) goto L8a
            java.lang.String r4 = r9.getMessage()
        L8a:
            com.aliexpress.aer.login.tools.data.repositories.l$a$a r8 = r7.m23233c(r8, r4)
            return r8
        L8f:
            boolean r8 = r9 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r8 == 0) goto Lb9
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r9 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r9
            java.lang.Object r8 = r9.getError()
            boolean r9 = r8 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r9 == 0) goto La0
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r8 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r8
            goto La1
        La0:
            r8 = r4
        La1:
            if (r8 == 0) goto Lb3
            java.lang.String r9 = r8.getCode()
            java.lang.String r8 = r8.getMessage()
            com.aliexpress.aer.login.tools.data.repositories.l$a$a r8 = r7.m23233c(r9, r8)
            if (r8 != 0) goto Lb2
            goto Lb3
        Lb2:
            return r8
        Lb3:
            com.aliexpress.aer.login.tools.data.repositories.l$a$a$c r8 = new com.aliexpress.aer.login.tools.data.repositories.l$a$a$c
            r8.<init>(r4, r3, r4)
            return r8
        Lb9:
            boolean r8 = r9 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r8 == 0) goto Lc3
            com.aliexpress.aer.login.tools.data.repositories.l$a$a$b r8 = new com.aliexpress.aer.login.tools.data.repositories.l$a$a$b
            r8.<init>(r4, r3, r4)
            return r8
        Lc3:
            com.aliexpress.aer.login.tools.data.repositories.l$a$a$c r8 = new com.aliexpress.aer.login.tools.data.repositories.l$a$a$c
            r8.<init>(r4, r3, r4)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.tools.data.repositories.VerificationByPhoneInitRepositoryImpl.mo23232b(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* renamed from: c */
    public final InterfaceC5767l.a.AbstractC23637a m23233c(String str, String str2) {
        if (str != null) {
            switch (str.hashCode()) {
                case -648962167:
                    if (str.equals("ATTEMPT_LIMIT")) {
                        return new InterfaceC5767l.a.AbstractC23637a.AbstractC23638a.C23639a(str2);
                    }
                    break;
                case 101553859:
                    if (str.equals("TOO_MANY_RESENDS")) {
                        return new InterfaceC5767l.a.AbstractC23637a.AbstractC23638a.e(str2);
                    }
                    break;
                case 330102529:
                    if (str.equals("CODE_ALREADY_VERIFIED")) {
                        return new InterfaceC5767l.a.AbstractC23637a.AbstractC23638a.b(str2);
                    }
                    break;
                case 926662004:
                    if (str.equals("RESEND_TOO_EARLY")) {
                        return new InterfaceC5767l.a.AbstractC23637a.AbstractC23638a.d(str2);
                    }
                    break;
                case 1023286998:
                    if (str.equals("NOT_FOUND")) {
                        return new InterfaceC5767l.a.AbstractC23637a.AbstractC23638a.c(str2);
                    }
                    break;
            }
        }
        return new InterfaceC5767l.a.AbstractC23637a.c(str2);
    }
}
