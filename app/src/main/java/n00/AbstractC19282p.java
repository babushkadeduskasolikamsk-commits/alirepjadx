package n00;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import com.google.android.gms.internal.common.AbstractC9126m;
import com.google.android.gms.internal.common.AbstractC9127n;
import com.google.android.gms.internal.common.AbstractC9131r;
import com.google.android.gms.internal.common.zzaa;
import d00.AbstractC13910m;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* renamed from: n00.p */
/* loaded from: classes5.dex */
public abstract class AbstractC19282p {

    /* renamed from: a */
    public static String f56492a;

    /* renamed from: b */
    public static int f56493b;

    /* renamed from: c */
    public static Boolean f56494c;

    /* renamed from: a */
    public static String m61942a() throws Throwable {
        BufferedReader bufferedReader;
        if (f56492a == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                f56492a = Application.getProcessName();
            } else {
                int iMyPid = f56493b;
                if (iMyPid == 0) {
                    iMyPid = Process.myPid();
                    f56493b = iMyPid;
                }
                String strTrim = null;
                strTrim = null;
                strTrim = null;
                BufferedReader bufferedReader2 = null;
                if (iMyPid > 0) {
                    try {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iMyPid).length() + 14);
                        sb2.append("/proc/");
                        sb2.append(iMyPid);
                        sb2.append("/cmdline");
                        String string = sb2.toString();
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            bufferedReader = new BufferedReader(new FileReader(string));
                            try {
                                String line = bufferedReader.readLine();
                                AbstractC13910m.m49335l(line);
                                strTrim = line.trim();
                            } catch (IOException unused) {
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedReader2 = bufferedReader;
                                AbstractC19278l.m61929a(bufferedReader2);
                                throw th;
                            }
                        } finally {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        }
                    } catch (IOException unused2) {
                        bufferedReader = null;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    AbstractC19278l.m61929a(bufferedReader);
                }
                f56492a = strTrim;
            }
        }
        return f56492a;
    }

    /* renamed from: b */
    public static boolean m61943b() {
        Boolean boolValueOf = f56494c;
        if (boolValueOf == null) {
            if (AbstractC19281o.m61937f()) {
                boolValueOf = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object objM34631a = AbstractC9127n.m34631a(Process.class, "isIsolated", new AbstractC9126m[0]);
                    Object[] objArr = new Object[0];
                    if (objM34631a == null) {
                        throw new zzaa(AbstractC9131r.m34639a("expected a non-null reference", objArr));
                    }
                    boolValueOf = (Boolean) objM34631a;
                } catch (ReflectiveOperationException unused) {
                    boolValueOf = Boolean.FALSE;
                }
            }
            f56494c = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }
}
