package android.support.v4.os;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.os.InterfaceC0287a;
import androidx.annotation.RestrictTo;

@SuppressLint({"BanParcelableUsage"})
@RestrictTo
/* loaded from: classes3.dex */
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new C0284a();

    /* renamed from: a */
    public final boolean f693a = false;

    /* renamed from: b */
    public final Handler f694b = null;

    /* renamed from: c */
    public InterfaceC0287a f695c;

    /* renamed from: android.support.v4.os.ResultReceiver$a */
    public class C0284a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResultReceiver createFromParcel(Parcel parcel) {
            return new ResultReceiver(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResultReceiver[] newArray(int i11) {
            return new ResultReceiver[i11];
        }
    }

    /* renamed from: android.support.v4.os.ResultReceiver$b */
    public class BinderC0285b extends InterfaceC0287a.a {
        public BinderC0285b() {
        }

        @Override // android.support.v4.os.InterfaceC0287a
        /* renamed from: P0 */
        public void mo896P0(int i11, Bundle bundle) {
            ResultReceiver resultReceiver = ResultReceiver.this;
            Handler handler = resultReceiver.f694b;
            if (handler != null) {
                handler.post(resultReceiver.new RunnableC0286c(i11, bundle));
            } else {
                resultReceiver.mo801a(i11, bundle);
            }
        }
    }

    /* renamed from: android.support.v4.os.ResultReceiver$c */
    public class RunnableC0286c implements Runnable {

        /* renamed from: a */
        public final int f697a;

        /* renamed from: b */
        public final Bundle f698b;

        public RunnableC0286c(int i11, Bundle bundle) {
            this.f697a = i11;
            this.f698b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResultReceiver.this.mo801a(this.f697a, this.f698b);
        }
    }

    public ResultReceiver(Parcel parcel) {
        this.f695c = InterfaceC0287a.a.m897u(parcel.readStrongBinder());
    }

    /* renamed from: a */
    public void mo801a(int i11, Bundle bundle) {
    }

    /* renamed from: b */
    public void m893b(int i11, Bundle bundle) {
        if (this.f693a) {
            Handler handler = this.f694b;
            if (handler != null) {
                handler.post(new RunnableC0286c(i11, bundle));
                return;
            } else {
                mo801a(i11, bundle);
                return;
            }
        }
        InterfaceC0287a interfaceC0287a = this.f695c;
        if (interfaceC0287a != null) {
            try {
                interfaceC0287a.mo896P0(i11, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        synchronized (this) {
            try {
                if (this.f695c == null) {
                    this.f695c = new BinderC0285b();
                }
                parcel.writeStrongBinder(this.f695c.asBinder());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
