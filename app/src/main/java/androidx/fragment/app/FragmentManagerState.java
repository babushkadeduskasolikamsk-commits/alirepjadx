package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes3.dex */
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new C2036a();

    /* renamed from: a */
    public ArrayList f7405a;

    /* renamed from: b */
    public ArrayList f7406b;

    /* renamed from: c */
    public BackStackRecordState[] f7407c;

    /* renamed from: d */
    public int f7408d;

    /* renamed from: e */
    public String f7409e;

    /* renamed from: f */
    public ArrayList f7410f;

    /* renamed from: g */
    public ArrayList f7411g;

    /* renamed from: h */
    public ArrayList f7412h;

    /* renamed from: androidx.fragment.app.FragmentManagerState$a */
    public class C2036a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState[] newArray(int i11) {
            return new FragmentManagerState[i11];
        }
    }

    public FragmentManagerState() {
        this.f7409e = null;
        this.f7410f = new ArrayList();
        this.f7411g = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeStringList(this.f7405a);
        parcel.writeStringList(this.f7406b);
        parcel.writeTypedArray(this.f7407c, i11);
        parcel.writeInt(this.f7408d);
        parcel.writeString(this.f7409e);
        parcel.writeStringList(this.f7410f);
        parcel.writeTypedList(this.f7411g);
        parcel.writeTypedList(this.f7412h);
    }

    public FragmentManagerState(Parcel parcel) {
        this.f7409e = null;
        this.f7410f = new ArrayList();
        this.f7411g = new ArrayList();
        this.f7405a = parcel.createStringArrayList();
        this.f7406b = parcel.createStringArrayList();
        this.f7407c = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
        this.f7408d = parcel.readInt();
        this.f7409e = parcel.readString();
        this.f7410f = parcel.createStringArrayList();
        this.f7411g = parcel.createTypedArrayList(BackStackState.CREATOR);
        this.f7412h = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
    }
}
