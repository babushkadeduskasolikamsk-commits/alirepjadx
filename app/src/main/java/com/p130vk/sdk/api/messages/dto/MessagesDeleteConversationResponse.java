package com.p130vk.sdk.api.messages.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\u0003HÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m57991d2 = {"Lcom/vk/sdk/api/messages/dto/MessagesDeleteConversationResponse;", "", "lastDeletedId", "", "(I)V", "getLastDeletedId", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MessagesDeleteConversationResponse {

    @SerializedName("last_deleted_id")
    private final int lastDeletedId;

    public MessagesDeleteConversationResponse(int i11) {
        this.lastDeletedId = i11;
    }

    public static /* synthetic */ MessagesDeleteConversationResponse copy$default(MessagesDeleteConversationResponse messagesDeleteConversationResponse, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = messagesDeleteConversationResponse.lastDeletedId;
        }
        return messagesDeleteConversationResponse.copy(i11);
    }

    /* renamed from: component1, reason: from getter */
    public final int getLastDeletedId() {
        return this.lastDeletedId;
    }

    @NotNull
    public final MessagesDeleteConversationResponse copy(int lastDeletedId) {
        return new MessagesDeleteConversationResponse(lastDeletedId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MessagesDeleteConversationResponse) && this.lastDeletedId == ((MessagesDeleteConversationResponse) other).lastDeletedId;
    }

    public final int getLastDeletedId() {
        return this.lastDeletedId;
    }

    public int hashCode() {
        return this.lastDeletedId;
    }

    @NotNull
    public String toString() {
        return "MessagesDeleteConversationResponse(lastDeletedId=" + this.lastDeletedId + ")";
    }
}
