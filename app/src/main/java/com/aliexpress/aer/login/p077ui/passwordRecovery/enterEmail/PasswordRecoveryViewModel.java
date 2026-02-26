package com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail;

import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5669a;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0;
import com.aliexpress.aer.login.tools.AbstractC5751b;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d;
import gl.AbstractC14918a;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import p334ji.AbstractC17521a;
import p558rk.InterfaceC20845b;

/* loaded from: classes4.dex */
public final class PasswordRecoveryViewModel extends AbstractC17521a {

    /* renamed from: i */
    public final InterfaceC5669a f21127i;

    /* renamed from: j */
    public final InterfaceC5759d f21128j;

    /* renamed from: k */
    public final InterfaceC5703r f21129k;

    /* renamed from: l */
    public final InterfaceC6500l0 f21130l;

    /* renamed from: m */
    public final Map f21131m;

    /* renamed from: n */
    public String f21132n;

    /* renamed from: o */
    public List f21133o;

    public PasswordRecoveryViewModel(InterfaceC5669a actionVerificationEmailInitRepository, InterfaceC5759d loginConfigRepository, InterfaceC5703r layoutRepository) {
        Intrinsics.checkNotNullParameter(actionVerificationEmailInitRepository, "actionVerificationEmailInitRepository");
        Intrinsics.checkNotNullParameter(loginConfigRepository, "loginConfigRepository");
        Intrinsics.checkNotNullParameter(layoutRepository, "layoutRepository");
        this.f21127i = actionVerificationEmailInitRepository;
        this.f21128j = loginConfigRepository;
        this.f21129k = layoutRepository;
        this.f21130l = new PasswordRecoveryViewModel$viewProxy$1(this);
        this.f21131m = new LinkedHashMap();
        this.f21132n = "";
        this.f21133o = CollectionsKt.emptyList();
    }

    /* renamed from: k0 */
    private final void m25345k0() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new PasswordRecoveryViewModel$loadData$1(this, null), 3, null);
    }

    /* renamed from: l0 */
    private final void m25346l0() {
        mo19562h().mo25263l0(InterfaceC6500l0.b.C23652b.f21165a);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new PasswordRecoveryViewModel$loadLayout$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: m0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m25347m0(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryViewModel$loadLoginConfig$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryViewModel$loadLoginConfig$1 r0 = (com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryViewModel$loadLoginConfig$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryViewModel$loadLoginConfig$1 r0 = new com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryViewModel$loadLoginConfig$1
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
            com.aliexpress.aer.login.tools.data.repositories.d r5 = r4.f21128j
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
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryViewModel.m25347m0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: q0 */
    public static final Unit m25348q0(InterfaceC20845b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53524u();
        return Unit.INSTANCE;
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public InterfaceC6500l0 mo19562h() {
        return this.f21130l;
    }

    /* renamed from: j0 */
    public final void m25350j0(String initialEmail) {
        Intrinsics.checkNotNullParameter(initialEmail, "initialEmail");
        if (AbstractC5751b.m23197a(initialEmail)) {
            this.f21132n = initialEmail;
            mo19562h().mo25266v1().invoke(this.f21132n);
        }
        m25345k0();
        m25346l0();
    }

    /* renamed from: n0 */
    public final void m25351n0(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        this.f21132n = email;
        mo19562h().mo25264n(AbstractC14918a.m52280a(email, this.f21133o));
        if (mo19562h().mo25261a0() != null) {
            mo19562h().mo25256J1(AbstractC5751b.m23197a(email) ? InterfaceC6500l0.a.C23651a.f21162a : null);
        }
    }

    /* renamed from: o0 */
    public final void m25352o0(String emailDomain) {
        Intrinsics.checkNotNullParameter(emailDomain, "emailDomain");
        mo19562h().mo25266v1().invoke(StringsKt.substringBefore$default(this.f21132n, "@", (String) null, 2, (Object) null) + "@" + emailDomain);
    }

    /* renamed from: p0 */
    public final void m25353p0() {
        mo19562h().mo25267x1().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryViewModel.m25348q0((InterfaceC20845b) obj);
            }
        });
    }

    /* renamed from: r0 */
    public final void m25354r0() {
        if (AbstractC5751b.m23197a(this.f21132n)) {
            AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new PasswordRecoveryViewModel$onRequestCodeClick$1(this, null), 3, null);
        } else {
            mo19562h().mo25256J1(InterfaceC6500l0.a.C23651a.f21162a);
        }
    }

    /* renamed from: s0 */
    public final void m25355s0() {
        m25346l0();
    }
}
