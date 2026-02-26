package d00;

import a00.C0015e;
import android.accounts.Account;
import android.app.PendingIntent;
import android.content.AttributionSource;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.AbstractC8908b;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.GetServiceRequest;
import com.google.android.gms.common.internal.InterfaceC8929b;
import com.google.android.gms.common.internal.zzj;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p00.C19998a;
import p315j$.util.Objects;

/* renamed from: d00.c */
/* loaded from: classes.dex */
public abstract class AbstractC13880c {

    /* renamed from: A */
    public ConnectionResult f41235A;

    /* renamed from: B */
    public boolean f41236B;

    /* renamed from: C */
    public volatile zzj f41237C;

    /* renamed from: D */
    public AtomicInteger f41238D;

    /* renamed from: a */
    public int f41239a;

    /* renamed from: b */
    public long f41240b;

    /* renamed from: c */
    public long f41241c;

    /* renamed from: d */
    public int f41242d;

    /* renamed from: e */
    public long f41243e;

    /* renamed from: f */
    public volatile String f41244f;

    /* renamed from: g */
    public C13912m1 f41245g;

    /* renamed from: h */
    public final Context f41246h;

    /* renamed from: i */
    public final Looper f41247i;

    /* renamed from: j */
    public final AbstractC13889f f41248j;

    /* renamed from: k */
    public final C0015e f41249k;

    /* renamed from: l */
    public final Handler f41250l;

    /* renamed from: m */
    public final Object f41251m;

    /* renamed from: n */
    public final Object f41252n;

    /* renamed from: o */
    public InterfaceC13898i f41253o;

    /* renamed from: p */
    public c f41254p;

    /* renamed from: q */
    public IInterface f41255q;

    /* renamed from: r */
    public final ArrayList f41256r;

    /* renamed from: s */
    public ServiceConnectionC13876a1 f41257s;

    /* renamed from: t */
    public int f41258t;

    /* renamed from: u */
    public final a f41259u;

    /* renamed from: v */
    public final b f41260v;

    /* renamed from: w */
    public final int f41261w;

    /* renamed from: x */
    public final String f41262x;

    /* renamed from: y */
    public volatile String f41263y;

    /* renamed from: z */
    public volatile C19998a f41264z;

    /* renamed from: F */
    public static final Feature[] f41234F = new Feature[0];

    /* renamed from: E */
    public static final String[] f41233E = {"service_esmobile", "service_googleme"};

    /* renamed from: d00.c$a */
    public interface a {
        void onConnected(Bundle bundle);

        void onConnectionSuspended(int i11);
    }

    /* renamed from: d00.c$b */
    public interface b {
        void onConnectionFailed(ConnectionResult connectionResult);
    }

    /* renamed from: d00.c$c */
    public interface c {
        /* renamed from: a */
        void mo14664a(ConnectionResult connectionResult);
    }

    /* renamed from: d00.c$d */
    public class d implements c {

        /* renamed from: a */
        public final /* synthetic */ AbstractC13880c f41265a;

        public d(AbstractC13880c abstractC13880c) {
            Objects.requireNonNull(abstractC13880c);
            this.f41265a = abstractC13880c;
        }

        @Override // d00.AbstractC13880c.c
        /* renamed from: a */
        public final void mo14664a(ConnectionResult connectionResult) {
            if (connectionResult.m33989x0()) {
                AbstractC13880c abstractC13880c = this.f41265a;
                abstractC13880c.m49231m(null, abstractC13880c.mo49199G());
            } else {
                AbstractC13880c abstractC13880c2 = this.f41265a;
                if (abstractC13880c2.m49228j0() != null) {
                    abstractC13880c2.m49228j0().onConnectionFailed(connectionResult);
                }
            }
        }
    }

