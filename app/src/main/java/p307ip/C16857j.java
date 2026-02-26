package p307ip;

import com.aliexpress.app.init.tasks.C7732a;
import com.aliexpress.app.init.tasks.C7733a0;
import com.aliexpress.app.init.tasks.C7739d0;
import com.aliexpress.app.init.tasks.C7740e;
import com.aliexpress.app.init.tasks.C7742f;
import com.aliexpress.app.init.tasks.C7744g;
import com.aliexpress.app.init.tasks.C7746h;
import com.aliexpress.app.init.tasks.C7748i;
import com.aliexpress.app.init.tasks.C7750j;
import com.aliexpress.app.init.tasks.C7752k;
import com.aliexpress.app.init.tasks.C7754m;
import com.aliexpress.app.init.tasks.C7755n;
import com.aliexpress.app.init.tasks.C7757p;
import com.aliexpress.app.init.tasks.C7758q;
import com.aliexpress.app.init.tasks.C7759r;
import com.aliexpress.app.init.tasks.C7760s;
import com.aliexpress.app.init.tasks.C7762u;
import com.aliexpress.app.init.tasks.C7763v;
import com.aliexpress.app.init.tasks.C7765x;
import com.aliexpress.app.init.tasks.C7766y;
import com.aliexpress.app.init.tasks.C7767z;
import com.taobao.android.job.core.task.Task;
import com.taobao.android.job.core.task.TaskProvider;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p437ns.C19509a;

/* renamed from: ip.j */
/* loaded from: classes.dex */
public final class C16857j implements TaskProvider {

    /* renamed from: a */
    public static final a f49261a = new a(null);

    /* renamed from: ip.j$a */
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
                case -1846959740:
                    if (str.equals("Ripper")) {
                        return new C7765x();
                    }
                    break;
                case -1449816694:
                    if (str.equals("AppConfigManager")) {
                        return new C7732a();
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
                case -786828786:
                    if (str.equals("Network")) {
                        return new C7759r();
                    }
                    break;
                case -655535595:
                    if (str.equals("GdmSecurityGuard")) {
                        return new C7752k();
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
                case 1064366890:
                    if (str.equals("CountryManagerStage1")) {
                        return new C7740e();
                    }
                    break;
                case 1302984559:
                    if (str.equals("EventCenter")) {
                        return new C7744g();
                    }
                    break;
                case 1974223126:
                    if (str.equals("SearchFramework")) {
                        return new C7767z();
                    }
                    break;
            }
        }
        C19509a.f57342a.m62528a("AETaskProvider", "Task Not Found: id: " + str);
        return null;
    }
}
