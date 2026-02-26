package com.p130vk.sdk.api.messages.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010JF\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, m57991d2 = {"Lcom/vk/sdk/api/messages/dto/MessagesKeyboard;", "", "oneTime", "", "buttons", "", "Lcom/vk/sdk/api/messages/dto/MessagesKeyboardButton;", "authorId", "Lcom/vk/dto/common/id/UserId;", "inline", "(ZLjava/util/List;Lcom/vk/dto/common/id/UserId;Ljava/lang/Boolean;)V", "getAuthorId", "()Lcom/vk/dto/common/id/UserId;", "getButtons", "()Ljava/util/List;", "getInline", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getOneTime", "()Z", "component1", "component2", "component3", "component4", "copy", "(ZLjava/util/List;Lcom/vk/dto/common/id/UserId;Ljava/lang/Boolean;)Lcom/vk/sdk/api/messages/dto/MessagesKeyboard;", "equals", "other", "hashCode", "", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MessagesKeyboard {

    @SerializedName("author_id")
    @Nullable
    private final UserId authorId;

    @SerializedName("buttons")
    @NotNull
    private final List<List<MessagesKeyboardButton>> buttons;

    @SerializedName("inline")
    @Nullable
    private final Boolean inline;

    @SerializedName("one_time")
    private final boolean oneTime;

    /* JADX WARN: Multi-variable type inference failed */
    public MessagesKeyboard(boolean z11, @NotNull List<? extends List<MessagesKeyboardButton>> buttons, @Nullable UserId userId, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        this.oneTime = z11;
        this.buttons = buttons;
        this.authorId = userId;
        this.inline = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MessagesKeyboard copy$default(MessagesKeyboard messagesKeyboard, boolean z11, List list, UserId userId, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = messagesKeyboard.oneTime;
        }
        if ((i11 & 2) != 0) {
            list = messagesKeyboard.buttons;
        }
        if ((i11 & 4) != 0) {
            userId = messagesKeyboard.authorId;
        }
        if ((i11 & 8) != 0) {
            bool = messagesKeyboard.inline;
        }
        return messagesKeyboard.copy(z11, list, userId, bool);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getOneTime() {
        return this.oneTime;
    }

    @NotNull
    public final List<List<MessagesKeyboardButton>> component2() {
        return this.buttons;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final UserId getAuthorId() {
        return this.authorId;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Boolean getInline() {
        return this.inline;
    }

    @NotNull
    public final MessagesKeyboard copy(boolean oneTime, @NotNull List<? extends List<MessagesKeyboardButton>> buttons, @Nullable UserId authorId, @Nullable Boolean inline) {
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        return new MessagesKeyboard(oneTime, buttons, authorId, inline);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagesKeyboard)) {
            return false;
        }
        MessagesKeyboard messagesKeyboard = (MessagesKeyboard) other;
        return this.oneTime == messagesKeyboard.oneTime && Intrinsics.areEqual(this.buttons, messagesKeyboard.buttons) && Intrinsics.areEqual(this.authorId, messagesKeyboard.authorId) && Intrinsics.areEqual(this.inline, messagesKeyboard.inline);
    }

    @Nullable
    public final UserId getAuthorId() {
        return this.authorId;
    }

    @NotNull
    public final List<List<MessagesKeyboardButton>> getButtons() {
        return this.buttons;
    }

    @Nullable
    public final Boolean getInline() {
        return this.inline;
    }

    public final boolean getOneTime() {
        return this.oneTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int hashCode() {
        boolean z11 = this.oneTime;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int iHashCode = ((r02 * 31) + this.buttons.hashCode()) * 31;
        UserId userId = this.authorId;
        int iHashCode2 = (iHashCode + (userId == null ? 0 : userId.hashCode())) * 31;
        Boolean bool = this.inline;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessagesKeyboard(oneTime=" + this.oneTime + ", buttons=" + this.buttons + ", authorId=" + this.authorId + ", inline=" + this.inline + ")";
    }

    public /* synthetic */ MessagesKeyboard(boolean z11, List list, UserId userId, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, list, (i11 & 4) != 0 ? null : userId, (i11 & 8) != 0 ? null : bool);
    }
}
