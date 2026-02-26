package com.aliexpress.aer.login.p077ui.loginUnified.fresh;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import cl.AbstractC3707a;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import com.aliexpress.aer.login.data.repositories.InterfaceC5688j0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.p077ui.AbstractC6455n;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.AccountUiModel;
import com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedViewModel;
import com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedUiState;
import com.aliexpress.aer.login.p077ui.social.InterfaceC6767n;
import com.aliexpress.aer.login.tools.AbstractC5751b;
import com.aliexpress.aer.login.tools.EntrySource;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannel;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannelKt;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.aliexpress.aer.login.tools.dto.VerificationChannelKt;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import com.taobao.accs.data.Message;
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
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18299e1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p191el.C14269b;
import p301ik.InterfaceC15406a;
import pk.AbstractC20239j;
import pk.AbstractC20241l;
import pk.AbstractC20244o;

/* loaded from: classes4.dex */
public final class LoginUnifiedFreshViewModel extends AbstractC2165o0 implements InterfaceC6767n {

    /* renamed from: d */
    public final InterfaceC5757b f20988d;

    /* renamed from: e */
    public final InterfaceC5759d f20989e;

    /* renamed from: f */
    public final PhoneInitUseCase f20990f;

    /* renamed from: g */
    public final InterfaceC5688j0 f20991g;

    /* renamed from: h */
    public final InterfaceC5703r f20992h;

    /* renamed from: i */
    public final LoginUnifiedViewModel.InterfaceC6366a f20993i;

    /* renamed from: j */
    public final InterfaceC18369w0 f20994j;

    /* renamed from: k */
    public final InterfaceC18308h1 f20995k;

    /* renamed from: l */
    public String f20996l;

    /* renamed from: m */
    public final Map f20997m;

