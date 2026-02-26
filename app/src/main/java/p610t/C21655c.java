package p610t;

import android.os.Environment;
import android.os.StatFs;
import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.packageapp.zipapp.data.ZipAppTypeEnum;
import android.taobao.windvane.packageapp.zipapp.data.ZipUpdateInfoEnum;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import p142d0.C13868a;
import p142d0.C13870c;
import p142d0.C13871d;
import p142d0.InterfaceC13869b;
import p202f.C14324f;
import p235g0.AbstractC14661b;
import p235g0.AbstractC14671l;
import p502q.C20315b;
import p502q.C20327n;
import p662v.C22309a;
import p692w.C22604c;
import p692w.C22606e;
import p764y.C23082f;

/* renamed from: t.c */
/* loaded from: classes3.dex */
public class C21655c {
    public static final long PER_APP_SPACE = 700000;

    /* renamed from: e */
    public static C21655c f64019e = null;

    /* renamed from: f */
    public static String f64020f = "WVpackageApp";

    /* renamed from: g */
    public static String f64021g = "lastDel";

    /* renamed from: h */
    public static String f64022h = "sp_ifno_key";

    /* renamed from: c */
    public b f64025c;

    /* renamed from: b */
    public HashMap f64024b = new HashMap();

    /* renamed from: d */
    public boolean f64026d = false;

    /* renamed from: a */
    public long f64023a = AbstractC14661b.m51677g(f64020f, f64021g, 0);

    /* renamed from: t.c$a */
    public class a implements Comparator {

        /* renamed from: a */
        public final /* synthetic */ Map f64027a;

        public a(Map map) {
            this.f64027a = map;
        }

        @Override // java.util.Comparator
        public int compare(C21653a c21653a, C21653a c21653a2) {
            C22604c c22604c = (C22604c) this.f64027a.get(c21653a.name);
            if (c22604c == null) {
                if (C21655c.this.f64024b.containsValue(c21653a)) {
                    C21655c.this.f64024b.remove(c21653a.name);
                }
                return -1;
            }
            C22604c c22604c2 = (C22604c) this.f64027a.get(c21653a2.name);
            if (c22604c2 == null) {
                if (C21655c.this.f64024b.containsValue(c21653a2)) {
                    C21655c.this.f64024b.remove(c21653a2.name);
                }
                return 1;
            }
            ZipAppTypeEnum appType = c22604c.getAppType();
            ZipAppTypeEnum zipAppTypeEnum = ZipAppTypeEnum.ZIP_APP_TYPE_ZCACHE;
            if (appType != zipAppTypeEnum && c22604c2.getAppType() == zipAppTypeEnum) {
                return -1;
            }
            if (c22604c.getAppType() == zipAppTypeEnum && c22604c2.getAppType() != zipAppTypeEnum) {
                return 1;
            }
            if (c22604c.getPriority() < 9 && c22604c2.getPriority() >= 9) {
                return -1;
            }
            if (c22604c.getPriority() >= 9 && c22604c2.getPriority() < 9) {
                return 1;
            }
            double d11 = c21653a.count;
            double priority = c22604c.getPriority();
            C14324f c14324f = C0301a.f761b;
            double d12 = d11 * ((priority * c14324f.f42369b) + 1.0d);
            double priority2 = c21653a2.count * ((c22604c2.getPriority() * c14324f.f42369b) + 1.0d);
            if (d12 != priority2) {
                return d12 < priority2 ? -1 : 1;
            }
            if (c22604c.getPriority() < c22604c2.getPriority()) {
                return -1;
            }
            if (c22604c.getPriority() > c22604c2.getPriority()) {
                return 1;
            }
            int i11 = c22604c.status;
            if (i11 == C23082f.ZIP_REMOVED && c22604c2.status == C23082f.ZIP_NEWEST) {
                return -1;
            }
            return ((i11 == C23082f.ZIP_NEWEST && c22604c2.status == C23082f.ZIP_REMOVED) || !c22604c.isOptional || c22604c2.isOptional) ? 1 : -1;
        }
    }

    /* renamed from: t.c$b */
    public interface b {
        void onUninstall(List<String> list);
    }

