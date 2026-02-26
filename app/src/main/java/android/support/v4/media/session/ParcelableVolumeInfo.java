package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes3.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new C0279a();

    /* renamed from: a */
    public int f672a;

    /* renamed from: b */
    public int f673b;

    /* renamed from: c */
    public int f674c;

    /* renamed from: d */
    public int f675d;

    /* renamed from: e */
    public int f676e;

    /* renamed from: android.support.v4.media.session.ParcelableVolumeInfo$a */
    public class C0279a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo[] newArray(int i11) {
            return new ParcelableVolumeInfo[i11];
        }
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f672a = parcel.readInt();
        this.f674c = parcel.readInt();
        this.f675d = parcel.readInt();
        this.f676e = parcel.readInt();
        this.f673b = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f672a);
        parcel.writeInt(this.f674c);
        parcel.writeInt(this.f675d);
        parcel.writeInt(this.f676e);
        parcel.writeInt(this.f673b);
    }
}
