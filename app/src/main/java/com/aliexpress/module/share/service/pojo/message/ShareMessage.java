package com.aliexpress.module.share.service.pojo.message;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes4.dex */
public class ShareMessage implements Serializable {
    private static final long serialVersionUID = -1760996719499481230L;
    private String aeCode;
    private String bizType;
    private String content;
    private String contentUrl;
    private String description;
    private String genShort;
    public String hashTag;
    private List<String> imageContentList;
    private String inviteCode;
    private String material;
    private MediaContent mediaContent;
    private String originContentUrl;
    private String originalContent;
    private String platform;
    private String preContent;
    private String sellerId;
    private List<String> shareImageList;
    private String shortUrl;
    private String spreadType;
    private String templateId;
    private String title;
    private boolean useNewStrategy;
    private boolean isSecondScreenChannel = false;
    private int channelIndex = 0;
    public boolean isBizShare = false;
    private HashMap<String, ShareMessage> mExtraInfo = new HashMap<>();

    public void appendExtraInfo(String str, ShareMessage shareMessage) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mExtraInfo.put(str, shareMessage);
    }

    public ShareMessage copy() {
        ShareMessage shareMessage = new ShareMessage();
        shareMessage.title = this.title;
        shareMessage.content = this.content;
        shareMessage.preContent = this.preContent;
        shareMessage.contentUrl = this.contentUrl;
        shareMessage.bizType = this.bizType;
        shareMessage.material = this.material;
        shareMessage.platform = this.platform;
        shareMessage.description = this.description;
        shareMessage.useNewStrategy = this.useNewStrategy;
        shareMessage.genShort = this.genShort;
        shareMessage.spreadType = this.spreadType;
        shareMessage.bizType = this.bizType;
        shareMessage.inviteCode = this.inviteCode;
        shareMessage.sellerId = this.sellerId;
        shareMessage.originalContent = this.originalContent;
        shareMessage.imageContentList = this.imageContentList;
        shareMessage.templateId = this.templateId;
        shareMessage.originContentUrl = this.originContentUrl;
        shareMessage.isSecondScreenChannel = this.isSecondScreenChannel;
        shareMessage.channelIndex = this.channelIndex;
        shareMessage.shareImageList = this.shareImageList;
        shareMessage.shortUrl = this.shortUrl;
        MediaContent mediaContent = this.mediaContent;
        if (mediaContent != null) {
            shareMessage.mediaContent = mediaContent.copy();
        }
        if (this.mExtraInfo != null) {
            HashMap map = new HashMap(this.mExtraInfo);
            for (String str : map.keySet()) {
                ShareMessage shareMessage2 = (ShareMessage) map.get(str);
                if (shareMessage2 != null) {
                    map.put(str, shareMessage2.copy());
                }
            }
        }
        return shareMessage;
    }

    public String getAeCode() {
        return this.aeCode;
    }

    public String getBizType() {
        return this.bizType;
    }

    public String getContent() {
        return this.content;
    }

    public String getContentUrl() {
        return this.contentUrl;
    }

    public String getDescription() {
        return this.description;
    }

    public ShareMessage getExtraInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.mExtraInfo.get(str);
    }

    public String getGenShort() {
        return this.genShort;
    }

    public List<String> getImageContentList() {
        return this.imageContentList;
    }

    public String getInviteCode() {
        return this.inviteCode;
    }

    public String getMaterial() {
        return this.material;
    }

    public MediaContent getMediaContent() {
        return this.mediaContent;
    }

    public String getOriginContentUrl() {
        return this.originContentUrl;
    }

    public String getOriginalContent() {
        return this.originalContent;
    }

    public String getPlatform() {
        return this.platform;
    }

    public String getPreContent() {
        return this.preContent;
    }

    public String getSellerId() {
        return this.sellerId;
    }

    public int getShareIndex() {
        return this.channelIndex;
    }

    public ShareMessage getShareMessageByKey(String str) {
        return this.mExtraInfo.get(str);
    }

    public String getShortUrl() {
        return this.shortUrl;
    }

    public String getSpreadType() {
        return this.spreadType;
    }

    public String getTemplateId() {
        return this.templateId;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isParamsValid() {
        if (this.isBizShare && !TextUtils.isEmpty(this.bizType) && !TextUtils.isEmpty(this.spreadType)) {
            return true;
        }
        MediaContent mediaContent = this.mediaContent;
        return mediaContent != null ? mediaContent.isParamsValid() : (TextUtils.isEmpty(this.title) && TextUtils.isEmpty(this.content)) ? false : true;
    }

    public boolean isSecondScreenChannel() {
        return this.isSecondScreenChannel;
    }

    public boolean isUseNewStrategy() {
        return this.useNewStrategy;
    }

    public boolean removeExtraInfo(String str) {
        return this.mExtraInfo.remove(str) != null;
    }

    public void setAeCode(String str) {
        this.aeCode = str;
    }

    public void setBizType(String str) {
        this.bizType = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setContentUrl(String str) {
        this.contentUrl = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setGenShort(String str) {
        this.genShort = str;
    }

    public void setImageContentList(List<String> list) {
        this.imageContentList = list;
    }

    public void setInviteCode(String str) {
        this.inviteCode = str;
    }

    public void setMaterial(String str) {
        this.material = str;
    }

    public void setMediaContent(MediaContent mediaContent) {
        this.mediaContent = mediaContent;
    }

    public void setOriginContentUrl(String str) {
        this.originContentUrl = str;
    }

    public void setOriginalContent(String str) {
        this.originalContent = str;
    }

    public void setPlatform(String str) {
        this.platform = str;
    }

    public void setPreContent(String str) {
        this.preContent = str;
    }

    public void setSecondScreenChannel(boolean z11) {
        this.isSecondScreenChannel = z11;
    }

    public void setSellerId(String str) {
        this.sellerId = str;
    }

    public void setShareImageList(List<String> list) {
        this.shareImageList = list;
    }

    public void setShareIndex(int i11) {
        this.channelIndex = i11;
    }

    public void setShortUrl(String str) {
        this.shortUrl = str;
    }

    public void setSpreadType(String str) {
        this.spreadType = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUseNewStrategy(boolean z11) {
        this.useNewStrategy = z11;
    }

    public String toString() {
        return "ShareMessage{title='" + this.title + "\n, content='" + this.content + "\n, contentUrl='" + this.contentUrl + "\n, originContentUrl='" + this.originContentUrl + "\n, isSecondScreenChannel=" + this.isSecondScreenChannel + "\n, channelIndex=" + this.channelIndex + "\n, bizType='" + this.bizType + "\n, description='" + this.description + "\n, platform='" + this.platform + "\n, imageContentList=" + this.imageContentList + ", shareImageList=" + this.shareImageList + ", useNewStrategy=" + this.useNewStrategy + ", genShort='" + this.genShort + "\n, aeCode='" + this.aeCode + "\n, originalContent='" + this.originalContent + "\n, templateId='" + this.templateId + "\n, spreadType='" + this.spreadType + "\n, sellerId='" + this.sellerId + "\n, inviteCode=" + this.inviteCode + "\n, preContent=" + this.preContent + "\n, mediaContent=" + this.mediaContent + "\n, shortUrl=" + this.shortUrl + "\n, mExtraInfo=" + this.mExtraInfo + '}';
    }
}
