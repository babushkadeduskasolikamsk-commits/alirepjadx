package p832zz;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.google.android.gms.cloudmessaging.zzd;
import p315j$.util.Objects;

/* renamed from: zz.v */
/* loaded from: classes5.dex */
public final class C23484v {

    /* renamed from: a */
    public final Messenger f69948a;

    /* renamed from: b */
    public final zzd f69949b;

    public C23484v(IBinder iBinder) throws RemoteException {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.f69948a = new Messenger(iBinder);
            this.f69949b = null;
        } else {
            if (!Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
                "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor));
                throw new RemoteException();
            }
            this.f69949b = new zzd(iBinder);
            this.f69948a = null;
        }
    }

    /* renamed from: a */
    public final void m74251a(Message message) throws RemoteException {
        Messenger messenger = this.f69948a;
        if (messenger != null) {
            messenger.send(message);
            return;
        }
        zzd zzdVar = this.f69949b;
        if (zzdVar == null) {
            throw new IllegalStateException("Both messengers are null");
        }
        zzdVar.m33983b(message);
    }
}
