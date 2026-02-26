package p288i4;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.collection.C1377a;
import androidx.versionedparcelable.VersionedParcel;

/* renamed from: i4.b */
/* loaded from: classes3.dex */
public class C15304b extends VersionedParcel {

    /* renamed from: d */
    public final SparseIntArray f45293d;

    /* renamed from: e */
    public final Parcel f45294e;

    /* renamed from: f */
    public final int f45295f;

    /* renamed from: g */
    public final int f45296g;

    /* renamed from: h */
    public final String f45297h;

    /* renamed from: i */
    public int f45298i;

    /* renamed from: j */
    public int f45299j;

    /* renamed from: k */
    public int f45300k;

    public C15304b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C1377a(), new C1377a(), new C1377a());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: A */
    public void mo13383A(byte[] bArr) {
        if (bArr == null) {
            this.f45294e.writeInt(-1);
        } else {
            this.f45294e.writeInt(bArr.length);
            this.f45294e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: C */
    public void mo13385C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f45294e, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: E */
    public void mo13387E(int i11) {
        this.f45294e.writeInt(i11);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: G */
    public void mo13389G(Parcelable parcelable) {
        this.f45294e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: I */
    public void mo13391I(String str) {
        this.f45294e.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo13397a() {
        int i11 = this.f45298i;
        if (i11 >= 0) {
            int i12 = this.f45293d.get(i11);
            int iDataPosition = this.f45294e.dataPosition();
            this.f45294e.setDataPosition(i12);
            this.f45294e.writeInt(iDataPosition - i12);
            this.f45294e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public VersionedParcel mo13398b() {
        Parcel parcel = this.f45294e;
        int iDataPosition = parcel.dataPosition();
        int i11 = this.f45299j;
        if (i11 == this.f45295f) {
            i11 = this.f45296g;
        }
        return new C15304b(parcel, iDataPosition, i11, this.f45297h + "  ", this.f10274a, this.f10275b, this.f10276c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: g */
    public boolean mo13403g() {
        return this.f45294e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: i */
    public byte[] mo13405i() {
        int i11 = this.f45294e.readInt();
        if (i11 < 0) {
            return null;
        }
        byte[] bArr = new byte[i11];
        this.f45294e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: k */
    public CharSequence mo13407k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f45294e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: m */
    public boolean mo13409m(int i11) {
        while (this.f45299j < this.f45296g) {
            int i12 = this.f45300k;
            if (i12 == i11) {
                return true;
            }
            if (String.valueOf(i12).compareTo(String.valueOf(i11)) > 0) {
                return false;
            }
            this.f45294e.setDataPosition(this.f45299j);
            int i13 = this.f45294e.readInt();
            this.f45300k = this.f45294e.readInt();
            this.f45299j += i13;
        }
        return this.f45300k == i11;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: o */
    public int mo13411o() {
        return this.f45294e.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: q */
    public Parcelable mo13413q() {
        return this.f45294e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: s */
    public String mo13415s() {
        return this.f45294e.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: w */
    public void mo13419w(int i11) {
        mo13397a();
        this.f45298i = i11;
        this.f45293d.put(i11, this.f45294e.dataPosition());
        mo13387E(0);
        mo13387E(i11);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: y */
    public void mo13421y(boolean z11) {
        this.f45294e.writeInt(z11 ? 1 : 0);
    }

    public C15304b(Parcel parcel, int i11, int i12, String str, C1377a c1377a, C1377a c1377a2, C1377a c1377a3) {
        super(c1377a, c1377a2, c1377a3);
        this.f45293d = new SparseIntArray();
        this.f45298i = -1;
        this.f45300k = -1;
        this.f45294e = parcel;
        this.f45295f = i11;
        this.f45296g = i12;
        this.f45299j = i11;
        this.f45297h = str;
    }
}
