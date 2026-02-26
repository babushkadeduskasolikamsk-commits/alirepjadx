package anet.channel.request;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public class ByteArrayEntry implements BodyEntry {
    public static final Parcelable.Creator<ByteArrayEntry> CREATOR = new C3027a();

    /* renamed from: a */
    public byte[] f11034a;

    /* renamed from: b */
    public int f11035b;

    /* renamed from: c */
    public int f11036c;

    /* renamed from: d */
    public String f11037d;

    /* renamed from: anet.channel.request.ByteArrayEntry$a */
    public static class C3027a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ByteArrayEntry createFromParcel(Parcel parcel) {
            ByteArrayEntry byteArrayEntry = new ByteArrayEntry((C3027a) null);
            byteArrayEntry.f11034a = new byte[parcel.readInt()];
            parcel.readByteArray(byteArrayEntry.f11034a);
            byteArrayEntry.f11035b = parcel.readInt();
            byteArrayEntry.f11036c = parcel.readInt();
            byteArrayEntry.f11037d = parcel.readString();
            return byteArrayEntry;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ByteArrayEntry[] newArray(int i11) {
            return new ByteArrayEntry[i11];
        }
    }

    public /* synthetic */ ByteArrayEntry(C3027a c3027a) {
        this();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: f */
    public void m14259f(String str) {
        this.f11037d = str;
    }

    @Override // anet.channel.request.BodyEntry
    public String getContentType() {
        return this.f11037d;
    }

    @Override // anet.channel.request.BodyEntry
    public int writeTo(OutputStream outputStream) throws IOException {
        outputStream.write(this.f11034a, this.f11035b, this.f11036c);
        return this.f11036c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f11034a.length);
        parcel.writeByteArray(this.f11034a);
        parcel.writeInt(this.f11035b);
        parcel.writeInt(this.f11036c);
        parcel.writeString(this.f11037d);
    }

    public ByteArrayEntry(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public ByteArrayEntry(byte[] bArr, int i11, int i12) {
        this.f11037d = null;
        this.f11034a = bArr;
        this.f11035b = i11;
        this.f11036c = i12;
    }

    private ByteArrayEntry() {
        this.f11035b = 0;
        this.f11036c = 0;
        this.f11037d = null;
    }
}
