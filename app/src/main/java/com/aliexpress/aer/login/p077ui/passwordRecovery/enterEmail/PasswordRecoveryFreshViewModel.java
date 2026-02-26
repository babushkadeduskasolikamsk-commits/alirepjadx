package com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import cl.AbstractC3707a;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.login.data.repositories.InterfaceC5669a;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryUiState;
import com.aliexpress.aer.login.tools.AbstractC5751b;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.KotlinVersion;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18299e1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p558rk.InterfaceC20845b;

/* loaded from: classes4.dex */
public final class PasswordRecoveryFreshViewModel extends AbstractC2165o0 {

    /* renamed from: d */
    public final InterfaceC5669a f21110d;

    /* renamed from: e */
    public final InterfaceC5759d f21111e;

    /* renamed from: f */
    public final InterfaceC5703r f21112f;

    /* renamed from: g */
    public final InterfaceC18369w0 f21113g;

    /* renamed from: h */
    public final InterfaceC18308h1 f21114h;

    /* renamed from: i */
    public final Map f21115i;

    /* renamed from: j */
    public String f21116j;

    public PasswordRecoveryFreshViewModel(InterfaceC5669a actionVerificationEmailInitRepository, InterfaceC5759d loginConfigRepository, InterfaceC5703r layoutRepository) {
        Intrinsics.checkNotNullParameter(actionVerificationEmailInitRepository, "actionVerificationEmailInitRepository");
        Intrinsics.checkNotNullParameter(loginConfigRepository, "loginConfigRepository");
        Intrinsics.checkNotNullParameter(layoutRepository, "layoutRepository");
        this.f21110d = actionVerificationEmailInitRepository;
        this.f21111e = loginConfigRepository;
        this.f21112f = layoutRepository;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new PasswordRecoveryUiState(null, false, null, null, null, null, null, null, null, 511, null));
        this.f21113g = interfaceC18369w0M58842a;
        this.f21114h = AbstractC18300f.m58812e0(interfaceC18369w0M58842a, AbstractC2167p0.m10401a(this), InterfaceC18299e1.f53512a.m58775a(), interfaceC18369w0M58842a.getValue());
        this.f21115i = new LinkedHashMap();
        this.f21116j = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public final void m25311Z(Function1 function1) {
        InterfaceC18369w0 interfaceC18369w0 = this.f21113g;
        while (true) {
            Object value = interfaceC18369w0.getValue();
            Function1 function12 = function1;
            if (interfaceC18369w0.mo58754e(value, PasswordRecoveryUiState.m25326b((PasswordRecoveryUiState) value, null, false, null, null, null, null, null, null, function12, KotlinVersion.MAX_COMPONENT_VALUE, null))) {
                return;
            } else {
                function1 = function12;
            }
        }
    }

