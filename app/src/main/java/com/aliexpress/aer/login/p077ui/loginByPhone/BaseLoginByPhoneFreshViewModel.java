package com.aliexpress.aer.login.p077ui.loginByPhone;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.p077ui.loginByPhone.LoginByPhoneUiState;
import com.aliexpress.aer.login.tools.EntrySource;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.dto.VerificationChannelKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18299e1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p191el.C14269b;
import p301ik.InterfaceC15406a;

/* loaded from: classes4.dex */
public abstract class BaseLoginByPhoneFreshViewModel extends AbstractC2165o0 {

    /* renamed from: d */
    public final PhoneInitUseCase f20432d;

    /* renamed from: e */
    public final InterfaceC6097a f20433e;

    /* renamed from: f */
    public final String f20434f;

    /* renamed from: g */
    public final InterfaceC18369w0 f20435g;

    /* renamed from: h */
    public final InterfaceC18308h1 f20436h;

    /* renamed from: i */
    public Map f20437i;

    /* renamed from: j */
    public final ProcessStateRequestBody.ProcessType f20438j;

    public BaseLoginByPhoneFreshViewModel(PhoneInitUseCase phoneInitUseCase, InterfaceC6097a analytics, String analyticsPage) {
        Intrinsics.checkNotNullParameter(phoneInitUseCase, "phoneInitUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(analyticsPage, "analyticsPage");
        this.f20432d = phoneInitUseCase;
        this.f20433e = analytics;
        this.f20434f = analyticsPage;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new LoginByPhoneUiState(null, false, null, null, null, 31, null));
        this.f20435g = interfaceC18369w0M58842a;
        this.f20436h = AbstractC18300f.m58812e0(interfaceC18369w0M58842a, AbstractC2167p0.m10401a(this), InterfaceC18299e1.f53512a.m58775a(), interfaceC18369w0M58842a.getValue());
        this.f20437i = new LinkedHashMap();
        this.f20438j = ProcessStateRequestBody.ProcessType.LOGIN_BY_PHONE;
        analytics.mo23383i(analyticsPage, "Sign_In_With_Sms_Code_Exposure");
    }

    /* renamed from: V */
    private final ConfirmCodeParams m24192V(PhoneInitUseCase.AbstractC5717a.b bVar, Credential.Phone phone) {
        return new ConfirmCodeParams(phone, bVar.m23088e(), bVar.m23089f(), VerificationChannelKt.mapToLoginVerificationChannel(bVar.m23087d()), bVar.m23086c(), EntrySource.LOGIN, bVar.m23084a(), null, null, 384, null);
    }

    /* renamed from: W */
    private final void m24193W(PhoneInitUseCase.AbstractC5717a abstractC5717a) {
        if (abstractC5717a instanceof PhoneInitUseCase.AbstractC5717a.b) {
            m24196f0((PhoneInitUseCase.AbstractC5717a.b) abstractC5717a);
        } else {
            if (!(abstractC5717a instanceof PhoneInitUseCase.AbstractC5717a.a)) {
                throw new NoWhenBranchMatchedException();
            }
            m24194d0((PhoneInitUseCase.AbstractC5717a.a) abstractC5717a);
        }
    }

