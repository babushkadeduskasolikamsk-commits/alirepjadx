package com.aliexpress.aer.binding.platform.unified.verifyPrimaryCredential;

import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22257b;

/* loaded from: classes4.dex */
public final class BindingVerifyConfirmRepositoryImpl implements InterfaceC22257b {

    /* renamed from: a */
    public final InterfaceC23407a f16853a;

    public BindingVerifyConfirmRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f16853a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // uk.InterfaceC22257b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19412a(java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.binding.platform.unified.verifyPrimaryCredential.BindingVerifyConfirmRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.binding.platform.unified.verifyPrimaryCredential.BindingVerifyConfirmRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.binding.platform.unified.verifyPrimaryCredential.BindingVerifyConfirmRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.binding.platform.unified.verifyPrimaryCredential.BindingVerifyConfirmRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.binding.platform.unified.verifyPrimaryCredential.BindingVerifyConfirmRepositoryImpl$execute$1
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
            zg.a r8 = r5.f16853a
            pd.b r2 = new pd.b
            com.aliexpress.aer.binding.data.models.BindingVerifyRequestBody r4 = new com.aliexpress.aer.binding.data.models.BindingVerifyRequestBody
            r4.<init>(r6, r7)
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r8 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r8, r2, r0)
            if (r8 != r1) goto L49
            return r1
        L49:
            com.aliexpress.aer.core.network.pojo.Result r8 = (com.aliexpress.aer.core.network.pojo.Result) r8
            boolean r6 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            r7 = 0
            if (r6 == 0) goto L8a
            com.aliexpress.aer.core.network.pojo.Result$Success r8 = (com.aliexpress.aer.core.network.pojo.Result.Success) r8
            java.lang.Object r6 = r8.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r6 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r6
            if (r6 == 0) goto L5f
            java.lang.String r6 = r6.getCode()
            goto L60
        L5f:
            r6 = r7
        L60:
            java.lang.String r0 = "OK"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r6 == 0) goto L6b
            uk.b$a$b r6 = uk.InterfaceC22257b.a.b.f65990a
            return r6
        L6b:
            java.lang.Object r6 = r8.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r6 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r6
            if (r6 == 0) goto L78
            java.lang.String r6 = r6.getCode()
            goto L79
        L78:
            r6 = r7
        L79:
            java.lang.Object r8 = r8.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r8 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r8
            if (r8 == 0) goto L85
            java.lang.String r7 = r8.getMessage()
        L85:
            uk.b$a$a r6 = r5.m19413b(r6, r7)
            return r6
        L8a:
            boolean r6 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r6 == 0) goto Lb4
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r8 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r8
            java.lang.Object r6 = r8.getError()
            boolean r8 = r6 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r8 == 0) goto L9b
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r6 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r6
            goto L9c
        L9b:
            r6 = r7
        L9c:
            if (r6 == 0) goto Lae
            java.lang.String r8 = r6.getCode()
            java.lang.String r6 = r6.getMessage()
            uk.b$a$a r6 = r5.m19413b(r8, r6)
            if (r6 != 0) goto Lad
            goto Lae
        Lad:
            return r6
        Lae:
            uk.b$a$a$c r6 = new uk.b$a$a$c
            r6.<init>(r7, r3, r7)
            return r6
        Lb4:
            boolean r6 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto Lbe
            uk.b$a$a$b r6 = new uk.b$a$a$b
            r6.<init>(r7)
            return r6
        Lbe:
            uk.b$a$a$c r6 = new uk.b$a$a$c
            r6.<init>(r7, r3, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.binding.platform.unified.verifyPrimaryCredential.BindingVerifyConfirmRepositoryImpl.mo19412a(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public final InterfaceC22257b.a.AbstractC23835a m19413b(String str, String str2) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -648962167) {
                if (iHashCode != 877773415) {
                    if (iHashCode == 1141576252 && str.equals("SESSION_EXPIRED")) {
                        return new InterfaceC22257b.a.AbstractC23835a.AbstractC23836a.c(str2);
                    }
                } else if (str.equals("INCORRECT_CODE")) {
                    return new InterfaceC22257b.a.AbstractC23835a.AbstractC23836a.b(str2);
                }
            } else if (str.equals("ATTEMPT_LIMIT")) {
                return new InterfaceC22257b.a.AbstractC23835a.AbstractC23836a.C23837a(str2);
            }
        }
        return new InterfaceC22257b.a.AbstractC23835a.c(str2);
    }
}
