package p041bp;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.os.Build;
import androidx.webkit.WebViewCompat;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.service.utils.AbstractC8192k;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p041bp.C3441d;
import p546r7.AbstractC20679a;
import s30.C21415i;

/* renamed from: bp.b */
/* loaded from: classes.dex */
public final class C3439b {

    /* renamed from: a */
    public static final C3439b f12034a = new C3439b();

    /* renamed from: bp.b$a */
    public static final class a implements C3441d.b {
        @Override // p041bp.C3441d.b
        /* renamed from: a */
        public void mo15319a(String log) {
            Intrinsics.checkNotNullParameter(log, "log");
            C21415i.m68740b().m68742d(log);
        }
    }

    /* renamed from: a */
    public final void m15315a(C21415i c21415i, Application application) {
        Object objM74317constructorimpl;
        String str;
        String strM66169c = AbstractC20679a.m66169c(application);
        c21415i.m68750l("DEVICE_ID", strM66169c);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(Boolean.valueOf(C7039f.f22165a.mo26839a()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74320exceptionOrNullimpl(objM74317constructorimpl) != null) {
            objM74317constructorimpl = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) objM74317constructorimpl).booleanValue();
        String strValueOf = zBooleanValue ? String.valueOf(C7039f.f22165a.m26850i().memberSeq) : "UNAUTHORIZED";
        c21415i.m68750l("USER_ID", strValueOf);
        if (zBooleanValue) {
            strM66169c = strValueOf;
        }
        c21415i.m68752n(strM66169c);
        c21415i.m68750l("USER_IP", m15316b());
        c21415i.m68750l("SHIP_TO", C7940a.f24493a.mo29931b().getCountry().getIsoCode());
        c21415i.m68750l("LANGUAGE", C4886a.m20334a());
        c21415i.m68750l("PROCESS", AbstractC8192k.m30877d(application));
        c21415i.m68750l("AEBootloader", Build.BOOTLOADER);
        c21415i.m68750l("AEManufacturer", Build.MANUFACTURER);
        c21415i.m68750l("AEDevice", Build.DEVICE);
        c21415i.m68750l("AEDisplayedName", Build.DISPLAY);
        c21415i.m68750l("AEModel", Build.MODEL);
        c21415i.m68750l("AEHardware", Build.HARDWARE);
        PackageInfo packageInfoM13560f = WebViewCompat.m13560f(application);
        if (packageInfoM13560f == null || (str = packageInfoM13560f.versionName) == null) {
            str = "UNKNOWN";
        }
        c21415i.m68750l("WEBVIEW_VERSION", str);
    }

    /* renamed from: b */
    public final String m15316b() {
        Object objM74317constructorimpl;
        Iterator it;
        try {
            Result.Companion companion = Result.INSTANCE;
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            Intrinsics.checkNotNullExpressionValue(networkInterfaces, "getNetworkInterfaces(...)");
            it = CollectionsKt.iterator(networkInterfaces);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        while (it.hasNext()) {
            Enumeration<InetAddress> inetAddresses = ((NetworkInterface) it.next()).getInetAddresses();
            Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
            Iterator it2 = CollectionsKt.iterator(inetAddresses);
            while (it2.hasNext()) {
                InetAddress inetAddress = (InetAddress) it2.next();
                if ((inetAddress instanceof Inet4Address) && !((Inet4Address) inetAddress).isLoopbackAddress()) {
                    String hostAddress = ((Inet4Address) inetAddress).getHostAddress();
                    if (hostAddress == null) {
                        hostAddress = "";
                    }
                    objM74317constructorimpl = Result.m74317constructorimpl(hostAddress);
                    if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
                        objM74317constructorimpl = null;
                    }
                    String str = (String) objM74317constructorimpl;
                    return str == null ? "" : str;
                }
            }
        }
        return "";
    }

    /* renamed from: c */
    public final void m15317c() {
        new C3441d().m15321b(new a()).start();
    }

    /* renamed from: d */
    public final void m15318d(boolean z11, Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        c21415iM68740b.m68745g(z11);
        if (z11) {
            application.registerActivityLifecycleCallbacks(new C3440c());
            m15315a(c21415iM68740b, application);
            m15317c();
        }
    }
}
