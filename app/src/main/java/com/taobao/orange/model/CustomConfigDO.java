package com.taobao.orange.model;

import android.text.TextUtils;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.util.OLog;

/* loaded from: classes5.dex */
public class CustomConfigDO extends ConfigDO {

    @JSONField(name = "content")
    public String stringContent;

    @Override // com.taobao.orange.model.ConfigDO, com.taobao.orange.model.CheckDO
    public boolean checkValid() {
        if (TextUtils.isEmpty(this.appKey) || TextUtils.isEmpty(this.appVersion) || TextUtils.isEmpty(this.f38551id) || TextUtils.isEmpty(this.name) || TextUtils.isEmpty(this.resourceId) || TextUtils.isEmpty(this.type) || TextUtils.isEmpty(this.loadLevel) || TextUtils.isEmpty(this.stringContent) || TextUtils.isEmpty(this.version)) {
            OLog.m46636w("ConfigDO", "lack param", new Object[0]);
            return false;
        }
        boolean z11 = (this.appVersion.equals("*") || this.appVersion.equals(GlobalOrange.appVersion)) && this.appKey.equals(GlobalOrange.appKey);
        if (!z11) {
            OLog.m46636w("ConfigDO", "invaild", new Object[0]);
        }
        return z11;
    }
}
