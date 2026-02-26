package com.aliexpress.aer.adultSettings.getAdultInfoHandler;

import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import gh.AbstractC14850c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;
import ph.AbstractC20196j;

/* loaded from: classes4.dex */
public final class UserSettingsGetAdultInfoHandlerImpl implements InterfaceC4574a {

    /* renamed from: a */
    public final InterfaceC23407a f16639a;

    /* renamed from: com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerImpl$a */
    public static final class C4573a extends AbstractC14850c {

        /* renamed from: f */
        public static final a f16640f = new a(null);

        /* renamed from: d */
        public final Class f16641d = UserSettingsGetAdultInfoHandlerResponseData.class;

        /* renamed from: e */
        public final Task f16642e = AbstractC20196j.m64681f(this, Unit.INSTANCE);

        /* renamed from: com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerImpl$a$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
            }
        }

        /* renamed from: com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerImpl$a$b */
        public static final class b implements Function1 {

            /* renamed from: com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerImpl$a$b$a */
            public static final class a implements Function0 {
                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "aer-jsonapi/bx/account/v1/app/user-settings/get-adult-info";
                }
            }

            /* renamed from: a */
            public final void m19167a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.path(new a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m19167a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        public C4573a() {
            m52098a(new b());
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Class getResponseClass() {
            return this.f16641d;
        }

        @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
        public Task getTask() {
            return this.f16642e;
        }
    }

    public UserSettingsGetAdultInfoHandlerImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f16639a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.adultSettings.getAdultInfoHandler.InterfaceC4574a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19166a(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerImpl$execute$1 r0 = (com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerImpl$execute$1 r0 = new com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerImpl$execute$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L7c
            goto L44
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            zg.a r5 = r4.f16639a     // Catch: java.lang.Exception -> L7c
            com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerImpl$a r2 = new com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerImpl$a     // Catch: java.lang.Exception -> L7c
            r2.<init>()     // Catch: java.lang.Exception -> L7c
            r0.label = r3     // Catch: java.lang.Exception -> L7c
            java.lang.Object r5 = r5.mo15941b(r2, r0)     // Catch: java.lang.Exception -> L7c
            if (r5 != r1) goto L44
            return r1
        L44:
            com.aliexpress.aer.core.network.pojo.Response r5 = (com.aliexpress.aer.core.network.pojo.Response) r5     // Catch: java.lang.Exception -> L7c
            com.aliexpress.aer.core.network.pojo.Result r0 = r5.getResult()     // Catch: java.lang.Exception -> L7c
            boolean r1 = r0 instanceof com.aliexpress.aer.core.network.pojo.Result.Success     // Catch: java.lang.Exception -> L7c
            if (r1 == 0) goto L68
            com.aliexpress.aer.adultSettings.getAdultInfoHandler.a$a$b r0 = new com.aliexpress.aer.adultSettings.getAdultInfoHandler.a$a$b     // Catch: java.lang.Exception -> L7c
            com.aliexpress.aer.core.network.pojo.Result r5 = r5.getResult()     // Catch: java.lang.Exception -> L7c
            java.lang.String r1 = "null cannot be cast to non-null type com.aliexpress.aer.core.network.pojo.Result.Success<com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerResponseData>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r1)     // Catch: java.lang.Exception -> L7c
            com.aliexpress.aer.core.network.pojo.Result$Success r5 = (com.aliexpress.aer.core.network.pojo.Result.Success) r5     // Catch: java.lang.Exception -> L7c
            java.lang.Object r5 = r5.getData()     // Catch: java.lang.Exception -> L7c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: java.lang.Exception -> L7c
            com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerResponseData r5 = (com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerResponseData) r5     // Catch: java.lang.Exception -> L7c
            r0.<init>(r5)     // Catch: java.lang.Exception -> L7c
            return r0
        L68:
            boolean r5 = r0 instanceof com.aliexpress.aer.core.network.pojo.Result.Error     // Catch: java.lang.Exception -> L7c
            if (r5 == 0) goto L6f
            com.aliexpress.aer.adultSettings.getAdultInfoHandler.a$a$a r5 = com.aliexpress.aer.adultSettings.getAdultInfoHandler.InterfaceC4574a.a.C23539a.f16643a     // Catch: java.lang.Exception -> L7c
            return r5
        L6f:
            boolean r5 = r0 instanceof com.aliexpress.aer.core.network.pojo.Result.Other     // Catch: java.lang.Exception -> L7c
            if (r5 == 0) goto L76
            com.aliexpress.aer.adultSettings.getAdultInfoHandler.a$a$a r5 = com.aliexpress.aer.adultSettings.getAdultInfoHandler.InterfaceC4574a.a.C23539a.f16643a     // Catch: java.lang.Exception -> L7c
            return r5
        L76:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Exception -> L7c
            r5.<init>()     // Catch: java.lang.Exception -> L7c
            throw r5     // Catch: java.lang.Exception -> L7c
        L7c:
            com.aliexpress.aer.adultSettings.getAdultInfoHandler.a$a$a r5 = com.aliexpress.aer.adultSettings.getAdultInfoHandler.InterfaceC4574a.a.C23539a.f16643a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerImpl.mo19166a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
