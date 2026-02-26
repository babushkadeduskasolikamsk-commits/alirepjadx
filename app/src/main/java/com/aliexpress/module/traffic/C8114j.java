package com.aliexpress.module.traffic;

import android.os.Build;
import com.adjust.sdk.Constants;
import com.aliexpress.common.apibase.pojo.EmptyBody;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.process.interaction.utils.MonitorContants;
import p562rp.AbstractC20854a;
import p608sq.AbstractC21586a;

/* renamed from: com.aliexpress.module.traffic.j */
/* loaded from: classes.dex */
public class C8114j extends AbstractC20854a<EmptyBody> {
    public C8114j() {
        super(AbstractC21586a.f63939a);
        putRequest("osVersionName", Build.VERSION.RELEASE);
    }

    /* renamed from: A */
    public void m30486A(String str) {
        putRequest("loginId", str);
    }

    /* renamed from: B */
    public void m30487B(String str) {
        putRequest("osName", str);
    }

    /* renamed from: C */
    public void m30488C(String str) {
        putRequest("osVersion", str);
    }

    /* renamed from: D */
    public void m30489D(long j11) {
        putRequest("firstInstallTime", String.valueOf(j11));
    }

    /* renamed from: E */
    public void m30490E(long j11) {
        putRequest("lastUpdateTime", String.valueOf(j11));
    }

    /* renamed from: F */
    public void m30491F(String str) {
        putRequest("channel", str);
        putRequest("phoneNumber", str);
    }

    /* renamed from: G */
    public void m30492G(String str) {
        putRequest("publisherId", str);
    }

    /* renamed from: H */
    public void m30493H(String str) {
        putRequest(Constants.REFERRER, str);
    }

    /* renamed from: I */
    public void m30494I(long j11) {
        putRequest("referrer_click_timestamp_seconds", String.valueOf(j11));
    }

    /* renamed from: J */
    public void m30495J(String str) {
        putRequest("referrerSrc", str);
    }

    /* renamed from: K */
    public void m30496K(String str) {
        putRequest("romName", str);
    }

    /* renamed from: L */
    public void m30497L(String str) {
        putRequest("screenHeight", str);
    }

    /* renamed from: M */
    public void m30498M(String str) {
        putRequest("screenWidth", str);
    }

    /* renamed from: N */
    public void m30499N(String str) {
        putRequest("shareAddressList", str);
    }

    /* renamed from: O */
    public void m30500O(String str) {
        putRequest("sharePosition", str);
    }

    /* renamed from: P */
    public void m30501P(String str) {
        putRequest("timezone", str);
    }

    /* renamed from: Q */
    public void m30502Q(String str) {
        putRequest(DictionaryKeys.V2_UMID, str);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean checkLogin() {
        return false;
    }

    /* renamed from: g */
    public void m30503g(String str) {
        putRequest("acceptPushMessage", str);
    }

    /* renamed from: h */
    public void m30504h(String str) {
        putRequest("activateTime", str);
    }

    /* renamed from: i */
    public void m30505i(String str) {
        putRequest("advertId", str);
    }

    /* renamed from: j */
    public void m30506j(String str) {
        putRequest("appLanguage", str);
    }

    /* renamed from: k */
    public void m30507k(String str) {
        putRequest("carrier", str);
    }

    /* renamed from: l */
    public void m30508l(String str) {
        putRequest("clientName", str);
    }

    /* renamed from: m */
    public void m30509m(String str) {
        putRequest("clientVersion", str);
    }

    /* renamed from: n */
    public void m30510n(String str) {
        putRequest("country", str);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean needToken() {
        return false;
    }

    /* renamed from: o */
    public void m30511o(String str) {
        putRequest("launchURL", str);
    }

    /* renamed from: p */
    public void m30512p(String str) {
        putRequest("deviceId", str);
    }

    /* renamed from: q */
    public void m30513q(String str) {
        putRequest("deviceMode", str);
    }

    /* renamed from: r */
    public void m30514r(String str) {
        putRequest("dpi", str);
    }

    /* renamed from: s */
    public void m30515s(String str) {
        putRequest("fbUri", str);
    }

    /* renamed from: t */
    public void m30516t(String str) {
        putRequest(com.taobao.accs.common.Constants.KEY_IMEI, str);
    }

    /* renamed from: u */
    public void m30517u(long j11) {
        putRequest("install_begin_timestamp_seconds", String.valueOf(j11));
    }

    /* renamed from: v */
    public void m30518v(String str) {
        putRequest("isActive", str);
    }

    /* renamed from: w */
    public void m30519w(String str) {
        putRequest("issm", str);
    }

    /* renamed from: x */
    public void m30520x(String str) {
        putRequest("language", str);
    }

    /* renamed from: y */
    public void m30521y(String str) {
        putRequest(MonitorContants.IpcTypeLifeCycle, str);
    }

    /* renamed from: z */
    public void m30522z(String str) {
        putRequest("localtime", str);
    }
}