    /* renamed from: d00.c$e */
    /* loaded from: classes5.dex */
    public interface e {
        /* renamed from: a */
        void mo14619a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC13880c(Context context, Looper looper, int i11, a aVar, b bVar, String str) {
        AbstractC13889f abstractC13889fM49275b = AbstractC13889f.m49275b(context);
        C0015e c0015eM31h = C0015e.m31h();
        AbstractC13910m.m49335l(aVar);
        AbstractC13910m.m49335l(bVar);
        this(context, looper, abstractC13889fM49275b, c0015eM31h, i11, aVar, bVar, str);
    }

    /* renamed from: A */
    public Executor mo49194A() {
        return null;
    }

    /* renamed from: B */
    public Bundle m49195B() {
        return null;
    }

    /* renamed from: C */
    public final Context m49196C() {
        return this.f41246h;
    }

    /* renamed from: D */
    public int m49197D() {
        return this.f41261w;
    }

    /* renamed from: E */
    public Bundle mo34436E() {
        return new Bundle();
    }

    /* renamed from: F */
    public String m49198F() {
        return null;
    }

    /* renamed from: G */
    public Set mo49199G() {
        return Collections.EMPTY_SET;
    }

    /* renamed from: H */
    public final IInterface m49200H() {
        IInterface iInterface;
        synchronized (this.f41251m) {
            try {
                if (this.f41258t == 5) {
                    throw new DeadObjectException();
                }
                m49239v();
                IInterface iInterface2 = this.f41255q;
                AbstractC13910m.m49336m(iInterface2, "Client is connected but service is null");
                iInterface = iInterface2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iInterface;
    }

    /* renamed from: I */
    public abstract String mo34340I();

    /* renamed from: J */
    public abstract String mo34341J();

    /* renamed from: K */
    public String m49201K() {
        return "com.google.android.gms";
    }

    /* renamed from: L */
    public ConnectionTelemetryConfiguration m49202L() {
        zzj zzjVar = this.f41237C;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.f28290d;
    }

    /* renamed from: M */
    public boolean mo34342M() {
        return mo34034p() >= 211700000;
    }

    /* renamed from: N */
    public boolean m49203N() {
        return this.f41237C != null;
    }

    /* renamed from: O */
    public void m49204O(IInterface iInterface) {
        this.f41241c = System.currentTimeMillis();
    }

    /* renamed from: P */
    public void m49205P(ConnectionResult connectionResult) {
        this.f41242d = connectionResult.m33986i();
        this.f41243e = System.currentTimeMillis();
    }

    /* renamed from: Q */
    public void mo34694Q(int i11) {
        this.f41239a = i11;
        this.f41240b = System.currentTimeMillis();
    }

    /* renamed from: R */
    public void m49206R(int i11, IBinder iBinder, Bundle bundle, int i12) {
        C13879b1 c13879b1 = new C13879b1(this, i11, iBinder, bundle);
        Handler handler = this.f41250l;
        handler.sendMessage(handler.obtainMessage(1, i12, -1, c13879b1));
    }

    /* renamed from: S */
    public boolean m49207S() {
        return false;
    }

    /* renamed from: T */
    public void m49208T(C19998a c19998a) {
        this.f41264z = c19998a;
    }

    /* renamed from: U */
    public void m49209U(String str) {
        this.f41263y = str;
    }

    /* renamed from: V */
    public void m49210V(int i11) {
        int i12 = this.f41238D.get();
        Handler handler = this.f41250l;
        handler.sendMessage(handler.obtainMessage(6, i12, i11));
    }

    /* renamed from: W */
    public void m49211W(c cVar, int i11, PendingIntent pendingIntent) {
        AbstractC13910m.m49336m(cVar, "Connection progress callbacks cannot be null.");
        this.f41254p = cVar;
        int i12 = this.f41238D.get();
        Handler handler = this.f41250l;
        handler.sendMessage(handler.obtainMessage(3, i12, i11, pendingIntent));
    }

    /* renamed from: X */
    public boolean mo34343X() {
        return false;
    }

    /* renamed from: Y */
    public final String m49212Y() {
        String str = this.f41262x;
        return str == null ? this.f41246h.getClass().getName() : str;
    }

    /* renamed from: Z */
    public final void m49213Z(int i11, Bundle bundle, int i12) {
        C13882c1 c13882c1 = new C13882c1(this, i11, bundle);
        Handler handler = this.f41250l;
        handler.sendMessage(handler.obtainMessage(7, i12, -1, c13882c1));
    }

    /* renamed from: a0 */
    public final /* synthetic */ void m49214a0(zzj zzjVar) {
        this.f41237C = zzjVar;
        if (mo34343X()) {
            ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzjVar.f28290d;
            C13913n.m49345b().m49347c(connectionTelemetryConfiguration == null ? null : connectionTelemetryConfiguration.m34100Q0());
        }
    }

    /* renamed from: b */
    public boolean m49215b() {
        boolean z11;
        synchronized (this.f41251m) {
            z11 = this.f41258t == 4;
        }
        return z11;
    }

    /* renamed from: b0 */
    public final /* synthetic */ void m49216b0(int i11, IInterface iInterface) {
        m49233n0(i11, null);
    }

    /* renamed from: c */
    public boolean mo34024c() {
        return false;
    }

    /* renamed from: c0 */
    public final /* synthetic */ boolean m49217c0(int i11, int i12, IInterface iInterface) {
        synchronized (this.f41251m) {
            try {
                if (this.f41258t != i11) {
                    return false;
                }
                m49233n0(i12, iInterface);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d0 */
    public final /* synthetic */ void m49218d0(int i11) {
        int i12;
        int i13;
        synchronized (this.f41251m) {
            i12 = this.f41258t;
        }
        if (i12 == 3) {
            this.f41236B = true;
            i13 = 5;
        } else {
            i13 = 4;
        }
        Handler handler = this.f41250l;
        handler.sendMessage(handler.obtainMessage(i13, this.f41238D.get(), 16));
    }

    public void disconnect() {
        this.f41238D.incrementAndGet();
        ArrayList arrayList = this.f41256r;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((AbstractC13940y0) arrayList.get(i11)).m49384d();
                }
                arrayList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f41252n) {
            this.f41253o = null;
        }
        m49233n0(1, null);
    }

    /* renamed from: e */
    public void mo34025e(String str) {
        this.f41244f = str;
        disconnect();
    }

    /* renamed from: e0 */
    public final /* synthetic */ boolean m49219e0() throws ClassNotFoundException {
        if (this.f41236B || TextUtils.isEmpty(mo34340I()) || TextUtils.isEmpty(m49198F())) {
            return false;
        }
        try {
            Class.forName(mo34340I());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: f */
    public boolean m49220f() {
        boolean z11;
        synchronized (this.f41251m) {
            int i11 = this.f41258t;
            z11 = true;
            if (i11 != 2 && i11 != 3) {
                z11 = false;
            }
        }
        return z11;
    }

    /* renamed from: f0 */
    public final /* synthetic */ Object m49221f0() {
        return this.f41252n;
    }

    /* renamed from: g */
    public String m49222g() {
        C13912m1 c13912m1;
        if (!m49215b() || (c13912m1 = this.f41245g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return c13912m1.m49343b();
    }

    /* renamed from: g0 */
    public final /* synthetic */ void m49223g0(InterfaceC13898i interfaceC13898i) {
        this.f41253o = interfaceC13898i;
    }

    /* renamed from: h */
    public void m49224h(e eVar) {
        eVar.mo14619a();
    }

    /* renamed from: h0 */
    public final /* synthetic */ ArrayList m49225h0() {
        return this.f41256r;
    }

    /* renamed from: i0 */
    public final /* synthetic */ a m49226i0() {
        return this.f41259u;
    }

    /* renamed from: j */
    public boolean m49227j() {
        return true;
    }

    /* renamed from: j0 */
    public final /* synthetic */ b m49228j0() {
        return this.f41260v;
    }

    /* renamed from: k */
    public boolean mo34030k() {
        return false;
    }

    /* renamed from: k0 */
    public final /* synthetic */ ConnectionResult m49229k0() {
        return this.f41235A;
    }

    /* renamed from: l0 */
    public final /* synthetic */ void m49230l0(ConnectionResult connectionResult) {
        this.f41235A = connectionResult;
    }

    /* renamed from: m */
    public void m49231m(InterfaceC8929b interfaceC8929b, Set set) {
        AttributionSource attributionSourceM64259a;
        Bundle bundleMo34436E = mo34436E();
        String attributionTag = (Build.VERSION.SDK_INT < 31 || this.f41264z == null || (attributionSourceM64259a = this.f41264z.m64259a()) == null || attributionSourceM64259a.getAttributionTag() == null) ? this.f41263y : attributionSourceM64259a.getAttributionTag();
        String str = attributionTag;
        int i11 = this.f41261w;
        int i12 = C0015e.f20a;
        Scope[] scopeArr = GetServiceRequest.f28241o;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.f28242p;
        GetServiceRequest getServiceRequest = new GetServiceRequest(6, i11, i12, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.f28246d = this.f41246h.getPackageName();
        getServiceRequest.f28249g = bundleMo34436E;
        if (set != null) {
            getServiceRequest.f28248f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (mo34030k()) {
            Account accountMo49241y = mo49241y();
            if (accountMo49241y == null) {
                accountMo49241y = new Account("<<default account>>", "com.google");
            }
            getServiceRequest.f28250h = accountMo49241y;
            if (interfaceC8929b != null) {
                getServiceRequest.f28247e = interfaceC8929b.asBinder();
            }
        } else if (m49207S()) {
            getServiceRequest.f28250h = mo49241y();
        }
        getServiceRequest.f28251i = f41234F;
        getServiceRequest.f28252j = mo34345z();
        if (mo34343X()) {
            getServiceRequest.f28255m = true;
        }
        try {
            try {
                synchronized (this.f41252n) {
                    try {
                        InterfaceC13898i interfaceC13898i = this.f41253o;
                        if (interfaceC13898i != null) {
                            interfaceC13898i.mo49299C0(new BinderC13942z0(this, this.f41238D.get()), getServiceRequest);
                        }
                    } finally {
                    }
                }
            } catch (DeadObjectException unused) {
                m49210V(3);
            } catch (SecurityException e11) {
                throw e11;
            }
        } catch (RemoteException | RuntimeException unused2) {
            m49206R(8, null, null, this.f41238D.get());
        }
    }

    /* renamed from: m0 */
    public final /* synthetic */ boolean m49232m0() {
        return this.f41236B;
    }

    /* renamed from: n0 */
    public final void m49233n0(int i11, IInterface iInterface) {
        C13912m1 c13912m1;
        AbstractC13910m.m49324a((i11 == 4) == (iInterface != null));
        synchronized (this.f41251m) {
            try {
                this.f41258t = i11;
                this.f41255q = iInterface;
                Bundle bundle = null;
                if (i11 == 1) {
                    ServiceConnectionC13876a1 serviceConnectionC13876a1 = this.f41257s;
                    if (serviceConnectionC13876a1 != null) {
                        AbstractC13889f abstractC13889f = this.f41248j;
                        String strM49342a = this.f41245g.m49342a();
                        AbstractC13910m.m49335l(strM49342a);
                        abstractC13889f.m49280f(strM49342a, this.f41245g.m49343b(), 4225, serviceConnectionC13876a1, m49212Y(), this.f41245g.m49344c());
                        this.f41257s = null;
                    }
                } else if (i11 == 2 || i11 == 3) {
                    ServiceConnectionC13876a1 serviceConnectionC13876a12 = this.f41257s;
                    if (serviceConnectionC13876a12 != null && (c13912m1 = this.f41245g) != null) {
                        String strM49342a2 = c13912m1.m49342a();
                        String strM49343b = c13912m1.m49343b();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(strM49342a2).length() + 70 + String.valueOf(strM49343b).length());
                        sb2.append("Calling connect() while still connected, missing disconnect() for ");
                        sb2.append(strM49342a2);
                        sb2.append(" on ");
                        sb2.append(strM49343b);
                        Log.e("GmsClient", sb2.toString());
                        AbstractC13889f abstractC13889f2 = this.f41248j;
                        String strM49342a3 = this.f41245g.m49342a();
                        AbstractC13910m.m49335l(strM49342a3);
                        abstractC13889f2.m49280f(strM49342a3, this.f41245g.m49343b(), 4225, serviceConnectionC13876a12, m49212Y(), this.f41245g.m49344c());
                        this.f41238D.incrementAndGet();
                    }
                    ServiceConnectionC13876a1 serviceConnectionC13876a13 = new ServiceConnectionC13876a1(this, this.f41238D.get());
                    this.f41257s = serviceConnectionC13876a13;
                    C13912m1 c13912m12 = (this.f41258t != 3 || m49198F() == null) ? new C13912m1(m49201K(), mo34341J(), false, 4225, mo34342M()) : new C13912m1(m49196C().getPackageName(), m49198F(), true, 4225, false);
                    this.f41245g = c13912m12;
                    if (c13912m12.m49344c() && mo34034p() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f41245g.m49342a())));
                    }
                    AbstractC13889f abstractC13889f3 = this.f41248j;
                    String strM49342a4 = this.f41245g.m49342a();
                    AbstractC13910m.m49335l(strM49342a4);
                    ConnectionResult connectionResultMo49279e = abstractC13889f3.mo49279e(new C13897h1(strM49342a4, this.f41245g.m49343b(), 4225, this.f41245g.m49344c()), serviceConnectionC13876a13, m49212Y(), mo49194A());
                    if (!connectionResultMo49279e.m33989x0()) {
                        new StringBuilder(String.valueOf(this.f41245g.m49342a()).length() + 34 + String.valueOf(this.f41245g.m49343b()).length());
                        int iM33986i = connectionResultMo49279e.m33986i() == -1 ? 16 : connectionResultMo49279e.m33986i();
                        if (connectionResultMo49279e.m33988t() != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", connectionResultMo49279e.m33988t());
                        }
                        m49213Z(iM33986i, bundle, this.f41238D.get());
                    }
                } else if (i11 == 4) {
                    AbstractC13910m.m49335l(iInterface);
                    m49204O(iInterface);
                }
            } finally {
            }
        }
    }

    /* renamed from: o */
    public void m49234o(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i11;
        IInterface iInterface;
        InterfaceC13898i interfaceC13898i;
        long j11;
        synchronized (this.f41251m) {
            i11 = this.f41258t;
            iInterface = this.f41255q;
        }
        synchronized (this.f41252n) {
            interfaceC13898i = this.f41253o;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        if (i11 == 1) {
            printWriter.print("DISCONNECTED");
        } else if (i11 == 2) {
            printWriter.print("REMOTE_CONNECTING");
        } else if (i11 == 3) {
            printWriter.print("LOCAL_CONNECTING");
        } else if (i11 == 4) {
            printWriter.print("CONNECTED");
        } else if (i11 != 5) {
            printWriter.print("UNKNOWN");
        } else {
            printWriter.print("DISCONNECTING");
        }
        printWriter.append(" mService=");
        if (iInterface == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) mo34340I()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (interfaceC13898i == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(interfaceC13898i.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.f41241c > 0) {
            PrintWriter printWriterAppend = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j12 = this.f41241c;
            String str2 = simpleDateFormat.format(new Date(j12));
            j11 = 0;
            StringBuilder sb2 = new StringBuilder(String.valueOf(j12).length() + 1 + String.valueOf(str2).length());
            sb2.append(j12);
            sb2.append(" ");
            sb2.append(str2);
            printWriterAppend.println(sb2.toString());
        } else {
            j11 = 0;
        }
        if (this.f41240b > j11) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i12 = this.f41239a;
            if (i12 == 1) {
                printWriter.append("CAUSE_SERVICE_DISCONNECTED");
            } else if (i12 == 2) {
                printWriter.append("CAUSE_NETWORK_LOST");
            } else if (i12 != 3) {
                printWriter.append((CharSequence) String.valueOf(i12));
            } else {
                printWriter.append("CAUSE_DEAD_OBJECT_EXCEPTION");
            }
            PrintWriter printWriterAppend2 = printWriter.append(" lastSuspendedTime=");
            long j13 = this.f41240b;
            String str3 = simpleDateFormat.format(new Date(j13));
            StringBuilder sb3 = new StringBuilder(String.valueOf(j13).length() + 1 + String.valueOf(str3).length());
            sb3.append(j13);
            sb3.append(" ");
            sb3.append(str3);
            printWriterAppend2.println(sb3.toString());
        }
        if (this.f41243e > j11) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) AbstractC8908b.m34039a(this.f41242d));
            PrintWriter printWriterAppend3 = printWriter.append(" lastFailedTime=");
            long j14 = this.f41243e;
            String str4 = simpleDateFormat.format(new Date(j14));
            StringBuilder sb4 = new StringBuilder(String.valueOf(j14).length() + 1 + String.valueOf(str4).length());
            sb4.append(j14);
            sb4.append(" ");
            sb4.append(str4);
            printWriterAppend3.println(sb4.toString());
        }
    }

    /* renamed from: p */
    public abstract int mo34034p();

    /* renamed from: q */
    public final Feature[] m49235q() {
        zzj zzjVar = this.f41237C;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.f28288b;
    }

    /* renamed from: r */
    public String m49236r() {
        return this.f41244f;
    }

    /* renamed from: s */
    public void m49237s(c cVar) {
        AbstractC13910m.m49336m(cVar, "Connection progress callbacks cannot be null.");
        this.f41254p = cVar;
        m49233n0(2, null);
    }

    /* renamed from: t */
    public Intent mo34038t() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    /* renamed from: u */
    public void m49238u() {
        int iMo13j = this.f41249k.mo13j(this.f41246h, mo34034p());
        if (iMo13j == 0) {
            m49237s(new d(this));
        } else {
            m49233n0(1, null);
            m49211W(new d(this), iMo13j, null);
        }
    }

    /* renamed from: v */
    public final void m49239v() {
        if (!m49215b()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    /* renamed from: w */
    public abstract IInterface mo34344w(IBinder iBinder);

    /* renamed from: x */
    public boolean m49240x() {
        return false;
    }

    /* renamed from: y */
    public Account mo49241y() {
        return null;
    }

    /* renamed from: z */
    public Feature[] mo34345z() {
        return f41234F;
    }

    public AbstractC13880c(Context context, Looper looper, AbstractC13889f abstractC13889f, C0015e c0015e, int i11, a aVar, b bVar, String str) {
        this.f41244f = null;
        this.f41251m = new Object();
        this.f41252n = new Object();
        this.f41256r = new ArrayList();
        this.f41258t = 1;
        this.f41235A = null;
        this.f41236B = false;
        this.f41237C = null;
        this.f41238D = new AtomicInteger(0);
        AbstractC13910m.m49336m(context, "Context must not be null");
        this.f41246h = context;
        AbstractC13910m.m49336m(looper, "Looper must not be null");
        this.f41247i = looper;
        AbstractC13910m.m49336m(abstractC13889f, "Supervisor must not be null");
        this.f41248j = abstractC13889f;
        AbstractC13910m.m49336m(c0015e, "API availability must not be null");
        this.f41249k = c0015e;
        this.f41250l = new HandlerC13938x0(this, looper);
        this.f41261w = i11;
        this.f41259u = aVar;
        this.f41260v = bVar;
        this.f41262x = str;
    }
}
