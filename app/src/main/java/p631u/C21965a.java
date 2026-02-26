package p631u;

import android.text.TextUtils;
import java.util.Hashtable;
import java.util.Map;
import p142d0.C13871d;
import p235g0.AbstractC14667h;
import p502q.C20327n;
import p502q.InterfaceC20329p;
import p538r.C20567d;
import p692w.C22604c;

/* renamed from: u.a */
/* loaded from: classes3.dex */
public class C21965a {

    /* renamed from: a */
    public static Map f65374a = new Hashtable();

    /* renamed from: b */
    public static boolean f65375b = true;

    /* renamed from: c */
    public static long f65376c = 0;

    /* renamed from: u.a$b */
    public static class b {
        public long download_end;
        public long download_start;
        public String error_message;
        public int error_type;
        public boolean is_wifi;
        public long operate_end;
        public boolean success;
        public long update_start_time;
        public int update_type;

        public b() {
        }
    }

    public static void download(String str) {
        b bVar = (b) f65374a.get(str);
        if (bVar != null) {
            bVar.download_end = System.currentTimeMillis();
        }
    }

    public static void error(C22604c c22604c, int i11, String str) {
        b bVar = (b) f65374a.get(c22604c.getNameandVersion());
        if (bVar != null) {
            bVar.operate_end = System.currentTimeMillis();
            bVar.success = false;
            bVar.error_type = i11;
            bVar.error_message = str;
            upload(c22604c, bVar);
        }
        if (c22604c.isInstantApp) {
            C13871d.m49175c().m49181g(6007, c22604c.getZipUrl(), str, c22604c.name);
        } else {
            C13871d.m49175c().m49180f(6007, c22604c.getZipUrl(), str, c22604c.name);
        }
    }

    public static void start(String str, int i11) {
        b bVar = new b();
        bVar.download_start = System.currentTimeMillis();
        bVar.update_type = i11;
        if (!f65374a.containsKey(str)) {
            bVar.is_wifi = AbstractC14667h.m51712f();
            bVar.update_start_time = bVar.download_start;
        }
        f65374a.put(str, bVar);
        if (f65375b) {
            f65376c = System.currentTimeMillis() - C20567d.getInstance().pkgInitTime;
        }
    }

    public static void success(C22604c c22604c) {
        b bVar = (b) f65374a.get(c22604c.getNameandVersion());
        if (bVar != null) {
            bVar.operate_end = System.currentTimeMillis();
            bVar.success = true;
            upload(c22604c, bVar);
        }
    }

    public static void upload(C22604c c22604c, b bVar) {
        Map map;
        if (C20327n.getPackageMonitorInterface() != null) {
            if (f65375b) {
                C20327n.getPackageMonitorInterface().commitPackageUpdateStartInfo(f65376c, System.currentTimeMillis() - C20567d.getInstance().pkgInitTime);
                f65375b = false;
            }
            String nameandVersion = c22604c.getNameandVersion();
            int iIndexOf = nameandVersion.indexOf(95);
            String strSubstring = nameandVersion.substring(0, iIndexOf);
            String strSubstring2 = nameandVersion.substring(iIndexOf + 1);
            InterfaceC20329p packageMonitorInterface = C20327n.getPackageMonitorInterface();
            String strValueOf = String.valueOf(bVar.update_type);
            boolean z11 = bVar.success;
            long j11 = bVar.operate_end;
            long j12 = bVar.download_start;
            packageMonitorInterface.packageApp(c22604c, strSubstring, strSubstring2, strValueOf, z11, j11 - j12, bVar.download_end - j12, bVar.error_type, bVar.error_message, bVar.is_wifi, bVar.update_start_time);
            if (TextUtils.isEmpty(nameandVersion) || (map = f65374a) == null) {
                return;
            }
            map.remove(nameandVersion);
        }
    }
}
