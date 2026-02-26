package androidx.view.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class ActivityResult implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityResult> CREATOR = new C0455a();

    /* renamed from: a */
    public final int f1218a;

    /* renamed from: b */
    public final Intent f1219b;

    /* renamed from: androidx.activity.result.ActivityResult$a */
    /* loaded from: classes3.dex */
    public class C0455a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActivityResult createFromParcel(Parcel parcel) {
            return new ActivityResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActivityResult[] newArray(int i11) {
            return new ActivityResult[i11];
        }
    }

    public ActivityResult(int i11, Intent intent) {
        this.f1218a = i11;
        this.f1219b = intent;
    }

    /* renamed from: c */
    public static String m1223c(int i11) {
        return i11 != -1 ? i11 != 0 ? String.valueOf(i11) : "RESULT_CANCELED" : "RESULT_OK";
    }

    /* renamed from: a */
    public Intent m1224a() {
        return this.f1219b;
    }

    /* renamed from: b */
    public int m1225b() {
        return this.f1218a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + m1223c(this.f1218a) + ", data=" + this.f1219b + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f1218a);
        parcel.writeInt(this.f1219b == null ? 0 : 1);
        Intent intent = this.f1219b;
        if (intent != null) {
            intent.writeToParcel(parcel, i11);
        }
    }

    public ActivityResult(Parcel parcel) {
        this.f1218a = parcel.readInt();
        this.f1219b = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
