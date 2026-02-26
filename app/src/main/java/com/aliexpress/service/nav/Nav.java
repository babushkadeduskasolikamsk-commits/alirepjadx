package com.aliexpress.service.nav;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.AbstractC0272a;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.widget.Toast;
import androidx.core.app.AbstractC1528b;
import androidx.core.app.C1529c;
import androidx.core.content.ContextCompat;
import com.adjust.sdk.Constants;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.firebase.utils.AbstractC4884d;
import com.aliexpress.aer.core.firebase.utils.WebViewCallLocationException;
import com.aliexpress.aer.core.navigation.tracer.NavigationTracer;
import com.taobao.orange.OConstant;
import j10.AbstractC17382a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p317j0.InterfaceC17370c;
import p364kf.C17759a;
import s30.C21413g;
import s30.C21415i;

/* loaded from: classes.dex */
public class Nav {

    /* renamed from: A */
    public static volatile InterfaceC8170g f25161A = null;

    /* renamed from: n */
    public static InterfaceC8168e f25162n = null;

    /* renamed from: o */
    public static boolean f25163o = false;

    /* renamed from: q */
    public static Class f25165q;

    /* renamed from: s */
    public static InterfaceC8166c f25167s;

    /* renamed from: t */
    public static int[] f25168t;

    /* renamed from: y */
    public static InterfaceC8167d f25173y;

    /* renamed from: z */
    public static final InterfaceC8170g f25174z;

    /* renamed from: a */
    public InterfaceC17370c f25175a;

    /* renamed from: b */
    public boolean f25176b;

    /* renamed from: c */
    public C1529c f25177c;

    /* renamed from: d */
    public final Context f25178d;

    /* renamed from: g */
    public boolean f25181g;

    /* renamed from: h */
    public boolean f25182h;

    /* renamed from: j */
    public boolean f25184j;

    /* renamed from: k */
    public boolean f25185k;

    /* renamed from: l */
    public boolean f25186l;

    /* renamed from: m */
    public List f25187m;

    /* renamed from: p */
    public static List f25164p = new ArrayList();

    /* renamed from: r */
    public static Boolean f25166r = null;

    /* renamed from: u */
    public static final List f25169u = Arrays.asList(OConstant.HTTP, "https");

    /* renamed from: v */
    public static final List f25170v = new CopyOnWriteArrayList();

    /* renamed from: w */
    public static final List f25171w = new ArrayList();

    /* renamed from: x */
    public static final SparseArray f25172x = new SparseArray();

    /* renamed from: f */
    public int f25180f = -1;

    /* renamed from: i */
    public List f25183i = new ArrayList();

    /* renamed from: e */
    public Intent f25179e = new Intent("android.intent.action.VIEW");

    public static class ChineseDispatcherInvokedException extends Exception {
        private ChineseDispatcherInvokedException() {
        }
    }

    /* loaded from: classes4.dex */
    public static class NavHookIntent extends Intent {
        private NavHookIntent() {
        }
    }

    /* loaded from: classes4.dex */
    public static class NavigationCanceledException extends Exception {
        private static final long serialVersionUID = 5015146091187397488L;

        public NavigationCanceledException(String str) {
            super(str);
        }
    }

    /* renamed from: com.aliexpress.service.nav.Nav$a */
    public class C8164a implements NavigationTracer.InterfaceC5179a {

        /* renamed from: a */
        public final /* synthetic */ AtomicBoolean f25188a;

        public C8164a(AtomicBoolean atomicBoolean) {
            this.f25188a = atomicBoolean;
        }

        @Override // com.aliexpress.aer.core.navigation.tracer.NavigationTracer.InterfaceC5179a
        /* renamed from: a */
        public void mo21129a() {
            this.f25188a.set(true);
        }

        @Override // com.aliexpress.aer.core.navigation.tracer.NavigationTracer.InterfaceC5179a
        /* renamed from: b */
        public void mo21130b(Intent intent) {
            NavigationTracer.m21111f(Nav.this.f25179e, intent);
        }
    }

    /* renamed from: com.aliexpress.service.nav.Nav$b */
    public static final class C8165b implements InterfaceC8170g {
        @Override // com.aliexpress.service.nav.Nav.InterfaceC8170g
        /* renamed from: a */
        public ResolveInfo mo29174a(PackageManager packageManager, Intent intent, int i11) {
            return packageManager.resolveActivity(intent, i11);
        }

