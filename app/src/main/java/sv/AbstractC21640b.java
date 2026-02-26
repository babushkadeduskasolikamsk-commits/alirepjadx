package sv;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import p197ev.InterfaceC14298b;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: sv.b */
/* loaded from: classes4.dex */
public abstract class AbstractC21640b {

    /* renamed from: a */
    public static final ConcurrentMap f64013a = new ConcurrentHashMap();

    /* renamed from: a */
    public static PackageInfo m69370a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e11) {
            Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e11);
            return null;
        }
    }

    /* renamed from: b */
    public static String m69371b(PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    /* renamed from: c */
    public static InterfaceC14298b m69372c(Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap concurrentMap = f64013a;
        InterfaceC14298b interfaceC14298b = (InterfaceC14298b) concurrentMap.get(packageName);
        if (interfaceC14298b != null) {
            return interfaceC14298b;
        }
        InterfaceC14298b interfaceC14298bM69373d = m69373d(context);
        InterfaceC14298b interfaceC14298b2 = (InterfaceC14298b) concurrentMap.putIfAbsent(packageName, interfaceC14298bM69373d);
        return interfaceC14298b2 == null ? interfaceC14298bM69373d : interfaceC14298b2;
    }

    /* renamed from: d */
    public static InterfaceC14298b m69373d(Context context) {
        return new C21642d(m69371b(m69370a(context)));
    }
}
