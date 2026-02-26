package com.aliexpress.aer.login.tools.usecase;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5764i;
import com.aliexpress.aer.login.tools.dto.ReloginInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p367kl.InterfaceC17798a;

/* renamed from: com.aliexpress.aer.login.tools.usecase.b */
/* loaded from: classes.dex */
public final class C5787b {

    /* renamed from: a */
    public final InterfaceC17798a f19854a;

    /* renamed from: b */
    public final InterfaceC5764i f19855b;

    public C5787b(InterfaceC17798a userLocalRepository, InterfaceC5764i reloginLocalRepository) {
        Intrinsics.checkNotNullParameter(userLocalRepository, "userLocalRepository");
        Intrinsics.checkNotNullParameter(reloginLocalRepository, "reloginLocalRepository");
        this.f19854a = userLocalRepository;
        this.f19855b = reloginLocalRepository;
    }

    /* renamed from: b */
    public static /* synthetic */ void m23340b(C5787b c5787b, String str, String str2, String str3, String str4, String str5, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            str3 = null;
        }
        if ((i11 & 8) != 0) {
            str4 = null;
        }
        if ((i11 & 16) != 0) {
            str5 = null;
        }
        if ((i11 & 32) != 0) {
            str6 = null;
        }
        c5787b.m23341a(str, str2, str3, str4, str5, str6);
    }

    /* renamed from: a */
    public final void m23341a(String str, String str2, String str3, String str4, String str5, String str6) {
        if (str == null && str2 == null && str3 == null && str4 == null && str6 == null) {
            return;
        }
        ReloginInfo reloginInfoMo23253b = this.f19855b.mo23253b();
        if (reloginInfoMo23253b != null) {
            m23343d(reloginInfoMo23253b, str, str2, str3, str4, str6);
        }
        LoginInfo loginInfoMo57971d = this.f19854a.mo57971d();
        if (loginInfoMo57971d != null) {
            m23342c(loginInfoMo57971d, str, str3, str4, str5, str6);
        }
    }

    /* renamed from: c */
    public final void m23342c(LoginInfo loginInfo, String str, String str2, String str3, String str4, String str5) {
        UserInfo userInfo = new UserInfo(null, 0L, null, null, null, null, 0L, null, null, null, false, null, null, null, false, 32767, null);
        userInfo.setLoginId(loginInfo.loginId);
        userInfo.setLastName(str4 == null ? loginInfo.lastName : str4);
        userInfo.setEmail(str == null ? loginInfo.email : str);
        userInfo.setMemberSeq(loginInfo.memberSeq);
        userInfo.setAdmin(loginInfo.isAdmin);
        userInfo.setCompanyId(loginInfo.companyId);
        userInfo.setFirstName(str3 == null ? loginInfo.firstName : str3);
        userInfo.setAdminSeq(loginInfo.adminSeq);
        userInfo.setPortraitUrl(str5 == null ? loginInfo.portraitUrl : str5);
        userInfo.setGender(loginInfo.gender);
        userInfo.setGuestAccount(loginInfo.guestAccount);
        userInfo.setPhoneCountryCode(str2 == null ? "" : str2);
        this.f19854a.mo57970c(userInfo);
    }

    /* renamed from: d */
    public final void m23343d(ReloginInfo reloginInfo, String str, String str2, String str3, String str4, String str5) {
        ReloginInfo.LoginType loginType = reloginInfo.getLoginType();
        ReloginInfo.LoginType phone = loginType instanceof ReloginInfo.LoginType.Phone ? (str3 == null || str3.length() == 0 || str2 == null || str2.length() == 0) ? (ReloginInfo.LoginType.Phone) reloginInfo.getLoginType() : new ReloginInfo.LoginType.Phone(str3, str2) : loginType instanceof ReloginInfo.LoginType.Email ? (str == null || StringsKt.isBlank(str)) ? (ReloginInfo.LoginType.Email) reloginInfo.getLoginType() : new ReloginInfo.LoginType.Email(str) : reloginInfo.getLoginType();
        if (reloginInfo.getCountryNumber() == null || str3 == null) {
            str3 = reloginInfo.getCountryNumber();
        }
        if (str4 == null) {
            str4 = reloginInfo.getFirstName();
        }
        if (str5 == null) {
            str5 = reloginInfo.getPortraitUrl();
        }
        this.f19855b.mo23252a(new ReloginInfo(phone, str3, str4, str5));
    }
}
