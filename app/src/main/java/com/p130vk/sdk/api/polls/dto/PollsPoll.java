package com.p130vk.sdk.api.polls.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.extension.UCCore;
import com.p130vk.dto.common.p132id.UserId;
import io.appmetrica.analytics.impl.C15856P2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bA\b\u0086\b\u0018\u00002\u00020\u0001Bï\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\r\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010!J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0012HÆ\u0003J\t\u0010F\u001a\u00020\u0014HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u0011\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\rHÆ\u0003J\u0010\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010&J\u0011\u0010L\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\rHÆ\u0003J\t\u0010M\u001a\u00020\u0005HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\u0010\u0010P\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010&J\u000b\u0010Q\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\u000f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u0096\u0002\u0010Y\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001eHÆ\u0001¢\u0006\u0002\u0010ZJ\u0013\u0010[\u001a\u00020\u00032\b\u0010\\\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010]\u001a\u00020\u0005HÖ\u0001J\t\u0010^\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010'\u001a\u0004\b+\u0010&R\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010/R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010/R\u0016\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0016\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010/R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u00105R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010)R\u0016\u0010\u0010\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u00105R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010/R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010/R\u0016\u0010\u0011\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010-R\u0016\u0010\u0013\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u00108R\u0016\u0010\u0015\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u00105¨\u0006_"}, m57991d2 = {"Lcom/vk/sdk/api/polls/dto/PollsPoll;", "", "multiple", "", "endDate", "", "closed", "isBoard", "canEdit", "canVote", "canReport", "canShare", "answers", "", "Lcom/vk/sdk/api/polls/dto/PollsAnswer;", InsAccessToken.CREATED, "id", "ownerId", "Lcom/vk/dto/common/id/UserId;", "question", "", "votes", "disableUnvote", "anonymous", "friends", "Lcom/vk/sdk/api/polls/dto/PollsFriend;", "answerId", "answerIds", "embedHash", "photo", "Lcom/vk/sdk/api/polls/dto/PollsBackground;", "authorId", C15856P2.f46649g, "(ZIZZZZZZLjava/util/List;IILcom/vk/dto/common/id/UserId;Ljava/lang/String;IZLjava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Lcom/vk/sdk/api/polls/dto/PollsBackground;Ljava/lang/Integer;Lcom/vk/sdk/api/polls/dto/PollsBackground;)V", "getAnonymous", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAnswerId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAnswerIds", "()Ljava/util/List;", "getAnswers", "getAuthorId", "getBackground", "()Lcom/vk/sdk/api/polls/dto/PollsBackground;", "getCanEdit", "()Z", "getCanReport", "getCanShare", "getCanVote", "getClosed", "getCreated", "()I", "getDisableUnvote", "getEmbedHash", "()Ljava/lang/String;", "getEndDate", "getFriends", "getId", "getMultiple", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getPhoto", "getQuestion", "getVotes", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ZIZZZZZZLjava/util/List;IILcom/vk/dto/common/id/UserId;Ljava/lang/String;IZLjava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Lcom/vk/sdk/api/polls/dto/PollsBackground;Ljava/lang/Integer;Lcom/vk/sdk/api/polls/dto/PollsBackground;)Lcom/vk/sdk/api/polls/dto/PollsPoll;", "equals", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PollsPoll {

    @SerializedName("anonymous")
    @Nullable
    private final Boolean anonymous;

    @SerializedName("answer_id")
    @Nullable
    private final Integer answerId;

    @SerializedName("answer_ids")
    @Nullable
    private final List<Integer> answerIds;

    @SerializedName("answers")
    @NotNull
    private final List<PollsAnswer> answers;

    @SerializedName("author_id")
    @Nullable
    private final Integer authorId;

    @SerializedName(C15856P2.f46649g)
    @Nullable
    private final PollsBackground background;

    @SerializedName("can_edit")
    private final boolean canEdit;

    @SerializedName("can_report")
    private final boolean canReport;

    @SerializedName("can_share")
    private final boolean canShare;

    @SerializedName("can_vote")
    private final boolean canVote;

    @SerializedName("closed")
    private final boolean closed;

    @SerializedName(InsAccessToken.CREATED)
    private final int created;

    @SerializedName("disable_unvote")
    private final boolean disableUnvote;

    @SerializedName("embed_hash")
    @Nullable
    private final String embedHash;

    @SerializedName("end_date")
    private final int endDate;

    @SerializedName("friends")
    @Nullable
    private final List<PollsFriend> friends;

    @SerializedName("id")
    private final int id;

    @SerializedName("is_board")
    private final boolean isBoard;

    @SerializedName("multiple")
    private final boolean multiple;

    @SerializedName(ABDataObject.COLUMN_OWNER_ID)
    @NotNull
    private final UserId ownerId;

    @SerializedName("photo")
    @Nullable
    private final PollsBackground photo;

    @SerializedName("question")
    @NotNull
    private final String question;

    @SerializedName("votes")
    private final int votes;

    public PollsPoll(boolean z11, int i11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, @NotNull List<PollsAnswer> answers, int i12, int i13, @NotNull UserId ownerId, @NotNull String question, int i14, boolean z18, @Nullable Boolean bool, @Nullable List<PollsFriend> list, @Nullable Integer num, @Nullable List<Integer> list2, @Nullable String str, @Nullable PollsBackground pollsBackground, @Nullable Integer num2, @Nullable PollsBackground pollsBackground2) {
        Intrinsics.checkNotNullParameter(answers, "answers");
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(question, "question");
        this.multiple = z11;
        this.endDate = i11;
        this.closed = z12;
        this.isBoard = z13;
        this.canEdit = z14;
        this.canVote = z15;
        this.canReport = z16;
        this.canShare = z17;
        this.answers = answers;
        this.created = i12;
        this.id = i13;
        this.ownerId = ownerId;
        this.question = question;
        this.votes = i14;
        this.disableUnvote = z18;
        this.anonymous = bool;
        this.friends = list;
        this.answerId = num;
        this.answerIds = list2;
        this.embedHash = str;
        this.photo = pollsBackground;
        this.authorId = num2;
        this.background = pollsBackground2;
    }

    public static /* synthetic */ PollsPoll copy$default(PollsPoll pollsPoll, boolean z11, int i11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, List list, int i12, int i13, UserId userId, String str, int i14, boolean z18, Boolean bool, List list2, Integer num, List list3, String str2, PollsBackground pollsBackground, Integer num2, PollsBackground pollsBackground2, int i15, Object obj) {
        PollsBackground pollsBackground3;
        Integer num3;
        boolean z19 = (i15 & 1) != 0 ? pollsPoll.multiple : z11;
        int i16 = (i15 & 2) != 0 ? pollsPoll.endDate : i11;
        boolean z21 = (i15 & 4) != 0 ? pollsPoll.closed : z12;
        boolean z22 = (i15 & 8) != 0 ? pollsPoll.isBoard : z13;
        boolean z23 = (i15 & 16) != 0 ? pollsPoll.canEdit : z14;
        boolean z24 = (i15 & 32) != 0 ? pollsPoll.canVote : z15;
        boolean z25 = (i15 & 64) != 0 ? pollsPoll.canReport : z16;
        boolean z26 = (i15 & 128) != 0 ? pollsPoll.canShare : z17;
        List list4 = (i15 & 256) != 0 ? pollsPoll.answers : list;
        int i17 = (i15 & 512) != 0 ? pollsPoll.created : i12;
        int i18 = (i15 & 1024) != 0 ? pollsPoll.id : i13;
        UserId userId2 = (i15 & 2048) != 0 ? pollsPoll.ownerId : userId;
        String str3 = (i15 & 4096) != 0 ? pollsPoll.question : str;
        int i19 = (i15 & 8192) != 0 ? pollsPoll.votes : i14;
        boolean z27 = z19;
        boolean z28 = (i15 & 16384) != 0 ? pollsPoll.disableUnvote : z18;
        Boolean bool2 = (i15 & 32768) != 0 ? pollsPoll.anonymous : bool;
        List list5 = (i15 & 65536) != 0 ? pollsPoll.friends : list2;
        Integer num4 = (i15 & 131072) != 0 ? pollsPoll.answerId : num;
        List list6 = (i15 & 262144) != 0 ? pollsPoll.answerIds : list3;
        String str4 = (i15 & 524288) != 0 ? pollsPoll.embedHash : str2;
        PollsBackground pollsBackground4 = (i15 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? pollsPoll.photo : pollsBackground;
        Integer num5 = (i15 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? pollsPoll.authorId : num2;
        if ((i15 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0) {
            num3 = num5;
            pollsBackground3 = pollsPoll.background;
        } else {
            pollsBackground3 = pollsBackground2;
            num3 = num5;
        }
        return pollsPoll.copy(z27, i16, z21, z22, z23, z24, z25, z26, list4, i17, i18, userId2, str3, i19, z28, bool2, list5, num4, list6, str4, pollsBackground4, num3, pollsBackground3);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getMultiple() {
        return this.multiple;
    }

    /* renamed from: component10, reason: from getter */
    public final int getCreated() {
        return this.created;
    }

    /* renamed from: component11, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getQuestion() {
        return this.question;
    }

    /* renamed from: component14, reason: from getter */
    public final int getVotes() {
        return this.votes;
    }

    /* renamed from: component15, reason: from getter */
    public final boolean getDisableUnvote() {
        return this.disableUnvote;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final Boolean getAnonymous() {
        return this.anonymous;
    }

    @Nullable
    public final List<PollsFriend> component17() {
        return this.friends;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final Integer getAnswerId() {
        return this.answerId;
    }

    @Nullable
    public final List<Integer> component19() {
        return this.answerIds;
    }

    /* renamed from: component2, reason: from getter */
    public final int getEndDate() {
        return this.endDate;
    }

    @Nullable
    /* renamed from: component20, reason: from getter */
    public final String getEmbedHash() {
        return this.embedHash;
    }

    @Nullable
    /* renamed from: component21, reason: from getter */
    public final PollsBackground getPhoto() {
        return this.photo;
    }

    @Nullable
    /* renamed from: component22, reason: from getter */
    public final Integer getAuthorId() {
        return this.authorId;
    }

    @Nullable
    /* renamed from: component23, reason: from getter */
    public final PollsBackground getBackground() {
        return this.background;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsBoard() {
        return this.isBoard;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getCanEdit() {
        return this.canEdit;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getCanVote() {
        return this.canVote;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getCanReport() {
        return this.canReport;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getCanShare() {
        return this.canShare;
    }

    @NotNull
    public final List<PollsAnswer> component9() {
        return this.answers;
    }

    @NotNull
    public final PollsPoll copy(boolean multiple, int endDate, boolean closed, boolean isBoard, boolean canEdit, boolean canVote, boolean canReport, boolean canShare, @NotNull List<PollsAnswer> answers, int created, int id2, @NotNull UserId ownerId, @NotNull String question, int votes, boolean disableUnvote, @Nullable Boolean anonymous, @Nullable List<PollsFriend> friends, @Nullable Integer answerId, @Nullable List<Integer> answerIds, @Nullable String embedHash, @Nullable PollsBackground photo, @Nullable Integer authorId, @Nullable PollsBackground background) {
        Intrinsics.checkNotNullParameter(answers, "answers");
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(question, "question");
        return new PollsPoll(multiple, endDate, closed, isBoard, canEdit, canVote, canReport, canShare, answers, created, id2, ownerId, question, votes, disableUnvote, anonymous, friends, answerId, answerIds, embedHash, photo, authorId, background);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PollsPoll)) {
            return false;
        }
        PollsPoll pollsPoll = (PollsPoll) other;
        return this.multiple == pollsPoll.multiple && this.endDate == pollsPoll.endDate && this.closed == pollsPoll.closed && this.isBoard == pollsPoll.isBoard && this.canEdit == pollsPoll.canEdit && this.canVote == pollsPoll.canVote && this.canReport == pollsPoll.canReport && this.canShare == pollsPoll.canShare && Intrinsics.areEqual(this.answers, pollsPoll.answers) && this.created == pollsPoll.created && this.id == pollsPoll.id && Intrinsics.areEqual(this.ownerId, pollsPoll.ownerId) && Intrinsics.areEqual(this.question, pollsPoll.question) && this.votes == pollsPoll.votes && this.disableUnvote == pollsPoll.disableUnvote && Intrinsics.areEqual(this.anonymous, pollsPoll.anonymous) && Intrinsics.areEqual(this.friends, pollsPoll.friends) && Intrinsics.areEqual(this.answerId, pollsPoll.answerId) && Intrinsics.areEqual(this.answerIds, pollsPoll.answerIds) && Intrinsics.areEqual(this.embedHash, pollsPoll.embedHash) && Intrinsics.areEqual(this.photo, pollsPoll.photo) && Intrinsics.areEqual(this.authorId, pollsPoll.authorId) && Intrinsics.areEqual(this.background, pollsPoll.background);
    }

    @Nullable
    public final Boolean getAnonymous() {
        return this.anonymous;
    }

    @Nullable
    public final Integer getAnswerId() {
        return this.answerId;
    }

    @Nullable
    public final List<Integer> getAnswerIds() {
        return this.answerIds;
    }

    @NotNull
    public final List<PollsAnswer> getAnswers() {
        return this.answers;
    }

    @Nullable
    public final Integer getAuthorId() {
        return this.authorId;
    }

    @Nullable
    public final PollsBackground getBackground() {
        return this.background;
    }

    public final boolean getCanEdit() {
        return this.canEdit;
    }

    public final boolean getCanReport() {
        return this.canReport;
    }

    public final boolean getCanShare() {
        return this.canShare;
    }

    public final boolean getCanVote() {
        return this.canVote;
    }

    public final boolean getClosed() {
        return this.closed;
    }

    public final int getCreated() {
        return this.created;
    }

    public final boolean getDisableUnvote() {
        return this.disableUnvote;
    }

    @Nullable
    public final String getEmbedHash() {
        return this.embedHash;
    }

    public final int getEndDate() {
        return this.endDate;
    }

    @Nullable
    public final List<PollsFriend> getFriends() {
        return this.friends;
    }

    public final int getId() {
        return this.id;
    }

    public final boolean getMultiple() {
        return this.multiple;
    }

    @NotNull
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    @Nullable
    public final PollsBackground getPhoto() {
        return this.photo;
    }

    @NotNull
    public final String getQuestion() {
        return this.question;
    }

    public final int getVotes() {
        return this.votes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v9, types: [boolean] */
    public int hashCode() {
        boolean z11 = this.multiple;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = ((r02 * 31) + this.endDate) * 31;
        ?? r22 = this.closed;
        int i12 = r22;
        if (r22 != 0) {
            i12 = 1;
        }
        int i13 = (i11 + i12) * 31;
        ?? r23 = this.isBoard;
        int i14 = r23;
        if (r23 != 0) {
            i14 = 1;
        }
        int i15 = (i13 + i14) * 31;
        ?? r24 = this.canEdit;
        int i16 = r24;
        if (r24 != 0) {
            i16 = 1;
        }
        int i17 = (i15 + i16) * 31;
        ?? r25 = this.canVote;
        int i18 = r25;
        if (r25 != 0) {
            i18 = 1;
        }
        int i19 = (i17 + i18) * 31;
        ?? r26 = this.canReport;
        int i21 = r26;
        if (r26 != 0) {
            i21 = 1;
        }
        int i22 = (i19 + i21) * 31;
        ?? r27 = this.canShare;
        int i23 = r27;
        if (r27 != 0) {
            i23 = 1;
        }
        int iHashCode = (((((((((((((i22 + i23) * 31) + this.answers.hashCode()) * 31) + this.created) * 31) + this.id) * 31) + this.ownerId.hashCode()) * 31) + this.question.hashCode()) * 31) + this.votes) * 31;
        boolean z12 = this.disableUnvote;
        int i24 = (iHashCode + (z12 ? 1 : z12 ? 1 : 0)) * 31;
        Boolean bool = this.anonymous;
        int iHashCode2 = (i24 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<PollsFriend> list = this.friends;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.answerId;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        List<Integer> list2 = this.answerIds;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.embedHash;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        PollsBackground pollsBackground = this.photo;
        int iHashCode7 = (iHashCode6 + (pollsBackground == null ? 0 : pollsBackground.hashCode())) * 31;
        Integer num2 = this.authorId;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        PollsBackground pollsBackground2 = this.background;
        return iHashCode8 + (pollsBackground2 != null ? pollsBackground2.hashCode() : 0);
    }

    public final boolean isBoard() {
        return this.isBoard;
    }

    @NotNull
    public String toString() {
        return "PollsPoll(multiple=" + this.multiple + ", endDate=" + this.endDate + ", closed=" + this.closed + ", isBoard=" + this.isBoard + ", canEdit=" + this.canEdit + ", canVote=" + this.canVote + ", canReport=" + this.canReport + ", canShare=" + this.canShare + ", answers=" + this.answers + ", created=" + this.created + ", id=" + this.id + ", ownerId=" + this.ownerId + ", question=" + this.question + ", votes=" + this.votes + ", disableUnvote=" + this.disableUnvote + ", anonymous=" + this.anonymous + ", friends=" + this.friends + ", answerId=" + this.answerId + ", answerIds=" + this.answerIds + ", embedHash=" + this.embedHash + ", photo=" + this.photo + ", authorId=" + this.authorId + ", background=" + this.background + ")";
    }

    public /* synthetic */ PollsPoll(boolean z11, int i11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, List list, int i12, int i13, UserId userId, String str, int i14, boolean z18, Boolean bool, List list2, Integer num, List list3, String str2, PollsBackground pollsBackground, Integer num2, PollsBackground pollsBackground2, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, i11, z12, z13, z14, z15, z16, z17, list, i12, i13, userId, str, i14, z18, (i15 & 32768) != 0 ? null : bool, (i15 & 65536) != 0 ? null : list2, (i15 & 131072) != 0 ? null : num, (i15 & 262144) != 0 ? null : list3, (i15 & 524288) != 0 ? null : str2, (i15 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? null : pollsBackground, (i15 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? null : num2, (i15 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? null : pollsBackground2);
    }
}
