package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes5.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new C11109a();

    /* renamed from: a */
    public final C11116b f34718a;

    /* renamed from: b */
    public final C11116b f34719b;

    /* renamed from: c */
    public final int f34720c;

    /* renamed from: d */
    public int f34721d;

    /* renamed from: e */
    public int f34722e;

    /* renamed from: f */
    public int f34723f;

    /* renamed from: g */
    public int f34724g;

    /* renamed from: com.google.android.material.timepicker.TimeModel$a */
    public class C11109a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeModel createFromParcel(Parcel parcel) {
            return new TimeModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeModel[] newArray(int i11) {
            return new TimeModel[i11];
        }
    }

    public TimeModel() {
        this(0);
    }

    /* renamed from: a */
    public static String m40349a(Resources resources, CharSequence charSequence) {
        return m40350b(resources, charSequence, "%02d");
    }

    /* renamed from: b */
    public static String m40350b(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static int m40351c(int i11) {
        return i11 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.f34721d == timeModel.f34721d && this.f34722e == timeModel.f34722e && this.f34720c == timeModel.f34720c && this.f34723f == timeModel.f34723f;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f34720c), Integer.valueOf(this.f34721d), Integer.valueOf(this.f34722e), Integer.valueOf(this.f34723f)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f34721d);
        parcel.writeInt(this.f34722e);
        parcel.writeInt(this.f34723f);
        parcel.writeInt(this.f34720c);
    }

    public TimeModel(int i11) {
        this(0, 0, 10, i11);
    }

    public TimeModel(int i11, int i12, int i13, int i14) {
        this.f34721d = i11;
        this.f34722e = i12;
        this.f34723f = i13;
        this.f34720c = i14;
        this.f34724g = m40351c(i11);
        this.f34718a = new C11116b(59);
        this.f34719b = new C11116b(i14 == 1 ? 23 : 12);
    }

    public TimeModel(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
