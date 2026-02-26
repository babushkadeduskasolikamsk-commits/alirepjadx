package com.alibaba.p065ut.abtest.internal.debug;

import android.os.Parcel;
import android.os.Parcelable;
import p551rc.AbstractC20728d;

/* loaded from: classes4.dex */
public class Debug implements Parcelable {
    public static final Parcelable.Creator<Debug> CREATOR = new C4520a();

    /* renamed from: a */
    public String f16334a;

    /* renamed from: b */
    public String f16335b;

    /* renamed from: com.alibaba.ut.abtest.internal.debug.Debug$a */
    public static class C4520a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Debug createFromParcel(Parcel parcel) {
            Debug debug = new Debug();
            debug.f16334a = parcel.readString();
            debug.f16335b = parcel.readString();
            return debug;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Debug[] newArray(int i11) {
            return new Debug[i11];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        try {
            parcel.writeString(this.f16334a);
            parcel.writeString(this.f16335b);
        } catch (Throwable th2) {
            AbstractC20728d.m66351i("Debug", th2.getMessage(), th2);
        }
    }
}
