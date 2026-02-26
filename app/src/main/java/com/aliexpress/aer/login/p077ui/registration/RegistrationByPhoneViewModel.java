package com.aliexpress.aer.login.p077ui.registration;

import androidx.view.AbstractC2167p0;
import cl.AbstractC3707a;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5688j0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.AccountUiModel;
import com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView;
import com.aliexpress.aer.login.p077ui.social.InterfaceC6763j;
import com.aliexpress.aer.login.p077ui.social.InterfaceC6767n;
import com.aliexpress.aer.login.tools.EntrySource;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.aliexpress.aer.login.tools.data.models.LoginConfig;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannel;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannelKt;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.aliexpress.aer.login.tools.dto.VerificationChannelKt;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import fk.C14505a;
import fk.C14506b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import p191el.C14269b;
import p301ik.InterfaceC15406a;
import p334ji.AbstractC17521a;
import pk.AbstractC20239j;
import pk.AbstractC20241l;

/* loaded from: classes4.dex */
public final class RegistrationByPhoneViewModel extends AbstractC17521a implements InterfaceC6767n {

    /* renamed from: i */
    public final InterfaceC5757b f21241i;

    /* renamed from: j */
    public final InterfaceC5759d f21242j;

    /* renamed from: k */
    public final InterfaceC5688j0 f21243k;

    /* renamed from: l */
    public final InterfaceC5703r f21244l;

    /* renamed from: m */
    public final PhoneInitUseCase f21245m;

    /* renamed from: n */
    public final InterfaceC6547a f21246n;

    /* renamed from: o */
    public final RegistrationByPhoneView f21247o;

    /* renamed from: p */
    public String f21248p;

    /* renamed from: q */
    public PhoneMask f21249q;

    /* renamed from: r */
    public final Map f21250r;

    /* renamed from: s */
    public C5674c0 f21251s;

    /* renamed from: t */
    public LoginConfig f21252t;

    /* renamed from: u */
    public List f21253u;

    /* renamed from: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel$a */
    public interface InterfaceC6547a extends InterfaceC6763j {
        /* renamed from: b */
        void mo25595b();

        /* renamed from: o */
        void mo25596o(VerificationChannel verificationChannel);

        /* renamed from: w */
        void mo25597w();
    }

    public RegistrationByPhoneViewModel(InterfaceC5757b getPhoneMasksRepository, InterfaceC5759d loginConfigRepository, InterfaceC5688j0 socialLocalRepository, InterfaceC5703r layoutRepository, PhoneInitUseCase phoneInitUseCase, InterfaceC6547a analytics) {
        Intrinsics.checkNotNullParameter(getPhoneMasksRepository, "getPhoneMasksRepository");
        Intrinsics.checkNotNullParameter(loginConfigRepository, "loginConfigRepository");
        Intrinsics.checkNotNullParameter(socialLocalRepository, "socialLocalRepository");
        Intrinsics.checkNotNullParameter(layoutRepository, "layoutRepository");
        Intrinsics.checkNotNullParameter(phoneInitUseCase, "phoneInitUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f21241i = getPhoneMasksRepository;
        this.f21242j = loginConfigRepository;
        this.f21243k = socialLocalRepository;
        this.f21244l = layoutRepository;
        this.f21245m = phoneInitUseCase;
        this.f21246n = analytics;
        this.f21247o = new RegistrationByPhoneViewModel$viewProxy$1(this);
        this.f21248p = "";
        this.f21250r = new LinkedHashMap();
        this.f21253u = CollectionsKt.emptyList();
        m25542J0();
    }

    /* renamed from: C0 */
    private final ConfirmCodeParams m25538C0(PhoneInitUseCase.AbstractC5717a.b bVar, Credential.Phone phone) {
        return new ConfirmCodeParams(phone, bVar.m23088e(), bVar.m23089f(), VerificationChannelKt.mapToLoginVerificationChannel(bVar.m23087d()), bVar.m23086c(), EntrySource.REGISTRATION, bVar.m23084a(), null, null, 384, null);
    }

    /* renamed from: E0 */
    private final void m25539E0(Credential.Phone phone) {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new RegistrationByPhoneViewModel$executePhoneInit$1(this, phone, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H0 */
    public final void m25540H0(PhoneInitUseCase.AbstractC5717a.a aVar) {
        if ((aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.C23615a) || (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.c) || (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.c)) {
            mo19562h().getShowToastError().invoke(new RegistrationByPhoneView.AbstractC6546a.a(aVar.mo23083a()));
            return;
        }
        if (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.b) {
            mo19562h().getShowNoNetwork().invoke();
            return;
        }
        if ((aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.b) || (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.e)) {
            mo19562h().getSetInputError().invoke(new AbstractC3707a.b(((PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a) aVar).mo23083a()));
        } else {
            if (!(aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.d)) {
                throw new NoWhenBranchMatchedException();
            }
            mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.v0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RegistrationByPhoneViewModel.m25541I0((InterfaceC15406a) obj);
                }
            });
        }
    }

