package com.aliexpress.aer.core.network.shared.headers;

import androidx.paging.AbstractC2394o;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Entity
@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/shared/headers/NetworkHeader;", "Ljava/io/Serializable;", "name", "", "hostType", "Lcom/aliexpress/aer/core/network/shared/headers/HostType;", "value", "enabled", "", "<init>", "(Ljava/lang/String;Lcom/aliexpress/aer/core/network/shared/headers/HostType;Ljava/lang/String;Z)V", "getName", "()Ljava/lang/String;", "getHostType", "()Lcom/aliexpress/aer/core/network/shared/headers/HostType;", "getValue", "getEnabled", "()Z", "setEnabled", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "core-network-shared_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class NetworkHeader implements Serializable {

    @ColumnInfo
    private boolean enabled;

    @ColumnInfo
    @NotNull
    private final HostType hostType;

    @ColumnInfo
    @NotNull
    private final String name;

    @ColumnInfo
    @NotNull
    private final String value;

    public NetworkHeader(@NotNull String name, @NotNull HostType hostType, @NotNull String value, boolean z11) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(hostType, "hostType");
        Intrinsics.checkNotNullParameter(value, "value");
        this.name = name;
        this.hostType = hostType;
        this.value = value;
        this.enabled = z11;
    }

    public static /* synthetic */ NetworkHeader copy$default(NetworkHeader networkHeader, String str, HostType hostType, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = networkHeader.name;
        }
        if ((i11 & 2) != 0) {
            hostType = networkHeader.hostType;
        }
        if ((i11 & 4) != 0) {
            str2 = networkHeader.value;
        }
        if ((i11 & 8) != 0) {
            z11 = networkHeader.enabled;
        }
        return networkHeader.copy(str, hostType, str2, z11);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final HostType getHostType() {
        return this.hostType;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final NetworkHeader copy(@NotNull String name, @NotNull HostType hostType, @NotNull String value, boolean enabled) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(hostType, "hostType");
        Intrinsics.checkNotNullParameter(value, "value");
        return new NetworkHeader(name, hostType, value, enabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkHeader)) {
            return false;
        }
        NetworkHeader networkHeader = (NetworkHeader) other;
        return Intrinsics.areEqual(this.name, networkHeader.name) && this.hostType == networkHeader.hostType && Intrinsics.areEqual(this.value, networkHeader.value) && this.enabled == networkHeader.enabled;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final HostType getHostType() {
        return this.hostType;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + this.hostType.hashCode()) * 31) + this.value.hashCode()) * 31) + AbstractC2394o.m11299a(this.enabled);
    }

    public final void setEnabled(boolean z11) {
        this.enabled = z11;
    }

    @NotNull
    public String toString() {
        return "NetworkHeader(name=" + this.name + ", hostType=" + this.hostType + ", value=" + this.value + ", enabled=" + this.enabled + ")";
    }
}
