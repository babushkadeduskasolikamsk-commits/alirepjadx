package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import java.io.BufferedReader;
import java.io.FileReader;
import org.json.JSONObject;

/* renamed from: com.my.tracker.obfuscated.k0 */
/* loaded from: classes.dex */
public final class C12684k0 {

    /* renamed from: a */
    final C12691m f38054a;

    /* renamed from: b */
    final C12732w0 f38055b;

    /* renamed from: c */
    final Context f38056c;

    /* renamed from: com.my.tracker.obfuscated.k0$a */
    public static final class a {

        /* renamed from: a */
        public final int f38057a;

        /* renamed from: b */
        public final String f38058b;

        /* renamed from: c */
        public final String f38059c;

        public a(int i11, String str, String str2) {
            this.f38057a = i11;
            this.f38058b = str;
            this.f38059c = str2;
        }
    }

    public C12684k0(C12691m c12691m, C12732w0 c12732w0, Context context) {
        this.f38054a = c12691m;
        this.f38055b = c12732w0;
        this.f38056c = context.getApplicationContext();
    }

    /* renamed from: a */
    public a m46074a() {
        if (!this.f38055b.m46487r()) {
            C12728v0.m46439a("PreInstallHandler: tracking preinstall is disabled");
            return null;
        }
        a aVarM46077b = m46077b();
        if (aVarM46077b != null) {
            return aVarM46077b;
        }
        a aVarM46075a = m46075a(1);
        if (aVarM46075a != null) {
            return aVarM46075a;
        }
        if (this.f38055b.m46488s()) {
            return m46075a(2);
        }
        return null;
    }

    /* renamed from: b */
    public a m46077b() {
        String str = String.format("ro.mtpi.%s", this.f38055b.m46476g());
        String strM46426a = C12720t0.m46426a(str);
        if (TextUtils.isEmpty(strM46426a)) {
            C12728v0.m46439a("PreInstallHandler: empty data for source: 3");
            return null;
        }
        C12728v0.m46439a("PreInstallHandler: raw data in SystemProperties has been found: " + strM46426a);
        return m46071a(3, strM46426a, str);
    }

    @Deprecated
    /* renamed from: c */
    public void m46078c() {
        String strM46482m = this.f38055b.m46482m();
        if (TextUtils.isEmpty(strM46482m)) {
            return;
        }
        C12688l0 c12688l0M46097a = C12688l0.m46097a(this.f38056c);
        if (c12688l0M46097a.m46131o()) {
            return;
        }
        C12728v0.m46439a("PreInstallHandler: checking preinstall");
        try {
            String strM46073a = m46073a(this.f38056c.getPackageManager().getResourcesForApplication(strM46482m), this.f38056c.getPackageName(), strM46482m);
            c12688l0M46097a.m46135s();
            if (TextUtils.isEmpty(strM46073a)) {
                C12728v0.m46439a("PreInstallHandler: referrer is empty");
                return;
            }
            C12728v0.m46439a("PreInstallHandler: referrer " + strM46073a);
            this.f38054a.m46211a(strM46073a, AbstractC12670h.m46052b(this.f38056c), (Runnable) null);
            C12688l0.m46097a(this.f38056c).m46136t();
        } catch (Throwable unused) {
            C12728v0.m46439a("PreInstallHandler: unable to locate vendor app " + strM46482m);
        }
    }

    /* renamed from: a */
    public a m46075a(int i11) {
        String string;
        String str;
        StringBuilder sb2;
        String str2;
        if (i11 == 1) {
            str = "ro.mytracker.preinstall.path";
        } else {
            if (i11 != 2) {
                string = "PreInstallHandler: wrong property property key";
                C12728v0.m46439a(string);
                return null;
            }
            str = "ro.appsflyer.preinstall.path";
        }
        String strM46426a = C12720t0.m46426a(str);
        if (TextUtils.isEmpty(strM46426a)) {
            sb2 = new StringBuilder();
            str2 = "PreInstallHandler: empty path for source: ";
        } else {
            String strM46076a = m46076a(strM46426a);
            if (!TextUtils.isEmpty(strM46076a)) {
                C12728v0.m46439a("PreInstallHandler: raw data for source has been found: " + strM46076a);
                return m46071a(i11, strM46076a, strM46426a);
            }
            sb2 = new StringBuilder();
            str2 = "PreInstallHandler: empty data for source: ";
        }
        sb2.append(str2);
        sb2.append(i11);
        string = sb2.toString();
        C12728v0.m46439a(string);
        return null;
    }

    /* renamed from: a */
    public static a m46071a(int i11, String str, String str2) {
        try {
            C12728v0.m46439a("PreInstallHandler: converting raw data to json");
            return new a(i11, new JSONObject(str).toString(), str2);
        } catch (Throwable th2) {
            C12728v0.m46440a("PreInstallHandler error: exception when converting raw data to json", th2);
            try {
                C12728v0.m46439a("PreInstallHandler: converting raw data to json with pid");
                return new a(i11, new JSONObject().put(IpcMessageConstants.EXTRA_PID, str).toString(), str2);
            } catch (Throwable th3) {
                C12728v0.m46444b("PreInstallHandler error: exception when converting raw data to json with pid", th3);
                C12728v0.m46439a("PreInstallHandler: nothing has been found for source: " + i11);
                return null;
            }
        }
    }

    /* renamed from: a */
    public static C12684k0 m46072a(C12691m c12691m, C12732w0 c12732w0, Context context) {
        return new C12684k0(c12691m, c12732w0, context);
    }

    /* renamed from: a */
    public static String m46073a(Resources resources, String str, String str2) {
        int identifier = resources.getIdentifier(str + "_mytracker", "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    /* renamed from: a */
    public String m46076a(String str) {
        BufferedReader bufferedReader;
        String str2;
        int length;
        try {
            C12728v0.m46439a("PreInstallHandler: searching string in file " + str);
            str2 = this.f38056c.getPackageName() + "=";
            length = str2.length();
            bufferedReader = new BufferedReader(new FileReader(str));
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    C12728v0.m46439a("PreInstallHandler: processing string " + line);
                    if (line.startsWith(str2) && line.length() > length) {
                        String strSubstring = line.substring(length);
                        if (!TextUtils.isEmpty(strSubstring)) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused) {
                            }
                            return strSubstring;
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    C12728v0.m46444b("PreInstallHandler error: exception while retrieving data in file" + str, th);
                    if (bufferedReader != null) {
                        bufferedReader.close();
                        break;
                    }
                    return null;
                } catch (Throwable th4) {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    throw th4;
                }
            }
            try {
                bufferedReader.close();
                break;
            } catch (Throwable unused3) {
            }
        }
    }
}
