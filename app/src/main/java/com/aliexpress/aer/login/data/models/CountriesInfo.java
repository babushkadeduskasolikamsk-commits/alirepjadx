package com.aliexpress.aer.login.data.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.paging.AbstractC2394o;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@Parcelize
@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001dB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000fJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/CountriesInfo;", "Landroid/os/Parcelable;", "", "Lcom/aliexpress/aer/login/data/models/CountriesInfo$CountryInfo;", "countries", "<init>", "(Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getCountries", "()Ljava/util/List;", "CountryInfo", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CountriesInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CountriesInfo> CREATOR = new C5655a();

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List countries;

    @Parcelize
    @Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0014J\u001a\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u0016R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b\t\u0010)\"\u0004\b*\u0010+¨\u0006,"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/CountriesInfo$CountryInfo;", "Landroid/os/Parcelable;", "", "countryCode", "phoneCode", "inputPhoneMask", "countryName", "countryIcon", "", "isSelected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getCountryCode", "b", "getPhoneCode", "c", "getInputPhoneMask", "d", "getCountryName", "e", "getCountryIcon", "f", "Z", "()Z", "setSelected", "(Z)V", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class CountryInfo implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<CountryInfo> CREATOR = new C5654a();

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String countryCode;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String phoneCode;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String inputPhoneMask;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String countryName;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String countryIcon;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public boolean isSelected;

        /* renamed from: com.aliexpress.aer.login.data.models.CountriesInfo$CountryInfo$a */
        public static final class C5654a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CountryInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new CountryInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CountryInfo[] newArray(int i11) {
                return new CountryInfo[i11];
            }
        }

        public CountryInfo(String countryCode, String phoneCode, String inputPhoneMask, String countryName, String countryIcon, boolean z11) {
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(phoneCode, "phoneCode");
            Intrinsics.checkNotNullParameter(inputPhoneMask, "inputPhoneMask");
            Intrinsics.checkNotNullParameter(countryName, "countryName");
            Intrinsics.checkNotNullParameter(countryIcon, "countryIcon");
            this.countryCode = countryCode;
            this.phoneCode = phoneCode;
            this.inputPhoneMask = inputPhoneMask;
            this.countryName = countryName;
            this.countryIcon = countryIcon;
            this.isSelected = z11;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CountryInfo)) {
                return false;
            }
            CountryInfo countryInfo = (CountryInfo) other;
            return Intrinsics.areEqual(this.countryCode, countryInfo.countryCode) && Intrinsics.areEqual(this.phoneCode, countryInfo.phoneCode) && Intrinsics.areEqual(this.inputPhoneMask, countryInfo.inputPhoneMask) && Intrinsics.areEqual(this.countryName, countryInfo.countryName) && Intrinsics.areEqual(this.countryIcon, countryInfo.countryIcon) && this.isSelected == countryInfo.isSelected;
        }

        public int hashCode() {
            return (((((((((this.countryCode.hashCode() * 31) + this.phoneCode.hashCode()) * 31) + this.inputPhoneMask.hashCode()) * 31) + this.countryName.hashCode()) * 31) + this.countryIcon.hashCode()) * 31) + AbstractC2394o.m11299a(this.isSelected);
        }

        public String toString() {
            return "CountryInfo(countryCode=" + this.countryCode + ", phoneCode=" + this.phoneCode + ", inputPhoneMask=" + this.inputPhoneMask + ", countryName=" + this.countryName + ", countryIcon=" + this.countryIcon + ", isSelected=" + this.isSelected + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.countryCode);
            dest.writeString(this.phoneCode);
            dest.writeString(this.inputPhoneMask);
            dest.writeString(this.countryName);
            dest.writeString(this.countryIcon);
            dest.writeInt(this.isSelected ? 1 : 0);
        }
    }

    /* renamed from: com.aliexpress.aer.login.data.models.CountriesInfo$a */
    public static final class C5655a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CountriesInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList.add(CountryInfo.CREATOR.createFromParcel(parcel));
            }
            return new CountriesInfo(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CountriesInfo[] newArray(int i11) {
            return new CountriesInfo[i11];
        }
    }

    public CountriesInfo(List countries) {
        Intrinsics.checkNotNullParameter(countries, "countries");
        this.countries = countries;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CountriesInfo) && Intrinsics.areEqual(this.countries, ((CountriesInfo) other).countries);
    }

    public int hashCode() {
        return this.countries.hashCode();
    }

    public String toString() {
        return "CountriesInfo(countries=" + this.countries + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List list = this.countries;
        dest.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((CountryInfo) it.next()).writeToParcel(dest, flags);
        }
    }
}
