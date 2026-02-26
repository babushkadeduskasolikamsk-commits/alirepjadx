package com.aliexpress.aer.login.p077ui.social.again;

import android.content.Context;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.data.repositories.InterfaceC5688j0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.AccountUiModel;
import com.aliexpress.aer.login.p077ui.social.InterfaceC6767n;
import com.aliexpress.aer.login.p077ui.social.again.LoginBySocialAgainUiState;
import com.aliexpress.aer.login.tools.AbstractC5773e;
import com.aliexpress.aer.login.tools.LoginMethod;
import fk.C14505a;
import fk.C14506b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18299e1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p301ik.InterfaceC15406a;

/* loaded from: classes4.dex */
public final class LoginBySocialAgainFreshViewModel extends AbstractC2165o0 implements InterfaceC6767n {

    /* renamed from: d */
    public final InterfaceC5688j0 f21493d;

    /* renamed from: e */
    public final InterfaceC5703r f21494e;

    /* renamed from: f */
    public final InterfaceC6714a f21495f;

    /* renamed from: g */
    public final InterfaceC18369w0 f21496g;

    /* renamed from: h */
    public final InterfaceC18308h1 f21497h;

    /* renamed from: i */
    public final String f21498i;

    /* renamed from: j */
    public LoginMethod.Social f21499j;

    /* renamed from: k */
    public String f21500k;

    /* renamed from: l */
    public String f21501l;

