package com.p130vk.sdk.api.polls.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m57991d2 = {"Lcom/vk/sdk/api/polls/dto/PollsVoters;", "", "answerId", "", "users", "Lcom/vk/sdk/api/polls/dto/PollsVotersUsers;", "(Ljava/lang/Integer;Lcom/vk/sdk/api/polls/dto/PollsVotersUsers;)V", "getAnswerId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUsers", "()Lcom/vk/sdk/api/polls/dto/PollsVotersUsers;", "component1", "component2", "copy", "(Ljava/lang/Integer;Lcom/vk/sdk/api/polls/dto/PollsVotersUsers;)Lcom/vk/sdk/api/polls/dto/PollsVoters;", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PollsVoters {

    @SerializedName("answer_id")
    @Nullable
    private final Integer answerId;

    @SerializedName("users")
    @Nullable
    private final PollsVotersUsers users;

    public PollsVoters() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PollsVoters copy$default(PollsVoters pollsVoters, Integer num, PollsVotersUsers pollsVotersUsers, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = pollsVoters.answerId;
        }
        if ((i11 & 2) != 0) {
            pollsVotersUsers = pollsVoters.users;
        }
        return pollsVoters.copy(num, pollsVotersUsers);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getAnswerId() {
        return this.answerId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final PollsVotersUsers getUsers() {
        return this.users;
    }

    @NotNull
    public final PollsVoters copy(@Nullable Integer answerId, @Nullable PollsVotersUsers users) {
        return new PollsVoters(answerId, users);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PollsVoters)) {
            return false;
        }
        PollsVoters pollsVoters = (PollsVoters) other;
        return Intrinsics.areEqual(this.answerId, pollsVoters.answerId) && Intrinsics.areEqual(this.users, pollsVoters.users);
    }

    @Nullable
    public final Integer getAnswerId() {
        return this.answerId;
    }

    @Nullable
    public final PollsVotersUsers getUsers() {
        return this.users;
    }

    public int hashCode() {
        Integer num = this.answerId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        PollsVotersUsers pollsVotersUsers = this.users;
        return iHashCode + (pollsVotersUsers != null ? pollsVotersUsers.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PollsVoters(answerId=" + this.answerId + ", users=" + this.users + ")";
    }

    public PollsVoters(@Nullable Integer num, @Nullable PollsVotersUsers pollsVotersUsers) {
        this.answerId = num;
        this.users = pollsVotersUsers;
    }

    public /* synthetic */ PollsVoters(Integer num, PollsVotersUsers pollsVotersUsers, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : pollsVotersUsers);
    }
}
