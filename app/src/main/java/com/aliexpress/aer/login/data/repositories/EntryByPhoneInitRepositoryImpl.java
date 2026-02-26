package com.aliexpress.aer.login.data.repositories;

import android.content.Context;
import com.aliexpress.aer.login.data.repositories.InterfaceC5685i;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class EntryByPhoneInitRepositoryImpl implements InterfaceC5685i {

    /* renamed from: a */
    public final Context f19332a;

    /* renamed from: b */
    public final InterfaceC23407a f19333b;

    public EntryByPhoneInitRepositoryImpl(Context context, InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19332a = context;
        this.f19333b = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5685i
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22831a(java.lang.String r8, com.aliexpress.aer.login.tools.EntrySource r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.aliexpress.aer.login.data.repositories.EntryByPhoneInitRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r10
            com.aliexpress.aer.login.data.repositories.EntryByPhoneInitRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.login.data.repositories.EntryByPhoneInitRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.EntryByPhoneInitRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.login.data.repositories.EntryByPhoneInitRepositoryImpl$execute$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r10)
            goto L51
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            kotlin.ResultKt.throwOnFailure(r10)
            zg.a r10 = r7.f19333b
            gk.u r2 = new gk.u
            com.aliexpress.aer.login.data.models.EntryByPhoneInitRequestBody r4 = new com.aliexpress.aer.login.data.models.EntryByPhoneInitRequestBody
            com.aliexpress.aer.login.data.models.EntryByPhoneInitRequestBody$Environment$a r5 = com.aliexpress.aer.login.data.models.EntryByPhoneInitRequestBody.Environment.INSTANCE
            android.content.Context r6 = r7.f19332a
            com.aliexpress.aer.login.data.models.EntryByPhoneInitRequestBody$Environment r5 = r5.m22722a(r6)
            r4.<init>(r8, r9, r5)
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r10 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r10, r2, r0)
            if (r10 != r1) goto L51
            return r1
        L51:
            com.aliexpress.aer.core.network.pojo.Result r10 = (com.aliexpress.aer.core.network.pojo.Result) r10
            boolean r8 = r10 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            r9 = 0
            if (r8 == 0) goto L8d
            com.aliexpress.aer.core.network.pojo.Result$Success r10 = (com.aliexpress.aer.core.network.pojo.Result.Success) r10
            java.lang.Object r8 = r10.getData()
            com.aliexpress.aer.login.data.models.EntryByPhoneInitResponse r8 = (com.aliexpress.aer.login.data.models.EntryByPhoneInitResponse) r8
            if (r8 == 0) goto L6e
            com.aliexpress.aer.login.data.models.EntryByPhoneInitData r8 = r8.getResult()
            if (r8 == 0) goto L6e
            com.aliexpress.aer.login.data.repositories.i$a$b r9 = new com.aliexpress.aer.login.data.repositories.i$a$b
            r9.<init>(r8)
            return r9
        L6e:
            java.lang.Object r8 = r10.getData()
            com.aliexpress.aer.login.data.models.EntryByPhoneInitResponse r8 = (com.aliexpress.aer.login.data.models.EntryByPhoneInitResponse) r8
            if (r8 == 0) goto L7b
            java.lang.String r8 = r8.getCode()
            goto L7c
        L7b:
            r8 = r9
        L7c:
            java.lang.Object r10 = r10.getData()
            com.aliexpress.aer.login.data.models.EntryByPhoneInitResponse r10 = (com.aliexpress.aer.login.data.models.EntryByPhoneInitResponse) r10
            if (r10 == 0) goto L88
            java.lang.String r9 = r10.getMessage()
        L88:
            com.aliexpress.aer.login.data.repositories.i$a$a r8 = r7.m22832b(r8, r9)
            return r8
        L8d:
            boolean r8 = r10 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r8 == 0) goto Lb7
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r10 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r10
            java.lang.Object r8 = r10.getError()
            boolean r10 = r8 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r10 == 0) goto L9e
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r8 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r8
            goto L9f
        L9e:
            r8 = r9
        L9f:
            if (r8 == 0) goto Lb1
            java.lang.String r10 = r8.getCode()
            java.lang.String r8 = r8.getMessage()
            com.aliexpress.aer.login.data.repositories.i$a$a r8 = r7.m22832b(r10, r8)
            if (r8 != 0) goto Lb0
            goto Lb1
        Lb0:
            return r8
        Lb1:
            com.aliexpress.aer.login.data.repositories.i$a$a$c r8 = new com.aliexpress.aer.login.data.repositories.i$a$a$c
            r8.<init>(r9, r3, r9)
            return r8
        Lb7:
            boolean r8 = r10 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r8 == 0) goto Lc1
            com.aliexpress.aer.login.data.repositories.i$a$a$b r8 = new com.aliexpress.aer.login.data.repositories.i$a$a$b
            r8.<init>(r9, r3, r9)
            return r8
        Lc1:
            com.aliexpress.aer.login.data.repositories.i$a$a$c r8 = new com.aliexpress.aer.login.data.repositories.i$a$a$c
            r8.<init>(r9, r3, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.EntryByPhoneInitRepositoryImpl.mo22831a(java.lang.String, com.aliexpress.aer.login.tools.EntrySource, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* renamed from: b */
    public final InterfaceC5685i.a.AbstractC23584a m22832b(String str, String str2) {
        if (str != null) {
            switch (str.hashCode()) {
                case -648962167:
                    if (str.equals("ATTEMPT_LIMIT")) {
                        return new InterfaceC5685i.a.AbstractC23584a.AbstractC23585a.C23586a(str2);
                    }
                    break;
                case -513669965:
                    if (str.equals("UNSUPPORTED_NUMBER")) {
                        return new InterfaceC5685i.a.AbstractC23584a.AbstractC23585a.d(str2);
                    }
                    break;
                case 896955301:
                    if (str.equals("INVALID_ACCOUNT")) {
                        return new InterfaceC5685i.a.AbstractC23584a.AbstractC23585a.c(str2);
                    }
                    break;
                case 1452980244:
                    if (str.equals("INCORRECT_PHONE")) {
                        return new InterfaceC5685i.a.AbstractC23584a.AbstractC23585a.b(str2);
                    }
                    break;
            }
        }
        return new InterfaceC5685i.a.AbstractC23584a.c(str2);
    }
}
