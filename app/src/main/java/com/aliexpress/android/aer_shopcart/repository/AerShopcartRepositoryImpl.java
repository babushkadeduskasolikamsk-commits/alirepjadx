package com.aliexpress.android.aer_shopcart.repository;

import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.core.network.pojo.Result;
import com.aliexpress.aer.core.network.shared.impl.response.MixerResponse;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import ro.InterfaceC20853a;

/* loaded from: classes.dex */
public final class AerShopcartRepositoryImpl implements InterfaceC20853a {

    /* renamed from: a */
    public final ClientCompat f23716a;

    public AerShopcartRepositoryImpl(ClientCompat client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.f23716a = client;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ro.InterfaceC20853a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo29087a(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl$getItemCount$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl$getItemCount$1 r0 = (com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl$getItemCount$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl$getItemCount$1 r0 = new com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl$getItemCount$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L28
            if (r2 != r3) goto L32
        L28:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r6 = r6.getValue()
            return r6
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = p364kf.C17759a.m57810G0()
            if (r6 == 0) goto L4d
            r0.label = r4
            java.lang.Object r6 = r5.m29088d(r0)
            if (r6 != r1) goto L4c
            goto L55
        L4c:
            return r6
        L4d:
            r0.label = r3
            java.lang.Object r6 = r5.m29089e(r0)
            if (r6 != r1) goto L56
        L55:
            return r1
        L56:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl.mo29087a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m29088d(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl$getItemCountNew$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl$getItemCountNew$1 r0 = (com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl$getItemCountNew$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl$getItemCountNew$1 r0 = new com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl$getItemCountNew$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L44
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r5 = r4.f23716a
            xo.a r2 = new xo.a
            r2.<init>()
            r0.label = r3
            java.lang.Object r5 = r5.m19228g(r2, r0)
            if (r5 != r1) goto L44
            return r1
        L44:
            com.aliexpress.aer.core.network.pojo.Response r5 = (com.aliexpress.aer.core.network.pojo.Response) r5
            com.aliexpress.aer.core.network.pojo.Result r5 = r5.getResult()
            boolean r0 = r5 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r0 != 0) goto L6b
            boolean r0 = r5 instanceof com.aliexpress.aer.core.network.pojo.Result.Error
            if (r0 == 0) goto L59
            com.aliexpress.aer.core.network.pojo.Result$Error r5 = (com.aliexpress.aer.core.network.pojo.Result.Error) r5
            java.lang.Object r5 = r4.m29090f(r5)
            return r5
        L59:
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE
            java.lang.Exception r5 = new java.lang.Exception
            java.lang.String r0 = "No result"
            r5.<init>(r0)
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m74317constructorimpl(r5)
            return r5
        L6b:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            com.aliexpress.aer.core.network.pojo.Result$Success r5 = (com.aliexpress.aer.core.network.pojo.Result.Success) r5
            java.lang.Object r5 = r5.getData()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            android.support.v4.media.AbstractC0272a.m854a(r5)
            r5 = 0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl.m29088d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m29089e(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl$getItemCountOld$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl$getItemCountOld$1 r0 = (com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl$getItemCountOld$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl$getItemCountOld$1 r0 = new com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl$getItemCountOld$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r6 = r5.f23716a
            xo.b r2 = new xo.b
            r4 = 0
            r2.<init>(r4, r3, r4)
            r0.label = r3
            java.lang.Object r6 = r6.m19231j(r2, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r6 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r6
            boolean r0 = r6.isSuccessful()
            if (r0 == 0) goto L74
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r6 = r6.getData()
            java.lang.String r0 = "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)
            com.alibaba.fastjson.JSONObject r6 = (com.alibaba.fastjson.JSONObject) r6
            java.lang.String r0 = "count"
            java.lang.Object r6 = r6.get(r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Number"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
            java.lang.Object r6 = kotlin.Result.m74317constructorimpl(r6)
            return r6
        L74:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Exception r6 = r6.getException()
            java.lang.String r0 = "getException(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m74317constructorimpl(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl.m29089e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: f */
    public final Object m29090f(Result.Error error) {
        Exception exc;
        if (error instanceof Result.Error.HasErrorObject) {
            Object error2 = ((Result.Error.HasErrorObject) error).getError();
            Intrinsics.checkNotNull(error2, "null cannot be cast to non-null type com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error");
            String message = ((MixerResponse.Error) error2).getMessage();
            if (message == null) {
                message = "Error response";
            }
            exc = new Exception(message);
        } else {
            exc = error instanceof Result.Error.SomethingWentWrong ? new Exception(((Result.Error.SomethingWentWrong) error).getReason()) : new Exception("Unsuccessful result");
        }
        Result.Companion companion = kotlin.Result.INSTANCE;
        return kotlin.Result.m74317constructorimpl(ResultKt.createFailure(exc));
    }
}
