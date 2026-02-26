package com.p130vk.sdk.api.audio.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0010J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0088\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0005HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u001a\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0017\u0010\u0014R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001a\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0012R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0012¨\u00063"}, m57991d2 = {"Lcom/vk/sdk/api/audio/dto/AudioAudio;", "", "artist", "", "id", "", "ownerId", "Lcom/vk/dto/common/id/UserId;", ShareConstants.SHARE_TITLE, "duration", "accessKey", "url", "date", "albumId", "genreId", "performer", "(Ljava/lang/String;ILcom/vk/dto/common/id/UserId;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getAccessKey", "()Ljava/lang/String;", "getAlbumId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getArtist", "getDate", "getDuration", "()I", "getGenreId", "getId", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getPerformer", "getTitle", "getUrl", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;ILcom/vk/dto/common/id/UserId;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/vk/sdk/api/audio/dto/AudioAudio;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AudioAudio {

    @SerializedName("access_key")
    @Nullable
    private final String accessKey;

    @SerializedName("album_id")
    @Nullable
    private final Integer albumId;

    @SerializedName("artist")
    @NotNull
    private final String artist;

    @SerializedName("date")
    @Nullable
    private final Integer date;

    @SerializedName("duration")
    private final int duration;

    @SerializedName("genre_id")
    @Nullable
    private final Integer genreId;

    @SerializedName("id")
    private final int id;

    @SerializedName(ABDataObject.COLUMN_OWNER_ID)
    @NotNull
    private final UserId ownerId;

    @SerializedName("performer")
    @Nullable
    private final String performer;

    @SerializedName(ShareConstants.SHARE_TITLE)
    @NotNull
    private final String title;

    @SerializedName("url")
    @Nullable
    private final String url;

    public AudioAudio(@NotNull String artist, int i11, @NotNull UserId ownerId, @NotNull String title, int i12, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(title, "title");
        this.artist = artist;
        this.id = i11;
        this.ownerId = ownerId;
        this.title = title;
        this.duration = i12;
        this.accessKey = str;
        this.url = str2;
        this.date = num;
        this.albumId = num2;
        this.genreId = num3;
        this.performer = str3;
    }

    public static /* synthetic */ AudioAudio copy$default(AudioAudio audioAudio, String str, int i11, UserId userId, String str2, int i12, String str3, String str4, Integer num, Integer num2, Integer num3, String str5, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = audioAudio.artist;
        }
        if ((i13 & 2) != 0) {
            i11 = audioAudio.id;
        }
        if ((i13 & 4) != 0) {
            userId = audioAudio.ownerId;
        }
        if ((i13 & 8) != 0) {
            str2 = audioAudio.title;
        }
        if ((i13 & 16) != 0) {
            i12 = audioAudio.duration;
        }
        if ((i13 & 32) != 0) {
            str3 = audioAudio.accessKey;
        }
        if ((i13 & 64) != 0) {
            str4 = audioAudio.url;
        }
        if ((i13 & 128) != 0) {
            num = audioAudio.date;
        }
        if ((i13 & 256) != 0) {
            num2 = audioAudio.albumId;
        }
        if ((i13 & 512) != 0) {
            num3 = audioAudio.genreId;
        }
        if ((i13 & 1024) != 0) {
            str5 = audioAudio.performer;
        }
        Integer num4 = num3;
        String str6 = str5;
        Integer num5 = num;
        Integer num6 = num2;
        String str7 = str3;
        String str8 = str4;
        int i14 = i12;
        UserId userId2 = userId;
        return audioAudio.copy(str, i11, userId2, str2, i14, str7, str8, num5, num6, num4, str6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getArtist() {
        return this.artist;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Integer getGenreId() {
        return this.genreId;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getPerformer() {
        return this.performer;
    }

    /* renamed from: component2, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component5, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getAccessKey() {
        return this.accessKey;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Integer getDate() {
        return this.date;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Integer getAlbumId() {
        return this.albumId;
    }

    @NotNull
    public final AudioAudio copy(@NotNull String artist, int id2, @NotNull UserId ownerId, @NotNull String title, int duration, @Nullable String accessKey, @Nullable String url, @Nullable Integer date, @Nullable Integer albumId, @Nullable Integer genreId, @Nullable String performer) {
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(title, "title");
        return new AudioAudio(artist, id2, ownerId, title, duration, accessKey, url, date, albumId, genreId, performer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudioAudio)) {
            return false;
        }
        AudioAudio audioAudio = (AudioAudio) other;
        return Intrinsics.areEqual(this.artist, audioAudio.artist) && this.id == audioAudio.id && Intrinsics.areEqual(this.ownerId, audioAudio.ownerId) && Intrinsics.areEqual(this.title, audioAudio.title) && this.duration == audioAudio.duration && Intrinsics.areEqual(this.accessKey, audioAudio.accessKey) && Intrinsics.areEqual(this.url, audioAudio.url) && Intrinsics.areEqual(this.date, audioAudio.date) && Intrinsics.areEqual(this.albumId, audioAudio.albumId) && Intrinsics.areEqual(this.genreId, audioAudio.genreId) && Intrinsics.areEqual(this.performer, audioAudio.performer);
    }

    @Nullable
    public final String getAccessKey() {
        return this.accessKey;
    }

    @Nullable
    public final Integer getAlbumId() {
        return this.albumId;
    }

    @NotNull
    public final String getArtist() {
        return this.artist;
    }

    @Nullable
    public final Integer getDate() {
        return this.date;
    }

    public final int getDuration() {
        return this.duration;
    }

    @Nullable
    public final Integer getGenreId() {
        return this.genreId;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @Nullable
    public final String getPerformer() {
        return this.performer;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.artist.hashCode() * 31) + this.id) * 31) + this.ownerId.hashCode()) * 31) + this.title.hashCode()) * 31) + this.duration) * 31;
        String str = this.accessKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.url;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.date;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.albumId;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.genreId;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.performer;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AudioAudio(artist=" + this.artist + ", id=" + this.id + ", ownerId=" + this.ownerId + ", title=" + this.title + ", duration=" + this.duration + ", accessKey=" + this.accessKey + ", url=" + this.url + ", date=" + this.date + ", albumId=" + this.albumId + ", genreId=" + this.genreId + ", performer=" + this.performer + ")";
    }

    public /* synthetic */ AudioAudio(String str, int i11, UserId userId, String str2, int i12, String str3, String str4, Integer num, Integer num2, Integer num3, String str5, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i11, userId, str2, i12, (i13 & 32) != 0 ? null : str3, (i13 & 64) != 0 ? null : str4, (i13 & 128) != 0 ? null : num, (i13 & 256) != 0 ? null : num2, (i13 & 512) != 0 ? null : num3, (i13 & 1024) != 0 ? null : str5);
    }
}
