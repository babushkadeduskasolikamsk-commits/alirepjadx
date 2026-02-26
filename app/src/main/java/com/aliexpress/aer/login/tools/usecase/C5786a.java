package com.aliexpress.aer.login.tools.usecase;

import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5764i;
import com.aliexpress.aer.login.tools.dto.TokenData;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.aer.user.data.models.ReloginConfig;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p367kl.InterfaceC17798a;
import s30.C21415i;

/* renamed from: com.aliexpress.aer.login.tools.usecase.a */
/* loaded from: classes4.dex */
public final class C5786a {

    /* renamed from: a */
    public final InterfaceC17798a f19852a;

    /* renamed from: b */
    public final InterfaceC5764i f19853b;

    public C5786a(InterfaceC17798a userLocalRepository, InterfaceC5764i reloginLocalRepository) {
        Intrinsics.checkNotNullParameter(userLocalRepository, "userLocalRepository");
        Intrinsics.checkNotNullParameter(reloginLocalRepository, "reloginLocalRepository");
        this.f19852a = userLocalRepository;
        this.f19853b = reloginLocalRepository;
    }

    /* renamed from: a */
    public final LoginInfo m23332a(SafeAuthLoginInfo loginInfo, String str) {
        Object objM74317constructorimpl;
        LoginInfo loginInfoM26850i;
        Intrinsics.checkNotNullParameter(loginInfo, "loginInfo");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (str == null) {
                loginInfoM26850i = null;
            } else {
                this.f19852a.mo57973f(loginInfo);
                this.f19852a.mo57970c(loginInfo.getUserInfo());
                this.f19852a.mo57969b(loginInfo.getUserInfo().getEncryptedTrackerContext());
                this.f19853b.mo23254c(m23338g(loginInfo.getUserInfo(), str));
                loginInfoM26850i = C7039f.f22165a.m26850i();
            }
            objM74317constructorimpl = Result.m74317constructorimpl(loginInfoM26850i);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(objM74317constructorimpl);
        if (thM74320exceptionOrNullimpl != null) {
            C21415i.m68740b().m68743e(thM74320exceptionOrNullimpl);
        }
        return (LoginInfo) (Result.m74323isFailureimpl(objM74317constructorimpl) ? null : objM74317constructorimpl);
    }

    /* renamed from: b */
    public final Object m23333b(SafeAuthLoginInfo loginInfo, String str, String str2) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(loginInfo, "loginInfo");
        try {
            Result.Companion companion = Result.INSTANCE;
            this.f19852a.mo57973f(loginInfo);
            this.f19852a.mo57970c(loginInfo.getUserInfo());
            this.f19852a.mo57969b(loginInfo.getUserInfo().getEncryptedTrackerContext());
            this.f19853b.mo23254c(m23339h(loginInfo.getUserInfo(), str, str2));
            objM74317constructorimpl = Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(objM74317constructorimpl);
        if (thM74320exceptionOrNullimpl != null) {
            C21415i.m68740b().m68743e(thM74320exceptionOrNullimpl);
        }
        return objM74317constructorimpl;
    }

    /* renamed from: c */
    public final Object m23334c(SnsLoginInfo snsLoginInfo, String snsType) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(snsLoginInfo, "snsLoginInfo");
        Intrinsics.checkNotNullParameter(snsType, "snsType");
        try {
            Result.Companion companion = Result.INSTANCE;
            this.f19852a.mo57968a(snsLoginInfo);
            this.f19852a.mo57969b(snsLoginInfo.userInfo.encryptedTrackerContext);
            this.f19853b.mo23254c(m23337f(snsLoginInfo, snsType));
            objM74317constructorimpl = Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(objM74317constructorimpl);
        if (thM74320exceptionOrNullimpl != null) {
            C21415i.m68740b().m68743e(thM74320exceptionOrNullimpl);
        }
        return objM74317constructorimpl;
    }

    /* renamed from: d */
    public final void m23335d(SafeAuthLoginInfo loginInfo) {
        Intrinsics.checkNotNullParameter(loginInfo, "loginInfo");
        this.f19852a.mo57973f(loginInfo);
        this.f19852a.mo57970c(loginInfo.getUserInfo());
    }

    /* renamed from: e */
    public final void m23336e(TokenData tokenData, Long l11) {
        Intrinsics.checkNotNullParameter(tokenData, "tokenData");
        String accessToken = tokenData.getAccessToken();
        long accessTokenTimeout = tokenData.getAccessTokenTimeout();
        String refreshToken = tokenData.getRefreshToken();
        long refreshTokenTimeout = tokenData.getRefreshTokenTimeout();
        UserInfo userInfo = new UserInfo(null, 0L, null, null, null, null, 0L, null, null, null, false, null, null, null, false, 32767, null);
        if (l11 != null) {
            userInfo.setMemberSeq(l11.longValue());
        }
        Unit unit = Unit.INSTANCE;
        m23335d(new SafeAuthLoginInfo(null, null, accessToken, accessTokenTimeout, refreshToken, refreshTokenTimeout, 0L, userInfo, 67, null));
    }

    /* renamed from: f */
    public final ReloginConfig m23337f(SnsLoginInfo snsLoginInfo, String str) {
        ReloginConfig reloginConfig = new ReloginConfig(null, null, null, null, 0, null, 63, null);
        reloginConfig.setLoginType(3);
        reloginConfig.setSnsType(str);
        reloginConfig.setFirstName(snsLoginInfo.userInfo.firstName);
        reloginConfig.setPortraitUrl(snsLoginInfo.userInfo.portraitUrl);
        reloginConfig.setAccountName(snsLoginInfo.userInfo.email);
        return reloginConfig;
    }

    /* renamed from: g */
    public final ReloginConfig m23338g(UserInfo userInfo, String str) {
        ReloginConfig reloginConfig = new ReloginConfig(null, null, null, null, 0, null, 63, null);
        reloginConfig.setLoginType(0);
        reloginConfig.setAccountName(str);
        reloginConfig.setFirstName(userInfo.getFirstName());
        reloginConfig.setPortraitUrl(userInfo.getPortraitUrl());
        return reloginConfig;
    }

    /* renamed from: h */
    public final ReloginConfig m23339h(UserInfo userInfo, String str, String str2) {
        ReloginConfig reloginConfig = new ReloginConfig(null, null, null, null, 0, null, 63, null);
        reloginConfig.setLoginType(2);
        reloginConfig.setAccountName(str2);
        reloginConfig.setCountryNum(str);
        reloginConfig.setFirstName(userInfo.getFirstName());
        reloginConfig.setPortraitUrl(userInfo.getPortraitUrl());
        return reloginConfig;
    }
}
