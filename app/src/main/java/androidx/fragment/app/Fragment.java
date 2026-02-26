package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.AbstractC1551y;
import androidx.core.app.C1529c;
import androidx.core.view.AbstractC1680h;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.view.AbstractC2181w0;
import androidx.view.AbstractC2771f;
import androidx.view.C2141c0;
import androidx.view.C2159l0;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.C2182x;
import androidx.view.C2768c;
import androidx.view.C2769d;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2172s;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2179v0;
import androidx.view.InterfaceC2770e;
import androidx.view.Lifecycle;
import androidx.view.LiveData;
import androidx.view.SavedStateHandleSupport;
import androidx.view.ViewTreeViewModelStoreOwner;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.ActivityResultRegistry;
import androidx.view.result.InterfaceC0464a;
import androidx.view.result.InterfaceC0465b;
import androidx.view.result.InterfaceC0468e;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p315j$.util.Objects;
import p350k0.AbstractC17618a;
import p483p3.AbstractC20042a;
import p483p3.C20045d;
import p506q3.AbstractC20352a;
import p632u0.InterfaceC21967a;

/* loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC2178v, InterfaceC2179v0, InterfaceC2164o, InterfaceC2770e, InterfaceC0465b {

    /* renamed from: s0 */
    public static final Object f7225s0 = new Object();

    /* renamed from: A */
    public String f7226A;

    /* renamed from: B */
    public boolean f7227B;

    /* renamed from: C */
    public boolean f7228C;

    /* renamed from: D */
    public boolean f7229D;

    /* renamed from: E */
    public boolean f7230E;

    /* renamed from: F */
    public boolean f7231F;

    /* renamed from: G */
    public boolean f7232G;

    /* renamed from: H */
    public boolean f7233H;

    /* renamed from: I */
    public ViewGroup f7234I;

    /* renamed from: J */
    public View f7235J;

    /* renamed from: K */
    public boolean f7236K;

    /* renamed from: L */
    public boolean f7237L;

    /* renamed from: M */
    public C2011i f7238M;

    /* renamed from: N */
    public Handler f7239N;

    /* renamed from: O */
    public Runnable f7240O;

    /* renamed from: P */
    public boolean f7241P;

    /* renamed from: Q */
    public LayoutInflater f7242Q;

    /* renamed from: R */
    public boolean f7243R;

    /* renamed from: S */
    public String f7244S;

    /* renamed from: V */
    public Lifecycle.State f7245V;

    /* renamed from: W */
    public C2182x f7246W;

    /* renamed from: X */
    public C2083s0 f7247X;

    /* renamed from: Y */
    public C2141c0 f7248Y;

    /* renamed from: Z */
    public C2169q0.b f7249Z;

    /* renamed from: a */
    public int f7250a;

    /* renamed from: b */
    public Bundle f7251b;

    /* renamed from: c */
    public SparseArray f7252c;

    /* renamed from: c0 */
    public C2769d f7253c0;

    /* renamed from: d */
    public Bundle f7254d;

    /* renamed from: e */
    public Boolean f7255e;

    /* renamed from: f */
    public String f7256f;

    /* renamed from: g */
    public Bundle f7257g;

    /* renamed from: h */
    public Fragment f7258h;

    /* renamed from: i */
    public String f7259i;

    /* renamed from: j */
    public int f7260j;

    /* renamed from: k */
    public Boolean f7261k;

    /* renamed from: k0 */
    public int f7262k0;

    /* renamed from: l */
    public boolean f7263l;

    /* renamed from: m */
    public boolean f7264m;

    /* renamed from: n */
    public boolean f7265n;

    /* renamed from: o */
    public boolean f7266o;

    /* renamed from: p */
    public boolean f7267p;

    /* renamed from: p0 */
    public final AtomicInteger f7268p0;

    /* renamed from: q */
    public boolean f7269q;

    /* renamed from: q0 */
    public final ArrayList f7270q0;

    /* renamed from: r */
    public boolean f7271r;

    /* renamed from: r0 */
    public final AbstractC2012j f7272r0;

    /* renamed from: s */
    public boolean f7273s;

    /* renamed from: t */
    public int f7274t;

    /* renamed from: u */
    public FragmentManager f7275u;

    /* renamed from: v */
    public AbstractC2090v f7276v;

    /* renamed from: w */
    public FragmentManager f7277w;

    /* renamed from: x */
    public Fragment f7278x;

    /* renamed from: y */
    public int f7279y;

    /* renamed from: z */
    public int f7280z;

    /* loaded from: classes3.dex */
    public static class InstantiationException extends RuntimeException {
        public InstantiationException(@NonNull String str, @Nullable Exception exc) {
            super(str, exc);
        }
    }

    @SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    /* loaded from: classes3.dex */
    public static class SavedState implements Parcelable {

        @NonNull
        public static final Parcelable.Creator<SavedState> CREATOR = new C2002a();

        /* renamed from: a */
        public final Bundle f7282a;

        /* renamed from: androidx.fragment.app.Fragment$SavedState$a */
        public class C2002a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.f7282a = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeBundle(this.f7282a);
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$a */
    public class C2003a extends AbstractC0467d {

        /* renamed from: a */
        public final /* synthetic */ AtomicReference f7283a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC17618a f7284b;

        public C2003a(AtomicReference atomicReference, AbstractC17618a abstractC17618a) {
            this.f7283a = atomicReference;
            this.f7284b = abstractC17618a;
        }

        @Override // androidx.view.result.AbstractC0467d
        /* renamed from: b */
        public void mo1242b(Object obj, C1529c c1529c) {
            AbstractC0467d abstractC0467d = (AbstractC0467d) this.f7283a.get();
            if (abstractC0467d == null) {
                throw new IllegalStateException("Operation cannot be started before fragment is in created state");
            }
            abstractC0467d.mo1242b(obj, c1529c);
        }

        @Override // androidx.view.result.AbstractC0467d
        /* renamed from: c */
        public void mo1243c() {
            AbstractC0467d abstractC0467d = (AbstractC0467d) this.f7283a.getAndSet(null);
            if (abstractC0467d != null) {
                abstractC0467d.mo1243c();
            }
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$b */
    public class RunnableC2004b implements Runnable {
        public RunnableC2004b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.m9536L4();
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$c */
    public class C2005c extends AbstractC2012j {
        public C2005c() {
            super(null);
        }

        @Override // androidx.fragment.app.Fragment.AbstractC2012j
        /* renamed from: a */
        public void mo9646a() {
            Fragment.this.f7253c0.m13083c();
            SavedStateHandleSupport.m10304c(Fragment.this);
            Bundle bundle = Fragment.this.f7251b;
            Fragment.this.f7253c0.m13084d(bundle != null ? bundle.getBundle("registryState") : null);
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$d */
    /* loaded from: classes3.dex */
    public class RunnableC2006d implements Runnable {
        public RunnableC2006d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.m9559X1(false);
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$e */
    /* loaded from: classes3.dex */
    public class RunnableC2007e implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ SpecialEffectsController f7289a;

        public RunnableC2007e(SpecialEffectsController specialEffectsController) {
            this.f7289a = specialEffectsController;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7289a.m9885w()) {
                this.f7289a.m9878n();
            }
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$f */
    public class C2008f extends AbstractC2080r {
        public C2008f() {
        }

        @Override // androidx.fragment.app.AbstractC2080r
        /* renamed from: c */
        public View mo9647c(int i11) {
            View view = Fragment.this.f7235J;
            if (view != null) {
                return view.findViewById(i11);
            }
            throw new IllegalStateException("Fragment " + Fragment.this + " does not have a view");
        }

        @Override // androidx.fragment.app.AbstractC2080r
        /* renamed from: d */
        public boolean mo9648d() {
            return Fragment.this.f7235J != null;
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$g */
    public class C2009g implements InterfaceC21967a {
        public C2009g() {
        }

        @Override // p632u0.InterfaceC21967a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActivityResultRegistry apply(Void r32) {
            Fragment fragment = Fragment.this;
            Object obj = fragment.f7276v;
            return obj instanceof InterfaceC0468e ? ((InterfaceC0468e) obj).mo1154x() : fragment.m9613p4().mo1154x();
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$h */
    public class C2010h extends AbstractC2012j {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC21967a f7293a;

        /* renamed from: b */
        public final /* synthetic */ AtomicReference f7294b;

        /* renamed from: c */
        public final /* synthetic */ AbstractC17618a f7295c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC0464a f7296d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2010h(InterfaceC21967a interfaceC21967a, AtomicReference atomicReference, AbstractC17618a abstractC17618a, InterfaceC0464a interfaceC0464a) {
            super(null);
            this.f7293a = interfaceC21967a;
            this.f7294b = atomicReference;
            this.f7295c = abstractC17618a;
            this.f7296d = interfaceC0464a;
        }

        @Override // androidx.fragment.app.Fragment.AbstractC2012j
        /* renamed from: a */
        public void mo9646a() {
            String strM9573c2 = Fragment.this.m9573c2();
            this.f7294b.set(((ActivityResultRegistry) this.f7293a.apply(null)).m1238i(strM9573c2, Fragment.this, this.f7295c, this.f7296d));
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$i */
    public static class C2011i {

        /* renamed from: a */
        public View f7298a;

        /* renamed from: b */
        public boolean f7299b;

        /* renamed from: c */
        public int f7300c;

        /* renamed from: d */
        public int f7301d;

        /* renamed from: e */
        public int f7302e;

        /* renamed from: f */
        public int f7303f;

        /* renamed from: g */
        public int f7304g;

        /* renamed from: h */
        public ArrayList f7305h;

        /* renamed from: i */
        public ArrayList f7306i;

        /* renamed from: j */
        public Object f7307j = null;

        /* renamed from: k */
        public Object f7308k;

        /* renamed from: l */
        public Object f7309l;

        /* renamed from: m */
        public Object f7310m;

        /* renamed from: n */
        public Object f7311n;

        /* renamed from: o */
        public Object f7312o;

        /* renamed from: p */
        public Boolean f7313p;

        /* renamed from: q */
        public Boolean f7314q;

        /* renamed from: r */
        public float f7315r;

        /* renamed from: s */
        public View f7316s;

        /* renamed from: t */
        public boolean f7317t;

        public C2011i() {
            Object obj = Fragment.f7225s0;
            this.f7308k = obj;
            this.f7309l = null;
            this.f7310m = obj;
            this.f7311n = null;
            this.f7312o = obj;
            this.f7315r = 1.0f;
            this.f7316s = null;
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$j */
    public static abstract class AbstractC2012j {
        public AbstractC2012j() {
        }

        /* renamed from: a */
        public abstract void mo9646a();

        public /* synthetic */ AbstractC2012j(RunnableC2004b runnableC2004b) {
            this();
        }
    }

    public Fragment() {
        this.f7250a = -1;
        this.f7256f = UUID.randomUUID().toString();
        this.f7259i = null;
        this.f7261k = null;
        this.f7277w = new C2063i0();
        this.f7232G = true;
        this.f7237L = true;
        this.f7240O = new RunnableC2004b();
        this.f7245V = Lifecycle.State.RESUMED;
        this.f7248Y = new C2141c0();
        this.f7268p0 = new AtomicInteger();
        this.f7270q0 = new ArrayList();
        this.f7272r0 = new C2005c();
        m9555V2();
    }

    /* renamed from: W1 */
    public static /* synthetic */ void m9500W1(Fragment fragment) {
        fragment.f7247X.m10085d(fragment.f7254d);
        fragment.f7254d = null;
    }

    /* renamed from: X2 */
    public static Fragment m9501X2(Context context, String str, Bundle bundle) {
        try {
            Fragment fragment = (Fragment) AbstractC2088u.m10108d(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return fragment;
            }
            bundle.setClassLoader(fragment.getClass().getClassLoader());
            fragment.m9642z4(bundle);
            return fragment;
        } catch (IllegalAccessException e11) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e11);
        } catch (java.lang.InstantiationException e12) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e12);
        } catch (NoSuchMethodException e13) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e13);
        } catch (InvocationTargetException e14) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e14);
        }
    }

    /* renamed from: A2 */
    public final FragmentManager m9502A2() {
        FragmentManager fragmentManager = this.f7275u;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    /* renamed from: A3 */
    public void mo9503A3(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.f7233H = true;
        AbstractC2090v abstractC2090v = this.f7276v;
        Activity activityM10109e = abstractC2090v == null ? null : abstractC2090v.m10109e();
        if (activityM10109e != null) {
            this.f7233H = false;
            m9641z3(activityM10109e, attributeSet, bundle);
        }
    }

    /* renamed from: A4 */
    public void m9504A4(View view) {
        m9567a2().f7316s = view;
    }

    /* renamed from: B2 */
    public boolean m9505B2() {
        C2011i c2011i = this.f7238M;
        if (c2011i == null) {
            return false;
        }
        return c2011i.f7299b;
    }

    /* renamed from: B3 */
    public void m9506B3(boolean z11) {
    }

    /* renamed from: B4 */
    public void m9507B4(boolean z11) {
        if (this.f7231F != z11) {
            this.f7231F = z11;
            if (!m9562Y2() || m9568a3()) {
                return;
            }
            this.f7276v.mo9667q();
        }
    }

    /* renamed from: C2 */
    public int m9508C2() {
        C2011i c2011i = this.f7238M;
        if (c2011i == null) {
            return 0;
        }
        return c2011i.f7302e;
    }

    /* renamed from: C3 */
    public boolean mo9509C3(MenuItem menuItem) {
        return false;
    }

    /* renamed from: C4 */
    public void m9510C4(int i11) {
        if (this.f7238M == null && i11 == 0) {
            return;
        }
        m9567a2();
        this.f7238M.f7304g = i11;
    }

    /* renamed from: D2 */
    public int m9511D2() {
        C2011i c2011i = this.f7238M;
        if (c2011i == null) {
            return 0;
        }
        return c2011i.f7303f;
    }

    /* renamed from: D3 */
    public void m9512D3(Menu menu) {
    }

    /* renamed from: D4 */
    public void m9513D4(boolean z11) {
        if (this.f7238M == null) {
            return;
        }
        m9567a2().f7299b = z11;
    }

    /* renamed from: E2 */
    public float m9514E2() {
        C2011i c2011i = this.f7238M;
        if (c2011i == null) {
            return 1.0f;
        }
        return c2011i.f7315r;
    }

    /* renamed from: E3 */
    public void mo9515E3() {
        this.f7233H = true;
    }

    /* renamed from: E4 */
    public void m9516E4(float f11) {
        m9567a2().f7315r = f11;
    }

    /* renamed from: F2 */
    public Object m9517F2() {
        C2011i c2011i = this.f7238M;
        if (c2011i == null) {
            return null;
        }
        Object obj = c2011i.f7310m;
        return obj == f7225s0 ? m9609o2() : obj;
    }

    /* renamed from: F3 */
    public void m9518F3(boolean z11) {
    }

    /* renamed from: F4 */
    public void m9519F4(ArrayList arrayList, ArrayList arrayList2) {
        m9567a2();
        C2011i c2011i = this.f7238M;
        c2011i.f7305h = arrayList;
        c2011i.f7306i = arrayList2;
    }

    /* renamed from: G2 */
    public final Resources m9520G2() {
        return m9619r4().getResources();
    }

    /* renamed from: G3 */
    public void m9521G3(Menu menu) {
    }

    /* renamed from: G4 */
    public boolean m9522G4(String str) {
        AbstractC2090v abstractC2090v = this.f7276v;
        if (abstractC2090v != null) {
            return abstractC2090v.mo9666n(str);
        }
        return false;
    }

    /* renamed from: H2 */
    public final boolean m9523H2() {
        FragmentStrictMode.m10092h(this);
        return this.f7229D;
    }

    /* renamed from: H3 */
    public void m9524H3(boolean z11) {
    }

    /* renamed from: H4 */
    public void mo9525H4(Intent intent) {
        mo9528I4(intent, null);
    }

    /* renamed from: I2 */
    public Object m9526I2() {
        C2011i c2011i = this.f7238M;
        if (c2011i == null) {
            return null;
        }
        Object obj = c2011i.f7308k;
        return obj == f7225s0 ? m9600l2() : obj;
    }

    /* renamed from: I3 */
    public void mo9527I3() {
        this.f7233H = true;
    }

    /* renamed from: I4 */
    public void mo9528I4(Intent intent, Bundle bundle) {
        AbstractC2090v abstractC2090v = this.f7276v;
        if (abstractC2090v != null) {
            abstractC2090v.m10114o(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    /* renamed from: J2 */
    public Object m9529J2() {
        C2011i c2011i = this.f7238M;
        if (c2011i == null) {
            return null;
        }
        return c2011i.f7311n;
    }

    /* renamed from: J3 */
    public void mo9530J3(Bundle bundle) {
    }

    /* renamed from: J4 */
    public void mo9531J4(Intent intent, int i11, Bundle bundle) {
        if (this.f7276v != null) {
            m9502A2().m9761c1(this, intent, i11, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    /* renamed from: K2 */
    public Object m9532K2() {
        C2011i c2011i = this.f7238M;
        if (c2011i == null) {
            return null;
        }
        Object obj = c2011i.f7312o;
        return obj == f7225s0 ? m9529J2() : obj;
    }

    /* renamed from: K3 */
    public void mo788K3() {
        this.f7233H = true;
    }

    /* renamed from: K4 */
    public void m9533K4(IntentSender intentSender, int i11, Intent intent, int i12, int i13, int i14, Bundle bundle) {
        if (this.f7276v == null) {
            throw new IllegalStateException("Fragment " + this + " not attached to Activity");
        }
        if (FragmentManager.m9674T0(2)) {
            toString();
            Objects.toString(intentSender);
            Objects.toString(intent);
            Objects.toString(bundle);
        }
        m9502A2().m9762d1(this, intentSender, i11, intent, i12, i13, i14, bundle);
    }

    /* renamed from: L2 */
    public ArrayList m9534L2() {
        ArrayList arrayList;
        C2011i c2011i = this.f7238M;
        return (c2011i == null || (arrayList = c2011i.f7305h) == null) ? new ArrayList() : arrayList;
    }

    /* renamed from: L3 */
    public void mo9535L3() {
        this.f7233H = true;
    }

    /* renamed from: L4 */
    public void m9536L4() {
        if (this.f7238M == null || !m9567a2().f7317t) {
            return;
        }
        if (this.f7276v == null) {
            m9567a2().f7317t = false;
        } else if (Looper.myLooper() != this.f7276v.m10112h().getLooper()) {
            this.f7276v.m10112h().postAtFrontOfQueue(new RunnableC2006d());
        } else {
            m9559X1(true);
        }
    }

    @Override // androidx.view.result.InterfaceC0465b
    /* renamed from: M0 */
    public final AbstractC0467d mo1131M0(AbstractC17618a abstractC17618a, InterfaceC0464a interfaceC0464a) {
        return m9605m4(abstractC17618a, new C2009g(), interfaceC0464a);
    }

    /* renamed from: M2 */
    public ArrayList m9537M2() {
        ArrayList arrayList;
        C2011i c2011i = this.f7238M;
        return (c2011i == null || (arrayList = c2011i.f7306i) == null) ? new ArrayList() : arrayList;
    }

    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle bundle) {
    }

    /* renamed from: N2 */
    public final String m9539N2(int i11) {
        return m9520G2().getString(i11);
    }

    /* renamed from: N3 */
    public void mo9540N3(Bundle bundle) {
        this.f7233H = true;
    }

    /* renamed from: O2 */
    public final String m9541O2(int i11, Object... objArr) {
        return m9520G2().getString(i11, objArr);
    }

    /* renamed from: O3 */
    public void m9542O3(Bundle bundle) {
        this.f7277w.m9766f1();
        this.f7250a = 3;
        this.f7233H = false;
        mo9592i3(bundle);
        if (this.f7233H) {
            m9633w4();
            this.f7277w.m9698D();
        } else {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    /* renamed from: P2 */
    public final String m9543P2() {
        return this.f7226A;
    }

    /* renamed from: P3 */
    public void m9544P3() {
        Iterator it = this.f7270q0.iterator();
        while (it.hasNext()) {
            ((AbstractC2012j) it.next()).mo9646a();
        }
        this.f7270q0.clear();
        this.f7277w.m9788p(this.f7276v, mo9561Y1(), this);
        this.f7250a = 0;
        this.f7233H = false;
        mo9601l3(this.f7276v.m10110f());
        if (this.f7233H) {
            this.f7275u.m9728N(this);
            this.f7277w.m9701E();
        } else {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    /* renamed from: Q2 */
    public final Fragment m9545Q2(boolean z11) {
        String str;
        if (z11) {
            FragmentStrictMode.m10093i(this);
        }
        Fragment fragment = this.f7258h;
        if (fragment != null) {
            return fragment;
        }
        FragmentManager fragmentManager = this.f7275u;
        if (fragmentManager == null || (str = this.f7259i) == null) {
            return null;
        }
        return fragmentManager.m9781m0(str);
    }

    /* renamed from: Q3 */
    public void m9546Q3(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    /* renamed from: R2 */
    public boolean m9547R2() {
        return this.f7237L;
    }

    /* renamed from: R3 */
    public boolean m9548R3(MenuItem menuItem) {
        if (this.f7227B) {
            return false;
        }
        if (m9607n3(menuItem)) {
            return true;
        }
        return this.f7277w.m9707G(menuItem);
    }

    /* renamed from: S2 */
    public View m9549S2() {
        return this.f7235J;
    }

    /* renamed from: S3 */
    public void m9550S3(Bundle bundle) {
        this.f7277w.m9766f1();
        this.f7250a = 1;
        this.f7233H = false;
        this.f7246W.mo10257a(new InterfaceC2172s() { // from class: androidx.fragment.app.Fragment.6
            @Override // androidx.view.InterfaceC2172s
            /* renamed from: g */
            public void mo1155g(InterfaceC2178v interfaceC2178v, Lifecycle.Event event) {
                View view;
                if (event != Lifecycle.Event.ON_STOP || (view = Fragment.this.f7235J) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
            }
        });
        mo791o3(bundle);
        this.f7243R = true;
        if (this.f7233H) {
            this.f7246W.m10431i(Lifecycle.Event.ON_CREATE);
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onCreate()");
    }

    /* renamed from: T2 */
    public InterfaceC2178v m9551T2() {
        C2083s0 c2083s0 = this.f7247X;
        if (c2083s0 != null) {
            return c2083s0;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner for " + this + " when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    /* renamed from: T3 */
    public boolean m9552T3(Menu menu, MenuInflater menuInflater) {
        boolean z11 = false;
        if (this.f7227B) {
            return false;
        }
        if (this.f7231F && this.f7232G) {
            mo9618r3(menu, menuInflater);
            z11 = true;
        }
        return this.f7277w.m9713I(menu, menuInflater) | z11;
    }

    @Override // androidx.view.InterfaceC2178v
    /* renamed from: U1 */
    public Lifecycle mo1133U1() {
        return this.f7246W;
    }

    /* renamed from: U2 */
    public LiveData m9553U2() {
        return this.f7248Y;
    }

    /* renamed from: U3 */
    public void mo9554U3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f7277w.m9766f1();
        this.f7273s = true;
        this.f7247X = new C2083s0(this, mo1134W(), new Runnable() { // from class: androidx.fragment.app.l
            @Override // java.lang.Runnable
            public final void run() {
                Fragment.m9500W1(this.f7511a);
            }
        });
        View viewMo9621s3 = mo9621s3(layoutInflater, viewGroup, bundle);
        this.f7235J = viewMo9621s3;
        if (viewMo9621s3 == null) {
            if (this.f7247X.m10084c()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.f7247X = null;
            return;
        }
        this.f7247X.m10083b();
        if (FragmentManager.m9674T0(3)) {
            Objects.toString(this.f7235J);
            toString();
        }
        AbstractC2181w0.m10426a(this.f7235J, this.f7247X);
        ViewTreeViewModelStoreOwner.m10312b(this.f7235J, this.f7247X);
        AbstractC2771f.m13087a(this.f7235J, this.f7247X);
        this.f7248Y.mo10283o(this.f7247X);
    }

    /* renamed from: V2 */
    public final void m9555V2() {
        this.f7246W = new C2182x(this);
        this.f7253c0 = C2769d.m13081a(this);
        this.f7249Z = null;
        if (this.f7270q0.contains(this.f7272r0)) {
            return;
        }
        m9608n4(this.f7272r0);
    }

    /* renamed from: V3 */
    public void m9556V3() {
        this.f7277w.m9716J();
        this.f7246W.m10431i(Lifecycle.Event.ON_DESTROY);
        this.f7250a = 0;
        this.f7233H = false;
        this.f7243R = false;
        mo9624t3();
        if (this.f7233H) {
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onDestroy()");
    }

    @Override // androidx.view.InterfaceC2179v0
    /* renamed from: W */
    public C2177u0 mo1134W() {
        if (this.f7275u == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (m9634x2() != Lifecycle.State.INITIALIZED.ordinal()) {
            return this.f7275u.m9731O0(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    /* renamed from: W2 */
    public void m9557W2() {
        m9555V2();
        this.f7244S = this.f7256f;
        this.f7256f = UUID.randomUUID().toString();
        this.f7263l = false;
        this.f7264m = false;
        this.f7267p = false;
        this.f7269q = false;
        this.f7271r = false;
        this.f7274t = 0;
        this.f7275u = null;
        this.f7277w = new C2063i0();
        this.f7276v = null;
        this.f7279y = 0;
        this.f7280z = 0;
        this.f7226A = null;
        this.f7227B = false;
        this.f7228C = false;
    }

    /* renamed from: W3 */
    public void m9558W3() {
        this.f7277w.m9719K();
        if (this.f7235J != null && this.f7247X.mo1133U1().mo10258b().isAtLeast(Lifecycle.State.CREATED)) {
            this.f7247X.m10082a(Lifecycle.Event.ON_DESTROY);
        }
        this.f7250a = 1;
        this.f7233H = false;
        mo792v3();
        if (this.f7233H) {
            AbstractC20352a.m65144b(this).mo65148e();
            this.f7273s = false;
        } else {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onDestroyView()");
        }
    }

    /* renamed from: X1 */
    public void m9559X1(boolean z11) {
        ViewGroup viewGroup;
        FragmentManager fragmentManager;
        C2011i c2011i = this.f7238M;
        if (c2011i != null) {
            c2011i.f7317t = false;
        }
        if (this.f7235J == null || (viewGroup = this.f7234I) == null || (fragmentManager = this.f7275u) == null) {
            return;
        }
        SpecialEffectsController specialEffectsControllerM9866u = SpecialEffectsController.m9866u(viewGroup, fragmentManager);
        specialEffectsControllerM9866u.m9886x();
        if (z11) {
            this.f7276v.m10112h().post(new RunnableC2007e(specialEffectsControllerM9866u));
        } else {
            specialEffectsControllerM9866u.m9878n();
        }
        Handler handler = this.f7239N;
        if (handler != null) {
            handler.removeCallbacks(this.f7240O);
            this.f7239N = null;
        }
    }

    /* renamed from: X3 */
    public void m9560X3() {
        this.f7250a = -1;
        this.f7233H = false;
        mo9632w3();
        this.f7242Q = null;
        if (this.f7233H) {
            if (this.f7277w.m9742S0()) {
                return;
            }
            this.f7277w.m9716J();
            this.f7277w = new C2063i0();
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onDetach()");
    }

    /* renamed from: Y1 */
    public AbstractC2080r mo9561Y1() {
        return new C2008f();
    }

    /* renamed from: Y2 */
    public final boolean m9562Y2() {
        return this.f7276v != null && this.f7263l;
    }

    /* renamed from: Y3 */
    public LayoutInflater m9563Y3(Bundle bundle) {
        LayoutInflater layoutInflaterMo9635x3 = mo9635x3(bundle);
        this.f7242Q = layoutInflaterMo9635x3;
        return layoutInflaterMo9635x3;
    }

    /* renamed from: Z1 */
    public void mo9564Z1(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f7279y));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f7280z));
        printWriter.print(" mTag=");
        printWriter.println(this.f7226A);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f7250a);
        printWriter.print(" mWho=");
        printWriter.print(this.f7256f);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f7274t);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f7263l);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f7264m);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f7267p);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f7269q);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f7227B);
        printWriter.print(" mDetached=");
        printWriter.print(this.f7228C);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f7232G);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.f7231F);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f7229D);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f7237L);
        if (this.f7275u != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f7275u);
        }
        if (this.f7276v != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f7276v);
        }
        if (this.f7278x != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f7278x);
        }
        if (this.f7257g != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f7257g);
        }
        if (this.f7251b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f7251b);
        }
        if (this.f7252c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f7252c);
        }
        if (this.f7254d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f7254d);
        }
        Fragment fragmentM9545Q2 = m9545Q2(false);
        if (fragmentM9545Q2 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(fragmentM9545Q2);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f7260j);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(m9505B2());
        if (m9597k2() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(m9597k2());
        }
        if (m9606n2() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(m9606n2());
        }
        if (m9508C2() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(m9508C2());
        }
        if (m9511D2() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(m9511D2());
        }
        if (this.f7234I != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f7234I);
        }
        if (this.f7235J != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f7235J);
        }
        if (m9585g2() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(m9585g2());
        }
        if (m9594j2() != null) {
            AbstractC20352a.m65144b(this).mo65145a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f7277w + StringUtils.PROCESS_POSTFIX_DELIMITER);
        this.f7277w.m9760c0(str + "  ", fileDescriptor, printWriter, strArr);
    }

    /* renamed from: Z2 */
    public final boolean m9565Z2() {
        return this.f7228C;
    }

    /* renamed from: Z3 */
    public void m9566Z3() {
        onLowMemory();
    }

    /* renamed from: a2 */
    public final C2011i m9567a2() {
        if (this.f7238M == null) {
            this.f7238M = new C2011i();
        }
        return this.f7238M;
    }

    /* renamed from: a3 */
    public final boolean m9568a3() {
        if (this.f7227B) {
            return true;
        }
        FragmentManager fragmentManager = this.f7275u;
        return fragmentManager != null && fragmentManager.m9749W0(this.f7278x);
    }

    /* renamed from: a4 */
    public void m9569a4(boolean z11) {
        m9506B3(z11);
    }

    @Override // androidx.view.InterfaceC2164o
    /* renamed from: b1 */
    public C2169q0.b mo1136b1() {
        Application application;
        if (this.f7275u == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.f7249Z == null) {
            Context applicationContext = m9619r4().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && FragmentManager.m9674T0(3)) {
                Objects.toString(m9619r4().getApplicationContext());
            }
            this.f7249Z = new C2159l0(application, this, m9588h2());
        }
        return this.f7249Z;
    }

    /* renamed from: b2 */
    public Fragment m9570b2(String str) {
        return str.equals(this.f7256f) ? this : this.f7277w.m9795r0(str);
    }

    /* renamed from: b3 */
    public final boolean m9571b3() {
        return this.f7274t > 0;
    }

    /* renamed from: b4 */
    public boolean m9572b4(MenuItem menuItem) {
        if (this.f7227B) {
            return false;
        }
        if (this.f7231F && this.f7232G && mo9509C3(menuItem)) {
            return true;
        }
        return this.f7277w.m9733P(menuItem);
    }

    @Override // androidx.view.InterfaceC2164o
    /* renamed from: c1 */
    public AbstractC20042a mo1137c1() {
        Application application;
        Context applicationContext = m9619r4().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && FragmentManager.m9674T0(3)) {
            Objects.toString(m9619r4().getApplicationContext());
        }
        C20045d c20045d = new C20045d();
        if (application != null) {
            c20045d.m64330c(C2169q0.a.f7867g, application);
        }
        c20045d.m64330c(SavedStateHandleSupport.f7770a, this);
        c20045d.m64330c(SavedStateHandleSupport.f7771b, this);
        if (m9588h2() != null) {
            c20045d.m64330c(SavedStateHandleSupport.f7772c, m9588h2());
        }
        return c20045d;
    }

    /* renamed from: c2 */
    public String m9573c2() {
        return "fragment_" + this.f7256f + "_rq#" + this.f7268p0.getAndIncrement();
    }

    /* renamed from: c3 */
    public final boolean m9574c3() {
        if (!this.f7232G) {
            return false;
        }
        FragmentManager fragmentManager = this.f7275u;
        return fragmentManager == null || fragmentManager.m9751X0(this.f7278x);
    }

    /* renamed from: c4 */
    public void m9575c4(Menu menu) {
        if (this.f7227B) {
            return;
        }
        if (this.f7231F && this.f7232G) {
            m9512D3(menu);
        }
        this.f7277w.m9736Q(menu);
    }

    /* renamed from: d2 */
    public final FragmentActivity m9576d2() {
        AbstractC2090v abstractC2090v = this.f7276v;
        if (abstractC2090v == null) {
            return null;
        }
        return (FragmentActivity) abstractC2090v.m10109e();
    }

    /* renamed from: d3 */
    public boolean m9577d3() {
        C2011i c2011i = this.f7238M;
        if (c2011i == null) {
            return false;
        }
        return c2011i.f7317t;
    }

    /* renamed from: d4 */
    public void m9578d4() {
        this.f7277w.m9741S();
        if (this.f7235J != null) {
            this.f7247X.m10082a(Lifecycle.Event.ON_PAUSE);
        }
        this.f7246W.m10431i(Lifecycle.Event.ON_PAUSE);
        this.f7250a = 6;
        this.f7233H = false;
        mo9515E3();
        if (this.f7233H) {
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onPause()");
    }

    @Override // androidx.view.InterfaceC2770e
    /* renamed from: e0 */
    public final C2768c mo1138e0() {
        return this.f7253c0.m13082b();
    }

    /* renamed from: e2 */
    public boolean m9579e2() {
        Boolean bool;
        C2011i c2011i = this.f7238M;
        if (c2011i == null || (bool = c2011i.f7314q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* renamed from: e3 */
    public final boolean m9580e3() {
        return this.f7264m;
    }

    /* renamed from: e4 */
    public void m9581e4(boolean z11) {
        m9518F3(z11);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* renamed from: f2 */
    public boolean m9582f2() {
        Boolean bool;
        C2011i c2011i = this.f7238M;
        if (c2011i == null || (bool = c2011i.f7313p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* renamed from: f3 */
    public final boolean m9583f3() {
        FragmentManager fragmentManager = this.f7275u;
        if (fragmentManager == null) {
            return false;
        }
        return fragmentManager.m9757a1();
    }

    /* renamed from: f4 */
    public boolean m9584f4(Menu menu) {
        boolean z11 = false;
        if (this.f7227B) {
            return false;
        }
        if (this.f7231F && this.f7232G) {
            m9521G3(menu);
            z11 = true;
        }
        return this.f7277w.m9744U(menu) | z11;
    }

    /* renamed from: g2 */
    public View m9585g2() {
        C2011i c2011i = this.f7238M;
        if (c2011i == null) {
            return null;
        }
        return c2011i.f7298a;
    }

    /* renamed from: g3 */
    public final boolean m9586g3() {
        View view;
        return (!m9562Y2() || m9568a3() || (view = this.f7235J) == null || view.getWindowToken() == null || this.f7235J.getVisibility() != 0) ? false : true;
    }

    /* renamed from: g4 */
    public void m9587g4() {
        boolean zM9753Y0 = this.f7275u.m9753Y0(this);
        Boolean bool = this.f7261k;
        if (bool == null || bool.booleanValue() != zM9753Y0) {
            this.f7261k = Boolean.valueOf(zM9753Y0);
            m9524H3(zM9753Y0);
            this.f7277w.m9746V();
        }
    }

    /* renamed from: h2 */
    public final Bundle m9588h2() {
        return this.f7257g;
    }

    /* renamed from: h3 */
    public void m9589h3() {
        this.f7277w.m9766f1();
    }

    /* renamed from: h4 */
    public void m9590h4() {
        this.f7277w.m9766f1();
        this.f7277w.m9769h0(true);
        this.f7250a = 7;
        this.f7233H = false;
        mo9527I3();
        if (!this.f7233H) {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onResume()");
        }
        C2182x c2182x = this.f7246W;
        Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
        c2182x.m10431i(event);
        if (this.f7235J != null) {
            this.f7247X.m10082a(event);
        }
        this.f7277w.m9748W();
    }

    public final int hashCode() {
        return super.hashCode();
    }

    /* renamed from: i2 */
    public final FragmentManager m9591i2() {
        if (this.f7276v != null) {
            return this.f7277w;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) {
        this.f7233H = true;
    }

    /* renamed from: i4 */
    public void m9593i4(Bundle bundle) {
        mo9530J3(bundle);
    }

    /* renamed from: j2 */
    public Context m9594j2() {
        AbstractC2090v abstractC2090v = this.f7276v;
        if (abstractC2090v == null) {
            return null;
        }
        return abstractC2090v.m10110f();
    }

    /* renamed from: j3 */
    public void mo9595j3(int i11, int i12, Intent intent) {
        if (FragmentManager.m9674T0(2)) {
            toString();
            Objects.toString(intent);
        }
    }

    /* renamed from: j4 */
    public void m9596j4() {
        this.f7277w.m9766f1();
        this.f7277w.m9769h0(true);
        this.f7250a = 5;
        this.f7233H = false;
        mo788K3();
        if (!this.f7233H) {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onStart()");
        }
        C2182x c2182x = this.f7246W;
        Lifecycle.Event event = Lifecycle.Event.ON_START;
        c2182x.m10431i(event);
        if (this.f7235J != null) {
            this.f7247X.m10082a(event);
        }
        this.f7277w.m9750X();
    }

    /* renamed from: k2 */
    public int m9597k2() {
        C2011i c2011i = this.f7238M;
        if (c2011i == null) {
            return 0;
        }
        return c2011i.f7300c;
    }

    /* renamed from: k3 */
    public void mo9598k3(Activity activity) {
        this.f7233H = true;
    }

    /* renamed from: k4 */
    public void m9599k4() {
        this.f7277w.m9754Z();
        if (this.f7235J != null) {
            this.f7247X.m10082a(Lifecycle.Event.ON_STOP);
        }
        this.f7246W.m10431i(Lifecycle.Event.ON_STOP);
        this.f7250a = 4;
        this.f7233H = false;
        mo9535L3();
        if (this.f7233H) {
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onStop()");
    }

    /* renamed from: l2 */
    public Object m9600l2() {
        C2011i c2011i = this.f7238M;
        if (c2011i == null) {
            return null;
        }
        return c2011i.f7307j;
    }

    /* renamed from: l3 */
    public void mo9601l3(Context context) {
        this.f7233H = true;
        AbstractC2090v abstractC2090v = this.f7276v;
        Activity activityM10109e = abstractC2090v == null ? null : abstractC2090v.m10109e();
        if (activityM10109e != null) {
            this.f7233H = false;
            mo9598k3(activityM10109e);
        }
    }

    /* renamed from: l4 */
    public void m9602l4() {
        Bundle bundle = this.f7251b;
        mo9538M3(this.f7235J, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.f7277w.m9756a0();
    }

    /* renamed from: m2 */
    public AbstractC1551y m9603m2() {
        C2011i c2011i = this.f7238M;
        if (c2011i == null) {
            return null;
        }
        c2011i.getClass();
        return null;
    }

    /* renamed from: m3 */
    public void m9604m3(Fragment fragment) {
    }

    /* renamed from: m4 */
    public final AbstractC0467d m9605m4(AbstractC17618a abstractC17618a, InterfaceC21967a interfaceC21967a, InterfaceC0464a interfaceC0464a) {
        if (this.f7250a <= 1) {
            AtomicReference atomicReference = new AtomicReference();
            m9608n4(new C2010h(interfaceC21967a, atomicReference, abstractC17618a, interfaceC0464a));
            return new C2003a(atomicReference, abstractC17618a);
        }
        throw new IllegalStateException("Fragment " + this + " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
    }

    /* renamed from: n2 */
    public int m9606n2() {
        C2011i c2011i = this.f7238M;
        if (c2011i == null) {
            return 0;
        }
        return c2011i.f7301d;
    }

    /* renamed from: n3 */
    public boolean m9607n3(MenuItem menuItem) {
        return false;
    }

    /* renamed from: n4 */
    public final void m9608n4(AbstractC2012j abstractC2012j) {
        if (this.f7250a >= 0) {
            abstractC2012j.mo9646a();
        } else {
            this.f7270q0.add(abstractC2012j);
        }
    }

    /* renamed from: o2 */
    public Object m9609o2() {
        C2011i c2011i = this.f7238M;
        if (c2011i == null) {
            return null;
        }
        return c2011i.f7309l;
    }

    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        this.f7233H = true;
        m9630v4();
        if (this.f7277w.m9755Z0(1)) {
            return;
        }
        this.f7277w.m9710H();
    }

    /* renamed from: o4 */
    public final void m9610o4(String[] strArr, int i11) {
        if (this.f7276v != null) {
            m9502A2().m9759b1(this, strArr, i11);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f7233H = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        m9613p4().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f7233H = true;
    }

    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
    }

    /* renamed from: p2 */
    public AbstractC1551y m9611p2() {
        C2011i c2011i = this.f7238M;
        if (c2011i == null) {
            return null;
        }
        c2011i.getClass();
        return null;
    }

    /* renamed from: p3 */
    public Animation mo9612p3(int i11, boolean z11, int i12) {
        return null;
    }

    /* renamed from: p4 */
    public final FragmentActivity m9613p4() {
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        if (fragmentActivityM9576d2 != null) {
            return fragmentActivityM9576d2;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    /* renamed from: q2 */
    public View m9614q2() {
        C2011i c2011i = this.f7238M;
        if (c2011i == null) {
            return null;
        }
        return c2011i.f7316s;
    }

    /* renamed from: q3 */
    public Animator m9615q3(int i11, boolean z11, int i12) {
        return null;
    }

    /* renamed from: q4 */
    public final Bundle m9616q4() {
        Bundle bundleM9588h2 = m9588h2();
        if (bundleM9588h2 != null) {
            return bundleM9588h2;
        }
        throw new IllegalStateException("Fragment " + this + " does not have any arguments.");
    }

    /* renamed from: r2 */
    public final FragmentManager m9617r2() {
        return this.f7275u;
    }

    /* renamed from: r3 */
    public void mo9618r3(Menu menu, MenuInflater menuInflater) {
    }

    /* renamed from: r4 */
    public final Context m9619r4() {
        Context contextM9594j2 = m9594j2();
        if (contextM9594j2 != null) {
            return contextM9594j2;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    /* renamed from: s2 */
    public final Object m9620s2() {
        AbstractC2090v abstractC2090v = this.f7276v;
        if (abstractC2090v == null) {
            return null;
        }
        return abstractC2090v.mo9664j();
    }

    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i11 = this.f7262k0;
        if (i11 != 0) {
            return layoutInflater.inflate(i11, viewGroup, false);
        }
        return null;
    }

    /* renamed from: s4 */
    public final FragmentManager m9622s4() {
        return m9502A2();
    }

    public void startActivityForResult(Intent intent, int i11) {
        mo9531J4(intent, i11, null);
    }

    /* renamed from: t2 */
    public final int m9623t2() {
        return this.f7279y;
    }

    /* renamed from: t3 */
    public void mo9624t3() {
        this.f7233H = true;
    }

    /* renamed from: t4 */
    public final Fragment m9625t4() {
        Fragment fragmentM9640z2 = m9640z2();
        if (fragmentM9640z2 != null) {
            return fragmentM9640z2;
        }
        if (m9594j2() == null) {
            throw new IllegalStateException("Fragment " + this + " is not attached to any Fragment or host");
        }
        throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + m9594j2());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("}");
        sb2.append(" (");
        sb2.append(this.f7256f);
        if (this.f7279y != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f7279y));
        }
        if (this.f7226A != null) {
            sb2.append(" tag=");
            sb2.append(this.f7226A);
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: u2 */
    public final LayoutInflater m9626u2() {
        LayoutInflater layoutInflater = this.f7242Q;
        return layoutInflater == null ? m9563Y3(null) : layoutInflater;
    }

    /* renamed from: u3 */
    public void m9627u3() {
    }

    /* renamed from: u4 */
    public final View m9628u4() {
        View viewM9549S2 = m9549S2();
        if (viewM9549S2 != null) {
            return viewM9549S2;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    /* renamed from: v2 */
    public LayoutInflater m9629v2(Bundle bundle) {
        AbstractC2090v abstractC2090v = this.f7276v;
        if (abstractC2090v == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterMo9665k = abstractC2090v.mo9665k();
        AbstractC1680h.m7610a(layoutInflaterMo9665k, this.f7277w.m9711H0());
        return layoutInflaterMo9665k;
    }

    /* renamed from: v3 */
    public void mo792v3() {
        this.f7233H = true;
    }

    /* renamed from: v4 */
    public void m9630v4() {
        Bundle bundle;
        Bundle bundle2 = this.f7251b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.f7277w.m9692A1(bundle);
        this.f7277w.m9710H();
    }

    /* renamed from: w2 */
    public AbstractC20352a m9631w2() {
        return AbstractC20352a.m65144b(this);
    }

    /* renamed from: w3 */
    public void mo9632w3() {
        this.f7233H = true;
    }

    /* renamed from: w4 */
    public final void m9633w4() {
        if (FragmentManager.m9674T0(3)) {
            toString();
        }
        if (this.f7235J != null) {
            Bundle bundle = this.f7251b;
            m9636x4(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        }
        this.f7251b = null;
    }

    /* renamed from: x2 */
    public final int m9634x2() {
        Lifecycle.State state = this.f7245V;
        return (state == Lifecycle.State.INITIALIZED || this.f7278x == null) ? state.ordinal() : Math.min(state.ordinal(), this.f7278x.m9634x2());
    }

    /* renamed from: x3 */
    public LayoutInflater mo9635x3(Bundle bundle) {
        return m9629v2(bundle);
    }

    /* renamed from: x4 */
    public final void m9636x4(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.f7252c;
        if (sparseArray != null) {
            this.f7235J.restoreHierarchyState(sparseArray);
            this.f7252c = null;
        }
        this.f7233H = false;
        mo9540N3(bundle);
        if (this.f7233H) {
            if (this.f7235J != null) {
                this.f7247X.m10082a(Lifecycle.Event.ON_CREATE);
            }
        } else {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    /* renamed from: y2 */
    public int m9637y2() {
        C2011i c2011i = this.f7238M;
        if (c2011i == null) {
            return 0;
        }
        return c2011i.f7304g;
    }

    /* renamed from: y3 */
    public void mo9638y3(boolean z11) {
    }

    /* renamed from: y4 */
    public void m9639y4(int i11, int i12, int i13, int i14) {
        if (this.f7238M == null && i11 == 0 && i12 == 0 && i13 == 0 && i14 == 0) {
            return;
        }
        m9567a2().f7300c = i11;
        m9567a2().f7301d = i12;
        m9567a2().f7302e = i13;
        m9567a2().f7303f = i14;
    }

    /* renamed from: z2 */
    public final Fragment m9640z2() {
        return this.f7278x;
    }

    /* renamed from: z3 */
    public void m9641z3(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.f7233H = true;
    }

    /* renamed from: z4 */
    public void m9642z4(Bundle bundle) {
        if (this.f7275u != null && m9583f3()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f7257g = bundle;
    }

    public Fragment(int i11) {
        this();
        this.f7262k0 = i11;
    }
}
