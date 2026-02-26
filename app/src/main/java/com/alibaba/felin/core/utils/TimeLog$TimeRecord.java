package com.alibaba.felin.core.utils;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public class TimeLog$TimeRecord implements Parcelable {
    public static final Parcelable.Creator<TimeLog$TimeRecord> CREATOR = new C4392a();

    /* renamed from: a */
    public final long f15290a;

    /* renamed from: b */
    public String f15291b;

    /* renamed from: com.alibaba.felin.core.utils.TimeLog$TimeRecord$a */
    public static class C4392a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeLog$TimeRecord createFromParcel(Parcel parcel) {
            return new TimeLog$TimeRecord(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeLog$TimeRecord[] newArray(int i11) {
            return new TimeLog$TimeRecord[i11];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeLong(this.f15290a);
        parcel.writeString(this.f15291b);
    }

    public TimeLog$TimeRecord(Parcel parcel) {
        this.f15290a = parcel.readLong();
        this.f15291b = parcel.readString();
    }
}
