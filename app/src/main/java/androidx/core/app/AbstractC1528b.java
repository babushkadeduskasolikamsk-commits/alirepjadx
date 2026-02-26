package androidx.core.app;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import androidx.core.content.ContextCompat;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashSet;

/* renamed from: androidx.core.app.b */
/* loaded from: classes3.dex */
public abstract class AbstractC1528b extends ContextCompat {

    /* renamed from: androidx.core.app.b$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String[] f6066a;

        /* renamed from: b */
        public final /* synthetic */ Activity f6067b;

        /* renamed from: c */
        public final /* synthetic */ int f6068c;

        public a(String[] strArr, Activity activity, int i11) {
            this.f6066a = strArr;
            this.f6067b = activity;
            this.f6068c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] iArr = new int[this.f6066a.length];
            PackageManager packageManager = this.f6067b.getPackageManager();
            String packageName = this.f6067b.getPackageName();
            int length = this.f6066a.length;
            for (int i11 = 0; i11 < length; i11++) {
                iArr[i11] = packageManager.checkPermission(this.f6066a[i11], packageName);
            }
            ((h) this.f6067b).onRequestPermissionsResult(this.f6068c, this.f6066a, iArr);
        }
    }

    /* renamed from: androidx.core.app.b$b */
    public static class b {
        /* renamed from: a */
        public static void m6732a(Activity activity) {
            activity.finishAffinity();
        }

        /* renamed from: b */
        public static void m6733b(Activity activity, Intent intent, int i11, Bundle bundle) {
            activity.startActivityForResult(intent, i11, bundle);
        }

        /* renamed from: c */
        public static void m6734c(Activity activity, IntentSender intentSender, int i11, Intent intent, int i12, int i13, int i14, Bundle bundle) throws IntentSender.SendIntentException {
            activity.startIntentSenderForResult(intentSender, i11, intent, i12, i13, i14, bundle);
        }
    }

    /* renamed from: androidx.core.app.b$c */
    public static class c {
        /* renamed from: a */
        public static Uri m6735a(Activity activity) {
            return activity.getReferrer();
        }
    }

    /* renamed from: androidx.core.app.b$d */
    public static class d {
        /* renamed from: a */
        public static void m6736a(Activity activity, String[] strArr, int i11) {
            activity.requestPermissions(strArr, i11);
        }

        /* renamed from: b */
        public static boolean m6737b(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    /* renamed from: androidx.core.app.b$e */
    public static class e {
        /* renamed from: a */
        public static Object m6738a(Activity activity, int i11) {
            return activity.requireViewById(i11);
        }
    }

    /* renamed from: androidx.core.app.b$f */
    public static class f {
        /* renamed from: a */
        public static boolean m6739a(Activity activity, String str) {
            try {
                return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activity.getApplication().getPackageManager(), str)).booleanValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return activity.shouldShowRequestPermissionRationale(str);
            }
        }
    }

    /* renamed from: androidx.core.app.b$g */
    public static class g {
        /* renamed from: a */
        public static boolean m6740a(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    /* renamed from: androidx.core.app.b$h */
    /* loaded from: classes.dex */
    public interface h {
        void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr);
    }

    /* renamed from: androidx.core.app.b$i */
    /* loaded from: classes.dex */
    public interface i {
        /* renamed from: d0 */
        void mo6741d0(int i11);
    }

    /* renamed from: A */
    public static void m6723A(Activity activity, Intent intent, int i11, Bundle bundle) {
        b.m6733b(activity, intent, i11, bundle);
    }

    /* renamed from: B */
    public static void m6724B(Activity activity, IntentSender intentSender, int i11, Intent intent, int i12, int i13, int i14, Bundle bundle) throws IntentSender.SendIntentException {
        b.m6734c(activity, intentSender, i11, intent, i12, i13, i14, bundle);
    }

    /* renamed from: t */
    public static /* synthetic */ void m6725t(Activity activity) {
        if (activity.isFinishing() || AbstractC1530d.m6753i(activity)) {
            return;
        }
        activity.recreate();
    }

    /* renamed from: u */
    public static void m6726u(Activity activity) {
        b.m6732a(activity);
    }

    /* renamed from: v */
    public static Uri m6727v(Activity activity) {
        if (Build.VERSION.SDK_INT >= 22) {
            return c.m6735a(activity);
        }
        Intent intent = activity.getIntent();
        Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.REFERRER");
        if (uri != null) {
            return uri;
        }
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        if (stringExtra != null) {
            return Uri.parse(stringExtra);
        }
        return null;
    }

    /* renamed from: w */
    public static void m6728w(final Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
        } else {
            new Handler(activity.getMainLooper()).post(new Runnable() { // from class: androidx.core.app.a
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC1528b.m6725t(activity);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    public static void m6729x(Activity activity, String[] strArr, int i11) {
        HashSet hashSet = new HashSet();
        for (int i12 = 0; i12 < strArr.length; i12++) {
            if (TextUtils.isEmpty(strArr[i12])) {
                throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(strArr) + " must not contain null or empty values");
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i12], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i12));
            }
        }
        int size = hashSet.size();
        String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i13 = 0;
            for (int i14 = 0; i14 < strArr.length; i14++) {
                if (!hashSet.contains(Integer.valueOf(i14))) {
                    strArr2[i13] = strArr[i14];
                    i13++;
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (activity instanceof i) {
                ((i) activity).mo6741d0(i11);
            }
            d.m6736a(activity, strArr, i11);
        } else if (activity instanceof h) {
            new Handler(Looper.getMainLooper()).post(new a(strArr2, activity, i11));
        }
    }

    /* renamed from: y */
    public static View m6730y(Activity activity, int i11) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (View) e.m6738a(activity, i11);
        }
        View viewFindViewById = activity.findViewById(i11);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Activity");
    }

    /* renamed from: z */
    public static boolean m6731z(Activity activity, String str) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return false;
        }
        if (i11 >= 32) {
            return g.m6740a(activity, str);
        }
        if (i11 == 31) {
            return f.m6739a(activity, str);
        }
        if (i11 >= 23) {
            return d.m6737b(activity, str);
        }
        return false;
    }
}
