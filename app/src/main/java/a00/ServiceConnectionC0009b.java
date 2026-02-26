package a00;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import d00.AbstractC13910m;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: a00.b */
/* loaded from: classes.dex */
public class ServiceConnectionC0009b implements ServiceConnection {

    /* renamed from: a */
    public boolean f8a = false;

    /* renamed from: b */
    public final BlockingQueue f9b = new LinkedBlockingQueue();

    /* renamed from: a */
    public IBinder m5a() {
        AbstractC13910m.m49334k("BlockingServiceConnection.getService() called on main thread");
        if (this.f8a) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f8a = true;
        return (IBinder) this.f9b.take();
    }

    /* renamed from: b */
    public IBinder m6b(long j11, TimeUnit timeUnit) throws TimeoutException {
        AbstractC13910m.m49334k("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.f8a) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f8a = true;
        IBinder iBinder = (IBinder) this.f9b.poll(j11, timeUnit);
        if (iBinder != null) {
            return iBinder;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f9b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
