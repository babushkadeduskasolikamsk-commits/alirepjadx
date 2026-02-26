package com.alibaba.p065ut.abtest.internal.windvane;

import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.mtop.wvplugin.ANetBridge;
import java.io.Serializable;
import p551rc.AbstractC20727c;

/* loaded from: classes4.dex */
public class WVApiResponse<T> implements Serializable {

    @JSONField(name = "code")
    private int code;

    @JSONField(name = "data")
    private T data;

    @JSONField(name = "message")
    private String message;

    @JSONField(name = ANetBridge.RESULT_KEY)
    private String ret;

    public WVApiResponse() {
        this.code = 0;
    }

    public int getCode() {
        return this.code;
    }

    public T getData() {
        return this.data;
    }

    public String getMessage() {
        return this.message;
    }

    public String getRet() {
        return this.ret;
    }

    public void setCode(int i11) {
        this.code = i11;
    }

    public void setData(T t11) {
        this.data = t11;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setRet(String str) {
        this.ret = str;
    }

    public String toJsonString() {
        if (TextUtils.isEmpty(this.ret)) {
            this.ret = WVResult.SUCCESS;
        }
        return AbstractC20727c.m66340c(this);
    }

    public WVApiResponse(int i11) {
        this.code = i11;
    }

    public WVApiResponse(int i11, String str) {
        this.code = i11;
        this.message = str;
    }

    public WVApiResponse(T t11) {
        this.code = 0;
        this.data = t11;
    }
}
