package com.aliexpress.aer.login.tools.dto;

import com.aliexpress.aer.login.tools.AbstractC5773e;
import com.aliexpress.aer.login.tools.dto.ReloginInfo;
import com.aliexpress.aer.user.data.models.ReloginConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m57991d2 = {"toReloginConfig", "Lcom/aliexpress/aer/user/data/models/ReloginConfig;", "Lcom/aliexpress/aer/login/tools/dto/ReloginInfo;", "module-login-tools_release"}, m57992k = 2, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ReloginInfoKt {
    @NotNull
    public static final ReloginConfig toReloginConfig(@NotNull ReloginInfo reloginInfo) {
        Intrinsics.checkNotNullParameter(reloginInfo, "<this>");
        String phoneNumber = null;
        ReloginConfig reloginConfig = new ReloginConfig(null, null, null, null, 0, null, 63, null);
        reloginConfig.setFirstName(reloginInfo.getFirstName());
        reloginConfig.setPortraitUrl(reloginInfo.getPortraitUrl());
        reloginConfig.setCountryNum(reloginInfo.getCountryNumber());
        reloginConfig.setSnsType(reloginInfo.getLoginType() instanceof ReloginInfo.LoginType.Sns ? AbstractC5773e.m23273d(((ReloginInfo.LoginType.Sns) reloginInfo.getLoginType()).getMethod()) : null);
        ReloginInfo.LoginType loginType = reloginInfo.getLoginType();
        Integer num = loginType instanceof ReloginInfo.LoginType.Email ? 0 : loginType instanceof ReloginInfo.LoginType.Phone ? 2 : loginType instanceof ReloginInfo.LoginType.Sns ? 3 : null;
        if (num != null) {
            reloginConfig.setLoginType(num.intValue());
        }
        ReloginInfo.LoginType loginType2 = reloginInfo.getLoginType();
        if (loginType2 instanceof ReloginInfo.LoginType.Email) {
            phoneNumber = ((ReloginInfo.LoginType.Email) reloginInfo.getLoginType()).getAddress();
        } else if (loginType2 instanceof ReloginInfo.LoginType.Phone) {
            phoneNumber = ((ReloginInfo.LoginType.Phone) reloginInfo.getLoginType()).getPhoneNumber();
        }
        reloginConfig.setAccountName(phoneNumber);
        return reloginConfig;
    }
}
