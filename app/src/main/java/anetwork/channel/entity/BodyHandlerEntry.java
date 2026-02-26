package anetwork.channel.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import anet.channel.request.BodyEntry;
import java.io.IOException;
import java.io.OutputStream;
import p033b5.C3288a;
import p033b5.C3289b;
import p616t5.InterfaceC21756b;
import p637u5.InterfaceC22003a;
import p668v5.BinderC22397d;

/* loaded from: classes3.dex */
public class BodyHandlerEntry implements BodyEntry {
    public static final Parcelable.Creator<BodyHandlerEntry> CREATOR = new C3072a();

    /* renamed from: a */
    public InterfaceC22003a f11221a;

    /* renamed from: anetwork.channel.entity.BodyHandlerEntry$a */
    public static class C3072a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BodyHandlerEntry createFromParcel(Parcel parcel) {
            BodyHandlerEntry bodyHandlerEntry = new BodyHandlerEntry((C3072a) null);
            bodyHandlerEntry.f11221a = InterfaceC22003a.a.m70193u(parcel.readStrongBinder());
            return bodyHandlerEntry;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BodyHandlerEntry[] newArray(int i11) {
            return new BodyHandlerEntry[i11];
        }
    }

    public /* synthetic */ BodyHandlerEntry(C3072a c3072a) {
        this();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // anet.channel.request.BodyEntry
    public String getContentType() {
        return null;
    }

    @Override // anet.channel.request.BodyEntry
    public int writeTo(OutputStream outputStream) throws IOException {
        try {
            C3288a c3288aM14941c = C3289b.m14939a().m14941c(2048);
            int i11 = 0;
            while (!this.f11221a.mo70192h()) {
                int i12 = this.f11221a.read(c3288aM14941c.m14934c());
                outputStream.write(c3288aM14941c.m14934c(), 0, i12);
                i11 += i12;
            }
            c3288aM14941c.m14937j();
            return i11;
        } catch (RemoteException e11) {
            throw new IOException("RemoteException", e11);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeStrongInterface(this.f11221a);
    }

    public BodyHandlerEntry(InterfaceC21756b interfaceC21756b) {
        this.f11221a = null;
        this.f11221a = new BinderC22397d(interfaceC21756b);
    }

    private BodyHandlerEntry() {
        this.f11221a = null;
    }
}
