package com.p130vk.sdk.api.owner.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m57991d2 = {"Lcom/vk/sdk/api/owner/dto/OwnerState;", "", "state", "Lcom/vk/sdk/api/owner/dto/OwnerState$State;", "description", "", "(Lcom/vk/sdk/api/owner/dto/OwnerState$State;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getState", "()Lcom/vk/sdk/api/owner/dto/OwnerState$State;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "State", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class OwnerState {

    @SerializedName("description")
    @Nullable
    private final String description;

    @SerializedName("state")
    @Nullable
    private final State state;

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m57991d2 = {"Lcom/vk/sdk/api/owner/dto/OwnerState$State;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "BANNED", "ADULT", "HIDDEN", "DELETED", "BLACKLISTED", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public enum State {
        BANNED(1),
        ADULT(2),
        HIDDEN(3),
        DELETED(4),
        BLACKLISTED(5);

        private final int value;

        State(int i11) {
            this.value = i11;
        }

        public final int getValue() {
            return this.value;
        }
    }

    public OwnerState() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ OwnerState copy$default(OwnerState ownerState, State state, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            state = ownerState.state;
        }
        if ((i11 & 2) != 0) {
            str = ownerState.description;
        }
        return ownerState.copy(state, str);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final State getState() {
        return this.state;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final OwnerState copy(@Nullable State state, @Nullable String description) {
        return new OwnerState(state, description);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OwnerState)) {
            return false;
        }
        OwnerState ownerState = (OwnerState) other;
        return this.state == ownerState.state && Intrinsics.areEqual(this.description, ownerState.description);
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final State getState() {
        return this.state;
    }

    public int hashCode() {
        State state = this.state;
        int iHashCode = (state == null ? 0 : state.hashCode()) * 31;
        String str = this.description;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OwnerState(state=" + this.state + ", description=" + this.description + ")";
    }

    public OwnerState(@Nullable State state, @Nullable String str) {
        this.state = state;
        this.description = str;
    }

    public /* synthetic */ OwnerState(State state, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : state, (i11 & 2) != 0 ? null : str);
    }
}
