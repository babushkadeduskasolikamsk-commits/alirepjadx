package com.alibaba.snsauth.user.tiktok.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo;

/* loaded from: classes4.dex */
public class TiktokUserInfo extends BaseSnsUserInfo {

    @JSONField(name = "avatar")
    public String avatar;

    @JSONField(name = "description")
    public String description;

    @JSONField(name = "error_code")
    public int errorCode;

    @JSONField(name = "nickname")
    public String nickName;

    @JSONField(name = "open_id")
    public String openId;

    @JSONField(name = "union_id")
    public String unionId;
}
