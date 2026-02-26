package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.C1535i;
import androidx.core.app.C1548v;
import androidx.core.app.InterfaceC1544r;
import androidx.core.app.InterfaceC1546t;
import androidx.core.util.InterfaceC1607b;
import androidx.core.view.InterfaceC1684j;
import androidx.core.view.InterfaceC1692n;
import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.view.AbstractC0472t;
import androidx.view.BackEventCompat;
import androidx.view.C2177u0;
import androidx.view.C2768c;
import androidx.view.InterfaceC0475w;
import androidx.view.InterfaceC2172s;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2179v0;
import androidx.view.InterfaceC2770e;
import androidx.view.Lifecycle;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.ActivityResult;
import androidx.view.result.ActivityResultRegistry;
import androidx.view.result.IntentSenderRequest;
import androidx.view.result.InterfaceC0464a;
import androidx.view.result.InterfaceC0468e;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p315j$.util.DesugarCollections;
import p315j$.util.Objects;
import p350k0.AbstractC17618a;
import p350k0.C17623f;
import p350k0.C17625h;
import p353k3.AbstractC17653b;
import p482p2.InterfaceC20012d;
import p482p2.InterfaceC20013e;

/* loaded from: classes.dex */
public abstract class FragmentManager {

    /* renamed from: U */
    public static boolean f7329U = false;

    /* renamed from: V */
    public static boolean f7330V = true;

    /* renamed from: A */
    public Fragment f7331A;

    /* renamed from: F */
    public AbstractC0467d f7336F;

    /* renamed from: G */
    public AbstractC0467d f7337G;

    /* renamed from: H */
    public AbstractC0467d f7338H;

    /* renamed from: J */
    public boolean f7340J;

    /* renamed from: K */
    public boolean f7341K;

    /* renamed from: L */
    public boolean f7342L;

    /* renamed from: M */
    public boolean f7343M;

    /* renamed from: N */
    public boolean f7344N;

    /* renamed from: O */
    public ArrayList f7345O;

    /* renamed from: P */
    public ArrayList f7346P;

    /* renamed from: Q */
    public ArrayList f7347Q;

    /* renamed from: R */
    public C2065j0 f7348R;

    /* renamed from: S */
    public FragmentStrictMode.C2085b f7349S;

    /* renamed from: b */
    public boolean f7352b;

    /* renamed from: e */
    public ArrayList f7355e;

    /* renamed from: g */
    public OnBackPressedDispatcher f7357g;

    /* renamed from: x */
    public AbstractC2090v f7374x;

    /* renamed from: y */
    public AbstractC2080r f7375y;

    /* renamed from: z */
    public Fragment f7376z;

    /* renamed from: a */
    public final ArrayList f7351a = new ArrayList();

    /* renamed from: c */
    public final C2073n0 f7353c = new C2073n0();

    /* renamed from: d */
    public ArrayList f7354d = new ArrayList();

    /* renamed from: f */
    public final LayoutInflaterFactory2C2095y f7356f = new LayoutInflaterFactory2C2095y(this);

    /* renamed from: h */
    public C2046a f7358h = null;

    /* renamed from: i */
    public boolean f7359i = false;

    /* renamed from: j */
    public final AbstractC0472t f7360j = new C2018b(false);

    /* renamed from: k */
    public final AtomicInteger f7361k = new AtomicInteger();

    /* renamed from: l */
    public final Map f7362l = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: m */
    public final Map f7363m = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: n */
    public final Map f7364n = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: o */
    public ArrayList f7365o = new ArrayList();

    /* renamed from: p */
    public final C2096z f7366p = new C2096z(this);

    /* renamed from: q */
    public final CopyOnWriteArrayList f7367q = new CopyOnWriteArrayList();

    /* renamed from: r */
    public final InterfaceC1607b f7368r = new InterfaceC1607b() { // from class: androidx.fragment.app.a0
        @Override // androidx.core.util.InterfaceC1607b
        public final void accept(Object obj) {
            FragmentManager.m9681f(this.f7456a, (Configuration) obj);
        }
    };

    /* renamed from: s */
    public final InterfaceC1607b f7369s = new InterfaceC1607b() { // from class: androidx.fragment.app.b0
        @Override // androidx.core.util.InterfaceC1607b
        public final void accept(Object obj) {
            FragmentManager.m9675a(this.f7459a, (Integer) obj);
        }
    };

    /* renamed from: t */
    public final InterfaceC1607b f7370t = new InterfaceC1607b() { // from class: androidx.fragment.app.c0
        @Override // androidx.core.util.InterfaceC1607b
        public final void accept(Object obj) {
            FragmentManager.m9680e(this.f7463a, (C1535i) obj);
        }
    };

    /* renamed from: u */
    public final InterfaceC1607b f7371u = new InterfaceC1607b() { // from class: androidx.fragment.app.d0
        @Override // androidx.core.util.InterfaceC1607b
        public final void accept(Object obj) {
            FragmentManager.m9678d(this.f7465a, (C1548v) obj);
        }
    };

    /* renamed from: v */
    public final InterfaceC1692n f7372v = new C2019c();

    /* renamed from: w */
    public int f7373w = -1;

    /* renamed from: B */
    public AbstractC2088u f7332B = null;

    /* renamed from: C */
    public AbstractC2088u f7333C = new C2020d();

    /* renamed from: D */
    public InterfaceC2093w0 f7334D = null;

    /* renamed from: E */
    public InterfaceC2093w0 f7335E = new C2021e();

    /* renamed from: I */
    public ArrayDeque f7339I = new ArrayDeque();

    /* renamed from: T */
    public Runnable f7350T = new RunnableC2022f();

    /* renamed from: androidx.fragment.app.FragmentManager$a */
    public class C2017a implements InterfaceC0464a {
        public C2017a() {
        }

        @Override // androidx.view.result.InterfaceC0464a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo1255a(Map map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                iArr[i11] = ((Boolean) arrayList.get(i11)).booleanValue() ? 0 : -1;
            }
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.f7339I.pollFirst();
            if (launchedFragmentInfo == null) {
                toString();
                return;
            }
            String str = launchedFragmentInfo.f7381a;
            int i12 = launchedFragmentInfo.f7382b;
            Fragment fragmentM9999i = FragmentManager.this.f7353c.m9999i(str);
            if (fragmentM9999i == null) {
                return;
            }
            fragmentM9999i.onRequestPermissionsResult(i12, strArr, iArr);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$b */
    public class C2018b extends AbstractC0472t {
        public C2018b(boolean z11) {
            super(z11);
        }

        @Override // androidx.view.AbstractC0472t
        /* renamed from: c */
        public void mo1264c() {
            if (FragmentManager.m9674T0(3)) {
                boolean z11 = FragmentManager.f7329U;
                Objects.toString(FragmentManager.this);
            }
            if (FragmentManager.f7330V) {
                FragmentManager.this.m9797s();
                FragmentManager.this.f7358h = null;
            }
        }

        @Override // androidx.view.AbstractC0472t
        /* renamed from: d */
        public void mo1265d() {
            if (FragmentManager.m9674T0(3)) {
                boolean z11 = FragmentManager.f7329U;
                Objects.toString(FragmentManager.this);
            }
            FragmentManager.this.m9734P0();
        }

