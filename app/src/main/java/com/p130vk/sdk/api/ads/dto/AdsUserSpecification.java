package com.p130vk.sdk.api.ads.dto;

import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010JL\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\nHÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0016\u0010\u0010¨\u0006#"}, m57991d2 = {"Lcom/vk/sdk/api/ads/dto/AdsUserSpecification;", "", "userId", "Lcom/vk/dto/common/id/UserId;", "role", "Lcom/vk/sdk/api/ads/dto/AdsAccessRolePublic;", "grantAccessToAllClients", "", "clientIds", "", "", "viewBudget", "(Lcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/ads/dto/AdsAccessRolePublic;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;)V", "getClientIds", "()Ljava/util/List;", "getGrantAccessToAllClients", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getRole", "()Lcom/vk/sdk/api/ads/dto/AdsAccessRolePublic;", "getUserId", "()Lcom/vk/dto/common/id/UserId;", "getViewBudget", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/vk/dto/common/id/UserId;Lcom/vk/sdk/api/ads/dto/AdsAccessRolePublic;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;)Lcom/vk/sdk/api/ads/dto/AdsUserSpecification;", "equals", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AdsUserSpecification {

    @SerializedName("client_ids")
    @Nullable
    private final List<Integer> clientIds;

    @SerializedName("grant_access_to_all_clients")
    @Nullable
    private final Boolean grantAccessToAllClients;

    @SerializedName("role")
    @NotNull
    private final AdsAccessRolePublic role;

    @SerializedName(InsAccessToken.USER_ID)
    @NotNull
    private final UserId userId;

    @SerializedName("view_budget")
    @Nullable
    private final Boolean viewBudget;

    public AdsUserSpecification(@NotNull UserId userId, @NotNull AdsAccessRolePublic role, @Nullable Boolean bool, @Nullable List<Integer> list, @Nullable Boolean bool2) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(role, "role");
        this.userId = userId;
        this.role = role;
        this.grantAccessToAllClients = bool;
        this.clientIds = list;
        this.viewBudget = bool2;
    }

    public static /* synthetic */ AdsUserSpecification copy$default(AdsUserSpecification adsUserSpecification, UserId userId, AdsAccessRolePublic adsAccessRolePublic, Boolean bool, List list, Boolean bool2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            userId = adsUserSpecification.userId;
        }
        if ((i11 & 2) != 0) {
            adsAccessRolePublic = adsUserSpecification.role;
        }
        if ((i11 & 4) != 0) {
            bool = adsUserSpecification.grantAccessToAllClients;
        }
        if ((i11 & 8) != 0) {
            list = adsUserSpecification.clientIds;
        }
        if ((i11 & 16) != 0) {
            bool2 = adsUserSpecification.viewBudget;
        }
        Boolean bool3 = bool2;
        Boolean bool4 = bool;
        return adsUserSpecification.copy(userId, adsAccessRolePublic, bool4, list, bool3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final UserId getUserId() {
        return this.userId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final AdsAccessRolePublic getRole() {
        return this.role;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Boolean getGrantAccessToAllClients() {
        return this.grantAccessToAllClients;
    }

    @Nullable
    public final List<Integer> component4() {
        return this.clientIds;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Boolean getViewBudget() {
        return this.viewBudget;
    }

    @NotNull
    public final AdsUserSpecification copy(@NotNull UserId userId, @NotNull AdsAccessRolePublic role, @Nullable Boolean grantAccessToAllClients, @Nullable List<Integer> clientIds, @Nullable Boolean viewBudget) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(role, "role");
        return new AdsUserSpecification(userId, role, grantAccessToAllClients, clientIds, viewBudget);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdsUserSpecification)) {
            return false;
        }
        AdsUserSpecification adsUserSpecification = (AdsUserSpecification) other;
        return Intrinsics.areEqual(this.userId, adsUserSpecification.userId) && this.role == adsUserSpecification.role && Intrinsics.areEqual(this.grantAccessToAllClients, adsUserSpecification.grantAccessToAllClients) && Intrinsics.areEqual(this.clientIds, adsUserSpecification.clientIds) && Intrinsics.areEqual(this.viewBudget, adsUserSpecification.viewBudget);
    }

    @Nullable
    public final List<Integer> getClientIds() {
        return this.clientIds;
    }

    @Nullable
    public final Boolean getGrantAccessToAllClients() {
        return this.grantAccessToAllClients;
    }

    @NotNull
    public final AdsAccessRolePublic getRole() {
        return this.role;
    }

    @NotNull
    public final UserId getUserId() {
        return this.userId;
    }

    @Nullable
    public final Boolean getViewBudget() {
        return this.viewBudget;
    }

    public int hashCode() {
        int iHashCode = ((this.userId.hashCode() * 31) + this.role.hashCode()) * 31;
        Boolean bool = this.grantAccessToAllClients;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Integer> list = this.clientIds;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool2 = this.viewBudget;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdsUserSpecification(userId=" + this.userId + ", role=" + this.role + ", grantAccessToAllClients=" + this.grantAccessToAllClients + ", clientIds=" + this.clientIds + ", viewBudget=" + this.viewBudget + ")";
    }

    public /* synthetic */ AdsUserSpecification(UserId userId, AdsAccessRolePublic adsAccessRolePublic, Boolean bool, List list, Boolean bool2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(userId, adsAccessRolePublic, (i11 & 4) != 0 ? null : bool, (i11 & 8) != 0 ? null : list, (i11 & 16) != 0 ? null : bool2);
    }
}
