package com.p130vk.sdk.api.messages.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJF\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000b¨\u0006 "}, m57991d2 = {"Lcom/vk/sdk/api/messages/dto/MessagesPushSettings;", "", "disabledForever", "", "noSound", "disabledUntil", "", "disabledMentions", "disabledMassMentions", "(ZZLjava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getDisabledForever", "()Z", "getDisabledMassMentions", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDisabledMentions", "getDisabledUntil", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNoSound", "component1", "component2", "component3", "component4", "component5", "copy", "(ZZLjava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/vk/sdk/api/messages/dto/MessagesPushSettings;", "equals", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MessagesPushSettings {

    @SerializedName("disabled_forever")
    private final boolean disabledForever;

    @SerializedName("disabled_mass_mentions")
    @Nullable
    private final Boolean disabledMassMentions;

    @SerializedName("disabled_mentions")
    @Nullable
    private final Boolean disabledMentions;

    @SerializedName("disabled_until")
    @Nullable
    private final Integer disabledUntil;

    @SerializedName("no_sound")
    private final boolean noSound;

    public MessagesPushSettings(boolean z11, boolean z12, @Nullable Integer num, @Nullable Boolean bool, @Nullable Boolean bool2) {
        this.disabledForever = z11;
        this.noSound = z12;
        this.disabledUntil = num;
        this.disabledMentions = bool;
        this.disabledMassMentions = bool2;
    }

    public static /* synthetic */ MessagesPushSettings copy$default(MessagesPushSettings messagesPushSettings, boolean z11, boolean z12, Integer num, Boolean bool, Boolean bool2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = messagesPushSettings.disabledForever;
        }
        if ((i11 & 2) != 0) {
            z12 = messagesPushSettings.noSound;
        }
        if ((i11 & 4) != 0) {
            num = messagesPushSettings.disabledUntil;
        }
        if ((i11 & 8) != 0) {
            bool = messagesPushSettings.disabledMentions;
        }
        if ((i11 & 16) != 0) {
            bool2 = messagesPushSettings.disabledMassMentions;
        }
        Boolean bool3 = bool2;
        Integer num2 = num;
        return messagesPushSettings.copy(z11, z12, num2, bool, bool3);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getDisabledForever() {
        return this.disabledForever;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getNoSound() {
        return this.noSound;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getDisabledUntil() {
        return this.disabledUntil;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Boolean getDisabledMentions() {
        return this.disabledMentions;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Boolean getDisabledMassMentions() {
        return this.disabledMassMentions;
    }

    @NotNull
    public final MessagesPushSettings copy(boolean disabledForever, boolean noSound, @Nullable Integer disabledUntil, @Nullable Boolean disabledMentions, @Nullable Boolean disabledMassMentions) {
        return new MessagesPushSettings(disabledForever, noSound, disabledUntil, disabledMentions, disabledMassMentions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagesPushSettings)) {
            return false;
        }
        MessagesPushSettings messagesPushSettings = (MessagesPushSettings) other;
        return this.disabledForever == messagesPushSettings.disabledForever && this.noSound == messagesPushSettings.noSound && Intrinsics.areEqual(this.disabledUntil, messagesPushSettings.disabledUntil) && Intrinsics.areEqual(this.disabledMentions, messagesPushSettings.disabledMentions) && Intrinsics.areEqual(this.disabledMassMentions, messagesPushSettings.disabledMassMentions);
    }

    public final boolean getDisabledForever() {
        return this.disabledForever;
    }

    @Nullable
    public final Boolean getDisabledMassMentions() {
        return this.disabledMassMentions;
    }

    @Nullable
    public final Boolean getDisabledMentions() {
        return this.disabledMentions;
    }

    @Nullable
    public final Integer getDisabledUntil() {
        return this.disabledUntil;
    }

    public final boolean getNoSound() {
        return this.noSound;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public int hashCode() {
        boolean z11 = this.disabledForever;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        boolean z12 = this.noSound;
        int i12 = (i11 + (z12 ? 1 : z12 ? 1 : 0)) * 31;
        Integer num = this.disabledUntil;
        int iHashCode = (i12 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.disabledMentions;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.disabledMassMentions;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessagesPushSettings(disabledForever=" + this.disabledForever + ", noSound=" + this.noSound + ", disabledUntil=" + this.disabledUntil + ", disabledMentions=" + this.disabledMentions + ", disabledMassMentions=" + this.disabledMassMentions + ")";
    }

    public /* synthetic */ MessagesPushSettings(boolean z11, boolean z12, Integer num, Boolean bool, Boolean bool2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, z12, (i11 & 4) != 0 ? null : num, (i11 & 8) != 0 ? null : bool, (i11 & 16) != 0 ? null : bool2);
    }
}
