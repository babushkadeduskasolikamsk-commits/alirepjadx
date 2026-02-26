package com.aliexpress.module.share.service.pojo;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes4.dex */
public class GetShareScenePojo implements Serializable {
    private List<GetShareTemplatePojo> result;

    public List<GetShareTemplatePojo> getResult() {
        return this.result;
    }

    public void setResult(List<GetShareTemplatePojo> list) {
        this.result = list;
    }
}
