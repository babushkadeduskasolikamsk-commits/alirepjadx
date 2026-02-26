package com.aliexpress.aer.login.p077ui.loginByEmail;

import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.p077ui.AbstractC5823k;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.ui.loginByEmail.c */
/* loaded from: classes4.dex */
public abstract class AbstractC5946c extends AbstractC5823k implements InterfaceC5943b {

    /* renamed from: a */
    public final LoginFlow.Email f20172a = LoginFlow.Email.f19316b;

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5943b
    /* renamed from: G */
    public void mo23870G(String page, Integer num, String str, Boolean bool, LoginFlow.Email email) {
        Pair pairM57998to;
        Intrinsics.checkNotNullParameter(page, "page");
        Pair pairM57998to2 = TuplesKt.m57998to("ae_button_type", "sign_in_failure");
        Object obj = num;
        if (str != null) {
            if (num == null) {
                obj = "unknown code";
            }
            pairM57998to = TuplesKt.m57998to("ae_object_value", obj + "_" + str);
        } else {
            pairM57998to = null;
        }
        TrackUtil.onUserClick(page, "LoginFail", MapsKt.toMap(CollectionsKt.listOfNotNull((Object[]) new Pair[]{pairM57998to2, pairM57998to, TuplesKt.m57998to("ae_click_behavior", this.f20172a.m22733b())})));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5943b
    /* renamed from: N */
    public void mo23871N(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        TrackUtil.onUserClick(page, "Sign_In_With_Email", MapsKt.mapOf(TuplesKt.m57998to("ae_button_type", "sign_in_click"), TuplesKt.m57998to("ae_click_behavior", this.f20172a.m22733b())));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5943b
    /* renamed from: h */
    public void mo23872h(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        TrackUtil.onUserClick(page, "Password", MapsKt.mapOf(TuplesKt.m57998to("ae_button_type", "password_click"), TuplesKt.m57998to("ae_click_behavior", this.f20172a.m22733b())));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5943b
    /* renamed from: u */
    public void mo23873u(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        TrackUtil.onUserClick(page, "Forget_Password", MapsKt.emptyMap());
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5943b
    /* renamed from: z */
    public void mo23874z(String page, Boolean bool, LoginFlow.Email email) {
        Intrinsics.checkNotNullParameter(page, "page");
        TrackUtil.onUserClick(page, "LOGIN_IN_SUCCESS", MapsKt.mapOf(TuplesKt.m57998to("ae_button_type", "sign_in_success"), TuplesKt.m57998to("ae_click_behavior", this.f20172a.m22733b())));
    }
}
