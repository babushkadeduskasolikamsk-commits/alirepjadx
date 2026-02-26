package p301ik;

import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import com.aliexpress.aer.login.data.models.RegistrationParams;
import com.aliexpress.aer.login.data.models.SnsProfile;
import com.aliexpress.aer.login.data.models.SuggestedAccount;
import com.aliexpress.aer.login.p077ui.social.InterfaceC6767n;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.aliexpress.aer.login.tools.dto.Credential;
import java.util.List;
import p040bl.InterfaceC3414c;

/* renamed from: ik.a */
/* loaded from: classes4.dex */
public interface InterfaceC15406a extends InterfaceC3414c {

    /* renamed from: ik.a$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m53501a(InterfaceC15406a interfaceC15406a, Credential.Email email, boolean z11, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toEnterPassword");
            }
            if ((i11 & 2) != 0) {
                z11 = false;
            }
            interfaceC15406a.mo53492j(email, z11);
        }

        /* renamed from: b */
        public static /* synthetic */ void m53502b(InterfaceC15406a interfaceC15406a, Credential.Phone phone, String str, LoginMethod.Social social, String str2, String str3, List list, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toMergeSocial");
            }
            if ((i11 & 1) != 0) {
                phone = null;
            }
            if ((i11 & 2) != 0) {
                str = null;
            }
            if ((i11 & 4) != 0) {
                social = null;
            }
            if ((i11 & 8) != 0) {
                str2 = null;
            }
            if ((i11 & 16) != 0) {
                str3 = null;
            }
            interfaceC15406a.mo53491i(phone, str, social, str2, str3, list);
        }
    }

    /* renamed from: A */
    void mo53479A();

    /* renamed from: B */
    void mo53480B(LoginMethod.Social social, String str, String str2, String str3);

    /* renamed from: C */
    void mo53481C(String str);

    /* renamed from: D */
    void mo53482D();

    /* renamed from: E */
    void mo53483E();

    /* renamed from: F */
    void mo53484F(LoginMethod.Social social, InterfaceC6767n interfaceC6767n);

    /* renamed from: H */
    void mo53485H();

    /* renamed from: d */
    void mo53486d();

    /* renamed from: e */
    void mo53487e(String str, SuggestedAccount suggestedAccount, RegistrationParams registrationParams);

    /* renamed from: f */
    void mo53488f(SnsProfile snsProfile, String str, RegistrationParams registrationParams);

    void finish();

    /* renamed from: g */
    void mo53489g(String str, String str2, String str3, String str4, String str5);

    /* renamed from: h */
    void mo53490h(RegistrationParams registrationParams);

    /* renamed from: i */
    void mo53491i(Credential.Phone phone, String str, LoginMethod.Social social, String str2, String str3, List list);

    /* renamed from: j */
    void mo53492j(Credential.Email email, boolean z11);

    /* renamed from: k */
    void mo53493k(String str);

    /* renamed from: l */
    void mo53494l();

    /* renamed from: m */
    void mo53495m(String str, String str2, String str3, String str4);

    /* renamed from: t */
    void mo53496t(String str);

    /* renamed from: v */
    void mo53497v();

    /* renamed from: w */
    void mo53498w(ConfirmCodeParams confirmCodeParams);

    /* renamed from: x */
    void mo53499x();

    /* renamed from: z */
    void mo53500z(String str);
}
