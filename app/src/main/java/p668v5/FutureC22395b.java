package p668v5;

import android.os.RemoteException;
import anet.channel.util.ALog;
import anetwork.channel.aidl.InterfaceC3067c;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p616t5.InterfaceC21767m;

/* renamed from: v5.b */
/* loaded from: classes3.dex */
public class FutureC22395b implements Future {

    /* renamed from: a */
    public InterfaceC3067c f66538a;

    /* renamed from: b */
    public InterfaceC21767m f66539b;

    public FutureC22395b(InterfaceC3067c interfaceC3067c) {
        this.f66538a = interfaceC3067c;
    }

    @Override // java.util.concurrent.Future
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InterfaceC21767m get() {
        InterfaceC21767m interfaceC21767m = this.f66539b;
        if (interfaceC21767m != null) {
            return interfaceC21767m;
        }
        InterfaceC3067c interfaceC3067c = this.f66538a;
        if (interfaceC3067c != null) {
            try {
                return interfaceC3067c.mo14416v2(20000L);
            } catch (RemoteException e11) {
                ALog.m14364j("anet.FutureResponse", "[get]", null, e11, new Object[0]);
            }
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC21767m get(long j11, TimeUnit timeUnit) {
        InterfaceC21767m interfaceC21767m = this.f66539b;
        if (interfaceC21767m != null) {
            return interfaceC21767m;
        }
        InterfaceC3067c interfaceC3067c = this.f66538a;
        if (interfaceC3067c != null) {
            try {
                return interfaceC3067c.mo14416v2(j11);
            } catch (RemoteException e11) {
                ALog.m14364j("anet.FutureResponse", "[get(long timeout, TimeUnit unit)]", null, e11, new Object[0]);
            }
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        InterfaceC3067c interfaceC3067c = this.f66538a;
        if (interfaceC3067c == null) {
            return false;
        }
        try {
            return interfaceC3067c.cancel(z11);
        } catch (RemoteException e11) {
            ALog.m14364j("anet.FutureResponse", "[cancel]", null, e11, new Object[0]);
            return false;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        try {
            return this.f66538a.isCancelled();
        } catch (RemoteException e11) {
            ALog.m14364j("anet.FutureResponse", "[isCancelled]", null, e11, new Object[0]);
            return false;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        try {
            return this.f66538a.isDone();
        } catch (RemoteException e11) {
            ALog.m14364j("anet.FutureResponse", "[isDone]", null, e11, new Object[0]);
            return true;
        }
    }

    public FutureC22395b(InterfaceC21767m interfaceC21767m) {
        this.f66539b = interfaceC21767m;
    }
}