    /* renamed from: d0 */
    private final void m24194d0(PhoneInitUseCase.AbstractC5717a.a aVar) {
        Object value;
        Object value2;
        Object value3;
        if ((aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.C23615a) || (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.c) || (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.b) || (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.e)) {
            InterfaceC18369w0 interfaceC18369w0 = this.f20435g;
            do {
                value = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value, LoginByPhoneUiState.m24226b((LoginByPhoneUiState) value, null, false, new LoginByPhoneUiState.AbstractC6096a.a(((PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a) aVar).mo23083a()), null, null, 27, null)));
        } else if (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.c) {
            InterfaceC18369w0 interfaceC18369w02 = this.f20435g;
            do {
                value3 = interfaceC18369w02.getValue();
            } while (!interfaceC18369w02.mo58754e(value3, LoginByPhoneUiState.m24226b((LoginByPhoneUiState) value3, null, false, new LoginByPhoneUiState.AbstractC6096a.a(null), null, null, 27, null)));
        } else if (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.b) {
            InterfaceC18369w0 interfaceC18369w03 = this.f20435g;
            do {
                value2 = interfaceC18369w03.getValue();
            } while (!interfaceC18369w03.mo58754e(value2, LoginByPhoneUiState.m24226b((LoginByPhoneUiState) value2, null, false, LoginByPhoneUiState.AbstractC6096a.b.f20454a, null, null, 27, null)));
        } else {
            if (!(aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.d)) {
                throw new NoWhenBranchMatchedException();
            }
            m24200X(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseLoginByPhoneFreshViewModel.m24195e0((InterfaceC15406a) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e0 */
    public static final Unit m24195e0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53497v();
        return Unit.INSTANCE;
    }

    /* renamed from: f0 */
    private final void m24196f0(PhoneInitUseCase.AbstractC5717a.b bVar) {
        this.f20433e.mo24234M(this.f20434f, bVar.m23085b().getVerificationChannel(), Boolean.TRUE);
        C14269b.f42110a.m50358c(mo24203a0().getPhoneInfo().getPhoneNumber(), bVar.m23086c());
        this.f20437i.put(mo24203a0().getPhoneInfo().getPhoneNumber(), bVar);
        m24197g0(m24192V(bVar, mo24203a0()));
    }

    /* renamed from: g0 */
    private final void m24197g0(final ConfirmCodeParams confirmCodeParams) {
        m24200X(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseLoginByPhoneFreshViewModel.m24198h0(confirmCodeParams, (InterfaceC15406a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h0 */
    public static final Unit m24198h0(ConfirmCodeParams confirmCodeParams, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53498w(confirmCodeParams);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m24199i0(com.aliexpress.aer.login.tools.dto.Credential.Phone r8, com.aliexpress.aer.login.domain.PhoneInitUseCase r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.aliexpress.aer.login.p077ui.loginByPhone.BaseLoginByPhoneFreshViewModel$tryToRequestCode$1
            if (r0 == 0) goto L14
            r0 = r10
            com.aliexpress.aer.login.ui.loginByPhone.BaseLoginByPhoneFreshViewModel$tryToRequestCode$1 r0 = (com.aliexpress.aer.login.p077ui.loginByPhone.BaseLoginByPhoneFreshViewModel$tryToRequestCode$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.aliexpress.aer.login.ui.loginByPhone.BaseLoginByPhoneFreshViewModel$tryToRequestCode$1 r0 = new com.aliexpress.aer.login.ui.loginByPhone.BaseLoginByPhoneFreshViewModel$tryToRequestCode$1
            r0.<init>(r7, r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r10)
            goto L83
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.Map r10 = r7.f20437i
            com.aliexpress.aer.login.tools.dto.Credential$Phone$PhoneInfo r1 = r8.getPhoneInfo()
            java.lang.String r1 = r1.getPhoneNumber()
            java.lang.Object r10 = r10.get(r1)
            com.aliexpress.aer.login.domain.PhoneInitUseCase$a$b r10 = (com.aliexpress.aer.login.domain.PhoneInitUseCase.AbstractC5717a.b) r10
            if (r10 == 0) goto L62
            el.b r1 = p191el.C14269b.f42110a
            com.aliexpress.aer.login.tools.dto.Credential$Phone$PhoneInfo r3 = r8.getPhoneInfo()
            java.lang.String r3 = r3.getPhoneNumber()
            boolean r1 = r1.m50357b(r3)
            if (r1 == 0) goto L62
            com.aliexpress.aer.login.data.models.ConfirmCodeParams r8 = r7.m24192V(r10, r8)
            r7.m24197g0(r8)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L62:
            r10 = 1
            com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessType r2 = r7.mo24204b0()
            com.aliexpress.aer.login.tools.dto.Credential$Phone$PhoneInfo r1 = r8.getPhoneInfo()
            java.lang.String r3 = r1.getCountryCode()
            com.aliexpress.aer.login.tools.dto.Credential$Phone$PhoneInfo r8 = r8.getPhoneInfo()
            java.lang.String r4 = r8.getPhoneNumber()
            com.aliexpress.aer.login.tools.EntrySource r5 = com.aliexpress.aer.login.tools.EntrySource.LOGIN
            r6.label = r10
            r1 = r9
            java.lang.Object r10 = r1.m23081b(r2, r3, r4, r5, r6)
            if (r10 != r0) goto L83
            return r0
        L83:
            com.aliexpress.aer.login.domain.PhoneInitUseCase$a r10 = (com.aliexpress.aer.login.domain.PhoneInitUseCase.AbstractC5717a) r10
            r7.m24193W(r10)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByPhone.BaseLoginByPhoneFreshViewModel.m24199i0(com.aliexpress.aer.login.tools.dto.Credential$Phone, com.aliexpress.aer.login.domain.PhoneInitUseCase, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: X */
    public final void m24200X(Function1 command) {
        Intrinsics.checkNotNullParameter(command, "command");
        InterfaceC18369w0 interfaceC18369w0 = this.f20435g;
        while (true) {
            Object value = interfaceC18369w0.getValue();
            Function1 function1 = command;
            if (interfaceC18369w0.mo58754e(value, LoginByPhoneUiState.m24226b((LoginByPhoneUiState) value, null, false, null, null, function1, 15, null))) {
                return;
            } else {
                command = function1;
            }
        }
    }

    /* renamed from: Y */
    public final void m24201Y() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new BaseLoginByPhoneFreshViewModel$executeRequestCode$1(this, null), 3, null);
    }

    /* renamed from: Z */
    public final String m24202Z() {
        return this.f20434f;
    }

    /* renamed from: a0 */
    public abstract Credential.Phone mo24203a0();

    /* renamed from: b0 */
    public abstract ProcessStateRequestBody.ProcessType mo24204b0();

    /* renamed from: c0 */
    public final InterfaceC18369w0 m24205c0() {
        return this.f20435g;
    }

    public final void clean() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20435g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginByPhoneUiState.m24226b((LoginByPhoneUiState) value, null, false, null, null, null, 11, null)));
    }

    /* renamed from: s */
    public final InterfaceC18308h1 m24206s() {
        return this.f20436h;
    }
}