    public LoginUnifiedFreshViewModel(InterfaceC5757b getPhoneMasksRepository, InterfaceC5759d loginConfigRepository, PhoneInitUseCase phoneInitUseCase, InterfaceC5688j0 socialLocalRepository, InterfaceC5703r layoutRepository, LoginUnifiedViewModel.InterfaceC6366a analytics) {
        Intrinsics.checkNotNullParameter(getPhoneMasksRepository, "getPhoneMasksRepository");
        Intrinsics.checkNotNullParameter(loginConfigRepository, "loginConfigRepository");
        Intrinsics.checkNotNullParameter(phoneInitUseCase, "phoneInitUseCase");
        Intrinsics.checkNotNullParameter(socialLocalRepository, "socialLocalRepository");
        Intrinsics.checkNotNullParameter(layoutRepository, "layoutRepository");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f20988d = getPhoneMasksRepository;
        this.f20989e = loginConfigRepository;
        this.f20990f = phoneInitUseCase;
        this.f20991g = socialLocalRepository;
        this.f20992h = layoutRepository;
        this.f20993i = analytics;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new LoginUnifiedUiState(null, false, null, null, null, null, null, null, null, null, Message.EXT_HEADER_VALUE_MAX_LEN, null));
        this.f20994j = interfaceC18369w0M58842a;
        this.f20995k = AbstractC18300f.m58812e0(interfaceC18369w0M58842a, AbstractC2167p0.m10401a(this), InterfaceC18299e1.f53512a.m58775a(), interfaceC18369w0M58842a.getValue());
        this.f20996l = "";
        this.f20997m = new LinkedHashMap();
        analytics.mo25059g();
        m25164q0();
    }

    /* renamed from: B0 */
    public static final Unit m25129B0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53479A();
        return Unit.INSTANCE;
    }

    /* renamed from: G0 */
    public static final Unit m25130G0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53499x();
        return Unit.INSTANCE;
    }

    /* renamed from: I0 */
    public static final Unit m25131I0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53485H();
        return Unit.INSTANCE;
    }

    /* renamed from: J0 */
    public static final Unit m25132J0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53494l();
        return Unit.INSTANCE;
    }

    /* renamed from: K0 */
    public static final Unit m25133K0(List list, LoginMethod.Social social, C14505a c14505a, InterfaceC15406a navigator) {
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

    /* renamed from: L0 */
    public static final Unit m25134L0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53497v();
        return Unit.INSTANCE;
    }

    /* renamed from: P0 */
    public static final Unit m25135P0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53486d();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public final void m25136Q0(PhoneInitUseCase.AbstractC5717a abstractC5717a) {
        if (!(abstractC5717a instanceof PhoneInitUseCase.AbstractC5717a.b)) {
            if (!(abstractC5717a instanceof PhoneInitUseCase.AbstractC5717a.a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.f20993i.mo25056H(AbstractC6455n.b.f21075b, null, null);
        } else {
            LoginUnifiedViewModel.InterfaceC6366a interfaceC6366a = this.f20993i;
            AbstractC6455n.b bVar = AbstractC6455n.b.f21075b;
            LoginVerificationChannel verificationChannel = ((PhoneInitUseCase.AbstractC5717a.b) abstractC5717a).m23085b().getVerificationChannel();
            interfaceC6366a.mo25056H(bVar, verificationChannel != null ? LoginVerificationChannelKt.toVerificationChannel(verificationChannel) : null, Boolean.TRUE);
        }
    }

    /* renamed from: R0 */
    private final void m25138R0(AbstractC20244o.b bVar) {
        List listM25190h;
        PhoneMask phoneMaskM64779a;
        Pair pairM64791a = AbstractC20241l.m64791a(bVar.m64798c(), bVar.m64797b());
        String str = (String) pairM64791a.component1();
        String str2 = (String) pairM64791a.component2();
        if (str == null || (listM25190h = ((LoginUnifiedUiState) this.f20995k.getValue()).m25190h()) == null || (phoneMaskM64779a = AbstractC20239j.m64779a(listM25190h, str)) == null) {
            return;
        }
        Credential.Phone.PhoneInfo phoneInfo = new Credential.Phone.PhoneInfo(str, str2);
        Credential.Phone phone = new Credential.Phone(phoneInfo, phoneMaskM64779a.m23298a(phoneInfo.getPhoneNumber()));
        PhoneInitUseCase.AbstractC5717a.b bVar2 = (PhoneInitUseCase.AbstractC5717a.b) this.f20997m.get(phoneInfo.getPhoneNumber());
        if (bVar2 == null || !C14269b.f42110a.m50357b(phoneInfo.getPhoneNumber())) {
            m25160m0(phone);
        } else {
            m25167u0(m25158k0(bVar2, phone));
        }
    }

    /* renamed from: S0 */
    private final boolean m25140S0(AbstractC20244o abstractC20244o) {
        Object value;
        Object value2;
        if (StringsKt.isBlank(abstractC20244o.m64795a())) {
            InterfaceC18369w0 interfaceC18369w0 = this.f20994j;
            do {
                value2 = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value2, LoginUnifiedUiState.m25183b((LoginUnifiedUiState) value2, null, false, null, null, AbstractC3707a.a.f12635a, null, null, null, null, null, 1007, null)));
            return false;
        }
        AbstractC3707a abstractC3707a = null;
        if (abstractC20244o instanceof AbstractC20244o.a) {
            if (!AbstractC5751b.m23197a(((AbstractC20244o.a) abstractC20244o).m64796b())) {
                abstractC3707a = AbstractC3707a.c.f12637a;
            }
        } else {
            if (!(abstractC20244o instanceof AbstractC20244o.b)) {
                throw new NoWhenBranchMatchedException();
            }
            AbstractC20244o.b bVar = (AbstractC20244o.b) abstractC20244o;
            if (bVar.m64797b().m23301d(bVar.m64798c())) {
                abstractC3707a = AbstractC3707a.a.f12635a;
            } else if (!bVar.m64797b().m23302e(bVar.m64798c())) {
                abstractC3707a = AbstractC3707a.c.f12637a;
            }
        }
        AbstractC3707a abstractC3707a2 = abstractC3707a;
        InterfaceC18369w0 interfaceC18369w02 = this.f20994j;
        do {
            value = interfaceC18369w02.getValue();
        } while (!interfaceC18369w02.mo58754e(value, LoginUnifiedUiState.m25183b((LoginUnifiedUiState) value, null, false, null, null, abstractC3707a2, null, null, null, null, null, 1007, null)));
        return abstractC3707a2 == null;
    }

    /* renamed from: k0 */
    private final ConfirmCodeParams m25158k0(PhoneInitUseCase.AbstractC5717a.b bVar, Credential.Phone phone) {
        return new ConfirmCodeParams(phone, bVar.m23088e(), bVar.m23089f(), VerificationChannelKt.mapToLoginVerificationChannel(bVar.m23087d()), bVar.m23086c(), EntrySource.LOGIN, bVar.m23084a(), null, null, 384, null);
    }

    /* renamed from: l0 */
    private final void m25159l0(Function1 function1) {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20994j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginUnifiedUiState.m25183b((LoginUnifiedUiState) value, null, false, null, null, null, null, null, null, null, function1, 511, null)));
    }

    /* renamed from: m0 */
    private final void m25160m0(Credential.Phone phone) {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20994j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginUnifiedUiState.m25183b((LoginUnifiedUiState) value, LoginUnifiedUiState.ScreenState.LOADING, false, null, null, null, null, null, null, null, null, 1022, null)));
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginUnifiedFreshViewModel$executePhoneInit$2(this, phone, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n0 */
    public final void m25161n0(PhoneInitUseCase.AbstractC5717a.a aVar) {
        Object value;
        Object value2;
        Object value3;
        if ((aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.C23615a) || (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.c) || (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.c)) {
            InterfaceC18369w0 interfaceC18369w0 = this.f20994j;
            do {
                value = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value, LoginUnifiedUiState.m25183b((LoginUnifiedUiState) value, null, false, null, null, null, new LoginUnifiedUiState.AbstractC6387a.a(aVar.mo23083a()), null, null, null, null, 991, null)));
        } else if (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.b) {
            InterfaceC18369w0 interfaceC18369w02 = this.f20994j;
            do {
                value3 = interfaceC18369w02.getValue();
            } while (!interfaceC18369w02.mo58754e(value3, LoginUnifiedUiState.m25183b((LoginUnifiedUiState) value3, null, false, null, null, null, LoginUnifiedUiState.AbstractC6387a.b.f21009a, null, null, null, null, 991, null)));
        } else if ((aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.b) || (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.e)) {
            InterfaceC18369w0 interfaceC18369w03 = this.f20994j;
            do {
                value2 = interfaceC18369w03.getValue();
            } while (!interfaceC18369w03.mo58754e(value2, LoginUnifiedUiState.m25183b((LoginUnifiedUiState) value2, null, false, null, null, new AbstractC3707a.b(((PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a) aVar).mo23083a()), null, null, null, null, null, 1007, null)));
        } else {
            if (!(aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.d)) {
                throw new NoWhenBranchMatchedException();
            }
            m25159l0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.t
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginUnifiedFreshViewModel.m25162o0((InterfaceC15406a) obj);
                }
            });
        }
    }

    /* renamed from: o0 */
    public static final Unit m25162o0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53497v();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p0 */
    public final void m25163p0(PhoneInitUseCase.AbstractC5717a.b bVar, Credential.Phone phone) {
        this.f20997m.put(phone.getPhoneInfo().getPhoneNumber(), bVar);
        C14269b.f42110a.m50358c(phone.getPhoneInfo().getPhoneNumber(), bVar.m23086c());
        m25167u0(m25158k0(bVar, phone));
    }

    /* renamed from: q0 */
    private final void m25164q0() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20994j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginUnifiedUiState.m25183b((LoginUnifiedUiState) value, LoginUnifiedUiState.ScreenState.LOADING, false, null, null, null, null, null, null, null, null, 1022, null)));
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginUnifiedFreshViewModel$loadData$2(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m25165r0(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedFreshViewModel$loadLoginConfig$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshViewModel$loadLoginConfig$1 r0 = (com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedFreshViewModel$loadLoginConfig$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshViewModel$loadLoginConfig$1 r0 = new com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshViewModel$loadLoginConfig$1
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
            com.aliexpress.aer.login.tools.data.repositories.d r5 = r4.f20989e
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
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedFreshViewModel.m25165r0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m25166t0(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedFreshViewModel$loadPhoneMasks$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshViewModel$loadPhoneMasks$1 r0 = (com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedFreshViewModel$loadPhoneMasks$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshViewModel$loadPhoneMasks$1 r0 = new com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshViewModel$loadPhoneMasks$1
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
            com.aliexpress.aer.login.tools.data.repositories.b r5 = r4.f20988d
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
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedFreshViewModel.m25166t0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: u0 */
    private final void m25167u0(final ConfirmCodeParams confirmCodeParams) {
        m25159l0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFreshViewModel.m25168v0(confirmCodeParams, (InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: v0 */
    public static final Unit m25168v0(ConfirmCodeParams confirmCodeParams, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53498w(confirmCodeParams);
        return Unit.INSTANCE;
    }

    /* renamed from: w0 */
    public static final Unit m25169w0(String str, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53500z(str);
        return Unit.INSTANCE;
    }

    /* renamed from: z0 */
    public static final Unit m25170z0(AbstractC20244o abstractC20244o, LoginUnifiedFreshViewModel loginUnifiedFreshViewModel, InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        InterfaceC15406a.a.m53501a(navigator, new Credential.Email(((AbstractC20244o.a) abstractC20244o).m64796b(), loginUnifiedFreshViewModel.f20996l), false, 2, null);
        return Unit.INSTANCE;
    }

    /* renamed from: A0 */
    public final void m25171A0() {
        this.f20993i.mo25057O();
        m25159l0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFreshViewModel.m25129B0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: C0 */
    public final void m25172C0(AbstractC20244o abstractC20244o) {
        AbstractC20244o type = abstractC20244o;
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC18369w0 interfaceC18369w0 = this.f20994j;
        while (true) {
            Object value = interfaceC18369w0.getValue();
            if (interfaceC18369w0.mo58754e(value, LoginUnifiedUiState.m25183b((LoginUnifiedUiState) value, null, false, type, null, null, null, null, null, null, null, 1003, null))) {
                return;
            } else {
                type = abstractC20244o;
            }
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: D */
    public void mo24029D(final String restoreLink, LoginMethod.Social method) {
        Object value;
        Intrinsics.checkNotNullParameter(restoreLink, "restoreLink");
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20993i.mo24629l("", method, null, "Account blocked");
        InterfaceC18369w0 interfaceC18369w0 = this.f20994j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginUnifiedUiState.m25183b((LoginUnifiedUiState) value, LoginUnifiedUiState.ScreenState.SUCCESS, false, null, null, null, null, null, null, null, null, 1022, null)));
        m25159l0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFreshViewModel.m25169w0(restoreLink, (InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: E0 */
    public final void m25173E0() {
        this.f20993i.mo25060p();
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: F */
    public void mo24030F(final C14505a c14505a, final LoginMethod.Social method) {
        Object value;
        LoginErrorInfo loginErrorInfoM51050a;
        Intrinsics.checkNotNullParameter(method, "method");
        InterfaceC18369w0 interfaceC18369w0 = this.f20994j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginUnifiedUiState.m25183b((LoginUnifiedUiState) value, LoginUnifiedUiState.ScreenState.SUCCESS, false, null, null, null, null, null, null, null, null, 1022, null)));
        final List<SnsAuthInfo> list = (c14505a == null || (loginErrorInfoM51050a = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a.snsAuthInfo;
        m25159l0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFreshViewModel.m25133K0(list, method, c14505a, (InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: F0 */
    public final void m25174F0() {
        m25159l0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFreshViewModel.m25130G0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: H0 */
    public final void m25175H0() {
        this.f20993i.mo25058b();
        m25159l0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFreshViewModel.m25131I0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: M0 */
    public final void m25176M0(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        if (((LoginUnifiedUiState) this.f20995k.getValue()).m25186d() instanceof AbstractC20244o.a) {
            this.f20996l = password;
        }
    }

    /* renamed from: N0 */
    public final void m25177N0() {
        m25164q0();
    }

    /* renamed from: O0 */
    public final void m25178O0() {
        m25159l0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFreshViewModel.m25135P0((InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: a */
    public void mo24037a() {
        m25159l0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFreshViewModel.m25134L0((InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: b */
    public void mo24038b() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20994j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginUnifiedUiState.m25183b((LoginUnifiedUiState) value, LoginUnifiedUiState.ScreenState.LOADING, false, null, null, null, null, null, null, null, null, 1022, null)));
    }

    public final void clean() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20994j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginUnifiedUiState.m25183b((LoginUnifiedUiState) value, null, false, null, null, null, null, null, null, null, null, 479, null)));
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: n */
    public void mo24046n(LoginMethod.Social method) {
        Object value;
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20993i.mo24629l("", method, null, "User cancelled sns flow");
        InterfaceC18369w0 interfaceC18369w0 = this.f20994j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginUnifiedUiState.m25183b((LoginUnifiedUiState) value, LoginUnifiedUiState.ScreenState.SUCCESS, false, null, null, null, null, null, null, null, null, 1022, null)));
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: p */
    public void mo24050p(C14505a c14505a, LoginMethod.Social method) {
        Object value;
        LoginErrorInfo loginErrorInfoM51050a;
        LoginErrorInfo loginErrorInfoM51050a2;
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20993i.mo24629l("", method, c14505a != null ? c14505a.m51051b() : null, (c14505a == null || (loginErrorInfoM51050a2 = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a2.err_msg);
        InterfaceC18369w0 interfaceC18369w0 = this.f20994j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginUnifiedUiState.m25183b((LoginUnifiedUiState) value, LoginUnifiedUiState.ScreenState.SUCCESS, false, null, null, null, new LoginUnifiedUiState.AbstractC6387a.a((c14505a == null || (loginErrorInfoM51050a = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a.err_msg), null, null, null, null, 990, null)));
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: q */
    public void mo24051q(C14506b c14506b, LoginMethod.Social method) {
        Object value;
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20991g.mo22944a(method);
        this.f20993i.mo25081F("", method, c14506b != null ? c14506b.m51053b() : null);
        m25159l0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedFreshViewModel.m25132J0((InterfaceC15406a) obj);
            }
        });
        InterfaceC18369w0 interfaceC18369w0 = this.f20994j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginUnifiedUiState.m25183b((LoginUnifiedUiState) value, LoginUnifiedUiState.ScreenState.SUCCESS, false, null, null, null, null, null, null, null, null, 1022, null)));
    }

    /* renamed from: s */
    public final InterfaceC18308h1 m25179s() {
        return this.f20995k;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: s0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m25180s0(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedFreshViewModel$loadLoginLayout$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshViewModel$loadLoginLayout$1 r0 = (com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedFreshViewModel$loadLoginLayout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshViewModel$loadLoginLayout$1 r0 = new com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshViewModel$loadLoginLayout$1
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
            com.aliexpress.aer.login.data.repositories.r r5 = r4.f20992h
            r0.label = r3
            java.lang.Object r5 = r5.mo22844d(r0)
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
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedFreshViewModel.m25180s0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: x0 */
    public final void m25181x0() {
        this.f20993i.mo25061t();
    }

    /* renamed from: y0 */
    public final void m25182y0() {
        Object value;
        final AbstractC20244o abstractC20244oM25186d = ((LoginUnifiedUiState) this.f20995k.getValue()).m25186d();
        if (abstractC20244oM25186d == null) {
            abstractC20244oM25186d = new AbstractC20244o.a(null, 1, null);
        }
        if (m25140S0(abstractC20244oM25186d)) {
            if (abstractC20244oM25186d instanceof AbstractC20244o.b) {
                m25138R0((AbstractC20244o.b) abstractC20244oM25186d);
                return;
            }
            if (!(abstractC20244oM25186d instanceof AbstractC20244o.a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.f20993i.mo25056H(AbstractC6455n.a.f21074b, VerificationChannel.EMAIL, null);
            InterfaceC18369w0 interfaceC18369w0 = this.f20994j;
            do {
                value = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value, LoginUnifiedUiState.m25183b((LoginUnifiedUiState) value, LoginUnifiedUiState.ScreenState.SUCCESS, false, null, null, null, null, null, null, null, null, 1022, null)));
            m25159l0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.a0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginUnifiedFreshViewModel.m25170z0(abstractC20244oM25186d, this, (InterfaceC15406a) obj);
                }
            });
        }
    }
}
