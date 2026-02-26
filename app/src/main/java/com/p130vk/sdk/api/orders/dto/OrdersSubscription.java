package com.p130vk.sdk.api.orders.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b8\b\u0086\b\u0018\u00002\u00020\u0001B½\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0017J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u00103\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010%J\u000b\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0006HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0006HÆ\u0003JÖ\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010CJ\u0013\u0010D\u001a\u00020\u00102\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020\u0003HÖ\u0001J\t\u0010G\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b \u0010\u0019R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u001a\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b#\u0010\u0019R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001fR\u0016\u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b,\u0010%R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b.\u0010\u0019R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001f¨\u0006H"}, m57991d2 = {"Lcom/vk/sdk/api/orders/dto/OrdersSubscription;", "", "createTime", "", "id", "itemId", "", "period", "periodStartTime", "price", "status", "updateTime", "cancelReason", "nextBillTime", "expireTime", "pendingCancel", "", ShareConstants.SHARE_TITLE, "appId", "applicationName", "photoUrl", "testMode", "trialExpireTime", "(IILjava/lang/String;IIILjava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getAppId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getApplicationName", "()Ljava/lang/String;", "getCancelReason", "getCreateTime", "()I", "getExpireTime", "getId", "getItemId", "getNextBillTime", "getPendingCancel", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPeriod", "getPeriodStartTime", "getPhotoUrl", "getPrice", "getStatus", "getTestMode", "getTitle", "getTrialExpireTime", "getUpdateTime", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IILjava/lang/String;IIILjava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/vk/sdk/api/orders/dto/OrdersSubscription;", "equals", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class OrdersSubscription {

    @SerializedName(CommonUrlParts.APP_ID)
    @Nullable
    private final Integer appId;

    @SerializedName("application_name")
    @Nullable
    private final String applicationName;

    @SerializedName("cancel_reason")
    @Nullable
    private final String cancelReason;

    @SerializedName(ABDataObject.COLUMN_CREATE_TIME)
    private final int createTime;

    @SerializedName("expire_time")
    @Nullable
    private final Integer expireTime;

    @SerializedName("id")
    private final int id;

    @SerializedName("item_id")
    @NotNull
    private final String itemId;

    @SerializedName("next_bill_time")
    @Nullable
    private final Integer nextBillTime;

    @SerializedName("pending_cancel")
    @Nullable
    private final Boolean pendingCancel;

    @SerializedName("period")
    private final int period;

    @SerializedName("period_start_time")
    private final int periodStartTime;

    @SerializedName("photo_url")
    @Nullable
    private final String photoUrl;

    @SerializedName("price")
    private final int price;

    @SerializedName("status")
    @NotNull
    private final String status;

    @SerializedName("test_mode")
    @Nullable
    private final Boolean testMode;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @Nullable
    private final String title;

    @SerializedName("trial_expire_time")
    @Nullable
    private final Integer trialExpireTime;

    @SerializedName("update_time")
    private final int updateTime;

    public OrdersSubscription(int i11, int i12, @NotNull String itemId, int i13, int i14, int i15, @NotNull String status, int i16, @Nullable String str, @Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool, @Nullable String str2, @Nullable Integer num3, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool2, @Nullable Integer num4) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(status, "status");
        this.createTime = i11;
        this.id = i12;
        this.itemId = itemId;
        this.period = i13;
        this.periodStartTime = i14;
        this.price = i15;
        this.status = status;
        this.updateTime = i16;
        this.cancelReason = str;
        this.nextBillTime = num;
        this.expireTime = num2;
        this.pendingCancel = bool;
        this.title = str2;
        this.appId = num3;
        this.applicationName = str3;
        this.photoUrl = str4;
        this.testMode = bool2;
        this.trialExpireTime = num4;
    }

    public static /* synthetic */ OrdersSubscription copy$default(OrdersSubscription ordersSubscription, int i11, int i12, String str, int i13, int i14, int i15, String str2, int i16, String str3, Integer num, Integer num2, Boolean bool, String str4, Integer num3, String str5, String str6, Boolean bool2, Integer num4, int i17, Object obj) {
        Integer num5;
        Boolean bool3;
        int i18 = (i17 & 1) != 0 ? ordersSubscription.createTime : i11;
        int i19 = (i17 & 2) != 0 ? ordersSubscription.id : i12;
        String str7 = (i17 & 4) != 0 ? ordersSubscription.itemId : str;
        int i21 = (i17 & 8) != 0 ? ordersSubscription.period : i13;
        int i22 = (i17 & 16) != 0 ? ordersSubscription.periodStartTime : i14;
        int i23 = (i17 & 32) != 0 ? ordersSubscription.price : i15;
        String str8 = (i17 & 64) != 0 ? ordersSubscription.status : str2;
        int i24 = (i17 & 128) != 0 ? ordersSubscription.updateTime : i16;
        String str9 = (i17 & 256) != 0 ? ordersSubscription.cancelReason : str3;
        Integer num6 = (i17 & 512) != 0 ? ordersSubscription.nextBillTime : num;
        Integer num7 = (i17 & 1024) != 0 ? ordersSubscription.expireTime : num2;
        Boolean bool4 = (i17 & 2048) != 0 ? ordersSubscription.pendingCancel : bool;
        String str10 = (i17 & 4096) != 0 ? ordersSubscription.title : str4;
        Integer num8 = (i17 & 8192) != 0 ? ordersSubscription.appId : num3;
        int i25 = i18;
        String str11 = (i17 & 16384) != 0 ? ordersSubscription.applicationName : str5;
        String str12 = (i17 & 32768) != 0 ? ordersSubscription.photoUrl : str6;
        Boolean bool5 = (i17 & 65536) != 0 ? ordersSubscription.testMode : bool2;
        if ((i17 & 131072) != 0) {
            bool3 = bool5;
            num5 = ordersSubscription.trialExpireTime;
        } else {
            num5 = num4;
            bool3 = bool5;
        }
        return ordersSubscription.copy(i25, i19, str7, i21, i22, i23, str8, i24, str9, num6, num7, bool4, str10, num8, str11, str12, bool3, num5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCreateTime() {
        return this.createTime;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Integer getNextBillTime() {
        return this.nextBillTime;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Integer getExpireTime() {
        return this.expireTime;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final Boolean getPendingCancel() {
        return this.pendingCancel;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final Integer getAppId() {
        return this.appId;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final String getApplicationName() {
        return this.applicationName;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final String getPhotoUrl() {
        return this.photoUrl;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final Boolean getTestMode() {
        return this.testMode;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final Integer getTrialExpireTime() {
        return this.trialExpireTime;
    }

    /* renamed from: component2, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* renamed from: component4, reason: from getter */
    public final int getPeriod() {
        return this.period;
    }

    /* renamed from: component5, reason: from getter */
    public final int getPeriodStartTime() {
        return this.periodStartTime;
    }

    /* renamed from: component6, reason: from getter */
    public final int getPrice() {
        return this.price;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* renamed from: component8, reason: from getter */
    public final int getUpdateTime() {
        return this.updateTime;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getCancelReason() {
        return this.cancelReason;
    }

    @NotNull
    public final OrdersSubscription copy(int createTime, int id2, @NotNull String itemId, int period, int periodStartTime, int price, @NotNull String status, int updateTime, @Nullable String cancelReason, @Nullable Integer nextBillTime, @Nullable Integer expireTime, @Nullable Boolean pendingCancel, @Nullable String title, @Nullable Integer appId, @Nullable String applicationName, @Nullable String photoUrl, @Nullable Boolean testMode, @Nullable Integer trialExpireTime) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(status, "status");
        return new OrdersSubscription(createTime, id2, itemId, period, periodStartTime, price, status, updateTime, cancelReason, nextBillTime, expireTime, pendingCancel, title, appId, applicationName, photoUrl, testMode, trialExpireTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrdersSubscription)) {
            return false;
        }
        OrdersSubscription ordersSubscription = (OrdersSubscription) other;
        return this.createTime == ordersSubscription.createTime && this.id == ordersSubscription.id && Intrinsics.areEqual(this.itemId, ordersSubscription.itemId) && this.period == ordersSubscription.period && this.periodStartTime == ordersSubscription.periodStartTime && this.price == ordersSubscription.price && Intrinsics.areEqual(this.status, ordersSubscription.status) && this.updateTime == ordersSubscription.updateTime && Intrinsics.areEqual(this.cancelReason, ordersSubscription.cancelReason) && Intrinsics.areEqual(this.nextBillTime, ordersSubscription.nextBillTime) && Intrinsics.areEqual(this.expireTime, ordersSubscription.expireTime) && Intrinsics.areEqual(this.pendingCancel, ordersSubscription.pendingCancel) && Intrinsics.areEqual(this.title, ordersSubscription.title) && Intrinsics.areEqual(this.appId, ordersSubscription.appId) && Intrinsics.areEqual(this.applicationName, ordersSubscription.applicationName) && Intrinsics.areEqual(this.photoUrl, ordersSubscription.photoUrl) && Intrinsics.areEqual(this.testMode, ordersSubscription.testMode) && Intrinsics.areEqual(this.trialExpireTime, ordersSubscription.trialExpireTime);
    }

    @Nullable
    public final Integer getAppId() {
        return this.appId;
    }

    @Nullable
    public final String getApplicationName() {
        return this.applicationName;
    }

    @Nullable
    public final String getCancelReason() {
        return this.cancelReason;
    }

    public final int getCreateTime() {
        return this.createTime;
    }

    @Nullable
    public final Integer getExpireTime() {
        return this.expireTime;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getItemId() {
        return this.itemId;
    }

    @Nullable
    public final Integer getNextBillTime() {
        return this.nextBillTime;
    }

    @Nullable
    public final Boolean getPendingCancel() {
        return this.pendingCancel;
    }

    public final int getPeriod() {
        return this.period;
    }

    public final int getPeriodStartTime() {
        return this.periodStartTime;
    }

    @Nullable
    public final String getPhotoUrl() {
        return this.photoUrl;
    }

    public final int getPrice() {
        return this.price;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final Boolean getTestMode() {
        return this.testMode;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final Integer getTrialExpireTime() {
        return this.trialExpireTime;
    }

    public final int getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.createTime * 31) + this.id) * 31) + this.itemId.hashCode()) * 31) + this.period) * 31) + this.periodStartTime) * 31) + this.price) * 31) + this.status.hashCode()) * 31) + this.updateTime) * 31;
        String str = this.cancelReason;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.nextBillTime;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.expireTime;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.pendingCancel;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.appId;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.applicationName;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.photoUrl;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool2 = this.testMode;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num4 = this.trialExpireTime;
        return iHashCode10 + (num4 != null ? num4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrdersSubscription(createTime=" + this.createTime + ", id=" + this.id + ", itemId=" + this.itemId + ", period=" + this.period + ", periodStartTime=" + this.periodStartTime + ", price=" + this.price + ", status=" + this.status + ", updateTime=" + this.updateTime + ", cancelReason=" + this.cancelReason + ", nextBillTime=" + this.nextBillTime + ", expireTime=" + this.expireTime + ", pendingCancel=" + this.pendingCancel + ", title=" + this.title + ", appId=" + this.appId + ", applicationName=" + this.applicationName + ", photoUrl=" + this.photoUrl + ", testMode=" + this.testMode + ", trialExpireTime=" + this.trialExpireTime + ")";
    }

    public /* synthetic */ OrdersSubscription(int i11, int i12, String str, int i13, int i14, int i15, String str2, int i16, String str3, Integer num, Integer num2, Boolean bool, String str4, Integer num3, String str5, String str6, Boolean bool2, Integer num4, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, str, i13, i14, i15, str2, i16, (i17 & 256) != 0 ? null : str3, (i17 & 512) != 0 ? null : num, (i17 & 1024) != 0 ? null : num2, (i17 & 2048) != 0 ? null : bool, (i17 & 4096) != 0 ? null : str4, (i17 & 8192) != 0 ? null : num3, (i17 & 16384) != 0 ? null : str5, (32768 & i17) != 0 ? null : str6, (65536 & i17) != 0 ? null : bool2, (i17 & 131072) != 0 ? null : num4);
    }
}
