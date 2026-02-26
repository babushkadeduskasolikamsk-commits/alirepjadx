package com.twitter.sdk.android.core.models;

import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes5.dex */
public class Tweet {

    @SerializedName("card")
    public final Card card;

    @SerializedName("coordinates")
    public final Coordinates coordinates;

    @SerializedName("created_at")
    public final String createdAt;

    @SerializedName("current_user_retweet")
    public final Object currentUserRetweet;

    @SerializedName("display_text_range")
    public final List<Integer> displayTextRange;

    @SerializedName("entities")
    public final TweetEntities entities;

    @SerializedName("extended_entities")
    public final TweetEntities extendedEntities;

    @SerializedName("favorite_count")
    public final Integer favoriteCount;

    @SerializedName("favorited")
    public final boolean favorited;

    @SerializedName("filter_level")
    public final String filterLevel;

    /* renamed from: id */
    @SerializedName("id")
    public final long f38684id;

    @SerializedName("id_str")
    public final String idStr;

    @SerializedName("in_reply_to_screen_name")
    public final String inReplyToScreenName;

    @SerializedName("in_reply_to_status_id")
    public final long inReplyToStatusId;

    @SerializedName("in_reply_to_status_id_str")
    public final String inReplyToStatusIdStr;

    @SerializedName("in_reply_to_user_id")
    public final long inReplyToUserId;

    @SerializedName("in_reply_to_user_id_str")
    public final String inReplyToUserIdStr;

    @SerializedName("lang")
    public final String lang;

    @SerializedName("place")
    public final Place place;

    @SerializedName("possibly_sensitive")
    public final boolean possiblySensitive;

    @SerializedName("quoted_status")
    public final Tweet quotedStatus;

    @SerializedName("quoted_status_id")
    public final long quotedStatusId;

    @SerializedName("quoted_status_id_str")
    public final String quotedStatusIdStr;

    @SerializedName("retweet_count")
    public final int retweetCount;

    @SerializedName("retweeted")
    public final boolean retweeted;

    @SerializedName("retweeted_status")
    public final Tweet retweetedStatus;

    @SerializedName("scopes")
    public final Object scopes;

    @SerializedName("source")
    public final String source;

    @SerializedName(alternate = {"full_text"}, value = "text")
    public final String text;

    @SerializedName("truncated")
    public final boolean truncated;

    @SerializedName(DictionaryKeys.V2_USER)
    public final User user;

    @SerializedName("withheld_copyright")
    public final boolean withheldCopyright;

    @SerializedName("withheld_in_countries")
    public final List<String> withheldInCountries;

    @SerializedName("withheld_scope")
    public final String withheldScope;

    /* JADX WARN: Illegal instructions before constructor call */
    private Tweet() {
        TweetEntities tweetEntities = TweetEntities.f38685a;
        this(null, null, null, tweetEntities, tweetEntities, 0, false, null, 0L, "0", null, 0L, "0", 0L, "0", null, null, false, null, 0L, "0", null, 0, false, null, null, null, null, false, null, false, null, null, null);
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof Tweet) && this.f38684id == ((Tweet) obj).f38684id;
    }

    public int hashCode() {
        return (int) this.f38684id;
    }

    public Tweet(Coordinates coordinates, String str, Object obj, TweetEntities tweetEntities, TweetEntities tweetEntities2, Integer num, boolean z11, String str2, long j11, String str3, String str4, long j12, String str5, long j13, String str6, String str7, Place place, boolean z12, Object obj2, long j14, String str8, Tweet tweet, int i11, boolean z13, Tweet tweet2, String str9, String str10, List<Integer> list, boolean z14, User user, boolean z15, List<String> list2, String str11, Card card) {
        this.coordinates = coordinates;
        this.createdAt = str;
        this.currentUserRetweet = obj;
        this.entities = tweetEntities == null ? TweetEntities.f38685a : tweetEntities;
        this.extendedEntities = tweetEntities2 == null ? TweetEntities.f38685a : tweetEntities2;
        this.favoriteCount = num;
        this.favorited = z11;
        this.filterLevel = str2;
        this.f38684id = j11;
        this.idStr = str3;
        this.inReplyToScreenName = str4;
        this.inReplyToStatusId = j12;
        this.inReplyToStatusIdStr = str5;
        this.inReplyToUserId = j13;
        this.inReplyToUserIdStr = str6;
        this.lang = str7;
        this.place = place;
        this.possiblySensitive = z12;
        this.scopes = obj2;
        this.quotedStatusId = j14;
        this.quotedStatusIdStr = str8;
        this.quotedStatus = tweet;
        this.retweetCount = i11;
        this.retweeted = z13;
        this.retweetedStatus = tweet2;
        this.source = str9;
        this.text = str10;
        this.displayTextRange = AbstractC13048b.m46771a(list);
        this.truncated = z14;
        this.user = user;
        this.withheldCopyright = z15;
        this.withheldInCountries = AbstractC13048b.m46771a(list2);
        this.withheldScope = str11;
        this.card = card;
    }
}
