package com.google.firebase.sessions;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes5.dex */
public final class InstallationId {

    /* renamed from: c */
    public static final Companion f36883c = new Companion(null);

    /* renamed from: a */
    public final String f36884a;

    /* renamed from: b */
    public final String f36885b;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
        
            if (r9 == r1) goto L29;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, l40.g] */
        /* JADX WARN: Type inference failed for: r8v1 */
        /* JADX WARN: Type inference failed for: r8v14 */
        /* JADX WARN: Type inference failed for: r8v15 */
        /* JADX WARN: Type inference failed for: r8v16 */
        /* JADX WARN: Type inference failed for: r8v17 */
        /* JADX WARN: Type inference failed for: r8v2 */
        /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r8v6 */
        /* JADX WARN: Type inference failed for: r8v7 */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object m44353a(l40.InterfaceC18858g r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.google.firebase.sessions.InstallationId$Companion$create$1
                if (r0 == 0) goto L13
                r0 = r9
                com.google.firebase.sessions.InstallationId$Companion$create$1 r0 = (com.google.firebase.sessions.InstallationId$Companion$create$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.google.firebase.sessions.InstallationId$Companion$create$1 r0 = new com.google.firebase.sessions.InstallationId$Companion$create$1
                r0.<init>(r7, r9)
            L18:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                java.lang.String r3 = ""
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L42
                if (r2 == r5) goto L3a
                if (r2 != r4) goto L32
                java.lang.Object r8 = r0.L$0
                java.lang.String r8 = (java.lang.String) r8
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L87
                goto L7f
            L32:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3a:
                java.lang.Object r8 = r0.L$0
                l40.g r8 = (l40.InterfaceC18858g) r8
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L69
                goto L5a
            L42:
                kotlin.ResultKt.throwOnFailure(r9)
                r9 = 0
                com.google.android.gms.tasks.Task r9 = r8.mo43530a(r9)     // Catch: java.lang.Exception -> L69
                java.lang.String r2 = "firebaseInstallations.getToken(false)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r2)     // Catch: java.lang.Exception -> L69
                r0.L$0 = r8     // Catch: java.lang.Exception -> L69
                r0.label = r5     // Catch: java.lang.Exception -> L69
                java.lang.Object r9 = na0.AbstractC19414b.m62228a(r9, r0)     // Catch: java.lang.Exception -> L69
                if (r9 != r1) goto L5a
                goto L7e
            L5a:
                l40.k r9 = (l40.AbstractC18862k) r9     // Catch: java.lang.Exception -> L69
                java.lang.String r9 = r9.mo60579b()     // Catch: java.lang.Exception -> L69
                java.lang.String r2 = "{\n          firebaseInst…).await().token\n        }"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r2)     // Catch: java.lang.Exception -> L69
                r6 = r9
                r9 = r8
                r8 = r6
                goto L6b
            L69:
                r9 = r8
                r8 = r3
            L6b:
                com.google.android.gms.tasks.Task r9 = r9.getId()     // Catch: java.lang.Exception -> L87
                java.lang.String r2 = "firebaseInstallations.id"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r2)     // Catch: java.lang.Exception -> L87
                r0.L$0 = r8     // Catch: java.lang.Exception -> L87
                r0.label = r4     // Catch: java.lang.Exception -> L87
                java.lang.Object r9 = na0.AbstractC19414b.m62228a(r9, r0)     // Catch: java.lang.Exception -> L87
                if (r9 != r1) goto L7f
            L7e:
                return r1
            L7f:
                java.lang.String r0 = "{\n          firebaseInst…ions.id.await()\n        }"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)     // Catch: java.lang.Exception -> L87
                java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Exception -> L87
                r3 = r9
            L87:
                com.google.firebase.sessions.InstallationId r9 = new com.google.firebase.sessions.InstallationId
                r0 = 0
                r9.<init>(r3, r8, r0)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.InstallationId.Companion.m44353a(l40.g, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public Companion() {
        }
    }

    public /* synthetic */ InstallationId(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    /* renamed from: a */
    public final String m44351a() {
        return this.f36885b;
    }

    /* renamed from: b */
    public final String m44352b() {
        return this.f36884a;
    }

    public InstallationId(String str, String str2) {
        this.f36884a = str;
        this.f36885b = str2;
    }
}
