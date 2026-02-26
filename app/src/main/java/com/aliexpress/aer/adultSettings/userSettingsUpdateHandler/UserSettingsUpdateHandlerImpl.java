package com.aliexpress.aer.adultSettings.userSettingsUpdateHandler;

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
public final class UserSettingsUpdateHandlerImpl implements InterfaceC4583c {

    /* renamed from: a */
    public final InterfaceC23407a f16656a;

    /* renamed from: com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerImpl$a */
    public static final class C4580a extends AbstractC14850c {

        /* renamed from: f */
        public static final a f16657f = new a(null);

        /* renamed from: d */
        public final Class f16658d;

        /* renamed from: e */
        public final Task f16659e;

        /* renamed from: com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerImpl$a$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
            }
        }

        /* renamed from: com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerImpl$a$b */
        public static final class b implements Function1 {

            /* renamed from: com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerImpl$a$b$a */
            public static final class a implements Function0 {
                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "aer-jsonapi/bx/account/v1/app/user-settings/update";
                }
            }

            /* renamed from: a */
            public final void m19185a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.path(new a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m19185a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        public C4580a(UserSettingsUpdateHandlerRequestData body) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.f16658d = UserSettingsUpdateHandlerResponseData.class;
            this.f16659e = AbstractC20196j.m64681f(this, body);
            m52098a(new b());
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Class getResponseClass() {
            return this.f16658d;
        }

        @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
        public Task getTask() {
            return this.f16659e;
        }
    }

    public UserSettingsUpdateHandlerImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f16656a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.InterfaceC4583c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19184a(com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerRequestData r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerImpl$execute$1 r0 = (com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerImpl$execute$1 r0 = new com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerImpl$execute$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L7c
            goto L44
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            zg.a r6 = r4.f16656a     // Catch: java.lang.Exception -> L7c
            com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerImpl$a r2 = new com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerImpl$a     // Catch: java.lang.Exception -> L7c
            r2.<init>(r5)     // Catch: java.lang.Exception -> L7c
            r0.label = r3     // Catch: java.lang.Exception -> L7c
            java.lang.Object r6 = r6.mo15941b(r2, r0)     // Catch: java.lang.Exception -> L7c
            if (r6 != r1) goto L44
            return r1
        L44:
            com.aliexpress.aer.core.network.pojo.Response r6 = (com.aliexpress.aer.core.network.pojo.Response) r6     // Catch: java.lang.Exception -> L7c
            com.aliexpress.aer.core.network.pojo.Result r5 = r6.getResult()     // Catch: java.lang.Exception -> L7c
            boolean r0 = r5 instanceof com.aliexpress.aer.core.network.pojo.Result.Success     // Catch: java.lang.Exception -> L7c
            if (r0 == 0) goto L68
            com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.b r5 = new com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.b     // Catch: java.lang.Exception -> L7c
            com.aliexpress.aer.core.network.pojo.Result r6 = r6.getResult()     // Catch: java.lang.Exception -> L7c
            java.lang.String r0 = "null cannot be cast to non-null type com.aliexpress.aer.core.network.pojo.Result.Success<com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerResponseData>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)     // Catch: java.lang.Exception -> L7c
            com.aliexpress.aer.core.network.pojo.Result$Success r6 = (com.aliexpress.aer.core.network.pojo.Result.Success) r6     // Catch: java.lang.Exception -> L7c
            java.lang.Object r6 = r6.getData()     // Catch: java.lang.Exception -> L7c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)     // Catch: java.lang.Exception -> L7c
            com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerResponseData r6 = (com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerResponseData) r6     // Catch: java.lang.Exception -> L7c
            r5.<init>(r6)     // Catch: java.lang.Exception -> L7c
            return r5
        L68:
            boolean r6 = r5 instanceof com.aliexpress.aer.core.network.pojo.Result.Error     // Catch: java.lang.Exception -> L7c
            if (r6 == 0) goto L6f
            com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.a r5 = com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.C4581a.f16660a     // Catch: java.lang.Exception -> L7c
            return r5
        L6f:
            boolean r5 = r5 instanceof com.aliexpress.aer.core.network.pojo.Result.Other     // Catch: java.lang.Exception -> L7c
            if (r5 == 0) goto L76
            com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.a r5 = com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.C4581a.f16660a     // Catch: java.lang.Exception -> L7c
            return r5
        L76:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Exception -> L7c
            r5.<init>()     // Catch: java.lang.Exception -> L7c
            throw r5     // Catch: java.lang.Exception -> L7c
        L7c:
            com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.a r5 = com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.C4581a.f16660a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerImpl.mo19184a(com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerRequestData, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
