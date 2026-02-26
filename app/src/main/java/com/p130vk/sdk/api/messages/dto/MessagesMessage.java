package com.p130vk.sdk.api.messages.dto;

import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import com.p130vk.sdk.api.base.dto.BaseGeo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bR\b\u0086\b\u0018\u00002\u00020\u0001B½\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u0010(J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\u0010\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00100J\u000b\u0010P\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0010HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u0010\u0010S\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010<J\u0010\u0010T\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010<J\u0010\u0010U\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010<J\u000b\u0010V\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u0010\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00100J\u000b\u0010X\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010Y\u001a\u00020\u0005HÆ\u0003J\u0010\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00100J\u000b\u0010[\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u0010\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010_\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010<J\u0010\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010a\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010<J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\bHÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\t\u0010e\u001a\u00020\u000bHÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010h\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003JÒ\u0002\u0010i\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00102\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0019HÆ\u0001¢\u0006\u0002\u0010jJ\u0013\u0010k\u001a\u00020\u00192\b\u0010l\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010m\u001a\u00020\u0003HÖ\u0001J\t\u0010n\u001a\u00020\u000bHÖ\u0001R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00101\u001a\u0004\b/\u00100R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010,R\u001e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010.R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u00103R\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010=\u001a\u0004\b;\u0010<R\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010=\u001a\u0004\b\u001b\u0010<R\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010=\u001a\u0004\b\u001a\u0010<R\u001a\u0010'\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010=\u001a\u0004\b'\u0010<R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00101\u001a\u0004\b@\u00100R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u00105R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u00103R\u001a\u0010&\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00101\u001a\u0004\bE\u00100R\u001a\u0010 \u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00101\u001a\u0004\bF\u00100R\u0018\u0010!\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010CR\u0018\u0010\"\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010CR\u0018\u0010#\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010CR\u001a\u0010$\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00101\u001a\u0004\bL\u00100R\u001a\u0010%\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010=\u001a\u0004\bM\u0010<¨\u0006o"}, m57991d2 = {"Lcom/vk/sdk/api/messages/dto/MessagesMessage;", "", "date", "", "fromId", "Lcom/vk/dto/common/id/UserId;", "id", "out", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "peerId", "text", "", "action", "Lcom/vk/sdk/api/messages/dto/MessagesMessageAction;", "adminAuthorId", "attachments", "", "Lcom/vk/sdk/api/messages/dto/MessagesMessageAttachment;", "conversationMessageId", "deleted", "fwdMessages", "Lcom/vk/sdk/api/messages/dto/MessagesForeignMessage;", "geo", "Lcom/vk/sdk/api/base/dto/BaseGeo;", "important", "", "isHidden", "isCropped", "keyboard", "Lcom/vk/sdk/api/messages/dto/MessagesKeyboard;", "membersCount", "payload", "randomId", "ref", "refSource", "replyMessage", "updateTime", "wasListened", "pinnedAt", "isSilent", "(ILcom/vk/dto/common/id/UserId;ILcom/vk/sdk/api/base/dto/BaseBoolInt;ILjava/lang/String;Lcom/vk/sdk/api/messages/dto/MessagesMessageAction;Lcom/vk/dto/common/id/UserId;Ljava/util/List;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/util/List;Lcom/vk/sdk/api/base/dto/BaseGeo;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/vk/sdk/api/messages/dto/MessagesKeyboard;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/messages/dto/MessagesForeignMessage;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getAction", "()Lcom/vk/sdk/api/messages/dto/MessagesMessageAction;", "getAdminAuthorId", "()Lcom/vk/dto/common/id/UserId;", "getAttachments", "()Ljava/util/List;", "getConversationMessageId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDate", "()I", "getDeleted", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getFromId", "getFwdMessages", "getGeo", "()Lcom/vk/sdk/api/base/dto/BaseGeo;", "getId", "getImportant", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getKeyboard", "()Lcom/vk/sdk/api/messages/dto/MessagesKeyboard;", "getMembersCount", "getOut", "getPayload", "()Ljava/lang/String;", "getPeerId", "getPinnedAt", "getRandomId", "getRef", "getRefSource", "getReplyMessage", "()Lcom/vk/sdk/api/messages/dto/MessagesForeignMessage;", "getText", "getUpdateTime", "getWasListened", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILcom/vk/dto/common/id/UserId;ILcom/vk/sdk/api/base/dto/BaseBoolInt;ILjava/lang/String;Lcom/vk/sdk/api/messages/dto/MessagesMessageAction;Lcom/vk/dto/common/id/UserId;Ljava/util/List;Ljava/lang/Integer;Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/util/List;Lcom/vk/sdk/api/base/dto/BaseGeo;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/vk/sdk/api/messages/dto/MessagesKeyboard;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/vk/sdk/api/messages/dto/MessagesForeignMessage;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/vk/sdk/api/messages/dto/MessagesMessage;", "equals", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MessagesMessage {

    @SerializedName("action")
    @Nullable
    private final MessagesMessageAction action;

    @SerializedName("admin_author_id")
    @Nullable
    private final UserId adminAuthorId;

    @SerializedName("attachments")
    @Nullable
    private final List<MessagesMessageAttachment> attachments;

    @SerializedName("conversation_message_id")
    @Nullable
    private final Integer conversationMessageId;

    @SerializedName("date")
    private final int date;

    @SerializedName("deleted")
    @Nullable
    private final BaseBoolInt deleted;

    @SerializedName("from_id")
    @NotNull
    private final UserId fromId;

    @SerializedName("fwd_messages")
    @Nullable
    private final List<MessagesForeignMessage> fwdMessages;

    @SerializedName("geo")
    @Nullable
    private final BaseGeo geo;

    @SerializedName("id")
    private final int id;

    @SerializedName("important")
    @Nullable
    private final Boolean important;

    @SerializedName("is_cropped")
    @Nullable
    private final Boolean isCropped;

    @SerializedName("is_hidden")
    @Nullable
    private final Boolean isHidden;

    @SerializedName("is_silent")
    @Nullable
    private final Boolean isSilent;

    @SerializedName("keyboard")
    @Nullable
    private final MessagesKeyboard keyboard;

    @SerializedName("members_count")
    @Nullable
    private final Integer membersCount;

    @SerializedName("out")
    @NotNull
    private final BaseBoolInt out;

    @SerializedName("payload")
    @Nullable
    private final String payload;

    @SerializedName("peer_id")
    private final int peerId;

    @SerializedName("pinned_at")
    @Nullable
    private final Integer pinnedAt;

    @SerializedName("random_id")
    @Nullable
    private final Integer randomId;

    @SerializedName("ref")
    @Nullable
    private final String ref;

    @SerializedName("ref_source")
    @Nullable
    private final String refSource;

    @SerializedName("reply_message")
    @Nullable
    private final MessagesForeignMessage replyMessage;

    @SerializedName("text")
    @NotNull
    private final String text;

    @SerializedName("update_time")
    @Nullable
    private final Integer updateTime;

    @SerializedName("was_listened")
    @Nullable
    private final Boolean wasListened;

    public MessagesMessage(int i11, @NotNull UserId fromId, int i12, @NotNull BaseBoolInt out, int i13, @NotNull String text, @Nullable MessagesMessageAction messagesMessageAction, @Nullable UserId userId, @Nullable List<MessagesMessageAttachment> list, @Nullable Integer num, @Nullable BaseBoolInt baseBoolInt, @Nullable List<MessagesForeignMessage> list2, @Nullable BaseGeo baseGeo, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable MessagesKeyboard messagesKeyboard, @Nullable Integer num2, @Nullable String str, @Nullable Integer num3, @Nullable String str2, @Nullable String str3, @Nullable MessagesForeignMessage messagesForeignMessage, @Nullable Integer num4, @Nullable Boolean bool4, @Nullable Integer num5, @Nullable Boolean bool5) {
        Intrinsics.checkNotNullParameter(fromId, "fromId");
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(text, "text");
        this.date = i11;
        this.fromId = fromId;
        this.id = i12;
        this.out = out;
        this.peerId = i13;
        this.text = text;
        this.action = messagesMessageAction;
        this.adminAuthorId = userId;
        this.attachments = list;
        this.conversationMessageId = num;
        this.deleted = baseBoolInt;
        this.fwdMessages = list2;
        this.geo = baseGeo;
        this.important = bool;
        this.isHidden = bool2;
        this.isCropped = bool3;
        this.keyboard = messagesKeyboard;
        this.membersCount = num2;
        this.payload = str;
        this.randomId = num3;
        this.ref = str2;
        this.refSource = str3;
        this.replyMessage = messagesForeignMessage;
        this.updateTime = num4;
        this.wasListened = bool4;
        this.pinnedAt = num5;
        this.isSilent = bool5;
    }

    public static /* synthetic */ MessagesMessage copy$default(MessagesMessage messagesMessage, int i11, UserId userId, int i12, BaseBoolInt baseBoolInt, int i13, String str, MessagesMessageAction messagesMessageAction, UserId userId2, List list, Integer num, BaseBoolInt baseBoolInt2, List list2, BaseGeo baseGeo, Boolean bool, Boolean bool2, Boolean bool3, MessagesKeyboard messagesKeyboard, Integer num2, String str2, Integer num3, String str3, String str4, MessagesForeignMessage messagesForeignMessage, Integer num4, Boolean bool4, Integer num5, Boolean bool5, int i14, Object obj) {
        Boolean bool6;
        Integer num6;
        int i15 = (i14 & 1) != 0 ? messagesMessage.date : i11;
        UserId userId3 = (i14 & 2) != 0 ? messagesMessage.fromId : userId;
        int i16 = (i14 & 4) != 0 ? messagesMessage.id : i12;
        BaseBoolInt baseBoolInt3 = (i14 & 8) != 0 ? messagesMessage.out : baseBoolInt;
        int i17 = (i14 & 16) != 0 ? messagesMessage.peerId : i13;
        String str5 = (i14 & 32) != 0 ? messagesMessage.text : str;
        MessagesMessageAction messagesMessageAction2 = (i14 & 64) != 0 ? messagesMessage.action : messagesMessageAction;
        UserId userId4 = (i14 & 128) != 0 ? messagesMessage.adminAuthorId : userId2;
        List list3 = (i14 & 256) != 0 ? messagesMessage.attachments : list;
        Integer num7 = (i14 & 512) != 0 ? messagesMessage.conversationMessageId : num;
        BaseBoolInt baseBoolInt4 = (i14 & 1024) != 0 ? messagesMessage.deleted : baseBoolInt2;
        List list4 = (i14 & 2048) != 0 ? messagesMessage.fwdMessages : list2;
        BaseGeo baseGeo2 = (i14 & 4096) != 0 ? messagesMessage.geo : baseGeo;
        Boolean bool7 = (i14 & 8192) != 0 ? messagesMessage.important : bool;
        int i18 = i15;
        Boolean bool8 = (i14 & 16384) != 0 ? messagesMessage.isHidden : bool2;
        Boolean bool9 = (i14 & 32768) != 0 ? messagesMessage.isCropped : bool3;
        MessagesKeyboard messagesKeyboard2 = (i14 & 65536) != 0 ? messagesMessage.keyboard : messagesKeyboard;
        Integer num8 = (i14 & 131072) != 0 ? messagesMessage.membersCount : num2;
        String str6 = (i14 & 262144) != 0 ? messagesMessage.payload : str2;
        Integer num9 = (i14 & 524288) != 0 ? messagesMessage.randomId : num3;
        String str7 = (i14 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? messagesMessage.ref : str3;
        String str8 = (i14 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? messagesMessage.refSource : str4;
        MessagesForeignMessage messagesForeignMessage2 = (i14 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? messagesMessage.replyMessage : messagesForeignMessage;
        Integer num10 = (i14 & 8388608) != 0 ? messagesMessage.updateTime : num4;
        Boolean bool10 = (i14 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 0 ? messagesMessage.wasListened : bool4;
        Integer num11 = (i14 & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0 ? messagesMessage.pinnedAt : num5;
        if ((i14 & 67108864) != 0) {
            num6 = num11;
            bool6 = messagesMessage.isSilent;
        } else {
            bool6 = bool5;
            num6 = num11;
        }
        return messagesMessage.copy(i18, userId3, i16, baseBoolInt3, i17, str5, messagesMessageAction2, userId4, list3, num7, baseBoolInt4, list4, baseGeo2, bool7, bool8, bool9, messagesKeyboard2, num8, str6, num9, str7, str8, messagesForeignMessage2, num10, bool10, num6, bool6);
    }

    /* renamed from: component1, reason: from getter */
    public final int getDate() {
        return this.date;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Integer getConversationMessageId() {
        return this.conversationMessageId;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final BaseBoolInt getDeleted() {
        return this.deleted;
    }

    @Nullable
    public final List<MessagesForeignMessage> component12() {
        return this.fwdMessages;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final BaseGeo getGeo() {
        return this.geo;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final Boolean getImportant() {
        return this.important;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final Boolean getIsHidden() {
        return this.isHidden;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final Boolean getIsCropped() {
        return this.isCropped;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final MessagesKeyboard getKeyboard() {
        return this.keyboard;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final Integer getMembersCount() {
        return this.membersCount;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final String getPayload() {
        return this.payload;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final UserId getFromId() {
        return this.fromId;
    }

    @Nullable
    /* renamed from: component20, reason: from getter */
    public final Integer getRandomId() {
        return this.randomId;
    }

    @Nullable
    /* renamed from: component21, reason: from getter */
    public final String getRef() {
        return this.ref;
    }

    @Nullable
    /* renamed from: component22, reason: from getter */
    public final String getRefSource() {
        return this.refSource;
    }

    @Nullable
    /* renamed from: component23, reason: from getter */
    public final MessagesForeignMessage getReplyMessage() {
        return this.replyMessage;
    }

    @Nullable
    /* renamed from: component24, reason: from getter */
    public final Integer getUpdateTime() {
        return this.updateTime;
    }

    @Nullable
    /* renamed from: component25, reason: from getter */
    public final Boolean getWasListened() {
        return this.wasListened;
    }

    @Nullable
    /* renamed from: component26, reason: from getter */
    public final Integer getPinnedAt() {
        return this.pinnedAt;
    }

    @Nullable
    /* renamed from: component27, reason: from getter */
    public final Boolean getIsSilent() {
        return this.isSilent;
    }

    /* renamed from: component3, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final BaseBoolInt getOut() {
        return this.out;
    }

    /* renamed from: component5, reason: from getter */
    public final int getPeerId() {
        return this.peerId;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final MessagesMessageAction getAction() {
        return this.action;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final UserId getAdminAuthorId() {
        return this.adminAuthorId;
    }

    @Nullable
    public final List<MessagesMessageAttachment> component9() {
        return this.attachments;
    }

    @NotNull
    public final MessagesMessage copy(int date, @NotNull UserId fromId, int id2, @NotNull BaseBoolInt out, int peerId, @NotNull String text, @Nullable MessagesMessageAction action, @Nullable UserId adminAuthorId, @Nullable List<MessagesMessageAttachment> attachments, @Nullable Integer conversationMessageId, @Nullable BaseBoolInt deleted, @Nullable List<MessagesForeignMessage> fwdMessages, @Nullable BaseGeo geo, @Nullable Boolean important, @Nullable Boolean isHidden, @Nullable Boolean isCropped, @Nullable MessagesKeyboard keyboard, @Nullable Integer membersCount, @Nullable String payload, @Nullable Integer randomId, @Nullable String ref, @Nullable String refSource, @Nullable MessagesForeignMessage replyMessage, @Nullable Integer updateTime, @Nullable Boolean wasListened, @Nullable Integer pinnedAt, @Nullable Boolean isSilent) {
        Intrinsics.checkNotNullParameter(fromId, "fromId");
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(text, "text");
        return new MessagesMessage(date, fromId, id2, out, peerId, text, action, adminAuthorId, attachments, conversationMessageId, deleted, fwdMessages, geo, important, isHidden, isCropped, keyboard, membersCount, payload, randomId, ref, refSource, replyMessage, updateTime, wasListened, pinnedAt, isSilent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagesMessage)) {
            return false;
        }
        MessagesMessage messagesMessage = (MessagesMessage) other;
        return this.date == messagesMessage.date && Intrinsics.areEqual(this.fromId, messagesMessage.fromId) && this.id == messagesMessage.id && this.out == messagesMessage.out && this.peerId == messagesMessage.peerId && Intrinsics.areEqual(this.text, messagesMessage.text) && Intrinsics.areEqual(this.action, messagesMessage.action) && Intrinsics.areEqual(this.adminAuthorId, messagesMessage.adminAuthorId) && Intrinsics.areEqual(this.attachments, messagesMessage.attachments) && Intrinsics.areEqual(this.conversationMessageId, messagesMessage.conversationMessageId) && this.deleted == messagesMessage.deleted && Intrinsics.areEqual(this.fwdMessages, messagesMessage.fwdMessages) && Intrinsics.areEqual(this.geo, messagesMessage.geo) && Intrinsics.areEqual(this.important, messagesMessage.important) && Intrinsics.areEqual(this.isHidden, messagesMessage.isHidden) && Intrinsics.areEqual(this.isCropped, messagesMessage.isCropped) && Intrinsics.areEqual(this.keyboard, messagesMessage.keyboard) && Intrinsics.areEqual(this.membersCount, messagesMessage.membersCount) && Intrinsics.areEqual(this.payload, messagesMessage.payload) && Intrinsics.areEqual(this.randomId, messagesMessage.randomId) && Intrinsics.areEqual(this.ref, messagesMessage.ref) && Intrinsics.areEqual(this.refSource, messagesMessage.refSource) && Intrinsics.areEqual(this.replyMessage, messagesMessage.replyMessage) && Intrinsics.areEqual(this.updateTime, messagesMessage.updateTime) && Intrinsics.areEqual(this.wasListened, messagesMessage.wasListened) && Intrinsics.areEqual(this.pinnedAt, messagesMessage.pinnedAt) && Intrinsics.areEqual(this.isSilent, messagesMessage.isSilent);
    }

    @Nullable
    public final MessagesMessageAction getAction() {
        return this.action;
    }

    @Nullable
    public final UserId getAdminAuthorId() {
        return this.adminAuthorId;
    }

    @Nullable
    public final List<MessagesMessageAttachment> getAttachments() {
        return this.attachments;
    }

    @Nullable
    public final Integer getConversationMessageId() {
        return this.conversationMessageId;
    }

    public final int getDate() {
        return this.date;
    }

    @Nullable
    public final BaseBoolInt getDeleted() {
        return this.deleted;
    }

    @NotNull
    public final UserId getFromId() {
        return this.fromId;
    }

    @Nullable
    public final List<MessagesForeignMessage> getFwdMessages() {
        return this.fwdMessages;
    }

    @Nullable
    public final BaseGeo getGeo() {
        return this.geo;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final Boolean getImportant() {
        return this.important;
    }

    @Nullable
    public final MessagesKeyboard getKeyboard() {
        return this.keyboard;
    }

    @Nullable
    public final Integer getMembersCount() {
        return this.membersCount;
    }

    @NotNull
    public final BaseBoolInt getOut() {
        return this.out;
    }

    @Nullable
    public final String getPayload() {
        return this.payload;
    }

    public final int getPeerId() {
        return this.peerId;
    }

    @Nullable
    public final Integer getPinnedAt() {
        return this.pinnedAt;
    }

    @Nullable
    public final Integer getRandomId() {
        return this.randomId;
    }

    @Nullable
    public final String getRef() {
        return this.ref;
    }

    @Nullable
    public final String getRefSource() {
        return this.refSource;
    }

    @Nullable
    public final MessagesForeignMessage getReplyMessage() {
        return this.replyMessage;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final Integer getUpdateTime() {
        return this.updateTime;
    }

    @Nullable
    public final Boolean getWasListened() {
        return this.wasListened;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.date * 31) + this.fromId.hashCode()) * 31) + this.id) * 31) + this.out.hashCode()) * 31) + this.peerId) * 31) + this.text.hashCode()) * 31;
        MessagesMessageAction messagesMessageAction = this.action;
        int iHashCode2 = (iHashCode + (messagesMessageAction == null ? 0 : messagesMessageAction.hashCode())) * 31;
        UserId userId = this.adminAuthorId;
        int iHashCode3 = (iHashCode2 + (userId == null ? 0 : userId.hashCode())) * 31;
        List<MessagesMessageAttachment> list = this.attachments;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.conversationMessageId;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        BaseBoolInt baseBoolInt = this.deleted;
        int iHashCode6 = (iHashCode5 + (baseBoolInt == null ? 0 : baseBoolInt.hashCode())) * 31;
        List<MessagesForeignMessage> list2 = this.fwdMessages;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        BaseGeo baseGeo = this.geo;
        int iHashCode8 = (iHashCode7 + (baseGeo == null ? 0 : baseGeo.hashCode())) * 31;
        Boolean bool = this.important;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isHidden;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isCropped;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        MessagesKeyboard messagesKeyboard = this.keyboard;
        int iHashCode12 = (iHashCode11 + (messagesKeyboard == null ? 0 : messagesKeyboard.hashCode())) * 31;
        Integer num2 = this.membersCount;
        int iHashCode13 = (iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.payload;
        int iHashCode14 = (iHashCode13 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.randomId;
        int iHashCode15 = (iHashCode14 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.ref;
        int iHashCode16 = (iHashCode15 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.refSource;
        int iHashCode17 = (iHashCode16 + (str3 == null ? 0 : str3.hashCode())) * 31;
        MessagesForeignMessage messagesForeignMessage = this.replyMessage;
        int iHashCode18 = (iHashCode17 + (messagesForeignMessage == null ? 0 : messagesForeignMessage.hashCode())) * 31;
        Integer num4 = this.updateTime;
        int iHashCode19 = (iHashCode18 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Boolean bool4 = this.wasListened;
        int iHashCode20 = (iHashCode19 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Integer num5 = this.pinnedAt;
        int iHashCode21 = (iHashCode20 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Boolean bool5 = this.isSilent;
        return iHashCode21 + (bool5 != null ? bool5.hashCode() : 0);
    }

    @Nullable
    public final Boolean isCropped() {
        return this.isCropped;
    }

    @Nullable
    public final Boolean isHidden() {
        return this.isHidden;
    }

    @Nullable
    public final Boolean isSilent() {
        return this.isSilent;
    }

    @NotNull
    public String toString() {
        return "MessagesMessage(date=" + this.date + ", fromId=" + this.fromId + ", id=" + this.id + ", out=" + this.out + ", peerId=" + this.peerId + ", text=" + this.text + ", action=" + this.action + ", adminAuthorId=" + this.adminAuthorId + ", attachments=" + this.attachments + ", conversationMessageId=" + this.conversationMessageId + ", deleted=" + this.deleted + ", fwdMessages=" + this.fwdMessages + ", geo=" + this.geo + ", important=" + this.important + ", isHidden=" + this.isHidden + ", isCropped=" + this.isCropped + ", keyboard=" + this.keyboard + ", membersCount=" + this.membersCount + ", payload=" + this.payload + ", randomId=" + this.randomId + ", ref=" + this.ref + ", refSource=" + this.refSource + ", replyMessage=" + this.replyMessage + ", updateTime=" + this.updateTime + ", wasListened=" + this.wasListened + ", pinnedAt=" + this.pinnedAt + ", isSilent=" + this.isSilent + ")";
    }

    public /* synthetic */ MessagesMessage(int i11, UserId userId, int i12, BaseBoolInt baseBoolInt, int i13, String str, MessagesMessageAction messagesMessageAction, UserId userId2, List list, Integer num, BaseBoolInt baseBoolInt2, List list2, BaseGeo baseGeo, Boolean bool, Boolean bool2, Boolean bool3, MessagesKeyboard messagesKeyboard, Integer num2, String str2, Integer num3, String str3, String str4, MessagesForeignMessage messagesForeignMessage, Integer num4, Boolean bool4, Integer num5, Boolean bool5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, userId, i12, baseBoolInt, i13, str, (i14 & 64) != 0 ? null : messagesMessageAction, (i14 & 128) != 0 ? null : userId2, (i14 & 256) != 0 ? null : list, (i14 & 512) != 0 ? null : num, (i14 & 1024) != 0 ? null : baseBoolInt2, (i14 & 2048) != 0 ? null : list2, (i14 & 4096) != 0 ? null : baseGeo, (i14 & 8192) != 0 ? null : bool, (i14 & 16384) != 0 ? null : bool2, (32768 & i14) != 0 ? null : bool3, (65536 & i14) != 0 ? null : messagesKeyboard, (131072 & i14) != 0 ? null : num2, (262144 & i14) != 0 ? null : str2, (524288 & i14) != 0 ? null : num3, (1048576 & i14) != 0 ? null : str3, (2097152 & i14) != 0 ? null : str4, (4194304 & i14) != 0 ? null : messagesForeignMessage, (8388608 & i14) != 0 ? null : num4, (16777216 & i14) != 0 ? null : bool4, (33554432 & i14) != 0 ? null : num5, (i14 & 67108864) != 0 ? null : bool5);
    }
}
