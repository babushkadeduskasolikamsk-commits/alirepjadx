package b00;

import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.tasks.Task;
import d00.AbstractC13880c;
import d00.C13913n;
import i10.InterfaceC15260e;
import n00.AbstractC19268b;

/* renamed from: b00.o1 */
/* loaded from: classes5.dex */
public final class C3188o1 implements InterfaceC15260e {

    /* renamed from: a */
    public final C3150f f11512a;

    /* renamed from: b */
    public final int f11513b;

    /* renamed from: c */
    public final C3133b f11514c;

    /* renamed from: d */
    public final long f11515d;

    /* renamed from: e */
    public final long f11516e;

    public C3188o1(C3150f c3150f, int i11, C3133b c3133b, long j11, long j12, String str, String str2) {
        this.f11512a = c3150f;
        this.f11513b = i11;
        this.f11514c = c3133b;
        this.f11515d = j11;
        this.f11516e = j12;
    }

    /* renamed from: a */
    public static C3188o1 m14806a(C3150f c3150f, int i11, C3133b c3133b) {
        boolean zM34107d0;
        if (!c3150f.m14699w()) {
            return null;
        }
        RootTelemetryConfiguration rootTelemetryConfigurationM49346a = C13913n.m49345b().m49346a();
        if (rootTelemetryConfigurationM49346a == null) {
            zM34107d0 = true;
        } else {
            if (!rootTelemetryConfigurationM49346a.m34110t()) {
                return null;
            }
            zM34107d0 = rootTelemetryConfigurationM49346a.m34107d0();
            C3144d1 c3144d1M14695s = c3150f.m14695s(c3133b);
            if (c3144d1M14695s != null) {
                if (!(c3144d1M14695s.m14653t() instanceof AbstractC13880c)) {
                    return null;
                }
                AbstractC13880c abstractC13880c = (AbstractC13880c) c3144d1M14695s.m14653t();
                if (abstractC13880c.m49203N() && !abstractC13880c.m49220f()) {
                    ConnectionTelemetryConfiguration connectionTelemetryConfigurationM14807b = m14807b(c3144d1M14695s, abstractC13880c, i11);
                    if (connectionTelemetryConfigurationM14807b == null) {
                        return null;
                    }
                    c3144d1M14695s.m14627E();
                    zM34107d0 = connectionTelemetryConfigurationM14807b.m34105x0();
                }
            }
        }
        return new C3188o1(c3150f, i11, c3133b, zM34107d0 ? System.currentTimeMillis() : 0L, zM34107d0 ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    /* renamed from: b */
    public static ConnectionTelemetryConfiguration m14807b(C3144d1 c3144d1, AbstractC13880c abstractC13880c, int i11) {
        int[] iArrM34103k;
        int[] iArrM34104t;
        ConnectionTelemetryConfiguration connectionTelemetryConfigurationM49202L = abstractC13880c.m49202L();
        if (connectionTelemetryConfigurationM49202L == null || !connectionTelemetryConfigurationM49202L.m34101d0() || ((iArrM34103k = connectionTelemetryConfigurationM49202L.m34103k()) != null ? !AbstractC19268b.m61900a(iArrM34103k, i11) : !((iArrM34104t = connectionTelemetryConfigurationM49202L.m34104t()) == null || !AbstractC19268b.m61900a(iArrM34104t, i11))) || c3144d1.m14626D() >= connectionTelemetryConfigurationM49202L.m34102i()) {
            return null;
        }
        return connectionTelemetryConfigurationM49202L;
    }

    @Override // i10.InterfaceC15260e
    public final void onComplete(Task task) {
        C3144d1 c3144d1M14695s;
        long j11;
        int i11;
        int i12;
        int i13;
        int i14;
        int iM33986i;
        long j12;
        long jCurrentTimeMillis;
        int iElapsedRealtime;
        C3150f c3150f = this.f11512a;
        if (c3150f.m14699w()) {
            RootTelemetryConfiguration rootTelemetryConfigurationM49346a = C13913n.m49345b().m49346a();
            if ((rootTelemetryConfigurationM49346a == null || rootTelemetryConfigurationM49346a.m34110t()) && (c3144d1M14695s = c3150f.m14695s(this.f11514c)) != null && (c3144d1M14695s.m14653t() instanceof AbstractC13880c)) {
                AbstractC13880c abstractC13880c = (AbstractC13880c) c3144d1M14695s.m14653t();
                long j13 = this.f11515d;
                boolean zM34107d0 = j13 > 0;
                int iM49197D = abstractC13880c.m49197D();
                if (rootTelemetryConfigurationM49346a != null) {
                    zM34107d0 &= rootTelemetryConfigurationM49346a.m34107d0();
                    int iM34108i = rootTelemetryConfigurationM49346a.m34108i();
                    int iM34109k = rootTelemetryConfigurationM49346a.m34109k();
                    int version = rootTelemetryConfigurationM49346a.getVersion();
                    if (!abstractC13880c.m49203N() || abstractC13880c.m49220f()) {
                        i12 = version;
                        j11 = j13;
                    } else {
                        ConnectionTelemetryConfiguration connectionTelemetryConfigurationM14807b = m14807b(c3144d1M14695s, abstractC13880c, this.f11513b);
                        if (connectionTelemetryConfigurationM14807b == null) {
                            return;
                        }
                        boolean z11 = connectionTelemetryConfigurationM14807b.m34105x0() && j13 > 0;
                        iM34109k = connectionTelemetryConfigurationM14807b.m34102i();
                        i12 = version;
                        j11 = j13;
                        zM34107d0 = z11;
                    }
                    i11 = iM34108i;
                    i13 = iM34109k;
                } else {
                    j11 = j13;
                    i11 = 5000;
                    i12 = 0;
                    i13 = 100;
                }
                if (task.mo37733q()) {
                    i14 = 0;
                    iM33986i = 0;
                } else {
                    if (task.mo37731o()) {
                        i14 = 100;
                    } else {
                        Exception excMo37728l = task.mo37728l();
                        if (excMo37728l instanceof ApiException) {
                            Status status = ((ApiException) excMo37728l).getStatus();
                            int iM34012t = status.m34012t();
                            ConnectionResult connectionResultM34010i = status.m34010i();
                            if (connectionResultM34010i == null) {
                                i14 = iM34012t;
                            } else {
                                iM33986i = connectionResultM34010i.m33986i();
                                i14 = iM34012t;
                            }
                        } else {
                            i14 = 101;
                        }
                    }
                    iM33986i = -1;
                }
                if (zM34107d0) {
                    long j14 = this.f11516e;
                    j12 = j11;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j14);
                } else {
                    j12 = 0;
                    jCurrentTimeMillis = 0;
                    iElapsedRealtime = -1;
                }
                c3150f.m14676B(new MethodInvocation(this.f11513b, i14, iM33986i, j12, jCurrentTimeMillis, null, null, iM49197D, iElapsedRealtime), i12, i11, i13);
            }
        }
    }
}
