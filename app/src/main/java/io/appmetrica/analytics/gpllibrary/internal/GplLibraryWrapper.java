package io.appmetrica.analytics.gpllibrary.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.LocationListener;
import android.os.Looper;
import androidx.annotation.NonNull;
import c10.InterfaceC3535e;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import java.util.concurrent.Executor;

/* loaded from: classes5.dex */
public class GplLibraryWrapper implements IGplLibraryWrapper {
    public static final String FUSED_PROVIDER = "fused";

    /* renamed from: a */
    private final InterfaceC3535e f45818a;

    /* renamed from: b */
    private final LocationListener f45819b;

    /* renamed from: c */
    private final LocationCallback f45820c;

    /* renamed from: d */
    private final Looper f45821d;

    /* renamed from: e */
    private final Executor f45822e;

    /* renamed from: f */
    private final long f45823f;

    /* renamed from: io.appmetrica.analytics.gpllibrary.internal.GplLibraryWrapper$1 */
    public static /* synthetic */ class C154611 {

        /* renamed from: a */
        static final /* synthetic */ int[] f45824a;

        static {
            int[] iArr = new int[Priority.values().length];
            f45824a = iArr;
            try {
                iArr[Priority.PRIORITY_LOW_POWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45824a[Priority.PRIORITY_BALANCED_POWER_ACCURACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45824a[Priority.PRIORITY_HIGH_ACCURACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class ClientProvider {

        /* renamed from: a */
        private final Context f45825a;

        public ClientProvider(Context context) {
            this.f45825a = context;
        }

        /* renamed from: a */
        public final InterfaceC3535e m53603a() {
            return new InterfaceC3535e(this.f45825a);
        }
    }

    public enum Priority {
        PRIORITY_NO_POWER,
        PRIORITY_LOW_POWER,
        PRIORITY_BALANCED_POWER_ACCURACY,
        PRIORITY_HIGH_ACCURACY
    }

    public GplLibraryWrapper(@NonNull Context context, @NonNull LocationListener locationListener, @NonNull Looper looper, @NonNull Executor executor, long j11) throws Throwable {
        this(new ClientProvider(context), locationListener, looper, executor, j11);
    }

    @Override // io.appmetrica.analytics.gpllibrary.internal.IGplLibraryWrapper
    @SuppressLint({"MissingPermission"})
    public void startLocationUpdates(@NonNull Priority priority) throws Throwable {
        InterfaceC3535e interfaceC3535e = this.f45818a;
        LocationRequest locationRequestM36637g2 = LocationRequest.m36628i().m36637g2(this.f45823f);
        int i11 = C154611.f45824a[priority.ordinal()];
        interfaceC3535e.mo15510d(locationRequestM36637g2.m36638h2(i11 != 1 ? i11 != 2 ? i11 != 3 ? 105 : 100 : 102 : 104), this.f45820c, this.f45821d);
    }

    @Override // io.appmetrica.analytics.gpllibrary.internal.IGplLibraryWrapper
    public void stopLocationUpdates() throws Throwable {
        this.f45818a.mo15511e(this.f45820c);
    }

    @Override // io.appmetrica.analytics.gpllibrary.internal.IGplLibraryWrapper
    @SuppressLint({"MissingPermission"})
    public void updateLastKnownLocation() throws Throwable {
        this.f45818a.getLastLocation().mo37724h(this.f45822e, new GplOnSuccessListener(this.f45819b));
    }

    public GplLibraryWrapper(ClientProvider clientProvider, LocationListener locationListener, Looper looper, Executor executor, long j11) {
        this.f45818a = clientProvider.m53603a();
        this.f45819b = locationListener;
        this.f45821d = looper;
        this.f45822e = executor;
        this.f45823f = j11;
        this.f45820c = new GplLocationCallback(locationListener);
    }
}
