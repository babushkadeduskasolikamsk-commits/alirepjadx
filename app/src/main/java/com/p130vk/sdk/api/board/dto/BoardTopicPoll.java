package com.p130vk.sdk.api.board.dto;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import com.p130vk.sdk.api.polls.dto.PollsAnswer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000fHÆ\u0003Ja\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0005HÖ\u0001J\t\u0010*\u001a\u00020\bHÖ\u0001R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0016R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012¨\u0006+"}, m57991d2 = {"Lcom/vk/sdk/api/board/dto/BoardTopicPoll;", "", "ownerId", "Lcom/vk/dto/common/id/UserId;", "pollId", "", InsAccessToken.CREATED, "question", "", "votes", "answerId", "answers", "", "Lcom/vk/sdk/api/polls/dto/PollsAnswer;", "isClosed", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "(Lcom/vk/dto/common/id/UserId;IILjava/lang/String;IILjava/util/List;Lcom/vk/sdk/api/base/dto/BaseBoolInt;)V", "getAnswerId", "()I", "getAnswers", "()Ljava/util/List;", "getCreated", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getOwnerId", "()Lcom/vk/dto/common/id/UserId;", "getPollId", "getQuestion", "()Ljava/lang/String;", "getVotes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BoardTopicPoll {

    @SerializedName("answer_id")
    private final int answerId;

    @SerializedName("answers")
    @NotNull
    private final List<PollsAnswer> answers;

    @SerializedName(InsAccessToken.CREATED)
    private final int created;

    @SerializedName("is_closed")
    @Nullable
    private final BaseBoolInt isClosed;

    @SerializedName(ABDataObject.COLUMN_OWNER_ID)
    @NotNull
    private final UserId ownerId;

    @SerializedName("poll_id")
    private final int pollId;

    @SerializedName("question")
    @NotNull
    private final String question;

    @SerializedName("votes")
    private final int votes;

    public BoardTopicPoll(@NotNull UserId ownerId, int i11, int i12, @NotNull String question, int i13, int i14, @NotNull List<PollsAnswer> answers, @Nullable BaseBoolInt baseBoolInt) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(answers, "answers");
        this.ownerId = ownerId;
        this.pollId = i11;
        this.created = i12;
        this.question = question;
        this.votes = i13;
        this.answerId = i14;
        this.answers = answers;
        this.isClosed = baseBoolInt;
    }

    public static /* synthetic */ BoardTopicPoll copy$default(BoardTopicPoll boardTopicPoll, UserId userId, int i11, int i12, String str, int i13, int i14, List list, BaseBoolInt baseBoolInt, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            userId = boardTopicPoll.ownerId;
        }
        if ((i15 & 2) != 0) {
            i11 = boardTopicPoll.pollId;
        }
        if ((i15 & 4) != 0) {
            i12 = boardTopicPoll.created;
        }
        if ((i15 & 8) != 0) {
            str = boardTopicPoll.question;
        }
        if ((i15 & 16) != 0) {
            i13 = boardTopicPoll.votes;
        }
        if ((i15 & 32) != 0) {
            i14 = boardTopicPoll.answerId;
        }
        if ((i15 & 64) != 0) {
            list = boardTopicPoll.answers;
        }
        if ((i15 & 128) != 0) {
            baseBoolInt = boardTopicPoll.isClosed;
        }
        List list2 = list;
        BaseBoolInt baseBoolInt2 = baseBoolInt;
        int i16 = i13;
        int i17 = i14;
        return boardTopicPoll.copy(userId, i11, i12, str, i16, i17, list2, baseBoolInt2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPollId() {
        return this.pollId;
    }

    /* renamed from: component3, reason: from getter */
    public final int getCreated() {
        return this.created;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getQuestion() {
        return this.question;
    }

    /* renamed from: component5, reason: from getter */
    public final int getVotes() {
        return this.votes;
    }

    /* renamed from: component6, reason: from getter */
    public final int getAnswerId() {
        return this.answerId;
    }

    @NotNull
    public final List<PollsAnswer> component7() {
        return this.answers;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final BaseBoolInt getIsClosed() {
        return this.isClosed;
    }

    @NotNull
    public final BoardTopicPoll copy(@NotNull UserId ownerId, int pollId, int created, @NotNull String question, int votes, int answerId, @NotNull List<PollsAnswer> answers, @Nullable BaseBoolInt isClosed) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(answers, "answers");
        return new BoardTopicPoll(ownerId, pollId, created, question, votes, answerId, answers, isClosed);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoardTopicPoll)) {
            return false;
        }
        BoardTopicPoll boardTopicPoll = (BoardTopicPoll) other;
        return Intrinsics.areEqual(this.ownerId, boardTopicPoll.ownerId) && this.pollId == boardTopicPoll.pollId && this.created == boardTopicPoll.created && Intrinsics.areEqual(this.question, boardTopicPoll.question) && this.votes == boardTopicPoll.votes && this.answerId == boardTopicPoll.answerId && Intrinsics.areEqual(this.answers, boardTopicPoll.answers) && this.isClosed == boardTopicPoll.isClosed;
    }

    public final int getAnswerId() {
        return this.answerId;
    }

    @NotNull
    public final List<PollsAnswer> getAnswers() {
        return this.answers;
    }

    public final int getCreated() {
        return this.created;
    }

    @NotNull
    public final UserId getOwnerId() {
        return this.ownerId;
    }

    public final int getPollId() {
        return this.pollId;
    }

    @NotNull
    public final String getQuestion() {
        return this.question;
    }

    public final int getVotes() {
        return this.votes;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.ownerId.hashCode() * 31) + this.pollId) * 31) + this.created) * 31) + this.question.hashCode()) * 31) + this.votes) * 31) + this.answerId) * 31) + this.answers.hashCode()) * 31;
        BaseBoolInt baseBoolInt = this.isClosed;
        return iHashCode + (baseBoolInt == null ? 0 : baseBoolInt.hashCode());
    }

    @Nullable
    public final BaseBoolInt isClosed() {
        return this.isClosed;
    }

    @NotNull
    public String toString() {
        return "BoardTopicPoll(ownerId=" + this.ownerId + ", pollId=" + this.pollId + ", created=" + this.created + ", question=" + this.question + ", votes=" + this.votes + ", answerId=" + this.answerId + ", answers=" + this.answers + ", isClosed=" + this.isClosed + ")";
    }

    public /* synthetic */ BoardTopicPoll(UserId userId, int i11, int i12, String str, int i13, int i14, List list, BaseBoolInt baseBoolInt, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(userId, i11, i12, str, i13, i14, list, (i15 & 128) != 0 ? null : baseBoolInt);
    }
}
