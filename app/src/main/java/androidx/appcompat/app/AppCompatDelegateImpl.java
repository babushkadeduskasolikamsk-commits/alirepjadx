package androidx.appcompat.app;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.C0543b;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.view.menu.InterfaceC0549h;
import androidx.appcompat.view.menu.InterfaceC0550i;
import androidx.appcompat.widget.AbstractC0685z0;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C0646g;
import androidx.appcompat.widget.C0663o0;
import androidx.appcompat.widget.C0683y0;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.InterfaceC0672t;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.collection.C1390g0;
import androidx.core.app.AbstractC1536j;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.AbstractC1576a;
import androidx.core.os.C1591i;
import androidx.core.util.AbstractC1609d;
import androidx.core.view.AbstractC1678g;
import androidx.core.view.AbstractC1680h;
import androidx.core.view.AbstractC1687k0;
import androidx.core.view.C1683i0;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.AbstractC1731h;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Locale;
import kotlin.time.DurationKt;
import org.xmlpull.v1.XmlPullParser;
import p315j$.util.Objects;
import p378l0.AbstractC18815a;
import p378l0.AbstractC18817c;
import p378l0.AbstractC18820f;
import p378l0.AbstractC18821g;
import p378l0.AbstractC18823i;
import p378l0.AbstractC18824j;
import p404m0.AbstractC19008a;
import p503q0.AbstractC20332b;
import p503q0.AbstractWindowCallbackC20339i;
import p503q0.C20334d;
import p503q0.C20335e;
import p503q0.C20336f;
import p503q0.C20337g;

/* loaded from: classes.dex */
public class AppCompatDelegateImpl extends AppCompatDelegate implements C0545d.a, LayoutInflater.Factory2 {

    /* renamed from: A */
    public boolean f1396A;

    /* renamed from: B */
    public ViewGroup f1397B;

    /* renamed from: C */
    public TextView f1398C;

    /* renamed from: D */
    public View f1399D;

    /* renamed from: E */
    public boolean f1400E;

    /* renamed from: F */
    public boolean f1401F;

    /* renamed from: G */
    public boolean f1402G;

    /* renamed from: H */
    public boolean f1403H;

    /* renamed from: I */
    public boolean f1404I;

    /* renamed from: J */
    public boolean f1405J;

    /* renamed from: K */
    public boolean f1406K;

    /* renamed from: L */
    public boolean f1407L;

    /* renamed from: M */
    public PanelFeatureState[] f1408M;

    /* renamed from: N */
    public PanelFeatureState f1409N;

    /* renamed from: O */
    public boolean f1410O;

    /* renamed from: P */
    public boolean f1411P;

    /* renamed from: Q */
    public boolean f1412Q;

    /* renamed from: R */
    public boolean f1413R;

    /* renamed from: S */
    public Configuration f1414S;

    /* renamed from: V */
    public int f1415V;

    /* renamed from: W */
    public int f1416W;

    /* renamed from: X */
    public int f1417X;

    /* renamed from: Y */
    public boolean f1418Y;

    /* renamed from: Z */
    public AbstractC0509o f1419Z;

    /* renamed from: c0 */
    public AbstractC0509o f1420c0;

    /* renamed from: j */
    public final Object f1421j;

    /* renamed from: k */
    public final Context f1422k;

    /* renamed from: k0 */
    public boolean f1423k0;

    /* renamed from: l */
    public Window f1424l;

    /* renamed from: m */
    public C0507m f1425m;

    /* renamed from: n */
    public final InterfaceC0517d f1426n;

    /* renamed from: o */
    public ActionBar f1427o;

    /* renamed from: p */
    public MenuInflater f1428p;

    /* renamed from: p0 */
    public int f1429p0;

    /* renamed from: q */
    public CharSequence f1430q;

    /* renamed from: q0 */
    public final Runnable f1431q0;

    /* renamed from: r */
    public InterfaceC0672t f1432r;

    /* renamed from: r0 */
    public boolean f1433r0;

    /* renamed from: s */
    public C0501g f1434s;

    /* renamed from: s0 */
    public Rect f1435s0;

    /* renamed from: t */
    public C0512r f1436t;

    /* renamed from: t0 */
    public Rect f1437t0;

    /* renamed from: u */
    public AbstractC20332b f1438u;

    /* renamed from: u0 */
    public C0528o f1439u0;

    /* renamed from: v */
    public ActionBarContextView f1440v;

    /* renamed from: v0 */
    public C0529p f1441v0;

    /* renamed from: w */
    public PopupWindow f1442w;

    /* renamed from: w0 */
    public OnBackInvokedDispatcher f1443w0;

    /* renamed from: x */
    public Runnable f1444x;

    /* renamed from: x0 */
    public OnBackInvokedCallback f1445x0;

    /* renamed from: y */
    public C1683i0 f1446y;

    /* renamed from: z */
    public boolean f1447z;

    /* renamed from: y0 */
    public static final C1390g0 f1394y0 = new C1390g0();

    /* renamed from: z0 */
    public static final boolean f1395z0 = false;

    /* renamed from: A0 */
    public static final int[] f1392A0 = {R.attr.windowBackground};

    /* renamed from: B0 */
    public static final boolean f1393B0 = !"robolectric".equals(Build.FINGERPRINT);

    public static final class PanelFeatureState {

        /* renamed from: a */
        public int f1448a;

        /* renamed from: b */
        public int f1449b;

        /* renamed from: c */
        public int f1450c;

        /* renamed from: d */
        public int f1451d;

        /* renamed from: e */
        public int f1452e;

        /* renamed from: f */
        public int f1453f;

        /* renamed from: g */
        public ViewGroup f1454g;

        /* renamed from: h */
        public View f1455h;

        /* renamed from: i */
        public View f1456i;

        /* renamed from: j */
        public C0545d f1457j;

        /* renamed from: k */
        public C0543b f1458k;

        /* renamed from: l */
        public Context f1459l;

        /* renamed from: m */
        public boolean f1460m;

        /* renamed from: n */
        public boolean f1461n;

        /* renamed from: o */
        public boolean f1462o;

        /* renamed from: p */
        public boolean f1463p;

        /* renamed from: q */
        public boolean f1464q = false;

        /* renamed from: r */
        public boolean f1465r;

        /* renamed from: s */
        public Bundle f1466s;

        @SuppressLint({"BanParcelableUsage"})
        /* loaded from: classes3.dex */
        public static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new C0494a();

            /* renamed from: a */
            public int f1467a;

            /* renamed from: b */
            public boolean f1468b;

            /* renamed from: c */
            public Bundle f1469c;

            /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState$a */
            public class C0494a implements Parcelable.ClassLoaderCreator {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.m1468a(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.m1468a(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i11) {
                    return new SavedState[i11];
                }
            }

            /* renamed from: a */
            public static SavedState m1468a(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.f1467a = parcel.readInt();
                boolean z11 = parcel.readInt() == 1;
                savedState.f1468b = z11;
                if (z11) {
                    savedState.f1469c = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i11) {
                parcel.writeInt(this.f1467a);
                parcel.writeInt(this.f1468b ? 1 : 0);
                if (this.f1468b) {
                    parcel.writeBundle(this.f1469c);
                }
            }
        }

        public PanelFeatureState(int i11) {
            this.f1448a = i11;
        }

        /* renamed from: a */
        public InterfaceC0550i m1464a(InterfaceC0549h.a aVar) {
            if (this.f1457j == null) {
                return null;
            }
            if (this.f1458k == null) {
                C0543b c0543b = new C0543b(this.f1459l, AbstractC18821g.f54612l);
                this.f1458k = c0543b;
                c0543b.mo1650e(aVar);
                this.f1457j.m1727b(this.f1458k);
            }
            return this.f1458k.m1689d(this.f1454g);
        }

        /* renamed from: b */
        public boolean m1465b() {
            if (this.f1455h == null) {
                return false;
            }
            return this.f1456i != null || this.f1458k.m1688b().getCount() > 0;
        }

        /* renamed from: c */
        public void m1466c(C0545d c0545d) {
            C0543b c0543b;
            C0545d c0545d2 = this.f1457j;
            if (c0545d == c0545d2) {
                return;
            }
            if (c0545d2 != null) {
                c0545d2.m1716R(this.f1458k);
            }
            this.f1457j = c0545d;
            if (c0545d == null || (c0543b = this.f1458k) == null) {
                return;
            }
            c0545d.m1727b(c0543b);
        }

