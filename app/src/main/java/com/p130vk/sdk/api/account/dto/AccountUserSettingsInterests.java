package com.p130vk.sdk.api.account.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006("}, m57991d2 = {"Lcom/vk/sdk/api/account/dto/AccountUserSettingsInterests;", "", "activities", "Lcom/vk/sdk/api/account/dto/AccountUserSettingsInterest;", "interests", "music", "tv", "movies", "books", "games", "quotes", "about", "(Lcom/vk/sdk/api/account/dto/AccountUserSettingsInterest;Lcom/vk/sdk/api/account/dto/AccountUserSettingsInterest;Lcom/vk/sdk/api/account/dto/AccountUserSettingsInterest;Lcom/vk/sdk/api/account/dto/AccountUserSettingsInterest;Lcom/vk/sdk/api/account/dto/AccountUserSettingsInterest;Lcom/vk/sdk/api/account/dto/AccountUserSettingsInterest;Lcom/vk/sdk/api/account/dto/AccountUserSettingsInterest;Lcom/vk/sdk/api/account/dto/AccountUserSettingsInterest;Lcom/vk/sdk/api/account/dto/AccountUserSettingsInterest;)V", "getAbout", "()Lcom/vk/sdk/api/account/dto/AccountUserSettingsInterest;", "getActivities", "getBooks", "getGames", "getInterests", "getMovies", "getMusic", "getQuotes", "getTv", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AccountUserSettingsInterests {

    @SerializedName("about")
    @Nullable
    private final AccountUserSettingsInterest about;

    @SerializedName("activities")
    @Nullable
    private final AccountUserSettingsInterest activities;

    @SerializedName("books")
    @Nullable
    private final AccountUserSettingsInterest books;

    @SerializedName("games")
    @Nullable
    private final AccountUserSettingsInterest games;

    @SerializedName("interests")
    @Nullable
    private final AccountUserSettingsInterest interests;

    @SerializedName("movies")
    @Nullable
    private final AccountUserSettingsInterest movies;

    @SerializedName("music")
    @Nullable
    private final AccountUserSettingsInterest music;

    @SerializedName("quotes")
    @Nullable
    private final AccountUserSettingsInterest quotes;

    @SerializedName("tv")
    @Nullable
    private final AccountUserSettingsInterest tv;

    public AccountUserSettingsInterests() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ AccountUserSettingsInterests copy$default(AccountUserSettingsInterests accountUserSettingsInterests, AccountUserSettingsInterest accountUserSettingsInterest, AccountUserSettingsInterest accountUserSettingsInterest2, AccountUserSettingsInterest accountUserSettingsInterest3, AccountUserSettingsInterest accountUserSettingsInterest4, AccountUserSettingsInterest accountUserSettingsInterest5, AccountUserSettingsInterest accountUserSettingsInterest6, AccountUserSettingsInterest accountUserSettingsInterest7, AccountUserSettingsInterest accountUserSettingsInterest8, AccountUserSettingsInterest accountUserSettingsInterest9, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            accountUserSettingsInterest = accountUserSettingsInterests.activities;
        }
        if ((i11 & 2) != 0) {
            accountUserSettingsInterest2 = accountUserSettingsInterests.interests;
        }
        if ((i11 & 4) != 0) {
            accountUserSettingsInterest3 = accountUserSettingsInterests.music;
        }
        if ((i11 & 8) != 0) {
            accountUserSettingsInterest4 = accountUserSettingsInterests.tv;
        }
        if ((i11 & 16) != 0) {
            accountUserSettingsInterest5 = accountUserSettingsInterests.movies;
        }
        if ((i11 & 32) != 0) {
            accountUserSettingsInterest6 = accountUserSettingsInterests.books;
        }
        if ((i11 & 64) != 0) {
            accountUserSettingsInterest7 = accountUserSettingsInterests.games;
        }
        if ((i11 & 128) != 0) {
            accountUserSettingsInterest8 = accountUserSettingsInterests.quotes;
        }
        if ((i11 & 256) != 0) {
            accountUserSettingsInterest9 = accountUserSettingsInterests.about;
        }
        AccountUserSettingsInterest accountUserSettingsInterest10 = accountUserSettingsInterest8;
        AccountUserSettingsInterest accountUserSettingsInterest11 = accountUserSettingsInterest9;
        AccountUserSettingsInterest accountUserSettingsInterest12 = accountUserSettingsInterest6;
        AccountUserSettingsInterest accountUserSettingsInterest13 = accountUserSettingsInterest7;
        AccountUserSettingsInterest accountUserSettingsInterest14 = accountUserSettingsInterest5;
        AccountUserSettingsInterest accountUserSettingsInterest15 = accountUserSettingsInterest3;
        return accountUserSettingsInterests.copy(accountUserSettingsInterest, accountUserSettingsInterest2, accountUserSettingsInterest15, accountUserSettingsInterest4, accountUserSettingsInterest14, accountUserSettingsInterest12, accountUserSettingsInterest13, accountUserSettingsInterest10, accountUserSettingsInterest11);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final AccountUserSettingsInterest getActivities() {
        return this.activities;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final AccountUserSettingsInterest getInterests() {
        return this.interests;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final AccountUserSettingsInterest getMusic() {
        return this.music;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final AccountUserSettingsInterest getTv() {
        return this.tv;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final AccountUserSettingsInterest getMovies() {
        return this.movies;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final AccountUserSettingsInterest getBooks() {
        return this.books;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final AccountUserSettingsInterest getGames() {
        return this.games;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final AccountUserSettingsInterest getQuotes() {
        return this.quotes;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final AccountUserSettingsInterest getAbout() {
        return this.about;
    }

    @NotNull
    public final AccountUserSettingsInterests copy(@Nullable AccountUserSettingsInterest activities, @Nullable AccountUserSettingsInterest interests, @Nullable AccountUserSettingsInterest music, @Nullable AccountUserSettingsInterest tv2, @Nullable AccountUserSettingsInterest movies, @Nullable AccountUserSettingsInterest books, @Nullable AccountUserSettingsInterest games, @Nullable AccountUserSettingsInterest quotes, @Nullable AccountUserSettingsInterest about) {
        return new AccountUserSettingsInterests(activities, interests, music, tv2, movies, books, games, quotes, about);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountUserSettingsInterests)) {
            return false;
        }
        AccountUserSettingsInterests accountUserSettingsInterests = (AccountUserSettingsInterests) other;
        return Intrinsics.areEqual(this.activities, accountUserSettingsInterests.activities) && Intrinsics.areEqual(this.interests, accountUserSettingsInterests.interests) && Intrinsics.areEqual(this.music, accountUserSettingsInterests.music) && Intrinsics.areEqual(this.tv, accountUserSettingsInterests.tv) && Intrinsics.areEqual(this.movies, accountUserSettingsInterests.movies) && Intrinsics.areEqual(this.books, accountUserSettingsInterests.books) && Intrinsics.areEqual(this.games, accountUserSettingsInterests.games) && Intrinsics.areEqual(this.quotes, accountUserSettingsInterests.quotes) && Intrinsics.areEqual(this.about, accountUserSettingsInterests.about);
    }

    @Nullable
    public final AccountUserSettingsInterest getAbout() {
        return this.about;
    }

    @Nullable
    public final AccountUserSettingsInterest getActivities() {
        return this.activities;
    }

    @Nullable
    public final AccountUserSettingsInterest getBooks() {
        return this.books;
    }

    @Nullable
    public final AccountUserSettingsInterest getGames() {
        return this.games;
    }

    @Nullable
    public final AccountUserSettingsInterest getInterests() {
        return this.interests;
    }

    @Nullable
    public final AccountUserSettingsInterest getMovies() {
        return this.movies;
    }

    @Nullable
    public final AccountUserSettingsInterest getMusic() {
        return this.music;
    }

    @Nullable
    public final AccountUserSettingsInterest getQuotes() {
        return this.quotes;
    }

    @Nullable
    public final AccountUserSettingsInterest getTv() {
        return this.tv;
    }

    public int hashCode() {
        AccountUserSettingsInterest accountUserSettingsInterest = this.activities;
        int iHashCode = (accountUserSettingsInterest == null ? 0 : accountUserSettingsInterest.hashCode()) * 31;
        AccountUserSettingsInterest accountUserSettingsInterest2 = this.interests;
        int iHashCode2 = (iHashCode + (accountUserSettingsInterest2 == null ? 0 : accountUserSettingsInterest2.hashCode())) * 31;
        AccountUserSettingsInterest accountUserSettingsInterest3 = this.music;
        int iHashCode3 = (iHashCode2 + (accountUserSettingsInterest3 == null ? 0 : accountUserSettingsInterest3.hashCode())) * 31;
        AccountUserSettingsInterest accountUserSettingsInterest4 = this.tv;
        int iHashCode4 = (iHashCode3 + (accountUserSettingsInterest4 == null ? 0 : accountUserSettingsInterest4.hashCode())) * 31;
        AccountUserSettingsInterest accountUserSettingsInterest5 = this.movies;
        int iHashCode5 = (iHashCode4 + (accountUserSettingsInterest5 == null ? 0 : accountUserSettingsInterest5.hashCode())) * 31;
        AccountUserSettingsInterest accountUserSettingsInterest6 = this.books;
        int iHashCode6 = (iHashCode5 + (accountUserSettingsInterest6 == null ? 0 : accountUserSettingsInterest6.hashCode())) * 31;
        AccountUserSettingsInterest accountUserSettingsInterest7 = this.games;
        int iHashCode7 = (iHashCode6 + (accountUserSettingsInterest7 == null ? 0 : accountUserSettingsInterest7.hashCode())) * 31;
        AccountUserSettingsInterest accountUserSettingsInterest8 = this.quotes;
        int iHashCode8 = (iHashCode7 + (accountUserSettingsInterest8 == null ? 0 : accountUserSettingsInterest8.hashCode())) * 31;
        AccountUserSettingsInterest accountUserSettingsInterest9 = this.about;
        return iHashCode8 + (accountUserSettingsInterest9 != null ? accountUserSettingsInterest9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AccountUserSettingsInterests(activities=" + this.activities + ", interests=" + this.interests + ", music=" + this.music + ", tv=" + this.tv + ", movies=" + this.movies + ", books=" + this.books + ", games=" + this.games + ", quotes=" + this.quotes + ", about=" + this.about + ")";
    }

    public AccountUserSettingsInterests(@Nullable AccountUserSettingsInterest accountUserSettingsInterest, @Nullable AccountUserSettingsInterest accountUserSettingsInterest2, @Nullable AccountUserSettingsInterest accountUserSettingsInterest3, @Nullable AccountUserSettingsInterest accountUserSettingsInterest4, @Nullable AccountUserSettingsInterest accountUserSettingsInterest5, @Nullable AccountUserSettingsInterest accountUserSettingsInterest6, @Nullable AccountUserSettingsInterest accountUserSettingsInterest7, @Nullable AccountUserSettingsInterest accountUserSettingsInterest8, @Nullable AccountUserSettingsInterest accountUserSettingsInterest9) {
        this.activities = accountUserSettingsInterest;
        this.interests = accountUserSettingsInterest2;
        this.music = accountUserSettingsInterest3;
        this.tv = accountUserSettingsInterest4;
        this.movies = accountUserSettingsInterest5;
        this.books = accountUserSettingsInterest6;
        this.games = accountUserSettingsInterest7;
        this.quotes = accountUserSettingsInterest8;
        this.about = accountUserSettingsInterest9;
    }

    public /* synthetic */ AccountUserSettingsInterests(AccountUserSettingsInterest accountUserSettingsInterest, AccountUserSettingsInterest accountUserSettingsInterest2, AccountUserSettingsInterest accountUserSettingsInterest3, AccountUserSettingsInterest accountUserSettingsInterest4, AccountUserSettingsInterest accountUserSettingsInterest5, AccountUserSettingsInterest accountUserSettingsInterest6, AccountUserSettingsInterest accountUserSettingsInterest7, AccountUserSettingsInterest accountUserSettingsInterest8, AccountUserSettingsInterest accountUserSettingsInterest9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : accountUserSettingsInterest, (i11 & 2) != 0 ? null : accountUserSettingsInterest2, (i11 & 4) != 0 ? null : accountUserSettingsInterest3, (i11 & 8) != 0 ? null : accountUserSettingsInterest4, (i11 & 16) != 0 ? null : accountUserSettingsInterest5, (i11 & 32) != 0 ? null : accountUserSettingsInterest6, (i11 & 64) != 0 ? null : accountUserSettingsInterest7, (i11 & 128) != 0 ? null : accountUserSettingsInterest8, (i11 & 256) != 0 ? null : accountUserSettingsInterest9);
    }
}
