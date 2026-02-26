package p692w;

import android.taobao.windvane.packageapp.zipapp.data.ZipAppTypeEnum;
import android.taobao.windvane.packageapp.zipapp.data.ZipUpdateInfoEnum;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import p235g0.AbstractC14663d;
import p235g0.AbstractC14671l;
import p235g0.AbstractC14673n;
import p315j$.util.concurrent.ConcurrentHashMap;
import p538r.C20572i;
import p764y.C23082f;

/* renamed from: w.e */
/* loaded from: classes3.dex */
public class C22606e {

    /* renamed from: a */
    public String f67221a = "ZipGlobalConfig";

    /* renamed from: v */
    public String f67225v = "0";

    /* renamed from: i */
    public String f67224i = "0";
    public String online_v = null;

    /* renamed from: b */
    public Map f67222b = new ConcurrentHashMap();

    /* renamed from: c */
    public Hashtable f67223c = new Hashtable();

    /* renamed from: w.e$a */
    public static class a {
        public String appName;
        public String errorCode;
        public String path;
        public long seq;

        /* renamed from: v */
        public String f67226v;
    }

    public void addZcacheResConfig(String str, ArrayList<String> arrayList) {
        if (str == null || arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.f67223c.put(str, arrayList);
        AbstractC14671l.m51719a(this.f67221a, "ZcacheforDebug 新增zcache name:" + str);
    }

    public C22604c getAppInfo(String str) {
        if (isAvailableData()) {
            return (C22604c) this.f67222b.get(str);
        }
        return null;
    }

    public Map<String, C22604c> getAppsTable() {
        return this.f67222b;
    }

    public Hashtable<String, ArrayList<String>> getZcacheResConfig() {
        return this.f67223c;
    }

    public boolean isAllAppUpdated() {
        if (!isAvailableData()) {
            return true;
        }
        try {
            Iterator it = this.f67222b.entrySet().iterator();
            while (it.hasNext()) {
                C22604c c22604c = (C22604c) ((Map.Entry) it.next()).getValue();
                if (c22604c.status != C23082f.ZIP_REMOVED && c22604c.f67216s != c22604c.installedSeq) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean isAvailableData() {
        Map map = this.f67222b;
        return (map == null || map.isEmpty()) ? false : true;
    }

    public a isZcacheUrl(String str) {
        if (this.f67223c == null) {
            return null;
        }
        try {
            str = AbstractC14673n.m51754j(str);
            String strM51687c = AbstractC14663d.m51687c(str);
            for (Map.Entry entry : this.f67223c.entrySet()) {
                ArrayList arrayList = (ArrayList) entry.getValue();
                String str2 = (String) entry.getKey();
                if (arrayList != null && arrayList.contains(strM51687c)) {
                    C22604c c22604c = (C22604c) this.f67222b.get(str2);
                    if (this.f67222b != null && c22604c != null) {
                        a aVar = new a();
                        aVar.appName = c22604c.name;
                        aVar.f67226v = c22604c.f67218v;
                        aVar.path = C20572i.getInstance().getZipResAbsolutePath(c22604c, strM51687c, false);
                        aVar.seq = c22604c.f67216s;
                        return aVar;
                    }
                }
            }
            return null;
        } catch (Exception e11) {
            e11.printStackTrace();
            AbstractC14671l.m51719a(this.f67221a, "ZcacheforDebug 资源url 解析匹配异常，url=" + str);
            return null;
        }
    }

    public void putAppInfo2Table(String str, C22604c c22604c) {
        Map map;
        if (str == null || c22604c == null || c22604c.getAppType() == ZipAppTypeEnum.ZIP_APP_TYPE_REACT || c22604c.getAppType() == ZipAppTypeEnum.ZIP_APP_TYPE_UNKNOWN || (map = this.f67222b) == null) {
            return;
        }
        if (!map.containsKey(str)) {
            this.f67222b.put(str, c22604c);
            return;
        }
        C22604c c22604c2 = (C22604c) this.f67222b.get(str);
        if (c22604c.getInfo() == ZipUpdateInfoEnum.ZIP_UPDATE_INFO_DELETE) {
            if (!c22604c2.isOptional && c22604c.getAppType() != ZipAppTypeEnum.ZIP_APP_TYPE_ZCACHE) {
                c22604c2.isOptional = true;
                return;
            } else {
                c22604c2.status = C23082f.ZIP_REMOVED;
                c22604c2.f67215f = c22604c.f67215f;
                return;
            }
        }
        c22604c2.f67215f = c22604c.f67215f;
        long j11 = c22604c2.f67216s;
        long j12 = c22604c.f67216s;
        if (j11 > j12) {
            return;
        }
        c22604c2.f67216s = j12;
        c22604c2.f67218v = c22604c.f67218v;
        c22604c2.f67217t = c22604c.f67217t;
        c22604c2.f67219z = c22604c.f67219z;
        c22604c2.isOptional = c22604c.isOptional;
        c22604c2.isPreViewApp = c22604c.isPreViewApp;
        ArrayList<String> arrayList = c22604c.folders;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList<String> arrayList2 = c22604c2.folders;
            int size = arrayList2 == null ? -1 : arrayList2.size();
            AbstractC14671l.m51722d(this.f67221a + "-Folders", "Before replace: " + c22604c2.name + " [" + size + "] ");
            c22604c2.folders = c22604c.folders;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f67221a);
            sb2.append("-Folders");
            AbstractC14671l.m51722d(sb2.toString(), "Replace " + c22604c2.name + " folders to [" + c22604c.folders.size() + "] ");
        }
        if (!TextUtils.isEmpty(c22604c.mappingUrl)) {
            c22604c2.mappingUrl = c22604c.mappingUrl;
        }
        long j13 = c22604c.installedSeq;
        if (j13 > 0) {
            c22604c2.installedSeq = j13;
        }
        if (c22604c.installedVersion.equals("0.0")) {
            return;
        }
        c22604c2.installedVersion = c22604c.installedVersion;
    }

    public void removeAppInfoFromTable(String str) {
        Map map;
        if (str == null || (map = this.f67222b) == null) {
            return;
        }
        map.remove(str);
    }

    public void removeZcacheRes(String str) {
        if (str != null) {
            this.f67223c.remove(str);
            AbstractC14671l.m51719a(this.f67221a, "ZcacheforDebug 删除zcache name:" + str);
        }
    }

    public void reset() {
        this.f67225v = "0";
        this.f67224i = "0";
        if (isAvailableData()) {
            this.f67222b.clear();
        }
        Hashtable hashtable = this.f67223c;
        if (hashtable != null) {
            hashtable.clear();
        }
    }

    public void setZcacheResConfig(Hashtable<String, ArrayList<String>> hashtable) {
        Hashtable hashtable2 = this.f67223c;
        if (hashtable2 != null) {
            hashtable2.putAll(hashtable);
            if (AbstractC14671l.m51726h()) {
                String str = this.f67221a;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("ZcacheforDebug 设置Zcache 的url map size:");
                sb2.append(hashtable != null ? hashtable.size() : 0);
                AbstractC14671l.m51719a(str, sb2.toString());
            }
        }
    }
}
