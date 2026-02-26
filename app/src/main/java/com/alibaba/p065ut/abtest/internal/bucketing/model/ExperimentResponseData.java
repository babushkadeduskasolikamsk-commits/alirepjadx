package com.alibaba.p065ut.abtest.internal.bucketing.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.accs.common.Constants;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes4.dex */
public class ExperimentResponseData implements Serializable {
    private static final long serialVersionUID = -3645512069349237184L;

    @JSONField(name = "groups")
    public List<ExperimentGroupPO> groups;

    @JSONField(name = Constants.KEY_SECURITY_SIGN)
    public String sign;

    @JSONField(name = "version")
    public long version;
}
