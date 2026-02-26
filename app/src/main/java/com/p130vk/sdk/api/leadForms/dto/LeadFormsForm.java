package com.p130vk.sdk.api.leadForms.dto;

import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BÇ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0019J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010(J\u000b\u00109\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\bHÆ\u0003JØ\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010DJ\u0013\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020\u0003HÖ\u0001J\t\u0010I\u001a\u00020\bHÖ\u0001R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0018\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001dR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001dR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001d¨\u0006J"}, m57991d2 = {"Lcom/vk/sdk/api/leadForms/dto/LeadFormsForm;", "", "formId", "", "groupId", "Lcom/vk/dto/common/id/UserId;", "leadsCount", "url", "", "photo", "name", ShareConstants.SHARE_TITLE, "description", "confirmation", "siteLinkUrl", "policyLinkUrl", "questions", "", "Lcom/vk/sdk/api/leadForms/dto/LeadFormsQuestionItem;", "active", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "pixelCode", "oncePerUser", "notifyAdmins", "notifyEmails", "(ILcom/vk/dto/common/id/UserId;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getActive", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getConfirmation", "()Ljava/lang/String;", "getDescription", "getFormId", "()I", "getGroupId", "()Lcom/vk/dto/common/id/UserId;", "getLeadsCount", "getName", "getNotifyAdmins", "getNotifyEmails", "getOncePerUser", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPhoto", "getPixelCode", "getPolicyLinkUrl", "getQuestions", "()Ljava/util/List;", "getSiteLinkUrl", "getTitle", "getUrl", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILcom/vk/dto/common/id/UserId;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/vk/sdk/api/leadForms/dto/LeadFormsForm;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LeadFormsForm {

    @SerializedName("active")
    @Nullable
    private final BaseBoolInt active;

    @SerializedName("confirmation")
    @Nullable
    private final String confirmation;

    @SerializedName("description")
    @Nullable
    private final String description;

    @SerializedName("form_id")
    private final int formId;

    @SerializedName("group_id")
    @NotNull
    private final UserId groupId;

    @SerializedName("leads_count")
    private final int leadsCount;

    @SerializedName("name")
    @Nullable
    private final String name;

    @SerializedName("notify_admins")
    @Nullable
    private final String notifyAdmins;

    @SerializedName("notify_emails")
    @Nullable
    private final String notifyEmails;

    @SerializedName("once_per_user")
    @Nullable
    private final Integer oncePerUser;

    @SerializedName("photo")
    @Nullable
    private final String photo;

    @SerializedName("pixel_code")
    @Nullable
    private final String pixelCode;

    @SerializedName("policy_link_url")
    @Nullable
    private final String policyLinkUrl;

    @SerializedName("questions")
    @Nullable
    private final List<LeadFormsQuestionItem> questions;

    @SerializedName("site_link_url")
    @Nullable
    private final String siteLinkUrl;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @Nullable
    private final String title;

    @SerializedName("url")
    @NotNull
    private final String url;

    public LeadFormsForm(int i11, @NotNull UserId groupId, int i12, @NotNull String url, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable List<LeadFormsQuestionItem> list, @Nullable BaseBoolInt baseBoolInt, @Nullable String str8, @Nullable Integer num, @Nullable String str9, @Nullable String str10) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(url, "url");
        this.formId = i11;
        this.groupId = groupId;
        this.leadsCount = i12;
        this.url = url;
        this.photo = str;
        this.name = str2;
        this.title = str3;
        this.description = str4;
        this.confirmation = str5;
        this.siteLinkUrl = str6;
        this.policyLinkUrl = str7;
        this.questions = list;
        this.active = baseBoolInt;
        this.pixelCode = str8;
        this.oncePerUser = num;
        this.notifyAdmins = str9;
        this.notifyEmails = str10;
    }

    public static /* synthetic */ LeadFormsForm copy$default(LeadFormsForm leadFormsForm, int i11, UserId userId, int i12, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, BaseBoolInt baseBoolInt, String str9, Integer num, String str10, String str11, int i13, Object obj) {
        String str12;
        String str13;
        int i14;
        LeadFormsForm leadFormsForm2;
        Integer num2;
        UserId userId2;
        int i15;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        List list2;
        BaseBoolInt baseBoolInt2;
        String str22;
        int i16 = (i13 & 1) != 0 ? leadFormsForm.formId : i11;
        UserId userId3 = (i13 & 2) != 0 ? leadFormsForm.groupId : userId;
        int i17 = (i13 & 4) != 0 ? leadFormsForm.leadsCount : i12;
        String str23 = (i13 & 8) != 0 ? leadFormsForm.url : str;
        String str24 = (i13 & 16) != 0 ? leadFormsForm.photo : str2;
        String str25 = (i13 & 32) != 0 ? leadFormsForm.name : str3;
        String str26 = (i13 & 64) != 0 ? leadFormsForm.title : str4;
        String str27 = (i13 & 128) != 0 ? leadFormsForm.description : str5;
        String str28 = (i13 & 256) != 0 ? leadFormsForm.confirmation : str6;
        String str29 = (i13 & 512) != 0 ? leadFormsForm.siteLinkUrl : str7;
        String str30 = (i13 & 1024) != 0 ? leadFormsForm.policyLinkUrl : str8;
        List list3 = (i13 & 2048) != 0 ? leadFormsForm.questions : list;
        BaseBoolInt baseBoolInt3 = (i13 & 4096) != 0 ? leadFormsForm.active : baseBoolInt;
        String str31 = (i13 & 8192) != 0 ? leadFormsForm.pixelCode : str9;
        int i18 = i16;
        Integer num3 = (i13 & 16384) != 0 ? leadFormsForm.oncePerUser : num;
        String str32 = (i13 & 32768) != 0 ? leadFormsForm.notifyAdmins : str10;
        if ((i13 & 65536) != 0) {
            str13 = str32;
            str12 = leadFormsForm.notifyEmails;
            num2 = num3;
            userId2 = userId3;
            i15 = i17;
            str14 = str23;
            str15 = str24;
            str16 = str25;
            str17 = str26;
            str18 = str27;
            str19 = str28;
            str20 = str29;
            str21 = str30;
            list2 = list3;
            baseBoolInt2 = baseBoolInt3;
            str22 = str31;
            i14 = i18;
            leadFormsForm2 = leadFormsForm;
        } else {
            str12 = str11;
            str13 = str32;
            i14 = i18;
            leadFormsForm2 = leadFormsForm;
            num2 = num3;
            userId2 = userId3;
            i15 = i17;
            str14 = str23;
            str15 = str24;
            str16 = str25;
            str17 = str26;
            str18 = str27;
            str19 = str28;
            str20 = str29;
            str21 = str30;
            list2 = list3;
            baseBoolInt2 = baseBoolInt3;
            str22 = str31;
        }
        return leadFormsForm2.copy(i14, userId2, i15, str14, str15, str16, str17, str18, str19, str20, str21, list2, baseBoolInt2, str22, num2, str13, str12);
    }

    /* renamed from: component1, reason: from getter */
    public final int getFormId() {
        return this.formId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getSiteLinkUrl() {
        return this.siteLinkUrl;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getPolicyLinkUrl() {
        return this.policyLinkUrl;
    }

    @Nullable
    public final List<LeadFormsQuestionItem> component12() {
        return this.questions;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final BaseBoolInt getActive() {
        return this.active;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getPixelCode() {
        return this.pixelCode;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final Integer getOncePerUser() {
        return this.oncePerUser;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final String getNotifyAdmins() {
        return this.notifyAdmins;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final String getNotifyEmails() {
        return this.notifyEmails;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final UserId getGroupId() {
        return this.groupId;
    }

    /* renamed from: component3, reason: from getter */
    public final int getLeadsCount() {
        return this.leadsCount;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getPhoto() {
        return this.photo;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getConfirmation() {
        return this.confirmation;
    }

    @NotNull
    public final LeadFormsForm copy(int formId, @NotNull UserId groupId, int leadsCount, @NotNull String url, @Nullable String photo, @Nullable String name, @Nullable String title, @Nullable String description, @Nullable String confirmation, @Nullable String siteLinkUrl, @Nullable String policyLinkUrl, @Nullable List<LeadFormsQuestionItem> questions, @Nullable BaseBoolInt active, @Nullable String pixelCode, @Nullable Integer oncePerUser, @Nullable String notifyAdmins, @Nullable String notifyEmails) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(url, "url");
        return new LeadFormsForm(formId, groupId, leadsCount, url, photo, name, title, description, confirmation, siteLinkUrl, policyLinkUrl, questions, active, pixelCode, oncePerUser, notifyAdmins, notifyEmails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeadFormsForm)) {
            return false;
        }
        LeadFormsForm leadFormsForm = (LeadFormsForm) other;
        return this.formId == leadFormsForm.formId && Intrinsics.areEqual(this.groupId, leadFormsForm.groupId) && this.leadsCount == leadFormsForm.leadsCount && Intrinsics.areEqual(this.url, leadFormsForm.url) && Intrinsics.areEqual(this.photo, leadFormsForm.photo) && Intrinsics.areEqual(this.name, leadFormsForm.name) && Intrinsics.areEqual(this.title, leadFormsForm.title) && Intrinsics.areEqual(this.description, leadFormsForm.description) && Intrinsics.areEqual(this.confirmation, leadFormsForm.confirmation) && Intrinsics.areEqual(this.siteLinkUrl, leadFormsForm.siteLinkUrl) && Intrinsics.areEqual(this.policyLinkUrl, leadFormsForm.policyLinkUrl) && Intrinsics.areEqual(this.questions, leadFormsForm.questions) && this.active == leadFormsForm.active && Intrinsics.areEqual(this.pixelCode, leadFormsForm.pixelCode) && Intrinsics.areEqual(this.oncePerUser, leadFormsForm.oncePerUser) && Intrinsics.areEqual(this.notifyAdmins, leadFormsForm.notifyAdmins) && Intrinsics.areEqual(this.notifyEmails, leadFormsForm.notifyEmails);
    }

    @Nullable
    public final BaseBoolInt getActive() {
        return this.active;
    }

    @Nullable
    public final String getConfirmation() {
        return this.confirmation;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    public final int getFormId() {
        return this.formId;
    }

    @NotNull
    public final UserId getGroupId() {
        return this.groupId;
    }

    public final int getLeadsCount() {
        return this.leadsCount;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getNotifyAdmins() {
        return this.notifyAdmins;
    }

    @Nullable
    public final String getNotifyEmails() {
        return this.notifyEmails;
    }

    @Nullable
    public final Integer getOncePerUser() {
        return this.oncePerUser;
    }

    @Nullable
    public final String getPhoto() {
        return this.photo;
    }

    @Nullable
    public final String getPixelCode() {
        return this.pixelCode;
    }

    @Nullable
    public final String getPolicyLinkUrl() {
        return this.policyLinkUrl;
    }

    @Nullable
    public final List<LeadFormsQuestionItem> getQuestions() {
        return this.questions;
    }

    @Nullable
    public final String getSiteLinkUrl() {
        return this.siteLinkUrl;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((((((this.formId * 31) + this.groupId.hashCode()) * 31) + this.leadsCount) * 31) + this.url.hashCode()) * 31;
        String str = this.photo;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.description;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.confirmation;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.siteLinkUrl;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.policyLinkUrl;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<LeadFormsQuestionItem> list = this.questions;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        BaseBoolInt baseBoolInt = this.active;
        int iHashCode10 = (iHashCode9 + (baseBoolInt == null ? 0 : baseBoolInt.hashCode())) * 31;
        String str8 = this.pixelCode;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.oncePerUser;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        String str9 = this.notifyAdmins;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.notifyEmails;
        return iHashCode13 + (str10 != null ? str10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LeadFormsForm(formId=" + this.formId + ", groupId=" + this.groupId + ", leadsCount=" + this.leadsCount + ", url=" + this.url + ", photo=" + this.photo + ", name=" + this.name + ", title=" + this.title + ", description=" + this.description + ", confirmation=" + this.confirmation + ", siteLinkUrl=" + this.siteLinkUrl + ", policyLinkUrl=" + this.policyLinkUrl + ", questions=" + this.questions + ", active=" + this.active + ", pixelCode=" + this.pixelCode + ", oncePerUser=" + this.oncePerUser + ", notifyAdmins=" + this.notifyAdmins + ", notifyEmails=" + this.notifyEmails + ")";
    }

    public /* synthetic */ LeadFormsForm(int i11, UserId userId, int i12, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, BaseBoolInt baseBoolInt, String str9, Integer num, String str10, String str11, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, userId, i12, str, (i13 & 16) != 0 ? null : str2, (i13 & 32) != 0 ? null : str3, (i13 & 64) != 0 ? null : str4, (i13 & 128) != 0 ? null : str5, (i13 & 256) != 0 ? null : str6, (i13 & 512) != 0 ? null : str7, (i13 & 1024) != 0 ? null : str8, (i13 & 2048) != 0 ? null : list, (i13 & 4096) != 0 ? null : baseBoolInt, (i13 & 8192) != 0 ? null : str9, (i13 & 16384) != 0 ? null : num, (32768 & i13) != 0 ? null : str10, (i13 & 65536) != 0 ? null : str11);
    }
}
