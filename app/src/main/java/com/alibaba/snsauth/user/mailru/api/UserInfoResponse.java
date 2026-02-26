package com.alibaba.snsauth.user.mailru.api;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class UserInfoResponse extends BaseSnsUserInfo implements Serializable {
    private static final long serialVersionUID = -4216846858467035533L;
    public String client_id;

    /* renamed from: id */
    public String f16274id;
    public String name;
    public String nickname;

    @JSONField(name = "image")
    public String profile;

    public BaseSnsUserInfo asBaseSnsUserInfo() {
        this.userId = this.f16274id;
        return this;
    }
}
