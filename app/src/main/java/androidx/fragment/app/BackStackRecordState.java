package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.AbstractC2075o0;
import androidx.view.Lifecycle;
import java.util.ArrayList;
import java.util.Map;
import p315j$.util.Objects;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes3.dex */
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new C1991a();

    /* renamed from: a */
    public final int[] f7173a;

    /* renamed from: b */
    public final ArrayList f7174b;

    /* renamed from: c */
    public final int[] f7175c;

    /* renamed from: d */
    public final int[] f7176d;

    /* renamed from: e */
    public final int f7177e;

    /* renamed from: f */
    public final String f7178f;

    /* renamed from: g */
    public final int f7179g;

    /* renamed from: h */
    public final int f7180h;

    /* renamed from: i */
    public final CharSequence f7181i;

    /* renamed from: j */
    public final int f7182j;

    /* renamed from: k */
    public final CharSequence f7183k;

    /* renamed from: l */
    public final ArrayList f7184l;

    /* renamed from: m */
    public final ArrayList f7185m;

    /* renamed from: n */
    public final boolean f7186n;

    /* renamed from: androidx.fragment.app.BackStackRecordState$a */
    public class C1991a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState[] newArray(int i11) {
            return new BackStackRecordState[i11];
        }
    }

    public BackStackRecordState(C2046a c2046a) {
        int size = c2046a.f7529c.size();
        this.f7173a = new int[size * 6];
        if (!c2046a.f7535i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f7174b = new ArrayList(size);
        this.f7175c = new int[size];
        this.f7176d = new int[size];
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            AbstractC2075o0.a aVar = (AbstractC2075o0.a) c2046a.f7529c.get(i12);
            int i13 = i11 + 1;
            this.f7173a[i11] = aVar.f7546a;
            ArrayList arrayList = this.f7174b;
            Fragment fragment = aVar.f7547b;
            arrayList.add(fragment != null ? fragment.f7256f : null);
            int[] iArr = this.f7173a;
            iArr[i13] = aVar.f7548c ? 1 : 0;
            iArr[i11 + 2] = aVar.f7549d;
            iArr[i11 + 3] = aVar.f7550e;
            int i14 = i11 + 5;
            iArr[i11 + 4] = aVar.f7551f;
            i11 += 6;
            iArr[i14] = aVar.f7552g;
            this.f7175c[i12] = aVar.f7553h.ordinal();
            this.f7176d[i12] = aVar.f7554i.ordinal();
        }
        this.f7177e = c2046a.f7534h;
        this.f7178f = c2046a.f7537k;
        this.f7179g = c2046a.f7454v;
        this.f7180h = c2046a.f7538l;
        this.f7181i = c2046a.f7539m;
        this.f7182j = c2046a.f7540n;
        this.f7183k = c2046a.f7541o;
        this.f7184l = c2046a.f7542p;
        this.f7185m = c2046a.f7543q;
        this.f7186n = c2046a.f7544r;
    }

    /* renamed from: a */
    public final void m9440a(C2046a c2046a) {
        int i11 = 0;
        int i12 = 0;
        while (true) {
            boolean z11 = true;
            if (i11 >= this.f7173a.length) {
                c2046a.f7534h = this.f7177e;
                c2046a.f7537k = this.f7178f;
                c2046a.f7535i = true;
                c2046a.f7538l = this.f7180h;
                c2046a.f7539m = this.f7181i;
                c2046a.f7540n = this.f7182j;
                c2046a.f7541o = this.f7183k;
                c2046a.f7542p = this.f7184l;
                c2046a.f7543q = this.f7185m;
                c2046a.f7544r = this.f7186n;
                return;
            }
            AbstractC2075o0.a aVar = new AbstractC2075o0.a();
            int i13 = i11 + 1;
            aVar.f7546a = this.f7173a[i11];
            if (FragmentManager.m9674T0(2)) {
                Objects.toString(c2046a);
                int i14 = this.f7173a[i13];
            }
            aVar.f7553h = Lifecycle.State.values()[this.f7175c[i12]];
            aVar.f7554i = Lifecycle.State.values()[this.f7176d[i12]];
            int[] iArr = this.f7173a;
            int i15 = i11 + 2;
            if (iArr[i13] == 0) {
                z11 = false;
            }
            aVar.f7548c = z11;
            int i16 = iArr[i15];
            aVar.f7549d = i16;
            int i17 = iArr[i11 + 3];
            aVar.f7550e = i17;
            int i18 = i11 + 5;
            int i19 = iArr[i11 + 4];
            aVar.f7551f = i19;
            i11 += 6;
            int i21 = iArr[i18];
            aVar.f7552g = i21;
            c2046a.f7530d = i16;
            c2046a.f7531e = i17;
            c2046a.f7532f = i19;
            c2046a.f7533g = i21;
            c2046a.m10021f(aVar);
            i12++;
        }
    }

    /* renamed from: b */
    public C2046a m9441b(FragmentManager fragmentManager) {
        C2046a c2046a = new C2046a(fragmentManager);
        m9440a(c2046a);
        c2046a.f7454v = this.f7179g;
        for (int i11 = 0; i11 < this.f7174b.size(); i11++) {
            String str = (String) this.f7174b.get(i11);
            if (str != null) {
                ((AbstractC2075o0.a) c2046a.f7529c.get(i11)).f7547b = fragmentManager.m9781m0(str);
            }
        }
        c2046a.m9928w(1);
        return c2046a;
    }

    /* renamed from: c */
    public C2046a m9442c(FragmentManager fragmentManager, Map map) {
        C2046a c2046a = new C2046a(fragmentManager);
        m9440a(c2046a);
        for (int i11 = 0; i11 < this.f7174b.size(); i11++) {
            String str = (String) this.f7174b.get(i11);
            if (str != null) {
                Fragment fragment = (Fragment) map.get(str);
                if (fragment == null) {
                    throw new IllegalStateException("Restoring FragmentTransaction " + this.f7178f + " failed due to missing saved state for Fragment (" + str + ")");
                }
                ((AbstractC2075o0.a) c2046a.f7529c.get(i11)).f7547b = fragment;
            }
        }
        return c2046a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeIntArray(this.f7173a);
        parcel.writeStringList(this.f7174b);
        parcel.writeIntArray(this.f7175c);
        parcel.writeIntArray(this.f7176d);
        parcel.writeInt(this.f7177e);
        parcel.writeString(this.f7178f);
        parcel.writeInt(this.f7179g);
        parcel.writeInt(this.f7180h);
        TextUtils.writeToParcel(this.f7181i, parcel, 0);
        parcel.writeInt(this.f7182j);
        TextUtils.writeToParcel(this.f7183k, parcel, 0);
        parcel.writeStringList(this.f7184l);
        parcel.writeStringList(this.f7185m);
        parcel.writeInt(this.f7186n ? 1 : 0);
    }

    public BackStackRecordState(Parcel parcel) {
        this.f7173a = parcel.createIntArray();
        this.f7174b = parcel.createStringArrayList();
        this.f7175c = parcel.createIntArray();
        this.f7176d = parcel.createIntArray();
        this.f7177e = parcel.readInt();
        this.f7178f = parcel.readString();
        this.f7179g = parcel.readInt();
        this.f7180h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f7181i = (CharSequence) creator.createFromParcel(parcel);
        this.f7182j = parcel.readInt();
        this.f7183k = (CharSequence) creator.createFromParcel(parcel);
        this.f7184l = parcel.createStringArrayList();
        this.f7185m = parcel.createStringArrayList();
        this.f7186n = parcel.readInt() != 0;
    }
}
