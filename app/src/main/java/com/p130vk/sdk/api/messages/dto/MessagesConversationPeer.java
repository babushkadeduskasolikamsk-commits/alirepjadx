package com.p130vk.sdk.api.messages.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m57991d2 = {"Lcom/vk/sdk/api/messages/dto/MessagesConversationPeer;", "", "id", "", "type", "Lcom/vk/sdk/api/messages/dto/MessagesConversationPeerType;", "localId", "(ILcom/vk/sdk/api/messages/dto/MessagesConversationPeerType;Ljava/lang/Integer;)V", "getId", "()I", "getLocalId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getType", "()Lcom/vk/sdk/api/messages/dto/MessagesConversationPeerType;", "component1", "component2", "component3", "copy", "(ILcom/vk/sdk/api/messages/dto/MessagesConversationPeerType;Ljava/lang/Integer;)Lcom/vk/sdk/api/messages/dto/MessagesConversationPeer;", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MessagesConversationPeer {

    @SerializedName("id")
    private final int id;

    @SerializedName("local_id")
    @Nullable
    private final Integer localId;

    @SerializedName("type")
    @NotNull
    private final MessagesConversationPeerType type;

    public MessagesConversationPeer(int i11, @NotNull MessagesConversationPeerType type, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = i11;
        this.type = type;
        this.localId = num;
    }

    public static /* synthetic */ MessagesConversationPeer copy$default(MessagesConversationPeer messagesConversationPeer, int i11, MessagesConversationPeerType messagesConversationPeerType, Integer num, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = messagesConversationPeer.id;
        }
        if ((i12 & 2) != 0) {
            messagesConversationPeerType = messagesConversationPeer.type;
        }
        if ((i12 & 4) != 0) {
            num = messagesConversationPeer.localId;
        }
        return messagesConversationPeer.copy(i11, messagesConversationPeerType, num);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final MessagesConversationPeerType getType() {
        return this.type;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getLocalId() {
        return this.localId;
    }

    @NotNull
    public final MessagesConversationPeer copy(int id2, @NotNull MessagesConversationPeerType type, @Nullable Integer localId) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new MessagesConversationPeer(id2, type, localId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagesConversationPeer)) {
            return false;
        }
        MessagesConversationPeer messagesConversationPeer = (MessagesConversationPeer) other;
        return this.id == messagesConversationPeer.id && this.type == messagesConversationPeer.type && Intrinsics.areEqual(this.localId, messagesConversationPeer.localId);
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final Integer getLocalId() {
        return this.localId;
    }

    @NotNull
    public final MessagesConversationPeerType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.id * 31) + this.type.hashCode()) * 31;
        Integer num = this.localId;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "MessagesConversationPeer(id=" + this.id + ", type=" + this.type + ", localId=" + this.localId + ")";
    }

    public /* synthetic */ MessagesConversationPeer(int i11, MessagesConversationPeerType messagesConversationPeerType, Integer num, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, messagesConversationPeerType, (i12 & 4) != 0 ? null : num);
    }
}
