package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p145d3.AbstractC13958a;
import p378l0.AbstractC18815a;
import p378l0.AbstractC18818d;
import p378l0.AbstractC18820f;
import p378l0.AbstractC18821g;
import p378l0.AbstractC18822h;
import p378l0.AbstractC18824j;
import p503q0.InterfaceC20333c;

/* loaded from: classes3.dex */
public class SearchView extends LinearLayoutCompat implements InterfaceC20333c {

    /* renamed from: C0 */
    public static final C0620o f2098C0;

    /* renamed from: A */
    public Rect f2099A;

    /* renamed from: A0 */
    public final AdapterView.OnItemSelectedListener f2100A0;

    /* renamed from: B */
    public int[] f2101B;

    /* renamed from: B0 */
    public TextWatcher f2102B0;

    /* renamed from: C */
    public int[] f2103C;

    /* renamed from: D */
    public final ImageView f2104D;

    /* renamed from: E */
    public final Drawable f2105E;

    /* renamed from: F */
    public final int f2106F;

    /* renamed from: G */
    public final int f2107G;

    /* renamed from: H */
    public final Intent f2108H;

    /* renamed from: I */
    public final Intent f2109I;

    /* renamed from: J */
    public final CharSequence f2110J;

    /* renamed from: K */
    public View.OnFocusChangeListener f2111K;

    /* renamed from: L */
    public View.OnClickListener f2112L;

    /* renamed from: M */
    public boolean f2113M;

    /* renamed from: N */
    public boolean f2114N;

    /* renamed from: O */
    public AbstractC13958a f2115O;

    /* renamed from: P */
    public boolean f2116P;

    /* renamed from: Q */
    public CharSequence f2117Q;

    /* renamed from: R */
    public boolean f2118R;

    /* renamed from: S */
    public boolean f2119S;

    /* renamed from: V */
    public int f2120V;

    /* renamed from: W */
    public boolean f2121W;

    /* renamed from: c0 */
    public CharSequence f2122c0;

    /* renamed from: k0 */
    public CharSequence f2123k0;

    /* renamed from: p */
    public final SearchAutoComplete f2124p;

    /* renamed from: p0 */
    public boolean f2125p0;

    /* renamed from: q */
    public final View f2126q;

    /* renamed from: q0 */
    public int f2127q0;

    /* renamed from: r */
    public final View f2128r;

    /* renamed from: r0 */
    public SearchableInfo f2129r0;

    /* renamed from: s */
    public final View f2130s;

    /* renamed from: s0 */
    public Bundle f2131s0;

    /* renamed from: t */
    public final ImageView f2132t;

    /* renamed from: t0 */
    public final Runnable f2133t0;

    /* renamed from: u */
    public final ImageView f2134u;

    /* renamed from: u0 */
    public Runnable f2135u0;

    /* renamed from: v */
    public final ImageView f2136v;

    /* renamed from: v0 */
    public final WeakHashMap f2137v0;

    /* renamed from: w */
    public final ImageView f2138w;

    /* renamed from: w0 */
    public final View.OnClickListener f2139w0;

    /* renamed from: x */
    public final View f2140x;

    /* renamed from: x0 */
    public View.OnKeyListener f2141x0;

    /* renamed from: y */
    public C0621p f2142y;

    /* renamed from: y0 */
    public final TextView.OnEditorActionListener f2143y0;

    /* renamed from: z */
    public Rect f2144z;

    /* renamed from: z0 */
    public final AdapterView.OnItemClickListener f2145z0;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0604a();

        /* renamed from: c */
        public boolean f2146c;

        /* renamed from: androidx.appcompat.widget.SearchView$SavedState$a */
        public class C0604a implements Parcelable.ClassLoaderCreator {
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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f2146c + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeValue(Boolean.valueOf(this.f2146c));
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2146c = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    @RestrictTo
    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* renamed from: e */
        public int f2147e;

        /* renamed from: f */
        public SearchView f2148f;

        /* renamed from: g */
        public boolean f2149g;

        /* renamed from: h */
        public final Runnable f2150h;

