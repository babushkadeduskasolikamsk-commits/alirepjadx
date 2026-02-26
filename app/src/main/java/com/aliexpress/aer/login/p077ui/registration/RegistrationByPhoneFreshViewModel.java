package com.aliexpress.aer.login.p077ui.registration;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import cl.AbstractC3707a;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import com.aliexpress.aer.login.data.repositories.InterfaceC5688j0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.AccountUiModel;
import com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneUiState;
import com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel;
import com.aliexpress.aer.login.p077ui.social.InterfaceC6767n;
import com.aliexpress.aer.login.tools.EntrySource;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannel;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannelKt;
import com.aliexpress.aer.login.tools.dto.VerificationChannelKt;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import fk.C14505a;
import fk.C14506b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinVersion;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18299e1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p191el.C14269b;
import p301ik.InterfaceC15406a;
import pk.AbstractC20239j;
import pk.AbstractC20241l;

/* loaded from: classes4.dex */
public final class RegistrationByPhoneFreshViewModel extends AbstractC2165o0 implements InterfaceC6767n {

    /* renamed from: d */
    public final InterfaceC5757b f21219d;

    /* renamed from: e */
    public final InterfaceC5759d f21220e;

    /* renamed from: f */
    public final InterfaceC5688j0 f21221f;

    /* renamed from: g */
    public final InterfaceC5703r f21222g;

    /* renamed from: h */
    public final PhoneInitUseCase f21223h;

    /* renamed from: i */
    public final RegistrationByPhoneViewModel.InterfaceC6547a f21224i;

    /* renamed from: j */
    public final InterfaceC18369w0 f21225j;

    /* renamed from: k */
    public final InterfaceC18308h1 f21226k;

    /* renamed from: l */
    public String f21227l;

    /* renamed from: m */
    public PhoneMask f21228m;

    /* renamed from: n */
    public final Map f21229n;

    public RegistrationByPhoneFreshViewModel(InterfaceC5757b getPhoneMasksRepository, InterfaceC5759d loginConfigRepository, InterfaceC5688j0 socialLocalRepository, InterfaceC5703r layoutRepository, PhoneInitUseCase phoneInitUseCase, RegistrationByPhoneViewModel.InterfaceC6547a analytics) {
        Intrinsics.checkNotNullParameter(getPhoneMasksRepository, "getPhoneMasksRepository");
        Intrinsics.checkNotNullParameter(loginConfigRepository, "loginConfigRepository");
        Intrinsics.checkNotNullParameter(socialLocalRepository, "socialLocalRepository");
        Intrinsics.checkNotNullParameter(layoutRepository, "layoutRepository");
        Intrinsics.checkNotNullParameter(phoneInitUseCase, "phoneInitUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f21219d = getPhoneMasksRepository;
        this.f21220e = loginConfigRepository;
        this.f21221f = socialLocalRepository;
        this.f21222g = layoutRepository;
        this.f21223h = phoneInitUseCase;
        this.f21224i = analytics;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new RegistrationByPhoneUiState(null, false, null, null, null, null, null, null, KotlinVersion.MAX_COMPONENT_VALUE, null));
        this.f21225j = interfaceC18369w0M58842a;
        this.f21226k = AbstractC18300f.m58812e0(interfaceC18369w0M58842a, AbstractC2167p0.m10401a(this), InterfaceC18299e1.f53512a.m58775a(), interfaceC18369w0M58842a.getValue());
        this.f21227l = "";
        this.f21229n = new LinkedHashMap();
        m25508s0();
    }

