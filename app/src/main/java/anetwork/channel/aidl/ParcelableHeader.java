package anetwork.channel.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import anet.channel.util.ALog;
import java.util.Map;

/* loaded from: classes3.dex */
public class ParcelableHeader implements Parcelable {

    /* renamed from: c */
    public static Parcelable.Creator f11196c = new C3063a();

    /* renamed from: a */
    public int f11197a;

    /* renamed from: b */
    public Map f11198b;

    /* renamed from: anetwork.channel.aidl.ParcelableHeader$a */
    public static class C3063a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableHeader createFromParcel(Parcel parcel) {
            return ParcelableHeader.m14401c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableHeader[] newArray(int i11) {
            return new ParcelableHeader[i11];
        }
    }

    public ParcelableHeader(int i11, Map map) {
        this.f11198b = map;
        this.f11197a = i11;
    }

    /* renamed from: c */
    public static ParcelableHeader m14401c(Parcel parcel) {
        ParcelableHeader parcelableHeader = new ParcelableHeader();
        try {
            if (parcel.readInt() == 1) {
                parcelableHeader.f11198b = parcel.readHashMap(ParcelableHeader.class.getClassLoader());
            }
            parcelableHeader.f11197a = parcel.readInt();
            return parcelableHeader;
        } catch (Throwable th2) {
            ALog.m14358d("anet.ParcelableHeader", "[readFromParcel]", null, th2, new Object[0]);
            return parcelableHeader;
        }
    }

    /* renamed from: a */
    public Map m14402a() {
        return this.f11198b;
    }

    /* renamed from: b */
    public int m14403b() {
        return this.f11197a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ParcelableResponseHeader [responseCode=" + this.f11197a + ", header=" + this.f11198b + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        if (this.f11198b != null) {
            parcel.writeInt(1);
            parcel.writeMap(this.f11198b);
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.f11197a);
    }

    public ParcelableHeader() {
    }
}
