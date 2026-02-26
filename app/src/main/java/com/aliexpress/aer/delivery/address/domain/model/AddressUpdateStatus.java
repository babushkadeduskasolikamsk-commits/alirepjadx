package com.aliexpress.aer.delivery.address.domain.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/domain/model/AddressUpdateStatus;", "", "addressId", "", "provinceCode", "cityCode", "<init>", "(JJJ)V", "getAddressId", "()J", "getProvinceCode", "getCityCode", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AddressUpdateStatus {
    private final long addressId;
    private final long cityCode;
    private final long provinceCode;

    public AddressUpdateStatus(long j11, long j12, long j13) {
        this.addressId = j11;
        this.provinceCode = j12;
        this.cityCode = j13;
    }

    public static /* synthetic */ AddressUpdateStatus copy$default(AddressUpdateStatus addressUpdateStatus, long j11, long j12, long j13, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = addressUpdateStatus.addressId;
        }
        long j14 = j11;
        if ((i11 & 2) != 0) {
            j12 = addressUpdateStatus.provinceCode;
        }
        long j15 = j12;
        if ((i11 & 4) != 0) {
            j13 = addressUpdateStatus.cityCode;
        }
        return addressUpdateStatus.copy(j14, j15, j13);
    }

    /* renamed from: component1, reason: from getter */
    public final long getAddressId() {
        return this.addressId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getProvinceCode() {
        return this.provinceCode;
    }

    /* renamed from: component3, reason: from getter */
    public final long getCityCode() {
        return this.cityCode;
    }

    @NotNull
    public final AddressUpdateStatus copy(long addressId, long provinceCode, long cityCode) {
        return new AddressUpdateStatus(addressId, provinceCode, cityCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressUpdateStatus)) {
            return false;
        }
        AddressUpdateStatus addressUpdateStatus = (AddressUpdateStatus) other;
        return this.addressId == addressUpdateStatus.addressId && this.provinceCode == addressUpdateStatus.provinceCode && this.cityCode == addressUpdateStatus.cityCode;
    }

    public final long getAddressId() {
        return this.addressId;
    }

    public final long getCityCode() {
        return this.cityCode;
    }

    public final long getProvinceCode() {
        return this.provinceCode;
    }

    public int hashCode() {
        return (((AbstractC0051k.m126a(this.addressId) * 31) + AbstractC0051k.m126a(this.provinceCode)) * 31) + AbstractC0051k.m126a(this.cityCode);
    }

    @NotNull
    public String toString() {
        return "AddressUpdateStatus(addressId=" + this.addressId + ", provinceCode=" + this.provinceCode + ", cityCode=" + this.cityCode + ")";
    }
}