    /* renamed from: A0 */
    public static final Unit m25471A0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53482D();
        return Unit.INSTANCE;
    }

    /* renamed from: E0 */
    public static final Unit m25472E0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53499x();
        return Unit.INSTANCE;
    }

    /* renamed from: G0 */
    public static final Unit m25473G0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53485H();
        return Unit.INSTANCE;
    }

    /* renamed from: H0 */
    public static final Unit m25474H0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53494l();
        return Unit.INSTANCE;
    }

    /* renamed from: I0 */
    public static final Unit m25475I0(List list, LoginMethod.Social social, C14505a c14505a, InterfaceC15406a navigator) {
        String str;
        List listEmptyList;
        LoginErrorInfo loginErrorInfoM51050a;
        List<SnsAuthInfo> list2;
        String str2;
        Iterator it;
        String str3;
        AccountUiModel.Phone phone;
        SnsAuthInfo snsAuthInfo;
        SnsAuthInfo snsAuthInfo2;
        SnsAuthInfo snsAuthInfo3;
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        String str4 = (list == null || (snsAuthInfo3 = (SnsAuthInfo) CollectionsKt.getOrNull(list, 0)) == null) ? null : snsAuthInfo3.flowSessionId;
        String str5 = (list == null || (snsAuthInfo2 = (SnsAuthInfo) CollectionsKt.getOrNull(list, 0)) == null) ? null : snsAuthInfo2.accessToken;
        String str6 = (list == null || (snsAuthInfo = (SnsAuthInfo) CollectionsKt.getOrNull(list, 0)) == null) ? null : snsAuthInfo.snsTokenSecret;
        if (c14505a == null || (loginErrorInfoM51050a = c14505a.m51050a()) == null || (list2 = loginErrorInfoM51050a.snsAuthInfo) == null) {
            str = str4;
            listEmptyList = CollectionsKt.emptyList();
        } else {
            List<SnsAuthInfo> list3 = list2;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                SnsAuthInfo snsAuthInfo4 = (SnsAuthInfo) it2.next();
                String userId = snsAuthInfo4.userId;
                Intrinsics.checkNotNullExpressionValue(userId, "userId");
                String firstName = snsAuthInfo4.firstName;
                Intrinsics.checkNotNullExpressionValue(firstName, "firstName");
                String lastName = snsAuthInfo4.lastName;
                Intrinsics.checkNotNullExpressionValue(lastName, "lastName");
                String str7 = snsAuthInfo4.avatarUrl;
                if (str7 == null) {
                    str7 = "";
                    str2 = str7;
                } else {
                    str2 = "";
                }
                String str8 = snsAuthInfo4.email;
                if (snsAuthInfo4.formattedPhone != null) {
                    String str9 = snsAuthInfo4.countryCode;
                    it = it2;
                    String str10 = snsAuthInfo4.number;
                    String formattedPhone = snsAuthInfo4.formattedPhone;
                    str3 = str4;
                    Intrinsics.checkNotNullExpressionValue(formattedPhone, "formattedPhone");
                    phone = new AccountUiModel.Phone(str9, str10, formattedPhone);
                } else {
                    it = it2;
                    str3 = str4;
                    phone = null;
                }
                String str11 = snsAuthInfo4.loginType;
                if (str11 == null) {
                    str11 = str2;
                }
                String str12 = snsAuthInfo4.createdAt;
                if (str12 != null) {
                    str2 = str12;
                }
                List<String> listEmptyList2 = snsAuthInfo4.imageUrls;
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                listEmptyList.add(new AccountUiModel(userId, firstName, lastName, str7, str8, phone, str11, new AccountUiModel.LastOrderUiModel(str2, listEmptyList2)));
                it2 = it;
                str4 = str3;
            }
            str = str4;
        }
        InterfaceC15406a.a.m53502b(navigator, null, str, social, str5, str6, listEmptyList, 1, null);
        return Unit.INSTANCE;
    }

    /* renamed from: J0 */
    public static final Unit m25476J0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53497v();
        return Unit.INSTANCE;
    }

    /* renamed from: O0 */
    public static final Unit m25477O0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53486d();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P0 */
    public final void m25478P0(PhoneInitUseCase.AbstractC5717a abstractC5717a) {
        if (abstractC5717a instanceof PhoneInitUseCase.AbstractC5717a.b) {
            RegistrationByPhoneViewModel.InterfaceC6547a interfaceC6547a = this.f21224i;
            LoginVerificationChannel verificationChannel = ((PhoneInitUseCase.AbstractC5717a.b) abstractC5717a).m23085b().getVerificationChannel();
            interfaceC6547a.mo25596o(verificationChannel != null ? LoginVerificationChannelKt.toVerificationChannel(verificationChannel) : null);
        } else {
            if (!(abstractC5717a instanceof PhoneInitUseCase.AbstractC5717a.a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.f21224i.mo25596o(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public final void m25479Q0(String str, PhoneMask phoneMask) {
        List listM25529f;
        PhoneMask phoneMaskM64779a;
        if (phoneMask == null) {
            return;
        }
        Pair pairM64791a = AbstractC20241l.m64791a(str, phoneMask);
        String str2 = (String) pairM64791a.component1();
        String str3 = (String) pairM64791a.component2();
        if (str2 == null || (listM25529f = ((RegistrationByPhoneUiState) this.f21226k.getValue()).m25529f()) == null || (phoneMaskM64779a = AbstractC20239j.m64779a(listM25529f, str2)) == null) {
            return;
        }
        Credential.Phone.PhoneInfo phoneInfo = new Credential.Phone.PhoneInfo(str2, str3);
        Credential.Phone phone = new Credential.Phone(phoneInfo, phoneMaskM64779a.m23298a(phoneInfo.getPhoneNumber()));
        PhoneInitUseCase.AbstractC5717a.b bVar = (PhoneInitUseCase.AbstractC5717a.b) this.f21229n.get(str3);
        if (bVar == null || !C14269b.f42110a.m50357b(str3)) {
            m25504o0(phone);
        } else {
            m25512w0(m25502m0(bVar, phone));
        }
    }

    /* renamed from: R0 */
    private final boolean m25481R0(String str, PhoneMask phoneMask) {
        Object value;
        AbstractC3707a abstractC3707a = StringsKt.isBlank(str) ? AbstractC3707a.a.f12635a : phoneMask == null ? AbstractC3707a.c.f12637a : phoneMask.m23301d(str) ? AbstractC3707a.a.f12635a : !phoneMask.m23302e(str) ? AbstractC3707a.c.f12637a : null;
        InterfaceC18369w0 interfaceC18369w0 = this.f21225j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, RegistrationByPhoneUiState.m25524b((RegistrationByPhoneUiState) value, null, false, abstractC3707a, null, null, null, null, null, 251, null)));
        return abstractC3707a == null;
    }

    /* renamed from: m0 */
    private final ConfirmCodeParams m25502m0(PhoneInitUseCase.AbstractC5717a.b bVar, Credential.Phone phone) {
        return new ConfirmCodeParams(phone, bVar.m23088e(), bVar.m23089f(), VerificationChannelKt.mapToLoginVerificationChannel(bVar.m23087d()), bVar.m23086c(), EntrySource.REGISTRATION, bVar.m23084a(), null, null, 384, null);
    }

    /* renamed from: n0 */
    private final void m25503n0(Function1 function1) {
        InterfaceC18369w0 interfaceC18369w0 = this.f21225j;
        while (true) {
            Object value = interfaceC18369w0.getValue();
            Function1 function12 = function1;
            if (interfaceC18369w0.mo58754e(value, RegistrationByPhoneUiState.m25524b((RegistrationByPhoneUiState) value, null, false, null, null, null, null, null, function12, 127, null))) {
                return;
            } else {
                function1 = function12;
            }
        }
    }

    /* renamed from: o0 */
    private final void m25504o0(Credential.Phone phone) {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new RegistrationByPhoneFreshViewModel$executePhoneInit$1(this, phone, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p0 */
    public final void m25505p0(PhoneInitUseCase.AbstractC5717a.b bVar, Credential.Phone phone) {
        this.f21229n.put(phone.getPhoneInfo().getPhoneNumber(), bVar);
        C14269b.f42110a.m50358c(phone.getPhoneInfo().getPhoneNumber(), bVar.m23086c());
        m25512w0(m25502m0(bVar, phone));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q0 */
    public final void m25506q0(PhoneInitUseCase.AbstractC5717a.a aVar) {
        Object value;
        Object value2;
        Object value3;
        if ((aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.C23615a) || (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.c) || (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.c)) {
            InterfaceC18369w0 interfaceC18369w0 = this.f21225j;
            do {
                value = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value, RegistrationByPhoneUiState.m25524b((RegistrationByPhoneUiState) value, null, false, null, new RegistrationByPhoneUiState.AbstractC6545a.a(aVar.mo23083a()), null, null, null, null, 247, null)));
        } else if (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.b) {
            InterfaceC18369w0 interfaceC18369w02 = this.f21225j;
            do {
                value3 = interfaceC18369w02.getValue();
            } while (!interfaceC18369w02.mo58754e(value3, RegistrationByPhoneUiState.m25524b((RegistrationByPhoneUiState) value3, null, false, null, RegistrationByPhoneUiState.AbstractC6545a.b.f21239a, null, null, null, null, 247, null)));
        } else if ((aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.b) || (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.e)) {
            InterfaceC18369w0 interfaceC18369w03 = this.f21225j;
            do {
                value2 = interfaceC18369w03.getValue();
            } while (!interfaceC18369w03.mo58754e(value2, RegistrationByPhoneUiState.m25524b((RegistrationByPhoneUiState) value2, null, false, new AbstractC3707a.b(((PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a) aVar).mo23083a()), null, null, null, null, null, 251, null)));
        } else {
            if (!(aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.d)) {
                throw new NoWhenBranchMatchedException();
            }
            m25503n0(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.k0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RegistrationByPhoneFreshViewModel.m25507r0((InterfaceC15406a) obj);
                }
            });
        }
    }

    /* renamed from: r0 */
    public static final Unit m25507r0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53497v();
        return Unit.INSTANCE;
    }

    /* renamed from: s0 */
    private final void m25508s0() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f21225j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, RegistrationByPhoneUiState.m25524b((RegistrationByPhoneUiState) value, RegistrationByPhoneUiState.ScreenState.LOADING, false, null, null, null, null, null, null, 254, null)));
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new RegistrationByPhoneFreshViewModel$loadData$2(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m25509t0(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneFreshViewModel$loadLoginConfig$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFreshViewModel$loadLoginConfig$1 r0 = (com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneFreshViewModel$loadLoginConfig$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFreshViewModel$loadLoginConfig$1 r0 = new com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFreshViewModel$loadLoginConfig$1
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
            com.aliexpress.aer.login.tools.data.repositories.d r5 = r4.f21220e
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
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneFreshViewModel.m25509t0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m25510u0(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneFreshViewModel$loadLoginLayout$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFreshViewModel$loadLoginLayout$1 r0 = (com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneFreshViewModel$loadLoginLayout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFreshViewModel$loadLoginLayout$1 r0 = new com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFreshViewModel$loadLoginLayout$1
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
            com.aliexpress.aer.login.data.repositories.r r5 = r4.f21222g
            r0.label = r3
            java.lang.Object r5 = r5.mo22847g(r0)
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
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneFreshViewModel.m25510u0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m25511v0(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneFreshViewModel$loadPhoneMasks$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFreshViewModel$loadPhoneMasks$1 r0 = (com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneFreshViewModel$loadPhoneMasks$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFreshViewModel$loadPhoneMasks$1 r0 = new com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFreshViewModel$loadPhoneMasks$1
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
            com.aliexpress.aer.login.tools.data.repositories.b r5 = r4.f21219d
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
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneFreshViewModel.m25511v0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: w0 */
    private final void m25512w0(final ConfirmCodeParams confirmCodeParams) {
        m25503n0(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.l0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneFreshViewModel.m25513x0(confirmCodeParams, (InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: x0 */
    public static final Unit m25513x0(ConfirmCodeParams confirmCodeParams, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53498w(confirmCodeParams);
        return Unit.INSTANCE;
    }

    /* renamed from: y0 */
    public static final Unit m25514y0(String str, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53500z(str);
        return Unit.INSTANCE;
    }

    /* renamed from: B0 */
    public final void m25515B0() {
        if (m25481R0(this.f21227l, this.f21228m)) {
            AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new RegistrationByPhoneFreshViewModel$onContinueButtonClick$1(this, null), 3, null);
        }
    }

    /* renamed from: C0 */
    public final void m25516C0() {
        m25503n0(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.s0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneFreshViewModel.m25472E0((InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: D */
    public void mo24029D(final String restoreLink, LoginMethod.Social method) {
        Object value;
        Intrinsics.checkNotNullParameter(restoreLink, "restoreLink");
        Intrinsics.checkNotNullParameter(method, "method");
        this.f21224i.mo24629l("", method, null, "Account blocked");
        InterfaceC18369w0 interfaceC18369w0 = this.f21225j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, RegistrationByPhoneUiState.m25524b((RegistrationByPhoneUiState) value, RegistrationByPhoneUiState.ScreenState.SUCCESS, false, null, null, null, null, null, null, 254, null)));
        m25503n0(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.o0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneFreshViewModel.m25514y0(restoreLink, (InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: F */
    public void mo24030F(final C14505a c14505a, final LoginMethod.Social method) {
        Object value;
        LoginErrorInfo loginErrorInfoM51050a;
        Intrinsics.checkNotNullParameter(method, "method");
        InterfaceC18369w0 interfaceC18369w0 = this.f21225j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, RegistrationByPhoneUiState.m25524b((RegistrationByPhoneUiState) value, RegistrationByPhoneUiState.ScreenState.SUCCESS, false, null, null, null, null, null, null, 254, null)));
        final List<SnsAuthInfo> list = (c14505a == null || (loginErrorInfoM51050a = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a.snsAuthInfo;
        m25503n0(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.p0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneFreshViewModel.m25475I0(list, method, c14505a, (InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: F0 */
    public final void m25517F0() {
        this.f21224i.mo25595b();
        m25503n0(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.r0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneFreshViewModel.m25473G0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: K0 */
    public final void m25518K0(String phoneNumber, PhoneMask phoneMask) {
        Object value;
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        if (!Intrinsics.areEqual(this.f21227l, phoneNumber)) {
            InterfaceC18369w0 interfaceC18369w0 = this.f21225j;
            do {
                value = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value, RegistrationByPhoneUiState.m25524b((RegistrationByPhoneUiState) value, null, false, null, null, null, null, null, null, 251, null)));
        }
        this.f21227l = phoneNumber;
        this.f21228m = phoneMask;
    }

    /* renamed from: L0 */
    public final void m25519L0() {
        this.f21224i.mo25597w();
    }

    /* renamed from: M0 */
    public final void m25520M0() {
        m25508s0();
    }

    /* renamed from: N0 */
    public final void m25521N0() {
        m25503n0(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.q0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneFreshViewModel.m25477O0((InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: a */
    public void mo24037a() {
        m25503n0(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.t0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneFreshViewModel.m25476J0((InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: b */
    public void mo24038b() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f21225j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, RegistrationByPhoneUiState.m25524b((RegistrationByPhoneUiState) value, RegistrationByPhoneUiState.ScreenState.LOADING, false, null, null, null, null, null, null, 254, null)));
    }

    public final void clean() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f21225j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, RegistrationByPhoneUiState.m25524b((RegistrationByPhoneUiState) value, null, false, null, null, null, null, null, null, SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, null)));
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: n */
    public void mo24046n(LoginMethod.Social method) {
        Object value;
        Intrinsics.checkNotNullParameter(method, "method");
        this.f21224i.mo24629l("", method, null, "User cancelled sns flow");
        InterfaceC18369w0 interfaceC18369w0 = this.f21225j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, RegistrationByPhoneUiState.m25524b((RegistrationByPhoneUiState) value, RegistrationByPhoneUiState.ScreenState.SUCCESS, false, null, null, null, null, null, null, 254, null)));
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: p */
    public void mo24050p(C14505a c14505a, LoginMethod.Social method) {
        Object value;
        LoginErrorInfo loginErrorInfoM51050a;
        LoginErrorInfo loginErrorInfoM51050a2;
        Intrinsics.checkNotNullParameter(method, "method");
        this.f21224i.mo24629l("", method, c14505a != null ? c14505a.m51051b() : null, (c14505a == null || (loginErrorInfoM51050a2 = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a2.err_msg);
        InterfaceC18369w0 interfaceC18369w0 = this.f21225j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, RegistrationByPhoneUiState.m25524b((RegistrationByPhoneUiState) value, RegistrationByPhoneUiState.ScreenState.SUCCESS, false, null, new RegistrationByPhoneUiState.AbstractC6545a.a((c14505a == null || (loginErrorInfoM51050a = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a.err_msg), null, null, null, null, 246, null)));
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: q */
    public void mo24051q(C14506b c14506b, LoginMethod.Social method) {
        Object value;
        Intrinsics.checkNotNullParameter(method, "method");
        this.f21221f.mo22944a(method);
        this.f21224i.mo25081F("", method, c14506b != null ? c14506b.m51053b() : null);
        m25503n0(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneFreshViewModel.m25474H0((InterfaceC15406a) obj);
            }
        });
        InterfaceC18369w0 interfaceC18369w0 = this.f21225j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, RegistrationByPhoneUiState.m25524b((RegistrationByPhoneUiState) value, RegistrationByPhoneUiState.ScreenState.SUCCESS, false, null, null, null, null, null, null, 254, null)));
    }

    /* renamed from: s */
    public final InterfaceC18308h1 m25522s() {
        return this.f21226k;
    }

    /* renamed from: z0 */
    public final void m25523z0() {
        m25503n0(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.n0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneFreshViewModel.m25471A0((InterfaceC15406a) obj);
            }
        });
    }
}
