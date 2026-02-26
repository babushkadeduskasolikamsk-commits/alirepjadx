package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.core.app.AbstractC1528b;
import androidx.core.app.InterfaceC1544r;
import androidx.core.app.InterfaceC1546t;
import androidx.core.util.InterfaceC1607b;
import androidx.core.view.InterfaceC1684j;
import androidx.core.view.InterfaceC1692n;
import androidx.view.C2177u0;
import androidx.view.C2182x;
import androidx.view.C2768c;
import androidx.view.ComponentActivity;
import androidx.view.InterfaceC0475w;
import androidx.view.InterfaceC2179v0;
import androidx.view.InterfaceC2770e;
import androidx.view.Lifecycle;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.contextaware.InterfaceC0439d;
import androidx.view.result.ActivityResultRegistry;
import androidx.view.result.InterfaceC0468e;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p482p2.InterfaceC20012d;
import p482p2.InterfaceC20013e;
import p506q3.AbstractC20352a;

/* loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements AbstractC1528b.h, AbstractC1528b.i {

    /* renamed from: v */
    public final C2082s f7318v;

    /* renamed from: w */
    public final C2182x f7319w;

    /* renamed from: x */
    public boolean f7320x;

    /* renamed from: y */
    public boolean f7321y;

    /* renamed from: z */
    public boolean f7322z;

    /* renamed from: androidx.fragment.app.FragmentActivity$a */
    public class C2013a extends AbstractC2090v implements InterfaceC20012d, InterfaceC20013e, InterfaceC1544r, InterfaceC1546t, InterfaceC2179v0, InterfaceC0475w, InterfaceC0468e, InterfaceC2770e, InterfaceC2067k0, InterfaceC1684j {
        public C2013a() {
            super(FragmentActivity.this);
        }

        @Override // p482p2.InterfaceC20013e
        /* renamed from: K */
        public void mo1128K(InterfaceC1607b interfaceC1607b) {
            FragmentActivity.this.mo1128K(interfaceC1607b);
        }

        @Override // androidx.core.view.InterfaceC1684j
        /* renamed from: K0 */
        public void mo1129K0(InterfaceC1692n interfaceC1692n) {
            FragmentActivity.this.mo1129K0(interfaceC1692n);
        }

        @Override // androidx.view.InterfaceC0475w
        /* renamed from: N0 */
        public OnBackPressedDispatcher mo1132N0() {
            return FragmentActivity.this.mo1132N0();
        }

        @Override // androidx.view.InterfaceC2178v
        /* renamed from: U1 */
        public Lifecycle mo1133U1() {
            return FragmentActivity.this.f7319w;
        }

        @Override // androidx.view.InterfaceC2179v0
        /* renamed from: W */
        public C2177u0 mo1134W() {
            return FragmentActivity.this.mo1134W();
        }

        @Override // androidx.fragment.app.InterfaceC2067k0
        /* renamed from: a */
        public void mo9662a(FragmentManager fragmentManager, Fragment fragment) {
            FragmentActivity.this.m9659M1(fragment);
        }

        @Override // androidx.core.app.InterfaceC1544r
        /* renamed from: b0 */
        public void mo1135b0(InterfaceC1607b interfaceC1607b) {
            FragmentActivity.this.mo1135b0(interfaceC1607b);
        }

        @Override // androidx.fragment.app.AbstractC2080r
        /* renamed from: c */
        public View mo9647c(int i11) {
            return FragmentActivity.this.findViewById(i11);
        }

        @Override // androidx.fragment.app.AbstractC2080r
        /* renamed from: d */
        public boolean mo9648d() {
            Window window = FragmentActivity.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.view.InterfaceC2770e
        /* renamed from: e0 */
        public C2768c mo1138e0() {
            return FragmentActivity.this.mo1138e0();
        }

        @Override // androidx.core.view.InterfaceC1684j
        /* renamed from: g0 */
        public void mo1139g0(InterfaceC1692n interfaceC1692n) {
            FragmentActivity.this.mo1139g0(interfaceC1692n);
        }

        @Override // androidx.fragment.app.AbstractC2090v
        /* renamed from: i */
        public void mo9663i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            FragmentActivity.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.fragment.app.AbstractC2090v
        /* renamed from: k */
        public LayoutInflater mo9665k() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }

        @Override // p482p2.InterfaceC20012d
        /* renamed from: l */
        public void mo1140l(InterfaceC1607b interfaceC1607b) {
            FragmentActivity.this.mo1140l(interfaceC1607b);
        }

        @Override // androidx.fragment.app.AbstractC2090v
        /* renamed from: n */
        public boolean mo9666n(String str) {
            return AbstractC1528b.m6731z(FragmentActivity.this, str);
        }

        @Override // androidx.core.app.InterfaceC1544r
        /* renamed from: o0 */
        public void mo1143o0(InterfaceC1607b interfaceC1607b) {
            FragmentActivity.this.mo1143o0(interfaceC1607b);
        }

        @Override // androidx.fragment.app.AbstractC2090v
        /* renamed from: q */
        public void mo9667q() {
            m9668r();
        }

        /* renamed from: r */
        public void m9668r() {
            FragmentActivity.this.m1148s1();
        }

        @Override // androidx.core.app.InterfaceC1546t
        /* renamed from: s */
        public void mo1147s(InterfaceC1607b interfaceC1607b) {
            FragmentActivity.this.mo1147s(interfaceC1607b);
        }

        @Override // p482p2.InterfaceC20013e
        /* renamed from: t */
        public void mo1149t(InterfaceC1607b interfaceC1607b) {
            FragmentActivity.this.mo1149t(interfaceC1607b);
        }

        @Override // p482p2.InterfaceC20012d
        /* renamed from: t0 */
        public void mo1150t0(InterfaceC1607b interfaceC1607b) {
            FragmentActivity.this.mo1150t0(interfaceC1607b);
        }

        @Override // androidx.fragment.app.AbstractC2090v
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public FragmentActivity mo9664j() {
            return FragmentActivity.this;
        }

        @Override // androidx.core.app.InterfaceC1546t
        /* renamed from: v */
        public void mo1153v(InterfaceC1607b interfaceC1607b) {
            FragmentActivity.this.mo1153v(interfaceC1607b);
        }

        @Override // androidx.view.result.InterfaceC0468e
        /* renamed from: x */
        public ActivityResultRegistry mo1154x() {
            return FragmentActivity.this.mo1154x();
        }
    }

    public FragmentActivity() {
        this.f7318v = C2082s.m10068b(new C2013a());
        this.f7319w = new C2182x(this);
        this.f7322z = true;
        m9651G1();
    }

    /* renamed from: G1 */
    private void m9651G1() {
        mo1138e0().m13079h("android:support:lifecycle", new C2768c.c() { // from class: androidx.fragment.app.m
            @Override // androidx.view.C2768c.c
            /* renamed from: a */
            public final Bundle mo1208a() {
                return FragmentActivity.m9655y1(this.f7512a);
            }
        });
        mo1140l(new InterfaceC1607b() { // from class: androidx.fragment.app.n
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                this.f7521a.f7318v.m10080m();
            }
        });
        mo1130M(new InterfaceC1607b() { // from class: androidx.fragment.app.o
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                this.f7526a.f7318v.m10080m();
            }
        });
        m1142m1(new InterfaceC0439d() { // from class: androidx.fragment.app.p
            @Override // androidx.view.contextaware.InterfaceC0439d
            /* renamed from: a */
            public final void mo1207a(Context context) {
                this.f7555a.f7318v.m10069a(null);
            }
        });
    }

    /* renamed from: K1 */
    public static boolean m9652K1(FragmentManager fragmentManager, Lifecycle.State state) {
        boolean zM9652K1 = false;
        for (Fragment fragment : fragmentManager.m9705F0()) {
            if (fragment != null) {
                if (fragment.m9620s2() != null) {
                    zM9652K1 |= m9652K1(fragment.m9591i2(), state);
                }
                C2083s0 c2083s0 = fragment.f7247X;
                if (c2083s0 != null && c2083s0.mo1133U1().mo10258b().isAtLeast(Lifecycle.State.STARTED)) {
                    fragment.f7247X.m10087f(state);
                    zM9652K1 = true;
                }
                if (fragment.f7246W.mo10258b().isAtLeast(Lifecycle.State.STARTED)) {
                    fragment.f7246W.m10437o(state);
                    zM9652K1 = true;
                }
            }
        }
        return zM9652K1;
    }

    /* renamed from: y1 */
    public static /* synthetic */ Bundle m9655y1(FragmentActivity fragmentActivity) {
        fragmentActivity.m9658J1();
        fragmentActivity.f7319w.m10431i(Lifecycle.Event.ON_STOP);
        return new Bundle();
    }

    /* renamed from: D1 */
    public final View m9656D1(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f7318v.m10081n(view, str, context, attributeSet);
    }

    /* renamed from: F1 */
    public AbstractC20352a m9657F1() {
        return AbstractC20352a.m65144b(this);
    }

    /* renamed from: J1 */
    public void m9658J1() {
        while (m9652K1(m9661l1(), Lifecycle.State.CREATED)) {
        }
    }

    /* renamed from: M1 */
    public void m9659M1(Fragment fragment) {
    }

    /* renamed from: Q1 */
    public void mo9660Q1() {
        this.f7319w.m10431i(Lifecycle.Event.ON_RESUME);
        this.f7318v.m10075h();
    }

    @Override // androidx.core.app.AbstractC1528b.i
    /* renamed from: d0 */
    public final void mo6741d0(int i11) {
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (m6577Z0(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.f7320x);
            printWriter.print(" mResumed=");
            printWriter.print(this.f7321y);
            printWriter.print(" mStopped=");
            printWriter.print(this.f7322z);
            if (getApplication() != null) {
                AbstractC20352a.m65144b(this).mo65145a(str2, fileDescriptor, printWriter, strArr);
            }
            this.f7318v.m10079l().m9760c0(str, fileDescriptor, printWriter, strArr);
        }
    }

    /* renamed from: l1 */
    public FragmentManager m9661l1() {
        return this.f7318v.m10079l();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        this.f7318v.m10080m();
        super.onActivityResult(i11, i12, intent);
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f7319w.m10431i(Lifecycle.Event.ON_CREATE);
        this.f7318v.m10072e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewM9656D1 = m9656D1(view, str, context, attributeSet);
        return viewM9656D1 == null ? super.onCreateView(view, str, context, attributeSet) : viewM9656D1;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f7318v.m10073f();
        this.f7319w.m10431i(Lifecycle.Event.ON_DESTROY);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i11, MenuItem menuItem) {
        if (super.onMenuItemSelected(i11, menuItem)) {
            return true;
        }
        if (i11 == 6) {
            return this.f7318v.m10071d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f7321y = false;
        this.f7318v.m10074g();
        this.f7319w.m10431i(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        mo9660Q1();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        this.f7318v.m10080m();
        super.onRequestPermissionsResult(i11, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.f7318v.m10080m();
        super.onResume();
        this.f7321y = true;
        this.f7318v.m10078k();
    }

    @Override // android.app.Activity
    public void onStart() {
        this.f7318v.m10080m();
        super.onStart();
        this.f7322z = false;
        if (!this.f7320x) {
            this.f7320x = true;
            this.f7318v.m10070c();
        }
        this.f7318v.m10078k();
        this.f7319w.m10431i(Lifecycle.Event.ON_START);
        this.f7318v.m10076i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f7318v.m10080m();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.f7322z = true;
        m9658J1();
        this.f7318v.m10077j();
        this.f7319w.m10431i(Lifecycle.Event.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewM9656D1 = m9656D1(null, str, context, attributeSet);
        return viewM9656D1 == null ? super.onCreateView(str, context, attributeSet) : viewM9656D1;
    }

    public FragmentActivity(int i11) {
        super(i11);
        this.f7318v = C2082s.m10068b(new C2013a());
        this.f7319w = new C2182x(this);
        this.f7322z = true;
        m9651G1();
    }
}
