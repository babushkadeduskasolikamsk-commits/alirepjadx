package com.aliexpress.aer.login.p077ui.loginByEmail;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.aliexpress.aer.login.p077ui.AbstractC5821i;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.ui.loginByEmail.e */
/* loaded from: classes4.dex */
public abstract class AbstractC5956e extends AbstractC5821i implements InterfaceC5971j {

    /* renamed from: R0 */
    public final Function2 f20189R0;

    public AbstractC5956e(int i11) {
        super(i11);
        this.f20189R0 = new Function2() { // from class: com.aliexpress.aer.login.ui.loginByEmail.d
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AbstractC5956e.m23922l5(this.f20187a, (String) obj, (LoginInfo) obj2);
            }
        };
    }

    /* renamed from: l5 */
    public static final Unit m23922l5(AbstractC5956e abstractC5956e, String email, LoginInfo loginInfo) {
        Intrinsics.checkNotNullParameter(email, "email");
        abstractC5956e.mo23788k5().m23550t0();
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: k0 */
    public Function2 mo23565k0() {
        return this.f20189R0;
    }

    /* renamed from: k5 */
    public abstract BaseLoginByEmailViewModel mo23788k5();
}