        @Override // com.aliexpress.service.nav.Nav.InterfaceC8170g
        /* renamed from: b */
        public List mo29175b(PackageManager packageManager, Intent intent, int i11) {
            return packageManager.queryIntentActivities(intent, i11);
        }

        public C8165b() {
        }
    }

    /* renamed from: com.aliexpress.service.nav.Nav$c */
    public interface InterfaceC8166c {
        /* renamed from: a */
        void mo29148a(Context context, String str);
    }

    /* renamed from: com.aliexpress.service.nav.Nav$d */
    public interface InterfaceC8167d {
        /* renamed from: a */
        boolean mo29155a(Intent intent, Exception exc);
    }

    /* renamed from: com.aliexpress.service.nav.Nav$e */
    public interface InterfaceC8168e {
        /* renamed from: a */
        void mo29153a(Intent intent);

        /* renamed from: b */
        String mo29154b(Context context, InterfaceC17370c interfaceC17370c, String str);
    }

    /* renamed from: com.aliexpress.service.nav.Nav$f */
    public interface InterfaceC8169f {
        /* renamed from: a */
        boolean mo29152a(Context context, Intent intent);
    }

    /* renamed from: com.aliexpress.service.nav.Nav$g */
    public interface InterfaceC8170g {
        /* renamed from: a */
        ResolveInfo mo29174a(PackageManager packageManager, Intent intent, int i11);

        /* renamed from: b */
        List mo29175b(PackageManager packageManager, Intent intent, int i11);
    }

    /* renamed from: com.aliexpress.service.nav.Nav$h */
    /* loaded from: classes4.dex */
    public final class C8171h implements Comparable {

        /* renamed from: a */
        public final ResolveInfo f25190a;

        /* renamed from: b */
        public int f25191b;

        /* renamed from: c */
        public int f25192c;

        public C8171h(ResolveInfo resolveInfo, int i11, int i12) {
            this.f25190a = resolveInfo;
            this.f25191b = i11;
            this.f25192c = i12;
        }

        @Override // java.lang.Comparable
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(C8171h c8171h) {
            if (this == c8171h) {
                return 0;
            }
            int i11 = c8171h.f25191b;
            int i12 = this.f25191b;
            if (i11 != i12) {
                return i11 - i12;
            }
            int i13 = c8171h.f25192c;
            int i14 = this.f25192c;
            return i13 != i14 ? i13 - i14 : System.identityHashCode(this) < System.identityHashCode(c8171h) ? -1 : 1;
        }
    }

    static {
        C8165b c8165b = new C8165b();
        f25174z = c8165b;
        f25161A = c8165b;
    }

    public Nav(Context context) {
        this.f25176b = false;
        this.f25178d = context;
        if (m30767l() && !(context instanceof Activity)) {
            Log.e("Nav", "NAV ERROR: Nav.from() best to use Activity if possible");
        }
        this.f25176b = f25163o;
    }

    /* renamed from: h */
    public static Nav m30740h(Context context) {
        return new Nav(context);
    }

    /* renamed from: q */
    public static void m30741q(InterfaceC8169f interfaceC8169f) {
        f25170v.add(interfaceC8169f);
    }

    /* renamed from: r */
    public static void m30742r(InterfaceC8166c interfaceC8166c) {
        f25167s = interfaceC8166c;
    }

    /* renamed from: s */
    public static void m30743s(boolean z11) {
        f25163o = z11;
    }

    /* renamed from: t */
    public static void m30744t(InterfaceC8167d interfaceC8167d) {
        f25173y = interfaceC8167d;
    }

    /* renamed from: u */
    public static void m30745u(InterfaceC8168e interfaceC8168e) {
        f25162n = interfaceC8168e;
    }

    /* renamed from: v */
    public static void m30746v(InterfaceC8170g interfaceC8170g) {
        f25161A = interfaceC8170g;
    }

