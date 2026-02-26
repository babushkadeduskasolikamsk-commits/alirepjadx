package com.aliexpress.module.share.service.pojo.message;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

/* loaded from: classes4.dex */
public class ImageContent implements MediaContent {
    private static final long serialVersionUID = 5916383461521949266L;
    private List<String> filePathList;
    private List<String> urlPathList;

    @Nullable
    public List<String> getFilePathList() {
        return this.filePathList;
    }

    @Nullable
    public List<String> getUrlPathList() {
        return this.urlPathList;
    }

    @Override // com.aliexpress.module.share.service.pojo.message.MediaContent
    public boolean isParamsValid() {
        List<String> list = this.filePathList;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        List<String> list2 = this.urlPathList;
        return (list2 == null || list2.isEmpty()) ? false : true;
    }

    public void setFilePathList(List<String> list) {
        this.filePathList = list;
    }

    public void setUrlPathList(List<String> list) {
        this.urlPathList = list;
    }

    @Override // com.aliexpress.module.share.service.pojo.message.MediaContent
    public ImageContent copy() {
        ImageContent imageContent = new ImageContent();
        if (this.filePathList != null) {
            imageContent.setFilePathList(new ArrayList(this.filePathList));
        }
        if (this.urlPathList != null) {
            imageContent.setUrlPathList(new ArrayList(this.urlPathList));
        }
        return imageContent;
    }
}
