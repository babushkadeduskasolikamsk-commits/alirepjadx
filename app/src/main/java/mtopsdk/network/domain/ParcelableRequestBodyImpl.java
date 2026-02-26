package mtopsdk.network.domain;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.io.OutputStream;
import yb0.AbstractC23176b;

/* loaded from: classes6.dex */
public class ParcelableRequestBodyImpl extends AbstractC23176b implements Parcelable {
    public static final Parcelable.Creator<ParcelableRequestBodyImpl> CREATOR = new C19233a();

    /* renamed from: a */
    public String f56286a;

    /* renamed from: b */
    public byte[] f56287b;

    /* renamed from: mtopsdk.network.domain.ParcelableRequestBodyImpl$a */
    public static class C19233a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableRequestBodyImpl createFromParcel(Parcel parcel) {
            return new ParcelableRequestBodyImpl(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableRequestBodyImpl[] newArray(int i11) {
            return new ParcelableRequestBodyImpl[i11];
        }
    }

    public ParcelableRequestBodyImpl(String str, byte[] bArr) {
        this.f56287b = bArr;
        this.f56286a = str;
    }

    @Override // yb0.AbstractC23176b
    /* renamed from: a */
    public long mo61708a() {
        return this.f56287b != null ? r0.length : super.mo61708a();
    }

    /* renamed from: b */
    public String m61709b() {
        return this.f56286a;
    }

    /* renamed from: c */
    public void m61710c(OutputStream outputStream) throws IOException {
        outputStream.write(this.f56287b);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f56286a);
        parcel.writeByteArray(this.f56287b);
    }

    public ParcelableRequestBodyImpl(Parcel parcel) {
        this.f56286a = parcel.readString();
        this.f56287b = parcel.createByteArray();
    }
}
