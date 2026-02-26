package p692w;

import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.config.EnvEnum;
import android.taobao.windvane.packageapp.zipapp.data.ZipAppTypeEnum;
import android.taobao.windvane.packageapp.zipapp.data.ZipUpdateInfoEnum;
import android.taobao.windvane.packageapp.zipapp.data.ZipUpdateTypeEnum;
import android.text.TextUtils;
import java.util.ArrayList;
import p202f.C14319a;
import p202f.C14324f;
import p538r.C20570g;
import p764y.C23082f;

/* renamed from: w.c */
/* loaded from: classes3.dex */
public class C22604c {

    /* renamed from: a */
    public ZipAppTypeEnum f67212a;

    /* renamed from: b */
    public ZipUpdateTypeEnum f67213b;

    /* renamed from: c */
    public ZipUpdateInfoEnum f67214c;
    public String errorCode;
    public boolean isInUse;
    public int tempPriority;
    public String name = "";
    public String installedVersion = "0.0";
    public long installedSeq = 0;
    public int status = -1;
    public boolean isOptional = false;
    public String mappingUrl = "";
    public ArrayList<String> folders = new ArrayList<>();
    public boolean isPreViewApp = false;
    public boolean isDamage = false;
    public boolean isInstantApp = false;
    public ArrayList<String> localFolders = new ArrayList<>();

    /* renamed from: v */
    public String f67218v = "";

    /* renamed from: z */
    public String f67219z = "";

    /* renamed from: t */
    public long f67217t = 0;

    /* renamed from: s */
    public long f67216s = 0;

    /* renamed from: f */
    public long f67215f = 5;

    /* renamed from: w.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f67220a;

        static {
            int[] iArr = new int[EnvEnum.values().length];
            f67220a = iArr;
            try {
                iArr[EnvEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f67220a[EnvEnum.PRE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f67220a[EnvEnum.DAILY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public boolean equals(C22604c c22604c) {
        String str;
        String str2 = this.f67218v;
        if (str2 == null || c22604c == null || (str = c22604c.f67218v) == null || str2.equals(str)) {
            return c22604c == null || this.f67216s == c22604c.f67216s;
        }
        return false;
    }

    public String genMidPath(boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.name);
        sb2.append("/");
        sb2.append((z11 || "0.0".equals(this.installedVersion)) ? this.f67218v : this.installedVersion);
        return sb2.toString();
    }

    public ZipAppTypeEnum getAppType() {
        for (ZipAppTypeEnum zipAppTypeEnum : ZipAppTypeEnum.values()) {
            if (zipAppTypeEnum.getValue() == (this.f67215f & 240)) {
                this.f67212a = zipAppTypeEnum;
                if (zipAppTypeEnum == ZipAppTypeEnum.ZIP_APP_TYPE_MINI_APP) {
                    this.isInstantApp = true;
                    this.f67212a = ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP;
                }
                return this.f67212a;
            }
        }
        return ZipAppTypeEnum.ZIP_APP_TYPE_UNKNOWN;
    }

    public ZipUpdateInfoEnum getInfo() {
        for (ZipUpdateInfoEnum zipUpdateInfoEnum : ZipUpdateInfoEnum.values()) {
            if (zipUpdateInfoEnum.getValue() == (this.f67215f & 12288)) {
                this.f67214c = zipUpdateInfoEnum;
                return zipUpdateInfoEnum;
            }
        }
        return ZipUpdateInfoEnum.ZIP_APP_TYPE_NORMAL;
    }

    public boolean getIs2GUpdate() {
        return (this.f67215f & 16384) != 0;
    }

    public boolean getIs3GUpdate() {
        return (this.f67215f & 32768) != 0;
    }

    public String getNameAndSeq() {
        return this.name + "-" + this.installedSeq;
    }

    public String getNameandVersion() {
        return this.name + "_" + this.f67218v;
    }

    public int getPriority() {
        return (int) (this.f67215f & 15);
    }

    public ZipUpdateTypeEnum getUpdateType() {
        for (ZipUpdateTypeEnum zipUpdateTypeEnum : ZipUpdateTypeEnum.values()) {
            if (zipUpdateTypeEnum.getValue() == (this.f67215f & 3840)) {
                this.f67213b = zipUpdateTypeEnum;
                return zipUpdateTypeEnum;
            }
        }
        return ZipUpdateTypeEnum.ZIP_UPDATE_TYPE_PASSIVE;
    }

    public String getZipUrl() {
        if (this.f67219z.contains("wapp")) {
            this.f67219z = "";
        }
        C20570g.getPackageZipPrefixAdapter();
        if (TextUtils.isEmpty(this.f67219z)) {
            if (this.isPreViewApp && (isAppInstalled() || this.isInstantApp)) {
                this.isPreViewApp = false;
            }
            if (this.isPreViewApp) {
                C14324f c14324f = C0301a.f761b;
                if (TextUtils.isEmpty(c14324f.f42344D)) {
                    int i11 = a.f67220a[C14319a.f42264v.ordinal()];
                    if (i11 == 1) {
                        this.f67219z = "http://wapp.m.taobao.com/";
                    } else if (i11 == 2) {
                        this.f67219z = "http://wapp.wapa.taobao.com/";
                    } else if (i11 != 3) {
                        this.f67219z = "http://wapp.m.taobao.com/";
                    } else {
                        this.f67219z = "http://wapp.waptest.taobao.com/";
                    }
                } else {
                    this.f67219z = c14324f.f42344D;
                }
            } else {
                C14324f c14324f2 = C0301a.f761b;
                if (TextUtils.isEmpty(c14324f2.f42343C)) {
                    int i12 = a.f67220a[C14319a.f42264v.ordinal()];
                    if (i12 == 1) {
                        this.f67219z = "https://ossgw.alicdn.com/awp/h5.m.taobao.com/";
                    } else if (i12 == 2) {
                        this.f67219z = "http://h5.wapa.taobao.com/";
                    } else if (i12 != 3) {
                        this.f67219z = "https://ossgw.alicdn.com/awp/h5.m.taobao.com/";
                    } else {
                        this.f67219z = "http://h5.waptest.taobao.com/";
                    }
                } else {
                    this.f67219z = c14324f2.f42343C;
                }
            }
        }
        StringBuilder sb2 = new StringBuilder(this.f67219z);
        if ('/' != sb2.charAt(sb2.length() - 1)) {
            sb2.append("/");
        }
        sb2.append("app/");
        sb2.append(this.name);
        sb2.append("/app-");
        sb2.append(this.f67216s);
        if (!this.isPreViewApp && !C14319a.f42264v.equals(EnvEnum.PRE) && this.f67218v.equals(this.installedVersion) && this.f67216s != this.installedSeq) {
            sb2.append("-incr");
        }
        sb2.append(".zip");
        return sb2.toString();
    }

    public boolean isAppInstalled() {
        return (0 == this.installedSeq || this.status == C23082f.ZIP_REMOVED) ? false : true;
    }
}
