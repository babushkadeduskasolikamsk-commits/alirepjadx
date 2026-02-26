package anetwork.channel.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import p616t5.InterfaceC21763i;

/* loaded from: classes3.dex */
public class DefaultProgressEvent implements InterfaceC21763i, Parcelable {
    public static final Parcelable.Creator<DefaultProgressEvent> CREATOR = new C3060a();

    /* renamed from: a */
    public int f11180a;

    /* renamed from: b */
    public int f11181b;

    /* renamed from: c */
    public int f11182c;

    /* renamed from: d */
    public Object f11183d;

    /* renamed from: e */
    public byte[] f11184e;

    /* renamed from: anetwork.channel.aidl.DefaultProgressEvent$a */
    public static class C3060a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DefaultProgressEvent createFromParcel(Parcel parcel) {
            return DefaultProgressEvent.m14380c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DefaultProgressEvent[] newArray(int i11) {
            return new DefaultProgressEvent[i11];
        }
    }

    public DefaultProgressEvent() {
    }

    /* renamed from: c */
    public static DefaultProgressEvent m14380c(Parcel parcel) {
        DefaultProgressEvent defaultProgressEvent = new DefaultProgressEvent();
        try {
            defaultProgressEvent.f11180a = parcel.readInt();
            defaultProgressEvent.f11181b = parcel.readInt();
            defaultProgressEvent.f11182c = parcel.readInt();
            int i11 = parcel.readInt();
            if (i11 > 0) {
                byte[] bArr = new byte[i11];
                parcel.readByteArray(bArr);
                defaultProgressEvent.f11184e = bArr;
            }
        } catch (Exception unused) {
        }
        return defaultProgressEvent;
    }

    @Override // p616t5.InterfaceC21763i
    /* renamed from: a */
    public byte[] mo14381a() {
        return this.f11184e;
    }

    @Override // p616t5.InterfaceC21763i
    /* renamed from: b */
    public int mo14382b() {
        return this.f11182c;
    }

    /* renamed from: d */
    public void m14383d(Object obj) {
        this.f11183d = obj;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p616t5.InterfaceC21763i
    public int getSize() {
        return this.f11181b;
    }

    public String toString() {
        return "DefaultProgressEvent [index=" + this.f11180a + ", size=" + this.f11181b + ", total=" + this.f11182c + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f11180a);
        parcel.writeInt(this.f11181b);
        parcel.writeInt(this.f11182c);
        byte[] bArr = this.f11184e;
        parcel.writeInt(bArr != null ? bArr.length : 0);
        parcel.writeByteArray(this.f11184e);
    }

    public DefaultProgressEvent(int i11, int i12, int i13, byte[] bArr) {
        this.f11180a = i11;
        this.f11181b = i12;
        this.f11182c = i13;
        this.f11184e = bArr;
    }
}
