package androidx.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.core.app.AbstractC1528b;
import androidx.core.app.C1529c;
import androidx.core.app.C1535i;
import androidx.core.app.C1548v;
import androidx.core.app.InterfaceC1544r;
import androidx.core.app.InterfaceC1545s;
import androidx.core.app.InterfaceC1546t;
import androidx.core.util.InterfaceC1607b;
import androidx.core.view.C1686k;
import androidx.core.view.InterfaceC1684j;
import androidx.core.view.InterfaceC1692n;
import androidx.tracing.AbstractC2819a;
import androidx.view.AbstractC2181w0;
import androidx.view.AbstractC2771f;
import androidx.view.C2159l0;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.C2182x;
import androidx.view.C2768c;
import androidx.view.C2769d;
import androidx.view.ComponentActivity;
import androidx.view.FragmentC2151h0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2172s;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2179v0;
import androidx.view.InterfaceC2770e;
import androidx.view.Lifecycle;
import androidx.view.SavedStateHandleSupport;
import androidx.view.ViewTreeViewModelStoreOwner;
import androidx.view.contextaware.C0437b;
import androidx.view.contextaware.InterfaceC0436a;
import androidx.view.contextaware.InterfaceC0439d;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.ActivityResultRegistry;
import androidx.view.result.IntentSenderRequest;
import androidx.view.result.InterfaceC0464a;
import androidx.view.result.InterfaceC0465b;
import androidx.view.result.InterfaceC0468e;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p350k0.AbstractC17618a;
import p482p2.InterfaceC20012d;
import p482p2.InterfaceC20013e;
import p483p3.AbstractC20042a;
import p483p3.C20045d;

