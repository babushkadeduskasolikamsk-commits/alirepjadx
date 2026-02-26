package com.adjust.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class GooglePlayServicesClient {

    public static final class GooglePlayServicesInfo {
        private final String gpsAdid;
        private final Boolean trackingEnabled;

        public GooglePlayServicesInfo(String str, Boolean bool) {
            this.gpsAdid = str;
            this.trackingEnabled = bool;
        }

        public String getGpsAdid() {
            return this.gpsAdid;
        }

        public Boolean isTrackingEnabled() {
            return this.trackingEnabled;
        }
    }

    /* renamed from: com.adjust.sdk.GooglePlayServicesClient$a */
    public static final class ServiceConnectionC3912a implements ServiceConnection {

        /* renamed from: a */
        public final long f13267a;

        /* renamed from: b */
        public boolean f13268b = false;

        /* renamed from: c */
        public final LinkedBlockingQueue<IBinder> f13269c = new LinkedBlockingQueue<>(1);

        public ServiceConnectionC3912a(long j11) {
            this.f13267a = j11;
        }

        /* renamed from: a */
        public final IBinder m16576a() {
            if (this.f13268b) {
                throw new IllegalStateException();
            }
            this.f13268b = true;
            return this.f13269c.poll(this.f13267a, TimeUnit.MILLISECONDS);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) throws InterruptedException {
            try {
                this.f13269c.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public static GooglePlayServicesInfo getGooglePlayServicesInfo(Context context, long j11) throws PackageManager.NameNotFoundException, IOException {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Google Play Services info can't be accessed from the main thread");
        }
        context.getPackageManager().getPackageInfo("com.android.vending", 0);
        ServiceConnectionC3912a serviceConnectionC3912a = new ServiceConnectionC3912a(j11);
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        try {
            if (!context.bindService(intent, serviceConnectionC3912a, 1)) {
                throw new IOException("Google Play connection failed");
            }
            try {
                IBinder iBinderM16576a = serviceConnectionC3912a.m16576a();
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    iBinderM16576a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    parcelObtain = Parcel.obtain();
                    parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                        parcelObtain.writeInt(1);
                        iBinderM16576a.transact(2, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        boolean z11 = parcelObtain2.readInt() != 0;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return new GooglePlayServicesInfo(string, Boolean.valueOf(!z11));
                    } finally {
                    }
                } finally {
                }
            } catch (Exception e11) {
                throw e11;
            }
        } finally {
            context.unbindService(serviceConnectionC3912a);
        }
    }
}