        /* renamed from: d */
        public void m1467d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(AbstractC18815a.f54460a, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 != 0) {
                themeNewTheme.applyStyle(i11, true);
            }
            themeNewTheme.resolveAttribute(AbstractC18815a.f54450E, typedValue, true);
            int i12 = typedValue.resourceId;
            if (i12 != 0) {
                themeNewTheme.applyStyle(i12, true);
            } else {
                themeNewTheme.applyStyle(AbstractC18823i.f54641d, true);
            }
            C20334d c20334d = new C20334d(context, 0);
            c20334d.getTheme().setTo(themeNewTheme);
            this.f1459l = c20334d;
            TypedArray typedArrayObtainStyledAttributes = c20334d.obtainStyledAttributes(AbstractC18824j.f54645A0);
            this.f1449b = typedArrayObtainStyledAttributes.getResourceId(AbstractC18824j.f54660D0, 0);
            this.f1453f = typedArrayObtainStyledAttributes.getResourceId(AbstractC18824j.f54655C0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$a */
    public class RunnableC0495a implements Runnable {
        public RunnableC0495a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.f1429p0 & 1) != 0) {
                appCompatDelegateImpl.m1445g0(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.f1429p0 & 4096) != 0) {
                appCompatDelegateImpl2.m1445g0(108);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.f1423k0 = false;
            appCompatDelegateImpl3.f1429p0 = 0;
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$b */
    public class C0496b implements InterfaceC1706u {
        public C0496b() {
        }

        @Override // androidx.core.view.InterfaceC1706u
        /* renamed from: x0 */
        public WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            int iM7466l = windowInsetsCompat.m7466l();
            int iM1441d1 = AppCompatDelegateImpl.this.m1441d1(windowInsetsCompat, null);
            if (iM7466l != iM1441d1) {
                windowInsetsCompat = windowInsetsCompat.m7471r(windowInsetsCompat.m7464j(), iM1441d1, windowInsetsCompat.m7465k(), windowInsetsCompat.m7463i());
            }
            return ViewCompat.m7274k0(view, windowInsetsCompat);
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$c */
    public class C0497c implements ContentFrameLayout.InterfaceC0593a {
        public C0497c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.InterfaceC0593a
        /* renamed from: a */
        public void mo1473a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.InterfaceC0593a
        public void onDetachedFromWindow() {
            AppCompatDelegateImpl.this.m1442e0();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$d */
    /* loaded from: classes3.dex */
    public class RunnableC0498d implements Runnable {

        /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$d$a */
        public class a extends AbstractC1687k0 {
            public a() {
            }

            @Override // androidx.core.view.InterfaceC1685j0
            /* renamed from: b */
            public void mo1474b(View view) {
                AppCompatDelegateImpl.this.f1440v.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f1446y.m7628h(null);
                AppCompatDelegateImpl.this.f1446y = null;
            }

            @Override // androidx.core.view.AbstractC1687k0, androidx.core.view.InterfaceC1685j0
            /* renamed from: c */
            public void mo1475c(View view) {
                AppCompatDelegateImpl.this.f1440v.setVisibility(0);
            }
        }

        public RunnableC0498d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.f1442w.showAtLocation(appCompatDelegateImpl.f1440v, 55, 0, 0);
            AppCompatDelegateImpl.this.m1446h0();
            if (!AppCompatDelegateImpl.this.m1417S0()) {
                AppCompatDelegateImpl.this.f1440v.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f1440v.setVisibility(0);
            } else {
                AppCompatDelegateImpl.this.f1440v.setAlpha(0.0f);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.f1446y = ViewCompat.m7259e(appCompatDelegateImpl2.f1440v).m7622b(1.0f);
                AppCompatDelegateImpl.this.f1446y.m7628h(new a());
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$e */
    /* loaded from: classes3.dex */
    public class C0499e extends AbstractC1687k0 {
        public C0499e() {
        }

        @Override // androidx.core.view.InterfaceC1685j0
        /* renamed from: b */
        public void mo1474b(View view) {
            AppCompatDelegateImpl.this.f1440v.setAlpha(1.0f);
            AppCompatDelegateImpl.this.f1446y.m7628h(null);
            AppCompatDelegateImpl.this.f1446y = null;
        }

        @Override // androidx.core.view.AbstractC1687k0, androidx.core.view.InterfaceC1685j0
        /* renamed from: c */
        public void mo1475c(View view) {
            AppCompatDelegateImpl.this.f1440v.setVisibility(0);
            if (AppCompatDelegateImpl.this.f1440v.getParent() instanceof View) {
                ViewCompat.m7296v0((View) AppCompatDelegateImpl.this.f1440v.getParent());
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$f */
    /* loaded from: classes3.dex */
    public interface InterfaceC0500f {
        /* renamed from: a */
        boolean mo1476a(int i11);

        View onCreatePanelView(int i11);
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$g */
    /* loaded from: classes3.dex */
    public final class C0501g implements InterfaceC0549h.a {
        public C0501g() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0549h.a
        /* renamed from: a */
        public void mo1477a(C0545d c0545d, boolean z11) {
            AppCompatDelegateImpl.this.m1428Y(c0545d);
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0549h.a
        /* renamed from: b */
        public boolean mo1478b(C0545d c0545d) {
            Window.Callback callbackM1457t0 = AppCompatDelegateImpl.this.m1457t0();
            if (callbackM1457t0 == null) {
                return true;
            }
            callbackM1457t0.onMenuOpened(108, c0545d);
            return true;
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$h */
    /* loaded from: classes3.dex */
    public class C0502h implements AbstractC20332b.a {

        /* renamed from: a */
        public AbstractC20332b.a f1477a;

        /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$h$a */
        public class a extends AbstractC1687k0 {
            public a() {
            }

            @Override // androidx.core.view.InterfaceC1685j0
            /* renamed from: b */
            public void mo1474b(View view) {
                AppCompatDelegateImpl.this.f1440v.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.f1442w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.f1440v.getParent() instanceof View) {
                    ViewCompat.m7296v0((View) AppCompatDelegateImpl.this.f1440v.getParent());
                }
                AppCompatDelegateImpl.this.f1440v.m1813k();
                AppCompatDelegateImpl.this.f1446y.m7628h(null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.f1446y = null;
                ViewCompat.m7296v0(appCompatDelegateImpl2.f1397B);
            }
        }

        public C0502h(AbstractC20332b.a aVar) {
            this.f1477a = aVar;
        }

        @Override // p503q0.AbstractC20332b.a
        /* renamed from: a */
        public boolean mo1479a(AbstractC20332b abstractC20332b, Menu menu) {
            return this.f1477a.mo1479a(abstractC20332b, menu);
        }

        @Override // p503q0.AbstractC20332b.a
        /* renamed from: b */
        public boolean mo1480b(AbstractC20332b abstractC20332b, Menu menu) {
            ViewCompat.m7296v0(AppCompatDelegateImpl.this.f1397B);
            return this.f1477a.mo1480b(abstractC20332b, menu);
        }

        @Override // p503q0.AbstractC20332b.a
        /* renamed from: c */
        public boolean mo1481c(AbstractC20332b abstractC20332b, MenuItem menuItem) {
            return this.f1477a.mo1481c(abstractC20332b, menuItem);
        }

        @Override // p503q0.AbstractC20332b.a
        /* renamed from: d */
        public void mo1482d(AbstractC20332b abstractC20332b) {
            this.f1477a.mo1482d(abstractC20332b);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.f1442w != null) {
                appCompatDelegateImpl.f1424l.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.f1444x);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.f1440v != null) {
                appCompatDelegateImpl2.m1446h0();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.f1446y = ViewCompat.m7259e(appCompatDelegateImpl3.f1440v).m7622b(0.0f);
                AppCompatDelegateImpl.this.f1446y.m7628h(new a());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            InterfaceC0517d interfaceC0517d = appCompatDelegateImpl4.f1426n;
            if (interfaceC0517d != null) {
                interfaceC0517d.mo1349y0(appCompatDelegateImpl4.f1438u);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.f1438u = null;
            ViewCompat.m7296v0(appCompatDelegateImpl5.f1397B);
            AppCompatDelegateImpl.this.m1437b1();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$i */
    /* loaded from: classes3.dex */
    public static class C0503i {
        /* renamed from: a */
        public static boolean m1483a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        /* renamed from: b */
        public static String m1484b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$j */
    public static class C0504j {
        /* renamed from: a */
        public static void m1485a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        /* renamed from: b */
        public static C1591i m1486b(Configuration configuration) {
            return C1591i.m7084c(configuration.getLocales().toLanguageTags());
        }

        /* renamed from: c */
        public static void m1487c(C1591i c1591i) {
            LocaleList.setDefault(LocaleList.forLanguageTags(c1591i.m7090h()));
        }

        /* renamed from: d */
        public static void m1488d(Configuration configuration, C1591i c1591i) {
            configuration.setLocales(LocaleList.forLanguageTags(c1591i.m7090h()));
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$k */
    public static class C0505k {
        /* renamed from: a */
        public static void m1489a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i11 = configuration.colorMode & 3;
            int i12 = configuration2.colorMode;
            if (i11 != (i12 & 3)) {
                configuration3.colorMode |= i12 & 3;
            }
            int i13 = configuration.colorMode & 12;
            int i14 = configuration2.colorMode;
            if (i13 != (i14 & 12)) {
                configuration3.colorMode |= i14 & 12;
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$l */
    public static class C0506l {
        /* renamed from: a */
        public static OnBackInvokedDispatcher m1490a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        /* renamed from: b */
        public static OnBackInvokedCallback m1491b(Object obj, final AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.k
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    appCompatDelegateImpl.m1397B0();
                }
            };
            C0523j.m1540a(obj).registerOnBackInvokedCallback(DurationKt.NANOS_IN_MILLIS, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        /* renamed from: c */
        public static void m1492c(Object obj, Object obj2) {
            C0523j.m1540a(obj).unregisterOnBackInvokedCallback(C0522i.m1539a(obj2));
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$n */
    /* loaded from: classes3.dex */
    public class C0508n extends AbstractC0509o {

        /* renamed from: c */
        public final PowerManager f1485c;

        public C0508n(Context context) {
            super();
            this.f1485c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0509o
        /* renamed from: b */
        public IntentFilter mo1498b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0509o
        /* renamed from: c */
        public int mo1499c() {
            return C0503i.m1483a(this.f1485c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0509o
        /* renamed from: d */
        public void mo1500d() {
            AppCompatDelegateImpl.this.m1416S();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$o */
    /* loaded from: classes3.dex */
    public abstract class AbstractC0509o {

        /* renamed from: a */
        public BroadcastReceiver f1487a;

        /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$o$a */
        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                AbstractC0509o.this.mo1500d();
            }
        }

        public AbstractC0509o() {
        }

        /* renamed from: a */
        public void m1501a() {
            BroadcastReceiver broadcastReceiver = this.f1487a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.f1422k.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f1487a = null;
            }
        }

        /* renamed from: b */
        public abstract IntentFilter mo1498b();

        /* renamed from: c */
        public abstract int mo1499c();

        /* renamed from: d */
        public abstract void mo1500d();

        /* renamed from: e */
        public void m1502e() {
            m1501a();
            IntentFilter intentFilterMo1498b = mo1498b();
            if (intentFilterMo1498b == null || intentFilterMo1498b.countActions() == 0) {
                return;
            }
            if (this.f1487a == null) {
                this.f1487a = new a();
            }
            AppCompatDelegateImpl.this.f1422k.registerReceiver(this.f1487a, intentFilterMo1498b);
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$p */
    /* loaded from: classes3.dex */
    public class C0510p extends AbstractC0509o {

        /* renamed from: c */
        public final C0534u f1490c;

        public C0510p(C0534u c0534u) {
            super();
            this.f1490c = c0534u;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0509o
        /* renamed from: b */
        public IntentFilter mo1498b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0509o
        /* renamed from: c */
        public int mo1499c() {
            return this.f1490c.m1590d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AbstractC0509o
        /* renamed from: d */
        public void mo1500d() {
            AppCompatDelegateImpl.this.m1416S();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$q */
    /* loaded from: classes3.dex */
    public class C0511q extends ContentFrameLayout {
        public C0511q(Context context) {
            super(context);
        }

        /* renamed from: b */
        public final boolean m1503b(int i11, int i12) {
            return i11 < -5 || i12 < -5 || i11 > getWidth() + 5 || i12 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.m1444f0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !m1503b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.m1433a0(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i11) {
            setBackgroundDrawable(AbstractC19008a.m60966b(getContext(), i11));
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$r */
    /* loaded from: classes3.dex */
    public final class C0512r implements InterfaceC0549h.a {
        public C0512r() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0549h.a
        /* renamed from: a */
        public void mo1477a(C0545d c0545d, boolean z11) {
            C0545d c0545dMo1704F = c0545d.mo1704F();
            boolean z12 = c0545dMo1704F != c0545d;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z12) {
                c0545d = c0545dMo1704F;
            }
            PanelFeatureState panelFeatureStateM1449k0 = appCompatDelegateImpl.m1449k0(c0545d);
            if (panelFeatureStateM1449k0 != null) {
                if (!z12) {
                    AppCompatDelegateImpl.this.m1436b0(panelFeatureStateM1449k0, z11);
                } else {
                    AppCompatDelegateImpl.this.m1426X(panelFeatureStateM1449k0.f1448a, panelFeatureStateM1449k0, c0545dMo1704F);
                    AppCompatDelegateImpl.this.m1436b0(panelFeatureStateM1449k0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0549h.a
        /* renamed from: b */
        public boolean mo1478b(C0545d c0545d) {
            Window.Callback callbackM1457t0;
            if (c0545d != c0545d.mo1704F()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.f1402G || (callbackM1457t0 = appCompatDelegateImpl.m1457t0()) == null || AppCompatDelegateImpl.this.f1413R) {
                return true;
            }
            callbackM1457t0.onMenuOpened(108, c0545d);
            return true;
        }
    }

    public AppCompatDelegateImpl(Activity activity, InterfaceC0517d interfaceC0517d) {
        this(activity, null, interfaceC0517d, activity);
    }

    /* renamed from: l0 */
    public static Configuration m1395l0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f11 = configuration.fontScale;
            float f12 = configuration2.fontScale;
            if (f11 != f12) {
                configuration3.fontScale = f12;
            }
            int i11 = configuration.mcc;
            int i12 = configuration2.mcc;
            if (i11 != i12) {
                configuration3.mcc = i12;
            }
            int i13 = configuration.mnc;
            int i14 = configuration2.mnc;
            if (i13 != i14) {
                configuration3.mnc = i14;
            }
            int i15 = Build.VERSION.SDK_INT;
            if (i15 >= 24) {
                C0504j.m1485a(configuration, configuration2, configuration3);
            } else if (!AbstractC1609d.m7151a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i16 = configuration.touchscreen;
            int i17 = configuration2.touchscreen;
            if (i16 != i17) {
                configuration3.touchscreen = i17;
            }
            int i18 = configuration.keyboard;
            int i19 = configuration2.keyboard;
            if (i18 != i19) {
                configuration3.keyboard = i19;
            }
            int i21 = configuration.keyboardHidden;
            int i22 = configuration2.keyboardHidden;
            if (i21 != i22) {
                configuration3.keyboardHidden = i22;
            }
            int i23 = configuration.navigation;
            int i24 = configuration2.navigation;
            if (i23 != i24) {
                configuration3.navigation = i24;
            }
            int i25 = configuration.navigationHidden;
            int i26 = configuration2.navigationHidden;
            if (i25 != i26) {
                configuration3.navigationHidden = i26;
            }
            int i27 = configuration.orientation;
            int i28 = configuration2.orientation;
            if (i27 != i28) {
                configuration3.orientation = i28;
            }
            int i29 = configuration.screenLayout & 15;
            int i31 = configuration2.screenLayout;
            if (i29 != (i31 & 15)) {
                configuration3.screenLayout |= i31 & 15;
            }
            int i32 = configuration.screenLayout & 192;
            int i33 = configuration2.screenLayout;
            if (i32 != (i33 & 192)) {
                configuration3.screenLayout |= i33 & 192;
            }
            int i34 = configuration.screenLayout & 48;
            int i35 = configuration2.screenLayout;
            if (i34 != (i35 & 48)) {
                configuration3.screenLayout |= i35 & 48;
            }
            int i36 = configuration.screenLayout & 768;
            int i37 = configuration2.screenLayout;
            if (i36 != (i37 & 768)) {
                configuration3.screenLayout |= i37 & 768;
            }
            if (i15 >= 26) {
                C0505k.m1489a(configuration, configuration2, configuration3);
            }
            int i38 = configuration.uiMode & 15;
            int i39 = configuration2.uiMode;
            if (i38 != (i39 & 15)) {
                configuration3.uiMode |= i39 & 15;
            }
            int i41 = configuration.uiMode & 48;
            int i42 = configuration2.uiMode;
            if (i41 != (i42 & 48)) {
                configuration3.uiMode |= i42 & 48;
            }
            int i43 = configuration.screenWidthDp;
            int i44 = configuration2.screenWidthDp;
            if (i43 != i44) {
                configuration3.screenWidthDp = i44;
            }
            int i45 = configuration.screenHeightDp;
            int i46 = configuration2.screenHeightDp;
            if (i45 != i46) {
                configuration3.screenHeightDp = i46;
            }
            int i47 = configuration.smallestScreenWidthDp;
            int i48 = configuration2.smallestScreenWidthDp;
            if (i47 != i48) {
                configuration3.smallestScreenWidthDp = i48;
            }
            int i49 = configuration.densityDpi;
            int i51 = configuration2.densityDpi;
            if (i49 != i51) {
                configuration3.densityDpi = i51;
            }
        }
        return configuration3;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: A */
    public void mo1363A() {
        ActionBar actionBarMo1383s = mo1383s();
        if (actionBarMo1383s != null) {
            actionBarMo1383s.mo1297w(true);
        }
    }

    /* renamed from: A0 */
    public int m1396A0(Context context, int i11) {
        if (i11 == -100) {
            return -1;
        }
        if (i11 != -1) {
            if (i11 == 0) {
                if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return m1453p0(context).mo1499c();
                }
                return -1;
            }
            if (i11 != 1 && i11 != 2) {
                if (i11 == 3) {
                    return m1452o0(context).mo1499c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i11;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: B */
    public void mo1364B(Bundle bundle) {
    }

    /* renamed from: B0 */
    public boolean m1397B0() {
        boolean z11 = this.f1410O;
        this.f1410O = false;
        PanelFeatureState panelFeatureStateM1455r0 = m1455r0(0, false);
        if (panelFeatureStateM1455r0 != null && panelFeatureStateM1455r0.f1462o) {
            if (!z11) {
                m1436b0(panelFeatureStateM1455r0, true);
            }
            return true;
        }
        AbstractC20332b abstractC20332b = this.f1438u;
        if (abstractC20332b != null) {
            abstractC20332b.mo1616c();
            return true;
        }
        ActionBar actionBarMo1383s = mo1383s();
        return actionBarMo1383s != null && actionBarMo1383s.mo1281g();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: C */
    public void mo1365C() throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        m1414R(true, false);
    }

    /* renamed from: C0 */
    public boolean m1398C0(int i11, KeyEvent keyEvent) {
        if (i11 == 4) {
            this.f1410O = (keyEvent.getFlags() & 128) != 0;
        } else if (i11 == 82) {
            m1399D0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: D */
    public void mo1366D() {
        ActionBar actionBarMo1383s = mo1383s();
        if (actionBarMo1383s != null) {
            actionBarMo1383s.mo1297w(false);
        }
    }

    /* renamed from: D0 */
    public final boolean m1399D0(int i11, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState panelFeatureStateM1455r0 = m1455r0(i11, true);
        if (panelFeatureStateM1455r0.f1462o) {
            return false;
        }
        return m1409N0(panelFeatureStateM1455r0, keyEvent);
    }

    /* renamed from: E0 */
    public boolean m1400E0(int i11, KeyEvent keyEvent) {
        ActionBar actionBarMo1383s = mo1383s();
        if (actionBarMo1383s != null && actionBarMo1383s.mo1289o(i11, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.f1409N;
        if (panelFeatureState != null && m1408M0(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState2 = this.f1409N;
            if (panelFeatureState2 != null) {
                panelFeatureState2.f1461n = true;
            }
            return true;
        }
        if (this.f1409N == null) {
            PanelFeatureState panelFeatureStateM1455r0 = m1455r0(0, true);
            m1409N0(panelFeatureStateM1455r0, keyEvent);
            boolean zM1408M0 = m1408M0(panelFeatureStateM1455r0, keyEvent.getKeyCode(), keyEvent, 1);
            panelFeatureStateM1455r0.f1460m = false;
            if (zM1408M0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: F0 */
    public boolean m1401F0(int i11, KeyEvent keyEvent) {
        if (i11 != 4) {
            if (i11 == 82) {
                m1402G0(0, keyEvent);
                return true;
            }
        } else if (m1397B0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: G */
    public boolean mo1367G(int i11) {
        int iM1411P0 = m1411P0(i11);
        if (this.f1406K && iM1411P0 == 108) {
            return false;
        }
        if (this.f1402G && iM1411P0 == 1) {
            this.f1402G = false;
        }
        if (iM1411P0 == 1) {
            m1427X0();
            this.f1406K = true;
            return true;
        }
        if (iM1411P0 == 2) {
            m1427X0();
            this.f1400E = true;
            return true;
        }
        if (iM1411P0 == 5) {
            m1427X0();
            this.f1401F = true;
            return true;
        }
        if (iM1411P0 == 10) {
            m1427X0();
            this.f1404I = true;
            return true;
        }
        if (iM1411P0 == 108) {
            m1427X0();
            this.f1402G = true;
            return true;
        }
        if (iM1411P0 != 109) {
            return this.f1424l.requestFeature(iM1411P0);
        }
        m1427X0();
        this.f1403H = true;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* renamed from: G0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m1402G0(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            q0.b r0 = r4.f1438u
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            r0 = 1
            androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState r2 = r4.m1455r0(r5, r0)
            if (r5 != 0) goto L43
            androidx.appcompat.widget.t r5 = r4.f1432r
            if (r5 == 0) goto L43
            boolean r5 = r5.mo1820b()
            if (r5 == 0) goto L43
            android.content.Context r5 = r4.f1422k
            android.view.ViewConfiguration r5 = android.view.ViewConfiguration.get(r5)
            boolean r5 = r5.hasPermanentMenuKey()
            if (r5 != 0) goto L43
            androidx.appcompat.widget.t r5 = r4.f1432r
            boolean r5 = r5.mo1824f()
            if (r5 != 0) goto L3c
            boolean r5 = r4.f1413R
            if (r5 != 0) goto L62
            boolean r5 = r4.m1409N0(r2, r6)
            if (r5 == 0) goto L62
            androidx.appcompat.widget.t r5 = r4.f1432r
            boolean r0 = r5.mo1822d()
            goto L68
        L3c:
            androidx.appcompat.widget.t r5 = r4.f1432r
            boolean r0 = r5.mo1821c()
            goto L68
        L43:
            boolean r5 = r2.f1462o
            if (r5 != 0) goto L64
            boolean r3 = r2.f1461n
            if (r3 == 0) goto L4c
            goto L64
        L4c:
            boolean r5 = r2.f1460m
            if (r5 == 0) goto L62
            boolean r5 = r2.f1465r
            if (r5 == 0) goto L5b
            r2.f1460m = r1
            boolean r5 = r4.m1409N0(r2, r6)
            goto L5c
        L5b:
            r5 = 1
        L5c:
            if (r5 == 0) goto L62
            r4.m1406K0(r2, r6)
            goto L68
        L62:
            r0 = 0
            goto L68
        L64:
            r4.m1436b0(r2, r0)
            r0 = r5
        L68:
            if (r0 == 0) goto L7d
            android.content.Context r5 = r4.f1422k
            android.content.Context r5 = r5.getApplicationContext()
            java.lang.String r6 = "audio"
            java.lang.Object r5 = r5.getSystemService(r6)
            android.media.AudioManager r5 = (android.media.AudioManager) r5
            if (r5 == 0) goto L7d
            r5.playSoundEffect(r1)
        L7d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.m1402G0(int, android.view.KeyEvent):boolean");
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: H */
    public void mo1368H(int i11) {
        m1447i0();
        ViewGroup viewGroup = (ViewGroup) this.f1397B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f1422k).inflate(i11, viewGroup);
        this.f1425m.m1494c(this.f1424l.getCallback());
    }

    /* renamed from: H0 */
    public void m1403H0(int i11) {
        ActionBar actionBarMo1383s;
        if (i11 != 108 || (actionBarMo1383s = mo1383s()) == null) {
            return;
        }
        actionBarMo1383s.mo1282h(true);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: I */
    public void mo1369I(View view) {
        m1447i0();
        ViewGroup viewGroup = (ViewGroup) this.f1397B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f1425m.m1494c(this.f1424l.getCallback());
    }

    /* renamed from: I0 */
    public void m1404I0(int i11) {
        if (i11 == 108) {
            ActionBar actionBarMo1383s = mo1383s();
            if (actionBarMo1383s != null) {
                actionBarMo1383s.mo1282h(false);
                return;
            }
            return;
        }
        if (i11 == 0) {
            PanelFeatureState panelFeatureStateM1455r0 = m1455r0(i11, true);
            if (panelFeatureStateM1455r0.f1462o) {
                m1436b0(panelFeatureStateM1455r0, false);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: J */
    public void mo1370J(View view, ViewGroup.LayoutParams layoutParams) {
        m1447i0();
        ViewGroup viewGroup = (ViewGroup) this.f1397B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f1425m.m1494c(this.f1424l.getCallback());
    }

    /* renamed from: J0 */
    public void m1405J0(ViewGroup viewGroup) {
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1371K(android.window.OnBackInvokedDispatcher r3) {
        /*
            r2 = this;
            super.mo1371K(r3)
            android.window.OnBackInvokedDispatcher r0 = r2.f1443w0
            if (r0 == 0) goto L11
            android.window.OnBackInvokedCallback r1 = r2.f1445x0
            if (r1 == 0) goto L11
            androidx.appcompat.app.AppCompatDelegateImpl.C0506l.m1492c(r0, r1)
            r0 = 0
            r2.f1445x0 = r0
        L11:
            if (r3 != 0) goto L2c
            java.lang.Object r0 = r2.f1421j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L2c
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L2c
            java.lang.Object r3 = r2.f1421j
            android.app.Activity r3 = (android.app.Activity) r3
            android.window.OnBackInvokedDispatcher r3 = androidx.appcompat.app.AppCompatDelegateImpl.C0506l.m1490a(r3)
            r2.f1443w0 = r3
            goto L2e
        L2c:
            r2.f1443w0 = r3
        L2e:
            r2.m1437b1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.mo1371K(android.window.OnBackInvokedDispatcher):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: K0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1406K0(androidx.appcompat.app.AppCompatDelegateImpl.PanelFeatureState r12, android.view.KeyEvent r13) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.m1406K0(androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState, android.view.KeyEvent):void");
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: L */
    public void mo1372L(Toolbar toolbar) {
        if (this.f1421j instanceof Activity) {
            ActionBar actionBarMo1383s = mo1383s();
            if (actionBarMo1383s instanceof C0535v) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f1428p = null;
            if (actionBarMo1383s != null) {
                actionBarMo1383s.mo1288n();
            }
            this.f1427o = null;
            if (toolbar != null) {
                C0532s c0532s = new C0532s(toolbar, m1456s0(), this.f1425m);
                this.f1427o = c0532s;
                this.f1425m.m1496e(c0532s.f1532c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f1425m.m1496e(null);
            }
            mo1385u();
        }
    }

    /* renamed from: L0 */
    public final ActionBar m1407L0() {
        return this.f1427o;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: M */
    public void mo1373M(int i11) {
        this.f1416W = i11;
    }

    /* renamed from: M0 */
    public final boolean m1408M0(PanelFeatureState panelFeatureState, int i11, KeyEvent keyEvent, int i12) {
        C0545d c0545d;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.f1460m || m1409N0(panelFeatureState, keyEvent)) && (c0545d = panelFeatureState.f1457j) != null) {
            zPerformShortcut = c0545d.performShortcut(i11, keyEvent, i12);
        }
        if (zPerformShortcut && (i12 & 1) == 0 && this.f1432r == null) {
            m1436b0(panelFeatureState, true);
        }
        return zPerformShortcut;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: N */
    public final void mo1374N(CharSequence charSequence) {
        this.f1430q = charSequence;
        InterfaceC0672t interfaceC0672t = this.f1432r;
        if (interfaceC0672t != null) {
            interfaceC0672t.setWindowTitle(charSequence);
            return;
        }
        if (m1407L0() != null) {
            m1407L0().mo1277A(charSequence);
            return;
        }
        TextView textView = this.f1398C;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* renamed from: N0 */
    public final boolean m1409N0(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        InterfaceC0672t interfaceC0672t;
        InterfaceC0672t interfaceC0672t2;
        InterfaceC0672t interfaceC0672t3;
        if (this.f1413R) {
            return false;
        }
        if (panelFeatureState.f1460m) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.f1409N;
        if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
            m1436b0(panelFeatureState2, false);
        }
        Window.Callback callbackM1457t0 = m1457t0();
        if (callbackM1457t0 != null) {
            panelFeatureState.f1456i = callbackM1457t0.onCreatePanelView(panelFeatureState.f1448a);
        }
        int i11 = panelFeatureState.f1448a;
        boolean z11 = i11 == 0 || i11 == 108;
        if (z11 && (interfaceC0672t3 = this.f1432r) != null) {
            interfaceC0672t3.mo1825g();
        }
        if (panelFeatureState.f1456i == null && (!z11 || !(m1407L0() instanceof C0532s))) {
            C0545d c0545d = panelFeatureState.f1457j;
            if (c0545d == null || panelFeatureState.f1465r) {
                if (c0545d == null && (!m1461x0(panelFeatureState) || panelFeatureState.f1457j == null)) {
                    return false;
                }
                if (z11 && this.f1432r != null) {
                    if (this.f1434s == null) {
                        this.f1434s = new C0501g();
                    }
                    this.f1432r.mo1823e(panelFeatureState.f1457j, this.f1434s);
                }
                panelFeatureState.f1457j.m1742i0();
                if (!callbackM1457t0.onCreatePanelMenu(panelFeatureState.f1448a, panelFeatureState.f1457j)) {
                    panelFeatureState.m1466c(null);
                    if (z11 && (interfaceC0672t = this.f1432r) != null) {
                        interfaceC0672t.mo1823e(null, this.f1434s);
                    }
                    return false;
                }
                panelFeatureState.f1465r = false;
            }
            panelFeatureState.f1457j.m1742i0();
            Bundle bundle = panelFeatureState.f1466s;
            if (bundle != null) {
                panelFeatureState.f1457j.m1717S(bundle);
                panelFeatureState.f1466s = null;
            }
            if (!callbackM1457t0.onPreparePanel(0, panelFeatureState.f1456i, panelFeatureState.f1457j)) {
                if (z11 && (interfaceC0672t2 = this.f1432r) != null) {
                    interfaceC0672t2.mo1823e(null, this.f1434s);
                }
                panelFeatureState.f1457j.m1740h0();
                return false;
            }
            boolean z12 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.f1463p = z12;
            panelFeatureState.f1457j.setQwertyMode(z12);
            panelFeatureState.f1457j.m1740h0();
        }
        panelFeatureState.f1460m = true;
        panelFeatureState.f1461n = false;
        this.f1409N = panelFeatureState;
        return true;
    }

    /* renamed from: O0 */
    public final void m1410O0(boolean z11) {
        InterfaceC0672t interfaceC0672t = this.f1432r;
        if (interfaceC0672t == null || !interfaceC0672t.mo1820b() || (ViewConfiguration.get(this.f1422k).hasPermanentMenuKey() && !this.f1432r.mo1826h())) {
            PanelFeatureState panelFeatureStateM1455r0 = m1455r0(0, true);
            panelFeatureStateM1455r0.f1464q = true;
            m1436b0(panelFeatureStateM1455r0, false);
            m1406K0(panelFeatureStateM1455r0, null);
            return;
        }
        Window.Callback callbackM1457t0 = m1457t0();
        if (this.f1432r.mo1824f() && z11) {
            this.f1432r.mo1821c();
            if (this.f1413R) {
                return;
            }
            callbackM1457t0.onPanelClosed(108, m1455r0(0, true).f1457j);
            return;
        }
        if (callbackM1457t0 == null || this.f1413R) {
            return;
        }
        if (this.f1423k0 && (this.f1429p0 & 1) != 0) {
            this.f1424l.getDecorView().removeCallbacks(this.f1431q0);
            this.f1431q0.run();
        }
        PanelFeatureState panelFeatureStateM1455r02 = m1455r0(0, true);
        C0545d c0545d = panelFeatureStateM1455r02.f1457j;
        if (c0545d == null || panelFeatureStateM1455r02.f1465r || !callbackM1457t0.onPreparePanel(0, panelFeatureStateM1455r02.f1456i, c0545d)) {
            return;
        }
        callbackM1457t0.onMenuOpened(108, panelFeatureStateM1455r02.f1457j);
        this.f1432r.mo1822d();
    }

    /* renamed from: P0 */
    public final int m1411P0(int i11) {
        if (i11 == 8) {
            return 108;
        }
        if (i11 == 9) {
            return 109;
        }
        return i11;
    }

    /* renamed from: Q */
    public final boolean m1412Q(boolean z11) {
        return m1414R(z11, true);
    }

    /* renamed from: Q0 */
    public void m1413Q0(Configuration configuration, C1591i c1591i) {
        if (Build.VERSION.SDK_INT >= 24) {
            C0504j.m1488d(configuration, c1591i);
        } else {
            configuration.setLocale(c1591i.m7087d(0));
            configuration.setLayoutDirection(c1591i.m7087d(0));
        }
    }

    /* renamed from: R */
    public final boolean m1414R(boolean z11, boolean z12) throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        if (this.f1413R) {
            return false;
        }
        int iM1424W = m1424W();
        int iM1396A0 = m1396A0(this.f1422k, iM1424W);
        C1591i c1591iM1422V = Build.VERSION.SDK_INT < 33 ? m1422V(this.f1422k) : null;
        if (!z12 && c1591iM1422V != null) {
            c1591iM1422V = m1454q0(this.f1422k.getResources().getConfiguration());
        }
        boolean zM1434a1 = m1434a1(iM1396A0, c1591iM1422V, z11);
        if (iM1424W == 0) {
            m1453p0(this.f1422k).m1502e();
        } else {
            AbstractC0509o abstractC0509o = this.f1419Z;
            if (abstractC0509o != null) {
                abstractC0509o.m1501a();
            }
        }
        if (iM1424W == 3) {
            m1452o0(this.f1422k).m1502e();
            return zM1434a1;
        }
        AbstractC0509o abstractC0509o2 = this.f1420c0;
        if (abstractC0509o2 != null) {
            abstractC0509o2.m1501a();
        }
        return zM1434a1;
    }

    /* renamed from: R0 */
    public void m1415R0(C1591i c1591i) {
        if (Build.VERSION.SDK_INT >= 24) {
            C0504j.m1487c(c1591i);
        } else {
            Locale.setDefault(c1591i.m7087d(0));
        }
    }

    /* renamed from: S */
    public boolean m1416S() {
        return m1412Q(true);
    }

    /* renamed from: S0 */
    public final boolean m1417S0() {
        ViewGroup viewGroup;
        return this.f1396A && (viewGroup = this.f1397B) != null && viewGroup.isLaidOut();
    }

    /* renamed from: T */
    public final void m1418T() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f1397B.findViewById(R.id.content);
        View decorView = this.f1424l.getDecorView();
        contentFrameLayout.m1962a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f1422k.obtainStyledAttributes(AbstractC18824j.f54645A0);
        typedArrayObtainStyledAttributes.getValue(AbstractC18824j.f54705M0, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(AbstractC18824j.f54710N0, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC18824j.f54695K0)) {
            typedArrayObtainStyledAttributes.getValue(AbstractC18824j.f54695K0, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC18824j.f54700L0)) {
            typedArrayObtainStyledAttributes.getValue(AbstractC18824j.f54700L0, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC18824j.f54685I0)) {
            typedArrayObtainStyledAttributes.getValue(AbstractC18824j.f54685I0, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC18824j.f54690J0)) {
            typedArrayObtainStyledAttributes.getValue(AbstractC18824j.f54690J0, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    /* renamed from: T0 */
    public final boolean m1419T0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f1424l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    /* renamed from: U */
    public final void m1420U(Window window) {
        if (this.f1424l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof C0507m) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        C0507m c0507m = new C0507m(callback);
        this.f1425m = c0507m;
        window.setCallback(c0507m);
        C0663o0 c0663o0M2345u = C0663o0.m2345u(this.f1422k, null, f1392A0);
        Drawable drawableM2354h = c0663o0M2345u.m2354h(0);
        if (drawableM2354h != null) {
            window.setBackgroundDrawable(drawableM2354h);
        }
        c0663o0M2345u.m2367x();
        this.f1424l = window;
        if (Build.VERSION.SDK_INT < 33 || this.f1443w0 != null) {
            return;
        }
        mo1371K(null);
    }

    /* renamed from: U0 */
    public boolean m1421U0() {
        if (this.f1443w0 == null) {
            return false;
        }
        PanelFeatureState panelFeatureStateM1455r0 = m1455r0(0, false);
        return (panelFeatureStateM1455r0 != null && panelFeatureStateM1455r0.f1462o) || this.f1438u != null;
    }

    /* renamed from: V */
    public C1591i m1422V(Context context) {
        C1591i c1591iM1361r;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33 || (c1591iM1361r = AppCompatDelegate.m1361r()) == null) {
            return null;
        }
        C1591i c1591iM1454q0 = m1454q0(context.getApplicationContext().getResources().getConfiguration());
        C1591i c1591iM1576b = i11 >= 24 ? AbstractC0530q.m1576b(c1591iM1361r, c1591iM1454q0) : c1591iM1361r.m7088f() ? C1591i.m7085e() : C1591i.m7084c(C0503i.m1484b(c1591iM1361r.m7087d(0)));
        return c1591iM1576b.m7088f() ? c1591iM1454q0 : c1591iM1576b;
    }

    /* renamed from: V0 */
    public AbstractC20332b m1423V0(AbstractC20332b.a aVar) {
        InterfaceC0517d interfaceC0517d;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        AbstractC20332b abstractC20332b = this.f1438u;
        if (abstractC20332b != null) {
            abstractC20332b.mo1616c();
        }
        C0502h c0502h = new C0502h(aVar);
        ActionBar actionBarMo1383s = mo1383s();
        if (actionBarMo1383s != null) {
            AbstractC20332b abstractC20332bMo1279C = actionBarMo1383s.mo1279C(c0502h);
            this.f1438u = abstractC20332bMo1279C;
            if (abstractC20332bMo1279C != null && (interfaceC0517d = this.f1426n) != null) {
                interfaceC0517d.mo1347i(abstractC20332bMo1279C);
            }
        }
        if (this.f1438u == null) {
            this.f1438u = m1425W0(c0502h);
        }
        m1437b1();
        return this.f1438u;
    }

    /* renamed from: W */
    public final int m1424W() {
        int i11 = this.f1415V;
        return i11 != -100 ? i11 : AppCompatDelegate.m1359n();
    }

    /* renamed from: W0 */
    public AbstractC20332b m1425W0(AbstractC20332b.a aVar) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        AbstractC20332b abstractC20332bMo1348l0;
        Context c20334d;
        InterfaceC0517d interfaceC0517d;
        m1446h0();
        AbstractC20332b abstractC20332b = this.f1438u;
        if (abstractC20332b != null) {
            abstractC20332b.mo1616c();
        }
        if (!(aVar instanceof C0502h)) {
            aVar = new C0502h(aVar);
        }
        InterfaceC0517d interfaceC0517d2 = this.f1426n;
        if (interfaceC0517d2 == null || this.f1413R) {
            abstractC20332bMo1348l0 = null;
        } else {
            try {
                abstractC20332bMo1348l0 = interfaceC0517d2.mo1348l0(aVar);
            } catch (AbstractMethodError unused) {
            }
        }
        if (abstractC20332bMo1348l0 != null) {
            this.f1438u = abstractC20332bMo1348l0;
        } else {
            if (this.f1440v == null) {
                if (this.f1405J) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f1422k.getTheme();
                    theme.resolveAttribute(AbstractC18815a.f54463d, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f1422k.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        c20334d = new C20334d(this.f1422k, 0);
                        c20334d.getTheme().setTo(themeNewTheme);
                    } else {
                        c20334d = this.f1422k;
                    }
                    this.f1440v = new ActionBarContextView(c20334d);
                    PopupWindow popupWindow = new PopupWindow(c20334d, (AttributeSet) null, AbstractC18815a.f54465f);
                    this.f1442w = popupWindow;
                    AbstractC1731h.m7902b(popupWindow, 2);
                    this.f1442w.setContentView(this.f1440v);
                    this.f1442w.setWidth(-1);
                    c20334d.getTheme().resolveAttribute(AbstractC18815a.f54461b, typedValue, true);
                    this.f1440v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, c20334d.getResources().getDisplayMetrics()));
                    this.f1442w.setHeight(-2);
                    this.f1444x = new RunnableC0498d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f1397B.findViewById(AbstractC18820f.f54582h);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(m1450m0()));
                        this.f1440v = (ActionBarContextView) viewStubCompat.m2141a();
                    }
                }
            }
            if (this.f1440v != null) {
                m1446h0();
                this.f1440v.m1813k();
                C20335e c20335e = new C20335e(this.f1440v.getContext(), this.f1440v, aVar, this.f1442w == null);
                if (aVar.mo1479a(c20335e, c20335e.mo1618e())) {
                    c20335e.mo1622k();
                    this.f1440v.m1810h(c20335e);
                    this.f1438u = c20335e;
                    if (m1417S0()) {
                        this.f1440v.setAlpha(0.0f);
                        C1683i0 c1683i0M7622b = ViewCompat.m7259e(this.f1440v).m7622b(1.0f);
                        this.f1446y = c1683i0M7622b;
                        c1683i0M7622b.m7628h(new C0499e());
                    } else {
                        this.f1440v.setAlpha(1.0f);
                        this.f1440v.setVisibility(0);
                        if (this.f1440v.getParent() instanceof View) {
                            ViewCompat.m7296v0((View) this.f1440v.getParent());
                        }
                    }
                    if (this.f1442w != null) {
                        this.f1424l.getDecorView().post(this.f1444x);
                    }
                } else {
                    this.f1438u = null;
                }
            }
        }
        AbstractC20332b abstractC20332b2 = this.f1438u;
        if (abstractC20332b2 != null && (interfaceC0517d = this.f1426n) != null) {
            interfaceC0517d.mo1347i(abstractC20332b2);
        }
        m1437b1();
        return this.f1438u;
    }

    /* renamed from: X */
    public void m1426X(int i11, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i11 >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.f1408M;
                if (i11 < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i11];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.f1457j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.f1462o) && !this.f1413R) {
            this.f1425m.m1495d(this.f1424l.getCallback(), i11, menu);
        }
    }

    /* renamed from: X0 */
    public final void m1427X0() {
        if (this.f1396A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* renamed from: Y */
    public void m1428Y(C0545d c0545d) {
        if (this.f1407L) {
            return;
        }
        this.f1407L = true;
        this.f1432r.mo1830l();
        Window.Callback callbackM1457t0 = m1457t0();
        if (callbackM1457t0 != null && !this.f1413R) {
            callbackM1457t0.onPanelClosed(108, c0545d);
        }
        this.f1407L = false;
    }

    /* renamed from: Y0 */
    public final AppCompatActivity m1429Y0() {
        for (Context baseContext = this.f1422k; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof AppCompatActivity) {
                return (AppCompatActivity) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* renamed from: Z */
    public final void m1430Z() {
        AbstractC0509o abstractC0509o = this.f1419Z;
        if (abstractC0509o != null) {
            abstractC0509o.m1501a();
        }
        AbstractC0509o abstractC0509o2 = this.f1420c0;
        if (abstractC0509o2 != null) {
            abstractC0509o2.m1501a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Z0 */
    public final void m1431Z0(Configuration configuration) {
        Activity activity = (Activity) this.f1421j;
        if (activity instanceof InterfaceC2178v) {
            if (((InterfaceC2178v) activity).mo1133U1().mo10258b().isAtLeast(Lifecycle.State.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.f1412Q || this.f1413R) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    @Override // androidx.appcompat.view.menu.C0545d.a
    /* renamed from: a */
    public boolean mo1432a(C0545d c0545d, MenuItem menuItem) {
        PanelFeatureState panelFeatureStateM1449k0;
        Window.Callback callbackM1457t0 = m1457t0();
        if (callbackM1457t0 == null || this.f1413R || (panelFeatureStateM1449k0 = m1449k0(c0545d.mo1704F())) == null) {
            return false;
        }
        return callbackM1457t0.onMenuItemSelected(panelFeatureStateM1449k0.f1448a, menuItem);
    }

    /* renamed from: a0 */
    public void m1433a0(int i11) {
        m1436b0(m1455r0(i11, true), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /* renamed from: a1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m1434a1(int r11, androidx.core.os.C1591i r12, boolean r13) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, android.content.pm.PackageManager.NameNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            r10 = this;
            android.content.Context r1 = r10.f1422k
            r4 = 0
            r5 = 0
            r0 = r10
            r2 = r11
            r3 = r12
            android.content.res.Configuration r11 = r0.m1438c0(r1, r2, r3, r4, r5)
            android.content.Context r12 = r0.f1422k
            int r12 = r10.m1451n0(r12)
            android.content.res.Configuration r1 = r0.f1414S
            if (r1 != 0) goto L1f
            android.content.Context r1 = r0.f1422k
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
        L1f:
            int r4 = r1.uiMode
            r4 = r4 & 48
            int r5 = r11.uiMode
            r5 = r5 & 48
            androidx.core.os.i r1 = r10.m1454q0(r1)
            r6 = 0
            if (r3 != 0) goto L30
            r7 = r6
            goto L34
        L30:
            androidx.core.os.i r7 = r10.m1454q0(r11)
        L34:
            r8 = 0
            if (r4 == r5) goto L3a
            r4 = 512(0x200, float:7.17E-43)
            goto L3b
        L3a:
            r4 = 0
        L3b:
            if (r7 == 0) goto L45
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L45
            r4 = r4 | 8196(0x2004, float:1.1485E-41)
        L45:
            int r1 = ~r12
            r1 = r1 & r4
            r9 = 1
            if (r1 == 0) goto L8c
            if (r13 == 0) goto L8c
            boolean r13 = r0.f1411P
            if (r13 == 0) goto L8c
            boolean r13 = androidx.appcompat.app.AppCompatDelegateImpl.f1393B0
            if (r13 != 0) goto L58
            boolean r13 = r0.f1412Q
            if (r13 == 0) goto L8c
        L58:
            java.lang.Object r13 = r0.f1421j
            boolean r1 = r13 instanceof android.app.Activity
            if (r1 == 0) goto L8c
            android.app.Activity r13 = (android.app.Activity) r13
            boolean r13 = r13.isChild()
            if (r13 != 0) goto L8c
            int r13 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r13 < r1) goto L83
            r13 = r4 & 8192(0x2000, float:1.148E-41)
            if (r13 == 0) goto L83
            java.lang.Object r13 = r0.f1421j
            android.app.Activity r13 = (android.app.Activity) r13
            android.view.Window r13 = r13.getWindow()
            android.view.View r13 = r13.getDecorView()
            int r11 = r11.getLayoutDirection()
            r13.setLayoutDirection(r11)
        L83:
            java.lang.Object r11 = r0.f1421j
            android.app.Activity r11 = (android.app.Activity) r11
            androidx.core.app.AbstractC1528b.m6728w(r11)
            r11 = 1
            goto L8d
        L8c:
            r11 = 0
        L8d:
            if (r11 != 0) goto L9a
            if (r4 == 0) goto L9a
            r11 = r4 & r12
            if (r11 != r4) goto L96
            r8 = 1
        L96:
            r10.m1439c1(r5, r7, r8, r6)
            goto L9b
        L9a:
            r9 = r11
        L9b:
            if (r9 == 0) goto Lb7
            java.lang.Object r11 = r0.f1421j
            boolean r12 = r11 instanceof androidx.appcompat.app.AppCompatActivity
            if (r12 == 0) goto Lb7
            r12 = r4 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto Lac
            androidx.appcompat.app.AppCompatActivity r11 = (androidx.appcompat.app.AppCompatActivity) r11
            r11.m1339Z1(r2)
        Lac:
            r11 = r4 & 4
            if (r11 == 0) goto Lb7
            java.lang.Object r11 = r0.f1421j
            androidx.appcompat.app.AppCompatActivity r11 = (androidx.appcompat.app.AppCompatActivity) r11
            r11.m1338Y1(r3)
        Lb7:
            if (r7 == 0) goto Lca
            android.content.Context r11 = r0.f1422k
            android.content.res.Resources r11 = r11.getResources()
            android.content.res.Configuration r11 = r11.getConfiguration()
            androidx.core.os.i r11 = r10.m1454q0(r11)
            r10.m1415R0(r11)
        Lca:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.m1434a1(int, androidx.core.os.i, boolean):boolean");
    }

    @Override // androidx.appcompat.view.menu.C0545d.a
    /* renamed from: b */
    public void mo1435b(C0545d c0545d) {
        m1410O0(true);
    }

    /* renamed from: b0 */
    public void m1436b0(PanelFeatureState panelFeatureState, boolean z11) {
        ViewGroup viewGroup;
        InterfaceC0672t interfaceC0672t;
        if (z11 && panelFeatureState.f1448a == 0 && (interfaceC0672t = this.f1432r) != null && interfaceC0672t.mo1824f()) {
            m1428Y(panelFeatureState.f1457j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f1422k.getSystemService("window");
        if (windowManager != null && panelFeatureState.f1462o && (viewGroup = panelFeatureState.f1454g) != null) {
            windowManager.removeView(viewGroup);
            if (z11) {
                m1426X(panelFeatureState.f1448a, panelFeatureState, null);
            }
        }
        panelFeatureState.f1460m = false;
        panelFeatureState.f1461n = false;
        panelFeatureState.f1462o = false;
        panelFeatureState.f1455h = null;
        panelFeatureState.f1464q = true;
        if (this.f1409N == panelFeatureState) {
            this.f1409N = null;
        }
        if (panelFeatureState.f1448a == 0) {
            m1437b1();
        }
    }

    /* renamed from: b1 */
    public void m1437b1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zM1421U0 = m1421U0();
            if (zM1421U0 && this.f1445x0 == null) {
                this.f1445x0 = C0506l.m1491b(this.f1443w0, this);
            } else {
                if (zM1421U0 || (onBackInvokedCallback = this.f1445x0) == null) {
                    return;
                }
                C0506l.m1492c(this.f1443w0, onBackInvokedCallback);
                this.f1445x0 = null;
            }
        }
    }

    /* renamed from: c0 */
    public final Configuration m1438c0(Context context, int i11, C1591i c1591i, Configuration configuration, boolean z11) {
        int i12 = i11 != 1 ? i11 != 2 ? z11 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i12 | (configuration2.uiMode & (-49));
        if (c1591i != null) {
            m1413Q0(configuration2, c1591i);
        }
        return configuration2;
    }

    /* renamed from: c1 */
    public final void m1439c1(int i11, C1591i c1591i, boolean z11, Configuration configuration) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Resources resources = this.f1422k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i11 | (resources.getConfiguration().uiMode & (-49));
        if (c1591i != null) {
            m1413Q0(configuration2, c1591i);
        }
        resources.updateConfiguration(configuration2, null);
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 26) {
            AbstractC0531r.m1577a(resources);
        }
        int i13 = this.f1416W;
        if (i13 != 0) {
            this.f1422k.setTheme(i13);
            if (i12 >= 23) {
                this.f1422k.getTheme().applyStyle(this.f1416W, true);
            }
        }
        if (z11 && (this.f1421j instanceof Activity)) {
            m1431Z0(configuration2);
        }
    }

    /* renamed from: d0 */
    public final ViewGroup m1440d0() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f1422k.obtainStyledAttributes(AbstractC18824j.f54645A0);
        if (!typedArrayObtainStyledAttributes.hasValue(AbstractC18824j.f54670F0)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(AbstractC18824j.f54715O0, false)) {
            mo1367G(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(AbstractC18824j.f54670F0, false)) {
            mo1367G(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(AbstractC18824j.f54675G0, false)) {
            mo1367G(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(AbstractC18824j.f54680H0, false)) {
            mo1367G(10);
        }
        this.f1405J = typedArrayObtainStyledAttributes.getBoolean(AbstractC18824j.f54650B0, false);
        typedArrayObtainStyledAttributes.recycle();
        m1448j0();
        this.f1424l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1422k);
        if (this.f1406K) {
            viewGroup = this.f1404I ? (ViewGroup) layoutInflaterFrom.inflate(AbstractC18821g.f54617q, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(AbstractC18821g.f54616p, (ViewGroup) null);
        } else if (this.f1405J) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(AbstractC18821g.f54608h, (ViewGroup) null);
            this.f1403H = false;
            this.f1402G = false;
        } else if (this.f1402G) {
            TypedValue typedValue = new TypedValue();
            this.f1422k.getTheme().resolveAttribute(AbstractC18815a.f54463d, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C20334d(this.f1422k, typedValue.resourceId) : this.f1422k).inflate(AbstractC18821g.f54618r, (ViewGroup) null);
            InterfaceC0672t interfaceC0672t = (InterfaceC0672t) viewGroup.findViewById(AbstractC18820f.f54591q);
            this.f1432r = interfaceC0672t;
            interfaceC0672t.setWindowCallback(m1457t0());
            if (this.f1403H) {
                this.f1432r.mo1827i(109);
            }
            if (this.f1400E) {
                this.f1432r.mo1827i(2);
            }
            if (this.f1401F) {
                this.f1432r.mo1827i(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f1402G + ", windowActionBarOverlay: " + this.f1403H + ", android:windowIsFloating: " + this.f1405J + ", windowActionModeOverlay: " + this.f1404I + ", windowNoTitle: " + this.f1406K + " }");
        }
        ViewCompat.m7230R0(viewGroup, new C0496b());
        if (this.f1432r == null) {
            this.f1398C = (TextView) viewGroup.findViewById(AbstractC18820f.f54571S);
        }
        AbstractC0685z0.m2507c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(AbstractC18820f.f54576b);
        ViewGroup viewGroup2 = (ViewGroup) this.f1424l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f1424l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new C0497c());
        return viewGroup;
    }

    /* renamed from: d1 */
    public final int m1441d1(WindowInsetsCompat windowInsetsCompat, Rect rect) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean z11;
        boolean z12;
        int iM7466l = windowInsetsCompat != null ? windowInsetsCompat.m7466l() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.f1440v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z11 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1440v.getLayoutParams();
            if (this.f1440v.isShown()) {
                if (this.f1435s0 == null) {
                    this.f1435s0 = new Rect();
                    this.f1437t0 = new Rect();
                }
                Rect rect2 = this.f1435s0;
                Rect rect3 = this.f1437t0;
                if (windowInsetsCompat == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(windowInsetsCompat.m7464j(), windowInsetsCompat.m7466l(), windowInsetsCompat.m7465k(), windowInsetsCompat.m7463i());
                }
                AbstractC0685z0.m2505a(this.f1397B, rect2, rect3);
                int i11 = rect2.top;
                int i12 = rect2.left;
                int i13 = rect2.right;
                WindowInsetsCompat windowInsetsCompatM7225P = ViewCompat.m7225P(this.f1397B);
                int iM7464j = windowInsetsCompatM7225P == null ? 0 : windowInsetsCompatM7225P.m7464j();
                int iM7465k = windowInsetsCompatM7225P == null ? 0 : windowInsetsCompatM7225P.m7465k();
                if (marginLayoutParams.topMargin == i11 && marginLayoutParams.leftMargin == i12 && marginLayoutParams.rightMargin == i13) {
                    z12 = false;
                } else {
                    marginLayoutParams.topMargin = i11;
                    marginLayoutParams.leftMargin = i12;
                    marginLayoutParams.rightMargin = i13;
                    z12 = true;
                }
                if (i11 <= 0 || this.f1399D != null) {
                    View view = this.f1399D;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i14 = marginLayoutParams2.height;
                        int i15 = marginLayoutParams.topMargin;
                        if (i14 != i15 || marginLayoutParams2.leftMargin != iM7464j || marginLayoutParams2.rightMargin != iM7465k) {
                            marginLayoutParams2.height = i15;
                            marginLayoutParams2.leftMargin = iM7464j;
                            marginLayoutParams2.rightMargin = iM7465k;
                            this.f1399D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f1422k);
                    this.f1399D = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iM7464j;
                    layoutParams.rightMargin = iM7465k;
                    this.f1397B.addView(this.f1399D, -1, layoutParams);
                }
                View view3 = this.f1399D;
                z = view3 != null;
                if (z && view3.getVisibility() != 0) {
                    m1443e1(this.f1399D);
                }
                if (!this.f1404I && z) {
                    iM7466l = 0;
                }
                z11 = z;
                z = z12;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z11 = false;
            } else {
                z11 = false;
                z = false;
            }
            if (z) {
                this.f1440v.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f1399D;
        if (view4 != null) {
            view4.setVisibility(z11 ? 0 : 8);
        }
        return iM7466l;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: e */
    public void mo1375e(View view, ViewGroup.LayoutParams layoutParams) {
        m1447i0();
        ((ViewGroup) this.f1397B.findViewById(R.id.content)).addView(view, layoutParams);
        this.f1425m.m1494c(this.f1424l.getCallback());
    }

    /* renamed from: e0 */
    public void m1442e0() {
        C0545d c0545d;
        InterfaceC0672t interfaceC0672t = this.f1432r;
        if (interfaceC0672t != null) {
            interfaceC0672t.mo1830l();
        }
        if (this.f1442w != null) {
            this.f1424l.getDecorView().removeCallbacks(this.f1444x);
            if (this.f1442w.isShowing()) {
                try {
                    this.f1442w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f1442w = null;
        }
        m1446h0();
        PanelFeatureState panelFeatureStateM1455r0 = m1455r0(0, false);
        if (panelFeatureStateM1455r0 == null || (c0545d = panelFeatureStateM1455r0.f1457j) == null) {
            return;
        }
        c0545d.close();
    }

    /* renamed from: e1 */
    public final void m1443e1(View view) {
        view.setBackgroundColor((ViewCompat.m7235U(view) & 8192) != 0 ? ContextCompat.m6900d(this.f1422k, AbstractC18817c.f54488b) : ContextCompat.m6900d(this.f1422k, AbstractC18817c.f54487a));
    }

    /* renamed from: f0 */
    public boolean m1444f0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f1421j;
        if (((obj instanceof AbstractC1678g.a) || (obj instanceof DialogC0526m)) && (decorView = this.f1424l.getDecorView()) != null && AbstractC1678g.m7593d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f1425m.m1493b(this.f1424l.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? m1398C0(keyCode, keyEvent) : m1401F0(keyCode, keyEvent);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: g */
    public Context mo1377g(Context context) {
        Context context2;
        this.f1411P = true;
        int iM1396A0 = m1396A0(context, m1424W());
        if (AppCompatDelegate.m1362v(context)) {
            AppCompatDelegate.m1353P(context);
        }
        C1591i c1591iM1422V = m1422V(context);
        if (context instanceof ContextThemeWrapper) {
            context2 = context;
            try {
                ((ContextThemeWrapper) context2).applyOverrideConfiguration(m1438c0(context2, iM1396A0, c1591iM1422V, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            context2 = context;
        }
        if (context2 instanceof C20334d) {
            try {
                ((C20334d) context2).m65038a(m1438c0(context2, iM1396A0, c1591iM1422V, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f1393B0) {
            return super.mo1377g(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context2.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationM1438c0 = m1438c0(context2, iM1396A0, c1591iM1422V, !configuration2.equals(configuration3) ? m1395l0(configuration2, configuration3) : null, true);
        C20334d c20334d = new C20334d(context2, AbstractC18823i.f54642e);
        c20334d.m65038a(configurationM1438c0);
        try {
            if (context2.getTheme() != null) {
                AbstractC1576a.f.m7023a(c20334d.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.mo1377g(c20334d);
    }

    /* renamed from: g0 */
    public void m1445g0(int i11) {
        PanelFeatureState panelFeatureStateM1455r0;
        PanelFeatureState panelFeatureStateM1455r02 = m1455r0(i11, true);
        if (panelFeatureStateM1455r02.f1457j != null) {
            Bundle bundle = new Bundle();
            panelFeatureStateM1455r02.f1457j.m1719U(bundle);
            if (bundle.size() > 0) {
                panelFeatureStateM1455r02.f1466s = bundle;
            }
            panelFeatureStateM1455r02.f1457j.m1742i0();
            panelFeatureStateM1455r02.f1457j.clear();
        }
        panelFeatureStateM1455r02.f1465r = true;
        panelFeatureStateM1455r02.f1464q = true;
        if ((i11 != 108 && i11 != 0) || this.f1432r == null || (panelFeatureStateM1455r0 = m1455r0(0, false)) == null) {
            return;
        }
        panelFeatureStateM1455r0.f1460m = false;
        m1409N0(panelFeatureStateM1455r0, null);
    }

    /* renamed from: h0 */
    public void m1446h0() {
        C1683i0 c1683i0 = this.f1446y;
        if (c1683i0 != null) {
            c1683i0.m7623c();
        }
    }

    /* renamed from: i0 */
    public final void m1447i0() {
        if (this.f1396A) {
            return;
        }
        this.f1397B = m1440d0();
        CharSequence charSequenceM1456s0 = m1456s0();
        if (!TextUtils.isEmpty(charSequenceM1456s0)) {
            InterfaceC0672t interfaceC0672t = this.f1432r;
            if (interfaceC0672t != null) {
                interfaceC0672t.setWindowTitle(charSequenceM1456s0);
            } else if (m1407L0() != null) {
                m1407L0().mo1277A(charSequenceM1456s0);
            } else {
                TextView textView = this.f1398C;
                if (textView != null) {
                    textView.setText(charSequenceM1456s0);
                }
            }
        }
        m1418T();
        m1405J0(this.f1397B);
        this.f1396A = true;
        PanelFeatureState panelFeatureStateM1455r0 = m1455r0(0, false);
        if (this.f1413R) {
            return;
        }
        if (panelFeatureStateM1455r0 == null || panelFeatureStateM1455r0.f1457j == null) {
            m1462y0(108);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: j */
    public View mo1378j(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z11;
        if (this.f1439u0 == null) {
            TypedArray typedArrayObtainStyledAttributes = this.f1422k.obtainStyledAttributes(AbstractC18824j.f54645A0);
            String string = typedArrayObtainStyledAttributes.getString(AbstractC18824j.f54665E0);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f1439u0 = new C0528o();
            } else {
                try {
                    this.f1439u0 = (C0528o) this.f1422k.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable unused) {
                    this.f1439u0 = new C0528o();
                }
            }
        }
        boolean z12 = f1395z0;
        boolean zM1419T0 = false;
        if (z12) {
            if (this.f1441v0 == null) {
                this.f1441v0 = new C0529p();
            }
            if (this.f1441v0.m1574a(attributeSet)) {
                z11 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zM1419T0 = m1419T0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zM1419T0 = true;
                }
                z11 = zM1419T0;
            }
        } else {
            z11 = false;
        }
        return this.f1439u0.m1566r(view, str, context, attributeSet, z11, z12, true, C0683y0.m2497c());
    }

    /* renamed from: j0 */
    public final void m1448j0() {
        if (this.f1424l == null) {
            Object obj = this.f1421j;
            if (obj instanceof Activity) {
                m1420U(((Activity) obj).getWindow());
            }
        }
        if (this.f1424l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: k */
    public View mo1379k(int i11) {
        m1447i0();
        return this.f1424l.findViewById(i11);
    }

    /* renamed from: k0 */
    public PanelFeatureState m1449k0(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.f1408M;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i11 = 0; i11 < length; i11++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i11];
            if (panelFeatureState != null && panelFeatureState.f1457j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: m */
    public Context mo1380m() {
        return this.f1422k;
    }

    /* renamed from: m0 */
    public final Context m1450m0() {
        ActionBar actionBarMo1383s = mo1383s();
        Context contextMo1284j = actionBarMo1383s != null ? actionBarMo1383s.mo1284j() : null;
        return contextMo1284j == null ? this.f1422k : contextMo1284j;
    }

    /* renamed from: n0 */
    public final int m1451n0(Context context) throws PackageManager.NameNotFoundException {
        if (!this.f1418Y && (this.f1421j instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                int i11 = Build.VERSION.SDK_INT;
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f1421j.getClass()), i11 >= 29 ? 269221888 : i11 >= 24 ? 786432 : 0);
                if (activityInfo != null) {
                    this.f1417X = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                this.f1417X = 0;
            }
        }
        this.f1418Y = true;
        return this.f1417X;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: o */
    public int mo1381o() {
        return this.f1415V;
    }

    /* renamed from: o0 */
    public final AbstractC0509o m1452o0(Context context) {
        if (this.f1420c0 == null) {
            this.f1420c0 = new C0508n(context);
        }
        return this.f1420c0;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return mo1378j(view, str, context, attributeSet);
    }

    /* renamed from: p0 */
    public final AbstractC0509o m1453p0(Context context) {
        if (this.f1419Z == null) {
            this.f1419Z = new C0510p(C0534u.m1587a(context));
        }
        return this.f1419Z;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: q */
    public MenuInflater mo1382q() {
        if (this.f1428p == null) {
            m1458u0();
            ActionBar actionBar = this.f1427o;
            this.f1428p = new C20337g(actionBar != null ? actionBar.mo1284j() : this.f1422k);
        }
        return this.f1428p;
    }

    /* renamed from: q0 */
    public C1591i m1454q0(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? C0504j.m1486b(configuration) : C1591i.m7084c(C0503i.m1484b(configuration.locale));
    }

    /* renamed from: r0 */
    public PanelFeatureState m1455r0(int i11, boolean z11) {
        PanelFeatureState[] panelFeatureStateArr = this.f1408M;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i11) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i11 + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.f1408M = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i11];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i11);
        panelFeatureStateArr[i11] = panelFeatureState2;
        return panelFeatureState2;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: s */
    public ActionBar mo1383s() {
        m1458u0();
        return this.f1427o;
    }

    /* renamed from: s0 */
    public final CharSequence m1456s0() {
        Object obj = this.f1421j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f1430q;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: t */
    public void mo1384t() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1422k);
        if (layoutInflaterFrom.getFactory() == null) {
            AbstractC1680h.m7610a(layoutInflaterFrom, this);
        } else {
            layoutInflaterFrom.getFactory2();
        }
    }

    /* renamed from: t0 */
    public final Window.Callback m1457t0() {
        return this.f1424l.getCallback();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: u */
    public void mo1385u() {
        if (m1407L0() == null || mo1383s().mo1286l()) {
            return;
        }
        m1462y0(0);
    }

    /* renamed from: u0 */
    public final void m1458u0() {
        m1447i0();
        if (this.f1402G && this.f1427o == null) {
            Object obj = this.f1421j;
            if (obj instanceof Activity) {
                this.f1427o = new C0535v((Activity) this.f1421j, this.f1403H);
            } else if (obj instanceof Dialog) {
                this.f1427o = new C0535v((Dialog) this.f1421j);
            }
            ActionBar actionBar = this.f1427o;
            if (actionBar != null) {
                actionBar.mo1293s(this.f1433r0);
            }
        }
    }

    /* renamed from: v0 */
    public final boolean m1459v0(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.f1456i;
        if (view != null) {
            panelFeatureState.f1455h = view;
            return true;
        }
        if (panelFeatureState.f1457j == null) {
            return false;
        }
        if (this.f1436t == null) {
            this.f1436t = new C0512r();
        }
        View view2 = (View) panelFeatureState.m1464a(this.f1436t);
        panelFeatureState.f1455h = view2;
        return view2 != null;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: w */
    public void mo1386w(Configuration configuration) throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        ActionBar actionBarMo1383s;
        if (this.f1402G && this.f1396A && (actionBarMo1383s = mo1383s()) != null) {
            actionBarMo1383s.mo1287m(configuration);
        }
        C0646g.m2248b().m2255g(this.f1422k);
        this.f1414S = new Configuration(this.f1422k.getResources().getConfiguration());
        m1414R(false, false);
    }

    /* renamed from: w0 */
    public final boolean m1460w0(PanelFeatureState panelFeatureState) {
        panelFeatureState.m1467d(m1450m0());
        panelFeatureState.f1454g = new C0511q(panelFeatureState.f1459l);
        panelFeatureState.f1450c = 81;
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: x */
    public void mo1387x(Bundle bundle) {
        String strM6771c;
        this.f1411P = true;
        m1412Q(false);
        m1448j0();
        Object obj = this.f1421j;
        if (obj instanceof Activity) {
            try {
                strM6771c = AbstractC1536j.m6771c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strM6771c = null;
            }
            if (strM6771c != null) {
                ActionBar actionBarM1407L0 = m1407L0();
                if (actionBarM1407L0 == null) {
                    this.f1433r0 = true;
                } else {
                    actionBarM1407L0.mo1293s(true);
                }
            }
            AppCompatDelegate.m1355d(this);
        }
        this.f1414S = new Configuration(this.f1422k.getResources().getConfiguration());
        this.f1412Q = true;
    }

    /* renamed from: x0 */
    public final boolean m1461x0(PanelFeatureState panelFeatureState) {
        Resources.Theme themeNewTheme;
        Context context = this.f1422k;
        int i11 = panelFeatureState.f1448a;
        if ((i11 == 0 || i11 == 108) && this.f1432r != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(AbstractC18815a.f54463d, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(AbstractC18815a.f54464e, typedValue, true);
            } else {
                theme.resolveAttribute(AbstractC18815a.f54464e, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                C20334d c20334d = new C20334d(context, 0);
                c20334d.getTheme().setTo(themeNewTheme);
                context = c20334d;
            }
        }
        C0545d c0545d = new C0545d(context);
        c0545d.mo1721W(this);
        panelFeatureState.m1466c(c0545d);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1388y() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f1421j
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L9
            androidx.appcompat.app.AppCompatDelegate.m1350E(r3)
        L9:
            boolean r0 = r3.f1423k0
            if (r0 == 0) goto L18
            android.view.Window r0 = r3.f1424l
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.f1431q0
            r0.removeCallbacks(r1)
        L18:
            r0 = 1
            r3.f1413R = r0
            int r0 = r3.f1415V
            r1 = -100
            if (r0 == r1) goto L45
            java.lang.Object r0 = r3.f1421j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L45
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L45
            androidx.collection.g0 r0 = androidx.appcompat.app.AppCompatDelegateImpl.f1394y0
            java.lang.Object r1 = r3.f1421j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f1415V
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L54
        L45:
            androidx.collection.g0 r0 = androidx.appcompat.app.AppCompatDelegateImpl.f1394y0
            java.lang.Object r1 = r3.f1421j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L54:
            androidx.appcompat.app.ActionBar r0 = r3.f1427o
            if (r0 == 0) goto L5b
            r0.mo1288n()
        L5b:
            r3.m1430Z()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.mo1388y():void");
    }

    /* renamed from: y0 */
    public final void m1462y0(int i11) {
        this.f1429p0 = (1 << i11) | this.f1429p0;
        if (this.f1423k0) {
            return;
        }
        ViewCompat.m7286q0(this.f1424l.getDecorView(), this.f1431q0);
        this.f1423k0 = true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: z */
    public void mo1389z(Bundle bundle) {
        m1447i0();
    }

    /* renamed from: z0 */
    public boolean m1463z0() {
        return this.f1447z;
    }

    public AppCompatDelegateImpl(Dialog dialog, InterfaceC0517d interfaceC0517d) {
        this(dialog.getContext(), dialog.getWindow(), interfaceC0517d, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    public AppCompatDelegateImpl(Context context, Window window, InterfaceC0517d interfaceC0517d, Object obj) {
        AppCompatActivity appCompatActivityM1429Y0;
        this.f1446y = null;
        this.f1447z = true;
        this.f1415V = -100;
        this.f1431q0 = new RunnableC0495a();
        this.f1422k = context;
        this.f1426n = interfaceC0517d;
        this.f1421j = obj;
        if (this.f1415V == -100 && (obj instanceof Dialog) && (appCompatActivityM1429Y0 = m1429Y0()) != null) {
            this.f1415V = appCompatActivityM1429Y0.mo1333R1().mo1381o();
        }
        if (this.f1415V == -100) {
            C1390g0 c1390g0 = f1394y0;
            Integer num = (Integer) c1390g0.get(obj.getClass().getName());
            if (num != null) {
                this.f1415V = num.intValue();
                c1390g0.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            m1420U(window);
        }
        C0646g.m2250h();
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$m */
    public class C0507m extends AbstractWindowCallbackC20339i {

        /* renamed from: b */
        public InterfaceC0500f f1480b;

        /* renamed from: c */
        public boolean f1481c;

        /* renamed from: d */
        public boolean f1482d;

        /* renamed from: e */
        public boolean f1483e;

        public C0507m(Window.Callback callback) {
            super(callback);
        }

        /* renamed from: b */
        public boolean m1493b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f1482d = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f1482d = false;
            }
        }

        /* renamed from: c */
        public void m1494c(Window.Callback callback) {
            try {
                this.f1481c = true;
                callback.onContentChanged();
            } finally {
                this.f1481c = false;
            }
        }

        /* renamed from: d */
        public void m1495d(Window.Callback callback, int i11, Menu menu) {
            try {
                this.f1483e = true;
                callback.onPanelClosed(i11, menu);
            } finally {
                this.f1483e = false;
            }
        }

        @Override // p503q0.AbstractWindowCallbackC20339i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return this.f1482d ? m65066a().dispatchKeyEvent(keyEvent) : AppCompatDelegateImpl.this.m1444f0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // p503q0.AbstractWindowCallbackC20339i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.m1400E0(keyEvent.getKeyCode(), keyEvent);
        }

        /* renamed from: e */
        public void m1496e(InterfaceC0500f interfaceC0500f) {
            this.f1480b = interfaceC0500f;
        }

        /* renamed from: f */
        public final ActionMode m1497f(ActionMode.Callback callback) {
            C20336f.a aVar = new C20336f.a(AppCompatDelegateImpl.this.f1422k, callback);
            AbstractC20332b abstractC20332bM1423V0 = AppCompatDelegateImpl.this.m1423V0(aVar);
            if (abstractC20332bM1423V0 != null) {
                return aVar.m65043e(abstractC20332bM1423V0);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f1481c) {
                m65066a().onContentChanged();
            }
        }

        @Override // p503q0.AbstractWindowCallbackC20339i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i11, Menu menu) {
            if (i11 != 0 || (menu instanceof C0545d)) {
                return super.onCreatePanelMenu(i11, menu);
            }
            return false;
        }

        @Override // p503q0.AbstractWindowCallbackC20339i, android.view.Window.Callback
        public View onCreatePanelView(int i11) {
            View viewOnCreatePanelView;
            InterfaceC0500f interfaceC0500f = this.f1480b;
            return (interfaceC0500f == null || (viewOnCreatePanelView = interfaceC0500f.onCreatePanelView(i11)) == null) ? super.onCreatePanelView(i11) : viewOnCreatePanelView;
        }

        @Override // p503q0.AbstractWindowCallbackC20339i, android.view.Window.Callback
        public boolean onMenuOpened(int i11, Menu menu) {
            super.onMenuOpened(i11, menu);
            AppCompatDelegateImpl.this.m1403H0(i11);
            return true;
        }

        @Override // p503q0.AbstractWindowCallbackC20339i, android.view.Window.Callback
        public void onPanelClosed(int i11, Menu menu) {
            if (this.f1483e) {
                m65066a().onPanelClosed(i11, menu);
            } else {
                super.onPanelClosed(i11, menu);
                AppCompatDelegateImpl.this.m1404I0(i11);
            }
        }

        @Override // p503q0.AbstractWindowCallbackC20339i, android.view.Window.Callback
        public boolean onPreparePanel(int i11, View view, Menu menu) {
            C0545d c0545d = menu instanceof C0545d ? (C0545d) menu : null;
            if (i11 == 0 && c0545d == null) {
                return false;
            }
            if (c0545d != null) {
                c0545d.m1736f0(true);
            }
            InterfaceC0500f interfaceC0500f = this.f1480b;
            boolean zOnPreparePanel = interfaceC0500f != null && interfaceC0500f.mo1476a(i11);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i11, view, menu);
            }
            if (c0545d != null) {
                c0545d.m1736f0(false);
            }
            return zOnPreparePanel;
        }

        @Override // p503q0.AbstractWindowCallbackC20339i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i11) {
            C0545d c0545d;
            PanelFeatureState panelFeatureStateM1455r0 = AppCompatDelegateImpl.this.m1455r0(0, true);
            if (panelFeatureStateM1455r0 == null || (c0545d = panelFeatureStateM1455r0.f1457j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i11);
            } else {
                super.onProvideKeyboardShortcuts(list, c0545d, i11);
            }
        }

        @Override // p503q0.AbstractWindowCallbackC20339i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return AppCompatDelegateImpl.this.m1463z0() ? m1497f(callback) : super.onWindowStartingActionMode(callback);
        }

        @Override // p503q0.AbstractWindowCallbackC20339i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i11) {
            if (AppCompatDelegateImpl.this.m1463z0() && i11 == 0) {
                return m1497f(callback);
            }
            return super.onWindowStartingActionMode(callback, i11);
        }
    }
}
