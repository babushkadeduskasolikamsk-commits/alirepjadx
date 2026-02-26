package com.alibaba.aliexpresshd.home.pojo;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

/* loaded from: classes4.dex */
public class FeedIconConfig {
    private String _uniqueId;
    public String extendInfo;
    public int iconType;
    public String image;
    public String showRedPoint;
    public String title;
    public String uniqueId;

    public String getPostId() {
        JSONObject object;
        if (!TextUtils.isEmpty(this.extendInfo)) {
            try {
                object = JSON.parseObject(this.extendInfo);
            } catch (Exception unused) {
                object = null;
            }
            if (object != null) {
                return object.getString("postId");
            }
        }
        return "";
    }

    public String getUniqueId() {
        String str;
        if (TextUtils.isEmpty(this._uniqueId)) {
            String str2 = "";
            if (TextUtils.isEmpty(this.uniqueId)) {
                if (!TextUtils.isEmpty(this.image)) {
                    str2 = "" + this.image;
                }
                if (TextUtils.isEmpty(this.title)) {
                    str = str2;
                } else {
                    str = str2 + this.title;
                }
            } else {
                str = "" + this.uniqueId;
            }
            this._uniqueId = String.valueOf((str + String.valueOf(this.iconType)).hashCode());
        }
        return this._uniqueId;
    }
}
