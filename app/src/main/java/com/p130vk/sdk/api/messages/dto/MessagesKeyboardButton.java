package com.p130vk.sdk.api.messages.dto;

import com.google.gson.annotations.SerializedName;
import com.taobao.accs.AccsClientConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m57991d2 = {"Lcom/vk/sdk/api/messages/dto/MessagesKeyboardButton;", "", "action", "Lcom/vk/sdk/api/messages/dto/MessagesKeyboardButtonPropertyAction;", "color", "Lcom/vk/sdk/api/messages/dto/MessagesKeyboardButton$Color;", "(Lcom/vk/sdk/api/messages/dto/MessagesKeyboardButtonPropertyAction;Lcom/vk/sdk/api/messages/dto/MessagesKeyboardButton$Color;)V", "getAction", "()Lcom/vk/sdk/api/messages/dto/MessagesKeyboardButtonPropertyAction;", "getColor", "()Lcom/vk/sdk/api/messages/dto/MessagesKeyboardButton$Color;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Color", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MessagesKeyboardButton {

    @SerializedName("action")
    @NotNull
    private final MessagesKeyboardButtonPropertyAction action;

    @SerializedName("color")
    @Nullable
    private final Color color;

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m57991d2 = {"Lcom/vk/sdk/api/messages/dto/MessagesKeyboardButton$Color;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DEFAULT", "POSITIVE", "NEGATIVE", "PRIMARY", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public enum Color {
        DEFAULT(AccsClientConfig.DEFAULT_CONFIGTAG),
        POSITIVE("positive"),
        NEGATIVE("negative"),
        PRIMARY("primary");


        @NotNull
        private final String value;

        Color(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public MessagesKeyboardButton(@NotNull MessagesKeyboardButtonPropertyAction action, @Nullable Color color) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
        this.color = color;
    }

    public static /* synthetic */ MessagesKeyboardButton copy$default(MessagesKeyboardButton messagesKeyboardButton, MessagesKeyboardButtonPropertyAction messagesKeyboardButtonPropertyAction, Color color, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            messagesKeyboardButtonPropertyAction = messagesKeyboardButton.action;
        }
        if ((i11 & 2) != 0) {
            color = messagesKeyboardButton.color;
        }
        return messagesKeyboardButton.copy(messagesKeyboardButtonPropertyAction, color);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final MessagesKeyboardButtonPropertyAction getAction() {
        return this.action;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Color getColor() {
        return this.color;
    }

    @NotNull
    public final MessagesKeyboardButton copy(@NotNull MessagesKeyboardButtonPropertyAction action, @Nullable Color color) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new MessagesKeyboardButton(action, color);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagesKeyboardButton)) {
            return false;
        }
        MessagesKeyboardButton messagesKeyboardButton = (MessagesKeyboardButton) other;
        return Intrinsics.areEqual(this.action, messagesKeyboardButton.action) && this.color == messagesKeyboardButton.color;
    }

    @NotNull
    public final MessagesKeyboardButtonPropertyAction getAction() {
        return this.action;
    }

    @Nullable
    public final Color getColor() {
        return this.color;
    }

    public int hashCode() {
        int iHashCode = this.action.hashCode() * 31;
        Color color = this.color;
        return iHashCode + (color == null ? 0 : color.hashCode());
    }

    @NotNull
    public String toString() {
        return "MessagesKeyboardButton(action=" + this.action + ", color=" + this.color + ")";
    }

    public /* synthetic */ MessagesKeyboardButton(MessagesKeyboardButtonPropertyAction messagesKeyboardButtonPropertyAction, Color color, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(messagesKeyboardButtonPropertyAction, (i11 & 2) != 0 ? null : color);
    }
}
