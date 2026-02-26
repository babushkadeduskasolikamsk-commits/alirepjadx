package com.p130vk.sdk.api.users.dto;

import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\bM\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B¥\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ®\u0002\u0010N\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010OJ\u0013\u0010P\u001a\u00020Q2\b\u0010R\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010S\u001a\u00020\u0003HÖ\u0001J\t\u0010T\u001a\u00020UHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001dR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b \u0010\u001dR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b!\u0010\u001dR\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\"\u0010\u001dR\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b#\u0010\u001dR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b$\u0010\u001dR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b%\u0010\u001dR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b&\u0010\u001dR\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b'\u0010\u001dR\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b(\u0010\u001dR\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b)\u0010\u001dR\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b*\u0010\u001dR\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b+\u0010\u001dR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b,\u0010\u001dR\u001a\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b-\u0010\u001dR\u001a\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b.\u0010\u001dR\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b/\u0010\u001dR\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b0\u0010\u001dR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b1\u0010\u001dR\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b2\u0010\u001dR\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b3\u0010\u001dR\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b4\u0010\u001dR\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b5\u0010\u001d¨\u0006V"}, m57991d2 = {"Lcom/vk/sdk/api/users/dto/UsersUserCounters;", "", "albums", "", "badges", "audios", "followers", "friends", "gifts", "groups", "notes", "onlineFriends", "pages", "photos", "subscriptions", "userPhotos", "userVideos", "videos", "newPhotoTags", "newRecognitionTags", "mutualFriends", "posts", "articles", "wishes", "podcasts", "clips", "clipsFollowers", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getAlbums", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getArticles", "getAudios", "getBadges", "getClips", "getClipsFollowers", "getFollowers", "getFriends", "getGifts", "getGroups", "getMutualFriends", "getNewPhotoTags", "getNewRecognitionTags", "getNotes", "getOnlineFriends", "getPages", "getPhotos", "getPodcasts", "getPosts", "getSubscriptions", "getUserPhotos", "getUserVideos", "getVideos", "getWishes", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/vk/sdk/api/users/dto/UsersUserCounters;", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UsersUserCounters {

    @SerializedName("albums")
    @Nullable
    private final Integer albums;

    @SerializedName("articles")
    @Nullable
    private final Integer articles;

    @SerializedName("audios")
    @Nullable
    private final Integer audios;

    @SerializedName("badges")
    @Nullable
    private final Integer badges;

    @SerializedName("clips")
    @Nullable
    private final Integer clips;

    @SerializedName("clips_followers")
    @Nullable
    private final Integer clipsFollowers;

    @SerializedName("followers")
    @Nullable
    private final Integer followers;

    @SerializedName("friends")
    @Nullable
    private final Integer friends;

    @SerializedName("gifts")
    @Nullable
    private final Integer gifts;

    @SerializedName("groups")
    @Nullable
    private final Integer groups;

    @SerializedName("mutual_friends")
    @Nullable
    private final Integer mutualFriends;

    @SerializedName("new_photo_tags")
    @Nullable
    private final Integer newPhotoTags;

    @SerializedName("new_recognition_tags")
    @Nullable
    private final Integer newRecognitionTags;

    @SerializedName("notes")
    @Nullable
    private final Integer notes;

    @SerializedName("online_friends")
    @Nullable
    private final Integer onlineFriends;

    @SerializedName("pages")
    @Nullable
    private final Integer pages;

    @SerializedName("photos")
    @Nullable
    private final Integer photos;

    @SerializedName("podcasts")
    @Nullable
    private final Integer podcasts;

    @SerializedName("posts")
    @Nullable
    private final Integer posts;

    @SerializedName("subscriptions")
    @Nullable
    private final Integer subscriptions;

    @SerializedName("user_photos")
    @Nullable
    private final Integer userPhotos;

    @SerializedName("user_videos")
    @Nullable
    private final Integer userVideos;

    @SerializedName("videos")
    @Nullable
    private final Integer videos;

    @SerializedName("wishes")
    @Nullable
    private final Integer wishes;

    public UsersUserCounters() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777215, null);
    }

    public static /* synthetic */ UsersUserCounters copy$default(UsersUserCounters usersUserCounters, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, Integer num13, Integer num14, Integer num15, Integer num16, Integer num17, Integer num18, Integer num19, Integer num20, Integer num21, Integer num22, Integer num23, Integer num24, int i11, Object obj) {
        Integer num25;
        Integer num26;
        Integer num27 = (i11 & 1) != 0 ? usersUserCounters.albums : num;
        Integer num28 = (i11 & 2) != 0 ? usersUserCounters.badges : num2;
        Integer num29 = (i11 & 4) != 0 ? usersUserCounters.audios : num3;
        Integer num30 = (i11 & 8) != 0 ? usersUserCounters.followers : num4;
        Integer num31 = (i11 & 16) != 0 ? usersUserCounters.friends : num5;
        Integer num32 = (i11 & 32) != 0 ? usersUserCounters.gifts : num6;
        Integer num33 = (i11 & 64) != 0 ? usersUserCounters.groups : num7;
        Integer num34 = (i11 & 128) != 0 ? usersUserCounters.notes : num8;
        Integer num35 = (i11 & 256) != 0 ? usersUserCounters.onlineFriends : num9;
        Integer num36 = (i11 & 512) != 0 ? usersUserCounters.pages : num10;
        Integer num37 = (i11 & 1024) != 0 ? usersUserCounters.photos : num11;
        Integer num38 = (i11 & 2048) != 0 ? usersUserCounters.subscriptions : num12;
        Integer num39 = (i11 & 4096) != 0 ? usersUserCounters.userPhotos : num13;
        Integer num40 = (i11 & 8192) != 0 ? usersUserCounters.userVideos : num14;
        Integer num41 = num27;
        Integer num42 = (i11 & 16384) != 0 ? usersUserCounters.videos : num15;
        Integer num43 = (i11 & 32768) != 0 ? usersUserCounters.newPhotoTags : num16;
        Integer num44 = (i11 & 65536) != 0 ? usersUserCounters.newRecognitionTags : num17;
        Integer num45 = (i11 & 131072) != 0 ? usersUserCounters.mutualFriends : num18;
        Integer num46 = (i11 & 262144) != 0 ? usersUserCounters.posts : num19;
        Integer num47 = (i11 & 524288) != 0 ? usersUserCounters.articles : num20;
        Integer num48 = (i11 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? usersUserCounters.wishes : num21;
        Integer num49 = (i11 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? usersUserCounters.podcasts : num22;
        Integer num50 = (i11 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? usersUserCounters.clips : num23;
        if ((i11 & 8388608) != 0) {
            num26 = num50;
            num25 = usersUserCounters.clipsFollowers;
        } else {
            num25 = num24;
            num26 = num50;
        }
        return usersUserCounters.copy(num41, num28, num29, num30, num31, num32, num33, num34, num35, num36, num37, num38, num39, num40, num42, num43, num44, num45, num46, num47, num48, num49, num26, num25);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getAlbums() {
        return this.albums;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Integer getPages() {
        return this.pages;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Integer getPhotos() {
        return this.photos;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final Integer getSubscriptions() {
        return this.subscriptions;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final Integer getUserPhotos() {
        return this.userPhotos;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final Integer getUserVideos() {
        return this.userVideos;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final Integer getVideos() {
        return this.videos;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final Integer getNewPhotoTags() {
        return this.newPhotoTags;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final Integer getNewRecognitionTags() {
        return this.newRecognitionTags;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final Integer getMutualFriends() {
        return this.mutualFriends;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final Integer getPosts() {
        return this.posts;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getBadges() {
        return this.badges;
    }

    @Nullable
    /* renamed from: component20, reason: from getter */
    public final Integer getArticles() {
        return this.articles;
    }

    @Nullable
    /* renamed from: component21, reason: from getter */
    public final Integer getWishes() {
        return this.wishes;
    }

    @Nullable
    /* renamed from: component22, reason: from getter */
    public final Integer getPodcasts() {
        return this.podcasts;
    }

    @Nullable
    /* renamed from: component23, reason: from getter */
    public final Integer getClips() {
        return this.clips;
    }

    @Nullable
    /* renamed from: component24, reason: from getter */
    public final Integer getClipsFollowers() {
        return this.clipsFollowers;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getAudios() {
        return this.audios;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getFollowers() {
        return this.followers;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Integer getFriends() {
        return this.friends;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Integer getGifts() {
        return this.gifts;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Integer getGroups() {
        return this.groups;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Integer getNotes() {
        return this.notes;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Integer getOnlineFriends() {
        return this.onlineFriends;
    }

    @NotNull
    public final UsersUserCounters copy(@Nullable Integer albums, @Nullable Integer badges, @Nullable Integer audios, @Nullable Integer followers, @Nullable Integer friends, @Nullable Integer gifts, @Nullable Integer groups, @Nullable Integer notes, @Nullable Integer onlineFriends, @Nullable Integer pages, @Nullable Integer photos, @Nullable Integer subscriptions, @Nullable Integer userPhotos, @Nullable Integer userVideos, @Nullable Integer videos, @Nullable Integer newPhotoTags, @Nullable Integer newRecognitionTags, @Nullable Integer mutualFriends, @Nullable Integer posts, @Nullable Integer articles, @Nullable Integer wishes, @Nullable Integer podcasts, @Nullable Integer clips, @Nullable Integer clipsFollowers) {
        return new UsersUserCounters(albums, badges, audios, followers, friends, gifts, groups, notes, onlineFriends, pages, photos, subscriptions, userPhotos, userVideos, videos, newPhotoTags, newRecognitionTags, mutualFriends, posts, articles, wishes, podcasts, clips, clipsFollowers);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsersUserCounters)) {
            return false;
        }
        UsersUserCounters usersUserCounters = (UsersUserCounters) other;
        return Intrinsics.areEqual(this.albums, usersUserCounters.albums) && Intrinsics.areEqual(this.badges, usersUserCounters.badges) && Intrinsics.areEqual(this.audios, usersUserCounters.audios) && Intrinsics.areEqual(this.followers, usersUserCounters.followers) && Intrinsics.areEqual(this.friends, usersUserCounters.friends) && Intrinsics.areEqual(this.gifts, usersUserCounters.gifts) && Intrinsics.areEqual(this.groups, usersUserCounters.groups) && Intrinsics.areEqual(this.notes, usersUserCounters.notes) && Intrinsics.areEqual(this.onlineFriends, usersUserCounters.onlineFriends) && Intrinsics.areEqual(this.pages, usersUserCounters.pages) && Intrinsics.areEqual(this.photos, usersUserCounters.photos) && Intrinsics.areEqual(this.subscriptions, usersUserCounters.subscriptions) && Intrinsics.areEqual(this.userPhotos, usersUserCounters.userPhotos) && Intrinsics.areEqual(this.userVideos, usersUserCounters.userVideos) && Intrinsics.areEqual(this.videos, usersUserCounters.videos) && Intrinsics.areEqual(this.newPhotoTags, usersUserCounters.newPhotoTags) && Intrinsics.areEqual(this.newRecognitionTags, usersUserCounters.newRecognitionTags) && Intrinsics.areEqual(this.mutualFriends, usersUserCounters.mutualFriends) && Intrinsics.areEqual(this.posts, usersUserCounters.posts) && Intrinsics.areEqual(this.articles, usersUserCounters.articles) && Intrinsics.areEqual(this.wishes, usersUserCounters.wishes) && Intrinsics.areEqual(this.podcasts, usersUserCounters.podcasts) && Intrinsics.areEqual(this.clips, usersUserCounters.clips) && Intrinsics.areEqual(this.clipsFollowers, usersUserCounters.clipsFollowers);
    }

    @Nullable
    public final Integer getAlbums() {
        return this.albums;
    }

    @Nullable
    public final Integer getArticles() {
        return this.articles;
    }

    @Nullable
    public final Integer getAudios() {
        return this.audios;
    }

    @Nullable
    public final Integer getBadges() {
        return this.badges;
    }

    @Nullable
    public final Integer getClips() {
        return this.clips;
    }

    @Nullable
    public final Integer getClipsFollowers() {
        return this.clipsFollowers;
    }

    @Nullable
    public final Integer getFollowers() {
        return this.followers;
    }

    @Nullable
    public final Integer getFriends() {
        return this.friends;
    }

    @Nullable
    public final Integer getGifts() {
        return this.gifts;
    }

    @Nullable
    public final Integer getGroups() {
        return this.groups;
    }

    @Nullable
    public final Integer getMutualFriends() {
        return this.mutualFriends;
    }

    @Nullable
    public final Integer getNewPhotoTags() {
        return this.newPhotoTags;
    }

    @Nullable
    public final Integer getNewRecognitionTags() {
        return this.newRecognitionTags;
    }

    @Nullable
    public final Integer getNotes() {
        return this.notes;
    }

    @Nullable
    public final Integer getOnlineFriends() {
        return this.onlineFriends;
    }

    @Nullable
    public final Integer getPages() {
        return this.pages;
    }

    @Nullable
    public final Integer getPhotos() {
        return this.photos;
    }

    @Nullable
    public final Integer getPodcasts() {
        return this.podcasts;
    }

    @Nullable
    public final Integer getPosts() {
        return this.posts;
    }

    @Nullable
    public final Integer getSubscriptions() {
        return this.subscriptions;
    }

    @Nullable
    public final Integer getUserPhotos() {
        return this.userPhotos;
    }

    @Nullable
    public final Integer getUserVideos() {
        return this.userVideos;
    }

    @Nullable
    public final Integer getVideos() {
        return this.videos;
    }

    @Nullable
    public final Integer getWishes() {
        return this.wishes;
    }

    public int hashCode() {
        Integer num = this.albums;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.badges;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.audios;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.followers;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.friends;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.gifts;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.groups;
        int iHashCode7 = (iHashCode6 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.notes;
        int iHashCode8 = (iHashCode7 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.onlineFriends;
        int iHashCode9 = (iHashCode8 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.pages;
        int iHashCode10 = (iHashCode9 + (num10 == null ? 0 : num10.hashCode())) * 31;
        Integer num11 = this.photos;
        int iHashCode11 = (iHashCode10 + (num11 == null ? 0 : num11.hashCode())) * 31;
        Integer num12 = this.subscriptions;
        int iHashCode12 = (iHashCode11 + (num12 == null ? 0 : num12.hashCode())) * 31;
        Integer num13 = this.userPhotos;
        int iHashCode13 = (iHashCode12 + (num13 == null ? 0 : num13.hashCode())) * 31;
        Integer num14 = this.userVideos;
        int iHashCode14 = (iHashCode13 + (num14 == null ? 0 : num14.hashCode())) * 31;
        Integer num15 = this.videos;
        int iHashCode15 = (iHashCode14 + (num15 == null ? 0 : num15.hashCode())) * 31;
        Integer num16 = this.newPhotoTags;
        int iHashCode16 = (iHashCode15 + (num16 == null ? 0 : num16.hashCode())) * 31;
        Integer num17 = this.newRecognitionTags;
        int iHashCode17 = (iHashCode16 + (num17 == null ? 0 : num17.hashCode())) * 31;
        Integer num18 = this.mutualFriends;
        int iHashCode18 = (iHashCode17 + (num18 == null ? 0 : num18.hashCode())) * 31;
        Integer num19 = this.posts;
        int iHashCode19 = (iHashCode18 + (num19 == null ? 0 : num19.hashCode())) * 31;
        Integer num20 = this.articles;
        int iHashCode20 = (iHashCode19 + (num20 == null ? 0 : num20.hashCode())) * 31;
        Integer num21 = this.wishes;
        int iHashCode21 = (iHashCode20 + (num21 == null ? 0 : num21.hashCode())) * 31;
        Integer num22 = this.podcasts;
        int iHashCode22 = (iHashCode21 + (num22 == null ? 0 : num22.hashCode())) * 31;
        Integer num23 = this.clips;
        int iHashCode23 = (iHashCode22 + (num23 == null ? 0 : num23.hashCode())) * 31;
        Integer num24 = this.clipsFollowers;
        return iHashCode23 + (num24 != null ? num24.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UsersUserCounters(albums=" + this.albums + ", badges=" + this.badges + ", audios=" + this.audios + ", followers=" + this.followers + ", friends=" + this.friends + ", gifts=" + this.gifts + ", groups=" + this.groups + ", notes=" + this.notes + ", onlineFriends=" + this.onlineFriends + ", pages=" + this.pages + ", photos=" + this.photos + ", subscriptions=" + this.subscriptions + ", userPhotos=" + this.userPhotos + ", userVideos=" + this.userVideos + ", videos=" + this.videos + ", newPhotoTags=" + this.newPhotoTags + ", newRecognitionTags=" + this.newRecognitionTags + ", mutualFriends=" + this.mutualFriends + ", posts=" + this.posts + ", articles=" + this.articles + ", wishes=" + this.wishes + ", podcasts=" + this.podcasts + ", clips=" + this.clips + ", clipsFollowers=" + this.clipsFollowers + ")";
    }

    public UsersUserCounters(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Integer num5, @Nullable Integer num6, @Nullable Integer num7, @Nullable Integer num8, @Nullable Integer num9, @Nullable Integer num10, @Nullable Integer num11, @Nullable Integer num12, @Nullable Integer num13, @Nullable Integer num14, @Nullable Integer num15, @Nullable Integer num16, @Nullable Integer num17, @Nullable Integer num18, @Nullable Integer num19, @Nullable Integer num20, @Nullable Integer num21, @Nullable Integer num22, @Nullable Integer num23, @Nullable Integer num24) {
        this.albums = num;
        this.badges = num2;
        this.audios = num3;
        this.followers = num4;
        this.friends = num5;
        this.gifts = num6;
        this.groups = num7;
        this.notes = num8;
        this.onlineFriends = num9;
        this.pages = num10;
        this.photos = num11;
        this.subscriptions = num12;
        this.userPhotos = num13;
        this.userVideos = num14;
        this.videos = num15;
        this.newPhotoTags = num16;
        this.newRecognitionTags = num17;
        this.mutualFriends = num18;
        this.posts = num19;
        this.articles = num20;
        this.wishes = num21;
        this.podcasts = num22;
        this.clips = num23;
        this.clipsFollowers = num24;
    }

    public /* synthetic */ UsersUserCounters(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, Integer num13, Integer num14, Integer num15, Integer num16, Integer num17, Integer num18, Integer num19, Integer num20, Integer num21, Integer num22, Integer num23, Integer num24, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : num2, (i11 & 4) != 0 ? null : num3, (i11 & 8) != 0 ? null : num4, (i11 & 16) != 0 ? null : num5, (i11 & 32) != 0 ? null : num6, (i11 & 64) != 0 ? null : num7, (i11 & 128) != 0 ? null : num8, (i11 & 256) != 0 ? null : num9, (i11 & 512) != 0 ? null : num10, (i11 & 1024) != 0 ? null : num11, (i11 & 2048) != 0 ? null : num12, (i11 & 4096) != 0 ? null : num13, (i11 & 8192) != 0 ? null : num14, (i11 & 16384) != 0 ? null : num15, (i11 & 32768) != 0 ? null : num16, (i11 & 65536) != 0 ? null : num17, (i11 & 131072) != 0 ? null : num18, (i11 & 262144) != 0 ? null : num19, (i11 & 524288) != 0 ? null : num20, (i11 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? null : num21, (i11 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? null : num22, (i11 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? null : num23, (i11 & 8388608) != 0 ? null : num24);
    }
}
