package com.aliexpress.aer.delivery.address.data.model;

import com.aliexpress.aer.delivery.address.data.model.CreatePartialAddressLightResponse;
import com.aliexpress.aer.delivery.address.domain.model.City;
import com.aliexpress.aer.delivery.address.domain.model.PartialAddress;
import com.aliexpress.aer.delivery.address.domain.model.Region;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m57991d2 = {"toPartialsAddress", "Lcom/aliexpress/aer/delivery/address/domain/model/PartialAddress;", "Lcom/aliexpress/aer/delivery/address/data/model/CreatePartialAddressLightResponse$Data;", "module-delivery-address_release"}, m57992k = 2, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class CreatePartialAddressLightResponseKt {
    @NotNull
    public static final PartialAddress toPartialsAddress(@NotNull CreatePartialAddressLightResponse.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        return new PartialAddress(data.getAddressId(), data.getCountryCode(), data.getStateCode() != null ? new Region(data.getStateCode(), data.getStateName()) : null, data.getCityCode() != null ? new City(data.getCityCode(), data.getCityName()) : null);
    }
}
