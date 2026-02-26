package androidx.core.content;

import android.accounts.AccountManager;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.AppOpsManager;
import android.app.DownloadManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.SearchManager;
import android.app.UiModeManager;
import android.app.WallpaperManager;
import android.app.admin.DevicePolicyManager;
import android.app.job.JobScheduler;
import android.app.usage.UsageStatsManager;
import android.appwidget.AppWidgetManager;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.RestrictionsManager;
import android.content.pm.LauncherApps;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.hardware.ConsumerIrManager;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraManager;
import android.hardware.display.DisplayManager;
import android.hardware.input.InputManager;
import android.hardware.usb.UsbManager;
import android.location.LocationManager;
import android.media.AudioManager;
import android.media.MediaRouter;
import android.media.projection.MediaProjectionManager;
import android.media.session.MediaSessionManager;
import android.media.tv.TvInputManager;
import android.net.ConnectivityManager;
import android.net.nsd.NsdManager;
import android.net.wifi.WifiManager;
import android.net.wifi.p2p.WifiP2pManager;
import android.nfc.NfcManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.DropBoxManager;
import android.os.Handler;
import android.os.PowerManager;
import android.os.Process;
import android.os.UserManager;
import android.os.Vibrator;
import android.os.storage.StorageManager;
import android.print.PrintManager;
import android.telecom.TelecomManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.CaptioningManager;
import android.view.inputmethod.InputMethodManager;
import android.view.textservice.TextServicesManager;
import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.res.AbstractC1576a;
import androidx.core.os.AbstractC1589g;
import androidx.core.util.AbstractC1609d;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.concurrent.Executor;
import p482p2.C20010b;

/* loaded from: classes.dex */
public abstract class ContextCompat {

    /* renamed from: a */
    public static final Object f6149a = new Object();

    /* renamed from: b */
    public static final Object f6150b = new Object();

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface RegisterReceiverFlags {
    }

    /* renamed from: androidx.core.content.ContextCompat$a */
    /* loaded from: classes3.dex */
    public static class C1553a {
        /* renamed from: a */
        public static void m6916a(Context context, Intent[] intentArr, Bundle bundle) {
            context.startActivities(intentArr, bundle);
        }

        /* renamed from: b */
        public static void m6917b(Context context, Intent intent, Bundle bundle) {
            context.startActivity(intent, bundle);
        }
    }

    /* renamed from: androidx.core.content.ContextCompat$b */
    /* loaded from: classes3.dex */
    public static class C1554b {
        /* renamed from: a */
        public static File[] m6918a(Context context) {
            return context.getExternalCacheDirs();
        }

        /* renamed from: b */
        public static File[] m6919b(Context context, String str) {
            return context.getExternalFilesDirs(str);
        }
    }

    /* renamed from: androidx.core.content.ContextCompat$c */
    public static class C1555c {
        /* renamed from: a */
        public static Drawable m6920a(Context context, int i11) {
            return context.getDrawable(i11);
        }

        /* renamed from: b */
        public static File m6921b(Context context) {
            return context.getNoBackupFilesDir();
        }
    }

    /* renamed from: androidx.core.content.ContextCompat$d */
    public static class C1556d {
        /* renamed from: a */
        public static int m6922a(Context context, int i11) {
            return context.getColor(i11);
        }

        /* renamed from: b */
        public static Object m6923b(Context context, Class cls) {
            return context.getSystemService(cls);
        }

        /* renamed from: c */
        public static String m6924c(Context context, Class cls) {
            return context.getSystemServiceName(cls);
        }
    }

    /* renamed from: androidx.core.content.ContextCompat$e */
    public static class C1557e {
        /* renamed from: a */
        public static Context m6925a(Context context) {
            return context.createDeviceProtectedStorageContext();
        }

        /* renamed from: b */
        public static File m6926b(Context context) {
            return context.getDataDir();
        }
    }

    /* renamed from: androidx.core.content.ContextCompat$f */
    /* loaded from: classes3.dex */
    public static class C1558f {
        /* renamed from: a */
        public static Intent m6927a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i11) {
            return ((i11 & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i11 & 1) : context.registerReceiver(broadcastReceiver, intentFilter, ContextCompat.m6910n(context), handler);
        }

        /* renamed from: b */
        public static ComponentName m6928b(Context context, Intent intent) {
            return context.startForegroundService(intent);
        }
    }