    /* renamed from: t.c$c */
    public static class c implements InterfaceC13869b {
        @Override // p142d0.InterfaceC13869b
        public C13870c onEvent(int i11, C13868a c13868a, Object... objArr) {
            if (i11 == 3003) {
                C21655c.getInstance().saveInfoSnippetToDiskInner();
                AbstractC14671l.m51719a("WVPackageAppCleanup", "onEvent  PAGE_destroy");
                return null;
            }
            if (i11 != 6001) {
                return null;
            }
            C21655c.getInstance().saveInfoSnippetToDisk();
            AbstractC14671l.m51719a("WVPackageAppCleanup", "onEvent  PACKAGE_UPLOAD_COMPLETE");
            return null;
        }
    }

    public static C21655c getInstance() {
        if (f64019e == null) {
            f64019e = new C21655c();
        }
        return f64019e;
    }

    /* renamed from: a */
    public final void m69379a(int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Map<String, C22604c> appsTable = C22309a.getLocGlobalConfig().getAppsTable();
        long jM69387i = m69387i();
        int iM69393o = m69393o();
        int size = appsTable.size();
        int i12 = size - iM69393o;
        int i13 = i12 < 0 ? 0 : i12;
        float fM69386h = m69386h(appsTable);
        int iM69385g = m69385g(appsTable, C23082f.ZIP_REMOVED);
        int iM69385g2 = m69385g(appsTable, C23082f.ZIP_NEWEST);
        float fM69392n = m69392n(iM69385g, iM69385g2);
        if (C20327n.getPackageMonitorInterface() != null) {
            C20327n.getPackageMonitorInterface().onStartCleanAppCache(jM69387i, iM69393o, size, i13, fM69386h, iM69385g, iM69385g2, fM69392n, i11);
        }
    }

    public void addInfoIfNeed(C22604c c22604c) {
        if (c22604c == null || TextUtils.isEmpty(c22604c.name) || this.f64024b.get(c22604c.name) != null) {
            return;
        }
        this.f64024b.put(c22604c.name, new C21653a(c22604c.name, 0L, 0L, c22604c.getPriority(), 0));
    }

    /* renamed from: b */
    public final boolean m69380b() {
        return this.f64023a + ((long) C0301a.f761b.f42392y) < System.currentTimeMillis();
    }

    /* renamed from: c */
    public final List m69381c(Map map) {
        ArrayList arrayList = new ArrayList(this.f64024b.values());
        try {
            Collections.sort(arrayList, new a(map));
        } catch (Throwable th2) {
            AbstractC14671l.m51722d("WVPackageAppCleanup", th2.getMessage());
        }
        return m69391m(map, arrayList);
    }

    public List<String> cleanUp(int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Map<String, C22604c> appsTable = C22309a.getLocGlobalConfig().getAppsTable();
        m69397s();
        m69379a(i11);
        List<String> listM69381c = m69381c(appsTable);
        if ((this.f64025c != null && listM69381c.size() > 0) || !C0301a.f761b.f42386s) {
            this.f64025c.onUninstall(listM69381c);
        }
        m69383e();
        saveInfoSnippetToDisk();
        return listM69381c;
    }

    /* renamed from: d */
    public final boolean m69382d() {
        return this.f64024b.size() != 0;
    }

    /* renamed from: e */
    public final void m69383e() {
        for (C21653a c21653a : this.f64024b.values()) {
            double d11 = c21653a.count;
            double dLog = Math.log(1.0d + d11);
            c21653a.count = dLog;
            if (dLog < 0.3d) {
                c21653a.count = 0.0d;
                AbstractC14671l.m51727i("WVPackageAppCleanup", c21653a.name + "visit count from : " + d11 + " to " + c21653a.count);
            }
        }
    }

    /* renamed from: f */
    public final long m69384f() {
        return m69387i() + m69389k();
    }

    /* renamed from: g */
    public final int m69385g(Map map, int i11) {
        C21653a c21653a;
        int i12 = 0;
        for (C22604c c22604c : map.values()) {
            if (c22604c.getAppType() != ZipAppTypeEnum.ZIP_APP_TYPE_ZCACHE && c22604c.status == i11 && (c21653a = (C21653a) this.f64024b.get(c22604c.name)) != null) {
                i12 = (int) (i12 + c21653a.count);
            }
        }
        return i12;
    }

