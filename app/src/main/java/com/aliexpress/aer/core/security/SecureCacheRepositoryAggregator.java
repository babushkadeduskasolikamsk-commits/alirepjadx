package com.aliexpress.aer.core.security;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SecureCacheRepositoryAggregator implements InterfaceC5281k {

    /* renamed from: a */
    public final Base64SecureCacheRepository f18223a;

    /* renamed from: b */
    public final SecureCacheRepositoryImpl f18224b;

    public SecureCacheRepositoryAggregator(Base64SecureCacheRepository repository, SecureCacheRepositoryImpl legacyRepository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(legacyRepository, "legacyRepository");
        this.f18223a = repository;
        this.f18224b = legacyRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.core.security.InterfaceC5281k
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo21443a(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$getCacheData$3
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$getCacheData$3 r0 = (com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$getCacheData$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$getCacheData$3 r0 = new com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$getCacheData$3
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L43
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r7 = r0.L$0
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            kotlin.ResultKt.throwOnFailure(r8)
            return r7
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            java.lang.Object r7 = r0.L$0
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6c
        L43:
            java.lang.Object r7 = r0.L$0
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L4b:
            kotlin.ResultKt.throwOnFailure(r8)
            com.aliexpress.aer.core.security.Base64SecureCacheRepository r8 = r6.f18223a
            r0.L$0 = r7
            r0.label = r5
            java.lang.Object r8 = r8.mo21443a(r7, r0)
            if (r8 != r1) goto L5b
            goto L80
        L5b:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            if (r8 != 0) goto L84
            com.aliexpress.aer.core.security.SecureCacheRepositoryImpl r8 = r6.f18224b
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = r8.mo21443a(r7, r0)
            if (r8 != r1) goto L6c
            goto L80
        L6c:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            if (r8 == 0) goto L82
            boolean r2 = r8.booleanValue()
            com.aliexpress.aer.core.security.Base64SecureCacheRepository r4 = r6.f18223a
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r7 = r4.mo21447e(r7, r2, r0)
            if (r7 != r1) goto L81
        L80:
            return r1
        L81:
            return r8
        L82:
            r7 = 0
            return r7
        L84:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator.mo21443a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        if (r6.mo21444b(r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.core.security.InterfaceC5281k
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo21444b(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$clearCacheData$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$clearCacheData$1 r0 = (com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$clearCacheData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$clearCacheData$1 r0 = new com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$clearCacheData$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L64
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L38
            goto L4a
        L38:
            r6 = move-exception
            goto L50
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L38
            com.aliexpress.aer.core.security.SecureCacheRepositoryImpl r6 = r5.f18224b     // Catch: java.lang.Throwable -> L38
            r0.label = r4     // Catch: java.lang.Throwable -> L38
            java.lang.Object r6 = r6.mo21444b(r0)     // Catch: java.lang.Throwable -> L38
            if (r6 != r1) goto L4a
            goto L63
        L4a:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L38
            kotlin.Result.m74317constructorimpl(r6)     // Catch: java.lang.Throwable -> L38
            goto L59
        L50:
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            kotlin.Result.m74317constructorimpl(r6)
        L59:
            com.aliexpress.aer.core.security.Base64SecureCacheRepository r6 = r5.f18223a
            r0.label = r3
            java.lang.Object r6 = r6.mo21444b(r0)
            if (r6 != r1) goto L64
        L63:
            return r1
        L64:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator.mo21444b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        if (r9.mo21445c(r6, r7, r8, r0) == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.core.security.InterfaceC5281k
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo21445c(java.lang.String r6, java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$setCacheData$1
            if (r0 == 0) goto L13
            r0 = r9
            com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$setCacheData$1 r0 = (com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$setCacheData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$setCacheData$1 r0 = new com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$setCacheData$1
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L48
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7f
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.L$2
            r8 = r6
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r6 = r0.L$1
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L46
            goto L5e
        L46:
            r9 = move-exception
            goto L64
        L48:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlin.Result$Companion r9 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L46
            com.aliexpress.aer.core.security.SecureCacheRepositoryImpl r9 = r5.f18224b     // Catch: java.lang.Throwable -> L46
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L46
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L46
            r0.L$2 = r8     // Catch: java.lang.Throwable -> L46
            r0.label = r4     // Catch: java.lang.Throwable -> L46
            java.lang.Object r9 = r9.mo21445c(r6, r7, r8, r0)     // Catch: java.lang.Throwable -> L46
            if (r9 != r1) goto L5e
            goto L7e
        L5e:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L46
            kotlin.Result.m74317constructorimpl(r9)     // Catch: java.lang.Throwable -> L46
            goto L6d
        L64:
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            kotlin.Result.m74317constructorimpl(r9)
        L6d:
            com.aliexpress.aer.core.security.Base64SecureCacheRepository r9 = r5.f18223a
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.label = r3
            java.lang.Object r6 = r9.mo21445c(r6, r7, r8, r0)
            if (r6 != r1) goto L7f
        L7e:
            return r1
        L7f:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator.mo21445c(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.core.security.InterfaceC5281k
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo21446d(java.lang.String r8, java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$getCacheData$1
            if (r0 == 0) goto L13
            r0 = r10
            com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$getCacheData$1 r0 = (com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$getCacheData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$getCacheData$1 r0 = new com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$getCacheData$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L54
            if (r2 == r5) goto L47
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r8 = r0.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.throwOnFailure(r10)
            return r8
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            java.lang.Object r8 = r0.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r0.L$0
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7c
        L47:
            java.lang.Object r8 = r0.L$1
            r9 = r8
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r0.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L66
        L54:
            kotlin.ResultKt.throwOnFailure(r10)
            com.aliexpress.aer.core.security.Base64SecureCacheRepository r10 = r7.f18223a
            r0.L$0 = r8
            r0.L$1 = r9
            r0.label = r5
            java.lang.Object r10 = r10.mo21446d(r8, r9, r0)
            if (r10 != r1) goto L66
            goto L8f
        L66:
            java.lang.String r10 = (java.lang.String) r10
            if (r10 != 0) goto L92
            com.aliexpress.aer.core.security.SecureCacheRepositoryImpl r10 = r7.f18224b
            r0.L$0 = r8
            r0.L$1 = r9
            r0.label = r4
            java.lang.Object r10 = r10.mo21446d(r8, r9, r0)
            if (r10 != r1) goto L79
            goto L8f
        L79:
            r6 = r9
            r9 = r8
            r8 = r6
        L7c:
            java.lang.String r10 = (java.lang.String) r10
            r2 = 0
            if (r10 == 0) goto L91
            com.aliexpress.aer.core.security.Base64SecureCacheRepository r4 = r7.f18223a
            r0.L$0 = r10
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r8 = r4.mo21445c(r9, r10, r8, r0)
            if (r8 != r1) goto L90
        L8f:
            return r1
        L90:
            return r10
        L91:
            return r2
        L92:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator.mo21446d(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
    
        if (r8.mo21447e(r6, r7, r0) == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.core.security.InterfaceC5281k
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo21447e(java.lang.String r6, boolean r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$setCacheData$3
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$setCacheData$3 r0 = (com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$setCacheData$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$setCacheData$3 r0 = new com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator$setCacheData$3
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r8)
            goto L71
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            boolean r7 = r0.Z$0
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L3e
            goto L54
        L3e:
            r8 = move-exception
            goto L5a
        L40:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.Result$Companion r8 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L3e
            com.aliexpress.aer.core.security.SecureCacheRepositoryImpl r8 = r5.f18224b     // Catch: java.lang.Throwable -> L3e
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L3e
            r0.Z$0 = r7     // Catch: java.lang.Throwable -> L3e
            r0.label = r4     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r8 = r8.mo21447e(r6, r7, r0)     // Catch: java.lang.Throwable -> L3e
            if (r8 != r1) goto L54
            goto L70
        L54:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3e
            kotlin.Result.m74317constructorimpl(r8)     // Catch: java.lang.Throwable -> L3e
            goto L63
        L5a:
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            kotlin.Result.m74317constructorimpl(r8)
        L63:
            com.aliexpress.aer.core.security.Base64SecureCacheRepository r8 = r5.f18223a
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r6 = r8.mo21447e(r6, r7, r0)
            if (r6 != r1) goto L71
        L70:
            return r1
        L71:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.security.SecureCacheRepositoryAggregator.mo21447e(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
