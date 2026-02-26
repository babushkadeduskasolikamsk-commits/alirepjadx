package com.aliexpress.framework.api.pojo;

import java.io.Serializable;
import java.util.Date;
import java.util.Map;

/* loaded from: classes4.dex */
public class PushMessage implements Serializable {
    public static final String MSG_TYPE_MSG = "msg";
    public static final String MSG_TYPE_ORDER_MSG = "icbu_ae_order_msg";
    public static final String MSG_TYPE_ORDER_STATUS = "icbu_ae_order";
    public static final String MSG_TYPE_PROMOTION = "icbu_ae_promotion";
    public static final String MSG_TYPE_START = "start";
    public static final String MSG_TYPE_TREND_ALERT = "icbu_ae_trends_alert";
    public static final String MSG_TYPE_UGC = "icbu_ae_ugc";
    public static final String MSG_TYPE_WEB = "icbu_ae_web";
    public static final String MSG_TYPE_WISH_LIST_MSG = "icbu_ae_wishlist";
    public Map<String, String> args;

    /* renamed from: ct */
    public Date f24416ct;
    public String detail;
    public String icon;
    public String img;
    public String msgType;
    public String promotionId;
    public String seid;
    public String subject;
    private String task_uuid;
    public String url;

    public Map<String, String> getArgs() {
        return this.args;
    }

    public Date getCt() {
        return this.f24416ct;
    }

    public String getDetail() {
        return this.detail;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getImg() {
        return this.img;
    }

    public String getMsgType() {
        return this.msgType;
    }

    public String getPromotionId() {
        return this.promotionId;
    }

    public String getSeid() {
        return this.seid;
    }

    public String getSubject() {
        return this.subject;
    }

    public String getTask_uuid() {
        return this.task_uuid;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isMsg() {
        String str = this.msgType;
        return str != null && str.equals("msg");
    }

    public boolean isOrderMsg() {
        String str = this.msgType;
        return str != null && str.equals(MSG_TYPE_ORDER_MSG);
    }

    public boolean isOrderStatusMsg() {
        String str = this.msgType;
        return str != null && str.equals(MSG_TYPE_ORDER_STATUS);
    }

    public boolean isPromotion() {
        String str = this.msgType;
        return str != null && str.equals(MSG_TYPE_PROMOTION);
    }

    public boolean isStart() {
        String str = this.msgType;
        return str != null && str.equals("start");
    }

    public boolean isTrendAlert() {
        String str = this.msgType;
        return str != null && str.equals(MSG_TYPE_TREND_ALERT);
    }

    public boolean isUGC() {
        String str = this.msgType;
        return str != null && str.equals(MSG_TYPE_UGC);
    }

    public boolean isWeb() {
        String str = this.msgType;
        return str != null && str.equals(MSG_TYPE_WEB);
    }

    public boolean isWishListMsg() {
        String str = this.msgType;
        return str != null && str.equals(MSG_TYPE_WISH_LIST_MSG);
    }

    public void setArgs(Map<String, String> map) {
        this.args = map;
    }

    public void setCt(Date date) {
        this.f24416ct = date;
    }

    public void setDetail(String str) {
        this.detail = str;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setImg(String str) {
        this.img = str;
    }

    public void setMsgType(String str) {
        this.msgType = str;
    }

    public void setPromotionId(String str) {
        this.promotionId = str;
    }

    public void setSeid(String str) {
        this.seid = str;
    }

    public void setSubject(String str) {
        this.subject = str;
    }

    public void setTask_uuid(String str) {
        this.task_uuid = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
