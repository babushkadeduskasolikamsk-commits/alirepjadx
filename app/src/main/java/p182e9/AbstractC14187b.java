package p182e9;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import p326j9.AbstractC17461k;

/* renamed from: e9.b */
/* loaded from: classes4.dex */
public abstract class AbstractC14187b {

    /* renamed from: a */
    public static b f41927a;

    /* renamed from: e9.b$b */
    public static final class b {

        /* renamed from: a */
        public final String f41928a;

        /* renamed from: b */
        public final boolean f41929b;

        public b(String str, boolean z11) {
            this.f41928a = str;
            this.f41929b = z11;
        }

        /* renamed from: a */
        public String m50165a() {
            return this.f41928a;
        }

        /* renamed from: b */
        public boolean m50166b() {
            return this.f41929b;
        }
    }

    /* renamed from: e9.b$d */
    public static final class d implements IInterface {

        /* renamed from: a */
        public IBinder f41932a;

        public d(IBinder iBinder) {
            this.f41932a = iBinder;
        }

        /* renamed from: B2 */
        public boolean m50168B2(boolean z11) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(z11 ? 1 : 0);
                this.f41932a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f41932a;
        }

        /* renamed from: u */
        public String m50169u() {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f41932a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    /* renamed from: a */
    public static b m50163a() {
        return f41927a;
    }

    /* renamed from: b */
    public static synchronized void m50164b(Context context) {
        if (f41927a != null) {
            return;
        }
        try {
            c cVar = new c();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            if (context.bindService(intent, cVar, 1)) {
                try {
                    try {
                        IBinder iBinderM50167a = cVar.m50167a();
                        if (iBinderM50167a != null) {
                            d dVar = new d(iBinderM50167a);
                            f41927a = new b(dVar.m50169u(), dVar.m50168B2(true));
                        }
                    } finally {
                        context.unbindService(cVar);
                    }
                } catch (Exception e11) {
                    AbstractC17461k.m57062s("GoogleAdvertisingIdClient", e11, new Object[0]);
                }
            }
        } catch (Throwable unused) {
        }
        if (f41927a == null) {
            f41927a = new b("", true);
        }
    }

    /* renamed from: e9.b$c */
    public static final class c implements ServiceConnection {

        /* renamed from: a */
        public boolean f41930a;

        /* renamed from: b */
        public final LinkedBlockingQueue f41931b;

        public c() {
            this.f41930a = false;
            this.f41931b = new LinkedBlockingQueue();
        }

        /* renamed from: a */
        public IBinder m50167a() {
            if (this.f41930a) {
                throw new IllegalStateException();
            }
            this.f41930a = true;
            return (IBinder) this.f41931b.poll(5L, TimeUnit.SECONDS);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws InterruptedException {
            try {
                this.f41931b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }
}