    /* renamed from: I0 */
    public static final Unit m25541I0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53497v();
        return Unit.INSTANCE;
    }

    /* renamed from: J0 */
    private final void m25542J0() {
        mo19562h().mo25425G1(RegistrationByPhoneView.ScreenContentState.LOADING);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new RegistrationByPhoneViewModel$loadData$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: K0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m25543K0(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel$loadLoginConfig$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel$loadLoginConfig$1 r0 = (com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel$loadLoginConfig$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel$loadLoginConfig$1 r0 = new com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel$loadLoginConfig$1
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
            com.aliexpress.aer.login.tools.data.repositories.d r5 = r4.f21242j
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
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel.m25543K0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: L0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m25544L0(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel$loadPhoneMasks$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel$loadPhoneMasks$1 r0 = (com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel$loadPhoneMasks$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel$loadPhoneMasks$1 r0 = new com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel$loadPhoneMasks$1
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
            com.aliexpress.aer.login.tools.data.repositories.b r5 = r4.f21241i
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
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel.m25544L0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: M0 */
    private final void m25545M0(final ConfirmCodeParams confirmCodeParams) {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.w0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneViewModel.m25546N0(confirmCodeParams, (InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: N0 */
    public static final Unit m25546N0(ConfirmCodeParams confirmCodeParams, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53498w(confirmCodeParams);
        return Unit.INSTANCE;
    }

    /* renamed from: O0 */
    public static final Unit m25547O0(String str, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53500z(str);
        return Unit.INSTANCE;
    }

    /* renamed from: Q0 */
    public static final Unit m25548Q0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53482D();
        return Unit.INSTANCE;
    }

    /* renamed from: T0 */
    public static final Unit m25549T0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53499x();
        return Unit.INSTANCE;
    }

    /* renamed from: V0 */
    public static final Unit m25550V0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53485H();
        return Unit.INSTANCE;
    }

    /* renamed from: W0 */
    public static final Unit m25551W0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53494l();
        return Unit.INSTANCE;
    }

    /* renamed from: X0 */
    public static final Unit m25552X0(List list, LoginMethod.Social social, C14505a c14505a, InterfaceC15406a navigator) {
        LoginErrorInfo loginErrorInfoM51050a;
        List<SnsAuthInfo> list2;
        SnsAuthInfo snsAuthInfo;
        SnsAuthInfo snsAuthInfo2;
        SnsAuthInfo snsAuthInfo3;
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        ArrayList arrayList = null;
        String str = (list == null || (snsAuthInfo3 = (SnsAuthInfo) CollectionsKt.getOrNull(list, 0)) == null) ? null : snsAuthInfo3.flowSessionId;
        String str2 = (list == null || (snsAuthInfo2 = (SnsAuthInfo) CollectionsKt.getOrNull(list, 0)) == null) ? null : snsAuthInfo2.accessToken;
        String str3 = (list == null || (snsAuthInfo = (SnsAuthInfo) CollectionsKt.getOrNull(list, 0)) == null) ? null : snsAuthInfo.snsTokenSecret;
        if (c14505a != null && (loginErrorInfoM51050a = c14505a.m51050a()) != null && (list2 = loginErrorInfoM51050a.snsAuthInfo) != null) {
            List<SnsAuthInfo> list3 = list2;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                SnsAuthInfo snsAuthInfo4 = (SnsAuthInfo) it.next();
                String userId = snsAuthInfo4.userId;
                Intrinsics.checkNotNullExpressionValue(userId, "userId");
                String firstName = snsAuthInfo4.firstName;
                Intrinsics.checkNotNullExpressionValue(firstName, "firstName");
                String lastName = snsAuthInfo4.lastName;
                Intrinsics.checkNotNullExpressionValue(lastName, "lastName");
                String str4 = snsAuthInfo4.avatarUrl;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = snsAuthInfo4.email;
                String str6 = snsAuthInfo4.loginType;
                String str7 = str6 == null ? "" : str6;
                Iterator it2 = it;
                String str8 = snsAuthInfo4.createdAt;
                String str9 = str8 != null ? str8 : "";
                List<String> listEmptyList = snsAuthInfo4.imageUrls;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                arrayList.add(new AccountUiModel(userId, firstName, lastName, str4, str5, null, str7, new AccountUiModel.LastOrderUiModel(str9, listEmptyList)));
                it = it2;
            }
        }
        InterfaceC15406a.a.m53502b(navigator, null, str, social, str2, str3, arrayList, 1, null);
        return Unit.INSTANCE;
    }

    /* renamed from: Y0 */
    public static final Unit m25553Y0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53497v();
        return Unit.INSTANCE;
    }

    /* renamed from: d1 */
    public static final Unit m25557d1(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53486d();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e1 */
    public final void m25559e1(List list) {
        if (Intrinsics.areEqual(this.f21253u, list)) {
            return;
        }
        this.f21253u = list;
        mo19562h().getApplyPhoneMasks().invoke(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f1 */
    public final void m25561f1(LoginConfig loginConfig, C5674c0 c5674c0, List list) {
        if (loginConfig != null) {
            mo19562h().getApplySnsList().invoke(loginConfig.getSnsConfig());
        }
        if (c5674c0 != null) {
            mo19562h().getApplyLayout().invoke(c5674c0);
        }
        mo19562h().mo25425G1((loginConfig == null || c5674c0 == null || list.isEmpty()) ? RegistrationByPhoneView.ScreenContentState.ERROR : RegistrationByPhoneView.ScreenContentState.SUCCESS);
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: D */
    public void mo24029D(final String restoreLink, LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(restoreLink, "restoreLink");
        Intrinsics.checkNotNullParameter(method, "method");
        this.f21246n.mo24629l("", method, null, "Account blocked");
        mo19562h().mo25425G1(RegistrationByPhoneView.ScreenContentState.SUCCESS);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.x0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneViewModel.m25547O0(restoreLink, (InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: F */
    public void mo24030F(final C14505a c14505a, final LoginMethod.Social method) {
        LoginErrorInfo loginErrorInfoM51050a;
        Intrinsics.checkNotNullParameter(method, "method");
        mo19562h().mo25425G1(RegistrationByPhoneView.ScreenContentState.SUCCESS);
        final List<SnsAuthInfo> list = (c14505a == null || (loginErrorInfoM51050a = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a.snsAuthInfo;
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.y0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneViewModel.m25552X0(list, method, c14505a, (InterfaceC15406a) obj);
            }
        });
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public RegistrationByPhoneView mo19562h() {
        return this.f21247o;
    }

    /* renamed from: G0 */
    public final void m25583G0(PhoneInitUseCase.AbstractC5717a.b bVar, Credential.Phone phone) {
        this.f21250r.put(phone.getPhoneInfo().getPhoneNumber(), bVar);
        C14269b.f42110a.m50358c(phone.getPhoneInfo().getPhoneNumber(), bVar.m23086c());
        m25545M0(m25538C0(bVar, phone));
    }

    /* renamed from: P0 */
    public final void m25584P0() {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.e1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneViewModel.m25548Q0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: R0 */
    public final void m25585R0() {
        if (m25594i1(this.f21248p, this.f21249q)) {
            AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new RegistrationByPhoneViewModel$onContinueButtonClick$1(this, null), 3, null);
        }
    }

    /* renamed from: S0 */
    public final void m25586S0() {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.d1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneViewModel.m25549T0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: U0 */
    public final void m25587U0() {
        this.f21246n.mo25595b();
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.c1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneViewModel.m25550V0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: Z0 */
    public final void m25588Z0(String phoneNumber, PhoneMask phoneMask) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        if (!Intrinsics.areEqual(this.f21248p, phoneNumber)) {
            mo19562h().getSetInputError().invoke(null);
        }
        this.f21248p = phoneNumber;
        this.f21249q = phoneMask;
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: a */
    public void mo24037a() {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.a1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneViewModel.m25553Y0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: a1 */
    public final void m25589a1() {
        this.f21246n.mo25597w();
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: b */
    public void mo24038b() {
        mo19562h().mo25425G1(RegistrationByPhoneView.ScreenContentState.LOADING);
    }

    /* renamed from: b1 */
    public final void m25590b1() {
        m25542J0();
    }

    /* renamed from: c1 */
    public final void m25591c1() {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.b1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneViewModel.m25557d1((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: g1 */
    public final void m25592g1(PhoneInitUseCase.AbstractC5717a abstractC5717a) {
        if (abstractC5717a instanceof PhoneInitUseCase.AbstractC5717a.b) {
            InterfaceC6547a interfaceC6547a = this.f21246n;
            LoginVerificationChannel verificationChannel = ((PhoneInitUseCase.AbstractC5717a.b) abstractC5717a).m23085b().getVerificationChannel();
            interfaceC6547a.mo25596o(verificationChannel != null ? LoginVerificationChannelKt.toVerificationChannel(verificationChannel) : null);
        } else {
            if (!(abstractC5717a instanceof PhoneInitUseCase.AbstractC5717a.a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.f21246n.mo25596o(null);
        }
    }

    /* renamed from: h1 */
    public final void m25593h1(String str, PhoneMask phoneMask) {
        PhoneMask phoneMaskM64779a;
        if (phoneMask == null) {
            return;
        }
        Pair pairM64791a = AbstractC20241l.m64791a(str, phoneMask);
        String str2 = (String) pairM64791a.component1();
        String str3 = (String) pairM64791a.component2();
        if (str2 == null || (phoneMaskM64779a = AbstractC20239j.m64779a(this.f21253u, str2)) == null) {
            return;
        }
        Credential.Phone.PhoneInfo phoneInfo = new Credential.Phone.PhoneInfo(str2, str3);
        Credential.Phone phone = new Credential.Phone(phoneInfo, phoneMaskM64779a.m23298a(phoneInfo.getPhoneNumber()));
        PhoneInitUseCase.AbstractC5717a.b bVar = (PhoneInitUseCase.AbstractC5717a.b) this.f21250r.get(str3);
        if (bVar == null || !C14269b.f42110a.m50357b(str3)) {
            m25539E0(phone);
        } else {
            m25545M0(m25538C0(bVar, phone));
        }
    }

    /* renamed from: i1 */
    public final boolean m25594i1(String str, PhoneMask phoneMask) {
        AbstractC3707a abstractC3707a = StringsKt.isBlank(str) ? AbstractC3707a.a.f12635a : phoneMask == null ? AbstractC3707a.c.f12637a : phoneMask.m23301d(str) ? AbstractC3707a.a.f12635a : !phoneMask.m23302e(str) ? AbstractC3707a.c.f12637a : null;
        mo19562h().getSetInputError().invoke(abstractC3707a);
        return abstractC3707a == null;
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: n */
    public void mo24046n(LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.f21246n.mo24629l("", method, null, "User cancelled sns flow");
        mo19562h().mo25425G1(RegistrationByPhoneView.ScreenContentState.SUCCESS);
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: p */
    public void mo24050p(C14505a c14505a, LoginMethod.Social method) {
        LoginErrorInfo loginErrorInfoM51050a;
        LoginErrorInfo loginErrorInfoM51050a2;
        Intrinsics.checkNotNullParameter(method, "method");
        String str = null;
        this.f21246n.mo24629l("", method, c14505a != null ? c14505a.m51051b() : null, (c14505a == null || (loginErrorInfoM51050a2 = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a2.err_msg);
        mo19562h().mo25425G1(RegistrationByPhoneView.ScreenContentState.SUCCESS);
        Function1 function1Mo25430d = mo19562h().getShowToastError();
        if (c14505a != null && (loginErrorInfoM51050a = c14505a.m51050a()) != null) {
            str = loginErrorInfoM51050a.err_msg;
        }
        function1Mo25430d.invoke(new RegistrationByPhoneView.AbstractC6546a.a(str));
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: q */
    public void mo24051q(C14506b c14506b, LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.f21243k.mo22944a(method);
        this.f21246n.mo25081F("", method, c14506b != null ? c14506b.m51053b() : null);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.z0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneViewModel.m25551W0((InterfaceC15406a) obj);
            }
        });
    }
}
