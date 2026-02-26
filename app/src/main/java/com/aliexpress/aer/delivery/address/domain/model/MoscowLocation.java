package com.aliexpress.aer.delivery.address.domain.model;

import com.aliexpress.aer.delivery.address.domain.model.Location;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u000b"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/domain/model/MoscowLocation;", "Lcom/aliexpress/aer/delivery/address/domain/model/Location;", "<init>", "()V", "latitude", "", "getLatitude", "()D", "longitude", "getLongitude", "Companion", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class MoscowLocation implements Location {
    private static final double MOSCOW_LATITUDE = 55.752463d;
    private static final double MOSCOW_LONGITUDE = 37.623151d;
    private final double latitude = MOSCOW_LATITUDE;
    private final double longitude = MOSCOW_LONGITUDE;

    @Override // com.aliexpress.aer.delivery.address.domain.model.Location
    public double distanceInMetersTo(@NotNull Location location) {
        return Location.DefaultImpls.distanceInMetersTo(this, location);
    }

    @Override // com.aliexpress.aer.delivery.address.domain.model.Location
    public double getLatitude() {
        return this.latitude;
    }

    @Override // com.aliexpress.aer.delivery.address.domain.model.Location
    public double getLongitude() {
        return this.longitude;
    }
}