    /* renamed from: androidx.core.content.ContextCompat$g */
    /* loaded from: classes3.dex */
    public static class C1559g {
        /* renamed from: a */
        public static Executor m6929a(Context context) {
            return context.getMainExecutor();
        }
    }

    /* renamed from: androidx.core.content.ContextCompat$h */
    /* loaded from: classes3.dex */
    public static class C1560h {
        /* renamed from: a */
        public static String m6930a(Context context) {
            return context.getAttributionTag();
        }
    }

    /* renamed from: androidx.core.content.ContextCompat$i */
    public static class C1561i {
        /* renamed from: a */
        public static Intent m6931a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i11) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i11);
        }
    }

    /* renamed from: androidx.core.content.ContextCompat$j */
    /* loaded from: classes3.dex */
    public static final class C1562j {

        /* renamed from: a */
        public static final HashMap f6151a;

        static {
            HashMap map = new HashMap();
            f6151a = map;
            if (Build.VERSION.SDK_INT >= 22) {
                map.put(C20010b.m64298a(), "telephony_subscription_service");
                map.put(UsageStatsManager.class, "usagestats");
            }
            map.put(AppWidgetManager.class, "appwidget");
            map.put(BatteryManager.class, "batterymanager");
            map.put(CameraManager.class, "camera");
            map.put(JobScheduler.class, "jobscheduler");
            map.put(LauncherApps.class, "launcherapps");
            map.put(MediaProjectionManager.class, "media_projection");
            map.put(MediaSessionManager.class, "media_session");
            map.put(RestrictionsManager.class, "restrictions");
            map.put(TelecomManager.class, "telecom");
            map.put(TvInputManager.class, "tv_input");
            map.put(AppOpsManager.class, "appops");
            map.put(CaptioningManager.class, "captioning");
            map.put(ConsumerIrManager.class, "consumer_ir");
            map.put(PrintManager.class, "print");
            map.put(BluetoothManager.class, "bluetooth");
            map.put(DisplayManager.class, Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
            map.put(UserManager.class, DictionaryKeys.V2_USER);
            map.put(InputManager.class, "input");
            map.put(MediaRouter.class, "media_router");
            map.put(NsdManager.class, "servicediscovery");
            map.put(AccessibilityManager.class, "accessibility");
            map.put(AccountManager.class, "account");
            map.put(ActivityManager.class, "activity");
            map.put(AlarmManager.class, "alarm");
            map.put(AudioManager.class, "audio");
            map.put(ClipboardManager.class, "clipboard");
            map.put(ConnectivityManager.class, "connectivity");
            map.put(DevicePolicyManager.class, "device_policy");
            map.put(DownloadManager.class, "download");
            map.put(DropBoxManager.class, "dropbox");
            map.put(InputMethodManager.class, "input_method");
            map.put(KeyguardManager.class, "keyguard");
            map.put(LayoutInflater.class, "layout_inflater");
            map.put(LocationManager.class, "location");
            map.put(NfcManager.class, "nfc");
            map.put(NotificationManager.class, "notification");
            map.put(PowerManager.class, "power");
            map.put(SearchManager.class, "search");
            map.put(SensorManager.class, "sensor");
            map.put(StorageManager.class, "storage");
            map.put(TelephonyManager.class, "phone");
            map.put(TextServicesManager.class, "textservices");
            map.put(UiModeManager.class, "uimode");
            map.put(UsbManager.class, "usb");
            map.put(Vibrator.class, "vibrator");
            map.put(WallpaperManager.class, "wallpaper");
            map.put(WifiP2pManager.class, "wifip2p");
            map.put(WifiManager.class, "wifi");
            map.put(WindowManager.class, "window");
        }
    }

    /* renamed from: a */
    public static int m6897a(Context context, String str) {
        AbstractC1609d.m7154d(str, "permission must be non-null");
        return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : NotificationManagerCompat.m6702b(context).m6703a() ? 0 : -1;
    }

    /* renamed from: b */
    public static Context m6898b(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return C1557e.m6925a(context);
        }
        return null;
    }

    /* renamed from: c */
    public static String m6899c(Context context) {
        if (Build.VERSION.SDK_INT >= 30) {
            return C1560h.m6930a(context);
        }
        return null;
    }

    /* renamed from: d */
    public static int m6900d(Context context, int i11) {
        return Build.VERSION.SDK_INT >= 23 ? C1556d.m6922a(context, i11) : context.getResources().getColor(i11);
    }

    /* renamed from: e */
    public static ColorStateList m6901e(Context context, int i11) {
        return AbstractC1576a.m7003e(context.getResources(), i11, context.getTheme());
    }

    /* renamed from: f */
    public static File m6902f(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return C1557e.m6926b(context);
        }
        String str = context.getApplicationInfo().dataDir;
        if (str != null) {
            return new File(str);
        }
        return null;
    }

    /* renamed from: g */
    public static Drawable m6903g(Context context, int i11) {
        return C1555c.m6920a(context, i11);
    }

    /* renamed from: h */
    public static File[] m6904h(Context context) {
        return C1554b.m6918a(context);
    }

    /* renamed from: i */
    public static File[] m6905i(Context context, String str) {
        return C1554b.m6919b(context, str);
    }

    /* renamed from: j */
    public static Executor m6906j(Context context) {
        return Build.VERSION.SDK_INT >= 28 ? C1559g.m6929a(context) : AbstractC1589g.m7077a(new Handler(context.getMainLooper()));
    }

    /* renamed from: k */
    public static File m6907k(Context context) {
        return C1555c.m6921b(context);
    }

    /* renamed from: l */
    public static Object m6908l(Context context, Class cls) {
        if (Build.VERSION.SDK_INT >= 23) {
            return C1556d.m6923b(context, cls);
        }
        String strM6909m = m6909m(context, cls);
        if (strM6909m != null) {
            return context.getSystemService(strM6909m);
        }
        return null;
    }

    /* renamed from: m */
    public static String m6909m(Context context, Class cls) {
        return Build.VERSION.SDK_INT >= 23 ? C1556d.m6924c(context, cls) : (String) C1562j.f6151a.get(cls);
    }

    /* renamed from: n */
    public static String m6910n(Context context) {
        String str = context.getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (PermissionChecker.m6944b(context, str) == 0) {
            return str;
        }
        throw new RuntimeException("Permission " + str + " is required by your application to receive broadcasts, please add it to your manifest");
    }

    /* renamed from: o */
    public static Intent m6911o(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i11) {
        return m6912p(context, broadcastReceiver, intentFilter, null, null, i11);
    }

    /* renamed from: p */
    public static Intent m6912p(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i11) {
        int i12 = i11 & 1;
        if (i12 != 0 && (i11 & 4) != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_VISIBLE_TO_INSTANT_APPS and RECEIVER_NOT_EXPORTED");
        }
        if (i12 != 0) {
            i11 |= 2;
        }
        int i13 = i11;
        int i14 = i13 & 2;
        if (i14 == 0 && (i13 & 4) == 0) {
            throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
        }
        if (i14 != 0 && (i13 & 4) != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
        }
        int i15 = Build.VERSION.SDK_INT;
        return i15 >= 33 ? C1561i.m6931a(context, broadcastReceiver, intentFilter, str, handler, i13) : i15 >= 26 ? C1558f.m6927a(context, broadcastReceiver, intentFilter, str, handler, i13) : ((i13 & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, handler) : context.registerReceiver(broadcastReceiver, intentFilter, m6910n(context), handler);
    }

    /* renamed from: q */
    public static boolean m6913q(Context context, Intent[] intentArr, Bundle bundle) {
        C1553a.m6916a(context, intentArr, bundle);
        return true;
    }

    /* renamed from: r */
    public static void m6914r(Context context, Intent intent, Bundle bundle) {
        C1553a.m6917b(context, intent, bundle);
    }

    /* renamed from: s */
    public static void m6915s(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            C1558f.m6928b(context, intent);
        } else {
            context.startService(intent);
        }
    }
}
