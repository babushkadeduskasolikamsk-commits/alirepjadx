package com.p130vk.sdk.api.secure.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJJ\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\nR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000f\u0010\n¨\u0006\u001d"}, m57991d2 = {"Lcom/vk/sdk/api/secure/dto/SecureTransaction;", "", "date", "", "id", "uidFrom", "uidTo", "votes", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getDate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getId", "getUidFrom", "getUidTo", "getVotes", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/vk/sdk/api/secure/dto/SecureTransaction;", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SecureTransaction {

    @SerializedName("date")
    @Nullable
    private final Integer date;

    @SerializedName("id")
    @Nullable
    private final Integer id;

    @SerializedName("uid_from")
    @Nullable
    private final Integer uidFrom;

    @SerializedName("uid_to")
    @Nullable
    private final Integer uidTo;

    @SerializedName("votes")
    @Nullable
    private final Integer votes;

    public SecureTransaction() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ SecureTransaction copy$default(SecureTransaction secureTransaction, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = secureTransaction.date;
        }
        if ((i11 & 2) != 0) {
            num2 = secureTransaction.id;
        }
        if ((i11 & 4) != 0) {
            num3 = secureTransaction.uidFrom;
        }
        if ((i11 & 8) != 0) {
            num4 = secureTransaction.uidTo;
        }
        if ((i11 & 16) != 0) {
            num5 = secureTransaction.votes;
        }
        Integer num6 = num5;
        Integer num7 = num3;
        return secureTransaction.copy(num, num2, num7, num4, num6);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getDate() {
        return this.date;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getUidFrom() {
        return this.uidFrom;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getUidTo() {
        return this.uidTo;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Integer getVotes() {
        return this.votes;
    }

    @NotNull
    public final SecureTransaction copy(@Nullable Integer date, @Nullable Integer id2, @Nullable Integer uidFrom, @Nullable Integer uidTo, @Nullable Integer votes) {
        return new SecureTransaction(date, id2, uidFrom, uidTo, votes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecureTransaction)) {
            return false;
        }
        SecureTransaction secureTransaction = (SecureTransaction) other;
        return Intrinsics.areEqual(this.date, secureTransaction.date) && Intrinsics.areEqual(this.id, secureTransaction.id) && Intrinsics.areEqual(this.uidFrom, secureTransaction.uidFrom) && Intrinsics.areEqual(this.uidTo, secureTransaction.uidTo) && Intrinsics.areEqual(this.votes, secureTransaction.votes);
    }

    @Nullable
    public final Integer getDate() {
        return this.date;
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    public final Integer getUidFrom() {
        return this.uidFrom;
    }

    @Nullable
    public final Integer getUidTo() {
        return this.uidTo;
    }

    @Nullable
    public final Integer getVotes() {
        return this.votes;
    }

    public int hashCode() {
        Integer num = this.date;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.id;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.uidFrom;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.uidTo;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.votes;
        return iHashCode4 + (num5 != null ? num5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SecureTransaction(date=" + this.date + ", id=" + this.id + ", uidFrom=" + this.uidFrom + ", uidTo=" + this.uidTo + ", votes=" + this.votes + ")";
    }

    public SecureTransaction(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Integer num5) {
        this.date = num;
        this.id = num2;
        this.uidFrom = num3;
        this.uidTo = num4;
        this.votes = num5;
    }

    public /* synthetic */ SecureTransaction(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : num2, (i11 & 4) != 0 ? null : num3, (i11 & 8) != 0 ? null : num4, (i11 & 16) != 0 ? null : num5);
    }
}
