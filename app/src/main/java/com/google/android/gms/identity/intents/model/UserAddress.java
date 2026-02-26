package com.google.android.gms.identity.intents.model;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public final class UserAddress extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new zzb();

    @SafeParcelable.Field
    private String name;

    @SafeParcelable.Field
    private String zzk;

    @SafeParcelable.Field
    private String zzl;

    @SafeParcelable.Field
    private String zzm;

    @SafeParcelable.Field
    private String zzn;

    @SafeParcelable.Field
    private String zzo;

    @SafeParcelable.Field
    private String zzp;

    @SafeParcelable.Field
    private String zzq;

    @SafeParcelable.Field
    private String zzr;

    @SafeParcelable.Field
    private String zzs;

    @SafeParcelable.Field
    private String zzt;

    @SafeParcelable.Field
    private String zzu;

    @SafeParcelable.Field
    private boolean zzv;

    @SafeParcelable.Field
    private String zzw;

    @SafeParcelable.Field
    private String zzx;

    public UserAddress() {
    }

    public static UserAddress fromIntent(Intent intent) {
        if (intent == null || !intent.hasExtra("com.google.android.gms.identity.intents.EXTRA_ADDRESS")) {
            return null;
        }
        return (UserAddress) intent.getParcelableExtra("com.google.android.gms.identity.intents.EXTRA_ADDRESS");
    }

    public final String getAddress1() {
        return this.zzl;
    }

    public final String getAddress2() {
        return this.zzm;
    }

    public final String getAddress3() {
        return this.zzn;
    }

    public final String getAddress4() {
        return this.zzo;
    }

    public final String getAddress5() {
        return this.zzp;
    }

    public final String getAdministrativeArea() {
        return this.zzq;
    }

    public final String getCompanyName() {
        return this.zzw;
    }

    public final String getCountryCode() {
        return this.zzk;
    }

    public final String getEmailAddress() {
        return this.zzx;
    }

    public final String getLocality() {
        return this.zzr;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPhoneNumber() {
        return this.zzu;
    }

    public final String getPostalCode() {
        return this.zzs;
    }

    public final String getSortingCode() {
        return this.zzt;
    }

    public final boolean isPostBox() {
        return this.zzv;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 2, this.name, false);
        AbstractC14106a.m49853v(parcel, 3, this.zzl, false);
        AbstractC14106a.m49853v(parcel, 4, this.zzm, false);
        AbstractC14106a.m49853v(parcel, 5, this.zzn, false);
        AbstractC14106a.m49853v(parcel, 6, this.zzo, false);
        AbstractC14106a.m49853v(parcel, 7, this.zzp, false);
        AbstractC14106a.m49853v(parcel, 8, this.zzq, false);
        AbstractC14106a.m49853v(parcel, 9, this.zzr, false);
        AbstractC14106a.m49853v(parcel, 10, this.zzk, false);
        AbstractC14106a.m49853v(parcel, 11, this.zzs, false);
        AbstractC14106a.m49853v(parcel, 12, this.zzt, false);
        AbstractC14106a.m49853v(parcel, 13, this.zzu, false);
        AbstractC14106a.m49834c(parcel, 14, this.zzv);
        AbstractC14106a.m49853v(parcel, 15, this.zzw, false);
        AbstractC14106a.m49853v(parcel, 16, this.zzx, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    @SafeParcelable.Constructor
    public UserAddress(@SafeParcelable.Param String str, @SafeParcelable.Param String str2, @SafeParcelable.Param String str3, @SafeParcelable.Param String str4, @SafeParcelable.Param String str5, @SafeParcelable.Param String str6, @SafeParcelable.Param String str7, @SafeParcelable.Param String str8, @SafeParcelable.Param String str9, @SafeParcelable.Param String str10, @SafeParcelable.Param String str11, @SafeParcelable.Param String str12, @SafeParcelable.Param boolean z11, @SafeParcelable.Param String str13, @SafeParcelable.Param String str14) {
        this.name = str;
        this.zzl = str2;
        this.zzm = str3;
        this.zzn = str4;
        this.zzo = str5;
        this.zzp = str6;
        this.zzq = str7;
        this.zzr = str8;
        this.zzk = str9;
        this.zzs = str10;
        this.zzt = str11;
        this.zzu = str12;
        this.zzv = z11;
        this.zzw = str13;
        this.zzx = str14;
    }
}
