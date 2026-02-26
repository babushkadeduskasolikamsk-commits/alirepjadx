package com.aliexpress.aer.login.data.repositories;

import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class LayoutRepositoryImpl implements InterfaceC5703r {

    /* renamed from: a */
    public final InterfaceC23407a f19338a;

    public LayoutRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19338a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5703r
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22841a(java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getReloginSnsLayout$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getReloginSnsLayout$1 r0 = (com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getReloginSnsLayout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getReloginSnsLayout$1 r0 = new com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getReloginSnsLayout$1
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
            zg.a r8 = r5.f19338a
            gk.k0 r2 = new gk.k0
            com.aliexpress.aer.login.data.models.ReloginLayoutBody r4 = new com.aliexpress.aer.login.data.models.ReloginLayoutBody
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
            if (r6 == 0) goto L70
            com.aliexpress.aer.core.network.pojo.Result$Success r8 = (com.aliexpress.aer.core.network.pojo.Result.Success) r8
            java.lang.Object r6 = r8.getData()
            com.aliexpress.aer.login.data.models.ReloginLayoutResponse r6 = (com.aliexpress.aer.login.data.models.ReloginLayoutResponse) r6
            if (r6 == 0) goto L6a
            com.aliexpress.aer.login.data.models.ReloginLayoutResponse$Result r6 = r6.getResult()
            if (r6 == 0) goto L6a
            com.aliexpress.aer.login.data.repositories.r$a$b r7 = new com.aliexpress.aer.login.data.repositories.r$a$b
            com.aliexpress.aer.login.data.repositories.c0 r6 = com.aliexpress.aer.login.data.repositories.AbstractC5705t.m23005f(r6)
            r7.<init>(r6)
            return r7
        L6a:
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r7, r3, r7)
            return r6
        L70:
            boolean r6 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r6 == 0) goto L7a
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r7, r3, r7)
            return r6
        L7a:
            boolean r6 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto L84
            com.aliexpress.aer.login.data.repositories.r$a$a$a r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$a
            r6.<init>(r7, r3, r7)
            return r6
        L84:
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r7, r3, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl.mo22841a(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5703r
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22842b(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getForgotPasswordLayout$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getForgotPasswordLayout$1 r0 = (com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getForgotPasswordLayout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getForgotPasswordLayout$1 r0 = new com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getForgotPasswordLayout$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            zg.a r6 = r5.f19338a
            gk.c0 r2 = new gk.c0
            java.lang.Object r4 = new java.lang.Object
            r4.<init>()
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r6 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r6, r2, r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            com.aliexpress.aer.core.network.pojo.Result r6 = (com.aliexpress.aer.core.network.pojo.Result) r6
            boolean r0 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            r1 = 0
            if (r0 == 0) goto L70
            com.aliexpress.aer.core.network.pojo.Result$Success r6 = (com.aliexpress.aer.core.network.pojo.Result.Success) r6
            java.lang.Object r6 = r6.getData()
            com.aliexpress.aer.login.data.models.ForgotPasswordLayoutResponse r6 = (com.aliexpress.aer.login.data.models.ForgotPasswordLayoutResponse) r6
            if (r6 == 0) goto L6a
            com.aliexpress.aer.login.data.models.ForgotPasswordLayoutResponse$Result r6 = r6.getResult()
            if (r6 == 0) goto L6a
            com.aliexpress.aer.login.data.repositories.r$a$b r0 = new com.aliexpress.aer.login.data.repositories.r$a$b
            com.aliexpress.aer.login.data.repositories.c0 r6 = com.aliexpress.aer.login.data.repositories.AbstractC5705t.m23002c(r6)
            r0.<init>(r6)
            return r0
        L6a:
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r1, r3, r1)
            return r6
        L70:
            boolean r0 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r0 == 0) goto L7a
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r1, r3, r1)
            return r6
        L7a:
            boolean r6 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto L84
            com.aliexpress.aer.login.data.repositories.r$a$a$a r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$a
            r6.<init>(r1, r3, r1)
            return r6
        L84:
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r1, r3, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl.mo22842b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5703r
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22843c(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getOfferRegistrationLayout$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getOfferRegistrationLayout$1 r0 = (com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getOfferRegistrationLayout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getOfferRegistrationLayout$1 r0 = new com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getOfferRegistrationLayout$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            zg.a r7 = r5.f19338a
            gk.f0 r2 = new gk.f0
            com.aliexpress.aer.login.data.models.OfferRegistrationLayoutBody r4 = new com.aliexpress.aer.login.data.models.OfferRegistrationLayoutBody
            r4.<init>(r6)
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r7 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r7, r2, r0)
            if (r7 != r1) goto L49
            return r1
        L49:
            com.aliexpress.aer.core.network.pojo.Result r7 = (com.aliexpress.aer.core.network.pojo.Result) r7
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            r0 = 0
            if (r6 == 0) goto L70
            com.aliexpress.aer.core.network.pojo.Result$Success r7 = (com.aliexpress.aer.core.network.pojo.Result.Success) r7
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.login.data.models.OfferRegistrationLayoutResponse r6 = (com.aliexpress.aer.login.data.models.OfferRegistrationLayoutResponse) r6
            if (r6 == 0) goto L6a
            com.aliexpress.aer.login.data.models.OfferRegistrationLayoutResponse$Result r6 = r6.getResult()
            if (r6 == 0) goto L6a
            com.aliexpress.aer.login.data.repositories.r$a$b r7 = new com.aliexpress.aer.login.data.repositories.r$a$b
            com.aliexpress.aer.login.data.repositories.c0 r6 = com.aliexpress.aer.login.data.repositories.AbstractC5705t.m23004e(r6)
            r7.<init>(r6)
            return r7
        L6a:
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r0, r3, r0)
            return r6
        L70:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r6 == 0) goto L7a
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r0, r3, r0)
            return r6
        L7a:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto L84
            com.aliexpress.aer.login.data.repositories.r$a$a$a r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$a
            r6.<init>(r0, r3, r0)
            return r6
        L84:
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r0, r3, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl.mo22843c(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5703r
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22844d(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getLoginLayout$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getLoginLayout$1 r0 = (com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getLoginLayout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getLoginLayout$1 r0 = new com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getLoginLayout$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            zg.a r6 = r5.f19338a
            gk.e0 r2 = new gk.e0
            java.lang.Object r4 = new java.lang.Object
            r4.<init>()
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r6 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r6, r2, r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            com.aliexpress.aer.core.network.pojo.Result r6 = (com.aliexpress.aer.core.network.pojo.Result) r6
            boolean r0 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            r1 = 0
            if (r0 == 0) goto L70
            com.aliexpress.aer.core.network.pojo.Result$Success r6 = (com.aliexpress.aer.core.network.pojo.Result.Success) r6
            java.lang.Object r6 = r6.getData()
            com.aliexpress.aer.login.data.models.LoginLayoutResponse r6 = (com.aliexpress.aer.login.data.models.LoginLayoutResponse) r6
            if (r6 == 0) goto L6a
            com.aliexpress.aer.login.data.models.LoginLayoutResponse$Result r6 = r6.getResult()
            if (r6 == 0) goto L6a
            com.aliexpress.aer.login.data.repositories.r$a$b r0 = new com.aliexpress.aer.login.data.repositories.r$a$b
            com.aliexpress.aer.login.data.repositories.c0 r6 = com.aliexpress.aer.login.data.repositories.AbstractC5705t.m23003d(r6)
            r0.<init>(r6)
            return r0
        L6a:
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r1, r3, r1)
            return r6
        L70:
            boolean r0 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r0 == 0) goto L7a
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r1, r3, r1)
            return r6
        L7a:
            boolean r6 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto L84
            com.aliexpress.aer.login.data.repositories.r$a$a$a r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$a
            r6.<init>(r1, r3, r1)
            return r6
        L84:
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r1, r3, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl.mo22844d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5703r
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22845e(java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getReloginEmailLayout$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getReloginEmailLayout$1 r0 = (com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getReloginEmailLayout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getReloginEmailLayout$1 r0 = new com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getReloginEmailLayout$1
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
            zg.a r8 = r5.f19338a
            gk.i0 r2 = new gk.i0
            com.aliexpress.aer.login.data.models.ReloginLayoutBody r4 = new com.aliexpress.aer.login.data.models.ReloginLayoutBody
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
            if (r6 == 0) goto L70
            com.aliexpress.aer.core.network.pojo.Result$Success r8 = (com.aliexpress.aer.core.network.pojo.Result.Success) r8
            java.lang.Object r6 = r8.getData()
            com.aliexpress.aer.login.data.models.ReloginLayoutResponse r6 = (com.aliexpress.aer.login.data.models.ReloginLayoutResponse) r6
            if (r6 == 0) goto L6a
            com.aliexpress.aer.login.data.models.ReloginLayoutResponse$Result r6 = r6.getResult()
            if (r6 == 0) goto L6a
            com.aliexpress.aer.login.data.repositories.r$a$b r7 = new com.aliexpress.aer.login.data.repositories.r$a$b
            com.aliexpress.aer.login.data.repositories.c0 r6 = com.aliexpress.aer.login.data.repositories.AbstractC5705t.m23005f(r6)
            r7.<init>(r6)
            return r7
        L6a:
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r7, r3, r7)
            return r6
        L70:
            boolean r6 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r6 == 0) goto L7a
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r7, r3, r7)
            return r6
        L7a:
            boolean r6 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto L84
            com.aliexpress.aer.login.data.repositories.r$a$a$a r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$a
            r6.<init>(r7, r3, r7)
            return r6
        L84:
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r7, r3, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl.mo22845e(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5703r
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22846f(java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getReloginPhoneLayout$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getReloginPhoneLayout$1 r0 = (com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getReloginPhoneLayout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getReloginPhoneLayout$1 r0 = new com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getReloginPhoneLayout$1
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
            zg.a r8 = r5.f19338a
            gk.j0 r2 = new gk.j0
            com.aliexpress.aer.login.data.models.ReloginLayoutBody r4 = new com.aliexpress.aer.login.data.models.ReloginLayoutBody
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
            if (r6 == 0) goto L70
            com.aliexpress.aer.core.network.pojo.Result$Success r8 = (com.aliexpress.aer.core.network.pojo.Result.Success) r8
            java.lang.Object r6 = r8.getData()
            com.aliexpress.aer.login.data.models.ReloginLayoutResponse r6 = (com.aliexpress.aer.login.data.models.ReloginLayoutResponse) r6
            if (r6 == 0) goto L6a
            com.aliexpress.aer.login.data.models.ReloginLayoutResponse$Result r6 = r6.getResult()
            if (r6 == 0) goto L6a
            com.aliexpress.aer.login.data.repositories.r$a$b r7 = new com.aliexpress.aer.login.data.repositories.r$a$b
            com.aliexpress.aer.login.data.repositories.c0 r6 = com.aliexpress.aer.login.data.repositories.AbstractC5705t.m23005f(r6)
            r7.<init>(r6)
            return r7
        L6a:
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r7, r3, r7)
            return r6
        L70:
            boolean r6 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r6 == 0) goto L7a
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r7, r3, r7)
            return r6
        L7a:
            boolean r6 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto L84
            com.aliexpress.aer.login.data.repositories.r$a$a$a r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$a
            r6.<init>(r7, r3, r7)
            return r6
        L84:
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r7, r3, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl.mo22846f(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5703r
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22847g(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getCreateAccountLayout$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getCreateAccountLayout$1 r0 = (com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getCreateAccountLayout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getCreateAccountLayout$1 r0 = new com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getCreateAccountLayout$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            zg.a r6 = r5.f19338a
            gk.q r2 = new gk.q
            java.lang.Object r4 = new java.lang.Object
            r4.<init>()
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r6 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r6, r2, r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            com.aliexpress.aer.core.network.pojo.Result r6 = (com.aliexpress.aer.core.network.pojo.Result) r6
            boolean r0 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            r1 = 0
            if (r0 == 0) goto L70
            com.aliexpress.aer.core.network.pojo.Result$Success r6 = (com.aliexpress.aer.core.network.pojo.Result.Success) r6
            java.lang.Object r6 = r6.getData()
            com.aliexpress.aer.login.data.models.CreateAccountLayoutResponse r6 = (com.aliexpress.aer.login.data.models.CreateAccountLayoutResponse) r6
            if (r6 == 0) goto L6a
            com.aliexpress.aer.login.data.models.CreateAccountLayoutResponse$Result r6 = r6.getResult()
            if (r6 == 0) goto L6a
            com.aliexpress.aer.login.data.repositories.r$a$b r0 = new com.aliexpress.aer.login.data.repositories.r$a$b
            com.aliexpress.aer.login.data.repositories.c0 r6 = com.aliexpress.aer.login.data.repositories.AbstractC5705t.m23000a(r6)
            r0.<init>(r6)
            return r0
        L6a:
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r1, r3, r1)
            return r6
        L70:
            boolean r0 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r0 == 0) goto L7a
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r1, r3, r1)
            return r6
        L7a:
            boolean r6 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto L84
            com.aliexpress.aer.login.data.repositories.r$a$a$a r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$a
            r6.<init>(r1, r3, r1)
            return r6
        L84:
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r1, r3, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl.mo22847g(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5703r
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22848h(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getEmailLoginLayout$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getEmailLoginLayout$1 r0 = (com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getEmailLoginLayout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getEmailLoginLayout$1 r0 = new com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl$getEmailLoginLayout$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            zg.a r7 = r5.f19338a
            gk.r r2 = new gk.r
            com.aliexpress.aer.login.data.models.EmailLoginLayoutBody r4 = new com.aliexpress.aer.login.data.models.EmailLoginLayoutBody
            r4.<init>(r6)
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r7 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r7, r2, r0)
            if (r7 != r1) goto L49
            return r1
        L49:
            com.aliexpress.aer.core.network.pojo.Result r7 = (com.aliexpress.aer.core.network.pojo.Result) r7
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            r0 = 0
            if (r6 == 0) goto L70
            com.aliexpress.aer.core.network.pojo.Result$Success r7 = (com.aliexpress.aer.core.network.pojo.Result.Success) r7
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.login.data.models.EmailLoginLayoutResponse r6 = (com.aliexpress.aer.login.data.models.EmailLoginLayoutResponse) r6
            if (r6 == 0) goto L6a
            com.aliexpress.aer.login.data.models.EmailLoginLayoutResponse$Result r6 = r6.getResult()
            if (r6 == 0) goto L6a
            com.aliexpress.aer.login.data.repositories.r$a$b r7 = new com.aliexpress.aer.login.data.repositories.r$a$b
            com.aliexpress.aer.login.data.repositories.c0 r6 = com.aliexpress.aer.login.data.repositories.AbstractC5705t.m23001b(r6)
            r7.<init>(r6)
            return r7
        L6a:
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r0, r3, r0)
            return r6
        L70:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r6 == 0) goto L7a
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r0, r3, r0)
            return r6
        L7a:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto L84
            com.aliexpress.aer.login.data.repositories.r$a$a$a r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$a
            r6.<init>(r0, r3, r0)
            return r6
        L84:
            com.aliexpress.aer.login.data.repositories.r$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.r$a$a$b
            r6.<init>(r0, r3, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LayoutRepositoryImpl.mo22848h(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
