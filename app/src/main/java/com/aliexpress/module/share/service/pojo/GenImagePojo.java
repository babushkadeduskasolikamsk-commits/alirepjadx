package com.aliexpress.module.share.service.pojo;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class GenImagePojo implements Serializable {
    private String mergeImgName;
    private String mergeImgUrl;
    private String snsMemberSeqHashId;
    private String templateId;

    public String getMergeImgName() {
        return this.mergeImgName;
    }

    public String getMergeImgUrl() {
        return this.mergeImgUrl;
    }

    public String getSnsMemberSeqHashId() {
        return this.snsMemberSeqHashId;
    }

    public String getTemplateId() {
        return this.templateId;
    }

    public void setMergeImgName(String str) {
        this.mergeImgName = str;
    }

    public void setMergeImgUrl(String str) {
        this.mergeImgUrl = str;
    }

    public void setSnsMemberSeqHashId(String str) {
        this.snsMemberSeqHashId = str;
    }

    public void setTemplateId(String str) {
        this.templateId = str;
    }
}
