package com.p130vk.sdk.api.account.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.base.dto.BaseBoolInt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J>\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, m57991d2 = {"Lcom/vk/sdk/api/account/dto/AccountPushSettings;", "", "disabled", "Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "disabledUntil", "", "settings", "Lcom/vk/sdk/api/account/dto/AccountPushParams;", "conversations", "Lcom/vk/sdk/api/account/dto/AccountPushConversations;", "(Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/Integer;Lcom/vk/sdk/api/account/dto/AccountPushParams;Lcom/vk/sdk/api/account/dto/AccountPushConversations;)V", "getConversations", "()Lcom/vk/sdk/api/account/dto/AccountPushConversations;", "getDisabled", "()Lcom/vk/sdk/api/base/dto/BaseBoolInt;", "getDisabledUntil", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSettings", "()Lcom/vk/sdk/api/account/dto/AccountPushParams;", "component1", "component2", "component3", "component4", "copy", "(Lcom/vk/sdk/api/base/dto/BaseBoolInt;Ljava/lang/Integer;Lcom/vk/sdk/api/account/dto/AccountPushParams;Lcom/vk/sdk/api/account/dto/AccountPushConversations;)Lcom/vk/sdk/api/account/dto/AccountPushSettings;", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AccountPushSettings {

    @SerializedName("conversations")
    @Nullable
    private final AccountPushConversations conversations;

    @SerializedName("disabled")
    @Nullable
    private final BaseBoolInt disabled;

    @SerializedName("disabled_until")
    @Nullable
    private final Integer disabledUntil;

    @SerializedName("settings")
    @Nullable
    private final AccountPushParams settings;

    public AccountPushSettings() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ AccountPushSettings copy$default(AccountPushSettings accountPushSettings, BaseBoolInt baseBoolInt, Integer num, AccountPushParams accountPushParams, AccountPushConversations accountPushConversations, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            baseBoolInt = accountPushSettings.disabled;
        }
        if ((i11 & 2) != 0) {
            num = accountPushSettings.disabledUntil;
        }
        if ((i11 & 4) != 0) {
            accountPushParams = accountPushSettings.settings;
        }
        if ((i11 & 8) != 0) {
            accountPushConversations = accountPushSettings.conversations;
        }
        return accountPushSettings.copy(baseBoolInt, num, accountPushParams, accountPushConversations);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final BaseBoolInt getDisabled() {
        return this.disabled;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getDisabledUntil() {
        return this.disabledUntil;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final AccountPushParams getSettings() {
        return this.settings;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final AccountPushConversations getConversations() {
        return this.conversations;
    }

    @NotNull
    public final AccountPushSettings copy(@Nullable BaseBoolInt disabled, @Nullable Integer disabledUntil, @Nullable AccountPushParams settings, @Nullable AccountPushConversations conversations) {
        return new AccountPushSettings(disabled, disabledUntil, settings, conversations);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountPushSettings)) {
            return false;
        }
        AccountPushSettings accountPushSettings = (AccountPushSettings) other;
        return this.disabled == accountPushSettings.disabled && Intrinsics.areEqual(this.disabledUntil, accountPushSettings.disabledUntil) && Intrinsics.areEqual(this.settings, accountPushSettings.settings) && Intrinsics.areEqual(this.conversations, accountPushSettings.conversations);
    }

    @Nullable
    public final AccountPushConversations getConversations() {
        return this.conversations;
    }

    @Nullable
    public final BaseBoolInt getDisabled() {
        return this.disabled;
    }

    @Nullable
    public final Integer getDisabledUntil() {
        return this.disabledUntil;
    }

    @Nullable
    public final AccountPushParams getSettings() {
        return this.settings;
    }

    public int hashCode() {
        BaseBoolInt baseBoolInt = this.disabled;
        int iHashCode = (baseBoolInt == null ? 0 : baseBoolInt.hashCode()) * 31;
        Integer num = this.disabledUntil;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        AccountPushParams accountPushParams = this.settings;
        int iHashCode3 = (iHashCode2 + (accountPushParams == null ? 0 : accountPushParams.hashCode())) * 31;
        AccountPushConversations accountPushConversations = this.conversations;
        return iHashCode3 + (accountPushConversations != null ? accountPushConversations.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AccountPushSettings(disabled=" + this.disabled + ", disabledUntil=" + this.disabledUntil + ", settings=" + this.settings + ", conversations=" + this.conversations + ")";
    }

    public AccountPushSettings(@Nullable BaseBoolInt baseBoolInt, @Nullable Integer num, @Nullable AccountPushParams accountPushParams, @Nullable AccountPushConversations accountPushConversations) {
        this.disabled = baseBoolInt;
        this.disabledUntil = num;
        this.settings = accountPushParams;
        this.conversations = accountPushConversations;
    }

    public /* synthetic */ AccountPushSettings(BaseBoolInt baseBoolInt, Integer num, AccountPushParams accountPushParams, AccountPushConversations accountPushConversations, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : baseBoolInt, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : accountPushParams, (i11 & 8) != 0 ? null : accountPushConversations);
    }
}
