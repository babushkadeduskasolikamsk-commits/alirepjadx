package p028b0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.provider.Settings;
import android.taobao.windvane.runtimepermission.PermissionActivity;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;

/* renamed from: b0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC3127a {

    /* renamed from: a */
    public static a f11352a;

    /* renamed from: b0.a$a */
    public static class a {

        /* renamed from: a */
        public Context f11353a;

        /* renamed from: b */
        public String[] f11354b;

        /* renamed from: c */
        public String f11355c;

        /* renamed from: d */
        public Runnable f11356d;

        /* renamed from: e */
        public Runnable f11357e;

        /* renamed from: c */
        public final void m14577c() {
            this.f11353a = null;
            this.f11356d = null;
            this.f11357e = null;
        }

        /* renamed from: d */
        public void m14578d() {
            if (Build.VERSION.SDK_INT < 23) {
                if (ContextCompat.m6897a(this.f11353a, this.f11354b[0]) == 0) {
                    this.f11356d.run();
                    return;
                } else {
                    this.f11357e.run();
                    return;
                }
            }
            String[] strArr = this.f11354b;
            if (strArr.length == 1 && strArr[0].equals("android.permission.SYSTEM_ALERT_WINDOW")) {
                if (Settings.canDrawOverlays(this.f11353a)) {
                    this.f11356d.run();
                    return;
                }
                Intent intent = new Intent();
                intent.setClass(this.f11353a, PermissionActivity.class);
                intent.putExtra("permissions", this.f11354b);
                a unused = AbstractC3127a.f11352a = this;
                this.f11353a.startActivity(intent);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : this.f11354b) {
                try {
                    if (ContextCompat.m6897a(this.f11353a, str) != 0) {
                        arrayList.add(str);
                    }
                } catch (Throwable unused2) {
                    this.f11356d.run();
                    return;
                }
            }
            if (arrayList.size() == 0) {
                this.f11356d.run();
                return;
            }
            Intent intent2 = new Intent();
            intent2.setClass(this.f11353a, PermissionActivity.class);
            if (!(this.f11353a instanceof Activity)) {
                intent2.addFlags(268435456);
            }
            intent2.putExtra("permissions", this.f11354b);
            intent2.putExtra("explain", this.f11355c);
            a unused3 = AbstractC3127a.f11352a = this;
            this.f11353a.startActivity(intent2);
        }

        /* renamed from: e */
        public Context m14579e() {
            return this.f11353a;
        }

        /* renamed from: f */
        public void m14580f(boolean z11) {
            if (z11) {
                Runnable runnable = this.f11356d;
                if (runnable != null) {
                    runnable.run();
                }
            } else {
                Runnable runnable2 = this.f11357e;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
            m14577c();
        }

        /* renamed from: g */
        public a m14581g(Runnable runnable) {
            this.f11357e = runnable;
            return this;
        }

        /* renamed from: h */
        public a m14582h(Runnable runnable) {
            if (runnable == null) {
                throw new NullPointerException("permissionGrantedRunnable is null");
            }
            this.f11356d = runnable;
            return this;
        }
    }

    /* renamed from: b */
    public static synchronized a m14571b(Context context, String[] strArr) {
        a aVar;
        if (context == null) {
            throw new NullPointerException("context can not be null");
        }
        if (strArr == null || strArr.length == 0) {
            throw new NullPointerException("permissions can not be null");
        }
        aVar = new a();
        aVar.f11353a = context;
        aVar.f11354b = strArr;
        return aVar;
    }

    /* renamed from: c */
    public static void m14572c(int i11, int i12, Intent intent) {
        if (Build.VERSION.SDK_INT >= 23) {
            a aVar = f11352a;
            aVar.m14580f(Settings.canDrawOverlays(aVar.m14579e()));
        }
        f11352a = null;
    }

    /* renamed from: d */
    public static void m14573d(int i11, String[] strArr, int[] iArr) {
        a aVar = f11352a;
        if (aVar != null) {
            aVar.m14580f(m14574e(iArr));
            f11352a = null;
        }
    }

    /* renamed from: e */
    public static boolean m14574e(int[] iArr) {
        if (iArr.length < 1) {
            return false;
        }
        for (int i11 : iArr) {
            if (i11 != 0) {
                return false;
            }
        }
        return true;
    }
}