    public LoginBySocialAgainFreshViewModel(InterfaceC5688j0 socialLocalRepository, InterfaceC5703r layoutRepository, InterfaceC6714a analytics) {
        Intrinsics.checkNotNullParameter(socialLocalRepository, "socialLocalRepository");
        Intrinsics.checkNotNullParameter(layoutRepository, "layoutRepository");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f21493d = socialLocalRepository;
        this.f21494e = layoutRepository;
        this.f21495f = analytics;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new LoginBySocialAgainUiState(null, false, null, null, null, null, 63, null));
        this.f21496g = interfaceC18369w0M58842a;
        this.f21497h = AbstractC18300f.m58812e0(interfaceC18369w0M58842a, AbstractC2167p0.m10401a(this), InterfaceC18299e1.f53512a.m58775a(), interfaceC18369w0M58842a.getValue());
        this.f21498i = "Relogin";
        this.f21499j = LoginMethod.Social.C5748Vk.f19761a;
        this.f21500k = "";
        analytics.mo23383i("Relogin", "Sign_In_With_Sns_Exposure");
    }

    /* renamed from: b0 */
    private final void m25894b0(Function1 function1) {
        InterfaceC18369w0 interfaceC18369w0 = this.f21496g;
        while (true) {
            Object value = interfaceC18369w0.getValue();
            Function1 function12 = function1;
            if (interfaceC18369w0.mo58754e(value, LoginBySocialAgainUiState.m25908b((LoginBySocialAgainUiState) value, null, false, null, null, null, function12, 31, null))) {
                return;
            } else {
                function1 = function12;
            }
        }
    }

    /* renamed from: e0 */
    public static final Unit m25895e0(String str, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53500z(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g0 */
    public static final Unit m25896g0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53479A();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i0 */
    public static final Unit m25897i0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53482D();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j0 */
    public static final Unit m25898j0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53494l();
        return Unit.INSTANCE;
    }

    /* renamed from: l0 */
    public static final Unit m25899l0(List list, LoginMethod.Social social, C14505a c14505a, InterfaceC15406a navigator) {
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

    /* renamed from: m0 */
    public static final Unit m25900m0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53497v();
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: D */
    public void mo24029D(final String restoreLink, LoginMethod.Social method) {
        Object value;
        Intrinsics.checkNotNullParameter(restoreLink, "restoreLink");
        Intrinsics.checkNotNullParameter(method, "method");
        this.f21495f.mo24629l("", method, null, "Account blocked");
        InterfaceC18369w0 interfaceC18369w0 = this.f21496g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginBySocialAgainUiState.m25908b((LoginBySocialAgainUiState) value, null, false, null, null, null, null, 61, null)));
        m25894b0(new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainFreshViewModel.m25895e0(restoreLink, (InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: F */
    public void mo24030F(final C14505a c14505a, final LoginMethod.Social method) {
        Object value;
        LoginErrorInfo loginErrorInfoM51050a;
        Intrinsics.checkNotNullParameter(method, "method");
        InterfaceC18369w0 interfaceC18369w0 = this.f21496g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginBySocialAgainUiState.m25908b((LoginBySocialAgainUiState) value, null, false, null, null, null, null, 61, null)));
        final List<SnsAuthInfo> list = (c14505a == null || (loginErrorInfoM51050a = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a.snsAuthInfo;
        m25894b0(new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainFreshViewModel.m25899l0(list, method, c14505a, (InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: a */
    public void mo24037a() {
        m25894b0(new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainFreshViewModel.m25900m0((InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: b */
    public void mo24038b() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f21496g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginBySocialAgainUiState.m25908b((LoginBySocialAgainUiState) value, null, true, null, null, null, null, 61, null)));
    }

    /* renamed from: c0 */
    public final void m25901c0(LoginMethod.Social socialLoginMethod, String str, String str2, String analyticsPage, Context context) {
        Intrinsics.checkNotNullParameter(socialLoginMethod, "socialLoginMethod");
        Intrinsics.checkNotNullParameter(analyticsPage, "analyticsPage");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f21499j = socialLoginMethod;
        if (str == null) {
            str = "";
        }
        this.f21500k = str;
        this.f21501l = str2;
        this.f21495f.mo25950k(analyticsPage, context);
        m25902d0();
    }

    public final void clean() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f21496g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginBySocialAgainUiState.m25908b((LoginBySocialAgainUiState) value, null, false, null, null, null, null, 19, null)));
    }

    /* renamed from: d0 */
    public final void m25902d0() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f21496g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginBySocialAgainUiState.m25908b((LoginBySocialAgainUiState) value, LoginBySocialAgainUiState.ScreenState.LOADING, false, null, null, null, null, 62, null)));
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginBySocialAgainFreshViewModel$loadLayout$2(this, null), 3, null);
    }

    /* renamed from: f0 */
    public final void m25903f0() {
        this.f21495f.mo25949a();
        m25894b0(new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainFreshViewModel.m25896g0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: h0 */
    public final void m25904h0() {
        this.f21495f.mo23425C(this.f21498i, LoginFlow.Social.f19320b);
        m25894b0(new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainFreshViewModel.m25897i0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: k0 */
    public final void m25905k0() {
        Object value;
        Object value2;
        InterfaceC18369w0 interfaceC18369w0 = this.f21496g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginBySocialAgainUiState.m25908b((LoginBySocialAgainUiState) value, null, true, null, null, null, null, 61, null)));
        this.f21495f.mo25951v(AbstractC5773e.m23273d(this.f21499j), null);
        InterfaceC18369w0 interfaceC18369w02 = this.f21496g;
        do {
            value2 = interfaceC18369w02.getValue();
        } while (!interfaceC18369w02.mo58754e(value2, LoginBySocialAgainUiState.m25908b((LoginBySocialAgainUiState) value2, null, false, new LoginBySocialAgainUiState.C6712a(this.f21499j, null), null, null, null, 59, null)));
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: n */
    public void mo24046n(LoginMethod.Social method) {
        Object value;
        Intrinsics.checkNotNullParameter(method, "method");
        this.f21495f.mo24629l("", method, null, "User cancelled sns flow");
        InterfaceC18369w0 interfaceC18369w0 = this.f21496g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginBySocialAgainUiState.m25908b((LoginBySocialAgainUiState) value, null, false, null, null, null, null, 61, null)));
    }

    /* renamed from: n0 */
    public final void m25906n0() {
        m25902d0();
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: p */
    public void mo24050p(C14505a c14505a, LoginMethod.Social method) {
        Object value;
        LoginErrorInfo loginErrorInfoM51050a;
        Intrinsics.checkNotNullParameter(method, "method");
        this.f21495f.mo24629l("", method, c14505a != null ? c14505a.m51051b() : null, (c14505a == null || (loginErrorInfoM51050a = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a.err_msg);
        InterfaceC18369w0 interfaceC18369w0 = this.f21496g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginBySocialAgainUiState.m25908b((LoginBySocialAgainUiState) value, null, false, null, new LoginBySocialAgainUiState.AbstractC6713b.a(null), null, null, 53, null)));
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: q */
    public void mo24051q(C14506b c14506b, LoginMethod.Social method) {
        Object value;
        Intrinsics.checkNotNullParameter(method, "method");
        this.f21495f.mo25081F("", method, c14506b != null ? c14506b.m51053b() : null);
        this.f21493d.mo22944a(method);
        InterfaceC18369w0 interfaceC18369w0 = this.f21496g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginBySocialAgainUiState.m25908b((LoginBySocialAgainUiState) value, null, false, null, null, null, null, 61, null)));
        m25894b0(new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainFreshViewModel.m25898j0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: s */
    public final InterfaceC18308h1 m25907s() {
        return this.f21497h;
    }
}
