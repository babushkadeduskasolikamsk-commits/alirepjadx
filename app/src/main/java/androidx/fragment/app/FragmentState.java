package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.view.Lifecycle;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes3.dex */
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new C2037a();

    /* renamed from: a */
    public final String f7413a;

    /* renamed from: b */
    public final String f7414b;

    /* renamed from: c */
    public final boolean f7415c;

    /* renamed from: d */
    public final int f7416d;

    /* renamed from: e */
    public final int f7417e;

    /* renamed from: f */
    public final String f7418f;

    /* renamed from: g */
    public final boolean f7419g;

    /* renamed from: h */
    public final boolean f7420h;

    /* renamed from: i */
    public final boolean f7421i;

    /* renamed from: j */
    public final boolean f7422j;

    /* renamed from: k */
    public final int f7423k;

    /* renamed from: l */
    public final String f7424l;

    /* renamed from: m */
    public final int f7425m;

    /* renamed from: n */
    public final boolean f7426n;

    /* renamed from: androidx.fragment.app.FragmentState$a */
    public class C2037a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentState[] newArray(int i11) {
            return new FragmentState[i11];
        }
    }

    public FragmentState(Fragment fragment) {
        this.f7413a = fragment.getClass().getName();
        this.f7414b = fragment.f7256f;
        this.f7415c = fragment.f7267p;
        this.f7416d = fragment.f7279y;
        this.f7417e = fragment.f7280z;
        this.f7418f = fragment.f7226A;
        this.f7419g = fragment.f7229D;
        this.f7420h = fragment.f7264m;
        this.f7421i = fragment.f7228C;
        this.f7422j = fragment.f7227B;
        this.f7423k = fragment.f7245V.ordinal();
        this.f7424l = fragment.f7259i;
        this.f7425m = fragment.f7260j;
        this.f7426n = fragment.f7237L;
    }

    /* renamed from: a */
    public Fragment m9852a(AbstractC2088u abstractC2088u, ClassLoader classLoader) {
        Fragment fragmentMo9822a = abstractC2088u.mo9822a(classLoader, this.f7413a);
        fragmentMo9822a.f7256f = this.f7414b;
        fragmentMo9822a.f7267p = this.f7415c;
        fragmentMo9822a.f7271r = true;
        fragmentMo9822a.f7279y = this.f7416d;
        fragmentMo9822a.f7280z = this.f7417e;
        fragmentMo9822a.f7226A = this.f7418f;
        fragmentMo9822a.f7229D = this.f7419g;
        fragmentMo9822a.f7264m = this.f7420h;
        fragmentMo9822a.f7228C = this.f7421i;
        fragmentMo9822a.f7227B = this.f7422j;
        fragmentMo9822a.f7245V = Lifecycle.State.values()[this.f7423k];
        fragmentMo9822a.f7259i = this.f7424l;
        fragmentMo9822a.f7260j = this.f7425m;
        fragmentMo9822a.f7237L = this.f7426n;
        return fragmentMo9822a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f7413a);
        sb2.append(" (");
        sb2.append(this.f7414b);
        sb2.append(")}:");
        if (this.f7415c) {
            sb2.append(" fromLayout");
        }
        if (this.f7417e != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f7417e));
        }
        String str = this.f7418f;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(this.f7418f);
        }
        if (this.f7419g) {
            sb2.append(" retainInstance");
        }
        if (this.f7420h) {
            sb2.append(" removing");
        }
        if (this.f7421i) {
            sb2.append(" detached");
        }
        if (this.f7422j) {
            sb2.append(" hidden");
        }
        if (this.f7424l != null) {
            sb2.append(" targetWho=");
            sb2.append(this.f7424l);
            sb2.append(" targetRequestCode=");
            sb2.append(this.f7425m);
        }
        if (this.f7426n) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f7413a);
        parcel.writeString(this.f7414b);
        parcel.writeInt(this.f7415c ? 1 : 0);
        parcel.writeInt(this.f7416d);
        parcel.writeInt(this.f7417e);
        parcel.writeString(this.f7418f);
        parcel.writeInt(this.f7419g ? 1 : 0);
        parcel.writeInt(this.f7420h ? 1 : 0);
        parcel.writeInt(this.f7421i ? 1 : 0);
        parcel.writeInt(this.f7422j ? 1 : 0);
        parcel.writeInt(this.f7423k);
        parcel.writeString(this.f7424l);
        parcel.writeInt(this.f7425m);
        parcel.writeInt(this.f7426n ? 1 : 0);
    }

    public FragmentState(Parcel parcel) {
        this.f7413a = parcel.readString();
        this.f7414b = parcel.readString();
        this.f7415c = parcel.readInt() != 0;
        this.f7416d = parcel.readInt();
        this.f7417e = parcel.readInt();
        this.f7418f = parcel.readString();
        this.f7419g = parcel.readInt() != 0;
        this.f7420h = parcel.readInt() != 0;
        this.f7421i = parcel.readInt() != 0;
        this.f7422j = parcel.readInt() != 0;
        this.f7423k = parcel.readInt();
        this.f7424l = parcel.readString();
        this.f7425m = parcel.readInt();
        this.f7426n = parcel.readInt() != 0;
    }
}
