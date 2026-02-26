package qf0;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import f90.InterfaceC14459a;
import gf0.AbstractC14834h;
import hh0.AbstractC15131a;
import java.io.File;
import java.util.Locale;
import java.util.TimeZone;
import rg0.InterfaceC20816a;
import ru.mail.libverify.api.AbstractC21064g;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.platform.core.PlatformCoreService;
import ru.mail.verify.core.storage.InstanceConfig$PropertyType;

/* renamed from: qf0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC20472a {

    /* renamed from: a */
    public volatile String f60200a;

    /* renamed from: b */
    public volatile Boolean f60201b;

    /* renamed from: c */
    public volatile Integer f60202c;

    /* renamed from: d */
    public volatile String f60203d;

    /* renamed from: e */
    public volatile String f60204e;

    /* renamed from: f */
    public volatile String f60205f;

    /* renamed from: g */
    public volatile Locale f60206g;

    /* renamed from: h */
    public volatile Boolean f60207h;

    /* renamed from: i */
    public volatile boolean f60208i = false;

    /* renamed from: j */
    public volatile boolean f60209j = false;

    /* renamed from: k */
    public volatile File f60210k;

    /* renamed from: l */
    public volatile Boolean f60211l;

    /* renamed from: m */
    public volatile Context f60212m;

    /* renamed from: n */
    public final InterfaceC14459a f60213n;

    /* renamed from: qf0.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f60214a;

        static {
            int[] iArr = new int[InstanceConfig$PropertyType.values().length];
            f60214a = iArr;
            try {
                iArr[InstanceConfig$PropertyType.APP_VERSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f60214a[InstanceConfig$PropertyType.ADVERTISING_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f60214a[InstanceConfig$PropertyType.DEVICE_ID_V2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f60214a[InstanceConfig$PropertyType.SYSTEM_ID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f60214a[InstanceConfig$PropertyType.DEVICE_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f60214a[InstanceConfig$PropertyType.DEVICE_VENDOR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f60214a[InstanceConfig$PropertyType.TIME_ZONE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f60214a[InstanceConfig$PropertyType.OS_VERSION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f60214a[InstanceConfig$PropertyType.LIB_BUILD_NUMBER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f60214a[InstanceConfig$PropertyType.LIB_VERSION_NUMBER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f60214a[InstanceConfig$PropertyType.CORE_COUNT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f60214a[InstanceConfig$PropertyType.RAM_SIZE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f60214a[InstanceConfig$PropertyType.SCREEN_HEIGHT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f60214a[InstanceConfig$PropertyType.SCREEN_WIDTH.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f60214a[InstanceConfig$PropertyType.DEVICE_TYPE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    public AbstractC20472a(Context context, InterfaceC14459a interfaceC14459a) {
        this.f60212m = context;
        this.f60213n = interfaceC14459a;
    }

    public final File getCacheFolder() {
        if (this.f60210k == null) {
            synchronized (this) {
                try {
                    if (this.f60210k == null) {
                        File file = new File(this.f60212m.getCacheDir().getAbsolutePath() + "/VERIFY_CACHE");
                        if (!file.exists() && !file.mkdirs()) {
                            AbstractC15131a.m52857f("InstanceData", "Failed to create cache folder");
                        }
                        this.f60210k = file;
                    }
                } finally {
                }
            }
        }
        return this.f60210k;
    }

    public final Context getContext() {
        return this.f60212m;
    }

    public Locale getCurrentLocale() {
        if (this.f60206g == null && !this.f60209j) {
            synchronized (this) {
                try {
                    if (this.f60206g == null) {
                        String value = ((InterfaceC20816a) this.f60213n.get()).getValue("instance_custom_locale");
                        if (!TextUtils.isEmpty(value)) {
                            this.f60206g = AbstractC21229m.m68288r(value);
                        }
                    }
                    this.f60209j = true;
                } finally {
                }
            }
        }
        return this.f60206g == null ? Locale.getDefault() : this.f60206g;
    }

    public final Integer getIntProperty(InstanceConfig$PropertyType instanceConfig$PropertyType) {
        switch (a.f60214a[instanceConfig$PropertyType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
                return Integer.valueOf(Runtime.getRuntime().availableProcessors());
            case 9:
            case 10:
            default:
                throw new IllegalArgumentException();
            case 12:
                Integer numM65468t = m65468t();
                if (numM65468t == null) {
                    return null;
                }
                return numM65468t;
            case 13:
                return Integer.valueOf(Resources.getSystem().getDisplayMetrics().heightPixels);
            case 14:
                return Integer.valueOf(Resources.getSystem().getDisplayMetrics().widthPixels);
            case 15:
                if (this.f60201b == null) {
                    this.f60201b = Boolean.valueOf(AbstractC21229m.m68290t(this.f60212m));
                }
                return Integer.valueOf(this.f60201b.booleanValue() ? 1 : 0);
        }
    }

    public final String getStringProperty(InstanceConfig$PropertyType instanceConfig$PropertyType) {
        switch (a.f60214a[instanceConfig$PropertyType.ordinal()]) {
            case 1:
                if (this.f60200a == null) {
                    this.f60200a = Integer.toString(AbstractC21229m.m68271a(this.f60212m));
                }
                return this.f60200a;
            case 2:
                return m65466r();
            case 3:
                return m65467s();
            case 4:
                if (this.f60205f == null) {
                    synchronized (this) {
                        try {
                            if (this.f60205f == null) {
                                this.f60205f = AbstractC21229m.m68287q(this.f60212m);
                            }
                        } finally {
                        }
                    }
                }
                return this.f60205f;
            case 5:
                return Build.MODEL;
            case 6:
                return Build.MANUFACTURER;
            case 7:
                return TimeZone.getDefault().getID();
            case 8:
                return Build.VERSION.RELEASE;
            case 9:
                return "291";
            case 10:
                return "2.16.3";
            case 11:
                return Integer.toString(Integer.valueOf(Runtime.getRuntime().availableProcessors()).intValue());
            case 12:
                Integer numM65468t = m65468t();
                if (numM65468t == null) {
                    return null;
                }
                return Integer.toString(numM65468t.intValue());
            case 13:
                return Integer.toString(Resources.getSystem().getDisplayMetrics().heightPixels);
            case 14:
                return Integer.toString(Resources.getSystem().getDisplayMetrics().widthPixels);
            case 15:
                if (this.f60201b == null) {
                    this.f60201b = Boolean.valueOf(AbstractC21229m.m68290t(this.f60212m));
                }
                return this.f60201b.booleanValue() ? "tablet" : "phone";
            default:
                throw new IllegalArgumentException();
        }
    }

    public final String getStringPropertySync(InstanceConfig$PropertyType instanceConfig$PropertyType) {
        return getStringProperty(instanceConfig$PropertyType);
    }

    public final Boolean isDisabledSimDataSend() {
        Integer numMo50319c;
        if (this.f60207h == null && !this.f60208i) {
            synchronized (this) {
                try {
                    if (this.f60207h == null && (numMo50319c = ((InterfaceC20816a) this.f60213n.get()).mo50319c("instance_disable_sim_data_send", null)) != null) {
                        this.f60207h = Boolean.valueOf(numMo50319c.intValue() > 0);
                    }
                    this.f60208i = true;
                } finally {
                }
            }
        }
        if (this.f60207h != null) {
            return this.f60207h;
        }
        if (this.f60211l == null) {
            this.f60211l = Boolean.valueOf(this.f60212m.getString(AbstractC14834h.f43844e));
        }
        return this.f60211l;
    }

    /* renamed from: k */
    public final void m65464k(Locale locale) {
        this.f60206g = locale;
        ((InterfaceC20816a) this.f60213n.get()).mo50320d("instance_custom_locale", AbstractC21229m.m68277g(locale)).mo50310f();
    }

    /* renamed from: q */
    public final void m65465q(boolean z11) {
        this.f60207h = Boolean.valueOf(z11);
        ((InterfaceC20816a) this.f60213n.get()).mo50318b("instance_disable_sim_data_send", z11 ? 1 : 0).mo50310f();
    }

    /* renamed from: r */
    public final String m65466r() {
        InterfaceC20816a interfaceC20816a = (InterfaceC20816a) this.f60213n.get();
        PlatformCoreService platformCoreServiceM67481f = AbstractC21064g.m67481f(this.f60212m);
        if (platformCoreServiceM67481f == null) {
            return "";
        }
        if (this.f60203d == null) {
            synchronized (this) {
                try {
                    if (this.f60203d == null) {
                        this.f60203d = platformCoreServiceM67481f.obtainAdvertisingId(this.f60212m, interfaceC20816a);
                    }
                } finally {
                }
            }
        }
        return this.f60203d;
    }

    /* renamed from: s */
    public final String m65467s() {
        PlatformCoreService platformCoreServiceM67481f = AbstractC21064g.m67481f(this.f60212m);
        if (platformCoreServiceM67481f == null) {
            return null;
        }
        if (this.f60204e == null) {
            synchronized (this) {
                try {
                    if (this.f60204e == null) {
                        this.f60204e = platformCoreServiceM67481f.getIDv2ProviderService(this.f60212m).get();
                    }
                } finally {
                }
            }
        }
        return this.f60204e;
    }

    /* renamed from: t */
    public final Integer m65468t() {
        if (this.f60202c == null) {
            synchronized (this) {
                try {
                    if (this.f60202c == null) {
                        ActivityManager activityManager = (ActivityManager) this.f60212m.getSystemService("activity");
                        if (activityManager == null) {
                            return null;
                        }
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        activityManager.getMemoryInfo(memoryInfo);
                        this.f60202c = Integer.valueOf((int) (memoryInfo.totalMem / 1000000));
                    }
                } finally {
                }
            }
        }
        return this.f60202c;
    }
}
