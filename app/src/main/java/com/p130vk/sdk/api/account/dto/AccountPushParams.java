package com.p130vk.sdk.api.account.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BÛ\u0002\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003¢\u0006\u0002\u0010\u0019J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003J\u0011\u00106\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003J\u0011\u00109\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003HÆ\u0003J\u0011\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003HÆ\u0003J\u0011\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003HÆ\u0003J\u0011\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003HÆ\u0003J\u0011\u0010>\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003J\u0011\u0010?\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003Jß\u0002\u0010A\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00032\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00032\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00032\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00032\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00032\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00032\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00032\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00032\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00032\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00032\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00032\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0001J\u0013\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010E\u001a\u00020FHÖ\u0001J\t\u0010G\u001a\u00020HHÖ\u0001R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u001e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u001e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u001e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001bR\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001b¨\u0006I"}, m57991d2 = {"Lcom/vk/sdk/api/account/dto/AccountPushParams;", "", "msg", "", "Lcom/vk/sdk/api/account/dto/AccountPushParamsMode;", "chat", "like", "Lcom/vk/sdk/api/account/dto/AccountPushParamsSettings;", "repost", "comment", "mention", "reply", "Lcom/vk/sdk/api/account/dto/AccountPushParamsOnoff;", "newPost", "wallPost", "wallPublish", "friend", "friendFound", "friendAccepted", "groupInvite", "groupAccepted", "birthday", "eventSoon", "appRequest", "sdkOpen", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getAppRequest", "()Ljava/util/List;", "getBirthday", "getChat", "getComment", "getEventSoon", "getFriend", "getFriendAccepted", "getFriendFound", "getGroupAccepted", "getGroupInvite", "getLike", "getMention", "getMsg", "getNewPost", "getReply", "getRepost", "getSdkOpen", "getWallPost", "getWallPublish", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AccountPushParams {

    @SerializedName("app_request")
    @Nullable
    private final List<AccountPushParamsOnoff> appRequest;

    @SerializedName("birthday")
    @Nullable
    private final List<AccountPushParamsOnoff> birthday;

    @SerializedName("chat")
    @Nullable
    private final List<AccountPushParamsMode> chat;

    @SerializedName("comment")
    @Nullable
    private final List<AccountPushParamsSettings> comment;

    @SerializedName("event_soon")
    @Nullable
    private final List<AccountPushParamsOnoff> eventSoon;

    @SerializedName("friend")
    @Nullable
    private final List<AccountPushParamsOnoff> friend;

    @SerializedName("friend_accepted")
    @Nullable
    private final List<AccountPushParamsOnoff> friendAccepted;

    @SerializedName("friend_found")
    @Nullable
    private final List<AccountPushParamsOnoff> friendFound;

    @SerializedName("group_accepted")
    @Nullable
    private final List<AccountPushParamsOnoff> groupAccepted;

    @SerializedName("group_invite")
    @Nullable
    private final List<AccountPushParamsOnoff> groupInvite;

    @SerializedName("like")
    @Nullable
    private final List<AccountPushParamsSettings> like;

    @SerializedName("mention")
    @Nullable
    private final List<AccountPushParamsSettings> mention;

    @SerializedName("msg")
    @Nullable
    private final List<AccountPushParamsMode> msg;

    @SerializedName("new_post")
    @Nullable
    private final List<AccountPushParamsOnoff> newPost;

    @SerializedName("reply")
    @Nullable
    private final List<AccountPushParamsOnoff> reply;

    @SerializedName("repost")
    @Nullable
    private final List<AccountPushParamsSettings> repost;

    @SerializedName("sdk_open")
    @Nullable
    private final List<AccountPushParamsOnoff> sdkOpen;

    @SerializedName("wall_post")
    @Nullable
    private final List<AccountPushParamsOnoff> wallPost;

    @SerializedName("wall_publish")
    @Nullable
    private final List<AccountPushParamsOnoff> wallPublish;

    public AccountPushParams() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
    }

    public static /* synthetic */ AccountPushParams copy$default(AccountPushParams accountPushParams, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, List list11, List list12, List list13, List list14, List list15, List list16, List list17, List list18, List list19, int i11, Object obj) {
        List list20;
        List list21;
        List list22 = (i11 & 1) != 0 ? accountPushParams.msg : list;
        List list23 = (i11 & 2) != 0 ? accountPushParams.chat : list2;
        List list24 = (i11 & 4) != 0 ? accountPushParams.like : list3;
        List list25 = (i11 & 8) != 0 ? accountPushParams.repost : list4;
        List list26 = (i11 & 16) != 0 ? accountPushParams.comment : list5;
        List list27 = (i11 & 32) != 0 ? accountPushParams.mention : list6;
        List list28 = (i11 & 64) != 0 ? accountPushParams.reply : list7;
        List list29 = (i11 & 128) != 0 ? accountPushParams.newPost : list8;
        List list30 = (i11 & 256) != 0 ? accountPushParams.wallPost : list9;
        List list31 = (i11 & 512) != 0 ? accountPushParams.wallPublish : list10;
        List list32 = (i11 & 1024) != 0 ? accountPushParams.friend : list11;
        List list33 = (i11 & 2048) != 0 ? accountPushParams.friendFound : list12;
        List list34 = (i11 & 4096) != 0 ? accountPushParams.friendAccepted : list13;
        List list35 = (i11 & 8192) != 0 ? accountPushParams.groupInvite : list14;
        List list36 = list22;
        List list37 = (i11 & 16384) != 0 ? accountPushParams.groupAccepted : list15;
        List list38 = (i11 & 32768) != 0 ? accountPushParams.birthday : list16;
        List list39 = (i11 & 65536) != 0 ? accountPushParams.eventSoon : list17;
        List list40 = (i11 & 131072) != 0 ? accountPushParams.appRequest : list18;
        if ((i11 & 262144) != 0) {
            list21 = list40;
            list20 = accountPushParams.sdkOpen;
        } else {
            list20 = list19;
            list21 = list40;
        }
        return accountPushParams.copy(list36, list23, list24, list25, list26, list27, list28, list29, list30, list31, list32, list33, list34, list35, list37, list38, list39, list21, list20);
    }

    @Nullable
    public final List<AccountPushParamsMode> component1() {
        return this.msg;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> component10() {
        return this.wallPublish;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> component11() {
        return this.friend;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> component12() {
        return this.friendFound;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> component13() {
        return this.friendAccepted;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> component14() {
        return this.groupInvite;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> component15() {
        return this.groupAccepted;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> component16() {
        return this.birthday;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> component17() {
        return this.eventSoon;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> component18() {
        return this.appRequest;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> component19() {
        return this.sdkOpen;
    }

    @Nullable
    public final List<AccountPushParamsMode> component2() {
        return this.chat;
    }

    @Nullable
    public final List<AccountPushParamsSettings> component3() {
        return this.like;
    }

    @Nullable
    public final List<AccountPushParamsSettings> component4() {
        return this.repost;
    }

    @Nullable
    public final List<AccountPushParamsSettings> component5() {
        return this.comment;
    }

    @Nullable
    public final List<AccountPushParamsSettings> component6() {
        return this.mention;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> component7() {
        return this.reply;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> component8() {
        return this.newPost;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> component9() {
        return this.wallPost;
    }

    @NotNull
    public final AccountPushParams copy(@Nullable List<? extends AccountPushParamsMode> msg, @Nullable List<? extends AccountPushParamsMode> chat, @Nullable List<? extends AccountPushParamsSettings> like, @Nullable List<? extends AccountPushParamsSettings> repost, @Nullable List<? extends AccountPushParamsSettings> comment, @Nullable List<? extends AccountPushParamsSettings> mention, @Nullable List<? extends AccountPushParamsOnoff> reply, @Nullable List<? extends AccountPushParamsOnoff> newPost, @Nullable List<? extends AccountPushParamsOnoff> wallPost, @Nullable List<? extends AccountPushParamsOnoff> wallPublish, @Nullable List<? extends AccountPushParamsOnoff> friend, @Nullable List<? extends AccountPushParamsOnoff> friendFound, @Nullable List<? extends AccountPushParamsOnoff> friendAccepted, @Nullable List<? extends AccountPushParamsOnoff> groupInvite, @Nullable List<? extends AccountPushParamsOnoff> groupAccepted, @Nullable List<? extends AccountPushParamsOnoff> birthday, @Nullable List<? extends AccountPushParamsOnoff> eventSoon, @Nullable List<? extends AccountPushParamsOnoff> appRequest, @Nullable List<? extends AccountPushParamsOnoff> sdkOpen) {
        return new AccountPushParams(msg, chat, like, repost, comment, mention, reply, newPost, wallPost, wallPublish, friend, friendFound, friendAccepted, groupInvite, groupAccepted, birthday, eventSoon, appRequest, sdkOpen);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountPushParams)) {
            return false;
        }
        AccountPushParams accountPushParams = (AccountPushParams) other;
        return Intrinsics.areEqual(this.msg, accountPushParams.msg) && Intrinsics.areEqual(this.chat, accountPushParams.chat) && Intrinsics.areEqual(this.like, accountPushParams.like) && Intrinsics.areEqual(this.repost, accountPushParams.repost) && Intrinsics.areEqual(this.comment, accountPushParams.comment) && Intrinsics.areEqual(this.mention, accountPushParams.mention) && Intrinsics.areEqual(this.reply, accountPushParams.reply) && Intrinsics.areEqual(this.newPost, accountPushParams.newPost) && Intrinsics.areEqual(this.wallPost, accountPushParams.wallPost) && Intrinsics.areEqual(this.wallPublish, accountPushParams.wallPublish) && Intrinsics.areEqual(this.friend, accountPushParams.friend) && Intrinsics.areEqual(this.friendFound, accountPushParams.friendFound) && Intrinsics.areEqual(this.friendAccepted, accountPushParams.friendAccepted) && Intrinsics.areEqual(this.groupInvite, accountPushParams.groupInvite) && Intrinsics.areEqual(this.groupAccepted, accountPushParams.groupAccepted) && Intrinsics.areEqual(this.birthday, accountPushParams.birthday) && Intrinsics.areEqual(this.eventSoon, accountPushParams.eventSoon) && Intrinsics.areEqual(this.appRequest, accountPushParams.appRequest) && Intrinsics.areEqual(this.sdkOpen, accountPushParams.sdkOpen);
    }

    @Nullable
    public final List<AccountPushParamsOnoff> getAppRequest() {
        return this.appRequest;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> getBirthday() {
        return this.birthday;
    }

    @Nullable
    public final List<AccountPushParamsMode> getChat() {
        return this.chat;
    }

    @Nullable
    public final List<AccountPushParamsSettings> getComment() {
        return this.comment;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> getEventSoon() {
        return this.eventSoon;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> getFriend() {
        return this.friend;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> getFriendAccepted() {
        return this.friendAccepted;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> getFriendFound() {
        return this.friendFound;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> getGroupAccepted() {
        return this.groupAccepted;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> getGroupInvite() {
        return this.groupInvite;
    }

    @Nullable
    public final List<AccountPushParamsSettings> getLike() {
        return this.like;
    }

    @Nullable
    public final List<AccountPushParamsSettings> getMention() {
        return this.mention;
    }

    @Nullable
    public final List<AccountPushParamsMode> getMsg() {
        return this.msg;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> getNewPost() {
        return this.newPost;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> getReply() {
        return this.reply;
    }

    @Nullable
    public final List<AccountPushParamsSettings> getRepost() {
        return this.repost;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> getSdkOpen() {
        return this.sdkOpen;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> getWallPost() {
        return this.wallPost;
    }

    @Nullable
    public final List<AccountPushParamsOnoff> getWallPublish() {
        return this.wallPublish;
    }

    public int hashCode() {
        List<AccountPushParamsMode> list = this.msg;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<AccountPushParamsMode> list2 = this.chat;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<AccountPushParamsSettings> list3 = this.like;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<AccountPushParamsSettings> list4 = this.repost;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<AccountPushParamsSettings> list5 = this.comment;
        int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<AccountPushParamsSettings> list6 = this.mention;
        int iHashCode6 = (iHashCode5 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<AccountPushParamsOnoff> list7 = this.reply;
        int iHashCode7 = (iHashCode6 + (list7 == null ? 0 : list7.hashCode())) * 31;
        List<AccountPushParamsOnoff> list8 = this.newPost;
        int iHashCode8 = (iHashCode7 + (list8 == null ? 0 : list8.hashCode())) * 31;
        List<AccountPushParamsOnoff> list9 = this.wallPost;
        int iHashCode9 = (iHashCode8 + (list9 == null ? 0 : list9.hashCode())) * 31;
        List<AccountPushParamsOnoff> list10 = this.wallPublish;
        int iHashCode10 = (iHashCode9 + (list10 == null ? 0 : list10.hashCode())) * 31;
        List<AccountPushParamsOnoff> list11 = this.friend;
        int iHashCode11 = (iHashCode10 + (list11 == null ? 0 : list11.hashCode())) * 31;
        List<AccountPushParamsOnoff> list12 = this.friendFound;
        int iHashCode12 = (iHashCode11 + (list12 == null ? 0 : list12.hashCode())) * 31;
        List<AccountPushParamsOnoff> list13 = this.friendAccepted;
        int iHashCode13 = (iHashCode12 + (list13 == null ? 0 : list13.hashCode())) * 31;
        List<AccountPushParamsOnoff> list14 = this.groupInvite;
        int iHashCode14 = (iHashCode13 + (list14 == null ? 0 : list14.hashCode())) * 31;
        List<AccountPushParamsOnoff> list15 = this.groupAccepted;
        int iHashCode15 = (iHashCode14 + (list15 == null ? 0 : list15.hashCode())) * 31;
        List<AccountPushParamsOnoff> list16 = this.birthday;
        int iHashCode16 = (iHashCode15 + (list16 == null ? 0 : list16.hashCode())) * 31;
        List<AccountPushParamsOnoff> list17 = this.eventSoon;
        int iHashCode17 = (iHashCode16 + (list17 == null ? 0 : list17.hashCode())) * 31;
        List<AccountPushParamsOnoff> list18 = this.appRequest;
        int iHashCode18 = (iHashCode17 + (list18 == null ? 0 : list18.hashCode())) * 31;
        List<AccountPushParamsOnoff> list19 = this.sdkOpen;
        return iHashCode18 + (list19 != null ? list19.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AccountPushParams(msg=" + this.msg + ", chat=" + this.chat + ", like=" + this.like + ", repost=" + this.repost + ", comment=" + this.comment + ", mention=" + this.mention + ", reply=" + this.reply + ", newPost=" + this.newPost + ", wallPost=" + this.wallPost + ", wallPublish=" + this.wallPublish + ", friend=" + this.friend + ", friendFound=" + this.friendFound + ", friendAccepted=" + this.friendAccepted + ", groupInvite=" + this.groupInvite + ", groupAccepted=" + this.groupAccepted + ", birthday=" + this.birthday + ", eventSoon=" + this.eventSoon + ", appRequest=" + this.appRequest + ", sdkOpen=" + this.sdkOpen + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AccountPushParams(@Nullable List<? extends AccountPushParamsMode> list, @Nullable List<? extends AccountPushParamsMode> list2, @Nullable List<? extends AccountPushParamsSettings> list3, @Nullable List<? extends AccountPushParamsSettings> list4, @Nullable List<? extends AccountPushParamsSettings> list5, @Nullable List<? extends AccountPushParamsSettings> list6, @Nullable List<? extends AccountPushParamsOnoff> list7, @Nullable List<? extends AccountPushParamsOnoff> list8, @Nullable List<? extends AccountPushParamsOnoff> list9, @Nullable List<? extends AccountPushParamsOnoff> list10, @Nullable List<? extends AccountPushParamsOnoff> list11, @Nullable List<? extends AccountPushParamsOnoff> list12, @Nullable List<? extends AccountPushParamsOnoff> list13, @Nullable List<? extends AccountPushParamsOnoff> list14, @Nullable List<? extends AccountPushParamsOnoff> list15, @Nullable List<? extends AccountPushParamsOnoff> list16, @Nullable List<? extends AccountPushParamsOnoff> list17, @Nullable List<? extends AccountPushParamsOnoff> list18, @Nullable List<? extends AccountPushParamsOnoff> list19) {
        this.msg = list;
        this.chat = list2;
        this.like = list3;
        this.repost = list4;
        this.comment = list5;
        this.mention = list6;
        this.reply = list7;
        this.newPost = list8;
        this.wallPost = list9;
        this.wallPublish = list10;
        this.friend = list11;
        this.friendFound = list12;
        this.friendAccepted = list13;
        this.groupInvite = list14;
        this.groupAccepted = list15;
        this.birthday = list16;
        this.eventSoon = list17;
        this.appRequest = list18;
        this.sdkOpen = list19;
    }

    public /* synthetic */ AccountPushParams(List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, List list11, List list12, List list13, List list14, List list15, List list16, List list17, List list18, List list19, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : list2, (i11 & 4) != 0 ? null : list3, (i11 & 8) != 0 ? null : list4, (i11 & 16) != 0 ? null : list5, (i11 & 32) != 0 ? null : list6, (i11 & 64) != 0 ? null : list7, (i11 & 128) != 0 ? null : list8, (i11 & 256) != 0 ? null : list9, (i11 & 512) != 0 ? null : list10, (i11 & 1024) != 0 ? null : list11, (i11 & 2048) != 0 ? null : list12, (i11 & 4096) != 0 ? null : list13, (i11 & 8192) != 0 ? null : list14, (i11 & 16384) != 0 ? null : list15, (i11 & 32768) != 0 ? null : list16, (i11 & 65536) != 0 ? null : list17, (i11 & 131072) != 0 ? null : list18, (i11 & 262144) != 0 ? null : list19);
    }
}
