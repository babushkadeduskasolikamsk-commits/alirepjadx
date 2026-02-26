package com.google.android.gms.cloudmessaging;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import p832zz.C23470h;

/* loaded from: classes.dex */
public final class zzd implements Parcelable {
    public static final Parcelable.Creator<zzd> CREATOR = new C23470h();

    /* renamed from: a */
    public Messenger f28101a;

    public zzd(IBinder iBinder) {
        this.f28101a = new Messenger(iBinder);
    }

    /* renamed from: a */
    public final IBinder m33982a() {
        Messenger messenger = this.f28101a;
        messenger.getClass();
        return messenger.getBinder();
    }

    /* renamed from: b */
    public final void m33983b(Message message) throws RemoteException {
        Messenger messenger = this.f28101a;
        messenger.getClass();
        messenger.send(message);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return m33982a().equals(((zzd) obj).m33982a());
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final int hashCode() {
        return m33982a().hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        Messenger messenger = this.f28101a;
        messenger.getClass();
        parcel.writeStrongBinder(messenger.getBinder());
    }
}
