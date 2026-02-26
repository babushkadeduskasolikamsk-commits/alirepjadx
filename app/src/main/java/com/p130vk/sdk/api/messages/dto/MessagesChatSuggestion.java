package com.p130vk.sdk.api.messages.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.base.dto.BaseLinkChat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m57991d2 = {"Lcom/vk/sdk/api/messages/dto/MessagesChatSuggestion;", "", "chat", "Lcom/vk/sdk/api/base/dto/BaseLinkChat;", "trackCode", "", "(Lcom/vk/sdk/api/base/dto/BaseLinkChat;Ljava/lang/String;)V", "getChat", "()Lcom/vk/sdk/api/base/dto/BaseLinkChat;", "getTrackCode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MessagesChatSuggestion {

    @SerializedName("chat")
    @NotNull
    private final BaseLinkChat chat;

    @SerializedName("track_code")
    @Nullable
    private final String trackCode;

    public MessagesChatSuggestion(@NotNull BaseLinkChat chat, @Nullable String str) {
        Intrinsics.checkNotNullParameter(chat, "chat");
        this.chat = chat;
        this.trackCode = str;
    }

    public static /* synthetic */ MessagesChatSuggestion copy$default(MessagesChatSuggestion messagesChatSuggestion, BaseLinkChat baseLinkChat, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            baseLinkChat = messagesChatSuggestion.chat;
        }
        if ((i11 & 2) != 0) {
            str = messagesChatSuggestion.trackCode;
        }
        return messagesChatSuggestion.copy(baseLinkChat, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final BaseLinkChat getChat() {
        return this.chat;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getTrackCode() {
        return this.trackCode;
    }

    @NotNull
    public final MessagesChatSuggestion copy(@NotNull BaseLinkChat chat, @Nullable String trackCode) {
        Intrinsics.checkNotNullParameter(chat, "chat");
        return new MessagesChatSuggestion(chat, trackCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagesChatSuggestion)) {
            return false;
        }
        MessagesChatSuggestion messagesChatSuggestion = (MessagesChatSuggestion) other;
        return Intrinsics.areEqual(this.chat, messagesChatSuggestion.chat) && Intrinsics.areEqual(this.trackCode, messagesChatSuggestion.trackCode);
    }

    @NotNull
    public final BaseLinkChat getChat() {
        return this.chat;
    }

    @Nullable
    public final String getTrackCode() {
        return this.trackCode;
    }

    public int hashCode() {
        int iHashCode = this.chat.hashCode() * 31;
        String str = this.trackCode;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "MessagesChatSuggestion(chat=" + this.chat + ", trackCode=" + this.trackCode + ")";
    }

    public /* synthetic */ MessagesChatSuggestion(BaseLinkChat baseLinkChat, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(baseLinkChat, (i11 & 2) != 0 ? null : str);
    }
}
