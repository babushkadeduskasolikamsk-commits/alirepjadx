package com.aliexpress.aer.change.data.repositories;

import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22261f;

/* loaded from: classes4.dex */
public final class AttemptOldRepository implements InterfaceC22261f {

    /* renamed from: a */
    public final InterfaceC23407a f16855a;

    public AttemptOldRepository(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f16855a = networkClient;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* renamed from: b */
    private final InterfaceC22261f.b.a m19467b(String str, String str2) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1421414571:
                    if (str.equals("INVALID_CODE")) {
                        return new InterfaceC22261f.b.a.AbstractC23843a.f(str2);
                    }
                    break;
                case -953334800:
                    if (str.equals("NOT_AER_ACCOUNT")) {
                        return new InterfaceC22261f.b.a.AbstractC23843a.g(str2);
                    }
                    break;
                case -648962167:
                    if (str.equals("ATTEMPT_LIMIT")) {
                        return new InterfaceC22261f.b.a.AbstractC23843a.C23845b(str2);
                    }
                    break;
                case 85443364:
                    if (str.equals("ACCOUNT_NOT_FOUND")) {
                        return new InterfaceC22261f.b.a.AbstractC23843a.C23844a(str2);
                    }
                    break;
                case 877773415:
                    if (str.equals("INCORRECT_CODE")) {
                        return new InterfaceC22261f.b.a.AbstractC23843a.d(str2);
                    }
                    break;
                case 896955301:
                    if (str.equals("INVALID_ACCOUNT")) {
                        return new InterfaceC22261f.b.a.AbstractC23843a.e(str2);
                    }
                    break;
                case 1141576252:
                    if (str.equals("SESSION_EXPIRED")) {
                        return new InterfaceC22261f.b.a.AbstractC23843a.i(str2);
                    }
                    break;
            }
        }
        return new InterfaceC22261f.b.a.c(str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // uk.InterfaceC22261f
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19465a(java.lang.String r4, java.lang.String r5, java.lang.String r6, com.aliexpress.aer.login.tools.dto.VerificationChannel r7, kotlin.coroutines.Continuation r8) {
        /*
            r3 = this;
            boolean r6 = r8 instanceof com.aliexpress.aer.change.data.repositories.AttemptOldRepository$execute$1
            if (r6 == 0) goto L13
            r6 = r8
            com.aliexpress.aer.change.data.repositories.AttemptOldRepository$execute$1 r6 = (com.aliexpress.aer.change.data.repositories.AttemptOldRepository$execute$1) r6
            int r7 = r6.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r7 & r0
            if (r1 == 0) goto L13
            int r7 = r7 - r0
            r6.label = r7
            goto L18
        L13:
            com.aliexpress.aer.change.data.repositories.AttemptOldRepository$execute$1 r6 = new com.aliexpress.aer.change.data.repositories.AttemptOldRepository$execute$1
            r6.<init>(r3, r8)
        L18:
            java.lang.Object r7 = r6.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r1 = 1
            if (r0 == 0) goto L31
            if (r0 != r1) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L49
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            zg.a r7 = r3.f16855a
            yd.a r0 = new yd.a
            com.aliexpress.aer.change.data.models.VerifyRequestBody r2 = new com.aliexpress.aer.change.data.models.VerifyRequestBody
            r2.<init>(r5, r4)
            r0.<init>(r2)
            r6.label = r1
            java.lang.Object r7 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r7, r0, r6)
            if (r7 != r8) goto L49
            return r8
        L49:
            com.aliexpress.aer.core.network.pojo.Result r7 = (com.aliexpress.aer.core.network.pojo.Result) r7
            boolean r4 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            r5 = 0
            if (r4 == 0) goto L8a
            com.aliexpress.aer.core.network.pojo.Result$Success r7 = (com.aliexpress.aer.core.network.pojo.Result.Success) r7
            java.lang.Object r4 = r7.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r4 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r4
            if (r4 == 0) goto L5f
            java.lang.String r4 = r4.getCode()
            goto L60
        L5f:
            r4 = r5
        L60:
            java.lang.String r6 = "OK"
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 == 0) goto L6b
            uk.f$b$b r4 = uk.InterfaceC22261f.b.C23847b.f66009a
            return r4
        L6b:
            java.lang.Object r4 = r7.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r4 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r4
            if (r4 == 0) goto L78
            java.lang.String r4 = r4.getCode()
            goto L79
        L78:
            r4 = r5
        L79:
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r6 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r6
            if (r6 == 0) goto L85
            java.lang.String r5 = r6.getMessage()
        L85:
            uk.f$b$a r4 = r3.m19467b(r4, r5)
            return r4
        L8a:
            boolean r4 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r4 == 0) goto Lb4
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r7 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r7
            java.lang.Object r4 = r7.getError()
            boolean r6 = r4 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r6 == 0) goto L9b
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r4 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r4
            goto L9c
        L9b:
            r4 = r5
        L9c:
            if (r4 == 0) goto Lae
            java.lang.String r6 = r4.getCode()
            java.lang.String r4 = r4.getMessage()
            uk.f$b$a r4 = r3.m19467b(r6, r4)
            if (r4 != 0) goto Lad
            goto Lae
        Lad:
            return r4
        Lae:
            uk.f$b$a$c r4 = new uk.f$b$a$c
            r4.<init>(r5, r1, r5)
            return r4
        Lb4:
            boolean r4 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r4 == 0) goto Lbe
            uk.f$b$a$b r4 = new uk.f$b$a$b
            r4.<init>(r5, r1, r5)
            return r4
        Lbe:
            uk.f$b$a$c r4 = new uk.f$b$a$c
            r4.<init>(r5, r1, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.change.data.repositories.AttemptOldRepository.mo19465a(java.lang.String, java.lang.String, java.lang.String, com.aliexpress.aer.login.tools.dto.VerificationChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
