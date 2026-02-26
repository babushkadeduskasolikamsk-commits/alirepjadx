package com.p130vk.sdk.api.leadForms.dto;

import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJH\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, m57991d2 = {"Lcom/vk/sdk/api/leadForms/dto/LeadFormsLead;", "", "leadId", "", "userId", "Lcom/vk/dto/common/id/UserId;", "date", "answers", "", "Lcom/vk/sdk/api/leadForms/dto/LeadFormsAnswer;", "adId", "(ILcom/vk/dto/common/id/UserId;ILjava/util/List;Ljava/lang/Integer;)V", "getAdId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAnswers", "()Ljava/util/List;", "getDate", "()I", "getLeadId", "getUserId", "()Lcom/vk/dto/common/id/UserId;", "component1", "component2", "component3", "component4", "component5", "copy", "(ILcom/vk/dto/common/id/UserId;ILjava/util/List;Ljava/lang/Integer;)Lcom/vk/sdk/api/leadForms/dto/LeadFormsLead;", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LeadFormsLead {

    @SerializedName("ad_id")
    @Nullable
    private final Integer adId;

    @SerializedName("answers")
    @NotNull
    private final List<LeadFormsAnswer> answers;

    @SerializedName("date")
    private final int date;

    @SerializedName("lead_id")
    private final int leadId;

    @SerializedName(InsAccessToken.USER_ID)
    @NotNull
    private final UserId userId;

    public LeadFormsLead(int i11, @NotNull UserId userId, int i12, @NotNull List<LeadFormsAnswer> answers, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(answers, "answers");
        this.leadId = i11;
        this.userId = userId;
        this.date = i12;
        this.answers = answers;
        this.adId = num;
    }

    public static /* synthetic */ LeadFormsLead copy$default(LeadFormsLead leadFormsLead, int i11, UserId userId, int i12, List list, Integer num, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = leadFormsLead.leadId;
        }
        if ((i13 & 2) != 0) {
            userId = leadFormsLead.userId;
        }
        if ((i13 & 4) != 0) {
            i12 = leadFormsLead.date;
        }
        if ((i13 & 8) != 0) {
            list = leadFormsLead.answers;
        }
        if ((i13 & 16) != 0) {
            num = leadFormsLead.adId;
        }
        Integer num2 = num;
        int i14 = i12;
        return leadFormsLead.copy(i11, userId, i14, list, num2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getLeadId() {
        return this.leadId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final UserId getUserId() {
        return this.userId;
    }

    /* renamed from: component3, reason: from getter */
    public final int getDate() {
        return this.date;
    }

    @NotNull
    public final List<LeadFormsAnswer> component4() {
        return this.answers;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Integer getAdId() {
        return this.adId;
    }

    @NotNull
    public final LeadFormsLead copy(int leadId, @NotNull UserId userId, int date, @NotNull List<LeadFormsAnswer> answers, @Nullable Integer adId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(answers, "answers");
        return new LeadFormsLead(leadId, userId, date, answers, adId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeadFormsLead)) {
            return false;
        }
        LeadFormsLead leadFormsLead = (LeadFormsLead) other;
        return this.leadId == leadFormsLead.leadId && Intrinsics.areEqual(this.userId, leadFormsLead.userId) && this.date == leadFormsLead.date && Intrinsics.areEqual(this.answers, leadFormsLead.answers) && Intrinsics.areEqual(this.adId, leadFormsLead.adId);
    }

    @Nullable
    public final Integer getAdId() {
        return this.adId;
    }

    @NotNull
    public final List<LeadFormsAnswer> getAnswers() {
        return this.answers;
    }

    public final int getDate() {
        return this.date;
    }

    public final int getLeadId() {
        return this.leadId;
    }

    @NotNull
    public final UserId getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iHashCode = ((((((this.leadId * 31) + this.userId.hashCode()) * 31) + this.date) * 31) + this.answers.hashCode()) * 31;
        Integer num = this.adId;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "LeadFormsLead(leadId=" + this.leadId + ", userId=" + this.userId + ", date=" + this.date + ", answers=" + this.answers + ", adId=" + this.adId + ")";
    }

    public /* synthetic */ LeadFormsLead(int i11, UserId userId, int i12, List list, Integer num, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, userId, i12, list, (i13 & 16) != 0 ? null : num);
    }
}