    /* renamed from: b0 */
    private final void m25312b0() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f21113g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, PasswordRecoveryUiState.m25326b((PasswordRecoveryUiState) value, PasswordRecoveryUiState.ScreenState.LOADING, false, null, null, null, null, null, null, null, 510, null)));
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new PasswordRecoveryFreshViewModel$loadData$2(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m25313c0(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryFreshViewModel$loadLoginConfig$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFreshViewModel$loadLoginConfig$1 r0 = (com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryFreshViewModel$loadLoginConfig$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFreshViewModel$loadLoginConfig$1 r0 = new com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFreshViewModel$loadLoginConfig$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3f
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.aliexpress.aer.login.tools.data.repositories.d r5 = r4.f21111e
            r0.label = r3
            java.lang.Object r5 = r5.mo23223a(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.aliexpress.aer.login.tools.data.repositories.d$a r5 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d.a) r5
            boolean r0 = r5 instanceof com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d.a.b
            if (r0 == 0) goto L4c
            com.aliexpress.aer.login.tools.data.repositories.d$a$b r5 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d.a.b) r5
            com.aliexpress.aer.login.tools.data.models.LoginConfig r5 = r5.m23242a()
            return r5
        L4c:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryFreshViewModel.m25313c0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m25314d0(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryFreshViewModel$loadLoginLayout$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFreshViewModel$loadLoginLayout$1 r0 = (com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryFreshViewModel$loadLoginLayout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFreshViewModel$loadLoginLayout$1 r0 = new com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFreshViewModel$loadLoginLayout$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3f
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.aliexpress.aer.login.data.repositories.r r5 = r4.f21112f
            r0.label = r3
            java.lang.Object r5 = r5.mo22842b(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.aliexpress.aer.login.data.repositories.r$a r5 = (com.aliexpress.aer.login.data.repositories.InterfaceC5703r.a) r5
            boolean r0 = r5 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5703r.a.b
            if (r0 == 0) goto L4c
            com.aliexpress.aer.login.data.repositories.r$a$b r5 = (com.aliexpress.aer.login.data.repositories.InterfaceC5703r.a.b) r5
            com.aliexpress.aer.login.data.repositories.c0 r5 = r5.m22996a()
            return r5
        L4c:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryFreshViewModel.m25314d0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: h0 */
    public static final Unit m25315h0(InterfaceC20845b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53524u();
        return Unit.INSTANCE;
    }

    /* renamed from: a0 */
    public final void m25316a0(String initialEmail) {
        Object value;
        Intrinsics.checkNotNullParameter(initialEmail, "initialEmail");
        if (AbstractC5751b.m23197a(initialEmail)) {
            this.f21116j = initialEmail;
            InterfaceC18369w0 interfaceC18369w0 = this.f21113g;
            do {
                value = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value, PasswordRecoveryUiState.m25326b((PasswordRecoveryUiState) value, null, false, this.f21116j, null, null, null, null, null, null, 507, null)));
        }
        m25312b0();
    }

    public final void clean() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f21113g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, PasswordRecoveryUiState.m25326b((PasswordRecoveryUiState) value, null, false, null, null, null, null, null, null, null, 187, null)));
    }

    /* renamed from: e0 */
    public final void m25317e0(String email) {
        String str;
        Object value;
        Object value2;
        Intrinsics.checkNotNullParameter(email, "email");
        this.f21116j = email;
        InterfaceC18369w0 interfaceC18369w0 = this.f21113g;
        while (true) {
            Object value3 = interfaceC18369w0.getValue();
            str = email;
            if (interfaceC18369w0.mo58754e(value3, PasswordRecoveryUiState.m25326b((PasswordRecoveryUiState) value3, null, false, null, str, null, null, null, null, null, SecExceptionCode.SEC_ERROR_DYN_STORE_GET_SYS_PROPERTIES_FAILED, null))) {
                break;
            } else {
                email = str;
            }
        }
        if (AbstractC5751b.m23197a(str) || str.length() == 0) {
            InterfaceC18369w0 interfaceC18369w02 = this.f21113g;
            do {
                value = interfaceC18369w02.getValue();
            } while (!interfaceC18369w02.mo58754e(value, PasswordRecoveryUiState.m25326b((PasswordRecoveryUiState) value, null, false, null, null, null, null, null, null, null, 479, null)));
        } else {
            InterfaceC18369w0 interfaceC18369w03 = this.f21113g;
            do {
                value2 = interfaceC18369w03.getValue();
            } while (!interfaceC18369w03.mo58754e(value2, PasswordRecoveryUiState.m25326b((PasswordRecoveryUiState) value2, null, false, null, null, null, AbstractC3707a.c.f12637a, null, null, null, 479, null)));
        }
    }

    /* renamed from: f0 */
    public final void m25318f0(String emailDomain) {
        Object value;
        Intrinsics.checkNotNullParameter(emailDomain, "emailDomain");
        String str = StringsKt.substringBefore$default(this.f21116j, "@", (String) null, 2, (Object) null) + "@" + emailDomain;
        InterfaceC18369w0 interfaceC18369w0 = this.f21113g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, PasswordRecoveryUiState.m25326b((PasswordRecoveryUiState) value, null, false, str, null, null, null, null, null, null, 507, null)));
    }

    /* renamed from: g0 */
    public final void m25319g0() {
        m25311Z(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryFreshViewModel.m25315h0((InterfaceC20845b) obj);
            }
        });
    }

    /* renamed from: i0 */
    public final void m25320i0() {
        Object value;
        if (AbstractC5751b.m23197a(this.f21116j)) {
            AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new PasswordRecoveryFreshViewModel$onRequestCodeClick$1(this, null), 3, null);
            return;
        }
        InterfaceC18369w0 interfaceC18369w0 = this.f21113g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, PasswordRecoveryUiState.m25326b((PasswordRecoveryUiState) value, null, false, null, null, null, AbstractC3707a.c.f12637a, null, null, null, 479, null)));
    }

    /* renamed from: j0 */
    public final void m25321j0() {
        m25312b0();
    }

    /* renamed from: s */
    public final InterfaceC18308h1 m25322s() {
        return this.f21114h;
    }
}
