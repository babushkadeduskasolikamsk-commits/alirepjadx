package com.bytedance.sdk.open.aweme.authorize.p114ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.bytedance.sdk.open.aweme.common.model.BaseResp;
import com.p125uc.webview.export.extension.UCExtension;
import p198ew.AbstractC14309e;
import p687vv.AbstractC22590a;
import p722wv.InterfaceC22837a;
import p722wv.InterfaceC22838b;

/* loaded from: classes4.dex */
public class TikTokWebAuthorizeActivity extends BaseWebAuthorizeActivity {

    /* renamed from: p */
    public InterfaceC22838b f26151p;

    @Override // com.bytedance.sdk.open.aweme.authorize.p114ui.BaseWebAuthorizeActivity
    /* renamed from: e */
    public String mo31926e() {
        return "/platform/oauth/connect/";
    }

    @Override // com.bytedance.sdk.open.aweme.authorize.p114ui.BaseWebAuthorizeActivity
    /* renamed from: f */
    public String mo31927f() {
        return "api.snssdk.com";
    }

    @Override // com.bytedance.sdk.open.aweme.authorize.p114ui.BaseWebAuthorizeActivity
    /* renamed from: g */
    public String mo31928g() {
        return "open-api.musical.ly";
    }

    @Override // com.bytedance.sdk.open.aweme.authorize.p114ui.BaseWebAuthorizeActivity
    /* renamed from: h */
    public View mo31929h(ViewGroup viewGroup) {
        return LayoutInflater.from(this).inflate(getResources().getIdentifier("tiktok_layout_open_loading_view", "layout", getPackageName()), viewGroup, false);
    }

    @Override // com.bytedance.sdk.open.aweme.authorize.p114ui.BaseWebAuthorizeActivity
    /* renamed from: i */
    public boolean mo31930i(Intent intent, InterfaceC22837a interfaceC22837a) {
        return this.f26151p.mo49133a(intent, interfaceC22837a);
    }

    @Override // com.bytedance.sdk.open.aweme.authorize.p114ui.BaseWebAuthorizeActivity
    /* renamed from: o */
    public boolean mo31931o() {
        return true;
    }

    @Override // com.bytedance.sdk.open.aweme.authorize.p114ui.BaseWebAuthorizeActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f26151p = AbstractC22590a.m71991b(this, 2);
        super.onCreate(bundle);
        this.f26142o.setColorFilter(UCExtension.EXTEND_INPUT_TYPE_MASK);
        AbstractC14309e.m50463a(this, 0);
    }

    @Override // com.bytedance.sdk.open.aweme.authorize.p114ui.BaseWebAuthorizeActivity
    /* renamed from: u */
    public void mo31932u(Authorization.Request request, BaseResp baseResp) {
        if (baseResp != null && this.f26131d != null) {
            if (baseResp.extras == null) {
                baseResp.extras = new Bundle();
            }
            baseResp.extras.putString("wap_authorize_url", this.f26131d.getUrl());
        }
        m31949v("tiktokapi.TikTokEntryActivity", request, baseResp);
    }

    @Override // com.bytedance.sdk.open.aweme.authorize.p114ui.BaseWebAuthorizeActivity
    /* renamed from: w */
    public void mo31933w() {
        RelativeLayout relativeLayout = this.f26135h;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
        }
    }
}