    /* renamed from: A */
    public final Intent m30747A(Uri uri, boolean z11) {
        if (uri == null || uri.getScheme() == null || !uri.getScheme().equals("intent")) {
            this.f25179e.setData(uri);
        } else {
            this.f25179e = AbstractC8172a.m30778a(uri.toString(), this.f25178d);
        }
        AbstractC0272a.m854a(f25172x.get(4));
        if (!this.f25185k) {
            int i11 = 0;
            while (true) {
                SparseArray sparseArray = f25172x;
                if (i11 >= sparseArray.size()) {
                    break;
                }
                int iKeyAt = sparseArray.keyAt(i11);
                if (iKeyAt != 4) {
                    AbstractC0272a.m854a(sparseArray.get(iKeyAt));
                }
                i11++;
            }
        }
        if (!this.f25179e.hasExtra(Constants.REFERRER)) {
            Context context = this.f25178d;
            if (context instanceof Activity) {
                Intent intent = ((Activity) context).getIntent();
                if (intent != null) {
                    Uri data = intent.getData();
                    if (data != null) {
                        this.f25179e.putExtra(Constants.REFERRER, data.toString());
                    } else {
                        ComponentName component = intent.getComponent();
                        if (component != null) {
                            this.f25179e.putExtra(Constants.REFERRER, new Intent().setComponent(component).toUri(0));
                        } else {
                            this.f25179e.putExtra(Constants.REFERRER, intent.toUri(0));
                        }
                    }
                }
            } else if (context != null) {
                this.f25179e.putExtra(Constants.REFERRER, context.getPackageName());
            }
        }
        List list = f25171w;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((InterfaceC8169f) it.next()).mo29152a(this.f25178d, this.f25179e)) {
                    return null;
                }
            }
        }
        if (z11) {
            List list2 = f25170v;
            if (!list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (!((InterfaceC8169f) it2.next()).mo29152a(this.f25178d, this.f25179e)) {
                        return null;
                    }
                }
            }
        }
        return this.f25179e;
    }

    /* renamed from: B */
    public boolean m30748B(Uri uri) {
        return m30749C(uri, false);
    }

    /* renamed from: C */
    public boolean m30749C(Uri uri, boolean z11) {
        int[] iArr;
        InterfaceC8167d interfaceC8167d = z11 ? null : f25173y;
        m30752F(uri.toString());
        Intent intentM30775z = m30775z(uri);
        if (intentM30775z == null) {
            if (interfaceC8167d != null) {
                C8174c.m30787i("Couldn't convert " + uri + " to Intent. Trying to run webview fallback");
                interfaceC8167d.mo29155a(this.f25179e, new NavigationCanceledException("Intent resolve was null"));
            } else {
                C8174c.m30787i("Couldn't convert " + uri + " to Intent");
            }
            m30753G();
            return false;
        }
        if (intentM30775z instanceof NavHookIntent) {
            C8174c.m30794p(uri.toString(), "NavHookIntent is involved");
            C8174c.m30787i("NavHookIntent did something");
            m30753G();
            return true;
        }
        Context context = this.f25178d;
        if (context == null) {
            if (interfaceC8167d != null) {
                C8174c.m30794p(uri.toString(), "Context is null. Running fallback to webview");
                interfaceC8167d.mo29155a(this.f25179e, new NavigationCanceledException("Context shouldn't null"));
            }
            Log.e("Nav", "Nav context was null");
            C8174c.m30787i("Context is null for " + uri.toString());
            m30753G();
            return false;
        }
        try {
            if (AbstractC17382a.m56577c(context)) {
                intentM30775z.setAction("android.intent.action.VIEW");
                intentM30775z.addCategory("android.intent.category.BROWSABLE");
                C8174c.m30787i("Instant app navigation is running for " + uri.toString());
                this.f25178d.startActivity(intentM30775z);
                return true;
            }
            C8174c.m30779a("Last chance for " + uri + ". Querying activities...");
            if (this.f25181g) {
                intentM30775z.setAction("android.intent.action.NAV.ACTION");
                List listMo29175b = f25161A.mo29175b(this.f25178d.getPackageManager(), intentM30775z, 65536);
                intentM30775z.setAction("android.intent.action.VIEW");
                ResolveInfo resolveInfoM30771p = m30771p(listMo29175b, intentM30775z);
                if (resolveInfoM30771p == null) {
                    m30766k(uri, intentM30775z);
                }
                ActivityInfo activityInfo = resolveInfoM30771p.activityInfo;
                intentM30775z.setClassName(activityInfo.packageName, activityInfo.name);
                C8174c.m30779a("Found an activity " + resolveInfoM30771p.activityInfo.name + " for " + intentM30775z.getDataString());
            } else {
                intentM30775z.setAction("android.intent.action.NAV.ACTION");
                if (m30764i()) {
                    intentM30775z.setPackage(this.f25178d.getPackageName());
                }
                List listMo29175b2 = f25161A.mo29175b(this.f25178d.getPackageManager(), intentM30775z, 65536);
                intentM30775z.setAction("android.intent.action.VIEW");
                ResolveInfo resolveInfoM30770o = m30770o(listMo29175b2);
                if (resolveInfoM30770o != null) {
                    C8174c.m30779a("Found an activity " + resolveInfoM30770o.activityInfo.name + " for " + intentM30775z.getDataString());
                    ActivityInfo activityInfo2 = resolveInfoM30770o.activityInfo;
                    intentM30775z.setClassName(activityInfo2.packageName, activityInfo2.name);
                } else {
                    if (listMo29175b2 != null && !listMo29175b2.isEmpty()) {
                        C8174c.m30787i("All matching activities are filtered out");
                        m30753G();
                        return false;
                    }
                    if (this.f25175a != null) {
                        C8174c.m30787i("Activity is not found. Running " + intentM30775z.getDataString() + " in " + this.f25175a.getClass().getName());
                        m30753G();
                        this.f25175a.loadUrl(intentM30775z.getDataString());
                        return true;
                    }
                    m30766k(uri, intentM30775z);
                }
            }
            InterfaceC8168e interfaceC8168e = f25162n;
            if (interfaceC8168e != null) {
                interfaceC8168e.mo29153a(intentM30775z);
            }
            List list = this.f25187m;
            if (list != null) {
                list.add(this.f25179e);
                C8174c.m30794p(uri.toString(), "mTaskStack is involved");
                List list2 = this.f25187m;
                m30774y((Intent[]) list2.toArray(new Intent[list2.size()]));
            } else if (this.f25180f >= 0) {
                C8174c.m30794p(uri.toString(), "startActivityForResult is running");
                C1529c c1529c = this.f25177c;
                if (c1529c != null) {
                    AbstractC1528b.m6723A((Activity) this.f25178d, intentM30775z, this.f25180f, c1529c.mo6743b());
                } else {
                    ((Activity) this.f25178d).startActivityForResult(intentM30775z, this.f25180f);
                }
            } else {
                if (!(this.f25178d instanceof Activity)) {
                    intentM30775z.addFlags(268435456);
                }
                C1529c c1529c2 = this.f25177c;
                if (c1529c2 != null) {
                    ContextCompat.m6914r(this.f25178d, intentM30775z, c1529c2.mo6743b());
                } else {
                    this.f25178d.startActivity(intentM30775z);
                }
            }
            if (!this.f25186l && (iArr = f25168t) != null) {
                Context context2 = this.f25178d;
                if (context2 instanceof Activity) {
                    ((Activity) context2).overridePendingTransition(iArr[0], iArr[1]);
                }
            }
            InterfaceC8166c interfaceC8166c = f25167s;
            if (interfaceC8166c != null) {
                interfaceC8166c.mo29148a(this.f25178d, intentM30775z.getDataString());
            }
            if (m30767l() && intentM30775z.getData() != null) {
                String string = intentM30775z.getData().toString();
                if (string.length() > 5120) {
                    Toast.makeText(this.f25178d, "Your url : " + string + " is too large which may cause Exception, plz check it!", 1).show();
                }
            }
            C8174c.m30787i((intentM30775z.getComponent() != null ? intentM30775z.getComponent().getClassName() : "") + " activity for " + uri.toString() + " should been started");
            return true;
        } catch (ActivityNotFoundException e11) {
            if (m30767l()) {
                uri.toString();
            }
            String str = "Activity is not found for " + uri;
            if (interfaceC8167d != null) {
                str = str + ". Trying to run webview fallback";
            }
            C8174c.m30787i(str);
            return interfaceC8167d != null && interfaceC8167d.mo29155a(intentM30775z, e11);
        } catch (Exception unused) {
            m30753G();
            return false;
        }
    }

    /* renamed from: D */
    public boolean m30750D(String str) {
        return m30751E(str, false);
    }

    /* renamed from: E */
    public boolean m30751E(String str, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        C8174c.m30791m(str, "old");
        m30752F(str);
        if (m30767l()) {
            str.toString();
        }
        InterfaceC8168e interfaceC8168eM30765j = m30765j();
        if (interfaceC8168eM30765j != null) {
            try {
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                C8164a c8164a = new C8164a(atomicBoolean);
                NavigationTracer.m21109d(c8164a);
                String strMo29154b = interfaceC8168eM30765j.mo29154b(this.f25178d, this.f25175a, str);
                if (!str.equals(strMo29154b) && C17759a.m57808F0()) {
                    AbstractC4882b.m20317e(C21415i.m68740b(), new ChineseDispatcherInvokedException(), new C21413g.a().m68738c("uri", str).m68738c("newUri", strMo29154b).m68737b());
                }
                NavigationTracer.m21114l(c8164a);
                if (strMo29154b != null) {
                    return m30749C(Uri.parse(strMo29154b), z11);
                }
                if (!atomicBoolean.get()) {
                    NavigationTracer.m21116n(this.f25179e);
                }
                C8174c.m30787i("NavInterceptProcessor returns null. It means success or failure");
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return m30749C(Uri.parse(str), z11);
    }

    /* renamed from: F */
    public final void m30752F(String str) {
        Context context = this.f25178d;
        if (context instanceof Activity) {
            NavigationTracer.m21110e((Activity) context, this.f25179e);
        }
        NavigationTracer.m21118t(this.f25179e, str);
    }

    /* renamed from: G */
    public final void m30753G() {
        NavigationTracer.m21116n(this.f25179e);
    }

    /* renamed from: H */
    public Nav m30754H(String str) {
        this.f25179e.addCategory(str);
        return this;
    }

    /* renamed from: I */
    public Nav m30755I(Bundle bundle) {
        if (bundle == null) {
            return this;
        }
        this.f25179e.putExtras(bundle);
        return this;
    }

    /* renamed from: J */
    public Nav m30756J(int i11) {
        this.f25179e.addFlags(i11);
        return this;
    }

    /* renamed from: K */
    public Nav m30757K(InterfaceC17370c interfaceC17370c) {
        if (interfaceC17370c != null) {
            this.f25175a = interfaceC17370c;
        }
        return this;
    }

    /* renamed from: b */
    public Nav m30758b() {
        this.f25181g = true;
        return this;
    }

    /* renamed from: c */
    public final boolean m30759c(ComponentName componentName, ComponentName componentName2) throws PackageManager.NameNotFoundException {
        boolean z11;
        if (componentName.equals(componentName2)) {
            return true;
        }
        try {
            ActivityInfo activityInfo = this.f25178d.getPackageManager().getActivityInfo(componentName, 0);
            ActivityInfo activityInfo2 = this.f25178d.getPackageManager().getActivityInfo(componentName2, 0);
            if (activityInfo.targetActivity != null) {
                componentName = new ComponentName(this.f25178d, activityInfo.targetActivity);
                z11 = true;
            } else {
                z11 = false;
            }
            if (activityInfo2.targetActivity != null) {
                componentName2 = new ComponentName(this.f25178d, activityInfo2.targetActivity);
                z11 = true;
            }
            if (z11) {
                if (componentName.equals(componentName2)) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    /* renamed from: d */
    public Nav m30760d(Class cls) {
        this.f25183i.add(new ComponentName(this.f25178d, (Class<?>) cls));
        return this;
    }

    /* renamed from: e */
    public Nav m30761e() {
        this.f25182h = true;
        return this;
    }

    /* renamed from: f */
    public final List m30762f(List list) {
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ResolveInfo resolveInfo = (ResolveInfo) it.next();
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
            if (this.f25182h && m30769n(componentName)) {
                C8174c.m30779a("Filtered loopback. We are already on requested activity " + componentName.getClassName());
            } else if (m30768m(componentName)) {
                C8174c.m30779a("Filtered disallowed activity " + componentName.getClassName());
            } else {
                arrayList.add(resolveInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public Nav m30763g(int i11) {
        if (this.f25178d instanceof Activity) {
            this.f25180f = i11;
            return this;
        }
        throw new IllegalStateException("Only valid from Activity, but from " + this.f25178d);
    }

    /* renamed from: i */
    public boolean m30764i() {
        SharedPreferences sharedPreferences;
        Boolean bool = f25166r;
        if (bool != null) {
            return bool.booleanValue();
        }
        Context context = this.f25178d;
        if (context == null || (sharedPreferences = context.getSharedPreferences("nav_config", 0)) == null) {
            return true;
        }
        Boolean boolValueOf = Boolean.valueOf(sharedPreferences.getBoolean("set_package_name", true));
        f25166r = boolValueOf;
        return boolValueOf.booleanValue();
    }

    /* renamed from: j */
    public final InterfaceC8168e m30765j() {
        if (this.f25176b) {
            return null;
        }
        return f25162n;
    }

    /* renamed from: k */
    public final void m30766k(Uri uri, Intent intent) {
        String scheme = uri.getScheme();
        if (f25165q == null || scheme == null || !f25169u.contains(scheme)) {
            throw new ActivityNotFoundException("No Activity found to handle " + intent);
        }
        intent.setClass(this.f25178d, f25165q);
        C8174c.m30779a("Activity is not found. Going to run uri " + intent.getDataString() + " in " + f25165q.getName());
        AbstractC4884d.m20319a(intent, new WebViewCallLocationException());
    }

    /* renamed from: l */
    public final boolean m30767l() {
        Context context = this.f25178d;
        return (context == null || (context.getApplicationInfo().flags & 2) == 0) ? false : true;
    }

    /* renamed from: m */
    public final boolean m30768m(ComponentName componentName) {
        Iterator it = this.f25183i.iterator();
        while (it.hasNext()) {
            if (m30759c(componentName, (ComponentName) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: n */
    public final boolean m30769n(ComponentName componentName) {
        Context context = this.f25178d;
        return (context instanceof Activity) && m30759c(componentName, ((Activity) context).getComponentName());
    }

    /* renamed from: o */
    public final ResolveInfo m30770o(List list) {
        List<ResolveInfo> listM30762f = m30762f(list);
        if (this.f25178d == null) {
            return null;
        }
        if (listM30762f.size() == 1) {
            if (((ResolveInfo) listM30762f.get(0)).activityInfo.packageName.endsWith(this.f25178d.getPackageName())) {
                return (ResolveInfo) listM30762f.get(0);
            }
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : listM30762f) {
            if (!TextUtils.isEmpty(resolveInfo.activityInfo.packageName)) {
                if (resolveInfo.activityInfo.packageName.endsWith(this.f25178d.getPackageName())) {
                    arrayList.add(new C8171h(resolveInfo, resolveInfo.priority, 1));
                } else {
                    String str = resolveInfo.activityInfo.packageName;
                    String packageName = this.f25178d.getPackageName();
                    String[] strArrSplit = str.split("\\.");
                    String[] strArrSplit2 = packageName.split("\\.");
                    if (strArrSplit.length >= 2 && strArrSplit2.length >= 2 && strArrSplit[0].equals(strArrSplit2[0]) && strArrSplit[1].equals(strArrSplit2[1])) {
                        arrayList.add(new C8171h(resolveInfo, resolveInfo.priority, 0));
                    }
                }
            }
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        ResolveInfo resolveInfo2 = ((C8171h) arrayList.get(0)).f25190a;
        arrayList.clear();
        if (resolveInfo2.activityInfo.packageName.endsWith(this.f25178d.getPackageName())) {
            return resolveInfo2;
        }
        return null;
    }

    /* renamed from: p */
    public final ResolveInfo m30771p(List list, Intent intent) {
        if (this.f25178d == null) {
            return null;
        }
        if (list != null && list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ResolveInfo resolveInfo = (ResolveInfo) it.next();
                if (f25164p.contains(resolveInfo.activityInfo.packageName)) {
                    return resolveInfo;
                }
            }
        }
        return f25161A.mo29174a(this.f25178d.getPackageManager(), intent, 65536);
    }

    /* renamed from: w */
    public Nav m30772w(boolean z11) {
        this.f25176b = z11;
        return this;
    }

    /* renamed from: x */
    public Nav m30773x() {
        this.f25184j = true;
        return this;
    }

    /* renamed from: y */
    public final void m30774y(Intent[] intentArr) {
        Context context = this.f25178d;
        if (context == null) {
            return;
        }
        context.startActivities(intentArr);
    }

    /* renamed from: z */
    public final Intent m30775z(Uri uri) {
        return m30747A(uri, !this.f25184j);
    }
}
