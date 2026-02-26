package com.aliexpress.framework.pojo;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class MailingAddress implements Serializable, Parcelable {
    public static final String ADDRESS_TYPE_NORMAL = "residential";
    public static final String ADDRESS_TYPE_SELF_PICK_UP = "self_pick_up";
    public static final Parcelable.Creator<MailingAddress> CREATOR = new Parcelable.Creator<MailingAddress>() { // from class: com.aliexpress.framework.pojo.MailingAddress.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MailingAddress createFromParcel(Parcel parcel) {
            return new MailingAddress(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MailingAddress[] newArray(int i11) {
            return new MailingAddress[i11];
        }
    };
    public static final String NEED_UPDATE_CITY = "city";
    public static final String NEED_UPDATE_PROVINCE = "province";
    public static final String TARGET_LANG_EN = "en_US";
    public static final String TARGET_LANG_RU = "ru_RU";
    public String address;
    public String address2;
    public String addressType;
    public String birthday;
    public String city;
    public String cityCode;
    public String contactPerson;
    public String country;
    public String cpf;
    public String encryptCpf;
    public String errorFieldName;
    public String errorMsg;
    public String faxArea;
    public String faxCountry;
    public String faxNumber;
    public String googlePlaceId;
    public boolean hasPassportInfo;

    /* renamed from: id */
    public long f24514id;
    public String idNumber;
    public boolean isDefault;
    public boolean isForeigner;
    public double latitude;
    public String locale;
    public double longitude;
    public String mobileNo;
    public boolean needToForceUpdate;
    public boolean needUpdate;
    public String passportDate;
    public String passportName;
    public String passportNo;
    public String passportOrganization;
    public String phone;
    public String phoneArea;
    public String phoneCountry;
    public String phoneNumber;
    public String province;
    public String provinceCode;
    public String taxNumber;
    public String type;
    public boolean useLocalAddress;
    public String zip;

    public MailingAddress() {
    }

    private boolean isNull(String str) {
        return str == null || str.trim().length() == 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getFaxString() {
        StringBuilder sb2 = new StringBuilder();
        if (!isNull(this.faxCountry)) {
            sb2.append(this.faxCountry);
            sb2.append("-");
        }
        if (!isNull(this.faxArea)) {
            sb2.append(this.faxArea);
            sb2.append("-");
        }
        if (!isNull(this.faxNumber)) {
            sb2.append(this.faxNumber);
        }
        return sb2.toString();
    }

    public String getPhoneString() {
        StringBuilder sb2 = new StringBuilder();
        if (!isNull(this.phoneCountry)) {
            sb2.append(this.phoneCountry);
            sb2.append("-");
        }
        if (!isNull(this.phoneArea)) {
            sb2.append(this.phoneArea);
            sb2.append("-");
        }
        if (!isNull(this.phoneNumber)) {
            sb2.append(this.phoneNumber);
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.faxArea);
        parcel.writeString(this.faxNumber);
        parcel.writeString(this.zip);
        parcel.writeString(this.phone);
        parcel.writeString(this.faxCountry);
        parcel.writeString(this.address2);
        parcel.writeString(this.type);
        parcel.writeString(this.country);
        parcel.writeString(this.city);
        parcel.writeString(this.cityCode);
        parcel.writeLong(this.f24514id);
        parcel.writeString(this.phoneNumber);
        parcel.writeString(this.address);
        parcel.writeString(this.province);
        parcel.writeString(this.provinceCode);
        parcel.writeString(this.phoneArea);
        parcel.writeString(this.phoneCountry);
        parcel.writeString(this.contactPerson);
        parcel.writeString(this.mobileNo);
        parcel.writeString(this.cpf);
        parcel.writeString(this.encryptCpf);
        parcel.writeString(this.locale);
        parcel.writeByte(this.hasPassportInfo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isForeigner ? (byte) 1 : (byte) 0);
        parcel.writeString(this.birthday);
        parcel.writeString(this.passportName);
        parcel.writeString(this.passportNo);
        parcel.writeString(this.idNumber);
        parcel.writeString(this.passportDate);
        parcel.writeString(this.passportOrganization);
        parcel.writeString(this.googlePlaceId);
        parcel.writeByte(this.needUpdate ? (byte) 1 : (byte) 0);
        parcel.writeString(this.errorFieldName);
        parcel.writeByte(this.isDefault ? (byte) 1 : (byte) 0);
        parcel.writeString(this.addressType);
        parcel.writeDouble(this.latitude);
        parcel.writeDouble(this.longitude);
        parcel.writeByte(this.useLocalAddress ? (byte) 1 : (byte) 0);
    }

    public MailingAddress(Parcel parcel) {
        this.faxArea = parcel.readString();
        this.faxNumber = parcel.readString();
        this.zip = parcel.readString();
        this.phone = parcel.readString();
        this.faxCountry = parcel.readString();
        this.address2 = parcel.readString();
        this.type = parcel.readString();
        this.country = parcel.readString();
        this.city = parcel.readString();
        this.cityCode = parcel.readString();
        this.f24514id = parcel.readLong();
        this.phoneNumber = parcel.readString();
        this.address = parcel.readString();
        this.province = parcel.readString();
        this.provinceCode = parcel.readString();
        this.phoneArea = parcel.readString();
        this.phoneCountry = parcel.readString();
        this.contactPerson = parcel.readString();
        this.mobileNo = parcel.readString();
        this.cpf = parcel.readString();
        this.encryptCpf = parcel.readString();
        this.locale = parcel.readString();
        this.hasPassportInfo = parcel.readByte() != 0;
        this.isForeigner = parcel.readByte() != 0;
        this.passportName = parcel.readString();
        this.passportNo = parcel.readString();
        this.idNumber = parcel.readString();
        this.passportDate = parcel.readString();
        this.birthday = parcel.readString();
        this.passportOrganization = parcel.readString();
        this.googlePlaceId = parcel.readString();
        this.needUpdate = parcel.readByte() != 0;
        this.errorFieldName = parcel.readString();
        this.isDefault = parcel.readByte() != 0;
        this.addressType = parcel.readString();
        this.latitude = parcel.readDouble();
        this.longitude = parcel.readDouble();
        this.useLocalAddress = parcel.readByte() != 0;
    }
}
