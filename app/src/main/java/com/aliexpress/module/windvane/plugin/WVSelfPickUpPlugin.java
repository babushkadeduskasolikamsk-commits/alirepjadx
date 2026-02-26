package com.aliexpress.module.windvane.plugin;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import p625tp.AbstractC21914b;

/* loaded from: classes.dex */
public class WVSelfPickUpPlugin extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        Nav.m30740h(this.mContext).m30750D("aecmd://webapp/window/dismiss");
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!"getPickUpAddress".equals(str)) {
            return "closePickUpAddress".equals(str);
        }
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        try {
            JSONObject object = JSON.parseObject(str2);
            if (object.getJSONObject("info") == null || !object.getJSONObject("info").containsKey("refreshConfirmOrder")) {
                if (object.getJSONObject("info") != null && !TextUtils.isEmpty(object.getJSONObject("info").getString("stationId"))) {
                    EventCenter.m30729a().m30733e(EventBean.build(EventType.build(AbstractC21914b.f65248a, 101), object.getJSONObject("info").getString("stationId")));
                }
            } else if (MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(object.getJSONObject("info").getString("refreshConfirmOrder"))) {
                EventCenter.m30729a().m30733e(EventBean.build(EventType.build(AbstractC21914b.f65248a, 102)));
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