    public HashMap<String, C21653a> getInfoMap() {
        return this.f64024b;
    }

    /* renamed from: h */
    public final float m69386h(Map map) {
        int i11 = 0;
        int i12 = 0;
        for (C22604c c22604c : map.values()) {
            if (c22604c.getAppType() != ZipAppTypeEnum.ZIP_APP_TYPE_ZCACHE) {
                if (c22604c.isOptional) {
                    i12++;
                }
                i11++;
            }
        }
        if (i11 == 0) {
            return 0.0f;
        }
        return i12 / i11;
    }

    /* renamed from: i */
    public final long m69387i() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            return new StatFs(Environment.getDataDirectory().getPath()).getAvailableBytes();
        } catch (RuntimeException e11) {
            C20315b.commitEvent(C20315b.EVENTID_ERROR, e11.toString(), "", "");
            return 2147483647L;
        }
    }

    public void init() {
        C13871d.m49175c().m49176a(new c());
        m69395q();
    }

    /* renamed from: j */
    public final int m69388j(Map map) {
        Iterator it = map.values().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (((C22604c) it.next()).isAppInstalled()) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: k */
    public final long m69389k() {
        if (C22309a.getLocGlobalConfig().isAvailableData()) {
            return m69388j(r0.getAppsTable()) * PER_APP_SPACE;
        }
        return 0L;
    }

    /* renamed from: l */
    public final int m69390l() {
        long jM69384f = m69384f();
        if (jM69384f < 52428800) {
            return 30;
        }
        return (jM69384f <= 52428800 || jM69384f >= C23082f.LIMITED_APP_SPACE) ? 150 : 75;
    }

    /* renamed from: m */
    public final List m69391m(Map map, List list) {
        int size = map.size() - m69393o();
        return size > 0 ? m69394p(map, list, size) : m69394p(map, list, 0);
    }

    /* renamed from: n */
    public final float m69392n(int i11, int i12) {
        int i13 = i12 + i11;
        if (i13 == 0) {
            return 0.0f;
        }
        return i11 / i13;
    }

    public boolean needInstall(C22604c c22604c) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m69395q();
        addInfoIfNeed(c22604c);
        C22606e locGlobalConfig = C22309a.getLocGlobalConfig();
        boolean z11 = !locGlobalConfig.isAvailableData() || m69388j(locGlobalConfig.getAppsTable()) < m69390l();
        if (m69380b()) {
            if (m69380b()) {
                m69398t();
                cleanUp(0);
            }
        } else if (!z11 && c22604c.getPriority() >= 9 && c22604c.status != C23082f.ZIP_REMOVED && c22604c.getAppType() != ZipAppTypeEnum.ZIP_APP_TYPE_ZCACHE) {
            m69398t();
            cleanUp(1);
            z11 = true;
        }
        if (c22604c.status == C23082f.ZIP_REMOVED || c22604c.getInfo() == ZipUpdateInfoEnum.ZIP_UPDATE_INFO_DELETE) {
            return false;
        }
        if (c22604c.getAppType() == ZipAppTypeEnum.ZIP_APP_TYPE_ZCACHE) {
            return true;
        }
        return z11;
    }

    /* renamed from: o */
    public final int m69393o() {
        long jM69384f = m69384f();
        if (jM69384f < 52428800) {
            return 30;
        }
        if (jM69384f <= 52428800 || jM69384f >= C23082f.LIMITED_APP_SPACE) {
            return C0301a.f761b.f42349I;
        }
        return 50;
    }

    /* renamed from: p */
    public final List m69394p(Map map, List list, int i11) {
        new ArrayList(list);
        if (i11 >= list.size()) {
            AbstractC14671l.m51722d("WVPackageAppCleanup", "缓存清理算法出错 ： 待清理的App数量不应大于清理队列中的长度");
        } else if (i11 != 0) {
            list = list.subList(i11, list.size());
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (int i12 = 0; i12 < list.size(); i12++) {
            arrayList.add(((C21653a) list.get(i12)).name);
        }
        return arrayList;
    }

    /* renamed from: q */
    public final void m69395q() {
        if (m69382d()) {
            return;
        }
        m69396r();
    }

    /* renamed from: r */
    public final void m69396r() {
        String strM51680j = AbstractC14661b.m51680j(f64020f, f64022h, "{}");
        if (TextUtils.isEmpty(strM51680j) || strM51680j.equals("{}")) {
            m69397s();
            return;
        }
        try {
            this.f64024b = new HashMap();
            JSONObject jSONObject = new JSONObject(strM51680j);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                C21653a c21653a = new C21653a();
                c21653a.count = jSONObjectOptJSONObject.optDouble("count");
                c21653a.name = jSONObjectOptJSONObject.optString("name");
                c21653a.failCount = jSONObjectOptJSONObject.optInt("failCount");
                c21653a.needReinstall = jSONObjectOptJSONObject.optBoolean("needReinstall");
                c21653a.lastAccessTime = jSONObjectOptJSONObject.optLong("lastAccessTime");
                this.f64024b.put(next, c21653a);
            }
        } catch (Exception e11) {
            AbstractC14671l.m51722d("WVPackageAppCleanup", "parse KEY_CLEAN_UP_INFO Exception:" + e11.getMessage());
        }
    }

    public void registerUninstallListener(b bVar) {
        this.f64025c = bVar;
    }

    /* renamed from: s */
    public final void m69397s() {
        C22606e locGlobalConfig = C22309a.getLocGlobalConfig();
        if (locGlobalConfig == null || !locGlobalConfig.isAvailableData()) {
            this.f64024b = new HashMap();
            return;
        }
        Map<String, C22604c> appsTable = locGlobalConfig.getAppsTable();
        for (String str : appsTable.keySet()) {
            C22604c c22604c = appsTable.get(str);
            if (this.f64024b.get(str) == null) {
                this.f64024b.put(str, new C21653a(c22604c.name, 0L, System.currentTimeMillis(), c22604c.getPriority(), 0));
            }
        }
    }

    @Deprecated
    public void saveInfoSnippetToDisk() {
        String jsonString;
        HashMap map = this.f64024b;
        if (map == null || map.size() != 0) {
            try {
                jsonString = C21654b.getJsonString(this.f64024b);
            } catch (Exception e11) {
                AbstractC14671l.m51722d("WVPackageAppCleanup", "saveInfoSnippetToDisk exception : " + e11.getMessage());
                jsonString = "{}";
            }
            AbstractC14661b.m51683m(f64020f, f64022h, jsonString);
        }
    }

    @Deprecated
    public void saveInfoSnippetToDiskInner() {
        String jsonString;
        HashMap map = this.f64024b;
        if (map == null || map.size() != 0) {
            if (!this.f64026d) {
                this.f64026d = false;
                return;
            }
            try {
                jsonString = C21654b.getJsonString(this.f64024b);
            } catch (Exception e11) {
                AbstractC14671l.m51722d("WVPackageAppCleanup", "saveInfoSnippetToDisk exception : " + e11.getMessage());
                jsonString = "{}";
            }
            AbstractC14661b.m51683m(f64020f, f64022h, jsonString);
        }
    }

    /* renamed from: t */
    public final void m69398t() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f64023a = jCurrentTimeMillis;
        AbstractC14661b.m51682l(f64020f, f64021g, jCurrentTimeMillis);
    }

    public void updateAccessTimes(String str, boolean z11) {
        m69395q();
        C21653a c21653a = (C21653a) this.f64024b.get(str);
        if (c21653a == null) {
            m69397s();
            c21653a = (C21653a) this.f64024b.get(str);
        }
        if (c21653a != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c21653a.lastAccessTime + C0301a.f761b.f42391x < jCurrentTimeMillis) {
                this.f64026d = true;
                c21653a.count += 1.0d;
                c21653a.lastAccessTime = jCurrentTimeMillis;
                if (z11) {
                    c21653a.failCount++;
                }
            }
        }
    }
}