/* loaded from: classes.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements InterfaceC0436a, InterfaceC2178v, InterfaceC2179v0, InterfaceC2164o, InterfaceC2770e, InterfaceC0475w, InterfaceC0468e, InterfaceC0465b, InterfaceC20012d, InterfaceC20013e, InterfaceC1545s, InterfaceC1544r, InterfaceC1546t, InterfaceC1684j, InterfaceC0471s {

    /* renamed from: c */
    public final C0437b f1120c;

    /* renamed from: d */
    public final C1686k f1121d;

    /* renamed from: e */
    public final C2182x f1122e;

    /* renamed from: f */
    public final C2769d f1123f;

    /* renamed from: g */
    public C2177u0 f1124g;

    /* renamed from: h */
    public C2169q0.b f1125h;

    /* renamed from: i */
    public OnBackPressedDispatcher f1126i;

    /* renamed from: j */
    public final InterfaceExecutorC0414f f1127j;

    /* renamed from: k */
    public final C0454r f1128k;

    /* renamed from: l */
    public int f1129l;

    /* renamed from: m */
    public final AtomicInteger f1130m;

    /* renamed from: n */
    public final ActivityResultRegistry f1131n;

    /* renamed from: o */
    public final CopyOnWriteArrayList f1132o;

    /* renamed from: p */
    public final CopyOnWriteArrayList f1133p;

    /* renamed from: q */
    public final CopyOnWriteArrayList f1134q;

    /* renamed from: r */
    public final CopyOnWriteArrayList f1135r;

    /* renamed from: s */
    public final CopyOnWriteArrayList f1136s;

    /* renamed from: t */
    public boolean f1137t;

    /* renamed from: u */
    public boolean f1138u;

    /* renamed from: androidx.activity.ComponentActivity$a */
    public class C0409a extends ActivityResultRegistry {

        /* renamed from: androidx.activity.ComponentActivity$a$a */
        /* loaded from: classes3.dex */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ int f1144a;

            /* renamed from: b */
            public final /* synthetic */ AbstractC17618a.a f1145b;

            public a(int i11, AbstractC17618a.a aVar) {
                this.f1144a = i11;
                this.f1145b = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0409a.this.m1233c(this.f1144a, this.f1145b.m57480a());
            }
        }

        /* renamed from: androidx.activity.ComponentActivity$a$b */
        /* loaded from: classes3.dex */
        public class b implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ int f1147a;

            /* renamed from: b */
            public final /* synthetic */ IntentSender.SendIntentException f1148b;

            public b(int i11, IntentSender.SendIntentException sendIntentException) {
                this.f1147a = i11;
                this.f1148b = sendIntentException;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0409a.this.m1232b(this.f1147a, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.f1148b));
            }
        }

        public C0409a() {
        }

        @Override // androidx.view.result.ActivityResultRegistry
        /* renamed from: f */
        public void mo1156f(int i11, AbstractC17618a abstractC17618a, Object obj, C1529c c1529c) {
            Bundle bundleMo6743b;
            int i12;
            ComponentActivity componentActivity = ComponentActivity.this;
            AbstractC17618a.a aVarMo57479b = abstractC17618a.mo57479b(componentActivity, obj);
            if (aVarMo57479b != null) {
                new Handler(Looper.getMainLooper()).post(new a(i11, aVarMo57479b));
                return;
            }
            Intent intentMo1228a = abstractC17618a.mo1228a(componentActivity, obj);
            if (intentMo1228a.getExtras() != null && intentMo1228a.getExtras().getClassLoader() == null) {
                intentMo1228a.setExtrasClassLoader(componentActivity.getClassLoader());
            }
            if (intentMo1228a.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                bundleMo6743b = intentMo1228a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentMo1228a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            } else {
                bundleMo6743b = c1529c != null ? c1529c.mo6743b() : null;
            }
            Bundle bundle = bundleMo6743b;
            if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentMo1228a.getAction())) {
                String[] stringArrayExtra = intentMo1228a.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                AbstractC1528b.m6729x(componentActivity, stringArrayExtra, i11);
                return;
            }
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentMo1228a.getAction())) {
                AbstractC1528b.m6723A(componentActivity, intentMo1228a, i11, bundle);
                return;
            }
            IntentSenderRequest intentSenderRequest = (IntentSenderRequest) intentMo1228a.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                i12 = i11;
                try {
                    AbstractC1528b.m6724B(componentActivity, intentSenderRequest.getIntentSender(), i12, intentSenderRequest.getFillInIntent(), intentSenderRequest.getFlagsMask(), intentSenderRequest.getFlagsValues(), 0, bundle);
                } catch (IntentSender.SendIntentException e11) {
                    e = e11;
                    new Handler(Looper.getMainLooper()).post(new b(i12, e));
                }
            } catch (IntentSender.SendIntentException e12) {
                e = e12;
                i12 = i11;
            }
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$b */
    public class RunnableC0410b implements Runnable {
        public RunnableC0410b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ComponentActivity.super.onBackPressed();
            } catch (IllegalStateException e11) {
                if (!TextUtils.equals(e11.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e11;
                }
            } catch (NullPointerException e12) {
                if (!TextUtils.equals(e12.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                    throw e12;
                }
            }
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$c */
    public static class C0411c {
        /* renamed from: a */
        public static void m1157a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$d */
    public static class C0412d {
        /* renamed from: a */
        public static OnBackInvokedDispatcher m1158a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$e */
    public static final class C0413e {

        /* renamed from: a */
        public Object f1151a;

        /* renamed from: b */
        public C2177u0 f1152b;
    }

    /* renamed from: androidx.activity.ComponentActivity$f */
    public interface InterfaceExecutorC0414f extends Executor {
        /* renamed from: c */
        void mo1159c();

        /* renamed from: t */
        void mo1160t(View view);
    }

    /* renamed from: androidx.activity.ComponentActivity$g */
    public class ViewTreeObserverOnDrawListenerC0415g implements InterfaceExecutorC0414f, ViewTreeObserver.OnDrawListener, Runnable {

        /* renamed from: b */
        public Runnable f1154b;

        /* renamed from: a */
        public final long f1153a = SystemClock.uptimeMillis() + 10000;

        /* renamed from: c */
        public boolean f1155c = false;

        public ViewTreeObserverOnDrawListenerC0415g() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m1161a(ViewTreeObserverOnDrawListenerC0415g viewTreeObserverOnDrawListenerC0415g) {
            Runnable runnable = viewTreeObserverOnDrawListenerC0415g.f1154b;
            if (runnable != null) {
                runnable.run();
                viewTreeObserverOnDrawListenerC0415g.f1154b = null;
            }
        }

        @Override // androidx.view.ComponentActivity.InterfaceExecutorC0414f
        /* renamed from: c */
        public void mo1159c() {
            ComponentActivity.this.getWindow().getDecorView().removeCallbacks(this);
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f1154b = runnable;
            View decorView = ComponentActivity.this.getWindow().getDecorView();
            if (!this.f1155c) {
                decorView.postOnAnimation(new Runnable() { // from class: androidx.activity.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        ComponentActivity.ViewTreeObserverOnDrawListenerC0415g.m1161a(this.f1201a);
                    }
                });
            } else if (Looper.myLooper() == Looper.getMainLooper()) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.f1154b;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.f1153a) {
                    this.f1155c = false;
                    ComponentActivity.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.f1154b = null;
            if (ComponentActivity.this.f1128k.m1220d()) {
                this.f1155c = false;
                ComponentActivity.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // androidx.view.ComponentActivity.InterfaceExecutorC0414f
        /* renamed from: t */
        public void mo1160t(View view) {
            if (this.f1155c) {
                return;
            }
            this.f1155c = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }
    }

    public ComponentActivity() {
        this.f1120c = new C0437b();
        this.f1121d = new C1686k(new Runnable() { // from class: androidx.activity.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f1197a.m1148s1();
            }
        });
        this.f1122e = new C2182x(this);
        C2769d c2769dM13081a = C2769d.m13081a(this);
        this.f1123f = c2769dM13081a;
        this.f1126i = null;
        InterfaceExecutorC0414f interfaceExecutorC0414fM1144o1 = m1144o1();
        this.f1127j = interfaceExecutorC0414fM1144o1;
        this.f1128k = new C0454r(interfaceExecutorC0414fM1144o1, new Function0() { // from class: androidx.activity.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentActivity.m1125h1(this.f1198a);
            }
        });
        this.f1130m = new AtomicInteger();
        this.f1131n = new C0409a();
        this.f1132o = new CopyOnWriteArrayList();
        this.f1133p = new CopyOnWriteArrayList();
        this.f1134q = new CopyOnWriteArrayList();
        this.f1135r = new CopyOnWriteArrayList();
        this.f1136s = new CopyOnWriteArrayList();
        this.f1137t = false;
        this.f1138u = false;
        if (mo1133U1() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        int i11 = Build.VERSION.SDK_INT;
        mo1133U1().mo10257a(new InterfaceC2172s() { // from class: androidx.activity.ComponentActivity.2
            @Override // androidx.view.InterfaceC2172s
            /* renamed from: g */
            public void mo1155g(InterfaceC2178v interfaceC2178v, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_STOP) {
                    Window window = ComponentActivity.this.getWindow();
                    View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                    if (viewPeekDecorView != null) {
                        C0411c.m1157a(viewPeekDecorView);
                    }
                }
            }
        });
        mo1133U1().mo10257a(new InterfaceC2172s() { // from class: androidx.activity.ComponentActivity.3
            @Override // androidx.view.InterfaceC2172s
            /* renamed from: g */
            public void mo1155g(InterfaceC2178v interfaceC2178v, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    ComponentActivity.this.f1120c.m1204b();
                    if (!ComponentActivity.this.isChangingConfigurations()) {
                        ComponentActivity.this.mo1134W().m10421a();
                    }
                    ComponentActivity.this.f1127j.mo1159c();
                }
            }
        });
        mo1133U1().mo10257a(new InterfaceC2172s() { // from class: androidx.activity.ComponentActivity.4
            @Override // androidx.view.InterfaceC2172s
            /* renamed from: g */
            public void mo1155g(InterfaceC2178v interfaceC2178v, Lifecycle.Event event) {
                ComponentActivity.this.m1145p1();
                ComponentActivity.this.mo1133U1().mo10260d(this);
            }
        });
        c2769dM13081a.m13083c();
        SavedStateHandleSupport.m10304c(this);
        if (i11 <= 23) {
            mo1133U1().mo10257a(new ImmLeaksCleaner(this));
        }
        mo1138e0().m13079h("android:support:activity-result", new C2768c.c() { // from class: androidx.activity.f
            @Override // androidx.view.C2768c.c
            /* renamed from: a */
            public final Bundle mo1208a() {
                return ComponentActivity.m1124g1(this.f1199a);
            }
        });
        m1142m1(new InterfaceC0439d() { // from class: androidx.activity.g
            @Override // androidx.view.contextaware.InterfaceC0439d
            /* renamed from: a */
            public final void mo1207a(Context context) {
                ComponentActivity.m1123f1(this.f1200a, context);
            }
        });
    }

    /* renamed from: f1 */
    public static /* synthetic */ void m1123f1(ComponentActivity componentActivity, Context context) {
        Bundle bundleM13074b = componentActivity.mo1138e0().m13074b("android:support:activity-result");
        if (bundleM13074b != null) {
            componentActivity.f1131n.m1236g(bundleM13074b);
        }
    }

    /* renamed from: g1 */
    public static /* synthetic */ Bundle m1124g1(ComponentActivity componentActivity) {
        componentActivity.getClass();
        Bundle bundle = new Bundle();
        componentActivity.f1131n.m1237h(bundle);
        return bundle;
    }

    /* renamed from: h1 */
    public static /* synthetic */ Unit m1125h1(ComponentActivity componentActivity) {
        componentActivity.reportFullyDrawn();
        return null;
    }

    @Override // p482p2.InterfaceC20013e
    /* renamed from: K */
    public final void mo1128K(InterfaceC1607b interfaceC1607b) {
        this.f1133p.add(interfaceC1607b);
    }

    @Override // androidx.core.view.InterfaceC1684j
    /* renamed from: K0 */
    public void mo1129K0(InterfaceC1692n interfaceC1692n) {
        this.f1121d.m7637a(interfaceC1692n);
    }

    @Override // androidx.core.app.InterfaceC1545s
    /* renamed from: M */
    public final void mo1130M(InterfaceC1607b interfaceC1607b) {
        this.f1134q.add(interfaceC1607b);
    }

    @Override // androidx.view.result.InterfaceC0465b
    /* renamed from: M0 */
    public final AbstractC0467d mo1131M0(AbstractC17618a abstractC17618a, InterfaceC0464a interfaceC0464a) {
        return m1152u1(abstractC17618a, this.f1131n, interfaceC0464a);
    }

    @Override // androidx.view.InterfaceC0475w
    /* renamed from: N0 */
    public final OnBackPressedDispatcher mo1132N0() {
        if (this.f1126i == null) {
            this.f1126i = new OnBackPressedDispatcher(new RunnableC0410b());
            mo1133U1().mo10257a(new InterfaceC2172s() { // from class: androidx.activity.ComponentActivity.6
                @Override // androidx.view.InterfaceC2172s
                /* renamed from: g */
                public void mo1155g(InterfaceC2178v interfaceC2178v, Lifecycle.Event event) {
                    if (event != Lifecycle.Event.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                        return;
                    }
                    ComponentActivity.this.f1126i.m1178o(C0412d.m1158a((ComponentActivity) interfaceC2178v));
                }
            });
        }
        return this.f1126i;
    }

    @Override // androidx.core.app.ComponentActivity, androidx.view.InterfaceC2178v
    /* renamed from: U1 */
    public Lifecycle mo1133U1() {
        return this.f1122e;
    }

    @Override // androidx.view.InterfaceC2179v0
    /* renamed from: W */
    public C2177u0 mo1134W() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        m1145p1();
        return this.f1124g;
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m1146q1();
        this.f1127j.mo1160t(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.core.app.InterfaceC1544r
    /* renamed from: b0 */
    public final void mo1135b0(InterfaceC1607b interfaceC1607b) {
        this.f1135r.remove(interfaceC1607b);
    }

    @Override // androidx.view.InterfaceC2164o
    /* renamed from: b1 */
    public C2169q0.b mo1136b1() {
        if (this.f1125h == null) {
            this.f1125h = new C2159l0(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
        }
        return this.f1125h;
    }

    @Override // androidx.view.InterfaceC2164o
    /* renamed from: c1 */
    public AbstractC20042a mo1137c1() {
        C20045d c20045d = new C20045d();
        if (getApplication() != null) {
            c20045d.m64330c(C2169q0.a.f7867g, getApplication());
        }
        c20045d.m64330c(SavedStateHandleSupport.f7770a, this);
        c20045d.m64330c(SavedStateHandleSupport.f7771b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            c20045d.m64330c(SavedStateHandleSupport.f7772c, getIntent().getExtras());
        }
        return c20045d;
    }

    @Override // androidx.view.InterfaceC2770e
    /* renamed from: e0 */
    public final C2768c mo1138e0() {
        return this.f1123f.m13082b();
    }

    @Override // androidx.core.view.InterfaceC1684j
    /* renamed from: g0 */
    public void mo1139g0(InterfaceC1692n interfaceC1692n) {
        this.f1121d.m7642f(interfaceC1692n);
    }

    @Override // p482p2.InterfaceC20012d
    /* renamed from: l */
    public final void mo1140l(InterfaceC1607b interfaceC1607b) {
        this.f1132o.add(interfaceC1607b);
    }

    @Override // androidx.view.contextaware.InterfaceC0436a
    /* renamed from: m0 */
    public final void mo1141m0(InterfaceC0439d interfaceC0439d) {
        this.f1120c.m1206d(interfaceC0439d);
    }

    /* renamed from: m1 */
    public final void m1142m1(InterfaceC0439d interfaceC0439d) {
        this.f1120c.m1203a(interfaceC0439d);
    }

    @Override // androidx.core.app.InterfaceC1544r
    /* renamed from: o0 */
    public final void mo1143o0(InterfaceC1607b interfaceC1607b) {
        this.f1135r.add(interfaceC1607b);
    }

    /* renamed from: o1 */
    public final InterfaceExecutorC0414f m1144o1() {
        return new ViewTreeObserverOnDrawListenerC0415g();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (this.f1131n.m1232b(i11, i12, intent)) {
            return;
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        mo1132N0().m1175l();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.f1132o.iterator();
        while (it.hasNext()) {
            ((InterfaceC1607b) it.next()).accept(configuration);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f1123f.m13084d(bundle);
        this.f1120c.m1205c(this);
        super.onCreate(bundle);
        FragmentC2151h0.m10356e(this);
        int i11 = this.f1129l;
        if (i11 != 0) {
            setContentView(i11);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i11, Menu menu) {
        if (i11 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i11, menu);
        this.f1121d.m7638b(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i11, MenuItem menuItem) {
        if (super.onMenuItemSelected(i11, menuItem)) {
            return true;
        }
        if (i11 == 0) {
            return this.f1121d.m7640d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z11) {
        if (this.f1137t) {
            return;
        }
        Iterator it = this.f1135r.iterator();
        while (it.hasNext()) {
            ((InterfaceC1607b) it.next()).accept(new C1535i(z11));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.f1134q.iterator();
        while (it.hasNext()) {
            ((InterfaceC1607b) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i11, Menu menu) {
        this.f1121d.m7639c(menu);
        super.onPanelClosed(i11, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z11) {
        if (this.f1138u) {
            return;
        }
        Iterator it = this.f1136s.iterator();
        while (it.hasNext()) {
            ((InterfaceC1607b) it.next()).accept(new C1548v(z11));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i11, View view, Menu menu) {
        if (i11 != 0) {
            return true;
        }
        super.onPreparePanel(i11, view, menu);
        this.f1121d.m7641e(menu);
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        if (this.f1131n.m1232b(i11, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr)) || Build.VERSION.SDK_INT < 23) {
            return;
        }
        super.onRequestPermissionsResult(i11, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C0413e c0413e;
        Object objM1151t1 = m1151t1();
        C2177u0 c2177u0 = this.f1124g;
        if (c2177u0 == null && (c0413e = (C0413e) getLastNonConfigurationInstance()) != null) {
            c2177u0 = c0413e.f1152b;
        }
        if (c2177u0 == null && objM1151t1 == null) {
            return null;
        }
        C0413e c0413e2 = new C0413e();
        c0413e2.f1151a = objM1151t1;
        c0413e2.f1152b = c2177u0;
        return c0413e2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        Lifecycle lifecycleMo1133U1 = mo1133U1();
        if (lifecycleMo1133U1 instanceof C2182x) {
            ((C2182x) lifecycleMo1133U1).m10437o(Lifecycle.State.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.f1123f.m13085e(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i11) {
        super.onTrimMemory(i11);
        Iterator it = this.f1133p.iterator();
        while (it.hasNext()) {
            ((InterfaceC1607b) it.next()).accept(Integer.valueOf(i11));
        }
    }

    /* renamed from: p1 */
    public void m1145p1() {
        if (this.f1124g == null) {
            C0413e c0413e = (C0413e) getLastNonConfigurationInstance();
            if (c0413e != null) {
                this.f1124g = c0413e.f1152b;
            }
            if (this.f1124g == null) {
                this.f1124g = new C2177u0();
            }
        }
    }

    /* renamed from: q1 */
    public void m1146q1() {
        AbstractC2181w0.m10426a(getWindow().getDecorView(), this);
        ViewTreeViewModelStoreOwner.m10312b(getWindow().getDecorView(), this);
        AbstractC2771f.m13087a(getWindow().getDecorView(), this);
        AbstractC0435c0.m1202a(getWindow().getDecorView(), this);
        AbstractC0433b0.m1201a(getWindow().getDecorView(), this);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (AbstractC2819a.m13261h()) {
                AbstractC2819a.m13256c("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            this.f1128k.m1219c();
            AbstractC2819a.m13259f();
        } catch (Throwable th2) {
            AbstractC2819a.m13259f();
            throw th2;
        }
    }

    @Override // androidx.core.app.InterfaceC1546t
    /* renamed from: s */
    public final void mo1147s(InterfaceC1607b interfaceC1607b) {
        this.f1136s.remove(interfaceC1607b);
    }

    /* renamed from: s1 */
    public void m1148s1() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void setContentView(int i11) {
        m1146q1();
        this.f1127j.mo1160t(getWindow().getDecorView());
        super.setContentView(i11);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i11) {
        super.startActivityForResult(intent, i11);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i11, Intent intent, int i12, int i13, int i14) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i11, intent, i12, i13, i14);
    }

    @Override // p482p2.InterfaceC20013e
    /* renamed from: t */
    public final void mo1149t(InterfaceC1607b interfaceC1607b) {
        this.f1133p.remove(interfaceC1607b);
    }

    @Override // p482p2.InterfaceC20012d
    /* renamed from: t0 */
    public final void mo1150t0(InterfaceC1607b interfaceC1607b) {
        this.f1132o.remove(interfaceC1607b);
    }

    /* renamed from: t1 */
    public Object m1151t1() {
        return null;
    }

    /* renamed from: u1 */
    public final AbstractC0467d m1152u1(AbstractC17618a abstractC17618a, ActivityResultRegistry activityResultRegistry, InterfaceC0464a interfaceC0464a) {
        return activityResultRegistry.m1238i("activity_rq#" + this.f1130m.getAndIncrement(), this, abstractC17618a, interfaceC0464a);
    }

    @Override // androidx.core.app.InterfaceC1546t
    /* renamed from: v */
    public final void mo1153v(InterfaceC1607b interfaceC1607b) {
        this.f1136s.add(interfaceC1607b);
    }

    @Override // androidx.view.result.InterfaceC0468e
    /* renamed from: x */
    public final ActivityResultRegistry mo1154x() {
        return this.f1131n;
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i11, Bundle bundle) {
        super.startActivityForResult(intent, i11, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i11, Intent intent, int i12, int i13, int i14, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i11, intent, i12, i13, i14, bundle);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z11, Configuration configuration) {
        this.f1137t = true;
        try {
            super.onMultiWindowModeChanged(z11, configuration);
            this.f1137t = false;
            Iterator it = this.f1135r.iterator();
            while (it.hasNext()) {
                ((InterfaceC1607b) it.next()).accept(new C1535i(z11, configuration));
            }
        } catch (Throwable th2) {
            this.f1137t = false;
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z11, Configuration configuration) {
        this.f1138u = true;
        try {
            super.onPictureInPictureModeChanged(z11, configuration);
            this.f1138u = false;
            Iterator it = this.f1136s.iterator();
            while (it.hasNext()) {
                ((InterfaceC1607b) it.next()).accept(new C1548v(z11, configuration));
            }
        } catch (Throwable th2) {
            this.f1138u = false;
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        m1146q1();
        this.f1127j.mo1160t(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m1146q1();
        this.f1127j.mo1160t(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }

    public ComponentActivity(int i11) {
        this();
        this.f1129l = i11;
    }
}
