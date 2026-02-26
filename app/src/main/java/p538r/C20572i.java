package p538r;

import android.app.Application;
import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.packageapp.zipapp.data.ZipAppTypeEnum;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p202f.C14319a;
import p235g0.AbstractC14671l;
import p418n.AbstractC19260a;
import p418n.AbstractC19261b;
import p502q.C20327n;
import p692w.C22604c;
import p764y.C23082f;

/* renamed from: r.i */
/* loaded from: classes.dex */
public class C20572i {

    /* renamed from: b */
    public static C20572i f60600b;

    /* renamed from: a */
    public String f60601a = "PackageApp-ZipAppFileManager";

    /* renamed from: r.i$a */
    /* loaded from: classes3.dex */
    public interface a {
    }

    public static C20572i getInstance() {
        if (f60600b == null) {
            synchronized (C20572i.class) {
                try {
                    if (f60600b == null) {
                        f60600b = new C20572i();
                    }
                } finally {
                }
            }
        }
        return f60600b;
    }

    /* renamed from: a */
    public final boolean m65769a(String str, String str2) {
        try {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    if (!file2.isDirectory()) {
                        file2.delete();
                    } else if (!str2.equals(file2.getName())) {
                        AbstractC19260a.m61813a(file2);
                    }
                }
                return true;
            }
            return false;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public final String m65770b(String str, boolean z11, boolean z12) {
        String str2 = "";
        if (C14319a.f42267y == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(C14319a.f42267y.getFilesDir().getAbsolutePath());
        String str3 = File.separator;
        sb2.append(str3);
        sb2.append(z11 ? C23082f.ZIPAPP_ROOT_TMP_DIR : z12 ? C23082f.ZIPAPP_ROOT_APPS_DIR : C23082f.ZIPAPP_ROOT_ZCACHE_DIR);
        if (str != null) {
            str2 = str3 + str;
        }
        sb2.append(str2);
        return sb2.toString();
    }

    /* renamed from: c */
    public final boolean m65771c(String str, byte[] bArr) {
        try {
            return AbstractC19260a.m61820h(str, ByteBuffer.wrap(bArr));
        } catch (Exception e11) {
            AbstractC14671l.m51722d(this.f60601a, "write file:[" + str + "]  exception:" + e11.getMessage());
            return false;
        }
    }

    public boolean clearAppsDir() {
        return AbstractC19260a.m61814b(new File(m65770b(null, false, true)), false);
    }

    public boolean clearTmpDir(String str, boolean z11) {
        return AbstractC19260a.m61814b(new File(m65770b(str, true, true)), z11);
    }

    public boolean clearZCacheDir() {
        return AbstractC19260a.m61814b(new File(m65770b(null, false, false)), false);
    }

    public boolean copyZipApp(C22604c c22604c) {
        return AbstractC19261b.m61823c(getZipRootDir(c22604c, true), m65770b(c22604c.name + "/" + c22604c.f67218v, false, ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP == c22604c.getAppType()));
    }

    public boolean createZipAppInitDir() {
        Application application = C14319a.f42267y;
        if (application == null) {
            return false;
        }
        File fileM61825e = AbstractC19261b.m61825e(application, C23082f.ZIPAPP_ROOT_APPS_DIR);
        AbstractC14671l.m51719a(this.f60601a, "createDir: dir[" + fileM61825e.getAbsolutePath() + "]:" + fileM61825e.exists());
        if (!fileM61825e.exists()) {
            return false;
        }
        File fileM61825e2 = AbstractC19261b.m61825e(C14319a.f42267y, C23082f.ZIPAPP_ROOT_TMP_DIR);
        AbstractC14671l.m51719a(this.f60601a, "createDir: dir[" + fileM61825e2.getAbsolutePath() + "]:" + fileM61825e2.exists());
        return fileM61825e2.exists();
    }

    public boolean deleteHisZipApp(C22604c c22604c) {
        return m65769a(m65770b(c22604c.name, false, ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP == c22604c.getAppType()), c22604c.f67218v);
    }

    public boolean deleteZipApp(C22604c c22604c, boolean z11) {
        File file = new File(m65770b(c22604c.name, z11, ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP == c22604c.getAppType()));
        if (file.exists()) {
            return AbstractC19260a.m61813a(file);
        }
        return true;
    }

    public String getDownLoadPath() {
        if (C14319a.f42267y == null) {
            return "";
        }
        return C14319a.f42267y.getFilesDir().getAbsolutePath() + File.separator + C23082f.ZIPAPP_DOWNLOAD__DIR;
    }

    public String getGlobalConfigPath(boolean z11) {
        return m65770b(C23082f.H5_APPS_NAME, z11, true);
    }

    public String getNewRootDir(C22604c c22604c) {
        return m65770b(c22604c.genMidPath(true), false, ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP == c22604c.getAppType());
    }

    public String getNewZipResAbsolutePath(C22604c c22604c, String str, boolean z11) {
        return m65770b(c22604c.genMidPath(true) + File.separator + str, z11, ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP == c22604c.getAppType());
    }

    public InputStream getPreloadInputStream(String str) {
        try {
            return C14319a.f42267y.getResources().getAssets().open(str);
        } catch (FileNotFoundException unused) {
            AbstractC14671l.m51727i(this.f60601a, "preload package not exists");
            return null;
        } catch (Exception unused2) {
            return null;
        }
    }

    public String getRootPath() {
        if (C14319a.f42267y == null) {
            return "";
        }
        return C14319a.f42267y.getFilesDir().getAbsolutePath() + File.separator + C23082f.ZIPAPP_ROOT_DIR;
    }

    public String getRootPathApps() {
        if (C14319a.f42267y == null) {
            return "";
        }
        return C14319a.f42267y.getFilesDir().getAbsolutePath() + File.separator + C23082f.ZIPAPP_ROOT_APPS_DIR;
    }

    public String getRootPathTmp() {
        if (C14319a.f42267y == null) {
            return "";
        }
        return C14319a.f42267y.getFilesDir().getAbsolutePath() + File.separator + C23082f.ZIPAPP_ROOT_TMP_DIR;
    }

    public String getZcacheConfigPath(boolean z11) {
        return m65770b(C23082f.H5_ZCACHE_MAP, z11, false);
    }

    public String getZipResAbsolutePath(C22604c c22604c, String str, boolean z11) {
        return m65770b(c22604c.genMidPath(z11) + File.separator + str, z11, ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP == c22604c.getAppType());
    }

    public String getZipRootDir(C22604c c22604c, boolean z11) {
        return m65770b(c22604c.genMidPath(z11), z11, ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP == c22604c.getAppType());
    }

    public String readFile(String str) {
        try {
            if (!AbstractC19260a.m61816d(str)) {
                AbstractC14671l.m51727i(this.f60601a, "file[" + str + "] not found");
                return null;
            }
            byte[] bArrM61818f = AbstractC19260a.m61818f(str);
            if (bArrM61818f != null && bArrM61818f.length >= 1) {
                return new String(bArrM61818f, C23082f.DEFAULT_ENCODING);
            }
            AbstractC14671l.m51739u(this.f60601a, "readConfig:[" + str + "] data is null");
            return null;
        } catch (Exception e11) {
            AbstractC14671l.m51722d(this.f60601a, "readFile:[" + str + "] exception:" + e11.getMessage());
            return null;
        }
    }

    public String readGlobalConfig(boolean z11) {
        return readFile(getGlobalConfigPath(z11));
    }

    public String readZcacheConfig(boolean z11) {
        return readFile(getZcacheConfigPath(z11));
    }

    public String readZipAppRes(C22604c c22604c, String str, boolean z11) {
        return readFile(getZipResAbsolutePath(c22604c, str, z11));
    }

    public byte[] readZipAppResByte(C22604c c22604c, String str, boolean z11) {
        return AbstractC19260a.m61818f(getZipResAbsolutePath(c22604c, str, z11));
    }

    public synchronized boolean saveGlobalConfig(byte[] bArr, boolean z11) {
        return m65771c(getGlobalConfigPath(z11), bArr);
    }

    public boolean saveZcacheConfig(byte[] bArr, boolean z11) {
        return m65771c(getZcacheConfigPath(z11), bArr);
    }

    public boolean saveZipAppRes(C22604c c22604c, String str, byte[] bArr, boolean z11) {
        return m65771c(getZipResAbsolutePath(c22604c, str, z11), bArr);
    }

    public String unZipToTmp(C22604c c22604c, String str) {
        AbstractC19260a.m61815c(getZipRootDir(c22604c, true));
        String strM61829i = "";
        try {
            File file = new File(str);
            if (!C0301a.f761b.f42368a0) {
                file.setReadOnly();
                strM61829i = AbstractC19261b.m61829i(str, getZipRootDir(c22604c, true));
                file.setWritable(true);
            } else if (AbstractC19261b.m61831k(str, getZipRootDir(c22604c, true))) {
                strM61829i = "success";
            }
            if (file.exists()) {
                file.delete();
                AbstractC14671l.m51719a(this.f60601a, "Delete temp file:" + str);
            }
            return strM61829i;
        } catch (Exception e11) {
            AbstractC14671l.m51740v(this.f60601a, "unZipToTemp", e11, new Object[0]);
            C20327n.getPackageMonitorInterface().commitFail("UnzipError", C0301a.f761b.f42368a0 ? -1 : -2, e11.getMessage(), c22604c.getZipUrl());
            return strM61829i;
        }
    }

    public void setZipDegradeDecider(a aVar) {
    }
}
