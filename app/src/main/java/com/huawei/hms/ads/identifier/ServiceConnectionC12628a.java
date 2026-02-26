package com.huawei.hms.ads.identifier;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.huawei.hms.ads.identifier.a */
/* loaded from: classes5.dex */
public final class ServiceConnectionC12628a implements ServiceConnection {

    /* renamed from: a */
    public static final ThreadPoolExecutor f37809a = new ThreadPoolExecutor(0, 3, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(2048), new ThreadPoolExecutor.DiscardPolicy());

    /* renamed from: b */
    boolean f37810b = false;

    /* renamed from: c */
    private final LinkedBlockingQueue<IBinder> f37811c = new LinkedBlockingQueue<>(1);

    /* renamed from: a */
    public IBinder m45831a() throws InterruptedException {
        if (this.f37810b) {
            throw new IllegalStateException();
        }
        this.f37810b = true;
        return this.f37811c.take();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        f37809a.execute(new Runnable() { // from class: com.huawei.hms.ads.identifier.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    System.currentTimeMillis();
                    ServiceConnectionC12628a.this.f37811c.offer(iBinder);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        System.currentTimeMillis();
    }
}
