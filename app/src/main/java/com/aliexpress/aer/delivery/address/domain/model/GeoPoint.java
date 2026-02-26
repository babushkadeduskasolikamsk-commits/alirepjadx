package com.aliexpress.aer.delivery.address.domain.model;

import com.aliexpress.aer.delivery.address.domain.model.Location;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p780yg.AbstractC23211a;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/domain/model/GeoPoint;", "Lcom/aliexpress/aer/delivery/address/domain/model/Location;", "latitude", "", "longitude", "<init>", "(DD)V", "getLatitude", "()D", "getLongitude", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class GeoPoint implements Location {
    private final double latitude;
    private final double longitude;

    public GeoPoint(double d11, double d12) {
        this.latitude = d11;
        this.longitude = d12;
    }

    public static /* synthetic */ GeoPoint copy$default(GeoPoint geoPoint, double d11, double d12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            d11 = geoPoint.latitude;
        }
        if ((i11 & 2) != 0) {
            d12 = geoPoint.longitude;
        }
        return geoPoint.copy(d11, d12);
    }

    /* renamed from: component1, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* renamed from: component2, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    @NotNull
    public final GeoPoint copy(double latitude, double longitude) {
        return new GeoPoint(latitude, longitude);
    }

    @Override // com.aliexpress.aer.delivery.address.domain.model.Location
    public double distanceInMetersTo(@NotNull Location location) {
        return Location.DefaultImpls.distanceInMetersTo(this, location);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeoPoint)) {
            return false;
        }
        GeoPoint geoPoint = (GeoPoint) other;
        return Double.compare(this.latitude, geoPoint.latitude) == 0 && Double.compare(this.longitude, geoPoint.longitude) == 0;
    }

    @Override // com.aliexpress.aer.delivery.address.domain.model.Location
    public double getLatitude() {
        return this.latitude;
    }

    @Override // com.aliexpress.aer.delivery.address.domain.model.Location
    public double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        return (AbstractC23211a.m73543a(this.latitude) * 31) + AbstractC23211a.m73543a(this.longitude);
    }

    @NotNull
    public String toString() {
        return "GeoPoint(latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
    }
}
