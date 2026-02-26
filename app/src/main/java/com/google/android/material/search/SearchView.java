package com.google.android.material.search;

import a20.C0072c;
import a20.C0076g;
import a20.InterfaceC0071b;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.AbstractC0272a;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import androidx.view.BackEventCompat;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.AbstractC10938a0;
import com.google.android.material.internal.AbstractC10941c;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.internal.C10947f;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import g20.AbstractC14700i;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17638f;
import k10.AbstractC17639g;
import k10.AbstractC17641i;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import p404m0.AbstractC19008a;
import p613t2.AbstractC21672a;
import t10.AbstractC21671a;
import w10.C22625a;

/* loaded from: classes5.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.InterfaceC1499b, InterfaceC0071b {

    /* renamed from: D */
    public static final int f33940D = AbstractC17644l.f51245v;

    /* renamed from: A */
    public boolean f33941A;

    /* renamed from: B */
    public TransitionState f33942B;

    /* renamed from: C */
    public Map f33943C;

    /* renamed from: a */
    public final View f33944a;

    /* renamed from: b */
    public final ClippableRoundedCornerLayout f33945b;

    /* renamed from: c */
    public final View f33946c;

    /* renamed from: d */
    public final View f33947d;

    /* renamed from: e */
    public final FrameLayout f33948e;

    /* renamed from: f */
    public final FrameLayout f33949f;

    /* renamed from: g */
    public final MaterialToolbar f33950g;

    /* renamed from: h */
    public final Toolbar f33951h;

    /* renamed from: i */
    public final TextView f33952i;

    /* renamed from: j */
    public final EditText f33953j;

    /* renamed from: k */
    public final ImageButton f33954k;

    /* renamed from: l */
    public final View f33955l;

    /* renamed from: m */
    public final TouchObserverFrameLayout f33956m;

    /* renamed from: n */
    public final boolean f33957n;

    /* renamed from: o */
    public final C11015u f33958o;

    /* renamed from: p */
    public final C0072c f33959p;

    /* renamed from: q */
    public final boolean f33960q;

    /* renamed from: r */
    public final C22625a f33961r;

    /* renamed from: s */
    public final Set f33962s;

    /* renamed from: t */
    public SearchBar f33963t;

    /* renamed from: u */
    public int f33964u;

    /* renamed from: v */
    public boolean f33965v;

    /* renamed from: w */
    public boolean f33966w;

    /* renamed from: x */
    public boolean f33967x;

    /* renamed from: y */
    public final int f33968y;

    /* renamed from: z */
    public boolean f33969z;

    public static class Behavior extends CoordinatorLayout.AbstractC1500c {
        public Behavior() {
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: I, reason: merged with bridge method [inline-methods] */
        public boolean mo6540l(CoordinatorLayout coordinatorLayout, SearchView searchView, View view) {
            if (searchView.m39394x() || !(view instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view);
            return false;
        }

        public Behavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10993a();

        /* renamed from: c */
        public String f33970c;

        /* renamed from: d */
        public int f33971d;

        /* renamed from: com.google.android.material.search.SearchView$SavedState$a */
        public class C10993a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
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

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeString(this.f33970c);
            parcel.writeInt(this.f33971d);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f33970c = parcel.readString();
            this.f33971d = parcel.readInt();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public enum TransitionState {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    /* renamed from: com.google.android.material.search.SearchView$a */
    public class C10994a implements TextWatcher {
        public C10994a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            SearchView.this.f33954k.setVisibility(charSequence.length() > 0 ? 0 : 8);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        int i12 = f33940D;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        this.f33959p = new C0072c(this);
        this.f33962s = new LinkedHashSet();
        this.f33964u = 16;
        this.f33942B = TransitionState.HIDDEN;
        Context context2 = getContext();
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context2, attributeSet, AbstractC17645m.f51315E8, i11, i12, new int[0]);
        this.f33968y = typedArrayM39242i.getColor(AbstractC17645m.f51427M8, 0);
        int resourceId = typedArrayM39242i.getResourceId(AbstractC17645m.f51441N8, -1);
        int resourceId2 = typedArrayM39242i.getResourceId(AbstractC17645m.f51329F8, -1);
        String string = typedArrayM39242i.getString(AbstractC17645m.f51343G8);
        String string2 = typedArrayM39242i.getString(AbstractC17645m.f51357H8);
        String string3 = typedArrayM39242i.getString(AbstractC17645m.f51469P8);
        boolean z11 = typedArrayM39242i.getBoolean(AbstractC17645m.f51483Q8, false);
        this.f33965v = typedArrayM39242i.getBoolean(AbstractC17645m.f51385J8, true);
        this.f33966w = typedArrayM39242i.getBoolean(AbstractC17645m.f51371I8, true);
        boolean z12 = typedArrayM39242i.getBoolean(AbstractC17645m.f51455O8, false);
        this.f33967x = typedArrayM39242i.getBoolean(AbstractC17645m.f51399K8, true);
        this.f33960q = typedArrayM39242i.getBoolean(AbstractC17645m.f51413L8, true);
        typedArrayM39242i.recycle();
        LayoutInflater.from(context2).inflate(AbstractC17641i.f51126J, this);
        this.f33957n = true;
        this.f33944a = findViewById(AbstractC17639g.f51072d0);
        this.f33945b = (ClippableRoundedCornerLayout) findViewById(AbstractC17639g.f51070c0);
        this.f33946c = findViewById(AbstractC17639g.f51060V);
        this.f33947d = findViewById(AbstractC17639g.f51076f0);
        this.f33948e = (FrameLayout) findViewById(AbstractC17639g.f51068b0);
        this.f33949f = (FrameLayout) findViewById(AbstractC17639g.f51080h0);
        this.f33950g = (MaterialToolbar) findViewById(AbstractC17639g.f51078g0);
        this.f33951h = (Toolbar) findViewById(AbstractC17639g.f51064Z);
        this.f33952i = (TextView) findViewById(AbstractC17639g.f51074e0);
        this.f33953j = (EditText) findViewById(AbstractC17639g.f51066a0);
        this.f33954k = (ImageButton) findViewById(AbstractC17639g.f51061W);
        this.f33955l = findViewById(AbstractC17639g.f51063Y);
        this.f33956m = (TouchObserverFrameLayout) findViewById(AbstractC17639g.f51062X);
        this.f33958o = new C11015u(this);
        this.f33961r = new C22625a(context2);
        m39376I();
        m39370C();
        setUpHeaderLayout(resourceId);
        setSearchPrefixText(string3);
        m39374G(resourceId2, string, string2);
        m39369B(z11, z12);
        m39371D();
        m39372E();
        m39375H();
    }

    /* renamed from: f */
    public static /* synthetic */ WindowInsetsCompat m39359f(ViewGroup.MarginLayoutParams marginLayoutParams, int i11, int i12, View view, WindowInsetsCompat windowInsetsCompat) {
        marginLayoutParams.leftMargin = i11 + windowInsetsCompat.m7464j();
        marginLayoutParams.rightMargin = i12 + windowInsetsCompat.m7465k();
        return windowInsetsCompat;
    }

    /* renamed from: g */
    public static /* synthetic */ boolean m39360g(SearchView searchView, View view, MotionEvent motionEvent) {
        if (!searchView.m39389s()) {
            return false;
        }
        searchView.m39386p();
        return false;
    }

    @Nullable
    private Window getActivityWindow() {
        Activity activityM39104a = AbstractC10941c.m39104a(getContext());
        if (activityM39104a == null) {
            return null;
        }
        return activityM39104a.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.f33963t;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(AbstractC17637e.f50947N);
    }

    @Px
    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", ConstantDeviceInfo.APP_PLATFORM);
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: h */
    public static /* synthetic */ void m39361h(SearchView searchView) {
        searchView.f33953j.clearFocus();
        SearchBar searchBar = searchView.f33963t;
        if (searchBar != null) {
            searchBar.requestFocus();
        }
        AbstractC10946e0.m39127n(searchView.f33953j, searchView.f33969z);
    }

    /* renamed from: i */
    public static /* synthetic */ void m39362i(SearchView searchView) {
        if (searchView.f33953j.requestFocus()) {
            searchView.f33953j.sendAccessibilityEvent(8);
        }
        AbstractC10946e0.m39132s(searchView.f33953j, searchView.f33969z);
    }

    /* renamed from: j */
    public static /* synthetic */ void m39363j(SearchView searchView, View view) {
        searchView.m39387q();
        searchView.m39396z();
    }

    /* renamed from: k */
    public static /* synthetic */ WindowInsetsCompat m39364k(SearchView searchView, View view, WindowInsetsCompat windowInsetsCompat, AbstractC10946e0.e eVar) {
        boolean zM39128o = AbstractC10946e0.m39128o(searchView.f33950g);
        searchView.f33950g.setPadding((zM39128o ? eVar.f33752c : eVar.f33750a) + windowInsetsCompat.m7464j(), eVar.f33751b, (zM39128o ? eVar.f33750a : eVar.f33752c) + windowInsetsCompat.m7465k(), eVar.f33753d);
        return windowInsetsCompat;
    }

    /* renamed from: l */
    public static /* synthetic */ WindowInsetsCompat m39365l(SearchView searchView, View view, WindowInsetsCompat windowInsetsCompat) {
        searchView.getClass();
        int iM7466l = windowInsetsCompat.m7466l();
        searchView.setUpStatusBarSpacer(iM7466l);
        if (!searchView.f33941A) {
            searchView.setStatusBarSpacerEnabledInternal(iM7466l > 0);
        }
        return windowInsetsCompat;
    }

    /* renamed from: m */
    public static /* synthetic */ boolean m39366m(View view, MotionEvent motionEvent) {
        return true;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z11) {
        this.f33947d.setVisibility(z11 ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f11) {
        C22625a c22625a = this.f33961r;
        if (c22625a == null || this.f33946c == null) {
            return;
        }
        this.f33946c.setBackgroundColor(c22625a.m72042c(this.f33968y, f11));
    }

    private void setUpHeaderLayout(int i11) {
        if (i11 != -1) {
            m39385o(LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) this.f33948e, false));
        }
    }

    private void setUpStatusBarSpacer(@Px int i11) {
        if (this.f33947d.getLayoutParams().height != i11) {
            this.f33947d.getLayoutParams().height = i11;
            this.f33947d.requestLayout();
        }
    }

    /* renamed from: A */
    public final void m39368A(TransitionState transitionState, boolean z11) {
        if (this.f33942B.equals(transitionState)) {
            return;
        }
        if (z11) {
            if (transitionState == TransitionState.SHOWN) {
                setModalForAccessibility(true);
            } else if (transitionState == TransitionState.HIDDEN) {
                setModalForAccessibility(false);
            }
        }
        this.f33942B = transitionState;
        Iterator it = new LinkedHashSet(this.f33962s).iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
        m39381N(transitionState);
    }

    /* renamed from: B */
    public final void m39369B(boolean z11, boolean z12) {
        if (z12) {
            this.f33950g.setNavigationIcon((Drawable) null);
            return;
        }
        this.f33950g.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.search.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f33990a.m39388r();
            }
        });
        if (z11) {
            DrawerArrowDrawable drawerArrowDrawable = new DrawerArrowDrawable(getContext());
            drawerArrowDrawable.setColor(AbstractC21671a.m69419d(this, AbstractC17635c.f50886o));
            this.f33950g.setNavigationIcon(drawerArrowDrawable);
        }
    }

    /* renamed from: C */
    public final void m39370C() {
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
    }

    /* renamed from: D */
    public final void m39371D() {
        this.f33954k.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.search.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchView.m39363j(this.f33992a, view);
            }
        });
        this.f33953j.addTextChangedListener(new C10994a());
    }

    /* renamed from: E */
    public final void m39372E() {
        this.f33956m.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.search.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchView.m39360g(this.f33989a, view, motionEvent);
            }
        });
    }

    /* renamed from: F */
    public final void m39373F() {
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f33955l.getLayoutParams();
        final int i11 = marginLayoutParams.leftMargin;
        final int i12 = marginLayoutParams.rightMargin;
        ViewCompat.m7230R0(this.f33955l, new InterfaceC1706u() { // from class: com.google.android.material.search.c
            @Override // androidx.core.view.InterfaceC1706u
            /* renamed from: x0 */
            public final WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
                return SearchView.m39359f(marginLayoutParams, i11, i12, view, windowInsetsCompat);
            }
        });
    }

    /* renamed from: G */
    public final void m39374G(int i11, String str, String str2) {
        if (i11 != -1) {
            TextViewCompat.m7799q(this.f33953j, i11);
        }
        this.f33953j.setText(str);
        this.f33953j.setHint(str2);
    }

    /* renamed from: H */
    public final void m39375H() {
        m39378K();
        m39373F();
        m39377J();
    }

    /* renamed from: I */
    public final void m39376I() {
        this.f33945b.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.search.i
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchView.m39366m(view, motionEvent);
            }
        });
    }

    /* renamed from: J */
    public final void m39377J() {
        setUpStatusBarSpacer(getStatusBarHeight());
        ViewCompat.m7230R0(this.f33947d, new InterfaceC1706u() { // from class: com.google.android.material.search.f
            @Override // androidx.core.view.InterfaceC1706u
            /* renamed from: x0 */
            public final WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
                return SearchView.m39365l(this.f33986a, view, windowInsetsCompat);
            }
        });
    }

    /* renamed from: K */
    public final void m39378K() {
        AbstractC10946e0.m39119f(this.f33950g, new AbstractC10946e0.d() { // from class: com.google.android.material.search.e
            @Override // com.google.android.material.internal.AbstractC10946e0.d
            /* renamed from: a */
            public final WindowInsetsCompat mo38119a(View view, WindowInsetsCompat windowInsetsCompat, AbstractC10946e0.e eVar) {
                return SearchView.m39364k(this.f33985a, view, windowInsetsCompat, eVar);
            }
        });
    }

    /* renamed from: L */
    public void m39379L() {
        if (this.f33942B.equals(TransitionState.SHOWN) || this.f33942B.equals(TransitionState.SHOWING)) {
            return;
        }
        this.f33958o.m39432U();
    }

    /* renamed from: M */
    public final void m39380M(ViewGroup viewGroup, boolean z11) {
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (childAt != this) {
                if (childAt.findViewById(this.f33945b.getId()) != null) {
                    m39380M((ViewGroup) childAt, z11);
                } else if (z11) {
                    this.f33943C.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    ViewCompat.m7220M0(childAt, 4);
                } else {
                    Map map = this.f33943C;
                    if (map != null && map.containsKey(childAt)) {
                        ViewCompat.m7220M0(childAt, ((Integer) this.f33943C.get(childAt)).intValue());
                    }
                }
            }
        }
    }

    /* renamed from: N */
    public final void m39381N(TransitionState transitionState) {
        if (this.f33963t == null || !this.f33960q) {
            return;
        }
        if (transitionState.equals(TransitionState.SHOWN)) {
            this.f33959p.m174c();
        } else if (transitionState.equals(TransitionState.HIDDEN)) {
            this.f33959p.m177f();
        }
    }

    /* renamed from: O */
    public final void m39382O() {
        MaterialToolbar materialToolbar = this.f33950g;
        if (materialToolbar == null || m39393w(materialToolbar)) {
            return;
        }
        int defaultNavigationIconResource = getDefaultNavigationIconResource();
        if (this.f33963t == null) {
            this.f33950g.setNavigationIcon(defaultNavigationIconResource);
            return;
        }
        Drawable drawableM69447r = AbstractC21672a.m69447r(AbstractC19008a.m60966b(getContext(), defaultNavigationIconResource).mutate());
        if (this.f33950g.getNavigationIconTint() != null) {
            AbstractC21672a.m69443n(drawableM69447r, this.f33950g.getNavigationIconTint().intValue());
        }
        this.f33950g.setNavigationIcon(new C10947f(this.f33963t.getNavigationIcon(), drawableM69447r));
        m39383P();
    }

    /* renamed from: P */
    public final void m39383P() {
        ImageButton imageButtonM39003d = AbstractC10938a0.m39003d(this.f33950g);
        if (imageButtonM39003d == null) {
            return;
        }
        int i11 = this.f33945b.getVisibility() == 0 ? 1 : 0;
        Drawable drawableM69446q = AbstractC21672a.m69446q(imageButtonM39003d.getDrawable());
        if (drawableM69446q instanceof DrawerArrowDrawable) {
            ((DrawerArrowDrawable) drawableM69446q).setProgress(i11);
        }
        if (drawableM69446q instanceof C10947f) {
            ((C10947f) drawableM69446q).setProgress(i11);
        }
    }

    /* renamed from: Q */
    public void m39384Q() {
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.f33964u = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // a20.InterfaceC0071b
    /* renamed from: a */
    public void mo168a() {
        if (m39391u() || this.f33963t == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        this.f33958o.m39444o();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (this.f33957n) {
            this.f33956m.addView(view, i11, layoutParams);
        } else {
            super.addView(view, i11, layoutParams);
        }
    }

    @Override // a20.InterfaceC0071b
    /* renamed from: b */
    public void mo169b(BackEventCompat backEventCompat) {
        if (m39391u() || this.f33963t == null) {
            return;
        }
        this.f33958o.m39433V(backEventCompat);
    }

    @Override // a20.InterfaceC0071b
    /* renamed from: c */
    public void mo170c(BackEventCompat backEventCompat) {
        if (m39391u() || this.f33963t == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        this.f33958o.m39438a0(backEventCompat);
    }

    @Override // a20.InterfaceC0071b
    /* renamed from: d */
    public void mo171d() {
        if (m39391u()) {
            return;
        }
        BackEventCompat backEventCompatM39425N = this.f33958o.m39425N();
        if (Build.VERSION.SDK_INT < 34 || this.f33963t == null || backEventCompatM39425N == null) {
            m39388r();
        } else {
            this.f33958o.m39445p();
        }
    }

    @VisibleForTesting
    public C0076g getBackHelper() {
        return this.f33958o.m39447r();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC1499b
    @NonNull
    public CoordinatorLayout.AbstractC1500c getBehavior() {
        return new Behavior();
    }

    @NonNull
    public TransitionState getCurrentTransitionState() {
        return this.f33942B;
    }

    @DrawableRes
    @RestrictTo
    public int getDefaultNavigationIconResource() {
        return AbstractC17638f.f51027b;
    }

    @NonNull
    public EditText getEditText() {
        return this.f33953j;
    }

    @Nullable
    public CharSequence getHint() {
        return this.f33953j.getHint();
    }

    @NonNull
    public TextView getSearchPrefix() {
        return this.f33952i;
    }

    @Nullable
    public CharSequence getSearchPrefixText() {
        return this.f33952i.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.f33964u;
    }

    @NonNull
    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.f33953j.getText();
    }

    @NonNull
    public Toolbar getToolbar() {
        return this.f33950g;
    }

    /* renamed from: o */
    public void m39385o(View view) {
        this.f33948e.addView(view);
        this.f33948e.setVisibility(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC14700i.m51800e(this);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m39384Q();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m7910a());
        setText(savedState.f33970c);
        setVisible(savedState.f33971d == 0);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Editable text = getText();
        savedState.f33970c = text == null ? null : text.toString();
        savedState.f33971d = this.f33945b.getVisibility();
        return savedState;
    }

    /* renamed from: p */
    public void m39386p() {
        this.f33953j.post(new Runnable() { // from class: com.google.android.material.search.l
            @Override // java.lang.Runnable
            public final void run() {
                SearchView.m39361h(this.f33991a);
            }
        });
    }

    /* renamed from: q */
    public void m39387q() {
        this.f33953j.setText("");
    }

    /* renamed from: r */
    public void m39388r() {
        if (this.f33942B.equals(TransitionState.HIDDEN) || this.f33942B.equals(TransitionState.HIDING)) {
            return;
        }
        this.f33958o.m39424M();
    }

    /* renamed from: s */
    public boolean m39389s() {
        return this.f33964u == 48;
    }

    public void setAnimatedNavigationIcon(boolean z11) {
        this.f33965v = z11;
    }

    public void setAutoShowKeyboard(boolean z11) {
        this.f33967x = z11;
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f11) {
        super.setElevation(f11);
        setUpBackgroundViewElevationOverlay(f11);
    }

    public void setHint(@Nullable CharSequence charSequence) {
        this.f33953j.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z11) {
        this.f33966w = z11;
    }

    public void setModalForAccessibility(boolean z11) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z11) {
            this.f33943C = new HashMap(viewGroup.getChildCount());
        }
        m39380M(viewGroup, z11);
        if (z11) {
            return;
        }
        this.f33943C = null;
    }

    public void setOnMenuItemClickListener(@Nullable Toolbar.InterfaceC0632h interfaceC0632h) {
        this.f33950g.setOnMenuItemClickListener(interfaceC0632h);
    }

    public void setSearchPrefixText(@Nullable CharSequence charSequence) {
        this.f33952i.setText(charSequence);
        this.f33952i.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @RestrictTo
    public void setStatusBarSpacerEnabled(boolean z11) {
        this.f33941A = true;
        setStatusBarSpacerEnabledInternal(z11);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(@Nullable CharSequence charSequence) {
        this.f33953j.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z11) {
        this.f33950g.setTouchscreenBlocksFocus(z11);
    }

    public void setTransitionState(@NonNull TransitionState transitionState) {
        m39368A(transitionState, true);
    }

    @RestrictTo
    public void setUseWindowInsetsController(boolean z11) {
        this.f33969z = z11;
    }

    public void setVisible(boolean z11) {
        boolean z12 = this.f33945b.getVisibility() == 0;
        this.f33945b.setVisibility(z11 ? 0 : 8);
        m39383P();
        m39368A(z11 ? TransitionState.SHOWN : TransitionState.HIDDEN, z12 != z11);
    }

    public void setupWithSearchBar(@Nullable SearchBar searchBar) {
        this.f33963t = searchBar;
        this.f33958o.m39430S(searchBar);
        if (searchBar != null) {
            searchBar.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.search.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f33987a.m39379L();
                }
            });
            if (Build.VERSION.SDK_INT >= 34) {
                try {
                    searchBar.setHandwritingDelegatorCallback(new Runnable() { // from class: com.google.android.material.search.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f33988a.m39379L();
                        }
                    });
                    this.f33953j.setIsHandwritingDelegate(true);
                } catch (LinkageError unused) {
                }
            }
        }
        m39382O();
        m39370C();
        m39381N(getCurrentTransitionState());
    }

    /* renamed from: t */
    public boolean m39390t() {
        return this.f33965v;
    }

    /* renamed from: u */
    public final boolean m39391u() {
        return this.f33942B.equals(TransitionState.HIDDEN) || this.f33942B.equals(TransitionState.HIDING);
    }

    /* renamed from: v */
    public boolean m39392v() {
        return this.f33966w;
    }

    /* renamed from: w */
    public final boolean m39393w(Toolbar toolbar) {
        return AbstractC21672a.m69446q(toolbar.getNavigationIcon()) instanceof DrawerArrowDrawable;
    }

    /* renamed from: x */
    public boolean m39394x() {
        return this.f33963t != null;
    }

    /* renamed from: y */
    public void m39395y() {
        this.f33953j.postDelayed(new Runnable() { // from class: com.google.android.material.search.d
            @Override // java.lang.Runnable
            public final void run() {
                SearchView.m39362i(this.f33984a);
            }
        }, 100L);
    }

    /* renamed from: z */
    public void m39396z() {
        if (this.f33967x) {
            m39395y();
        }
    }

    public void setHint(@StringRes int i11) {
        this.f33953j.setHint(i11);
    }

    public void setText(@StringRes int i11) {
        this.f33953j.setText(i11);
    }
}
