package com.aliexpress.aer.login.data.repositories;

import android.content.Context;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class LoginBySocialRepositoryImpl implements InterfaceC5710y {

    /* renamed from: a */
    public final Context f19346a;

    /* renamed from: b */
    public final InterfaceC23407a f19347b;

    public LoginBySocialRepositoryImpl(Context context, InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19346a = context;
        this.f19347b = networkClient;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0083, code lost:
    
        if (r2 == r4) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0168, code lost:
    
        if (r2 == r4) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0182, code lost:
    
        if (r2 == r4) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a8 A[RETURN] */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5710y
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22856a(com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo r18, java.lang.String r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl.mo22856a(com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5710y
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22857b(kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl.mo22857b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5710y
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22858c(kotlin.coroutines.Continuation r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$register$2
            if (r0 == 0) goto L13
            r0 = r10
            com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$register$2 r0 = (com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$register$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$register$2 r0 = new com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$register$2
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r10)
            goto L5c
        L2a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L32:
            kotlin.ResultKt.throwOnFailure(r10)
            zg.a r10 = r9.f19347b
            gk.e r2 = new gk.e
            com.aliexpress.aer.login.data.models.ActionRegisterBody r5 = new com.aliexpress.aer.login.data.models.ActionRegisterBody
            com.aliexpress.aer.login.tools.utils.b r6 = com.aliexpress.aer.login.tools.utils.C5789b.f19857a
            j$.util.concurrent.ConcurrentHashMap r6 = r6.m23356a()
            java.lang.String r6 = com.aliexpress.aer.login.tools.utils.AbstractC5790c.m23364d(r6, r4, r3, r4)
            com.aliexpress.aer.login.data.models.Environment$a r7 = com.aliexpress.aer.login.data.models.Environment.INSTANCE
            android.content.Context r8 = r9.f19346a
            com.aliexpress.aer.login.data.models.Environment r7 = r7.m22723a(r8)
            r5.<init>(r6, r7)
            r2.<init>(r5)
            r0.label = r3
            java.lang.Object r10 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r10, r2, r0)
            if (r10 != r1) goto L5c
            return r1
        L5c:
            com.aliexpress.aer.core.network.pojo.Result r10 = (com.aliexpress.aer.core.network.pojo.Result) r10
            boolean r0 = r10 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r0 == 0) goto La9
            com.aliexpress.aer.core.network.pojo.Result$Success r10 = (com.aliexpress.aer.core.network.pojo.Result.Success) r10
            java.lang.Object r0 = r10.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r0 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r0
            if (r0 == 0) goto L71
            java.lang.String r0 = r0.getCode()
            goto L72
        L71:
            r0 = r4
        L72:
            java.lang.String r1 = "OK"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L8a
            java.lang.Object r10 = r10.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r10 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r10
            if (r10 == 0) goto L87
            com.aliexpress.aer.login.data.repositories.y$a$c r10 = com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a.c.f19530a
            if (r10 == 0) goto L87
            return r10
        L87:
            com.aliexpress.aer.login.data.repositories.y$a$e r10 = com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a.e.f19532a
            return r10
        L8a:
            java.lang.Object r0 = r10.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r0 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r0
            if (r0 == 0) goto L97
            java.lang.String r0 = r0.getCode()
            goto L98
        L97:
            r0 = r4
        L98:
            java.lang.Object r10 = r10.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r10 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r10
            if (r10 == 0) goto La4
            java.lang.String r4 = r10.getMessage()
        La4:
            com.aliexpress.aer.login.data.repositories.y$a r10 = r9.m22863j(r0, r4)
            return r10
        La9:
            boolean r0 = r10 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r0 == 0) goto Lb0
            com.aliexpress.aer.login.data.repositories.y$a$e r10 = com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a.e.f19532a
            return r10
        Lb0:
            boolean r10 = r10 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r10 == 0) goto Lbb
            com.aliexpress.aer.login.data.repositories.y$a$f r10 = new com.aliexpress.aer.login.data.repositories.y$a$f
            r0 = 3
            r10.<init>(r4, r4, r0, r4)
            return r10
        Lbb:
            com.aliexpress.aer.login.data.repositories.y$a$d r10 = com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a.d.f19531a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl.mo22858c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5710y
    /* renamed from: d */
    public Object mo22859d(String str, Continuation continuation) {
        return m22865l(str, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5710y
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22860e(kotlin.coroutines.Continuation r8) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl.mo22860e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5710y
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22861f(long r8, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$bindSuggest$1
            if (r0 == 0) goto L13
            r0 = r10
            com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$bindSuggest$1 r0 = (com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$bindSuggest$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$bindSuggest$1 r0 = new com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$bindSuggest$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r10)
            goto L54
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            kotlin.ResultKt.throwOnFailure(r10)
            zg.a r10 = r7.f19347b
            gk.h r2 = new gk.h
            com.aliexpress.aer.login.data.models.ActionSuggestBindSuggestBody r5 = new com.aliexpress.aer.login.data.models.ActionSuggestBindSuggestBody
            com.aliexpress.aer.login.tools.utils.b r6 = com.aliexpress.aer.login.tools.utils.C5789b.f19857a
            j$.util.concurrent.ConcurrentHashMap r6 = r6.m23356a()
            java.lang.String r6 = com.aliexpress.aer.login.tools.utils.AbstractC5790c.m23364d(r6, r4, r3, r4)
            r5.<init>(r6, r8)
            r2.<init>(r5)
            r0.label = r3
            java.lang.Object r10 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r10, r2, r0)
            if (r10 != r1) goto L54
            return r1
        L54:
            com.aliexpress.aer.core.network.pojo.Result r10 = (com.aliexpress.aer.core.network.pojo.Result) r10
            boolean r8 = r10 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r8 == 0) goto L94
            com.aliexpress.aer.core.network.pojo.Result$Success r10 = (com.aliexpress.aer.core.network.pojo.Result.Success) r10
            java.lang.Object r8 = r10.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r8 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r8
            if (r8 == 0) goto L69
            java.lang.String r8 = r8.getCode()
            goto L6a
        L69:
            r8 = r4
        L6a:
            java.lang.String r9 = "OK"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
            if (r8 == 0) goto L75
            com.aliexpress.aer.login.data.repositories.y$a$c r8 = com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a.c.f19530a
            return r8
        L75:
            java.lang.Object r8 = r10.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r8 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r8
            if (r8 == 0) goto L82
            java.lang.String r8 = r8.getCode()
            goto L83
        L82:
            r8 = r4
        L83:
            java.lang.Object r9 = r10.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r9 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r9
            if (r9 == 0) goto L8f
            java.lang.String r4 = r9.getMessage()
        L8f:
            com.aliexpress.aer.login.data.repositories.y$a r8 = r7.m22863j(r8, r4)
            return r8
        L94:
            boolean r8 = r10 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r8 == 0) goto Lba
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r10 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r10
            java.lang.Object r8 = r10.getError()
            boolean r9 = r8 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r9 == 0) goto La5
            r4 = r8
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r4 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r4
        La5:
            if (r4 == 0) goto Lb7
            java.lang.String r8 = r4.getCode()
            java.lang.String r9 = r4.getMessage()
            com.aliexpress.aer.login.data.repositories.y$a r8 = r7.m22863j(r8, r9)
            if (r8 != 0) goto Lb6
            goto Lb7
        Lb6:
            return r8
        Lb7:
            com.aliexpress.aer.login.data.repositories.y$a$d r8 = com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a.d.f19531a
            return r8
        Lba:
            boolean r8 = r10 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r8 == 0) goto Lc5
            com.aliexpress.aer.login.data.repositories.y$a$f r8 = new com.aliexpress.aer.login.data.repositories.y$a$f
            r9 = 3
            r8.<init>(r4, r4, r9, r4)
            return r8
        Lc5:
            com.aliexpress.aer.login.data.repositories.y$a$d r8 = com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a.d.f19531a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl.mo22861f(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5710y
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22862g(kotlin.coroutines.Continuation r8) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl.mo22862g(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a m22863j(java.lang.String r9, java.lang.String r10) {
        /*
            r8 = this;
            if (r9 == 0) goto Le
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r9)
            if (r0 == 0) goto Le
            int r0 = r0.intValue()
            r2 = r0
            goto L12
        Le:
            r0 = 400(0x190, float:5.6E-43)
            r2 = 400(0x190, float:5.6E-43)
        L12:
            if (r9 == 0) goto L1c
            int r0 = r9.hashCode()
            r1 = 0
            switch(r0) {
                case -1450454080: goto L72;
                case -953334800: goto L60;
                case -500007238: goto L4b;
                case -20423734: goto L3c;
                case 208933730: goto L2d;
                case 1310804192: goto L1e;
                default: goto L1c;
            }
        L1c:
            r3 = r10
            goto L82
        L1e:
            java.lang.String r0 = "ACCOUNT_STATUS_RUBBISH"
            boolean r9 = r9.equals(r0)
            if (r9 != 0) goto L27
            goto L1c
        L27:
            com.aliexpress.aer.login.data.repositories.y$a$a$a r9 = new com.aliexpress.aer.login.data.repositories.y$a$a$a
            r9.<init>(r1)
            return r9
        L2d:
            java.lang.String r0 = "ACCOUNT_STATUS_STOLEN"
            boolean r9 = r9.equals(r0)
            if (r9 != 0) goto L36
            goto L1c
        L36:
            com.aliexpress.aer.login.data.repositories.y$a$a$b r9 = new com.aliexpress.aer.login.data.repositories.y$a$a$b
            r9.<init>(r1)
            return r9
        L3c:
            java.lang.String r0 = "INVALID_SNS_TOKEN"
            boolean r9 = r9.equals(r0)
            if (r9 != 0) goto L45
            goto L1c
        L45:
            com.aliexpress.aer.login.data.repositories.y$a$b$a r9 = new com.aliexpress.aer.login.data.repositories.y$a$b$a
            r9.<init>(r2, r10)
            return r9
        L4b:
            java.lang.String r0 = "SNS_BIND_REQUIRED"
            boolean r9 = r9.equals(r0)
            if (r9 != 0) goto L54
            goto L1c
        L54:
            com.aliexpress.aer.login.data.repositories.y$a$b$d r1 = new com.aliexpress.aer.login.data.repositories.y$a$b$d
            r6 = 12
            r7 = 0
            r4 = 0
            r5 = 0
            r3 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        L60:
            r3 = r10
            java.lang.String r10 = "NOT_AER_ACCOUNT"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L6a
            goto L82
        L6a:
            com.aliexpress.aer.login.data.repositories.y$a$b$c r9 = new com.aliexpress.aer.login.data.repositories.y$a$b$c
            r10 = 0
            r0 = 3
            r9.<init>(r10, r1, r0, r1)
            return r9
        L72:
            r3 = r10
            java.lang.String r10 = "INVALID_SNS_USER_ID"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L7c
            goto L82
        L7c:
            com.aliexpress.aer.login.data.repositories.y$a$b$b r9 = new com.aliexpress.aer.login.data.repositories.y$a$b$b
            r9.<init>(r2, r3)
            return r9
        L82:
            com.aliexpress.aer.login.data.repositories.y$a$b$e r9 = new com.aliexpress.aer.login.data.repositories.y$a$b$e
            r9.<init>(r2, r3)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl.m22863j(java.lang.String, java.lang.String):com.aliexpress.aer.login.data.repositories.y$a");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m22864k(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$handleLogin$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$handleLogin$1 r0 = (com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$handleLogin$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$handleLogin$1 r0 = new com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$handleLogin$1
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
            zg.a r7 = r5.f19347b
            gk.z r2 = new gk.z
            com.aliexpress.aer.login.data.models.FlowSessionIdRequestBody r4 = new com.aliexpress.aer.login.data.models.FlowSessionIdRequestBody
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
            if (r6 == 0) goto L85
            com.aliexpress.aer.core.network.pojo.Result$Success r7 = (com.aliexpress.aer.core.network.pojo.Result.Success) r7
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.login.data.models.TokenDataResult r6 = (com.aliexpress.aer.login.data.models.TokenDataResult) r6
            if (r6 == 0) goto L66
            com.aliexpress.aer.login.data.models.TokenDataResult$Result r6 = r6.getResult()
            if (r6 == 0) goto L66
            com.aliexpress.aer.login.data.repositories.y$a$g r7 = new com.aliexpress.aer.login.data.repositories.y$a$g
            r7.<init>(r6)
            return r7
        L66:
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.login.data.models.TokenDataResult r6 = (com.aliexpress.aer.login.data.models.TokenDataResult) r6
            if (r6 == 0) goto L73
            java.lang.String r6 = r6.getCode()
            goto L74
        L73:
            r6 = r0
        L74:
            java.lang.Object r7 = r7.getData()
            com.aliexpress.aer.login.data.models.TokenDataResult r7 = (com.aliexpress.aer.login.data.models.TokenDataResult) r7
            if (r7 == 0) goto L80
            java.lang.String r0 = r7.getMessage()
        L80:
            com.aliexpress.aer.login.data.repositories.y$a r6 = r5.m22863j(r6, r0)
            return r6
        L85:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r6 == 0) goto Lab
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r7 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r7
            java.lang.Object r6 = r7.getError()
            boolean r7 = r6 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r7 == 0) goto L96
            r0 = r6
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r0 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r0
        L96:
            if (r0 == 0) goto La8
            java.lang.String r6 = r0.getCode()
            java.lang.String r7 = r0.getMessage()
            com.aliexpress.aer.login.data.repositories.y$a r6 = r5.m22863j(r6, r7)
            if (r6 != 0) goto La7
            goto La8
        La7:
            return r6
        La8:
            com.aliexpress.aer.login.data.repositories.y$a$d r6 = com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a.d.f19531a
            return r6
        Lab:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto Lb6
            com.aliexpress.aer.login.data.repositories.y$a$f r6 = new com.aliexpress.aer.login.data.repositories.y$a$f
            r7 = 3
            r6.<init>(r0, r0, r7, r0)
            return r6
        Lb6:
            com.aliexpress.aer.login.data.repositories.y$a$d r6 = com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a.d.f19531a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl.m22864k(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m22865l(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$handleRegister$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$handleRegister$1 r0 = (com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$handleRegister$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$handleRegister$1 r0 = new com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl$handleRegister$1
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
            zg.a r7 = r5.f19347b
            gk.a0 r2 = new gk.a0
            com.aliexpress.aer.login.data.models.FlowSessionIdRequestBody r4 = new com.aliexpress.aer.login.data.models.FlowSessionIdRequestBody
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
            if (r6 == 0) goto L85
            com.aliexpress.aer.core.network.pojo.Result$Success r7 = (com.aliexpress.aer.core.network.pojo.Result.Success) r7
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.login.data.models.TokenDataResult r6 = (com.aliexpress.aer.login.data.models.TokenDataResult) r6
            if (r6 == 0) goto L66
            com.aliexpress.aer.login.data.models.TokenDataResult$Result r6 = r6.getResult()
            if (r6 == 0) goto L66
            com.aliexpress.aer.login.data.repositories.y$a$g r7 = new com.aliexpress.aer.login.data.repositories.y$a$g
            r7.<init>(r6)
            return r7
        L66:
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.login.data.models.TokenDataResult r6 = (com.aliexpress.aer.login.data.models.TokenDataResult) r6
            if (r6 == 0) goto L73
            java.lang.String r6 = r6.getCode()
            goto L74
        L73:
            r6 = r0
        L74:
            java.lang.Object r7 = r7.getData()
            com.aliexpress.aer.login.data.models.TokenDataResult r7 = (com.aliexpress.aer.login.data.models.TokenDataResult) r7
            if (r7 == 0) goto L80
            java.lang.String r0 = r7.getMessage()
        L80:
            com.aliexpress.aer.login.data.repositories.y$a r6 = r5.m22863j(r6, r0)
            return r6
        L85:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r6 == 0) goto Lab
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r7 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r7
            java.lang.Object r6 = r7.getError()
            boolean r7 = r6 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r7 == 0) goto L96
            r0 = r6
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r0 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r0
        L96:
            if (r0 == 0) goto La8
            java.lang.String r6 = r0.getCode()
            java.lang.String r7 = r0.getMessage()
            com.aliexpress.aer.login.data.repositories.y$a r6 = r5.m22863j(r6, r7)
            if (r6 != 0) goto La7
            goto La8
        La7:
            return r6
        La8:
            com.aliexpress.aer.login.data.repositories.y$a$d r6 = com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a.d.f19531a
            return r6
        Lab:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto Lb6
            com.aliexpress.aer.login.data.repositories.y$a$f r6 = new com.aliexpress.aer.login.data.repositories.y$a$f
            r7 = 3
            r6.<init>(r0, r0, r7, r0)
            return r6
        Lb6:
            com.aliexpress.aer.login.data.repositories.y$a$d r6 = com.aliexpress.aer.login.data.repositories.InterfaceC5710y.a.d.f19531a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl.m22865l(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
