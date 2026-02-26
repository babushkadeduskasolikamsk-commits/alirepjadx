package p764y;

import android.annotation.TargetApi;
import android.taobao.windvane.config.C0301a;
import android.text.TextUtils;
import android.util.LruCache;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;
import p235g0.AbstractC14663d;
import p235g0.AbstractC14671l;
import p235g0.AbstractC14673n;
import p502q.C20327n;
import p538r.C20569f;
import p538r.C20572i;
import p662v.C22309a;
import p662v.C22311c;
import p692w.C22604c;
import p692w.C22605d;
import p692w.C22606e;

/* renamed from: y.e */
/* loaded from: classes3.dex */
public class C23081e {

    /* renamed from: e */
    public static C23081e f68458e = null;

    /* renamed from: f */
    public static int f68459f = 1000;

    /* renamed from: a */
    public String f68460a = C23081e.class.getSimpleName();

    /* renamed from: c */
    public HashMap f68462c = new HashMap();

    /* renamed from: d */
    public final Object f68463d = new Object();

    /* renamed from: b */
    public LruCache f68461b = new LruCache(f68459f);

    public static synchronized C23081e getInstance() {
        try {
            if (f68458e == null) {
                f68458e = new C23081e();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f68458e;
    }

    @TargetApi(12)
    public String get(String str) {
        if (this.f68461b == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return ((C23077a) this.f68461b.get(str)).mHash;
    }

    public C23077a getAppResInfo(C22604c c22604c, String str) {
        C22606e.a aVarIsZcacheUrl;
        if (c22604c == null && (c22604c = C20569f.getAppInfoByUrl(str)) == null && (aVarIsZcacheUrl = C22309a.getLocGlobalConfig().isZcacheUrl(str)) != null) {
            c22604c = C22309a.getLocGlobalConfig().getAppInfo(aVarIsZcacheUrl.appName);
        }
        if (c22604c == null) {
            return null;
        }
        String zipResAbsolutePath = C20572i.getInstance().getZipResAbsolutePath(c22604c, C23082f.APP_RES_NAME, false);
        String strM51754j = AbstractC14673n.m51754j(str);
        if (this.f68461b.get(strM51754j) == null) {
            int iLastIndexOf = zipResAbsolutePath.lastIndexOf("/");
            if (iLastIndexOf < 0) {
                AbstractC14671l.m51719a(this.f68460a, "本地资源的绝对路径出错 path= " + zipResAbsolutePath);
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            int i11 = iLastIndexOf + 1;
            sb2.append(zipResAbsolutePath.substring(0, i11));
            sb2.append(C23082f.APP_RES_NAME);
            String string = sb2.toString();
            synchronized (this.f68463d) {
                try {
                    if (!new File(string).exists() && (c22604c.installedSeq != 0 || !c22604c.installedVersion.equals("0.0"))) {
                        c22604c.installedSeq = 0L;
                        c22604c.installedVersion = "0.0";
                        AbstractC14671l.m51727i("ZCache", "清理本地异常文件,name=[" + c22604c.name + "],seq=[" + c22604c.installedSeq + "]");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C22311c.getInstance().validRunningZipPackage(zipResAbsolutePath.substring(0, i11) + C23082f.APP_RES_INC_NAME);
            C22311c.getInstance().validRunningZipPackage(string);
        }
        return (C23077a) this.f68461b.get(strM51754j);
    }

    public double getAppSample(String str) {
        HashMap map;
        parseSampleMap(C0301a.f761b.f42375h);
        if (str == null || (map = this.f68462c) == null || map.size() <= 0) {
            return -1.0d;
        }
        try {
            double d11 = Double.parseDouble((String) this.f68462c.get(str));
            if (d11 < 0.0d || d11 > 1.0d) {
                return -1.0d;
            }
            return d11;
        } catch (Exception e11) {
            AbstractC14671l.m51719a(this.f68460a, "获取【" + str + "】采样率失败数据格式错误error :" + e11.getMessage());
            return -1.0d;
        }
    }

    @TargetApi(12)
    public int getLruSize() {
        LruCache lruCache = this.f68461b;
        if (lruCache != null) {
            return lruCache.size();
        }
        return 0;
    }

    public boolean isFileSecrity(String str, byte[] bArr, String str2, String str3) {
        try {
            AbstractC14671l.m51719a(this.f68460a, "开始安全校验 ");
            long jCurrentTimeMillis = System.currentTimeMillis();
            C23080d c23080d = new C23080d();
            try {
                boolean zIsFileSecrity = isFileSecrity(str, bArr, str2, c23080d, str3);
                if (C20327n.getPerformanceMonitor() != null) {
                    if (AbstractC14671l.m51726h()) {
                        AbstractC14671l.m51719a(this.f68460a, "  安全校验 埋点信息 utdata.verifyResTime=【" + c23080d.f68456b + "】  utdata.verifyTime=【" + c23080d.f68457c + "】  utdata.verifyError=【" + c23080d.f68455a + "】 LRUcache size =【 " + getLruSize() + "】");
                    }
                    C20327n.getPerformanceMonitor().didGetResourceVerifyCode(str, c23080d.f68456b, c23080d.f68457c, c23080d.f68455a, getLruSize());
                    if (!zIsFileSecrity && AbstractC14671l.m51726h()) {
                        AbstractC14671l.m51719a(this.f68460a, "  安全校验 失败 url=" + str);
                    }
                    if (AbstractC14671l.m51726h()) {
                        AbstractC14671l.m51719a(this.f68460a, "  安全校验 成功 result =" + zIsFileSecrity + "cost time【" + (System.currentTimeMillis() - jCurrentTimeMillis) + "】");
                    }
                }
                return zIsFileSecrity;
            } catch (Exception unused) {
                return false;
            }
        } catch (Exception unused2) {
            return false;
        }
    }

    public void parseSampleMap(String str) {
        try {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a(this.f68460a, "每个app的采样率配置信息  data = " + str);
            }
            this.f68462c = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.f68462c.put(next, jSONObject.getString(next));
            }
        } catch (Exception e11) {
            AbstractC14671l.m51722d(this.f68460a, "app的采样率配置信息  error = " + e11.getMessage());
        }
    }

    @TargetApi(12)
    public void put(String str, String str2, JSONObject jSONObject) {
        if (this.f68461b == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f68461b.put(str, new C23077a(str2, jSONObject));
    }

    public void setSampleMap(HashMap<String, String> map) {
        this.f68462c = map;
    }

    @TargetApi(12)
    public boolean isFileSecrity(String str, byte[] bArr, String str2, C23080d c23080d, String str3) {
        String strM51754j = AbstractC14673n.m51754j(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f68461b.get(strM51754j) == null) {
            int iLastIndexOf = str2.lastIndexOf("/");
            if (iLastIndexOf < 0) {
                AbstractC14671l.m51719a(this.f68460a, "本地资源的绝对路径出错 path= " + str2);
                return false;
            }
            StringBuilder sb2 = new StringBuilder();
            int i11 = iLastIndexOf + 1;
            sb2.append(str2.substring(0, i11));
            sb2.append(C23082f.APP_RES_NAME);
            String string = sb2.toString();
            int iValidRunningZipPackage = C22311c.getInstance().validRunningZipPackage(str2.substring(0, i11) + C23082f.APP_RES_INC_NAME);
            int iValidRunningZipPackage2 = C22311c.getInstance().validRunningZipPackage(string);
            int i12 = C22605d.SECCUSS;
            if (iValidRunningZipPackage != i12) {
                c23080d.f68455a = iValidRunningZipPackage;
            } else if (iValidRunningZipPackage2 != i12) {
                c23080d.f68455a = iValidRunningZipPackage2;
            }
            c23080d.f68456b = System.currentTimeMillis() - jCurrentTimeMillis;
            AbstractC14671l.m51722d(this.f68460a, "validRunningZipPackage all time =【" + c23080d.f68456b + "】");
            if (c23080d.f68455a != C22605d.SECCUSS) {
                return false;
            }
        }
        String strM51688d = AbstractC14663d.m51688d(bArr);
        c23080d.f68457c = System.currentTimeMillis() - jCurrentTimeMillis;
        LruCache lruCache = this.f68461b;
        if (lruCache != null && strM51688d.equals(lruCache.get(strM51754j))) {
            return true;
        }
        c23080d.f68455a = C22605d.ERR_MD5_RES;
        return false;
    }
}
