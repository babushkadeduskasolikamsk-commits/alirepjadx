package p668v5;

import anet.channel.util.ALog;
import anetwork.channel.aidl.InterfaceC3067c;
import anetwork.channel.aidl.NetworkResponse;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: v5.e */
/* loaded from: classes3.dex */
public class BinderC22398e extends InterfaceC3067c.a {

    /* renamed from: a */
    public Future f66545a;

    /* renamed from: g */
    public NetworkResponse f66546g;

    public BinderC22398e(Future future) {
        this.f66545a = future;
    }

    @Override // anetwork.channel.aidl.InterfaceC3067c
    public boolean cancel(boolean z11) {
        Future future = this.f66545a;
        if (future == null) {
            return true;
        }
        return future.cancel(z11);
    }

    @Override // anetwork.channel.aidl.InterfaceC3067c
    public boolean isCancelled() {
        Future future = this.f66545a;
        if (future == null) {
            return true;
        }
        return future.isCancelled();
    }

    @Override // anetwork.channel.aidl.InterfaceC3067c
    public boolean isDone() {
        Future future = this.f66545a;
        if (future == null) {
            return true;
        }
        return future.isDone();
    }

    @Override // anetwork.channel.aidl.InterfaceC3067c
    /* renamed from: v2 */
    public NetworkResponse mo14416v2(long j11) {
        Future future = this.f66545a;
        if (future == null) {
            NetworkResponse networkResponse = this.f66546g;
            return networkResponse != null ? networkResponse : new NetworkResponse(-201);
        }
        try {
            return (NetworkResponse) future.get(j11, TimeUnit.MILLISECONDS);
        } catch (Exception e11) {
            if ("NO SUPPORT".equalsIgnoreCase(e11.getMessage())) {
                ALog.m14358d("anet.ParcelableFutureResponse", "[get]有listener将不支持future.get()方法，如有需要请listener传入null", null, e11, new Object[0]);
            }
            return new NetworkResponse(-201);
        }
    }
}
