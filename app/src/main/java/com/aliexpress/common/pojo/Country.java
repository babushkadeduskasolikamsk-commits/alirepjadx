package com.aliexpress.common.pojo;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public class Country implements Parcelable {
    public static final Parcelable.Creator<Country> CREATOR = new Parcelable.Creator<Country>() { // from class: com.aliexpress.common.pojo.Country.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Country createFromParcel(Parcel parcel) {
            return new Country(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Country[] newArray(int i11) {
            return new Country[i11];
        }
    };

    /* renamed from: c */
    public String f23979c;
    public int countryFlagRes;

    /* renamed from: n */
    public String f23980n;

    public Country() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getC() {
        return this.f23979c;
    }

    public int getCountryFlagRes() {
        return this.countryFlagRes;
    }

    public String getN() {
        return this.f23980n;
    }

    public void setC(String str) {
        this.f23979c = str;
    }

    public void setCountryFlagRes(int i11) {
        this.countryFlagRes = i11;
    }

    public void setN(String str) {
        this.f23980n = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f23980n);
        parcel.writeString(this.f23979c);
        parcel.writeInt(this.countryFlagRes);
    }

    public Country(Parcel parcel) {
        this.f23980n = parcel.readString();
        this.f23979c = parcel.readString();
        this.countryFlagRes = parcel.readInt();
    }
}
