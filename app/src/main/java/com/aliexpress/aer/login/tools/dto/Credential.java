package com.aliexpress.aer.login.tools.dto;

import android.os.Parcel;
import android.os.Parcelable;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/dto/Credential;", "Landroid/os/Parcelable;", "credential", "", "<init>", "(Ljava/lang/String;)V", "getCredential", "()Ljava/lang/String;", "Phone", "Email", "Lcom/aliexpress/aer/login/tools/dto/Credential$Email;", "Lcom/aliexpress/aer/login/tools/dto/Credential$Phone;", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public abstract class Credential implements Parcelable {

    @NotNull
    private final String credential;

    @Parcelize
    @Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/dto/Credential$Email;", "Lcom/aliexpress/aer/login/tools/dto/Credential;", "address", "", "password", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAddress", "()Ljava/lang/String;", "getPassword", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", Constants.KEY_FLAGS, "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Email extends Credential {

        @NotNull
        public static final Parcelable.Creator<Email> CREATOR = new Creator();

        @NotNull
        private final String address;

        @NotNull
        private final String password;

        @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final class Creator implements Parcelable.Creator<Email> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Email createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Email(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Email[] newArray(int i11) {
                return new Email[i11];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Email(@NotNull String address, @NotNull String password) {
            super(address, null);
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(password, "password");
            this.address = address;
            this.password = password;
        }

        public static /* synthetic */ Email copy$default(Email email, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = email.address;
            }
            if ((i11 & 2) != 0) {
                str2 = email.password;
            }
            return email.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getAddress() {
            return this.address;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        @NotNull
        public final Email copy(@NotNull String address, @NotNull String password) {
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(password, "password");
            return new Email(address, password);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Email)) {
                return false;
            }
            Email email = (Email) other;
            return Intrinsics.areEqual(this.address, email.address) && Intrinsics.areEqual(this.password, email.password);
        }

        @NotNull
        public final String getAddress() {
            return this.address;
        }

        @NotNull
        public final String getPassword() {
            return this.password;
        }

        public int hashCode() {
            return (this.address.hashCode() * 31) + this.password.hashCode();
        }

        @NotNull
        public String toString() {
            return "Email(address=" + this.address + ", password=" + this.password + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.address);
            dest.writeString(this.password);
        }
    }

    @Parcelize
    @Metadata(m57990d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001 B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\r\u0010\u0011\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J!\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\r\u001a\u00060\u0005j\u0002`\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\f¨\u0006!"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/dto/Credential$Phone;", "Lcom/aliexpress/aer/login/tools/dto/Credential;", "phoneInfo", "Lcom/aliexpress/aer/login/tools/dto/Credential$Phone$PhoneInfo;", "formattedPhone", "", "Lcom/aliexpress/aer/login/tools/FormattedPhone;", "<init>", "(Lcom/aliexpress/aer/login/tools/dto/Credential$Phone$PhoneInfo;Ljava/lang/String;)V", "getPhoneInfo", "()Lcom/aliexpress/aer/login/tools/dto/Credential$Phone$PhoneInfo;", "getFormattedPhone", "()Ljava/lang/String;", "unformattedPhone", "Lcom/aliexpress/aer/login/tools/UnformattedPhone;", "getUnformattedPhone", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", Constants.KEY_FLAGS, "PhoneInfo", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Phone extends Credential {

        @NotNull
        public static final Parcelable.Creator<Phone> CREATOR = new Creator();

        @NotNull
        private final String formattedPhone;

        @NotNull
        private final PhoneInfo phoneInfo;

        @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final class Creator implements Parcelable.Creator<Phone> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Phone createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Phone(PhoneInfo.CREATOR.createFromParcel(parcel), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Phone[] newArray(int i11) {
                return new Phone[i11];
            }
        }

        @Parcelize
        @Metadata(m57990d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0006¢\u0006\u0004\b\u0007\u0010\bJ\n\u0010\f\u001a\u00060\u0003j\u0002`\rJ\r\u0010\u000e\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\r\u0010\u000f\u001a\u00060\u0003j\u0002`\u0006HÆ\u0003J%\u0010\u0010\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\f\b\u0002\u0010\u0005\u001a\u00060\u0003j\u0002`\u0006HÆ\u0001J\u0006\u0010\u0011\u001a\u00020\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0012R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0005\u001a\u00060\u0003j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u001e"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/dto/Credential$Phone$PhoneInfo;", "Landroid/os/Parcelable;", "countryCode", "", "Lcom/aliexpress/aer/login/tools/CountryNumber;", "phoneNumber", "Lcom/aliexpress/aer/login/tools/PhoneNumber;", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCountryCode", "()Ljava/lang/String;", "getPhoneNumber", "getUnformattedPhone", "Lcom/aliexpress/aer/login/tools/UnformattedPhone;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", Constants.KEY_FLAGS, "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class PhoneInfo implements Parcelable {

            @NotNull
            public static final Parcelable.Creator<PhoneInfo> CREATOR = new Creator();

            @NotNull
            private final String countryCode;

            @NotNull
            private final String phoneNumber;

            @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
            public static final class Creator implements Parcelable.Creator<PhoneInfo> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PhoneInfo createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new PhoneInfo(parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PhoneInfo[] newArray(int i11) {
                    return new PhoneInfo[i11];
                }
            }

            public PhoneInfo(@NotNull String countryCode, @NotNull String phoneNumber) {
                Intrinsics.checkNotNullParameter(countryCode, "countryCode");
                Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
                this.countryCode = countryCode;
                this.phoneNumber = phoneNumber;
            }

            public static /* synthetic */ PhoneInfo copy$default(PhoneInfo phoneInfo, String str, String str2, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    str = phoneInfo.countryCode;
                }
                if ((i11 & 2) != 0) {
                    str2 = phoneInfo.phoneNumber;
                }
                return phoneInfo.copy(str, str2);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final String getCountryCode() {
                return this.countryCode;
            }

            @NotNull
            /* renamed from: component2, reason: from getter */
            public final String getPhoneNumber() {
                return this.phoneNumber;
            }

            @NotNull
            public final PhoneInfo copy(@NotNull String countryCode, @NotNull String phoneNumber) {
                Intrinsics.checkNotNullParameter(countryCode, "countryCode");
                Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
                return new PhoneInfo(countryCode, phoneNumber);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PhoneInfo)) {
                    return false;
                }
                PhoneInfo phoneInfo = (PhoneInfo) other;
                return Intrinsics.areEqual(this.countryCode, phoneInfo.countryCode) && Intrinsics.areEqual(this.phoneNumber, phoneInfo.phoneNumber);
            }

            @NotNull
            public final String getCountryCode() {
                return this.countryCode;
            }

            @NotNull
            public final String getPhoneNumber() {
                return this.phoneNumber;
            }

            @NotNull
            public final String getUnformattedPhone() {
                return this.countryCode + this.phoneNumber;
            }

            public int hashCode() {
                return (this.countryCode.hashCode() * 31) + this.phoneNumber.hashCode();
            }

            @NotNull
            public String toString() {
                return "PhoneInfo(countryCode=" + this.countryCode + ", phoneNumber=" + this.phoneNumber + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.countryCode);
                dest.writeString(this.phoneNumber);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Phone(@NotNull PhoneInfo phoneInfo, @NotNull String formattedPhone) {
            super(formattedPhone, null);
            Intrinsics.checkNotNullParameter(phoneInfo, "phoneInfo");
            Intrinsics.checkNotNullParameter(formattedPhone, "formattedPhone");
            this.phoneInfo = phoneInfo;
            this.formattedPhone = formattedPhone;
        }

        public static /* synthetic */ Phone copy$default(Phone phone, PhoneInfo phoneInfo, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                phoneInfo = phone.phoneInfo;
            }
            if ((i11 & 2) != 0) {
                str = phone.formattedPhone;
            }
            return phone.copy(phoneInfo, str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final PhoneInfo getPhoneInfo() {
            return this.phoneInfo;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getFormattedPhone() {
            return this.formattedPhone;
        }

        @NotNull
        public final Phone copy(@NotNull PhoneInfo phoneInfo, @NotNull String formattedPhone) {
            Intrinsics.checkNotNullParameter(phoneInfo, "phoneInfo");
            Intrinsics.checkNotNullParameter(formattedPhone, "formattedPhone");
            return new Phone(phoneInfo, formattedPhone);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Phone)) {
                return false;
            }
            Phone phone = (Phone) other;
            return Intrinsics.areEqual(this.phoneInfo, phone.phoneInfo) && Intrinsics.areEqual(this.formattedPhone, phone.formattedPhone);
        }

        @NotNull
        public final String getFormattedPhone() {
            return this.formattedPhone;
        }

        @NotNull
        public final PhoneInfo getPhoneInfo() {
            return this.phoneInfo;
        }

        @NotNull
        public final String getUnformattedPhone() {
            return this.phoneInfo.getUnformattedPhone();
        }

        public int hashCode() {
            return (this.phoneInfo.hashCode() * 31) + this.formattedPhone.hashCode();
        }

        @NotNull
        public String toString() {
            return "Phone(phoneInfo=" + this.phoneInfo + ", formattedPhone=" + this.formattedPhone + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.phoneInfo.writeToParcel(dest, flags);
            dest.writeString(this.formattedPhone);
        }
    }

    public /* synthetic */ Credential(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getCredential() {
        return this.credential;
    }

    private Credential(String str) {
        this.credential = str;
    }
}
