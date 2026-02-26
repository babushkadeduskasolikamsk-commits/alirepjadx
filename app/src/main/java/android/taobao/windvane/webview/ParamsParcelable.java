package android.taobao.windvane.webview;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class ParamsParcelable implements Parcelable {
    public static final Parcelable.Creator<ParamsParcelable> CREATOR = new C0400a();

    /* renamed from: a */
    public boolean f1074a;

    /* renamed from: b */
    public boolean f1075b;

    /* renamed from: c */
    public boolean f1076c;

    /* renamed from: d */
    public boolean f1077d;

    /* renamed from: android.taobao.windvane.webview.ParamsParcelable$a */
    public static class C0400a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParamsParcelable createFromParcel(Parcel parcel) {
            return new ParamsParcelable(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParamsParcelable[] newArray(int i11) {
            return new ParamsParcelable[i11];
        }
    }

    public ParamsParcelable() {
        this.f1074a = true;
        this.f1075b = false;
        this.f1076c = true;
        this.f1077d = true;
    }

    /* renamed from: a */
    public boolean m1099a() {
        return this.f1077d;
    }

    /* renamed from: b */
    public boolean m1100b() {
        return this.f1076c;
    }

    /* renamed from: c */
    public boolean m1101c() {
        return this.f1074a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f1074a ? 1 : 0);
        parcel.writeInt(this.f1075b ? 1 : 0);
        parcel.writeInt(this.f1076c ? 1 : 0);
        parcel.writeInt(this.f1077d ? 1 : 0);
    }

    public ParamsParcelable(Parcel parcel) {
        this.f1074a = true;
        this.f1075b = false;
        this.f1076c = true;
        this.f1077d = true;
        this.f1074a = parcel.readInt() == 1;
        this.f1075b = parcel.readInt() == 1;
        this.f1076c = parcel.readInt() == 1;
        this.f1077d = parcel.readInt() == 1;
    }
}
