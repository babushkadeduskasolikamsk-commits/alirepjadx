package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import com.alibaba.aliexpress.masonry.track.InterfaceC4085d;
import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.data.models.SignInType;
import com.aliexpress.aer.login.p077ui.InterfaceC5792a;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannel;

/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.b */
/* loaded from: classes4.dex */
public interface InterfaceC6292b extends InterfaceC5792a {

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.b$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m24902a(InterfaceC6292b interfaceC6292b, Integer num, String str, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRegisterError");
            }
            if ((i11 & 1) != 0) {
                num = null;
            }
            interfaceC6292b.mo24897L(num, str);
        }
    }

    /* renamed from: B */
    void mo24892B(SignInType signInType, String str);

    /* renamed from: D */
    void mo24893D(InterfaceC4085d interfaceC4085d);

    /* renamed from: E */
    void mo24894E(SignInType signInType, LoginVerificationChannel loginVerificationChannel, String str, int i11);

    /* renamed from: I */
    void mo24895I(SignInType signInType, LoginVerificationChannel loginVerificationChannel, String str, int i11);

    /* renamed from: K */
    void mo24896K(SignInType signInType, String str);

    /* renamed from: L */
    void mo24897L(Integer num, String str);

    /* renamed from: f */
    void mo24898f();

    /* renamed from: j */
    void mo24899j(LoginFlow loginFlow);

    /* renamed from: m */
    void mo24900m(int i11);

    /* renamed from: y */
    void mo24901y(String str);
}
