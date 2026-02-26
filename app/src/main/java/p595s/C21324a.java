package p595s;

import android.app.Application;
import android.content.Context;
import android.support.v4.media.AbstractC0272a;
import android.taobao.windvane.config.EnvEnum;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p202f.C14319a;
import p235g0.AbstractC14671l;
import p538r.C20567d;
import p727x.InterfaceC22854a;

/* renamed from: s.a */
/* loaded from: classes3.dex */
public class C21324a {

    /* renamed from: a */
    public static Map f63273a = null;

    /* renamed from: b */
    public static String f63274b = "preload_packageapp.zip";
    public static boolean isInited = false;

    public static String getPreunzipPackageName() {
        return !TextUtils.isEmpty(f63274b) ? f63274b : "preload_packageapp.zip";
    }

    public static synchronized void init(Context context, boolean z11) {
        if (context == null) {
            AbstractC14671l.m51722d("WVPackageApp", "init fail. context cannot be null");
            return;
        }
        if (C14319a.f42267y == null) {
            if (!(context instanceof Application)) {
                AbstractC14671l.m51722d("WVPackageApp", "init fail. context should be application");
                return;
            }
            C14319a.f42267y = (Application) context;
        }
        if (!isInited) {
            C20567d.getInstance().init(context, z11);
            isInited = true;
        }
    }

    public static synchronized void notifyPackageUpdateFinish(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                if (C14319a.f42264v == EnvEnum.DAILY) {
                    throw new NullPointerException("appName 不能为空!");
                }
                AbstractC14671l.m51722d("WVPackageApp", "notify package update finish appName is null!");
            }
            AbstractC14671l.m51719a("WVPackageApp", "appName:" + str);
            Map map = f63273a;
            if (map == null) {
                return;
            }
            List list = (List) map.get(str);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AbstractC0272a.m854a(it.next());
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void registerPackageUpdateListener(String str, InterfaceC22854a interfaceC22854a) {
        if (TextUtils.isEmpty(str)) {
            if (C14319a.f42264v == EnvEnum.DAILY) {
                throw new NullPointerException("AppName 不可以为空!");
            }
            AbstractC14671l.m51719a("WVPackageApp", "appName is null!");
            return;
        }
        if (interfaceC22854a == null) {
            if (C14319a.f42264v == EnvEnum.DAILY) {
                throw new NullPointerException("PackageUpdateListener 不可以为空!");
            }
            AbstractC14671l.m51719a("WVPackageApp", "packageUpdateListener is null!");
            return;
        }
        AbstractC14671l.m51719a("WVPackageApp", "appName:" + str + " listener:" + interfaceC22854a);
        if (f63273a == null) {
            f63273a = new HashMap();
        }
        List arrayList = (List) f63273a.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            f63273a.put(str, arrayList);
        }
        arrayList.add(interfaceC22854a);
    }

    public static void setPreunzipPackageName(String str) {
        f63274b = str;
    }

    public synchronized void unRegisterPackageUpdateListener(String str, InterfaceC22854a interfaceC22854a) {
        AbstractC14671l.m51719a("WVPackageApp", "appName:" + str + " Listener:" + interfaceC22854a);
        Map map = f63273a;
        if (map == null) {
            return;
        }
        List list = (List) map.get(str);
        if (list != null) {
            list.remove(interfaceC22854a);
        }
    }
}
