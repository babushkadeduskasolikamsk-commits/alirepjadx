package a00;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.zzp;
import com.google.android.gms.common.zzr;
import com.google.android.gms.common.zzt;
import com.google.android.gms.dynamite.DynamiteModule;
import d00.AbstractBinderC13926r0;
import d00.AbstractC13910m;
import d00.InterfaceC13928s0;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;
import n00.AbstractC19267a;
import n00.AbstractC19277k;
import q00.BinderC20341b;

/* renamed from: a00.z */
/* loaded from: classes5.dex */
public abstract class AbstractC0040z {

    /* renamed from: g */
    public static volatile InterfaceC13928s0 f62g;

    /* renamed from: i */
    public static Context f64i;

    /* renamed from: a */
    public static final AbstractBinderC0038x f56a = new BinderC0029o(AbstractBinderC0035u.m78D2("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"));

    /* renamed from: b */
    public static final AbstractBinderC0038x f57b = new BinderC0030p(AbstractBinderC0035u.m78D2("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"));

    /* renamed from: c */
    public static final AbstractBinderC0038x f58c = new BinderC0031q(AbstractBinderC0035u.m78D2("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));

    /* renamed from: d */
    public static final AbstractBinderC0038x f59d = new BinderC0032r(AbstractBinderC0035u.m78D2("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));

    /* renamed from: e */
    public static final AbstractBinderC0038x f60e = new BinderC0033s(AbstractBinderC0035u.m78D2("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));

    /* renamed from: f */
    public static final AbstractBinderC0038x f61f = new BinderC0034t(AbstractBinderC0035u.m78D2("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));

    /* renamed from: h */
    public static final Object f63h = new Object();

    /* renamed from: a */
    public static synchronized void m82a(Context context) {
        if (f64i == null) {
            if (context != null) {
                f64i = context.getApplicationContext();
            }
        }
    }

    /* renamed from: b */
    public static void m83b() {
        if (f62g != null) {
            return;
        }
        AbstractC13910m.m49335l(f64i);
        synchronized (f63h) {
            try {
                if (f62g == null) {
                    f62g = AbstractBinderC13926r0.m49363B2(DynamiteModule.m34209d(f64i, DynamiteModule.f28384f, "com.google.android.gms.googlecertificates").m34217c("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public static C0020g0 m84c(C0016e0 c0016e0) {
        C0020g0 c0020g0M62d;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            AbstractC13910m.m49335l(f64i);
            try {
                m83b();
                AbstractC13910m.m49335l(f64i);
                zzp zzpVarM39b = c0016e0.m39b(f64i);
                try {
                    zzr zzrVarMo49355f2 = c0016e0.m38a() ? f62g.mo49355f2(zzpVarM39b) : f62g.mo49358p2(zzpVarM39b);
                    if (zzrVarMo49355f2.zza()) {
                        c0020g0M62d = C0020g0.m63f(zzrVarMo49355f2.m34201d0(), zzrVarMo49355f2.m34203k());
                    } else {
                        String strM34202i = zzrVarMo49355f2.m34202i();
                        PackageManager.NameNotFoundException nameNotFoundException = zzrVarMo49355f2.m34204t() == 4 ? new PackageManager.NameNotFoundException() : null;
                        if (strM34202i == null) {
                            strM34202i = "error checking package certificate";
                        }
                        c0020g0M62d = C0020g0.m64g(zzrVarMo49355f2.m34201d0(), zzrVarMo49355f2.m34204t(), strM34202i, nameNotFoundException);
                    }
                } catch (RemoteException e11) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
                    c0020g0M62d = C0020g0.m62d("module call", e11);
                }
            } catch (DynamiteModule.LoadingException e12) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e12);
                c0020g0M62d = C0020g0.m62d("module init: ".concat(String.valueOf(e12.getMessage())), e12);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return c0020g0M62d;
        } catch (Throwable th2) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th2;
        }
    }

    /* renamed from: d */
    public static C0020g0 m85d(String str, AbstractBinderC0035u abstractBinderC0035u, boolean z11, boolean z12) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return m87f(str, abstractBinderC0035u, z11, z12);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    /* renamed from: e */
    public static /* synthetic */ String m86e(boolean z11, String str, AbstractBinderC0035u abstractBinderC0035u) throws NoSuchAlgorithmException {
        String str2 = (z11 || !m87f(str, abstractBinderC0035u, true, false).f33a) ? "not allowed" : "debug cert rejected";
        MessageDigest messageDigestM61899b = AbstractC19267a.m61899b("SHA-256");
        AbstractC13910m.m49335l(messageDigestM61899b);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", str2, str, AbstractC19277k.m61927a(messageDigestM61899b.digest(abstractBinderC0035u.mo79C2())), Boolean.valueOf(z11), "12451000.false");
    }

    /* renamed from: f */
    public static C0020g0 m87f(final String str, final AbstractBinderC0035u abstractBinderC0035u, final boolean z11, boolean z12) {
        try {
            m83b();
            AbstractC13910m.m49335l(f64i);
            try {
                return f62g.mo49357n0(new zzt(str, abstractBinderC0035u, z11, z12), BinderC20341b.m65073D2(f64i.getPackageManager())) ? C0020g0.m60b() : new C0018f0(new Callable() { // from class: a00.w
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return AbstractC0040z.m86e(z11, str, abstractBinderC0035u);
                    }
                }, null);
            } catch (RemoteException e11) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
                return C0020g0.m62d("module call", e11);
            }
        } catch (DynamiteModule.LoadingException e12) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e12);
            return C0020g0.m62d("module init: ".concat(String.valueOf(e12.getMessage())), e12);
        }
    }
}
