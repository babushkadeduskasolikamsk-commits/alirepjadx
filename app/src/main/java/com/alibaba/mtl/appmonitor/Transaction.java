package com.alibaba.mtl.appmonitor;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;

/* loaded from: classes4.dex */
public class Transaction implements Parcelable {

    /* renamed from: f */
    public static Parcelable.Creator f16221f = new C4475a();

    /* renamed from: a */
    public Integer f16222a;

    /* renamed from: b */
    public String f16223b;

    /* renamed from: c */
    public String f16224c;

    /* renamed from: d */
    public DimensionValueSet f16225d;

    /* renamed from: e */
    public String f16226e;

    /* renamed from: com.alibaba.mtl.appmonitor.Transaction$a */
    public static class C4475a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Transaction createFromParcel(Parcel parcel) {
            return Transaction.m18832a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Transaction[] newArray(int i11) {
            return new Transaction[i11];
        }
    }

    /* renamed from: a */
    public static Transaction m18832a(Parcel parcel) {
        Transaction transaction = new Transaction();
        try {
            transaction.f16225d = (DimensionValueSet) parcel.readParcelable(Transaction.class.getClassLoader());
            transaction.f16222a = Integer.valueOf(parcel.readInt());
            transaction.f16223b = parcel.readString();
            transaction.f16224c = parcel.readString();
            transaction.f16226e = parcel.readString();
            return transaction;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return transaction;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.f16225d, i11);
        parcel.writeInt(this.f16222a.intValue());
        parcel.writeString(this.f16223b);
        parcel.writeString(this.f16224c);
        parcel.writeString(this.f16226e);
    }
}
