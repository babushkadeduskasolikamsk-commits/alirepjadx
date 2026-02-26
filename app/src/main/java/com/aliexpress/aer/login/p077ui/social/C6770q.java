package com.aliexpress.aer.login.p077ui.social;

import bb.InterfaceC3341a;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.aliexpress.aer.login.tools.LoginMethod;
import fk.C14505a;
import fk.C14506b;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.ui.social.q */
/* loaded from: classes4.dex */
public final class C6770q implements InterfaceC3341a {

    /* renamed from: a */
    public final InterfaceC6767n f21578a;

    /* renamed from: b */
    public final LoginMethod.Social f21579b;

    public C6770q(InterfaceC6767n listener, LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(method, "method");
        this.f21578a = listener;
        this.f21579b = method;
    }

    /* renamed from: a */
    public final void m25972a(C14505a c14505a) {
        LoginErrorInfo loginErrorInfoM51050a;
        Integer numValueOf = (c14505a == null || (loginErrorInfoM51050a = c14505a.m51050a()) == null) ? null : Integer.valueOf(loginErrorInfoM51050a.err_code);
        if (numValueOf != null && numValueOf.intValue() == 1008) {
            this.f21578a.mo24030F(c14505a, this.f21579b);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 1009) {
            this.f21578a.mo24037a();
            return;
        }
        if (Intrinsics.areEqual(this.f21579b, LoginMethod.Social.MailRu.f19758a) && numValueOf != null && numValueOf.intValue() == 80000) {
            this.f21578a.mo24046n(this.f21579b);
        } else if (Intrinsics.areEqual(this.f21579b, LoginMethod.Social.C5746Ok.f19759a) && numValueOf != null && numValueOf.intValue() == 50003) {
            this.f21578a.mo24046n(this.f21579b);
        } else {
            this.f21578a.mo24050p(c14505a, this.f21579b);
        }
    }

    @Override // bb.InterfaceC3341a
    /* renamed from: b */
    public void mo15102b() {
        this.f21578a.mo24038b();
    }

    @Override // bb.InterfaceC3341a
    /* renamed from: c */
    public void mo15103c(SnsLoginInfo snsLoginInfo, Boolean bool) {
        this.f21578a.mo24051q(new C14506b(snsLoginInfo, bool), this.f21579b);
    }

    @Override // bb.InterfaceC3341a
    /* renamed from: d */
    public void mo15104d(LoginErrorInfo loginErrorInfo, Boolean bool) {
        m25972a(new C14505a(loginErrorInfo, bool));
    }

    @Override // bb.InterfaceC3341a
    /* renamed from: e */
    public void mo15105e(String restoredLink) {
        Intrinsics.checkNotNullParameter(restoredLink, "restoredLink");
        this.f21578a.mo24029D(restoredLink, this.f21579b);
    }

    @Override // bb.InterfaceC3341a
    public void onLoginCancel() {
        this.f21578a.mo24046n(this.f21579b);
    }
}
