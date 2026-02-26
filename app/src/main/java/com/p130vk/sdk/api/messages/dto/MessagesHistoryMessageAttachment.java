package com.p130vk.sdk.api.messages.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.audio.dto.AudioAudio;
import com.p130vk.sdk.api.base.dto.BaseLink;
import com.p130vk.sdk.api.docs.dto.DocsDoc;
import com.p130vk.sdk.api.market.dto.MarketMarketItem;
import com.p130vk.sdk.api.photos.dto.PhotosPhoto;
import com.p130vk.sdk.api.video.dto.VideoVideo;
import com.p130vk.sdk.api.wall.dto.WallWallpostFull;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u007f\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020<HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006="}, m57991d2 = {"Lcom/vk/sdk/api/messages/dto/MessagesHistoryMessageAttachment;", "", "type", "Lcom/vk/sdk/api/messages/dto/MessagesHistoryMessageAttachmentType;", "audio", "Lcom/vk/sdk/api/audio/dto/AudioAudio;", "audioMessage", "Lcom/vk/sdk/api/messages/dto/MessagesAudioMessage;", "doc", "Lcom/vk/sdk/api/docs/dto/DocsDoc;", "graffiti", "Lcom/vk/sdk/api/messages/dto/MessagesGraffiti;", "link", "Lcom/vk/sdk/api/base/dto/BaseLink;", "market", "Lcom/vk/sdk/api/market/dto/MarketMarketItem;", "photo", "Lcom/vk/sdk/api/photos/dto/PhotosPhoto;", "video", "Lcom/vk/sdk/api/video/dto/VideoVideo;", "wall", "Lcom/vk/sdk/api/wall/dto/WallWallpostFull;", "(Lcom/vk/sdk/api/messages/dto/MessagesHistoryMessageAttachmentType;Lcom/vk/sdk/api/audio/dto/AudioAudio;Lcom/vk/sdk/api/messages/dto/MessagesAudioMessage;Lcom/vk/sdk/api/docs/dto/DocsDoc;Lcom/vk/sdk/api/messages/dto/MessagesGraffiti;Lcom/vk/sdk/api/base/dto/BaseLink;Lcom/vk/sdk/api/market/dto/MarketMarketItem;Lcom/vk/sdk/api/photos/dto/PhotosPhoto;Lcom/vk/sdk/api/video/dto/VideoVideo;Lcom/vk/sdk/api/wall/dto/WallWallpostFull;)V", "getAudio", "()Lcom/vk/sdk/api/audio/dto/AudioAudio;", "getAudioMessage", "()Lcom/vk/sdk/api/messages/dto/MessagesAudioMessage;", "getDoc", "()Lcom/vk/sdk/api/docs/dto/DocsDoc;", "getGraffiti", "()Lcom/vk/sdk/api/messages/dto/MessagesGraffiti;", "getLink", "()Lcom/vk/sdk/api/base/dto/BaseLink;", "getMarket", "()Lcom/vk/sdk/api/market/dto/MarketMarketItem;", "getPhoto", "()Lcom/vk/sdk/api/photos/dto/PhotosPhoto;", "getType", "()Lcom/vk/sdk/api/messages/dto/MessagesHistoryMessageAttachmentType;", "getVideo", "()Lcom/vk/sdk/api/video/dto/VideoVideo;", "getWall", "()Lcom/vk/sdk/api/wall/dto/WallWallpostFull;", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MessagesHistoryMessageAttachment {

    @SerializedName("audio")
    @Nullable
    private final AudioAudio audio;

    @SerializedName("audio_message")
    @Nullable
    private final MessagesAudioMessage audioMessage;

    @SerializedName("doc")
    @Nullable
    private final DocsDoc doc;

    @SerializedName("graffiti")
    @Nullable
    private final MessagesGraffiti graffiti;

    @SerializedName("link")
    @Nullable
    private final BaseLink link;

    @SerializedName("market")
    @Nullable
    private final MarketMarketItem market;

    @SerializedName("photo")
    @Nullable
    private final PhotosPhoto photo;

    @SerializedName("type")
    @NotNull
    private final MessagesHistoryMessageAttachmentType type;

    @SerializedName("video")
    @Nullable
    private final VideoVideo video;

    @SerializedName("wall")
    @Nullable
    private final WallWallpostFull wall;

    public MessagesHistoryMessageAttachment(@NotNull MessagesHistoryMessageAttachmentType type, @Nullable AudioAudio audioAudio, @Nullable MessagesAudioMessage messagesAudioMessage, @Nullable DocsDoc docsDoc, @Nullable MessagesGraffiti messagesGraffiti, @Nullable BaseLink baseLink, @Nullable MarketMarketItem marketMarketItem, @Nullable PhotosPhoto photosPhoto, @Nullable VideoVideo videoVideo, @Nullable WallWallpostFull wallWallpostFull) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.audio = audioAudio;
        this.audioMessage = messagesAudioMessage;
        this.doc = docsDoc;
        this.graffiti = messagesGraffiti;
        this.link = baseLink;
        this.market = marketMarketItem;
        this.photo = photosPhoto;
        this.video = videoVideo;
        this.wall = wallWallpostFull;
    }

    public static /* synthetic */ MessagesHistoryMessageAttachment copy$default(MessagesHistoryMessageAttachment messagesHistoryMessageAttachment, MessagesHistoryMessageAttachmentType messagesHistoryMessageAttachmentType, AudioAudio audioAudio, MessagesAudioMessage messagesAudioMessage, DocsDoc docsDoc, MessagesGraffiti messagesGraffiti, BaseLink baseLink, MarketMarketItem marketMarketItem, PhotosPhoto photosPhoto, VideoVideo videoVideo, WallWallpostFull wallWallpostFull, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            messagesHistoryMessageAttachmentType = messagesHistoryMessageAttachment.type;
        }
        if ((i11 & 2) != 0) {
            audioAudio = messagesHistoryMessageAttachment.audio;
        }
        if ((i11 & 4) != 0) {
            messagesAudioMessage = messagesHistoryMessageAttachment.audioMessage;
        }
        if ((i11 & 8) != 0) {
            docsDoc = messagesHistoryMessageAttachment.doc;
        }
        if ((i11 & 16) != 0) {
            messagesGraffiti = messagesHistoryMessageAttachment.graffiti;
        }
        if ((i11 & 32) != 0) {
            baseLink = messagesHistoryMessageAttachment.link;
        }
        if ((i11 & 64) != 0) {
            marketMarketItem = messagesHistoryMessageAttachment.market;
        }
        if ((i11 & 128) != 0) {
            photosPhoto = messagesHistoryMessageAttachment.photo;
        }
        if ((i11 & 256) != 0) {
            videoVideo = messagesHistoryMessageAttachment.video;
        }
        if ((i11 & 512) != 0) {
            wallWallpostFull = messagesHistoryMessageAttachment.wall;
        }
        VideoVideo videoVideo2 = videoVideo;
        WallWallpostFull wallWallpostFull2 = wallWallpostFull;
        MarketMarketItem marketMarketItem2 = marketMarketItem;
        PhotosPhoto photosPhoto2 = photosPhoto;
        MessagesGraffiti messagesGraffiti2 = messagesGraffiti;
        BaseLink baseLink2 = baseLink;
        return messagesHistoryMessageAttachment.copy(messagesHistoryMessageAttachmentType, audioAudio, messagesAudioMessage, docsDoc, messagesGraffiti2, baseLink2, marketMarketItem2, photosPhoto2, videoVideo2, wallWallpostFull2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final MessagesHistoryMessageAttachmentType getType() {
        return this.type;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final WallWallpostFull getWall() {
        return this.wall;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final AudioAudio getAudio() {
        return this.audio;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final MessagesAudioMessage getAudioMessage() {
        return this.audioMessage;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final DocsDoc getDoc() {
        return this.doc;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final MessagesGraffiti getGraffiti() {
        return this.graffiti;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final BaseLink getLink() {
        return this.link;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final MarketMarketItem getMarket() {
        return this.market;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final PhotosPhoto getPhoto() {
        return this.photo;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final VideoVideo getVideo() {
        return this.video;
    }

    @NotNull
    public final MessagesHistoryMessageAttachment copy(@NotNull MessagesHistoryMessageAttachmentType type, @Nullable AudioAudio audio, @Nullable MessagesAudioMessage audioMessage, @Nullable DocsDoc doc, @Nullable MessagesGraffiti graffiti, @Nullable BaseLink link, @Nullable MarketMarketItem market, @Nullable PhotosPhoto photo, @Nullable VideoVideo video, @Nullable WallWallpostFull wall) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new MessagesHistoryMessageAttachment(type, audio, audioMessage, doc, graffiti, link, market, photo, video, wall);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagesHistoryMessageAttachment)) {
            return false;
        }
        MessagesHistoryMessageAttachment messagesHistoryMessageAttachment = (MessagesHistoryMessageAttachment) other;
        return this.type == messagesHistoryMessageAttachment.type && Intrinsics.areEqual(this.audio, messagesHistoryMessageAttachment.audio) && Intrinsics.areEqual(this.audioMessage, messagesHistoryMessageAttachment.audioMessage) && Intrinsics.areEqual(this.doc, messagesHistoryMessageAttachment.doc) && Intrinsics.areEqual(this.graffiti, messagesHistoryMessageAttachment.graffiti) && Intrinsics.areEqual(this.link, messagesHistoryMessageAttachment.link) && Intrinsics.areEqual(this.market, messagesHistoryMessageAttachment.market) && Intrinsics.areEqual(this.photo, messagesHistoryMessageAttachment.photo) && Intrinsics.areEqual(this.video, messagesHistoryMessageAttachment.video) && Intrinsics.areEqual(this.wall, messagesHistoryMessageAttachment.wall);
    }

    @Nullable
    public final AudioAudio getAudio() {
        return this.audio;
    }

    @Nullable
    public final MessagesAudioMessage getAudioMessage() {
        return this.audioMessage;
    }

    @Nullable
    public final DocsDoc getDoc() {
        return this.doc;
    }

    @Nullable
    public final MessagesGraffiti getGraffiti() {
        return this.graffiti;
    }

    @Nullable
    public final BaseLink getLink() {
        return this.link;
    }

    @Nullable
    public final MarketMarketItem getMarket() {
        return this.market;
    }

    @Nullable
    public final PhotosPhoto getPhoto() {
        return this.photo;
    }

    @NotNull
    public final MessagesHistoryMessageAttachmentType getType() {
        return this.type;
    }

    @Nullable
    public final VideoVideo getVideo() {
        return this.video;
    }

    @Nullable
    public final WallWallpostFull getWall() {
        return this.wall;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        AudioAudio audioAudio = this.audio;
        int iHashCode2 = (iHashCode + (audioAudio == null ? 0 : audioAudio.hashCode())) * 31;
        MessagesAudioMessage messagesAudioMessage = this.audioMessage;
        int iHashCode3 = (iHashCode2 + (messagesAudioMessage == null ? 0 : messagesAudioMessage.hashCode())) * 31;
        DocsDoc docsDoc = this.doc;
        int iHashCode4 = (iHashCode3 + (docsDoc == null ? 0 : docsDoc.hashCode())) * 31;
        MessagesGraffiti messagesGraffiti = this.graffiti;
        int iHashCode5 = (iHashCode4 + (messagesGraffiti == null ? 0 : messagesGraffiti.hashCode())) * 31;
        BaseLink baseLink = this.link;
        int iHashCode6 = (iHashCode5 + (baseLink == null ? 0 : baseLink.hashCode())) * 31;
        MarketMarketItem marketMarketItem = this.market;
        int iHashCode7 = (iHashCode6 + (marketMarketItem == null ? 0 : marketMarketItem.hashCode())) * 31;
        PhotosPhoto photosPhoto = this.photo;
        int iHashCode8 = (iHashCode7 + (photosPhoto == null ? 0 : photosPhoto.hashCode())) * 31;
        VideoVideo videoVideo = this.video;
        int iHashCode9 = (iHashCode8 + (videoVideo == null ? 0 : videoVideo.hashCode())) * 31;
        WallWallpostFull wallWallpostFull = this.wall;
        return iHashCode9 + (wallWallpostFull != null ? wallWallpostFull.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessagesHistoryMessageAttachment(type=" + this.type + ", audio=" + this.audio + ", audioMessage=" + this.audioMessage + ", doc=" + this.doc + ", graffiti=" + this.graffiti + ", link=" + this.link + ", market=" + this.market + ", photo=" + this.photo + ", video=" + this.video + ", wall=" + this.wall + ")";
    }

    public /* synthetic */ MessagesHistoryMessageAttachment(MessagesHistoryMessageAttachmentType messagesHistoryMessageAttachmentType, AudioAudio audioAudio, MessagesAudioMessage messagesAudioMessage, DocsDoc docsDoc, MessagesGraffiti messagesGraffiti, BaseLink baseLink, MarketMarketItem marketMarketItem, PhotosPhoto photosPhoto, VideoVideo videoVideo, WallWallpostFull wallWallpostFull, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(messagesHistoryMessageAttachmentType, (i11 & 2) != 0 ? null : audioAudio, (i11 & 4) != 0 ? null : messagesAudioMessage, (i11 & 8) != 0 ? null : docsDoc, (i11 & 16) != 0 ? null : messagesGraffiti, (i11 & 32) != 0 ? null : baseLink, (i11 & 64) != 0 ? null : marketMarketItem, (i11 & 128) != 0 ? null : photosPhoto, (i11 & 256) != 0 ? null : videoVideo, (i11 & 512) != 0 ? null : wallWallpostFull);
    }
}
