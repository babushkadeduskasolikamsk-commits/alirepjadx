package com.aliexpress.aer.webview.data.pojo;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p780yg.AbstractC23211a;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0007\u0010\u000bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001b"}, m57991d2 = {"Lcom/aliexpress/aer/webview/data/pojo/Location;", "", "accuracy", "", "latitude", "", "longitude", "<init>", "(IDD)V", "androidLocation", "Landroid/location/Location;", "(Landroid/location/Location;)V", "getAccuracy", "()I", "getLatitude", "()D", "getLongitude", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Location {
    private final int accuracy;
    private final double latitude;
    private final double longitude;

    public Location(int i11, double d11, double d12) {
        this.accuracy = i11;
        this.latitude = d11;
        this.longitude = d12;
    }

    public static /* synthetic */ Location copy$default(Location location, int i11, double d11, double d12, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = location.accuracy;
        }
        if ((i12 & 2) != 0) {
            d11 = location.latitude;
        }
        if ((i12 & 4) != 0) {
            d12 = location.longitude;
        }
        return location.copy(i11, d11, d12);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAccuracy() {
        return this.accuracy;
    }

    /* renamed from: component2, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* renamed from: component3, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    @NotNull
    public final Location copy(int accuracy, double latitude, double longitude) {
        return new Location(accuracy, latitude, longitude);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Location)) {
            return false;
        }
        Location location = (Location) other;
        return this.accuracy == location.accuracy && Double.compare(this.latitude, location.latitude) == 0 && Double.compare(this.longitude, location.longitude) == 0;
    }

    public final int getAccuracy() {
        return this.accuracy;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        return (((this.accuracy * 31) + AbstractC23211a.m73543a(this.latitude)) * 31) + AbstractC23211a.m73543a(this.longitude);
    }

    @NotNull
    public String toString() {
        return "Location(accuracy=" + this.accuracy + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Location(@NotNull android.location.Location androidLocation) {
        this(MathKt.roundToInt(androidLocation.getAccuracy()), androidLocation.getLatitude(), androidLocation.getLongitude());
        Intrinsics.checkNotNullParameter(androidLocation, "androidLocation");
    }
}
