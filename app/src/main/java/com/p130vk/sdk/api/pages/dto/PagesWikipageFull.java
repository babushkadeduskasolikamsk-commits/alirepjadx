package com.p130vk.sdk.api.pages.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BÅ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u001aJ\t\u00105\u001a\u00020\u0003HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u00107\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010:\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0006HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\tHÆ\u0003J\t\u0010D\u001a\u00020\tHÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\rHÆ\u0003J\t\u0010G\u001a\u00020\rHÆ\u0003Jà\u0001\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010IJ\u0013\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010M\u001a\u00020\u0003HÖ\u0001J\t\u0010N\u001a\u00020\tHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b$\u0010\u001eR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010(R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010(R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010(R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010(R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010(R\u0016\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010(R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001cR\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0016\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00103¨\u0006O"}, m57991d2 = {"Lcom/vk/sdk/api/pages/dto/PagesWikipageFull;", "", InsAccessToken.CREATED, "", "edited", "groupId", "Lcom/vk/dto/common/id/UserId;", "id", ShareConstants.SHARE_TITLE, "", "viewUrl", "views", "whoCanEdit", "Lcom/vk/sdk/api/pages/dto/PagesPrivacySettings;", "whoCanView", "creatorId", "currentUserCanEdit", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "currentUserCanEditAccess", "editorId", "html", "source", "url", "parent", "parent2", "ownerId", "(IILcom/vk/dto/common/id/UserId;ILjava/lang/String;Ljava/lang/String;ILcom/vk/sdk/api/pages/dto/PagesPrivacySettings;Lcom/vk/sdk/api/pages/dto/PagesPrivacySettings;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vk/dto/common/id/UserId;)V", "getCreated", "()I", "getCreatorId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCurrentUserCanEdit", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getCurrentUserCanEditAccess", "getEdited", "getEditorId", "getGroupId", "()Lcom/vk/dto/common/id/UserId;", "getHtml", "()Ljava/lang/String;", "getId", "getOwnerId", "getParent", "getParent2", "getSource", "getTitle", "getUrl", "getViewUrl", "getViews", "getWhoCanEdit", "()Lcom/vk/sdk/api/pages/dto/PagesPrivacySettings;", "getWhoCanView", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IILcom/vk/dto/common/id/UserId;ILjava/lang/String;Ljava/lang/String;ILcom/vk/sdk/api/pages/dto/PagesPrivacySettings;Lcom/vk/sdk/api/pages/dto/PagesPrivacySettings;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vk/dto/common/id/UserId;)Lcom/vk/sdk/api/pages/dto/PagesWikipageFull;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PagesWikipageFull {

    @SerializedName(InsAccessToken.CREATED)
    private final int created;

    @SerializedName("creator_id")
    @Nullable
    private final Integer creatorId;

    @SerializedName("current_user_can_edit")
    @Nullable
    private final BaseBoolInt currentUserCanEdit;

    @SerializedName("current_user_can_edit_access")
    @Nullable
    private final BaseBoolInt currentUserCanEditAccess;

    @SerializedName("edited")
    private final int edited;

    @SerializedName("editor_id")
    @Nullable
    private final Integer editorId;

    @SerializedName("group_id")
    @NotNull
    private final UserId groupId;

    @SerializedName("html")
    @Nullable
    private final String html;

    @SerializedName("id")
    private final int id;

    @SerializedName(ABDataObject.COLUMN_OWNER_ID)
    @Nullable
    private final UserId ownerId;

    @SerializedName("parent")
    @Nullable
    private final String parent;

    @SerializedName("parent2")
    @Nullable
    private final String parent2;

    @SerializedName("source")
    @Nullable
    private final String source;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @NotNull
    private final String title;

    @SerializedName("url")
    @Nullable
    private final String url;

    @SerializedName("view_url")
    @NotNull
    private final String viewUrl;

    @SerializedName("views")
    private final int views;

    @SerializedName("who_can_edit")
    @NotNull
    private final PagesPrivacySettings whoCanEdit;

    @SerializedName("who_can_view")
    @NotNull
    private final PagesPrivacySettings whoCanView;

    public PagesWikipageFull(int i11, int i12, @NotNull UserId groupId, int i13, @NotNull String title, @NotNull String viewUrl, int i14, @NotNull PagesPrivacySettings whoCanEdit, @NotNull PagesPrivacySettings whoCanView, @Nullable Integer num, @Nullable BaseBoolInt baseBoolInt, @Nullable BaseBoolInt baseBoolInt2, @Nullable Integer num2, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable UserId userId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(viewUrl, "viewUrl");
        Intrinsics.checkNotNullParameter(whoCanEdit, "whoCanEdit");
        Intrinsics.checkNotNullParameter(whoCanView, "whoCanView");
        this.created = i11;
        this.edited = i12;
        this.groupId = groupId;
        this.id = i13;
        this.title = title;
        this.viewUrl = viewUrl;
        this.views = i14;
        this.whoCanEdit = whoCanEdit;
        this.whoCanView = whoCanView;
        this.creatorId = num;
        this.currentUserCanEdit = baseBoolInt;
        this.currentUserCanEditAccess = baseBoolInt2;
        this.editorId = num2;
        this.html = str;
        this.source = str2;
        this.url = str3;
        this.parent = str4;
        this.parent2 = str5;
        this.ownerId = userId;
    }

    public static /* synthetic */ PagesWikipageFull copy$default(PagesWikipageFull pagesWikipageFull, int i11, int i12, UserId userId, int i13, String str, String str2, int i14, PagesPrivacySettings pagesPrivacySettings, PagesPrivacySettings pagesPrivacySettings2, Integer num, BaseBoolInt baseBoolInt, BaseBoolInt baseBoolInt2, Integer num2, String str3, String str4, String str5, String str6, String str7, UserId userId2, int i15, Object obj) {
        UserId userId3;
        String str8;
        int i16 = (i15 & 1) != 0 ? pagesWikipageFull.created : i11;
        int i17 = (i15 & 2) != 0 ? pagesWikipageFull.edited : i12;
        UserId userId4 = (i15 & 4) != 0 ? pagesWikipageFull.groupId : userId;
        int i18 = (i15 & 8) != 0 ? pagesWikipageFull.id : i13;
        String str9 = (i15 & 16) != 0 ? pagesWikipageFull.title : str;
        String str10 = (i15 & 32) != 0 ? pagesWikipageFull.viewUrl : str2;
        int i19 = (i15 & 64) != 0 ? pagesWikipageFull.views : i14;
        PagesPrivacySettings pagesPrivacySettings3 = (i15 & 128) != 0 ? pagesWikipageFull.whoCanEdit : pagesPrivacySettings;
        PagesPrivacySettings pagesPrivacySettings4 = (i15 & 256) != 0 ? pagesWikipageFull.whoCanView : pagesPrivacySettings2;
        Integer num3 = (i15 & 512) != 0 ? pagesWikipageFull.creatorId : num;
        BaseBoolInt baseBoolInt3 = (i15 & 1024) != 0 ? pagesWikipageFull.currentUserCanEdit : baseBoolInt;
        BaseBoolInt baseBoolInt4 = (i15 & 2048) != 0 ? pagesWikipageFull.currentUserCanEditAccess : baseBoolInt2;
        Integer num4 = (i15 & 4096) != 0 ? pagesWikipageFull.editorId : num2;
        String str11 = (i15 & 8192) != 0 ? pagesWikipageFull.html : str3;
        int i21 = i16;
        String str12 = (i15 & 16384) != 0 ? pagesWikipageFull.source : str4;
        String str13 = (i15 & 32768) != 0 ? pagesWikipageFull.url : str5;
        String str14 = (i15 & 65536) != 0 ? pagesWikipageFull.parent : str6;
        String str15 = (i15 & 131072) != 0 ? pagesWikipageFull.parent2 : str7;
        if ((i15 & 262144) != 0) {
            str8 = str15;
            userId3 = pagesWikipageFull.ownerId;
        } else {
            userId3 = userId2;
            str8 = str15;
        }
        return pagesWikipageFull.copy(i21, i17, userId4, i18, str9, str10, i19, pagesPrivacySettings3, pagesPrivacySettings4, num3, baseBoolInt3, baseBoolInt4, num4, str11, str12, str13, str14, str8, userId3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCreated() {
        return this.created;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Integer getCreatorId() {
        return this.creatorId;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final BaseBoolInt getCurrentUserCanEdit() {
        return this.currentUserCanEdit;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final BaseBoolInt getCurrentUserCanEditAccess() {
        return this.currentUserCanEditAccess;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final Integer getEditorId() {
        return this.editorId;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getHtml() {
        return this.html;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final String getParent() {
        return this.parent;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final String getParent2() {
        return this.parent2;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getEdited() {
        return this.edited;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final UserId getGroupId() {
        return this.groupId;
    }

    /* renamed from: component4, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getViewUrl() {
        return this.viewUrl;
    }

    /* renamed from: component7, reason: from getter */
    public final int getViews() {
        return this.views;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final PagesPrivacySettings getWhoCanEdit() {
        return this.whoCanEdit;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final PagesPrivacySettings getWhoCanView() {
        return this.whoCanView;
    }

    @NotNull
    public final PagesWikipageFull copy(int created, int edited, @NotNull UserId groupId, int id2, @NotNull String title, @NotNull String viewUrl, int views, @NotNull PagesPrivacySettings whoCanEdit, @NotNull PagesPrivacySettings whoCanView, @Nullable Integer creatorId, @Nullable BaseBoolInt currentUserCanEdit, @Nullable BaseBoolInt currentUserCanEditAccess, @Nullable Integer editorId, @Nullable String html, @Nullable String source, @Nullable String url, @Nullable String parent, @Nullable String parent2, @Nullable UserId ownerId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(viewUrl, "viewUrl");
        Intrinsics.checkNotNullParameter(whoCanEdit, "whoCanEdit");
        Intrinsics.checkNotNullParameter(whoCanView, "whoCanView");
        return new PagesWikipageFull(created, edited, groupId, id2, title, viewUrl, views, whoCanEdit, whoCanView, creatorId, currentUserCanEdit, currentUserCanEditAccess, editorId, html, source, url, parent, parent2, ownerId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PagesWikipageFull)) {
            return false;
        }
        PagesWikipageFull pagesWikipageFull = (PagesWikipageFull) other;
        return this.created == pagesWikipageFull.created && this.edited == pagesWikipageFull.edited && Intrinsics.areEqual(this.groupId, pagesWikipageFull.groupId) && this.id == pagesWikipageFull.id && Intrinsics.areEqual(this.title, pagesWikipageFull.title) && Intrinsics.areEqual(this.viewUrl, pagesWikipageFull.viewUrl) && this.views == pagesWikipageFull.views && this.whoCanEdit == pagesWikipageFull.whoCanEdit && this.whoCanView == pagesWikipageFull.whoCanView && Intrinsics.areEqual(this.creatorId, pagesWikipageFull.creatorId) && this.currentUserCanEdit == pagesWikipageFull.currentUserCanEdit && this.currentUserCanEditAccess == pagesWikipageFull.currentUserCanEditAccess && Intrinsics.areEqual(this.editorId, pagesWikipageFull.editorId) && Intrinsics.areEqual(this.html, pagesWikipageFull.html) && Intrinsics.areEqual(this.source, pagesWikipageFull.source) && Intrinsics.areEqual(this.url, pagesWikipageFull.url) && Intrinsics.areEqual(this.parent, pagesWikipageFull.parent) && Intrinsics.areEqual(this.parent2, pagesWikipageFull.parent2) && Intrinsics.areEqual(this.ownerId, pagesWikipageFull.ownerId);
    }

    public final int getCreated() {
        return this.created;
    }

    @Nullable
    public final Integer getCreatorId() {
        return this.creatorId;
    }

    @Nullable
    public final BaseBoolInt getCurrentUserCanEdit() {
        return this.currentUserCanEdit;
    }

    @Nullable
    public final BaseBoolInt getCurrentUserCanEditAccess() {
        return this.currentUserCanEditAccess;
    }

    public final int getEdited() {
        return this.edited;
    }

    @Nullable
    public final Integer getEditorId() {
        return this.editorId;
    }

    @NotNull
    public final UserId getGroupId() {
        return this.groupId;
    }

    @Nullable
    public final String getHtml() {
        return this.html;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @Nullable
    public final String getParent() {
        return this.parent;
    }

    @Nullable
    public final String getParent2() {
        return this.parent2;
    }

    @Nullable
    public final String getSource() {
        return this.source;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String getViewUrl() {
        return this.viewUrl;
    }

    public final int getViews() {
        return this.views;
    }

    @NotNull
    public final PagesPrivacySettings getWhoCanEdit() {
        return this.whoCanEdit;
    }

    @NotNull
    public final PagesPrivacySettings getWhoCanView() {
        return this.whoCanView;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.created * 31) + this.edited) * 31) + this.groupId.hashCode()) * 31) + this.id) * 31) + this.title.hashCode()) * 31) + this.viewUrl.hashCode()) * 31) + this.views) * 31) + this.whoCanEdit.hashCode()) * 31) + this.whoCanView.hashCode()) * 31;
        Integer num = this.creatorId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        BaseBoolInt baseBoolInt = this.currentUserCanEdit;
        int iHashCode3 = (iHashCode2 + (baseBoolInt == null ? 0 : baseBoolInt.hashCode())) * 31;
        BaseBoolInt baseBoolInt2 = this.currentUserCanEditAccess;
        int iHashCode4 = (iHashCode3 + (baseBoolInt2 == null ? 0 : baseBoolInt2.hashCode())) * 31;
        Integer num2 = this.editorId;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.html;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.source;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.parent;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.parent2;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        UserId userId = this.ownerId;
        return iHashCode10 + (userId != null ? userId.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PagesWikipageFull(created=" + this.created + ", edited=" + this.edited + ", groupId=" + this.groupId + ", id=" + this.id + ", title=" + this.title + ", viewUrl=" + this.viewUrl + ", views=" + this.views + ", whoCanEdit=" + this.whoCanEdit + ", whoCanView=" + this.whoCanView + ", creatorId=" + this.creatorId + ", currentUserCanEdit=" + this.currentUserCanEdit + ", currentUserCanEditAccess=" + this.currentUserCanEditAccess + ", editorId=" + this.editorId + ", html=" + this.html + ", source=" + this.source + ", url=" + this.url + ", parent=" + this.parent + ", parent2=" + this.parent2 + ", ownerId=" + this.ownerId + ")";
    }

    public /* synthetic */ PagesWikipageFull(int i11, int i12, UserId userId, int i13, String str, String str2, int i14, PagesPrivacySettings pagesPrivacySettings, PagesPrivacySettings pagesPrivacySettings2, Integer num, BaseBoolInt baseBoolInt, BaseBoolInt baseBoolInt2, Integer num2, String str3, String str4, String str5, String str6, String str7, UserId userId2, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, userId, i13, str, str2, i14, pagesPrivacySettings, pagesPrivacySettings2, (i15 & 512) != 0 ? null : num, (i15 & 1024) != 0 ? null : baseBoolInt, (i15 & 2048) != 0 ? null : baseBoolInt2, (i15 & 4096) != 0 ? null : num2, (i15 & 8192) != 0 ? null : str3, (i15 & 16384) != 0 ? null : str4, (32768 & i15) != 0 ? null : str5, (65536 & i15) != 0 ? null : str6, (131072 & i15) != 0 ? null : str7, (i15 & 262144) != 0 ? null : userId2);
    }
}
