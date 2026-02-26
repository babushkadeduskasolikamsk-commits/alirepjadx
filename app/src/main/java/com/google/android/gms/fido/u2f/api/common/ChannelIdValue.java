package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import t00.C21658a;

@SafeParcelable.Class
@SafeParcelable.Reserved
@Deprecated
/* loaded from: classes5.dex */
public class ChannelIdValue extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ChannelIdValue> CREATOR = new C21658a();

    /* renamed from: d */
    public static final ChannelIdValue f28513d = new ChannelIdValue();

    /* renamed from: e */
    public static final ChannelIdValue f28514e = new ChannelIdValue("unavailable");

    /* renamed from: f */
    public static final ChannelIdValue f28515f = new ChannelIdValue("unused");

    /* renamed from: a */
    public final ChannelIdValueType f28516a;

    /* renamed from: b */
    public final String f28517b;

    /* renamed from: c */
    public final String f28518c;

    public enum ChannelIdValueType implements Parcelable {
        ABSENT(0),
        STRING(1),
        OBJECT(2);


        @NonNull
        public static final Parcelable.Creator<ChannelIdValueType> CREATOR = new C8954a();
        private final int zzb;

        ChannelIdValueType(int i11) {
            this.zzb = i11;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i11) {
            parcel.writeInt(this.zzb);
        }
    }

    public static class UnsupportedChannelIdValueTypeException extends Exception {
        public UnsupportedChannelIdValueTypeException(int i11) {
            super(String.format("ChannelIdValueType %s not supported", Integer.valueOf(i11)));
        }
    }

    private ChannelIdValue() {
        this.f28516a = ChannelIdValueType.ABSENT;
        this.f28518c = null;
        this.f28517b = null;
    }

    /* renamed from: d0 */
    public static ChannelIdValueType m34299d0(int i11) throws UnsupportedChannelIdValueTypeException {
        for (ChannelIdValueType channelIdValueType : ChannelIdValueType.values()) {
            if (i11 == channelIdValueType.zzb) {
                return channelIdValueType;
            }
        }
        throw new UnsupportedChannelIdValueTypeException(i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChannelIdValue)) {
            return false;
        }
        ChannelIdValue channelIdValue = (ChannelIdValue) obj;
        if (!this.f28516a.equals(channelIdValue.f28516a)) {
            return false;
        }
        int iOrdinal = this.f28516a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal == 1) {
            return this.f28517b.equals(channelIdValue.f28517b);
        }
        if (iOrdinal != 2) {
            return false;
        }
        return this.f28518c.equals(channelIdValue.f28518c);
    }

    public int hashCode() {
        int i11;
        int iHashCode;
        int iHashCode2 = this.f28516a.hashCode() + 31;
        int iOrdinal = this.f28516a.ordinal();
        if (iOrdinal == 1) {
            i11 = iHashCode2 * 31;
            iHashCode = this.f28517b.hashCode();
        } else {
            if (iOrdinal != 2) {
                return iHashCode2;
            }
            i11 = iHashCode2 * 31;
            iHashCode = this.f28518c.hashCode();
        }
        return i11 + iHashCode;
    }

    /* renamed from: i */
    public String m34300i() {
        return this.f28518c;
    }

    /* renamed from: k */
    public String m34301k() {
        return this.f28517b;
    }

    /* renamed from: t */
    public int m34302t() {
        return this.f28516a.zzb;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 2, m34302t());
        AbstractC14106a.m49853v(parcel, 3, m34301k(), false);
        AbstractC14106a.m49853v(parcel, 4, m34300i(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public ChannelIdValue(int i11, String str, String str2) {
        try {
            this.f28516a = m34299d0(i11);
            this.f28517b = str;
            this.f28518c = str2;
        } catch (UnsupportedChannelIdValueTypeException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    public ChannelIdValue(String str) {
        this.f28517b = (String) AbstractC13910m.m49335l(str);
        this.f28516a = ChannelIdValueType.STRING;
        this.f28518c = null;
    }
}
