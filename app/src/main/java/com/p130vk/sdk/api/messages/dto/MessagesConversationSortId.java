package com.p130vk.sdk.api.messages.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m57991d2 = {"Lcom/vk/sdk/api/messages/dto/MessagesConversationSortId;", "", "majorId", "", "minorId", "(II)V", "getMajorId", "()I", "getMinorId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MessagesConversationSortId {

    @SerializedName("major_id")
    private final int majorId;

    @SerializedName("minor_id")
    private final int minorId;

    public MessagesConversationSortId(int i11, int i12) {
        this.majorId = i11;
        this.minorId = i12;
    }

    public static /* synthetic */ MessagesConversationSortId copy$default(MessagesConversationSortId messagesConversationSortId, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = messagesConversationSortId.majorId;
        }
        if ((i13 & 2) != 0) {
            i12 = messagesConversationSortId.minorId;
        }
        return messagesConversationSortId.copy(i11, i12);
    }

    /* renamed from: component1, reason: from getter */
    public final int getMajorId() {
        return this.majorId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getMinorId() {
        return this.minorId;
    }

    @NotNull
    public final MessagesConversationSortId copy(int majorId, int minorId) {
        return new MessagesConversationSortId(majorId, minorId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagesConversationSortId)) {
            return false;
        }
        MessagesConversationSortId messagesConversationSortId = (MessagesConversationSortId) other;
        return this.majorId == messagesConversationSortId.majorId && this.minorId == messagesConversationSortId.minorId;
    }

    public final int getMajorId() {
        return this.majorId;
    }

    public final int getMinorId() {
        return this.minorId;
    }

    public int hashCode() {
        return (this.majorId * 31) + this.minorId;
    }

    @NotNull
    public String toString() {
        return "MessagesConversationSortId(majorId=" + this.majorId + ", minorId=" + this.minorId + ")";
    }
}