        @Override // androidx.view.AbstractC0472t
        /* renamed from: e */
        public void mo1266e(BackEventCompat backEventCompat) {
            if (FragmentManager.m9674T0(2)) {
                boolean z11 = FragmentManager.f7329U;
                Objects.toString(FragmentManager.this);
            }
            FragmentManager fragmentManager = FragmentManager.this;
            if (fragmentManager.f7358h != null) {
                Iterator it = fragmentManager.m9690A(new ArrayList(Collections.singletonList(FragmentManager.this.f7358h)), 0, 1).iterator();
                while (it.hasNext()) {
                    ((SpecialEffectsController) it.next()).m9887y(backEventCompat);
                }
                Iterator it2 = FragmentManager.this.f7365o.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC2030n) it2.next()).mo9845a(backEventCompat);
                }
            }
        }

        @Override // androidx.view.AbstractC0472t
        /* renamed from: f */
        public void mo1267f(BackEventCompat backEventCompat) {
            if (FragmentManager.m9674T0(3)) {
                boolean z11 = FragmentManager.f7329U;
                Objects.toString(FragmentManager.this);
            }
            if (FragmentManager.f7330V) {
                FragmentManager.this.m9763e0();
                FragmentManager.this.m9796r1();
            }
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$c */
    public class C2019c implements InterfaceC1692n {
        public C2019c() {
        }

        @Override // androidx.core.view.InterfaceC1692n
        /* renamed from: a */
        public void mo7664a(Menu menu) {
            FragmentManager.this.m9736Q(menu);
        }

        @Override // androidx.core.view.InterfaceC1692n
        /* renamed from: b */
        public void mo7665b(Menu menu) {
            FragmentManager.this.m9744U(menu);
        }

        @Override // androidx.core.view.InterfaceC1692n
        /* renamed from: c */
        public boolean mo7666c(MenuItem menuItem) {
            return FragmentManager.this.m9733P(menuItem);
        }

        @Override // androidx.core.view.InterfaceC1692n
        /* renamed from: d */
        public void mo7667d(Menu menu, MenuInflater menuInflater) {
            FragmentManager.this.m9713I(menu, menuInflater);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$d */
    public class C2020d extends AbstractC2088u {
        public C2020d() {
        }

        @Override // androidx.fragment.app.AbstractC2088u
        /* renamed from: a */
        public Fragment mo9822a(ClassLoader classLoader, String str) {
            return FragmentManager.this.m9708G0().m10056b(FragmentManager.this.m9708G0().m10110f(), str, null);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$e */
    public class C2021e implements InterfaceC2093w0 {
        public C2021e() {
        }

        @Override // androidx.fragment.app.InterfaceC2093w0
        /* renamed from: a */
        public SpecialEffectsController mo9823a(ViewGroup viewGroup) {
            return new DefaultSpecialEffectsController(viewGroup);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$f */
    public class RunnableC2022f implements Runnable {
        public RunnableC2022f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.m9769h0(true);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$g */
    public class C2023g implements InterfaceC2067k0 {

        /* renamed from: a */
        public final /* synthetic */ Fragment f7389a;

        public C2023g(Fragment fragment) {
            this.f7389a = fragment;
        }

        @Override // androidx.fragment.app.InterfaceC2067k0
        /* renamed from: a */
        public void mo9662a(FragmentManager fragmentManager, Fragment fragment) {
            this.f7389a.m9604m3(fragment);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$h */
    public class C2024h implements InterfaceC0464a {
        public C2024h() {
        }

        @Override // androidx.view.result.InterfaceC0464a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo1255a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.f7339I.pollLast();
            if (launchedFragmentInfo == null) {
                toString();
                return;
            }
            String str = launchedFragmentInfo.f7381a;
            int i11 = launchedFragmentInfo.f7382b;
            Fragment fragmentM9999i = FragmentManager.this.f7353c.m9999i(str);
            if (fragmentM9999i == null) {
                return;
            }
            fragmentM9999i.mo9595j3(i11, activityResult.m1225b(), activityResult.m1224a());
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$i */
    public class C2025i implements InterfaceC0464a {
        public C2025i() {
        }

        @Override // androidx.view.result.InterfaceC0464a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo1255a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.f7339I.pollFirst();
            if (launchedFragmentInfo == null) {
                toString();
                return;
            }
            String str = launchedFragmentInfo.f7381a;
            int i11 = launchedFragmentInfo.f7382b;
            Fragment fragmentM9999i = FragmentManager.this.f7353c.m9999i(str);
            if (fragmentM9999i == null) {
                return;
            }
            fragmentM9999i.mo9595j3(i11, activityResult.m1225b(), activityResult.m1224a());
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$j */
    public interface InterfaceC2026j {
        String getName();
    }

    /* renamed from: androidx.fragment.app.FragmentManager$k */
    public static class C2027k extends AbstractC17618a {
        @Override // p350k0.AbstractC17618a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent mo1228a(Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intentM1246a = intentSenderRequest.getFillInIntent();
            if (intentM1246a != null && (bundleExtra = intentM1246a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intentM1246a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intentM1246a.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    intentSenderRequest = new IntentSenderRequest.Builder(intentSenderRequest.getIntentSender()).m1251b(null).m1252c(intentSenderRequest.getFlagsValues(), intentSenderRequest.getFlagsMask()).m1250a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
            if (FragmentManager.m9674T0(2)) {
                intent.toString();
            }
            return intent;
        }

        @Override // p350k0.AbstractC17618a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public ActivityResult mo1229c(int i11, Intent intent) {
            return new ActivityResult(i11, intent);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$l */
    public static abstract class AbstractC2028l {
        /* renamed from: a */
        public void m9828a(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        /* renamed from: b */
        public void mo9829b(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        /* renamed from: c */
        public void m9830c(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        /* renamed from: d */
        public void mo9831d(FragmentManager fragmentManager, Fragment fragment) {
        }

        /* renamed from: e */
        public void mo9832e(FragmentManager fragmentManager, Fragment fragment) {
        }

        /* renamed from: f */
        public void mo9833f(FragmentManager fragmentManager, Fragment fragment) {
        }

        /* renamed from: g */
        public void m9834g(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        /* renamed from: h */
        public void m9835h(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        /* renamed from: i */
        public void mo9836i(FragmentManager fragmentManager, Fragment fragment) {
        }

        /* renamed from: j */
        public void m9837j(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        /* renamed from: k */
        public void m9838k(FragmentManager fragmentManager, Fragment fragment) {
        }

        /* renamed from: l */
        public void m9839l(FragmentManager fragmentManager, Fragment fragment) {
        }

        /* renamed from: m */
        public void mo9840m(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
        }

        /* renamed from: n */
        public void mo9841n(FragmentManager fragmentManager, Fragment fragment) {
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$m */
    public static class C2029m implements InterfaceC2069l0 {

        /* renamed from: a */
        public final Lifecycle f7393a;

        /* renamed from: b */
        public final InterfaceC2069l0 f7394b;

        /* renamed from: c */
        public final InterfaceC2172s f7395c;

        public C2029m(Lifecycle lifecycle, InterfaceC2069l0 interfaceC2069l0, InterfaceC2172s interfaceC2172s) {
            this.f7393a = lifecycle;
            this.f7394b = interfaceC2069l0;
            this.f7395c = interfaceC2172s;
        }

        @Override // androidx.fragment.app.InterfaceC2069l0
        /* renamed from: a */
        public void mo9842a(String str, Bundle bundle) {
            this.f7394b.mo9842a(str, bundle);
        }

        /* renamed from: b */
        public boolean m9843b(Lifecycle.State state) {
            return this.f7393a.mo10258b().isAtLeast(state);
        }

        /* renamed from: c */
        public void m9844c() {
            this.f7393a.mo10260d(this.f7395c);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$n */
    public interface InterfaceC2030n {
        /* renamed from: a */
        void mo9845a(BackEventCompat backEventCompat);

        /* renamed from: b */
        void mo9846b(Fragment fragment, boolean z11);

        /* renamed from: c */
        void mo9847c(Fragment fragment, boolean z11);

        /* renamed from: d */
        void mo9848d();

        void onBackStackChanged();
    }

    /* renamed from: androidx.fragment.app.FragmentManager$o */
    public interface InterfaceC2031o {
        /* renamed from: a */
        boolean mo9849a(ArrayList arrayList, ArrayList arrayList2);
    }

    /* renamed from: androidx.fragment.app.FragmentManager$p */
    /* loaded from: classes3.dex */
    public class C2032p implements InterfaceC2031o {

        /* renamed from: a */
        public final String f7396a;

        /* renamed from: b */
        public final int f7397b;

        /* renamed from: c */
        public final int f7398c;

        public C2032p(String str, int i11, int i12) {
            this.f7396a = str;
            this.f7397b = i11;
            this.f7398c = i12;
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC2031o
        /* renamed from: a */
        public boolean mo9849a(ArrayList arrayList, ArrayList arrayList2) {
            Fragment fragment = FragmentManager.this.f7331A;
            if (fragment == null || this.f7397b >= 0 || this.f7396a != null || !fragment.m9591i2().m9779l1()) {
                return FragmentManager.this.m9790p1(arrayList, arrayList2, this.f7396a, this.f7397b, this.f7398c);
            }
            return false;
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$q */
    /* loaded from: classes3.dex */
    public class C2033q implements InterfaceC2031o {
        public C2033q() {
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC2031o
        /* renamed from: a */
        public boolean mo9849a(ArrayList arrayList, ArrayList arrayList2) {
            boolean zM9793q1 = FragmentManager.this.m9793q1(arrayList, arrayList2);
            FragmentManager fragmentManager = FragmentManager.this;
            fragmentManager.f7359i = true;
            if (!fragmentManager.f7365o.isEmpty() && arrayList.size() > 0) {
                boolean zBooleanValue = ((Boolean) arrayList2.get(arrayList.size() - 1)).booleanValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    linkedHashSet.addAll(FragmentManager.this.m9805v0((C2046a) it.next()));
                }
                Iterator it2 = FragmentManager.this.f7365o.iterator();
                while (it2.hasNext()) {
                    InterfaceC2030n interfaceC2030n = (InterfaceC2030n) it2.next();
                    Iterator it3 = linkedHashSet.iterator();
                    while (it3.hasNext()) {
                        interfaceC2030n.mo9847c((Fragment) it3.next(), zBooleanValue);
                    }
                }
            }
            return zM9793q1;
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$r */
    /* loaded from: classes3.dex */
    public class C2034r implements InterfaceC2031o {

        /* renamed from: a */
        public final String f7401a;

        public C2034r(String str) {
            this.f7401a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC2031o
        /* renamed from: a */
        public boolean mo9849a(ArrayList arrayList, ArrayList arrayList2) {
            return FragmentManager.this.m9818z1(arrayList, arrayList2, this.f7401a);
        }
    }

    /* renamed from: androidx.fragment.app.FragmentManager$s */
    /* loaded from: classes3.dex */
    public class C2035s implements InterfaceC2031o {

        /* renamed from: a */
        public final String f7403a;

        public C2035s(String str) {
            this.f7403a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC2031o
        /* renamed from: a */
        public boolean mo9849a(ArrayList arrayList, ArrayList arrayList2) {
            return FragmentManager.this.m9703E1(arrayList, arrayList2, this.f7403a);
        }
    }

    /* renamed from: B1 */
    public static int m9672B1(int i11) {
        if (i11 == 4097) {
            return 8194;
        }
        if (i11 == 8194) {
            return 4097;
        }
        if (i11 == 8197) {
            return 4100;
        }
        if (i11 != 4099) {
            return i11 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    /* renamed from: N0 */
    public static Fragment m9673N0(View view) {
        Object tag = view.getTag(AbstractC17653b.f52414a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    /* renamed from: T0 */
    public static boolean m9674T0(int i11) {
        return f7329U || Log.isLoggable("FragmentManager", i11);
    }

    /* renamed from: a */
    public static /* synthetic */ void m9675a(FragmentManager fragmentManager, Integer num) {
        if (fragmentManager.m9747V0() && num.intValue() == 80) {
            fragmentManager.m9722L(false);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m9677c(FragmentManager fragmentManager) {
        Iterator it = fragmentManager.f7365o.iterator();
        while (it.hasNext()) {
            ((InterfaceC2030n) it.next()).mo9848d();
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m9678d(FragmentManager fragmentManager, C1548v c1548v) {
        if (fragmentManager.m9747V0()) {
            fragmentManager.m9743T(c1548v.m6879a(), false);
        }
    }

    /* renamed from: d0 */
    public static void m9679d0(boolean z11) {
        f7329U = z11;
    }

    /* renamed from: e */
    public static /* synthetic */ void m9680e(FragmentManager fragmentManager, C1535i c1535i) {
        if (fragmentManager.m9747V0()) {
            fragmentManager.m9725M(c1535i.m6768a(), false);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m9681f(FragmentManager fragmentManager, Configuration configuration) {
        if (fragmentManager.m9747V0()) {
            fragmentManager.m9704F(configuration, false);
        }
    }

    /* renamed from: j0 */
    public static void m9686j0(ArrayList arrayList, ArrayList arrayList2, int i11, int i12) {
        while (i11 < i12) {
            C2046a c2046a = (C2046a) arrayList.get(i11);
            if (((Boolean) arrayList2.get(i11)).booleanValue()) {
                c2046a.m9928w(-1);
                c2046a.m9915C();
            } else {
                c2046a.m9928w(1);
                c2046a.m9914B();
            }
            i11++;
        }
    }

    /* renamed from: o0 */
    public static Fragment m9687o0(View view) {
        Fragment fragmentM9689t0 = m9689t0(view);
        if (fragmentM9689t0 != null) {
            return fragmentM9689t0;
        }
        throw new IllegalStateException("View " + view + " does not have a Fragment set");
    }

    /* renamed from: s0 */
    public static FragmentManager m9688s0(View view) {
        FragmentActivity fragmentActivity;
        Fragment fragmentM9689t0 = m9689t0(view);
        if (fragmentM9689t0 != null) {
            if (fragmentM9689t0.m9562Y2()) {
                return fragmentM9689t0.m9591i2();
            }
            throw new IllegalStateException("The Fragment " + fragmentM9689t0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                fragmentActivity = null;
                break;
            }
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (fragmentActivity != null) {
            return fragmentActivity.m9661l1();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    /* renamed from: t0 */
    public static Fragment m9689t0(View view) {
        while (view != null) {
            Fragment fragmentM9673N0 = m9673N0(view);
            if (fragmentM9673N0 != null) {
                return fragmentM9673N0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    /* renamed from: A */
    public Set m9690A(ArrayList arrayList, int i11, int i12) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i11 < i12) {
            Iterator it = ((C2046a) arrayList.get(i11)).f7529c.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((AbstractC2075o0.a) it.next()).f7547b;
                if (fragment != null && (viewGroup = fragment.f7234I) != null) {
                    hashSet.add(SpecialEffectsController.m9866u(viewGroup, this));
                }
            }
            i11++;
        }
        return hashSet;
    }

    /* renamed from: A0 */
    public final C2065j0 m9691A0(Fragment fragment) {
        return this.f7348R.m9945W(fragment);
    }

    /* renamed from: A1 */
    public void m9692A1(Parcelable parcelable) {
        C2071m0 c2071m0;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f7374x.m10110f().getClassLoader());
                this.f7363m.put(str.substring(7), bundle2);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f7374x.m10110f().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.f7353c.m10014x(map);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        this.f7353c.m10012v();
        Iterator it = fragmentManagerState.f7405a.iterator();
        while (it.hasNext()) {
            Bundle bundleM9990B = this.f7353c.m9990B((String) it.next(), null);
            if (bundleM9990B != null) {
                Fragment fragmentM9944V = this.f7348R.m9944V(((FragmentState) bundleM9990B.getParcelable("state")).f7414b);
                if (fragmentM9944V != null) {
                    if (m9674T0(2)) {
                        fragmentM9944V.toString();
                    }
                    c2071m0 = new C2071m0(this.f7366p, this.f7353c, fragmentM9944V, bundleM9990B);
                } else {
                    c2071m0 = new C2071m0(this.f7366p, this.f7353c, this.f7374x.m10110f().getClassLoader(), m9699D0(), bundleM9990B);
                }
                Fragment fragmentM9978k = c2071m0.m9978k();
                fragmentM9978k.f7251b = bundleM9990B;
                fragmentM9978k.f7275u = this;
                if (m9674T0(2)) {
                    fragmentM9978k.toString();
                }
                c2071m0.m9982o(this.f7374x.m10110f().getClassLoader());
                this.f7353c.m10008r(c2071m0);
                c2071m0.m9986s(this.f7373w);
            }
        }
        for (Fragment fragment : this.f7348R.m9946Y()) {
            if (!this.f7353c.m9993c(fragment.f7256f)) {
                if (m9674T0(2)) {
                    fragment.toString();
                    Objects.toString(fragmentManagerState.f7405a);
                }
                this.f7348R.m9949b0(fragment);
                fragment.f7275u = this;
                C2071m0 c2071m02 = new C2071m0(this.f7366p, this.f7353c, fragment);
                c2071m02.m9986s(1);
                c2071m02.m9980m();
                fragment.f7264m = true;
                c2071m02.m9980m();
            }
        }
        this.f7353c.m10013w(fragmentManagerState.f7406b);
        if (fragmentManagerState.f7407c != null) {
            this.f7354d = new ArrayList(fragmentManagerState.f7407c.length);
            int i11 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.f7407c;
                if (i11 >= backStackRecordStateArr.length) {
                    break;
                }
                C2046a c2046aM9441b = backStackRecordStateArr[i11].m9441b(this);
                if (m9674T0(2)) {
                    int i12 = c2046aM9441b.f7454v;
                    c2046aM9441b.toString();
                    PrintWriter printWriter = new PrintWriter(new C2087t0("FragmentManager"));
                    c2046aM9441b.m9913A("  ", printWriter, false);
                    printWriter.close();
                }
                this.f7354d.add(c2046aM9441b);
                i11++;
            }
        } else {
            this.f7354d = new ArrayList();
        }
        this.f7361k.set(fragmentManagerState.f7408d);
        String str3 = fragmentManagerState.f7409e;
        if (str3 != null) {
            Fragment fragmentM9781m0 = m9781m0(str3);
            this.f7331A = fragmentM9781m0;
            m9739R(fragmentM9781m0);
        }
        ArrayList arrayList = fragmentManagerState.f7410f;
        if (arrayList != null) {
            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                this.f7362l.put((String) arrayList.get(i13), (BackStackState) fragmentManagerState.f7411g.get(i13));
            }
        }
        this.f7339I = new ArrayDeque(fragmentManagerState.f7412h);
    }

    /* renamed from: B */
    public C2071m0 m9693B(Fragment fragment) {
        C2071m0 c2071m0M10004n = this.f7353c.m10004n(fragment.f7256f);
        if (c2071m0M10004n != null) {
            return c2071m0M10004n;
        }
        C2071m0 c2071m0 = new C2071m0(this.f7366p, this.f7353c, fragment);
        c2071m0.m9982o(this.f7374x.m10110f().getClassLoader());
        c2071m0.m9986s(this.f7373w);
        return c2071m0;
    }

    /* renamed from: B0 */
    public AbstractC2080r m9694B0() {
        return this.f7375y;
    }

    /* renamed from: C */
    public void m9695C(Fragment fragment) {
        if (m9674T0(2)) {
            Objects.toString(fragment);
        }
        if (fragment.f7228C) {
            return;
        }
        fragment.f7228C = true;
        if (fragment.f7263l) {
            if (m9674T0(2)) {
                fragment.toString();
            }
            this.f7353c.m10011u(fragment);
            if (m9745U0(fragment)) {
                this.f7340J = true;
            }
            m9724L1(fragment);
        }
    }

    /* renamed from: C0 */
    public final ViewGroup m9696C0(Fragment fragment) {
        ViewGroup viewGroup = fragment.f7234I;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.f7280z > 0 && this.f7375y.mo9648d()) {
            View viewMo9647c = this.f7375y.mo9647c(fragment.f7280z);
            if (viewMo9647c instanceof ViewGroup) {
                return (ViewGroup) viewMo9647c;
            }
        }
        return null;
    }

    /* renamed from: C1 */
    public Bundle m9697C1() {
        BackStackRecordState[] backStackRecordStateArr;
        Bundle bundle = new Bundle();
        m9802u0();
        m9763e0();
        m9769h0(true);
        this.f7341K = true;
        this.f7348R.m9950c0(true);
        ArrayList arrayListM10015y = this.f7353c.m10015y();
        HashMap mapM10003m = this.f7353c.m10003m();
        if (mapM10003m.isEmpty()) {
            m9674T0(2);
            return bundle;
        }
        ArrayList arrayListM10016z = this.f7353c.m10016z();
        int size = this.f7354d.size();
        if (size > 0) {
            backStackRecordStateArr = new BackStackRecordState[size];
            for (int i11 = 0; i11 < size; i11++) {
                backStackRecordStateArr[i11] = new BackStackRecordState((C2046a) this.f7354d.get(i11));
                if (m9674T0(2)) {
                    Objects.toString(this.f7354d.get(i11));
                }
            }
        } else {
            backStackRecordStateArr = null;
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.f7405a = arrayListM10015y;
        fragmentManagerState.f7406b = arrayListM10016z;
        fragmentManagerState.f7407c = backStackRecordStateArr;
        fragmentManagerState.f7408d = this.f7361k.get();
        Fragment fragment = this.f7331A;
        if (fragment != null) {
            fragmentManagerState.f7409e = fragment.f7256f;
        }
        fragmentManagerState.f7410f.addAll(this.f7362l.keySet());
        fragmentManagerState.f7411g.addAll(this.f7362l.values());
        fragmentManagerState.f7412h = new ArrayList(this.f7339I);
        bundle.putParcelable("state", fragmentManagerState);
        for (String str : this.f7363m.keySet()) {
            bundle.putBundle("result_" + str, (Bundle) this.f7363m.get(str));
        }
        for (String str2 : mapM10003m.keySet()) {
            bundle.putBundle("fragment_" + str2, (Bundle) mapM10003m.get(str2));
        }
        return bundle;
    }

    /* renamed from: D */
    public void m9698D() {
        this.f7341K = false;
        this.f7342L = false;
        this.f7348R.m9950c0(false);
        m9752Y(4);
    }

    /* renamed from: D0 */
    public AbstractC2088u m9699D0() {
        AbstractC2088u abstractC2088u = this.f7332B;
        if (abstractC2088u != null) {
            return abstractC2088u;
        }
        Fragment fragment = this.f7376z;
        return fragment != null ? fragment.f7275u.m9699D0() : this.f7333C;
    }

    /* renamed from: D1 */
    public void m9700D1(String str) {
        m9765f0(new C2035s(str), false);
    }

    /* renamed from: E */
    public void m9701E() {
        this.f7341K = false;
        this.f7342L = false;
        this.f7348R.m9950c0(false);
        m9752Y(0);
    }

    /* renamed from: E0 */
    public C2073n0 m9702E0() {
        return this.f7353c;
    }

    /* renamed from: E1 */
    public boolean m9703E1(ArrayList arrayList, ArrayList arrayList2, String str) {
        int i11;
        int iM9784n0 = m9784n0(str, -1, true);
        if (iM9784n0 < 0) {
            return false;
        }
        for (int i12 = iM9784n0; i12 < this.f7354d.size(); i12++) {
            C2046a c2046a = (C2046a) this.f7354d.get(i12);
            if (!c2046a.f7544r) {
                m9732O1(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + c2046a + " that did not use setReorderingAllowed(true)."));
            }
        }
        HashSet hashSet = new HashSet();
        for (int i13 = iM9784n0; i13 < this.f7354d.size(); i13++) {
            C2046a c2046a2 = (C2046a) this.f7354d.get(i13);
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            Iterator it = c2046a2.f7529c.iterator();
            while (it.hasNext()) {
                AbstractC2075o0.a aVar = (AbstractC2075o0.a) it.next();
                Fragment fragment = aVar.f7547b;
                if (fragment != null) {
                    if (!aVar.f7548c || (i11 = aVar.f7546a) == 1 || i11 == 2 || i11 == 8) {
                        hashSet.add(fragment);
                        hashSet2.add(fragment);
                    }
                    int i14 = aVar.f7546a;
                    if (i14 == 1 || i14 == 2) {
                        hashSet3.add(fragment);
                    }
                }
            }
            hashSet2.removeAll(hashSet3);
            if (!hashSet2.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("saveBackStack(\"");
                sb2.append(str);
                sb2.append("\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                sb2.append(hashSet2.size() == 1 ? " " + hashSet2.iterator().next() : "s " + hashSet2);
                sb2.append(" in ");
                sb2.append(c2046a2);
                sb2.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                m9732O1(new IllegalArgumentException(sb2.toString()));
            }
        }
        ArrayDeque arrayDeque = new ArrayDeque(hashSet);
        while (!arrayDeque.isEmpty()) {
            Fragment fragment2 = (Fragment) arrayDeque.removeFirst();
            if (fragment2.f7229D) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("saveBackStack(\"");
                sb3.append(str);
                sb3.append("\") must not contain retained fragments. Found ");
                sb3.append(hashSet.contains(fragment2) ? "direct reference to retained " : "retained child ");
                sb3.append("fragment ");
                sb3.append(fragment2);
                m9732O1(new IllegalArgumentException(sb3.toString()));
            }
            for (Fragment fragment3 : fragment2.f7277w.m9811x0()) {
                if (fragment3 != null) {
                    arrayDeque.addLast(fragment3);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((Fragment) it2.next()).f7256f);
        }
        ArrayList arrayList4 = new ArrayList(this.f7354d.size() - iM9784n0);
        for (int i15 = iM9784n0; i15 < this.f7354d.size(); i15++) {
            arrayList4.add(null);
        }
        BackStackState backStackState = new BackStackState(arrayList3, arrayList4);
        for (int size = this.f7354d.size() - 1; size >= iM9784n0; size--) {
            C2046a c2046a3 = (C2046a) this.f7354d.remove(size);
            C2046a c2046a4 = new C2046a(c2046a3);
            c2046a4.m9929x();
            arrayList4.set(size - iM9784n0, new BackStackRecordState(c2046a4));
            c2046a3.f7455w = true;
            arrayList.add(c2046a3);
            arrayList2.add(Boolean.TRUE);
        }
        this.f7362l.put(str, backStackState);
        return true;
    }

    /* renamed from: F */
    public void m9704F(Configuration configuration, boolean z11) {
        if (z11 && (this.f7374x instanceof InterfaceC20012d)) {
            m9732O1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f7353c.m10005o()) {
            if (fragment != null) {
                fragment.m9546Q3(configuration);
                if (z11) {
                    fragment.f7277w.m9704F(configuration, true);
                }
            }
        }
    }

    /* renamed from: F0 */
    public List m9705F0() {
        return this.f7353c.m10005o();
    }

    /* renamed from: F1 */
    public void m9706F1() {
        synchronized (this.f7351a) {
            try {
                if (this.f7351a.size() == 1) {
                    this.f7374x.m10112h().removeCallbacks(this.f7350T);
                    this.f7374x.m10112h().post(this.f7350T);
                    m9738Q1();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: G */
    public boolean m9707G(MenuItem menuItem) {
        if (this.f7373w < 1) {
            return false;
        }
        for (Fragment fragment : this.f7353c.m10005o()) {
            if (fragment != null && fragment.m9548R3(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: G0 */
    public AbstractC2090v m9708G0() {
        return this.f7374x;
    }

    /* renamed from: G1 */
    public void m9709G1(Fragment fragment, boolean z11) {
        ViewGroup viewGroupM9696C0 = m9696C0(fragment);
        if (viewGroupM9696C0 == null || !(viewGroupM9696C0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupM9696C0).setDrawDisappearingViewsLast(!z11);
    }

    /* renamed from: H */
    public void m9710H() {
        this.f7341K = false;
        this.f7342L = false;
        this.f7348R.m9950c0(false);
        m9752Y(1);
    }

    /* renamed from: H0 */
    public LayoutInflater.Factory2 m9711H0() {
        return this.f7356f;
    }

    /* renamed from: H1 */
    public final void m9712H1(String str, Bundle bundle) {
        C2029m c2029m = (C2029m) this.f7364n.get(str);
        if (c2029m == null || !c2029m.m9843b(Lifecycle.State.STARTED)) {
            this.f7363m.put(str, bundle);
        } else {
            c2029m.mo9842a(str, bundle);
        }
        if (m9674T0(2)) {
            Objects.toString(bundle);
        }
    }

    /* renamed from: I */
    public boolean m9713I(Menu menu, MenuInflater menuInflater) {
        if (this.f7373w < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z11 = false;
        for (Fragment fragment : this.f7353c.m10005o()) {
            if (fragment != null && m9751X0(fragment) && fragment.m9552T3(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z11 = true;
            }
        }
        if (this.f7355e != null) {
            for (int i11 = 0; i11 < this.f7355e.size(); i11++) {
                Fragment fragment2 = (Fragment) this.f7355e.get(i11);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.m9627u3();
                }
            }
        }
        this.f7355e = arrayList;
        return z11;
    }

    /* renamed from: I0 */
    public C2096z m9714I0() {
        return this.f7366p;
    }

    /* renamed from: I1 */
    public final void m9715I1(final String str, InterfaceC2178v interfaceC2178v, final InterfaceC2069l0 interfaceC2069l0) {
        final Lifecycle lifecycleMo1133U1 = interfaceC2178v.mo1133U1();
        if (lifecycleMo1133U1.mo10258b() == Lifecycle.State.DESTROYED) {
            return;
        }
        InterfaceC2172s interfaceC2172s = new InterfaceC2172s() { // from class: androidx.fragment.app.FragmentManager.6
            @Override // androidx.view.InterfaceC2172s
            /* renamed from: g */
            public void mo1155g(InterfaceC2178v interfaceC2178v2, Lifecycle.Event event) {
                Bundle bundle;
                if (event == Lifecycle.Event.ON_START && (bundle = (Bundle) FragmentManager.this.f7363m.get(str)) != null) {
                    interfaceC2069l0.mo9842a(str, bundle);
                    FragmentManager.this.m9810x(str);
                }
                if (event == Lifecycle.Event.ON_DESTROY) {
                    lifecycleMo1133U1.mo10260d(this);
                    FragmentManager.this.f7364n.remove(str);
                }
            }
        };
        C2029m c2029m = (C2029m) this.f7364n.put(str, new C2029m(lifecycleMo1133U1, interfaceC2069l0, interfaceC2172s));
        if (c2029m != null) {
            c2029m.m9844c();
        }
        if (m9674T0(2)) {
            lifecycleMo1133U1.toString();
            Objects.toString(interfaceC2069l0);
        }
        lifecycleMo1133U1.mo10257a(interfaceC2172s);
    }

    /* renamed from: J */
    public void m9716J() {
        this.f7343M = true;
        m9769h0(true);
        m9763e0();
        m9807w();
        m9752Y(-1);
        Object obj = this.f7374x;
        if (obj instanceof InterfaceC20013e) {
            ((InterfaceC20013e) obj).mo1149t(this.f7369s);
        }
        Object obj2 = this.f7374x;
        if (obj2 instanceof InterfaceC20012d) {
            ((InterfaceC20012d) obj2).mo1150t0(this.f7368r);
        }
        Object obj3 = this.f7374x;
        if (obj3 instanceof InterfaceC1544r) {
            ((InterfaceC1544r) obj3).mo1135b0(this.f7370t);
        }
        Object obj4 = this.f7374x;
        if (obj4 instanceof InterfaceC1546t) {
            ((InterfaceC1546t) obj4).mo1147s(this.f7371u);
        }
        Object obj5 = this.f7374x;
        if ((obj5 instanceof InterfaceC1684j) && this.f7376z == null) {
            ((InterfaceC1684j) obj5).mo1139g0(this.f7372v);
        }
        this.f7374x = null;
        this.f7375y = null;
        this.f7376z = null;
        if (this.f7357g != null) {
            this.f7360j.m1269h();
            this.f7357g = null;
        }
        AbstractC0467d abstractC0467d = this.f7336F;
        if (abstractC0467d != null) {
            abstractC0467d.mo1243c();
            this.f7337G.mo1243c();
            this.f7338H.mo1243c();
        }
    }

    /* renamed from: J0 */
    public Fragment m9717J0() {
        return this.f7376z;
    }

    /* renamed from: J1 */
    public void m9718J1(Fragment fragment, Lifecycle.State state) {
        if (fragment.equals(m9781m0(fragment.f7256f)) && (fragment.f7276v == null || fragment.f7275u == this)) {
            fragment.f7245V = state;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: K */
    public void m9719K() {
        m9752Y(1);
    }

    /* renamed from: K0 */
    public Fragment m9720K0() {
        return this.f7331A;
    }

    /* renamed from: K1 */
    public void m9721K1(Fragment fragment) {
        if (fragment == null || (fragment.equals(m9781m0(fragment.f7256f)) && (fragment.f7276v == null || fragment.f7275u == this))) {
            Fragment fragment2 = this.f7331A;
            this.f7331A = fragment;
            m9739R(fragment2);
            m9739R(this.f7331A);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: L */
    public void m9722L(boolean z11) {
        if (z11 && (this.f7374x instanceof InterfaceC20013e)) {
            m9732O1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f7353c.m10005o()) {
            if (fragment != null) {
                fragment.m9566Z3();
                if (z11) {
                    fragment.f7277w.m9722L(true);
                }
            }
        }
    }

    /* renamed from: L0 */
    public InterfaceC2093w0 m9723L0() {
        InterfaceC2093w0 interfaceC2093w0 = this.f7334D;
        if (interfaceC2093w0 != null) {
            return interfaceC2093w0;
        }
        Fragment fragment = this.f7376z;
        return fragment != null ? fragment.f7275u.m9723L0() : this.f7335E;
    }

    /* renamed from: L1 */
    public final void m9724L1(Fragment fragment) {
        ViewGroup viewGroupM9696C0 = m9696C0(fragment);
        if (viewGroupM9696C0 == null || fragment.m9597k2() + fragment.m9606n2() + fragment.m9508C2() + fragment.m9511D2() <= 0) {
            return;
        }
        if (viewGroupM9696C0.getTag(AbstractC17653b.f52416c) == null) {
            viewGroupM9696C0.setTag(AbstractC17653b.f52416c, fragment);
        }
        ((Fragment) viewGroupM9696C0.getTag(AbstractC17653b.f52416c)).m9513D4(fragment.m9505B2());
    }

    /* renamed from: M */
    public void m9725M(boolean z11, boolean z12) {
        if (z12 && (this.f7374x instanceof InterfaceC1544r)) {
            m9732O1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f7353c.m10005o()) {
            if (fragment != null) {
                fragment.m9569a4(z11);
                if (z12) {
                    fragment.f7277w.m9725M(z11, true);
                }
            }
        }
    }

    /* renamed from: M0 */
    public FragmentStrictMode.C2085b m9726M0() {
        return this.f7349S;
    }

    /* renamed from: M1 */
    public void m9727M1(Fragment fragment) {
        if (m9674T0(2)) {
            Objects.toString(fragment);
        }
        if (fragment.f7227B) {
            fragment.f7227B = false;
            fragment.f7241P = !fragment.f7241P;
        }
    }

    /* renamed from: N */
    public void m9728N(Fragment fragment) {
        Iterator it = this.f7367q.iterator();
        while (it.hasNext()) {
            ((InterfaceC2067k0) it.next()).mo9662a(this, fragment);
        }
    }

    /* renamed from: N1 */
    public final void m9729N1() {
        Iterator it = this.f7353c.m10001k().iterator();
        while (it.hasNext()) {
            m9770h1((C2071m0) it.next());
        }
    }

    /* renamed from: O */
    public void m9730O() {
        for (Fragment fragment : this.f7353c.m10002l()) {
            if (fragment != null) {
                fragment.mo9638y3(fragment.m9568a3());
                fragment.f7277w.m9730O();
            }
        }
    }

    /* renamed from: O0 */
    public C2177u0 m9731O0(Fragment fragment) {
        return this.f7348R.m9947Z(fragment);
    }

    /* renamed from: O1 */
    public final void m9732O1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C2087t0("FragmentManager"));
        AbstractC2090v abstractC2090v = this.f7374x;
        if (abstractC2090v != null) {
            try {
                abstractC2090v.mo9663i("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e11) {
                Log.e("FragmentManager", "Failed dumping state", e11);
                throw runtimeException;
            }
        }
        try {
            m9760c0("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e12) {
            Log.e("FragmentManager", "Failed dumping state", e12);
            throw runtimeException;
        }
    }

    /* renamed from: P */
    public boolean m9733P(MenuItem menuItem) {
        if (this.f7373w < 1) {
            return false;
        }
        for (Fragment fragment : this.f7353c.m10005o()) {
            if (fragment != null && fragment.m9572b4(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: P0 */
    public void m9734P0() {
        m9769h0(true);
        if (!f7330V || this.f7358h == null) {
            if (this.f7360j.m1268g()) {
                m9674T0(3);
                m9779l1();
                return;
            } else {
                m9674T0(3);
                this.f7357g.m1175l();
                return;
            }
        }
        if (!this.f7365o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(m9805v0(this.f7358h));
            Iterator it = this.f7365o.iterator();
            while (it.hasNext()) {
                InterfaceC2030n interfaceC2030n = (InterfaceC2030n) it.next();
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    interfaceC2030n.mo9846b((Fragment) it2.next(), true);
                }
            }
        }
        Iterator it3 = this.f7358h.f7529c.iterator();
        while (it3.hasNext()) {
            Fragment fragment = ((AbstractC2075o0.a) it3.next()).f7547b;
            if (fragment != null) {
                fragment.f7265n = false;
            }
        }
        Iterator it4 = m9690A(new ArrayList(Collections.singletonList(this.f7358h)), 0, 1).iterator();
        while (it4.hasNext()) {
            ((SpecialEffectsController) it4.next()).m9872f();
        }
        Iterator it5 = this.f7358h.f7529c.iterator();
        while (it5.hasNext()) {
            Fragment fragment2 = ((AbstractC2075o0.a) it5.next()).f7547b;
            if (fragment2 != null && fragment2.f7234I == null) {
                m9693B(fragment2).m9980m();
            }
        }
        this.f7358h = null;
        m9738Q1();
        if (m9674T0(3)) {
            this.f7360j.m1268g();
            toString();
        }
    }

    /* renamed from: P1 */
    public void m9735P1(AbstractC2028l abstractC2028l) {
        this.f7366p.m10135p(abstractC2028l);
    }

    /* renamed from: Q */
    public void m9736Q(Menu menu) {
        if (this.f7373w < 1) {
            return;
        }
        for (Fragment fragment : this.f7353c.m10005o()) {
            if (fragment != null) {
                fragment.m9575c4(menu);
            }
        }
    }

    /* renamed from: Q0 */
    public void m9737Q0(Fragment fragment) {
        if (m9674T0(2)) {
            Objects.toString(fragment);
        }
        if (fragment.f7227B) {
            return;
        }
        fragment.f7227B = true;
        fragment.f7241P = true ^ fragment.f7241P;
        m9724L1(fragment);
    }

    /* renamed from: Q1 */
    public final void m9738Q1() {
        synchronized (this.f7351a) {
            try {
                if (!this.f7351a.isEmpty()) {
                    this.f7360j.m1271j(true);
                    if (m9674T0(3)) {
                        toString();
                    }
                } else {
                    boolean z11 = m9817z0() > 0 && m9753Y0(this.f7376z);
                    if (m9674T0(3)) {
                        toString();
                    }
                    this.f7360j.m1271j(z11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: R */
    public final void m9739R(Fragment fragment) {
        if (fragment == null || !fragment.equals(m9781m0(fragment.f7256f))) {
            return;
        }
        fragment.m9587g4();
    }

    /* renamed from: R0 */
    public void m9740R0(Fragment fragment) {
        if (fragment.f7263l && m9745U0(fragment)) {
            this.f7340J = true;
        }
    }

    /* renamed from: S */
    public void m9741S() {
        m9752Y(5);
    }

    /* renamed from: S0 */
    public boolean m9742S0() {
        return this.f7343M;
    }

    /* renamed from: T */
    public void m9743T(boolean z11, boolean z12) {
        if (z12 && (this.f7374x instanceof InterfaceC1546t)) {
            m9732O1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f7353c.m10005o()) {
            if (fragment != null) {
                fragment.m9581e4(z11);
                if (z12) {
                    fragment.f7277w.m9743T(z11, true);
                }
            }
        }
    }

    /* renamed from: U */
    public boolean m9744U(Menu menu) {
        boolean z11 = false;
        if (this.f7373w < 1) {
            return false;
        }
        for (Fragment fragment : this.f7353c.m10005o()) {
            if (fragment != null && m9751X0(fragment) && fragment.m9584f4(menu)) {
                z11 = true;
            }
        }
        return z11;
    }

    /* renamed from: U0 */
    public final boolean m9745U0(Fragment fragment) {
        return (fragment.f7231F && fragment.f7232G) || fragment.f7277w.m9799t();
    }

    /* renamed from: V */
    public void m9746V() {
        m9738Q1();
        m9739R(this.f7331A);
    }

    /* renamed from: V0 */
    public final boolean m9747V0() {
        Fragment fragment = this.f7376z;
        if (fragment == null) {
            return true;
        }
        return fragment.m9562Y2() && this.f7376z.m9502A2().m9747V0();
    }

    /* renamed from: W */
    public void m9748W() {
        this.f7341K = false;
        this.f7342L = false;
        this.f7348R.m9950c0(false);
        m9752Y(7);
    }

    /* renamed from: W0 */
    public boolean m9749W0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.m9568a3();
    }

    /* renamed from: X */
    public void m9750X() {
        this.f7341K = false;
        this.f7342L = false;
        this.f7348R.m9950c0(false);
        m9752Y(5);
    }

    /* renamed from: X0 */
    public boolean m9751X0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.m9574c3();
    }

    /* renamed from: Y */
    public final void m9752Y(int i11) {
        try {
            this.f7352b = true;
            this.f7353c.m9994d(i11);
            m9764e1(i11, false);
            Iterator it = m9816z().iterator();
            while (it.hasNext()) {
                ((SpecialEffectsController) it.next()).m9881q();
            }
            this.f7352b = false;
            m9769h0(true);
        } catch (Throwable th2) {
            this.f7352b = false;
            throw th2;
        }
    }

    /* renamed from: Y0 */
    public boolean m9753Y0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.f7275u;
        return fragment.equals(fragmentManager.m9720K0()) && m9753Y0(fragmentManager.f7376z);
    }

    /* renamed from: Z */
    public void m9754Z() {
        this.f7342L = true;
        this.f7348R.m9950c0(true);
        m9752Y(4);
    }

    /* renamed from: Z0 */
    public boolean m9755Z0(int i11) {
        return this.f7373w >= i11;
    }

    /* renamed from: a0 */
    public void m9756a0() {
        m9752Y(2);
    }

    /* renamed from: a1 */
    public boolean m9757a1() {
        return this.f7341K || this.f7342L;
    }

    /* renamed from: b0 */
    public final void m9758b0() {
        if (this.f7344N) {
            this.f7344N = false;
            m9729N1();
        }
    }

    /* renamed from: b1 */
    public void m9759b1(Fragment fragment, String[] strArr, int i11) {
        if (this.f7338H == null) {
            this.f7374x.m10113m(fragment, strArr, i11);
            return;
        }
        this.f7339I.addLast(new LaunchedFragmentInfo(fragment.f7256f, i11));
        this.f7338H.m1256a(strArr);
    }

    /* renamed from: c0 */
    public void m9760c0(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String str2 = str + "    ";
        this.f7353c.m9995e(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.f7355e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i11 = 0; i11 < size; i11++) {
                Fragment fragment = (Fragment) this.f7355e.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        int size2 = this.f7354d.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i12 = 0; i12 < size2; i12++) {
                C2046a c2046a = (C2046a) this.f7354d.get(i12);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i12);
                printWriter.print(": ");
                printWriter.println(c2046a.toString());
                c2046a.m9931z(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f7361k.get());
        synchronized (this.f7351a) {
            try {
                int size3 = this.f7351a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i13 = 0; i13 < size3; i13++) {
                        InterfaceC2031o interfaceC2031o = (InterfaceC2031o) this.f7351a.get(i13);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i13);
                        printWriter.print(": ");
                        printWriter.println(interfaceC2031o);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f7374x);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f7375y);
        if (this.f7376z != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f7376z);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f7373w);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f7341K);
        printWriter.print(" mStopped=");
        printWriter.print(this.f7342L);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f7343M);
        if (this.f7340J) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f7340J);
        }
    }

    /* renamed from: c1 */
    public void m9761c1(Fragment fragment, Intent intent, int i11, Bundle bundle) {
        if (this.f7336F == null) {
            this.f7374x.m10114o(fragment, intent, i11, bundle);
            return;
        }
        this.f7339I.addLast(new LaunchedFragmentInfo(fragment.f7256f, i11));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f7336F.m1256a(intent);
    }

    /* renamed from: d1 */
    public void m9762d1(Fragment fragment, IntentSender intentSender, int i11, Intent intent, int i12, int i13, int i14, Bundle bundle) {
        if (this.f7337G == null) {
            this.f7374x.m10115p(fragment, intentSender, i11, intent, i12, i13, i14, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (m9674T0(2)) {
                bundle.toString();
                intent.toString();
                Objects.toString(fragment);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        IntentSenderRequest intentSenderRequestM1250a = new IntentSenderRequest.Builder(intentSender).m1251b(intent).m1252c(i13, i12).m1250a();
        this.f7339I.addLast(new LaunchedFragmentInfo(fragment.f7256f, i11));
        if (m9674T0(2)) {
            fragment.toString();
        }
        this.f7337G.m1256a(intentSenderRequestM1250a);
    }

    /* renamed from: e0 */
    public final void m9763e0() {
        Iterator it = m9816z().iterator();
        while (it.hasNext()) {
            ((SpecialEffectsController) it.next()).m9881q();
        }
    }

    /* renamed from: e1 */
    public void m9764e1(int i11, boolean z11) {
        AbstractC2090v abstractC2090v;
        if (this.f7374x == null && i11 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z11 || i11 != this.f7373w) {
            this.f7373w = i11;
            this.f7353c.m10010t();
            m9729N1();
            if (this.f7340J && (abstractC2090v = this.f7374x) != null && this.f7373w == 7) {
                abstractC2090v.mo9667q();
                this.f7340J = false;
            }
        }
    }

    /* renamed from: f0 */
    public void m9765f0(InterfaceC2031o interfaceC2031o, boolean z11) {
        if (!z11) {
            if (this.f7374x == null) {
                if (!this.f7343M) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            m9801u();
        }
        synchronized (this.f7351a) {
            try {
                if (this.f7374x == null) {
                    if (!z11) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f7351a.add(interfaceC2031o);
                    m9706F1();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f1 */
    public void m9766f1() {
        if (this.f7374x == null) {
            return;
        }
        this.f7341K = false;
        this.f7342L = false;
        this.f7348R.m9950c0(false);
        for (Fragment fragment : this.f7353c.m10005o()) {
            if (fragment != null) {
                fragment.m9589h3();
            }
        }
    }

    /* renamed from: g0 */
    public final void m9767g0(boolean z11) {
        if (this.f7352b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f7374x == null) {
            if (!this.f7343M) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f7374x.m10112h().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z11) {
            m9801u();
        }
        if (this.f7345O == null) {
            this.f7345O = new ArrayList();
            this.f7346P = new ArrayList();
        }
    }

    /* renamed from: g1 */
    public final void m9768g1(FragmentContainerView fragmentContainerView) {
        View view;
        for (C2071m0 c2071m0 : this.f7353c.m10001k()) {
            Fragment fragmentM9978k = c2071m0.m9978k();
            if (fragmentM9978k.f7280z == fragmentContainerView.getId() && (view = fragmentM9978k.f7235J) != null && view.getParent() == null) {
                fragmentM9978k.f7234I = fragmentContainerView;
                c2071m0.m9969b();
            }
        }
    }

    /* renamed from: h0 */
    public boolean m9769h0(boolean z11) {
        m9767g0(z11);
        boolean z12 = false;
        while (m9808w0(this.f7345O, this.f7346P)) {
            z12 = true;
            this.f7352b = true;
            try {
                m9809w1(this.f7345O, this.f7346P);
            } finally {
                m9804v();
            }
        }
        m9738Q1();
        m9758b0();
        this.f7353c.m9992b();
        return z12;
    }

    /* renamed from: h1 */
    public void m9770h1(C2071m0 c2071m0) {
        Fragment fragmentM9978k = c2071m0.m9978k();
        if (fragmentM9978k.f7236K) {
            if (this.f7352b) {
                this.f7344N = true;
            } else {
                fragmentM9978k.f7236K = false;
                c2071m0.m9980m();
            }
        }
    }

    /* renamed from: i0 */
    public void m9771i0(InterfaceC2031o interfaceC2031o, boolean z11) {
        if (z11 && (this.f7374x == null || this.f7343M)) {
            return;
        }
        m9767g0(z11);
        if (interfaceC2031o.mo9849a(this.f7345O, this.f7346P)) {
            this.f7352b = true;
            try {
                m9809w1(this.f7345O, this.f7346P);
            } finally {
                m9804v();
            }
        }
        m9738Q1();
        m9758b0();
        this.f7353c.m9992b();
    }

    /* renamed from: i1 */
    public void m9772i1() {
        m9765f0(new C2032p(null, -1, 0), false);
    }

    /* renamed from: j1 */
    public void m9773j1(int i11, int i12, boolean z11) {
        if (i11 >= 0) {
            m9765f0(new C2032p(null, i11, i12), z11);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i11);
    }

    /* renamed from: k */
    public void m9774k(C2046a c2046a) {
        this.f7354d.add(c2046a);
    }

    /* renamed from: k0 */
    public final void m9775k0(ArrayList arrayList, ArrayList arrayList2, int i11, int i12) {
        boolean z11 = ((C2046a) arrayList.get(i11)).f7544r;
        ArrayList arrayList3 = this.f7347Q;
        if (arrayList3 == null) {
            this.f7347Q = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.f7347Q.addAll(this.f7353c.m10005o());
        Fragment fragmentM9720K0 = m9720K0();
        boolean z12 = false;
        for (int i13 = i11; i13 < i12; i13++) {
            C2046a c2046a = (C2046a) arrayList.get(i13);
            fragmentM9720K0 = !((Boolean) arrayList2.get(i13)).booleanValue() ? c2046a.m9916D(this.f7347Q, fragmentM9720K0) : c2046a.m9918F(this.f7347Q, fragmentM9720K0);
            z12 = z12 || c2046a.f7535i;
        }
        this.f7347Q.clear();
        if (!z11 && this.f7373w >= 1) {
            for (int i14 = i11; i14 < i12; i14++) {
                Iterator it = ((C2046a) arrayList.get(i14)).f7529c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = ((AbstractC2075o0.a) it.next()).f7547b;
                    if (fragment != null && fragment.f7275u != null) {
                        this.f7353c.m10008r(m9693B(fragment));
                    }
                }
            }
        }
        m9686j0(arrayList, arrayList2, i11, i12);
        boolean zBooleanValue = ((Boolean) arrayList2.get(i12 - 1)).booleanValue();
        if (z12 && !this.f7365o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(m9805v0((C2046a) it2.next()));
            }
            if (this.f7358h == null) {
                Iterator it3 = this.f7365o.iterator();
                while (it3.hasNext()) {
                    InterfaceC2030n interfaceC2030n = (InterfaceC2030n) it3.next();
                    Iterator it4 = linkedHashSet.iterator();
                    while (it4.hasNext()) {
                        interfaceC2030n.mo9847c((Fragment) it4.next(), zBooleanValue);
                    }
                }
                Iterator it5 = this.f7365o.iterator();
                while (it5.hasNext()) {
                    InterfaceC2030n interfaceC2030n2 = (InterfaceC2030n) it5.next();
                    Iterator it6 = linkedHashSet.iterator();
                    while (it6.hasNext()) {
                        interfaceC2030n2.mo9846b((Fragment) it6.next(), zBooleanValue);
                    }
                }
            }
        }
        for (int i15 = i11; i15 < i12; i15++) {
            C2046a c2046a2 = (C2046a) arrayList.get(i15);
            if (zBooleanValue) {
                for (int size = c2046a2.f7529c.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = ((AbstractC2075o0.a) c2046a2.f7529c.get(size)).f7547b;
                    if (fragment2 != null) {
                        m9693B(fragment2).m9980m();
                    }
                }
            } else {
                Iterator it7 = c2046a2.f7529c.iterator();
                while (it7.hasNext()) {
                    Fragment fragment3 = ((AbstractC2075o0.a) it7.next()).f7547b;
                    if (fragment3 != null) {
                        m9693B(fragment3).m9980m();
                    }
                }
            }
        }
        m9764e1(this.f7373w, true);
        for (SpecialEffectsController specialEffectsController : m9690A(arrayList, i11, i12)) {
            specialEffectsController.m9869B(zBooleanValue);
            specialEffectsController.m9886x();
            specialEffectsController.m9878n();
        }
        while (i11 < i12) {
            C2046a c2046a3 = (C2046a) arrayList.get(i11);
            if (((Boolean) arrayList2.get(i11)).booleanValue() && c2046a3.f7454v >= 0) {
                c2046a3.f7454v = -1;
            }
            c2046a3.m9917E();
            i11++;
        }
        if (z12) {
            m9812x1();
        }
    }

    /* renamed from: k1 */
    public void m9776k1(String str, int i11) {
        m9765f0(new C2032p(str, -1, i11), false);
    }

    /* renamed from: l */
    public C2071m0 m9777l(Fragment fragment) {
        String str = fragment.f7244S;
        if (str != null) {
            FragmentStrictMode.m10090f(fragment, str);
        }
        if (m9674T0(2)) {
            fragment.toString();
        }
        C2071m0 c2071m0M9693B = m9693B(fragment);
        fragment.f7275u = this;
        this.f7353c.m10008r(c2071m0M9693B);
        if (!fragment.f7228C) {
            this.f7353c.m9991a(fragment);
            fragment.f7264m = false;
            if (fragment.f7235J == null) {
                fragment.f7241P = false;
            }
            if (m9745U0(fragment)) {
                this.f7340J = true;
            }
        }
        return c2071m0M9693B;
    }

    /* renamed from: l0 */
    public boolean m9778l0() {
        boolean zM9769h0 = m9769h0(true);
        m9802u0();
        return zM9769h0;
    }

    /* renamed from: l1 */
    public boolean m9779l1() {
        return m9787o1(null, -1, 0);
    }

    /* renamed from: m */
    public void m9780m(InterfaceC2067k0 interfaceC2067k0) {
        this.f7367q.add(interfaceC2067k0);
    }

    /* renamed from: m0 */
    public Fragment m9781m0(String str) {
        return this.f7353c.m9996f(str);
    }

    /* renamed from: m1 */
    public boolean m9782m1(int i11, int i12) {
        if (i11 >= 0) {
            return m9787o1(null, i11, i12);
        }
        throw new IllegalArgumentException("Bad id: " + i11);
    }

    /* renamed from: n */
    public void m9783n(InterfaceC2030n interfaceC2030n) {
        this.f7365o.add(interfaceC2030n);
    }

    /* renamed from: n0 */
    public final int m9784n0(String str, int i11, boolean z11) {
        if (this.f7354d.isEmpty()) {
            return -1;
        }
        if (str == null && i11 < 0) {
            if (z11) {
                return 0;
            }
            return this.f7354d.size() - 1;
        }
        int size = this.f7354d.size() - 1;
        while (size >= 0) {
            C2046a c2046a = (C2046a) this.f7354d.get(size);
            if ((str != null && str.equals(c2046a.getName())) || (i11 >= 0 && i11 == c2046a.f7454v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z11) {
            if (size == this.f7354d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C2046a c2046a2 = (C2046a) this.f7354d.get(size - 1);
            if ((str == null || !str.equals(c2046a2.getName())) && (i11 < 0 || i11 != c2046a2.f7454v)) {
                break;
            }
            size--;
        }
        return size;
    }

    /* renamed from: n1 */
    public boolean m9785n1(String str, int i11) {
        return m9787o1(str, -1, i11);
    }

    /* renamed from: o */
    public int m9786o() {
        return this.f7361k.getAndIncrement();
    }

    /* renamed from: o1 */
    public final boolean m9787o1(String str, int i11, int i12) {
        m9769h0(false);
        m9767g0(true);
        Fragment fragment = this.f7331A;
        if (fragment != null && i11 < 0 && str == null && fragment.m9591i2().m9779l1()) {
            return true;
        }
        boolean zM9790p1 = m9790p1(this.f7345O, this.f7346P, str, i11, i12);
        if (zM9790p1) {
            this.f7352b = true;
            try {
                m9809w1(this.f7345O, this.f7346P);
            } finally {
                m9804v();
            }
        }
        m9738Q1();
        m9758b0();
        this.f7353c.m9992b();
        return zM9790p1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    public void m9788p(AbstractC2090v abstractC2090v, AbstractC2080r abstractC2080r, Fragment fragment) {
        String str;
        if (this.f7374x != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f7374x = abstractC2090v;
        this.f7375y = abstractC2080r;
        this.f7376z = fragment;
        if (fragment != null) {
            m9780m(new C2023g(fragment));
        } else if (abstractC2090v instanceof InterfaceC2067k0) {
            m9780m((InterfaceC2067k0) abstractC2090v);
        }
        if (this.f7376z != null) {
            m9738Q1();
        }
        if (abstractC2090v instanceof InterfaceC0475w) {
            InterfaceC0475w interfaceC0475w = (InterfaceC0475w) abstractC2090v;
            OnBackPressedDispatcher onBackPressedDispatcherMo1132N0 = interfaceC0475w.mo1132N0();
            this.f7357g = onBackPressedDispatcherMo1132N0;
            InterfaceC2178v interfaceC2178v = interfaceC0475w;
            if (fragment != null) {
                interfaceC2178v = fragment;
            }
            onBackPressedDispatcherMo1132N0.m1172i(interfaceC2178v, this.f7360j);
        }
        if (fragment != null) {
            this.f7348R = fragment.f7275u.m9691A0(fragment);
        } else if (abstractC2090v instanceof InterfaceC2179v0) {
            this.f7348R = C2065j0.m9938X(((InterfaceC2179v0) abstractC2090v).mo1134W());
        } else {
            this.f7348R = new C2065j0(false);
        }
        this.f7348R.m9950c0(m9757a1());
        this.f7353c.m9989A(this.f7348R);
        Object obj = this.f7374x;
        if ((obj instanceof InterfaceC2770e) && fragment == null) {
            C2768c c2768cMo1138e0 = ((InterfaceC2770e) obj).mo1138e0();
            c2768cMo1138e0.m13079h("android:support:fragments", new C2768c.c() { // from class: androidx.fragment.app.e0
                @Override // androidx.view.C2768c.c
                /* renamed from: a */
                public final Bundle mo1208a() {
                    return this.f7468a.m9697C1();
                }
            });
            Bundle bundleM13074b = c2768cMo1138e0.m13074b("android:support:fragments");
            if (bundleM13074b != null) {
                m9692A1(bundleM13074b);
            }
        }
        Object obj2 = this.f7374x;
        if (obj2 instanceof InterfaceC0468e) {
            ActivityResultRegistry activityResultRegistryMo1154x = ((InterfaceC0468e) obj2).mo1154x();
            if (fragment != null) {
                str = fragment.f7256f + StringUtils.PROCESS_POSTFIX_DELIMITER;
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.f7336F = activityResultRegistryMo1154x.m1239j(str2 + "StartActivityForResult", new C17625h(), new C2024h());
            this.f7337G = activityResultRegistryMo1154x.m1239j(str2 + "StartIntentSenderForResult", new C2027k(), new C2025i());
            this.f7338H = activityResultRegistryMo1154x.m1239j(str2 + "RequestPermissions", new C17623f(), new C2017a());
        }
        Object obj3 = this.f7374x;
        if (obj3 instanceof InterfaceC20012d) {
            ((InterfaceC20012d) obj3).mo1140l(this.f7368r);
        }
        Object obj4 = this.f7374x;
        if (obj4 instanceof InterfaceC20013e) {
            ((InterfaceC20013e) obj4).mo1128K(this.f7369s);
        }
        Object obj5 = this.f7374x;
        if (obj5 instanceof InterfaceC1544r) {
            ((InterfaceC1544r) obj5).mo1143o0(this.f7370t);
        }
        Object obj6 = this.f7374x;
        if (obj6 instanceof InterfaceC1546t) {
            ((InterfaceC1546t) obj6).mo1153v(this.f7371u);
        }
        Object obj7 = this.f7374x;
        if ((obj7 instanceof InterfaceC1684j) && fragment == null) {
            ((InterfaceC1684j) obj7).mo1129K0(this.f7372v);
        }
    }

    /* renamed from: p0 */
    public Fragment m9789p0(int i11) {
        return this.f7353c.m9997g(i11);
    }

    /* renamed from: p1 */
    public boolean m9790p1(ArrayList arrayList, ArrayList arrayList2, String str, int i11, int i12) {
        int iM9784n0 = m9784n0(str, i11, (i12 & 1) != 0);
        if (iM9784n0 < 0) {
            return false;
        }
        for (int size = this.f7354d.size() - 1; size >= iM9784n0; size--) {
            arrayList.add((C2046a) this.f7354d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* renamed from: q */
    public void m9791q(Fragment fragment) {
        if (m9674T0(2)) {
            Objects.toString(fragment);
        }
        if (fragment.f7228C) {
            fragment.f7228C = false;
            if (fragment.f7263l) {
                return;
            }
            this.f7353c.m9991a(fragment);
            if (m9674T0(2)) {
                fragment.toString();
            }
            if (m9745U0(fragment)) {
                this.f7340J = true;
            }
        }
    }

    /* renamed from: q0 */
    public Fragment m9792q0(String str) {
        return this.f7353c.m9998h(str);
    }

    /* renamed from: q1 */
    public boolean m9793q1(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3 = this.f7354d;
        C2046a c2046a = (C2046a) arrayList3.get(arrayList3.size() - 1);
        this.f7358h = c2046a;
        Iterator it = c2046a.f7529c.iterator();
        while (it.hasNext()) {
            Fragment fragment = ((AbstractC2075o0.a) it.next()).f7547b;
            if (fragment != null) {
                fragment.f7265n = true;
            }
        }
        return m9790p1(arrayList, arrayList2, null, -1, 0);
    }

    /* renamed from: r */
    public AbstractC2075o0 m9794r() {
        return new C2046a(this);
    }

    /* renamed from: r0 */
    public Fragment m9795r0(String str) {
        return this.f7353c.m9999i(str);
    }

    /* renamed from: r1 */
    public void m9796r1() {
        m9765f0(new C2033q(), false);
    }

    /* renamed from: s */
    public void m9797s() {
        C2046a c2046a = this.f7358h;
        if (c2046a != null) {
            c2046a.f7453u = false;
            c2046a.m10026r(true, new Runnable() { // from class: androidx.fragment.app.f0
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentManager.m9677c(this.f7471a);
                }
            });
            this.f7358h.mo9919h();
            m9778l0();
        }
    }

    /* renamed from: s1 */
    public void m9798s1(AbstractC2028l abstractC2028l, boolean z11) {
        this.f7366p.m10134o(abstractC2028l, z11);
    }

    /* renamed from: t */
    public boolean m9799t() {
        boolean zM9745U0 = false;
        for (Fragment fragment : this.f7353c.m10002l()) {
            if (fragment != null) {
                zM9745U0 = m9745U0(fragment);
            }
            if (zM9745U0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: t1 */
    public void m9800t1(Fragment fragment) {
        if (m9674T0(2)) {
            Objects.toString(fragment);
            int i11 = fragment.f7274t;
        }
        boolean zM9571b3 = fragment.m9571b3();
        if (fragment.f7228C && zM9571b3) {
            return;
        }
        this.f7353c.m10011u(fragment);
        if (m9745U0(fragment)) {
            this.f7340J = true;
        }
        fragment.f7264m = true;
        m9724L1(fragment);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Fragment fragment = this.f7376z;
        if (fragment != null) {
            sb2.append(fragment.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f7376z)));
            sb2.append("}");
        } else {
            AbstractC2090v abstractC2090v = this.f7374x;
            if (abstractC2090v != null) {
                sb2.append(abstractC2090v.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f7374x)));
                sb2.append("}");
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    /* renamed from: u */
    public final void m9801u() {
        if (m9757a1()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    /* renamed from: u0 */
    public final void m9802u0() {
        Iterator it = m9816z().iterator();
        while (it.hasNext()) {
            ((SpecialEffectsController) it.next()).m9882r();
        }
    }

    /* renamed from: u1 */
    public void m9803u1(InterfaceC2067k0 interfaceC2067k0) {
        this.f7367q.remove(interfaceC2067k0);
    }

    /* renamed from: v */
    public final void m9804v() {
        this.f7352b = false;
        this.f7346P.clear();
        this.f7345O.clear();
    }

    /* renamed from: v0 */
    public Set m9805v0(C2046a c2046a) {
        HashSet hashSet = new HashSet();
        for (int i11 = 0; i11 < c2046a.f7529c.size(); i11++) {
            Fragment fragment = ((AbstractC2075o0.a) c2046a.f7529c.get(i11)).f7547b;
            if (fragment != null && c2046a.f7535i) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    /* renamed from: v1 */
    public void m9806v1(InterfaceC2030n interfaceC2030n) {
        this.f7365o.remove(interfaceC2030n);
    }

    /* renamed from: w */
    public final void m9807w() {
        AbstractC2090v abstractC2090v = this.f7374x;
        if (abstractC2090v instanceof InterfaceC2179v0 ? this.f7353c.m10006p().m9948a0() : abstractC2090v.m10110f() instanceof Activity ? !((Activity) this.f7374x.m10110f()).isChangingConfigurations() : true) {
            Iterator it = this.f7362l.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((BackStackState) it.next()).f7187a.iterator();
                while (it2.hasNext()) {
                    this.f7353c.m10006p().m9942T((String) it2.next(), false);
                }
            }
        }
    }

    /* renamed from: w0 */
    public final boolean m9808w0(ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.f7351a) {
            if (this.f7351a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f7351a.size();
                boolean zMo9849a = false;
                for (int i11 = 0; i11 < size; i11++) {
                    zMo9849a |= ((InterfaceC2031o) this.f7351a.get(i11)).mo9849a(arrayList, arrayList2);
                }
                return zMo9849a;
            } finally {
                this.f7351a.clear();
                this.f7374x.m10112h().removeCallbacks(this.f7350T);
            }
        }
    }

    /* renamed from: w1 */
    public final void m9809w1(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        while (i11 < size) {
            if (!((C2046a) arrayList.get(i11)).f7544r) {
                if (i12 != i11) {
                    m9775k0(arrayList, arrayList2, i12, i11);
                }
                i12 = i11 + 1;
                if (((Boolean) arrayList2.get(i11)).booleanValue()) {
                    while (i12 < size && ((Boolean) arrayList2.get(i12)).booleanValue() && !((C2046a) arrayList.get(i12)).f7544r) {
                        i12++;
                    }
                }
                m9775k0(arrayList, arrayList2, i11, i12);
                i11 = i12 - 1;
            }
            i11++;
        }
        if (i12 != size) {
            m9775k0(arrayList, arrayList2, i12, size);
        }
    }

    /* renamed from: x */
    public final void m9810x(String str) {
        this.f7363m.remove(str);
        m9674T0(2);
    }

    /* renamed from: x0 */
    public List m9811x0() {
        return this.f7353c.m10002l();
    }

    /* renamed from: x1 */
    public final void m9812x1() {
        for (int i11 = 0; i11 < this.f7365o.size(); i11++) {
            ((InterfaceC2030n) this.f7365o.get(i11)).onBackStackChanged();
        }
    }

    /* renamed from: y */
    public final void m9813y(String str) {
        C2029m c2029m = (C2029m) this.f7364n.remove(str);
        if (c2029m != null) {
            c2029m.m9844c();
        }
        m9674T0(2);
    }

    /* renamed from: y0 */
    public InterfaceC2026j m9814y0(int i11) {
        if (i11 != this.f7354d.size()) {
            return (InterfaceC2026j) this.f7354d.get(i11);
        }
        C2046a c2046a = this.f7358h;
        if (c2046a != null) {
            return c2046a;
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: y1 */
    public void m9815y1(String str) {
        m9765f0(new C2034r(str), false);
    }

    /* renamed from: z */
    public final Set m9816z() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f7353c.m10001k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((C2071m0) it.next()).m9978k().f7234I;
            if (viewGroup != null) {
                hashSet.add(SpecialEffectsController.m9867v(viewGroup, m9723L0()));
            }
        }
        return hashSet;
    }

    /* renamed from: z0 */
    public int m9817z0() {
        return this.f7354d.size() + (this.f7358h != null ? 1 : 0);
    }

    /* renamed from: z1 */
    public boolean m9818z1(ArrayList arrayList, ArrayList arrayList2, String str) {
        boolean z11;
        BackStackState backStackState = (BackStackState) this.f7362l.remove(str);
        if (backStackState == null) {
            return false;
        }
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C2046a c2046a = (C2046a) it.next();
            if (c2046a.f7455w) {
                Iterator it2 = c2046a.f7529c.iterator();
                while (it2.hasNext()) {
                    Fragment fragment = ((AbstractC2075o0.a) it2.next()).f7547b;
                    if (fragment != null) {
                        map.put(fragment.f7256f, fragment);
                    }
                }
            }
        }
        Iterator it3 = backStackState.m9445a(this, map).iterator();
        while (true) {
            while (it3.hasNext()) {
                z11 = ((C2046a) it3.next()).mo9849a(arrayList, arrayList2) || z11;
            }
            return z11;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    /* loaded from: classes3.dex */
    public static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new C2016a();

        /* renamed from: a */
        public String f7381a;

        /* renamed from: b */
        public int f7382b;

        /* renamed from: androidx.fragment.app.FragmentManager$LaunchedFragmentInfo$a */
        public class C2016a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo[] newArray(int i11) {
                return new LaunchedFragmentInfo[i11];
            }
        }

        public LaunchedFragmentInfo(String str, int i11) {
            this.f7381a = str;
            this.f7382b = i11;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.f7381a);
            parcel.writeInt(this.f7382b);
        }

        public LaunchedFragmentInfo(Parcel parcel) {
            this.f7381a = parcel.readString();
            this.f7382b = parcel.readInt();
        }
    }
}
