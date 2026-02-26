package com.aliexpress.aer.login.p077ui.loginByPhone.again;

import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.p077ui.loginByPhone.BaseLoginByPhoneFreshViewModel;
import com.aliexpress.aer.login.p077ui.loginByPhone.LoginByPhoneUiState;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import com.aliexpress.aer.login.tools.dto.Credential;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p301ik.InterfaceC15406a;

/* loaded from: classes4.dex */
public final class LoginByPhoneAgainFreshViewModel extends BaseLoginByPhoneFreshViewModel {

    /* renamed from: k */
    public final InterfaceC6108a f20478k;

    /* renamed from: l */
    public final InterfaceC5757b f20479l;

    /* renamed from: m */
    public final InterfaceC5703r f20480m;

    /* renamed from: n */
    public String f20481n;

    /* renamed from: o */
    public String f20482o;

    /* renamed from: p */
    public String f20483p;

    /* renamed from: q */
    public final String f20484q;

    /* renamed from: r */
    public Credential.Phone f20485r;

    /* renamed from: s */
    public final ProcessStateRequestBody.ProcessType f20486s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByPhoneAgainFreshViewModel(PhoneInitUseCase phoneInitUseCase, InterfaceC6108a analytics, InterfaceC5757b getPhoneMasksRepository, InterfaceC5703r layoutRepository) {
        super(phoneInitUseCase, analytics, "Relogin");
        Intrinsics.checkNotNullParameter(phoneInitUseCase, "phoneInitUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(getPhoneMasksRepository, "getPhoneMasksRepository");
        Intrinsics.checkNotNullParameter(layoutRepository, "layoutRepository");
        this.f20478k = analytics;
        this.f20479l = getPhoneMasksRepository;
        this.f20480m = layoutRepository;
        this.f20481n = "";
        this.f20482o = "";
        this.f20483p = "";
        this.f20484q = "Page_Relogin";
        this.f20486s = ProcessStateRequestBody.ProcessType.RELOGIN_BY_PHONE;
    }

    /* renamed from: r0 */
    private final void m24301r0() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0M24205c0 = m24205c0();
        do {
            value = interfaceC18369w0M24205c0.getValue();
        } while (!interfaceC18369w0M24205c0.mo58754e(value, LoginByPhoneUiState.m24226b((LoginByPhoneUiState) value, LoginByPhoneUiState.ScreenState.LOADING, false, null, null, null, 30, null)));
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginByPhoneAgainFreshViewModel$loadData$2(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m24302t0(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.login.p077ui.loginByPhone.again.LoginByPhoneAgainFreshViewModel$loadPhoneMasks$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainFreshViewModel$loadPhoneMasks$1 r0 = (com.aliexpress.aer.login.p077ui.loginByPhone.again.LoginByPhoneAgainFreshViewModel$loadPhoneMasks$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainFreshViewModel$loadPhoneMasks$1 r0 = new com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainFreshViewModel$loadPhoneMasks$1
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
            com.aliexpress.aer.login.tools.data.repositories.b r5 = r4.f20479l
            r0.label = r3
            java.lang.Object r5 = r5.mo23222a(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.aliexpress.aer.login.tools.data.repositories.b$a r5 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b.a) r5
            boolean r0 = r5 instanceof com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b.a.b
            if (r0 == 0) goto L4c
            com.aliexpress.aer.login.tools.data.repositories.b$a$b r5 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b.a.b) r5
            java.util.List r5 = r5.m23238a()
            return r5
        L4c:
            com.aliexpress.aer.login.tools.data.repositories.b$a$a r0 = com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b.a.C23631a.f19781a
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r5 == 0) goto L59
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            return r5
        L59:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByPhone.again.LoginByPhoneAgainFreshViewModel.m24302t0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v0 */
    public static final Unit m24303v0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53479A();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x0 */
    public static final Unit m24304x0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53482D();
        return Unit.INSTANCE;
    }

    /* renamed from: A0 */
    public void m24305A0(Credential.Phone phone) {
        Intrinsics.checkNotNullParameter(phone, "<set-?>");
        this.f20485r = phone;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.BaseLoginByPhoneFreshViewModel
    /* renamed from: a0 */
    public Credential.Phone mo24203a0() {
        Credential.Phone phone = this.f20485r;
        if (phone != null) {
            return phone;
        }
        Intrinsics.throwUninitializedPropertyAccessException("phone");
        return null;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.BaseLoginByPhoneFreshViewModel
    /* renamed from: b0 */
    public ProcessStateRequestBody.ProcessType mo24204b0() {
        return this.f20486s;
    }

    /* renamed from: q0 */
    public final void m24306q0(String countryNumber, String phoneNumber, String str) {
        Intrinsics.checkNotNullParameter(countryNumber, "countryNumber");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        this.f20481n = countryNumber;
        this.f20482o = phoneNumber;
        if (str == null) {
            str = "";
        }
        this.f20483p = str;
        m24301r0();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: s0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m24307s0(java.util.List r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.login.p077ui.loginByPhone.again.LoginByPhoneAgainFreshViewModel$loadLoginLayout$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainFreshViewModel$loadLoginLayout$1 r0 = (com.aliexpress.aer.login.p077ui.loginByPhone.again.LoginByPhoneAgainFreshViewModel$loadLoginLayout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainFreshViewModel$loadLoginLayout$1 r0 = new com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainFreshViewModel$loadLoginLayout$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L79
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L64
            com.aliexpress.aer.login.tools.dto.Credential$Phone$PhoneInfo r7 = new com.aliexpress.aer.login.tools.dto.Credential$Phone$PhoneInfo
            java.lang.String r2 = r5.f20481n
            java.lang.String r4 = r5.f20482o
            r7.<init>(r2, r4)
            java.lang.String r2 = r5.f20481n
            com.aliexpress.aer.login.tools.mask.PhoneMask r6 = pk.AbstractC20239j.m64779a(r6, r2)
            com.aliexpress.aer.login.tools.dto.Credential$Phone r2 = new com.aliexpress.aer.login.tools.dto.Credential$Phone
            if (r6 == 0) goto L5a
            java.lang.String r4 = r7.getPhoneNumber()
            java.lang.String r6 = r6.m23298a(r4)
            if (r6 != 0) goto L5e
        L5a:
            java.lang.String r6 = r7.getUnformattedPhone()
        L5e:
            r2.<init>(r7, r6)
            r5.m24305A0(r2)
        L64:
            com.aliexpress.aer.login.data.repositories.r r6 = r5.f20480m
            com.aliexpress.aer.login.tools.dto.Credential$Phone r7 = r5.mo24203a0()
            java.lang.String r7 = r7.getFormattedPhone()
            java.lang.String r2 = r5.f20483p
            r0.label = r3
            java.lang.Object r7 = r6.mo22846f(r7, r2, r0)
            if (r7 != r1) goto L79
            return r1
        L79:
            com.aliexpress.aer.login.data.repositories.r$a r7 = (com.aliexpress.aer.login.data.repositories.InterfaceC5703r.a) r7
            boolean r6 = r7 instanceof com.aliexpress.aer.login.data.repositories.InterfaceC5703r.a.b
            if (r6 == 0) goto L86
            com.aliexpress.aer.login.data.repositories.r$a$b r7 = (com.aliexpress.aer.login.data.repositories.InterfaceC5703r.a.b) r7
            com.aliexpress.aer.login.data.repositories.c0 r6 = r7.m22996a()
            return r6
        L86:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByPhone.again.LoginByPhoneAgainFreshViewModel.m24307s0(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: u0 */
    public final void m24308u0() {
        this.f20478k.mo24341a();
        m24200X(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneAgainFreshViewModel.m24303v0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: w0 */
    public final void m24309w0() {
        this.f20478k.mo23425C(m24202Z(), LoginFlow.Call.f19314b);
        m24200X(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneAgainFreshViewModel.m24304x0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: y0 */
    public final void m24310y0() {
        m24201Y();
    }

    /* renamed from: z0 */
    public final void m24311z0() {
        m24301r0();
    }
}
