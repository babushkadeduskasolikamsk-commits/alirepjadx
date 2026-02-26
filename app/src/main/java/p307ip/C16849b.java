package p307ip;

import com.aliexpress.app.init.tasks.C7732a;
import com.aliexpress.app.init.tasks.C7733a0;
import com.aliexpress.app.init.tasks.C7734b;
import com.aliexpress.app.init.tasks.C7735b0;
import com.aliexpress.app.init.tasks.C7736c;
import com.aliexpress.app.init.tasks.C7737c0;
import com.aliexpress.app.init.tasks.C7738d;
import com.aliexpress.app.init.tasks.C7739d0;
import com.aliexpress.app.init.tasks.C7740e;
import com.aliexpress.app.init.tasks.C7741e0;
import com.aliexpress.app.init.tasks.C7742f;
import com.aliexpress.app.init.tasks.C7743f0;
import com.aliexpress.app.init.tasks.C7744g;
import com.aliexpress.app.init.tasks.C7745g0;
import com.aliexpress.app.init.tasks.C7746h;
import com.aliexpress.app.init.tasks.C7747h0;
import com.aliexpress.app.init.tasks.C7748i;
import com.aliexpress.app.init.tasks.C7749i0;
import com.aliexpress.app.init.tasks.C7750j;
import com.aliexpress.app.init.tasks.C7751j0;
import com.aliexpress.app.init.tasks.C7752k;
import com.aliexpress.app.init.tasks.C7753l;
import com.aliexpress.app.init.tasks.C7754m;
import com.aliexpress.app.init.tasks.C7755n;
import com.aliexpress.app.init.tasks.C7756o;
import com.aliexpress.app.init.tasks.C7757p;
import com.aliexpress.app.init.tasks.C7758q;
import com.aliexpress.app.init.tasks.C7759r;
import com.aliexpress.app.init.tasks.C7760s;
import com.aliexpress.app.init.tasks.C7761t;
import com.aliexpress.app.init.tasks.C7762u;
import com.aliexpress.app.init.tasks.C7763v;
import com.aliexpress.app.init.tasks.C7764w;
import com.aliexpress.app.init.tasks.C7765x;
import com.aliexpress.app.init.tasks.C7766y;
import com.aliexpress.app.init.tasks.C7767z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.android.job.core.task.Task;
import com.taobao.android.job.core.task.TaskProvider;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kp.C18739c;
import kp.C18743g;
import p437ns.C19509a;
import p502q.C20314a;

/* renamed from: ip.b */
/* loaded from: classes.dex */
public final class C16849b implements TaskProvider {

    /* renamed from: a */
    public static final a f49248a = new a(null);

    /* renamed from: ip.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.taobao.android.job.core.task.TaskProvider
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Task provideTask(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -2028760298:
                    if (str.equals(C20314a.MONITOR_POINT_MULTI_PROCESS)) {
                        return new C18739c();
                    }
                    break;
                case -1977187602:
                    if (str.equals("ScreenConfig")) {
                        return new C7766y();
                    }
                    break;
                case -1927939097:
                    if (str.equals("LanguageFont")) {
                        return new C7755n();
                    }
                    break;
                case -1920360358:
                    if (str.equals("GeoIpUtil")) {
                        return new C7753l();
                    }
                    break;
                case -1912441951:
                    if (str.equals("LoadModules")) {
                        return new C7756o();
                    }
                    break;
                case -1846959740:
                    if (str.equals("Ripper")) {
                        return new C7765x();
                    }
                    break;
                case -1793846797:
                    if (str.equals("UGCMTK")) {
                        return new C7741e0();
                    }
                    break;
                case -1449816694:
                    if (str.equals("AppConfigManager")) {
                        return new C7732a();
                    }
                    break;
                case -1433324633:
                    if (str.equals("UTAnalytics")) {
                        return new C7743f0();
                    }
                    break;
                case -1428575558:
                    if (str.equals("FelinPremier")) {
                        return new C7746h();
                    }
                    break;
                case -1319422845:
                    if (str.equals("CurrencyStage0")) {
                        return new C7742f();
                    }
                    break;
                case -1162601714:
                    if (str.equals("GdmRefreshToken")) {
                        return new C7750j();
                    }
                    break;
                case -1051500054:
                    if (str.equals("WindVane")) {
                        return new C7747h0();
                    }
                    break;
                case -786828786:
                    if (str.equals("Network")) {
                        return new C7759r();
                    }
                    break;
                case -694273548:
                    if (str.equals("OrangeConfigedTask")) {
                        return new C7761t();
                    }
                    break;
                case -655535595:
                    if (str.equals("GdmSecurityGuard")) {
                        return new C7752k();
                    }
                    break;
                case -547811547:
                    if (str.equals("Combined")) {
                        return new C7734b();
                    }
                    break;
                case -533968474:
                    if (str.equals("InitNetwork4Child")) {
                        return new C18743g();
                    }
                    break;
                case -289450879:
                    if (str.equals("InitMtopRouter")) {
                        return new C7757p();
                    }
                    break;
                case -208075952:
                    if (str.equals("NetWorkUtil")) {
                        return new C7758q();
                    }
                    break;
                case -154914909:
                    if (str.equals("SkyConfig")) {
                        return new C7735b0();
                    }
                    break;
                case -134248946:
                    if (str.equals("AppConfigCacheManager")) {
                        return new C7736c();
                    }
                    break;
                case -100780317:
                    if (str.equals("GdmCurrencyUtil")) {
                        return new C7748i();
                    }
                    break;
                case 83201:
                    if (str.equals("Sky")) {
                        return new C7733a0();
                    }
                    break;
                case 2318600:
                    if (str.equals("Json")) {
                        return new C7754m();
                    }
                    break;
                case 35051952:
                    if (str.equals("ConfigHelper")) {
                        return new C7738d();
                    }
                    break;
                case 76362617:
                    if (str.equals("OpCmd")) {
                        return new C7760s();
                    }
                    break;
                case 458683921:
                    if (str.equals("OrangeMainThread")) {
                        return new C7762u();
                    }
                    break;
                case 469153037:
                    if (str.equals("UserGestureTrack")) {
                        return new C7745g0();
                    }
                    break;
                case 685183671:
                    if (str.equals("UgcAdapterService")) {
                        return new C7739d0();
                    }
                    break;
                case 863239531:
                    if (str.equals("Painter")) {
                        return new C7763v();
                    }
                    break;
                case 883945007:
                    if (str.equals("WindVaneSdkBA")) {
                        return new C7749i0();
                    }
                    break;
                case 1064366890:
                    if (str.equals("CountryManagerStage1")) {
                        return new C7740e();
                    }
                    break;
                case 1163401484:
                    if (str.equals("WindVaneSdkChild")) {
                        return new C7751j0();
                    }
                    break;
                case 1302984559:
                    if (str.equals("EventCenter")) {
                        return new C7744g();
                    }
                    break;
                case 1386504477:
                    if (str.equals("TrafficSdk")) {
                        return new C7737c0();
                    }
                    break;
                case 1842122843:
                    if (str.equals("RemoteLaunchConfig")) {
                        return new C7764w();
                    }
                    break;
                case 1974223126:
                    if (str.equals("SearchFramework")) {
                        return new C7767z();
                    }
                    break;
                case 2106221321:
                    if (str.equals("SecurityBridge")) {
                        return new InitSecurityBridge();
                    }
                    break;
            }
        }
        C19509a.f57342a.m62528a("AETaskProvider", "Task Not Found: id: " + str);
        return null;
    }
}
