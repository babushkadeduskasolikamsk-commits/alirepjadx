package com.p130vk.sdk.api.wall.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.base.dto.BaseCommentsInfo;
import com.p130vk.sdk.api.base.dto.BaseLikesInfo;
import com.p130vk.sdk.api.base.dto.BaseRepostsInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b7\b\u0086\b\u0018\u00002\u00020\u0001B×\u0001\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u001fJ\u0011\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010'J\u000b\u0010@\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010'J\u0010\u0010I\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010'J\u000b\u0010J\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0010\u0010L\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010'J\u0010\u0010M\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010.Jà\u0001\u0010N\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010OJ\u0013\u0010P\u001a\u00020\u00112\b\u0010Q\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010R\u001a\u00020\nHÖ\u0001J\t\u0010S\u001a\u00020\u001dHÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010(\u001a\u0004\b)\u0010'R\u0018\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010(\u001a\u0004\b-\u0010'R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010/\u001a\u0004\b\u0010\u0010.R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u001a\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010(\u001a\u0004\b2\u0010'R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010%R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010%¨\u0006T"}, m57991d2 = {"Lcom/vk/sdk/api/wall/dto/WallWallpostToId;", "", "attachments", "", "Lcom/vk/sdk/api/wall/dto/WallWallpostAttachment;", "comments", "Lcom/vk/sdk/api/base/dto/BaseCommentsInfo;", "copyOwnerId", "Lcom/vk/dto/common/id/UserId;", "copyPostId", "", "date", "fromId", "geo", "Lcom/vk/sdk/api/wall/dto/WallGeo;", "id", "isFavorite", "", "likes", "Lcom/vk/sdk/api/base/dto/BaseLikesInfo;", "postId", "postSource", "Lcom/vk/sdk/api/wall/dto/WallPostSource;", "postType", "Lcom/vk/sdk/api/wall/dto/WallPostType;", "reposts", "Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;", "signerId", "text", "", "toId", "(Ljava/util/List;Lcom/vk/sdk/api/base/dto/BaseCommentsInfo;Lcom/vk/dto/common/id/UserId;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/wall/dto/WallGeo;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/vk/sdk/api/base/dto/BaseLikesInfo;Ljava/lang/Integer;Lcom/vk/sdk/api/wall/dto/WallPostSource;Lcom/vk/sdk/api/wall/dto/WallPostType;Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Lcom/vk/dto/common/id/UserId;)V", "getAttachments", "()Ljava/util/List;", "getComments", "()Lcom/vk/sdk/api/base/dto/BaseCommentsInfo;", "getCopyOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getCopyPostId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDate", "getFromId", "getGeo", "()Lcom/vk/sdk/api/wall/dto/WallGeo;", "getId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLikes", "()Lcom/vk/sdk/api/base/dto/BaseLikesInfo;", "getPostId", "getPostSource", "()Lcom/vk/sdk/api/wall/dto/WallPostSource;", "getPostType", "()Lcom/vk/sdk/api/wall/dto/WallPostType;", "getReposts", "()Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;", "getSignerId", "getText", "()Ljava/lang/String;", "getToId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/util/List;Lcom/vk/sdk/api/base/dto/BaseCommentsInfo;Lcom/vk/dto/common/id/UserId;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/wall/dto/WallGeo;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/vk/sdk/api/base/dto/BaseLikesInfo;Ljava/lang/Integer;Lcom/vk/sdk/api/wall/dto/WallPostSource;Lcom/vk/sdk/api/wall/dto/WallPostType;Lcom/vk/sdk/api/base/dto/BaseRepostsInfo;Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Lcom/vk/dto/common/id/UserId;)Lcom/vk/sdk/api/wall/dto/WallWallpostToId;", "equals", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WallWallpostToId {

    @SerializedName("attachments")
    @Nullable
    private final List<WallWallpostAttachment> attachments;

    @SerializedName("comments")
    @Nullable
    private final BaseCommentsInfo comments;

    @SerializedName("copy_owner_id")
    @Nullable
    private final UserId copyOwnerId;

    @SerializedName("copy_post_id")
    @Nullable
    private final Integer copyPostId;

    @SerializedName("date")
    @Nullable
    private final Integer date;

    @SerializedName("from_id")
    @Nullable
    private final UserId fromId;

    @SerializedName("geo")
    @Nullable
    private final WallGeo geo;

    @SerializedName("id")
    @Nullable
    private final Integer id;

    @SerializedName("is_favorite")
    @Nullable
    private final Boolean isFavorite;

    @SerializedName("likes")
    @Nullable
    private final BaseLikesInfo likes;

    @SerializedName("post_id")
    @Nullable
    private final Integer postId;

    @SerializedName("post_source")
    @Nullable
    private final WallPostSource postSource;

    @SerializedName("post_type")
    @Nullable
    private final WallPostType postType;

    @SerializedName("reposts")
    @Nullable
    private final BaseRepostsInfo reposts;

    @SerializedName("signer_id")
    @Nullable
    private final UserId signerId;

    @SerializedName("text")
    @Nullable
    private final String text;

    @SerializedName("to_id")
    @Nullable
    private final UserId toId;

    public WallWallpostToId() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    public static /* synthetic */ WallWallpostToId copy$default(WallWallpostToId wallWallpostToId, List list, BaseCommentsInfo baseCommentsInfo, UserId userId, Integer num, Integer num2, UserId userId2, WallGeo wallGeo, Integer num3, Boolean bool, BaseLikesInfo baseLikesInfo, Integer num4, WallPostSource wallPostSource, WallPostType wallPostType, BaseRepostsInfo baseRepostsInfo, UserId userId3, String str, UserId userId4, int i11, Object obj) {
        UserId userId5;
        String str2;
        List list2;
        WallWallpostToId wallWallpostToId2;
        UserId userId6;
        BaseCommentsInfo baseCommentsInfo2;
        UserId userId7;
        Integer num5;
        Integer num6;
        UserId userId8;
        WallGeo wallGeo2;
        Integer num7;
        Boolean bool2;
        BaseLikesInfo baseLikesInfo2;
        Integer num8;
        WallPostSource wallPostSource2;
        WallPostType wallPostType2;
        BaseRepostsInfo baseRepostsInfo2;
        List list3 = (i11 & 1) != 0 ? wallWallpostToId.attachments : list;
        BaseCommentsInfo baseCommentsInfo3 = (i11 & 2) != 0 ? wallWallpostToId.comments : baseCommentsInfo;
        UserId userId9 = (i11 & 4) != 0 ? wallWallpostToId.copyOwnerId : userId;
        Integer num9 = (i11 & 8) != 0 ? wallWallpostToId.copyPostId : num;
        Integer num10 = (i11 & 16) != 0 ? wallWallpostToId.date : num2;
        UserId userId10 = (i11 & 32) != 0 ? wallWallpostToId.fromId : userId2;
        WallGeo wallGeo3 = (i11 & 64) != 0 ? wallWallpostToId.geo : wallGeo;
        Integer num11 = (i11 & 128) != 0 ? wallWallpostToId.id : num3;
        Boolean bool3 = (i11 & 256) != 0 ? wallWallpostToId.isFavorite : bool;
        BaseLikesInfo baseLikesInfo3 = (i11 & 512) != 0 ? wallWallpostToId.likes : baseLikesInfo;
        Integer num12 = (i11 & 1024) != 0 ? wallWallpostToId.postId : num4;
        WallPostSource wallPostSource3 = (i11 & 2048) != 0 ? wallWallpostToId.postSource : wallPostSource;
        WallPostType wallPostType3 = (i11 & 4096) != 0 ? wallWallpostToId.postType : wallPostType;
        BaseRepostsInfo baseRepostsInfo3 = (i11 & 8192) != 0 ? wallWallpostToId.reposts : baseRepostsInfo;
        List list4 = list3;
        UserId userId11 = (i11 & 16384) != 0 ? wallWallpostToId.signerId : userId3;
        String str3 = (i11 & 32768) != 0 ? wallWallpostToId.text : str;
        if ((i11 & 65536) != 0) {
            str2 = str3;
            userId5 = wallWallpostToId.toId;
            userId6 = userId11;
            baseCommentsInfo2 = baseCommentsInfo3;
            userId7 = userId9;
            num5 = num9;
            num6 = num10;
            userId8 = userId10;
            wallGeo2 = wallGeo3;
            num7 = num11;
            bool2 = bool3;
            baseLikesInfo2 = baseLikesInfo3;
            num8 = num12;
            wallPostSource2 = wallPostSource3;
            wallPostType2 = wallPostType3;
            baseRepostsInfo2 = baseRepostsInfo3;
            list2 = list4;
            wallWallpostToId2 = wallWallpostToId;
        } else {
            userId5 = userId4;
            str2 = str3;
            list2 = list4;
            wallWallpostToId2 = wallWallpostToId;
            userId6 = userId11;
            baseCommentsInfo2 = baseCommentsInfo3;
            userId7 = userId9;
            num5 = num9;
            num6 = num10;
            userId8 = userId10;
            wallGeo2 = wallGeo3;
            num7 = num11;
            bool2 = bool3;
            baseLikesInfo2 = baseLikesInfo3;
            num8 = num12;
            wallPostSource2 = wallPostSource3;
            wallPostType2 = wallPostType3;
            baseRepostsInfo2 = baseRepostsInfo3;
        }
        return wallWallpostToId2.copy(list2, baseCommentsInfo2, userId7, num5, num6, userId8, wallGeo2, num7, bool2, baseLikesInfo2, num8, wallPostSource2, wallPostType2, baseRepostsInfo2, userId6, str2, userId5);
    }

    @Nullable
    public final List<WallWallpostAttachment> component1() {
        return this.attachments;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final BaseLikesInfo getLikes() {
        return this.likes;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Integer getPostId() {
        return this.postId;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final WallPostSource getPostSource() {
        return this.postSource;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final WallPostType getPostType() {
        return this.postType;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final BaseRepostsInfo getReposts() {
        return this.reposts;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final UserId getSignerId() {
        return this.signerId;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final UserId getToId() {
        return this.toId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final BaseCommentsInfo getComments() {
        return this.comments;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final UserId getCopyOwnerId() {
        return this.copyOwnerId;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getCopyPostId() {
        return this.copyPostId;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Integer getDate() {
        return this.date;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final UserId getFromId() {
        return this.fromId;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final WallGeo getGeo() {
        return this.geo;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Boolean getIsFavorite() {
        return this.isFavorite;
    }

    @NotNull
    public final WallWallpostToId copy(@Nullable List<WallWallpostAttachment> attachments, @Nullable BaseCommentsInfo comments, @Nullable UserId copyOwnerId, @Nullable Integer copyPostId, @Nullable Integer date, @Nullable UserId fromId, @Nullable WallGeo geo, @Nullable Integer id2, @Nullable Boolean isFavorite, @Nullable BaseLikesInfo likes, @Nullable Integer postId, @Nullable WallPostSource postSource, @Nullable WallPostType postType, @Nullable BaseRepostsInfo reposts, @Nullable UserId signerId, @Nullable String text, @Nullable UserId toId) {
        return new WallWallpostToId(attachments, comments, copyOwnerId, copyPostId, date, fromId, geo, id2, isFavorite, likes, postId, postSource, postType, reposts, signerId, text, toId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WallWallpostToId)) {
            return false;
        }
        WallWallpostToId wallWallpostToId = (WallWallpostToId) other;
        return Intrinsics.areEqual(this.attachments, wallWallpostToId.attachments) && Intrinsics.areEqual(this.comments, wallWallpostToId.comments) && Intrinsics.areEqual(this.copyOwnerId, wallWallpostToId.copyOwnerId) && Intrinsics.areEqual(this.copyPostId, wallWallpostToId.copyPostId) && Intrinsics.areEqual(this.date, wallWallpostToId.date) && Intrinsics.areEqual(this.fromId, wallWallpostToId.fromId) && Intrinsics.areEqual(this.geo, wallWallpostToId.geo) && Intrinsics.areEqual(this.id, wallWallpostToId.id) && Intrinsics.areEqual(this.isFavorite, wallWallpostToId.isFavorite) && Intrinsics.areEqual(this.likes, wallWallpostToId.likes) && Intrinsics.areEqual(this.postId, wallWallpostToId.postId) && Intrinsics.areEqual(this.postSource, wallWallpostToId.postSource) && this.postType == wallWallpostToId.postType && Intrinsics.areEqual(this.reposts, wallWallpostToId.reposts) && Intrinsics.areEqual(this.signerId, wallWallpostToId.signerId) && Intrinsics.areEqual(this.text, wallWallpostToId.text) && Intrinsics.areEqual(this.toId, wallWallpostToId.toId);
    }

    @Nullable
    public final List<WallWallpostAttachment> getAttachments() {
        return this.attachments;
    }

    @Nullable
    public final BaseCommentsInfo getComments() {
        return this.comments;
    }

    @Nullable
    public final UserId getCopyOwnerId() {
        return this.copyOwnerId;
    }

    @Nullable
    public final Integer getCopyPostId() {
        return this.copyPostId;
    }

    @Nullable
    public final Integer getDate() {
        return this.date;
    }

    @Nullable
    public final UserId getFromId() {
        return this.fromId;
    }

    @Nullable
    public final WallGeo getGeo() {
        return this.geo;
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    public final BaseLikesInfo getLikes() {
        return this.likes;
    }

    @Nullable
    public final Integer getPostId() {
        return this.postId;
    }

    @Nullable
    public final WallPostSource getPostSource() {
        return this.postSource;
    }

    @Nullable
    public final WallPostType getPostType() {
        return this.postType;
    }

    @Nullable
    public final BaseRepostsInfo getReposts() {
        return this.reposts;
    }

    @Nullable
    public final UserId getSignerId() {
        return this.signerId;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final UserId getToId() {
        return this.toId;
    }

    public int hashCode() {
        List<WallWallpostAttachment> list = this.attachments;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        BaseCommentsInfo baseCommentsInfo = this.comments;
        int iHashCode2 = (iHashCode + (baseCommentsInfo == null ? 0 : baseCommentsInfo.hashCode())) * 31;
        UserId userId = this.copyOwnerId;
        int iHashCode3 = (iHashCode2 + (userId == null ? 0 : userId.hashCode())) * 31;
        Integer num = this.copyPostId;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.date;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        UserId userId2 = this.fromId;
        int iHashCode6 = (iHashCode5 + (userId2 == null ? 0 : userId2.hashCode())) * 31;
        WallGeo wallGeo = this.geo;
        int iHashCode7 = (iHashCode6 + (wallGeo == null ? 0 : wallGeo.hashCode())) * 31;
        Integer num3 = this.id;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.isFavorite;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        BaseLikesInfo baseLikesInfo = this.likes;
        int iHashCode10 = (iHashCode9 + (baseLikesInfo == null ? 0 : baseLikesInfo.hashCode())) * 31;
        Integer num4 = this.postId;
        int iHashCode11 = (iHashCode10 + (num4 == null ? 0 : num4.hashCode())) * 31;
        WallPostSource wallPostSource = this.postSource;
        int iHashCode12 = (iHashCode11 + (wallPostSource == null ? 0 : wallPostSource.hashCode())) * 31;
        WallPostType wallPostType = this.postType;
        int iHashCode13 = (iHashCode12 + (wallPostType == null ? 0 : wallPostType.hashCode())) * 31;
        BaseRepostsInfo baseRepostsInfo = this.reposts;
        int iHashCode14 = (iHashCode13 + (baseRepostsInfo == null ? 0 : baseRepostsInfo.hashCode())) * 31;
        UserId userId3 = this.signerId;
        int iHashCode15 = (iHashCode14 + (userId3 == null ? 0 : userId3.hashCode())) * 31;
        String str = this.text;
        int iHashCode16 = (iHashCode15 + (str == null ? 0 : str.hashCode())) * 31;
        UserId userId4 = this.toId;
        return iHashCode16 + (userId4 != null ? userId4.hashCode() : 0);
    }

    @Nullable
    public final Boolean isFavorite() {
        return this.isFavorite;
    }

    @NotNull
    public String toString() {
        return "WallWallpostToId(attachments=" + this.attachments + ", comments=" + this.comments + ", copyOwnerId=" + this.copyOwnerId + ", copyPostId=" + this.copyPostId + ", date=" + this.date + ", fromId=" + this.fromId + ", geo=" + this.geo + ", id=" + this.id + ", isFavorite=" + this.isFavorite + ", likes=" + this.likes + ", postId=" + this.postId + ", postSource=" + this.postSource + ", postType=" + this.postType + ", reposts=" + this.reposts + ", signerId=" + this.signerId + ", text=" + this.text + ", toId=" + this.toId + ")";
    }

    public WallWallpostToId(@Nullable List<WallWallpostAttachment> list, @Nullable BaseCommentsInfo baseCommentsInfo, @Nullable UserId userId, @Nullable Integer num, @Nullable Integer num2, @Nullable UserId userId2, @Nullable WallGeo wallGeo, @Nullable Integer num3, @Nullable Boolean bool, @Nullable BaseLikesInfo baseLikesInfo, @Nullable Integer num4, @Nullable WallPostSource wallPostSource, @Nullable WallPostType wallPostType, @Nullable BaseRepostsInfo baseRepostsInfo, @Nullable UserId userId3, @Nullable String str, @Nullable UserId userId4) {
        this.attachments = list;
        this.comments = baseCommentsInfo;
        this.copyOwnerId = userId;
        this.copyPostId = num;
        this.date = num2;
        this.fromId = userId2;
        this.geo = wallGeo;
        this.id = num3;
        this.isFavorite = bool;
        this.likes = baseLikesInfo;
        this.postId = num4;
        this.postSource = wallPostSource;
        this.postType = wallPostType;
        this.reposts = baseRepostsInfo;
        this.signerId = userId3;
        this.text = str;
        this.toId = userId4;
    }

    public /* synthetic */ WallWallpostToId(List list, BaseCommentsInfo baseCommentsInfo, UserId userId, Integer num, Integer num2, UserId userId2, WallGeo wallGeo, Integer num3, Boolean bool, BaseLikesInfo baseLikesInfo, Integer num4, WallPostSource wallPostSource, WallPostType wallPostType, BaseRepostsInfo baseRepostsInfo, UserId userId3, String str, UserId userId4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : baseCommentsInfo, (i11 & 4) != 0 ? null : userId, (i11 & 8) != 0 ? null : num, (i11 & 16) != 0 ? null : num2, (i11 & 32) != 0 ? null : userId2, (i11 & 64) != 0 ? null : wallGeo, (i11 & 128) != 0 ? null : num3, (i11 & 256) != 0 ? null : bool, (i11 & 512) != 0 ? null : baseLikesInfo, (i11 & 1024) != 0 ? null : num4, (i11 & 2048) != 0 ? null : wallPostSource, (i11 & 4096) != 0 ? null : wallPostType, (i11 & 8192) != 0 ? null : baseRepostsInfo, (i11 & 16384) != 0 ? null : userId3, (i11 & 32768) != 0 ? null : str, (i11 & 65536) != 0 ? null : userId4);
    }
}