        /* renamed from: androidx.appcompat.widget.SearchView$SearchAutoComplete$a */
        public class RunnableC0605a implements Runnable {
            public RunnableC0605a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.m2060d();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, AbstractC18815a.f54472m);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i11 = configuration.screenWidthDp;
            int i12 = configuration.screenHeightDp;
            if (i11 >= 960 && i12 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i11 < 600) {
                return (i11 < 640 || i12 < 480) ? 160 : 192;
            }
            return 192;
        }

        /* renamed from: b */
        public void m2058b() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.f2098C0.m2066c(this);
                return;
            }
            C0616k.m2062b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        /* renamed from: c */
        public boolean m2059c() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        /* renamed from: d */
        public void m2060d() {
            if (this.f2149g) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f2149g = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f2147e <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f2149g) {
                removeCallbacks(this.f2150h);
                post(this.f2150h);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onFocusChanged(boolean z11, int i11, Rect rect) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            super.onFocusChanged(z11, i11, rect);
            this.f2148f.m2038U();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i11, KeyEvent keyEvent) {
            if (i11 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f2148f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i11, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            super.onWindowFocusChanged(z11);
            if (z11 && this.f2148f.hasFocus() && getVisibility() == 0) {
                this.f2149g = true;
                if (SearchView.m2018H(getContext())) {
                    m2058b();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z11) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z11) {
                this.f2149g = false;
                removeCallbacks(this.f2150h);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f2149g = true;
                    return;
                }
                this.f2149g = false;
                removeCallbacks(this.f2150h);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f2148f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i11) {
            super.setThreshold(i11);
            this.f2147e = i11;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i11) {
            super(context, attributeSet, i11);
            this.f2150h = new RunnableC0605a();
            this.f2147e = getThreshold();
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$a */
    public class C0606a implements TextWatcher {
        public C0606a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            SearchView.this.m2037T(charSequence);
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$b */
    public class RunnableC0607b implements Runnable {
        public RunnableC0607b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.m2044a0();
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$c */
    public class RunnableC0608c implements Runnable {
        public RunnableC0608c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC13958a abstractC13958a = SearchView.this.f2115O;
            if (abstractC13958a instanceof ViewOnClickListenerC0653j0) {
                abstractC13958a.mo2287a(null);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$d */
    public class ViewOnFocusChangeListenerC0609d implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC0609d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z11) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f2111K;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z11);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$e */
    public class ViewOnLayoutChangeListenerC0610e implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC0610e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            SearchView.this.m2051w();
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$f */
    public class ViewOnClickListenerC0611f implements View.OnClickListener {
        public ViewOnClickListenerC0611f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            SearchView searchView = SearchView.this;
            if (view == searchView.f2132t) {
                searchView.m2034Q();
                return;
            }
            if (view == searchView.f2136v) {
                searchView.m2030M();
                return;
            }
            if (view == searchView.f2134u) {
                searchView.m2035R();
            } else if (view == searchView.f2138w) {
                searchView.m2039V();
            } else if (view == searchView.f2124p) {
                searchView.m2021C();
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$g */
    public class ViewOnKeyListenerC0612g implements View.OnKeyListener {
        public ViewOnKeyListenerC0612g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i11, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f2129r0 == null) {
                return false;
            }
            if (searchView.f2124p.isPopupShowing() && SearchView.this.f2124p.getListSelection() != -1) {
                return SearchView.this.m2036S(view, i11, keyEvent);
            }
            if (SearchView.this.f2124p.m2059c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i11 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.m2028K(0, null, searchView2.f2124p.getText().toString());
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$h */
    public class C0613h implements TextView.OnEditorActionListener {
        public C0613h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            SearchView.this.m2035R();
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$i */
    public class C0614i implements AdapterView.OnItemClickListener {
        public C0614i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
            SearchView.this.m2031N(i11, 0, null);
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$j */
    public class C0615j implements AdapterView.OnItemSelectedListener {
        public C0615j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i11, long j11) {
            SearchView.this.m2032O(i11);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$k */
    public static class C0616k {
        /* renamed from: a */
        public static void m2061a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        /* renamed from: b */
        public static void m2062b(SearchAutoComplete searchAutoComplete, int i11) {
            searchAutoComplete.setInputMethodMode(i11);
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$l */
    public interface InterfaceC0617l {
    }

    /* renamed from: androidx.appcompat.widget.SearchView$m */
    public interface InterfaceC0618m {
    }

    /* renamed from: androidx.appcompat.widget.SearchView$n */
    public interface InterfaceC0619n {
    }

    /* renamed from: androidx.appcompat.widget.SearchView$o */
    public static class C0620o {

        /* renamed from: a */
        public Method f2162a;

        /* renamed from: b */
        public Method f2163b;

        /* renamed from: c */
        public Method f2164c;

        public C0620o() throws NoSuchMethodException, SecurityException {
            this.f2162a = null;
            this.f2163b = null;
            this.f2164c = null;
            m2063d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                this.f2162a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                this.f2163b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f2164c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        /* renamed from: d */
        public static void m2063d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        /* renamed from: a */
        public void m2064a(AutoCompleteTextView autoCompleteTextView) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            m2063d();
            Method method = this.f2163b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: b */
        public void m2065b(AutoCompleteTextView autoCompleteTextView) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            m2063d();
            Method method = this.f2162a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: c */
        public void m2066c(AutoCompleteTextView autoCompleteTextView) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            m2063d();
            Method method = this.f2164c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.SearchView$p */
    public static class C0621p extends TouchDelegate {

        /* renamed from: a */
        public final View f2165a;

        /* renamed from: b */
        public final Rect f2166b;

        /* renamed from: c */
        public final Rect f2167c;

        /* renamed from: d */
        public final Rect f2168d;

        /* renamed from: e */
        public final int f2169e;

        /* renamed from: f */
        public boolean f2170f;

        public C0621p(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f2169e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f2166b = new Rect();
            this.f2168d = new Rect();
            this.f2167c = new Rect();
            m2067a(rect, rect2);
            this.f2165a = view;
        }

        /* renamed from: a */
        public void m2067a(Rect rect, Rect rect2) {
            this.f2166b.set(rect);
            this.f2168d.set(rect);
            Rect rect3 = this.f2168d;
            int i11 = this.f2169e;
            rect3.inset(-i11, -i11);
            this.f2167c.set(rect2);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z11;
            boolean z12;
            int x11 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z13 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z12 = this.f2170f;
                    if (z12 && !this.f2168d.contains(x11, y11)) {
                        z13 = z12;
                        z11 = false;
                    }
                } else {
                    if (action == 3) {
                        z12 = this.f2170f;
                        this.f2170f = false;
                    }
                    z11 = true;
                    z13 = false;
                }
                z13 = z12;
                z11 = true;
            } else {
                if (this.f2166b.contains(x11, y11)) {
                    this.f2170f = true;
                    z11 = true;
                }
                z11 = true;
                z13 = false;
            }
            if (!z13) {
                return false;
            }
            if (!z11 || this.f2167c.contains(x11, y11)) {
                Rect rect = this.f2167c;
                motionEvent.setLocation(x11 - rect.left, y11 - rect.top);
            } else {
                motionEvent.setLocation(this.f2165a.getWidth() / 2, this.f2165a.getHeight() / 2);
            }
            return this.f2165a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f2098C0 = Build.VERSION.SDK_INT < 29 ? new C0620o() : null;
    }

    public SearchView(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: H */
    public static boolean m2018H(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(AbstractC18818d.f54499e);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(AbstractC18818d.f54500f);
    }

    private void setQuery(CharSequence charSequence) {
        this.f2124p.setText(charSequence);
        this.f2124p.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    /* renamed from: A */
    public final Intent m2019A(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    /* renamed from: B */
    public final void m2020B() {
        this.f2124p.dismissDropDown();
    }

    /* renamed from: C */
    public void m2021C() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 29) {
            C0616k.m2061a(this.f2124p);
            return;
        }
        C0620o c0620o = f2098C0;
        c0620o.m2065b(this.f2124p);
        c0620o.m2064a(this.f2124p);
    }

    /* renamed from: D */
    public final void m2022D(View view, Rect rect) {
        view.getLocationInWindow(this.f2101B);
        getLocationInWindow(this.f2103C);
        int[] iArr = this.f2101B;
        int i11 = iArr[1];
        int[] iArr2 = this.f2103C;
        int i12 = i11 - iArr2[1];
        int i13 = iArr[0] - iArr2[0];
        rect.set(i13, i12, view.getWidth() + i13, view.getHeight() + i12);
    }

    /* renamed from: E */
    public final CharSequence m2023E(CharSequence charSequence) {
        if (!this.f2113M || this.f2105E == null) {
            return charSequence;
        }
        int textSize = (int) (this.f2124p.getTextSize() * 1.25d);
        this.f2105E.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f2105E), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    /* renamed from: F */
    public final boolean m2024F() {
        SearchableInfo searchableInfo = this.f2129r0;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            Intent intent = this.f2129r0.getVoiceSearchLaunchWebSearch() ? this.f2108H : this.f2129r0.getVoiceSearchLaunchRecognizer() ? this.f2109I : null;
            if (intent != null && getContext().getPackageManager().resolveActivity(intent, 65536) != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: G */
    public boolean m2025G() {
        return this.f2114N;
    }

    /* renamed from: I */
    public final boolean m2026I() {
        return (this.f2116P || this.f2121W) && !m2025G();
    }

    /* renamed from: J */
    public final void m2027J(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e11) {
            Log.e("SearchView", "Failed launch activity: " + intent, e11);
        }
    }

    /* renamed from: K */
    public void m2028K(int i11, String str, String str2) {
        getContext().startActivity(m2052x("android.intent.action.SEARCH", null, null, str2, i11, str));
    }

    /* renamed from: L */
    public final boolean m2029L(int i11, int i12, String str) {
        Cursor cursorMo49428c = this.f2115O.mo49428c();
        if (cursorMo49428c == null || !cursorMo49428c.moveToPosition(i11)) {
            return false;
        }
        m2027J(m2053y(cursorMo49428c, i12, str));
        return true;
    }

    /* renamed from: M */
    public void m2030M() {
        if (!TextUtils.isEmpty(this.f2124p.getText())) {
            this.f2124p.setText("");
            this.f2124p.requestFocus();
            this.f2124p.setImeVisibility(true);
        } else if (this.f2113M) {
            clearFocus();
            m2049f0(true);
        }
    }

    /* renamed from: N */
    public boolean m2031N(int i11, int i12, String str) {
        m2029L(i11, 0, null);
        this.f2124p.setImeVisibility(false);
        m2020B();
        return true;
    }

    /* renamed from: O */
    public boolean m2032O(int i11) {
        m2041X(i11);
        return true;
    }

    /* renamed from: P */
    public void m2033P(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* renamed from: Q */
    public void m2034Q() {
        m2049f0(false);
        this.f2124p.requestFocus();
        this.f2124p.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f2112L;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* renamed from: R */
    public void m2035R() {
        Editable text = this.f2124p.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f2129r0 != null) {
            m2028K(0, null, text.toString());
        }
        this.f2124p.setImeVisibility(false);
        m2020B();
    }

    /* renamed from: S */
    public boolean m2036S(View view, int i11, KeyEvent keyEvent) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.f2129r0 != null && this.f2115O != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i11 == 66 || i11 == 84 || i11 == 61) {
                return m2031N(this.f2124p.getListSelection(), 0, null);
            }
            if (i11 == 21 || i11 == 22) {
                this.f2124p.setSelection(i11 == 21 ? 0 : this.f2124p.length());
                this.f2124p.setListSelection(0);
                this.f2124p.clearListSelection();
                this.f2124p.m2058b();
                return true;
            }
            if (i11 == 19) {
                this.f2124p.getListSelection();
                return false;
            }
        }
        return false;
    }

    /* renamed from: T */
    public void m2037T(CharSequence charSequence) {
        Editable text = this.f2124p.getText();
        this.f2123k0 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        m2048e0(!zIsEmpty);
        m2050g0(zIsEmpty);
        m2043Z();
        m2047d0();
        this.f2122c0 = charSequence.toString();
    }

    /* renamed from: U */
    public void m2038U() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m2049f0(m2025G());
        m2040W();
        if (this.f2124p.hasFocus()) {
            m2021C();
        }
    }

    /* renamed from: V */
    public void m2039V() {
        SearchableInfo searchableInfo = this.f2129r0;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(m2019A(this.f2108H, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(m2054z(this.f2109I, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
        }
    }

    /* renamed from: W */
    public final void m2040W() {
        post(this.f2133t0);
    }

    /* renamed from: X */
    public final void m2041X(int i11) {
        Editable text = this.f2124p.getText();
        Cursor cursorMo49428c = this.f2115O.mo49428c();
        if (cursorMo49428c == null) {
            return;
        }
        if (!cursorMo49428c.moveToPosition(i11)) {
            setQuery(text);
            return;
        }
        CharSequence charSequenceConvertToString = this.f2115O.convertToString(cursorMo49428c);
        if (charSequenceConvertToString != null) {
            setQuery(charSequenceConvertToString);
        } else {
            setQuery(text);
        }
    }

    /* renamed from: Y */
    public void m2042Y(CharSequence charSequence, boolean z11) {
        this.f2124p.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f2124p;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f2123k0 = charSequence;
        }
        if (!z11 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        m2035R();
    }

    /* renamed from: Z */
    public final void m2043Z() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f2124p.getText());
        this.f2136v.setVisibility(!zIsEmpty || (this.f2113M && !this.f2125p0) ? 0 : 8);
        Drawable drawable = this.f2136v.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    /* renamed from: a0 */
    public void m2044a0() {
        int[] iArr = this.f2124p.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f2128r.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f2130s.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* renamed from: b0 */
    public final void m2045b0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f2124p;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(m2023E(queryHint));
    }

    /* renamed from: c0 */
    public final void m2046c0() {
        this.f2124p.setThreshold(this.f2129r0.getSuggestThreshold());
        this.f2124p.setImeOptions(this.f2129r0.getImeOptions());
        int inputType = this.f2129r0.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f2129r0.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f2124p.setInputType(inputType);
        AbstractC13958a abstractC13958a = this.f2115O;
        if (abstractC13958a != null) {
            abstractC13958a.mo2287a(null);
        }
        if (this.f2129r0.getSuggestAuthority() != null) {
            ViewOnClickListenerC0653j0 viewOnClickListenerC0653j0 = new ViewOnClickListenerC0653j0(getContext(), this, this.f2129r0, this.f2137v0);
            this.f2115O = viewOnClickListenerC0653j0;
            this.f2124p.setAdapter(viewOnClickListenerC0653j0);
            ((ViewOnClickListenerC0653j0) this.f2115O).m2302w(this.f2118R ? 2 : 1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f2119S = true;
        super.clearFocus();
        this.f2124p.clearFocus();
        this.f2124p.setImeVisibility(false);
        this.f2119S = false;
    }

    /* renamed from: d0 */
    public final void m2047d0() {
        this.f2130s.setVisibility((m2026I() && (this.f2134u.getVisibility() == 0 || this.f2138w.getVisibility() == 0)) ? 0 : 8);
    }

    /* renamed from: e0 */
    public final void m2048e0(boolean z11) {
        this.f2134u.setVisibility((this.f2116P && m2026I() && hasFocus() && (z11 || !this.f2121W)) ? 0 : 8);
    }

    /* renamed from: f0 */
    public final void m2049f0(boolean z11) {
        this.f2114N = z11;
        int i11 = 8;
        int i12 = z11 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f2124p.getText());
        this.f2132t.setVisibility(i12);
        m2048e0(!zIsEmpty);
        this.f2126q.setVisibility(z11 ? 8 : 0);
        if (this.f2104D.getDrawable() != null && !this.f2113M) {
            i11 = 0;
        }
        this.f2104D.setVisibility(i11);
        m2043Z();
        m2050g0(zIsEmpty);
        m2047d0();
    }

    /* renamed from: g0 */
    public final void m2050g0(boolean z11) {
        int i11 = 8;
        if (this.f2121W && !m2025G() && z11) {
            this.f2134u.setVisibility(8);
            i11 = 0;
        }
        this.f2138w.setVisibility(i11);
    }

    public int getImeOptions() {
        return this.f2124p.getImeOptions();
    }

    public int getInputType() {
        return this.f2124p.getInputType();
    }

    public int getMaxWidth() {
        return this.f2120V;
    }

    public CharSequence getQuery() {
        return this.f2124p.getText();
    }

    @Nullable
    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f2117Q;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f2129r0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f2110J : getContext().getText(this.f2129r0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f2107G;
    }

    public int getSuggestionRowLayout() {
        return this.f2106F;
    }

    public AbstractC13958a getSuggestionsAdapter() {
        return this.f2115O;
    }

    @Override // p503q0.InterfaceC20333c
    public void onActionViewCollapsed() {
        m2042Y("", false);
        clearFocus();
        m2049f0(true);
        this.f2124p.setImeOptions(this.f2127q0);
        this.f2125p0 = false;
    }

    @Override // p503q0.InterfaceC20333c
    public void onActionViewExpanded() {
        if (this.f2125p0) {
            return;
        }
        this.f2125p0 = true;
        int imeOptions = this.f2124p.getImeOptions();
        this.f2127q0 = imeOptions;
        this.f2124p.setImeOptions(imeOptions | UCExtension.EXTEND_INPUT_TYPE_IDCARD);
        this.f2124p.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f2133t0);
        post(this.f2135u0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (z11) {
            m2022D(this.f2124p, this.f2144z);
            Rect rect = this.f2099A;
            Rect rect2 = this.f2144z;
            rect.set(rect2.left, 0, rect2.right, i14 - i12);
            C0621p c0621p = this.f2142y;
            if (c0621p != null) {
                c0621p.m2067a(this.f2099A, this.f2144z);
                return;
            }
            C0621p c0621p2 = new C0621p(this.f2099A, this.f2144z, this.f2124p);
            this.f2142y = c0621p2;
            setTouchDelegate(c0621p2);
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i11, int i12) {
        int i13;
        if (m2025G()) {
            super.onMeasure(i11, i12);
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == Integer.MIN_VALUE) {
            int i14 = this.f2120V;
            size = i14 > 0 ? Math.min(i14, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f2120V;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i13 = this.f2120V) > 0) {
            size = Math.min(i13, size);
        }
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec(size2, UCCore.VERIFY_POLICY_QUICK));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m7910a());
        m2049f0(savedState.f2146c);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f2146c = m2025G();
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z11) {
        super.onWindowFocusChanged(z11);
        m2040W();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i11, Rect rect) {
        if (this.f2119S || !isFocusable()) {
            return false;
        }
        if (m2025G()) {
            return super.requestFocus(i11, rect);
        }
        boolean zRequestFocus = this.f2124p.requestFocus(i11, rect);
        if (zRequestFocus) {
            m2049f0(false);
        }
        return zRequestFocus;
    }

    @RestrictTo
    public void setAppSearchData(Bundle bundle) {
        this.f2131s0 = bundle;
    }

    public void setIconified(boolean z11) {
        if (z11) {
            m2030M();
        } else {
            m2034Q();
        }
    }

    public void setIconifiedByDefault(boolean z11) {
        if (this.f2113M == z11) {
            return;
        }
        this.f2113M = z11;
        m2049f0(z11);
        m2045b0();
    }

    public void setImeOptions(int i11) {
        this.f2124p.setImeOptions(i11);
    }

    public void setInputType(int i11) {
        this.f2124p.setInputType(i11);
    }

    public void setMaxWidth(int i11) {
        this.f2120V = i11;
        requestLayout();
    }

    public void setOnCloseListener(InterfaceC0617l interfaceC0617l) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f2111K = onFocusChangeListener;
    }

    public void setOnQueryTextListener(InterfaceC0618m interfaceC0618m) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f2112L = onClickListener;
    }

    public void setOnSuggestionListener(InterfaceC0619n interfaceC0619n) {
    }

    public void setQueryHint(@Nullable CharSequence charSequence) {
        this.f2117Q = charSequence;
        m2045b0();
    }

    public void setQueryRefinementEnabled(boolean z11) {
        this.f2118R = z11;
        AbstractC13958a abstractC13958a = this.f2115O;
        if (abstractC13958a instanceof ViewOnClickListenerC0653j0) {
            ((ViewOnClickListenerC0653j0) abstractC13958a).m2302w(z11 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f2129r0 = searchableInfo;
        if (searchableInfo != null) {
            m2046c0();
            m2045b0();
        }
        boolean zM2024F = m2024F();
        this.f2121W = zM2024F;
        if (zM2024F) {
            this.f2124p.setPrivateImeOptions("nm");
        }
        m2049f0(m2025G());
    }

    public void setSubmitButtonEnabled(boolean z11) {
        this.f2116P = z11;
        m2049f0(m2025G());
    }

    public void setSuggestionsAdapter(AbstractC13958a abstractC13958a) {
        this.f2115O = abstractC13958a;
        this.f2124p.setAdapter(abstractC13958a);
    }

    /* renamed from: w */
    public void m2051w() {
        if (this.f2140x.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f2128r.getPaddingLeft();
            Rect rect = new Rect();
            boolean zM2506b = AbstractC0685z0.m2506b(this);
            int dimensionPixelSize = this.f2113M ? resources.getDimensionPixelSize(AbstractC18818d.f54497c) + resources.getDimensionPixelSize(AbstractC18818d.f54498d) : 0;
            this.f2124p.getDropDownBackground().getPadding(rect);
            this.f2124p.setDropDownHorizontalOffset(zM2506b ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.f2124p.setDropDownWidth((((this.f2140x.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    /* renamed from: x */
    public final Intent m2052x(String str, Uri uri, String str2, String str3, int i11, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f2123k0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f2131s0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i11 != 0) {
            intent.putExtra("action_key", i11);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f2129r0.getSearchActivity());
        return intent;
    }

    /* renamed from: y */
    public final Intent m2053y(Cursor cursor, int i11, String str) {
        String strM2284n;
        try {
            try {
                String strM2284n2 = ViewOnClickListenerC0653j0.m2284n(cursor, "suggest_intent_action");
                if (strM2284n2 == null) {
                    strM2284n2 = this.f2129r0.getSuggestIntentAction();
                }
                if (strM2284n2 == null) {
                    strM2284n2 = "android.intent.action.SEARCH";
                }
                String str2 = strM2284n2;
                String strM2284n3 = ViewOnClickListenerC0653j0.m2284n(cursor, "suggest_intent_data");
                if (strM2284n3 == null) {
                    strM2284n3 = this.f2129r0.getSuggestIntentData();
                }
                if (strM2284n3 != null && (strM2284n = ViewOnClickListenerC0653j0.m2284n(cursor, "suggest_intent_data_id")) != null) {
                    strM2284n3 = strM2284n3 + "/" + Uri.encode(strM2284n);
                }
                return m2052x(str2, strM2284n3 == null ? null : Uri.parse(strM2284n3), ViewOnClickListenerC0653j0.m2284n(cursor, "suggest_intent_extra_data"), ViewOnClickListenerC0653j0.m2284n(cursor, "suggest_intent_query"), i11, str);
            } catch (RuntimeException unused) {
                return null;
            }
        } catch (RuntimeException unused2) {
            cursor.getPosition();
            return null;
        }
    }

    /* renamed from: z */
    public final Intent m2054z(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f2131s0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC18815a.f54453H);
    }

    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f2144z = new Rect();
        this.f2099A = new Rect();
        this.f2101B = new int[2];
        this.f2103C = new int[2];
        this.f2133t0 = new RunnableC0607b();
        this.f2135u0 = new RunnableC0608c();
        this.f2137v0 = new WeakHashMap();
        ViewOnClickListenerC0611f viewOnClickListenerC0611f = new ViewOnClickListenerC0611f();
        this.f2139w0 = viewOnClickListenerC0611f;
        this.f2141x0 = new ViewOnKeyListenerC0612g();
        C0613h c0613h = new C0613h();
        this.f2143y0 = c0613h;
        C0614i c0614i = new C0614i();
        this.f2145z0 = c0614i;
        C0615j c0615j = new C0615j();
        this.f2100A0 = c0615j;
        this.f2102B0 = new C0606a();
        C0663o0 c0663o0M2346v = C0663o0.m2346v(context, attributeSet, AbstractC18824j.f54856p2, i11, 0);
        ViewCompat.m7302y0(this, context, AbstractC18824j.f54856p2, attributeSet, c0663o0M2346v.m2364r(), i11, 0);
        LayoutInflater.from(context).inflate(c0663o0M2346v.m2360n(AbstractC18824j.f54906z2, AbstractC18821g.f54620t), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(AbstractC18820f.f54562J);
        this.f2124p = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f2126q = findViewById(AbstractC18820f.f54558F);
        View viewFindViewById = findViewById(AbstractC18820f.f54561I);
        this.f2128r = viewFindViewById;
        View viewFindViewById2 = findViewById(AbstractC18820f.f54568P);
        this.f2130s = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(AbstractC18820f.f54556D);
        this.f2132t = imageView;
        ImageView imageView2 = (ImageView) findViewById(AbstractC18820f.f54559G);
        this.f2134u = imageView2;
        ImageView imageView3 = (ImageView) findViewById(AbstractC18820f.f54557E);
        this.f2136v = imageView3;
        ImageView imageView4 = (ImageView) findViewById(AbstractC18820f.f54563K);
        this.f2138w = imageView4;
        ImageView imageView5 = (ImageView) findViewById(AbstractC18820f.f54560H);
        this.f2104D = imageView5;
        ViewCompat.m7206F0(viewFindViewById, c0663o0M2346v.m2353g(AbstractC18824j.f54647A2));
        ViewCompat.m7206F0(viewFindViewById2, c0663o0M2346v.m2353g(AbstractC18824j.f54667E2));
        imageView.setImageDrawable(c0663o0M2346v.m2353g(AbstractC18824j.f54662D2));
        imageView2.setImageDrawable(c0663o0M2346v.m2353g(AbstractC18824j.f54896x2));
        imageView3.setImageDrawable(c0663o0M2346v.m2353g(AbstractC18824j.f54881u2));
        imageView4.setImageDrawable(c0663o0M2346v.m2353g(AbstractC18824j.f54677G2));
        imageView5.setImageDrawable(c0663o0M2346v.m2353g(AbstractC18824j.f54662D2));
        this.f2105E = c0663o0M2346v.m2353g(AbstractC18824j.f54657C2);
        AbstractC0673t0.m2476a(imageView, getResources().getString(AbstractC18822h.f54637o));
        this.f2106F = c0663o0M2346v.m2360n(AbstractC18824j.f54672F2, AbstractC18821g.f54619s);
        this.f2107G = c0663o0M2346v.m2360n(AbstractC18824j.f54886v2, 0);
        imageView.setOnClickListener(viewOnClickListenerC0611f);
        imageView3.setOnClickListener(viewOnClickListenerC0611f);
        imageView2.setOnClickListener(viewOnClickListenerC0611f);
        imageView4.setOnClickListener(viewOnClickListenerC0611f);
        searchAutoComplete.setOnClickListener(viewOnClickListenerC0611f);
        searchAutoComplete.addTextChangedListener(this.f2102B0);
        searchAutoComplete.setOnEditorActionListener(c0613h);
        searchAutoComplete.setOnItemClickListener(c0614i);
        searchAutoComplete.setOnItemSelectedListener(c0615j);
        searchAutoComplete.setOnKeyListener(this.f2141x0);
        searchAutoComplete.setOnFocusChangeListener(new ViewOnFocusChangeListenerC0609d());
        setIconifiedByDefault(c0663o0M2346v.m2347a(AbstractC18824j.f54901y2, true));
        int iM2352f = c0663o0M2346v.m2352f(AbstractC18824j.f54866r2, -1);
        if (iM2352f != -1) {
            setMaxWidth(iM2352f);
        }
        this.f2110J = c0663o0M2346v.m2362p(AbstractC18824j.f54891w2);
        this.f2117Q = c0663o0M2346v.m2362p(AbstractC18824j.f54652B2);
        int iM2357k = c0663o0M2346v.m2357k(AbstractC18824j.f54876t2, -1);
        if (iM2357k != -1) {
            setImeOptions(iM2357k);
        }
        int iM2357k2 = c0663o0M2346v.m2357k(AbstractC18824j.f54871s2, -1);
        if (iM2357k2 != -1) {
            setInputType(iM2357k2);
        }
        setFocusable(c0663o0M2346v.m2347a(AbstractC18824j.f54861q2, true));
        c0663o0M2346v.m2367x();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f2108H = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f2109I = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f2140x = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0610e());
        }
        m2049f0(this.f2113M);
        m2045b0();
    }
}
