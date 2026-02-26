package com.aliexpress.aer.webview.domain.bridge;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class LoginEventHandler implements InterfaceC7519d {

    /* renamed from: c */
    public static final C7508a f23305c = new C7508a(null);

    /* renamed from: a */
    public final Function1 f23306a;

    /* renamed from: b */
    public final String f23307b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/webview/domain/bridge/LoginEventHandler$LoginResult;", "", "<init>", "(Ljava/lang/String;I)V", "LOGGED", "CANCELED", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class LoginResult {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LoginResult[] $VALUES;
        public static final LoginResult LOGGED = new LoginResult("LOGGED", 0);
        public static final LoginResult CANCELED = new LoginResult("CANCELED", 1);

        private static final /* synthetic */ LoginResult[] $values() {
            return new LoginResult[]{LOGGED, CANCELED};
        }

        static {
            LoginResult[] loginResultArr$values = $values();
            $VALUES = loginResultArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(loginResultArr$values);
        }

        private LoginResult(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<LoginResult> getEntries() {
            return $ENTRIES;
        }

        public static LoginResult valueOf(String str) {
            return (LoginResult) Enum.valueOf(LoginResult.class, str);
        }

        public static LoginResult[] values() {
            return (LoginResult[]) $VALUES.clone();
        }
    }

    /* renamed from: com.aliexpress.aer.webview.domain.bridge.LoginEventHandler$a */
    public static final class C7508a {
        public /* synthetic */ C7508a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7508a() {
        }
    }

    /* renamed from: com.aliexpress.aer.webview.domain.bridge.LoginEventHandler$b */
    public /* synthetic */ class C7509b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f23308a;

        static {
            int[] iArr = new int[LoginResult.values().length];
            try {
                iArr[LoginResult.LOGGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoginResult.CANCELED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f23308a = iArr;
        }
    }

    public LoginEventHandler(Function1 onLoginEventHandler) {
        Intrinsics.checkNotNullParameter(onLoginEventHandler, "onLoginEventHandler");
        this.f23306a = onLoginEventHandler;
        this.f23307b = "LOGIN";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo28497a(com.aliexpress.aer.webview.data.pojo.Event r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.webview.domain.bridge.LoginEventHandler$handleEvent$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.webview.domain.bridge.LoginEventHandler$handleEvent$1 r0 = (com.aliexpress.aer.webview.domain.bridge.LoginEventHandler$handleEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.webview.domain.bridge.LoginEventHandler$handleEvent$1 r0 = new com.aliexpress.aer.webview.domain.bridge.LoginEventHandler$handleEvent$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r6 = r0.L$0
            com.aliexpress.aer.webview.data.pojo.Event r6 = (com.aliexpress.aer.webview.data.pojo.Event) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4d
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.w r7 = kotlinx.coroutines.AbstractC18522y.m59429b(r3, r4, r3)
            kotlin.jvm.functions.Function1 r2 = r5.f23306a
            r2.invoke(r7)
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.mo59218k(r0)
            if (r7 != r1) goto L4d
            return r1
        L4d:
            com.aliexpress.aer.webview.domain.bridge.LoginEventHandler$LoginResult r7 = (com.aliexpress.aer.webview.domain.bridge.LoginEventHandler.LoginResult) r7
            int[] r0 = com.aliexpress.aer.webview.domain.bridge.LoginEventHandler.C7509b.f23308a
            int r7 = r7.ordinal()
            r7 = r0[r7]
            if (r7 == r4) goto L69
            r0 = 2
            if (r7 != r0) goto L63
            java.lang.String r7 = "USER_CANCELLED"
            com.aliexpress.aer.webview.data.pojo.Event r6 = r6.makeError(r7)
            return r6
        L63:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        L69:
            com.aliexpress.aer.webview.data.pojo.Event r6 = com.aliexpress.aer.webview.data.pojo.Event.makeSuccess$default(r6, r3, r4, r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.domain.bridge.LoginEventHandler.mo28497a(com.aliexpress.aer.webview.data.pojo.Event, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
