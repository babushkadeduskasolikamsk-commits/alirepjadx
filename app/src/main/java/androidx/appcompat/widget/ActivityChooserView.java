package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.AbstractC1668b;
import androidx.core.view.ViewCompat;
import com.p125uc.webview.export.extension.UCCore;
import java.lang.reflect.InvocationTargetException;
import p007a3.C0105y;
import p378l0.AbstractC18818d;
import p378l0.AbstractC18820f;
import p378l0.AbstractC18821g;
import p378l0.AbstractC18822h;
import p378l0.AbstractC18824j;
import p539r0.InterfaceC20578f;

@RestrictTo
/* loaded from: classes3.dex */
public class ActivityChooserView extends ViewGroup {

    /* renamed from: a */
    public final C0578f f1916a;

    /* renamed from: b */
    public final ViewOnClickListenerC0579g f1917b;

    /* renamed from: c */
    public final View f1918c;

    /* renamed from: d */
    public final Drawable f1919d;

    /* renamed from: e */
    public final FrameLayout f1920e;

    /* renamed from: f */
    public final ImageView f1921f;

    /* renamed from: g */
    public final FrameLayout f1922g;

    /* renamed from: h */
    public final ImageView f1923h;

    /* renamed from: i */
    public final int f1924i;

    /* renamed from: j */
    public AbstractC1668b f1925j;

    /* renamed from: k */
    public final DataSetObserver f1926k;

    /* renamed from: l */
    public final ViewTreeObserver.OnGlobalLayoutListener f1927l;

    /* renamed from: m */
    public ListPopupWindow f1928m;

    /* renamed from: n */
    public PopupWindow.OnDismissListener f1929n;

    /* renamed from: o */
    public boolean f1930o;

    /* renamed from: p */
    public int f1931p;

    /* renamed from: q */
    public boolean f1932q;

    /* renamed from: r */
    public int f1933r;

    @RestrictTo
    public static class InnerLayout extends LinearLayout {

        /* renamed from: a */
        public static final int[] f1934a = {R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            C0663o0 c0663o0M2345u = C0663o0.m2345u(context, attributeSet, f1934a);
            setBackgroundDrawable(c0663o0M2345u.m2353g(0));
            c0663o0M2345u.m2367x();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$a */
    public class C0573a extends DataSetObserver {
        public C0573a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.f1916a.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            super.onInvalidated();
            ActivityChooserView.this.f1916a.notifyDataSetInvalidated();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$b */
    public class ViewTreeObserverOnGlobalLayoutListenerC0574b implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC0574b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (ActivityChooserView.this.m1887b()) {
                if (!ActivityChooserView.this.isShown()) {
                    ActivityChooserView.this.getListPopupWindow().dismiss();
                    return;
                }
                ActivityChooserView.this.getListPopupWindow().mo1649d();
                AbstractC1668b abstractC1668b = ActivityChooserView.this.f1925j;
                if (abstractC1668b != null) {
                    abstractC1668b.m7559j(true);
                }
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$c */
    public class C0575c extends View.AccessibilityDelegate {
        public C0575c() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            C0105y.m252W0(accessibilityNodeInfo).m325l0(true);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$d */
    public class C0576d extends AbstractViewOnTouchListenerC0639c0 {
        public C0576d(View view) {
            super(view);
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0639c0
        /* renamed from: b */
        public InterfaceC20578f mo1637b() {
            return ActivityChooserView.this.getListPopupWindow();
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0639c0
        /* renamed from: c */
        public boolean mo1638c() {
            ActivityChooserView.this.m1888c();
            return true;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0639c0
        /* renamed from: d */
        public boolean mo1867d() {
            ActivityChooserView.this.m1886a();
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$e */
    public class C0577e extends DataSetObserver {
        public C0577e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.m1890e();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$f */
    public class C0578f extends BaseAdapter {

        /* renamed from: a */
        public int f1940a = 4;

        /* renamed from: b */
        public boolean f1941b;

        /* renamed from: c */
        public boolean f1942c;

        /* renamed from: d */
        public boolean f1943d;

        public C0578f() {
        }

        /* renamed from: a */
        public int m1891a() {
            throw null;
        }

        /* renamed from: b */
        public AbstractC0638c m1892b() {
            return null;
        }

        /* renamed from: c */
        public ResolveInfo m1893c() {
            throw null;
        }

        /* renamed from: d */
        public int m1894d() {
            throw null;
        }

        /* renamed from: e */
        public boolean m1895e() {
            return this.f1941b;
        }

        /* renamed from: f */
        public void m1896f(AbstractC0638c abstractC0638c) {
            ActivityChooserView.this.f1916a.m1892b();
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            throw null;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i11) {
            int itemViewType = getItemViewType(i11);
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    return null;
                }
                throw new IllegalArgumentException();
            }
            if (this.f1941b) {
                throw null;
            }
            throw null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            return i11;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i11) {
            return (this.f1943d && i11 == getCount() - 1) ? 1 : 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            int itemViewType = getItemViewType(i11);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                if (view != null && view.getId() == 1) {
                    return view;
                }
                View viewInflate = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(AbstractC18821g.f54606f, viewGroup, false);
                viewInflate.setId(1);
                ((TextView) viewInflate.findViewById(AbstractC18820f.f54571S)).setText(ActivityChooserView.this.getContext().getString(AbstractC18822h.f54624b));
                return viewInflate;
            }
            if (view == null || view.getId() != AbstractC18820f.f54598x) {
                view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(AbstractC18821g.f54606f, viewGroup, false);
            }
            PackageManager packageManager = ActivityChooserView.this.getContext().getPackageManager();
            ImageView imageView = (ImageView) view.findViewById(AbstractC18820f.f54596v);
            ResolveInfo resolveInfo = (ResolveInfo) getItem(i11);
            imageView.setImageDrawable(resolveInfo.loadIcon(packageManager));
            ((TextView) view.findViewById(AbstractC18820f.f54571S)).setText(resolveInfo.loadLabel(packageManager));
            if (this.f1941b && i11 == 0 && this.f1942c) {
                view.setActivated(true);
                return view;
            }
            view.setActivated(false);
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActivityChooserView$g */
    public class ViewOnClickListenerC0579g implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        public ViewOnClickListenerC0579g() {
        }

        /* renamed from: a */
        public final void m1897a() {
            PopupWindow.OnDismissListener onDismissListener = ActivityChooserView.this.f1929n;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view == activityChooserView.f1922g) {
                activityChooserView.m1886a();
                ActivityChooserView.this.f1916a.m1893c();
                ActivityChooserView.this.f1916a.m1892b();
                throw null;
            }
            if (view != activityChooserView.f1920e) {
                throw new IllegalArgumentException();
            }
            activityChooserView.f1930o = false;
            activityChooserView.m1889d(activityChooserView.f1931p);
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            m1897a();
            AbstractC1668b abstractC1668b = ActivityChooserView.this.f1925j;
            if (abstractC1668b != null) {
                abstractC1668b.m7559j(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
            int itemViewType = ((C0578f) adapterView.getAdapter()).getItemViewType(i11);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                ActivityChooserView.this.m1889d(Integer.MAX_VALUE);
                return;
            }
            ActivityChooserView.this.m1886a();
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (!activityChooserView.f1930o) {
                activityChooserView.f1916a.m1895e();
                ActivityChooserView.this.f1916a.m1892b();
                throw null;
            }
            if (i11 <= 0) {
                return;
            }
            activityChooserView.f1916a.m1892b();
            throw null;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view != activityChooserView.f1922g) {
                throw new IllegalArgumentException();
            }
            if (activityChooserView.f1916a.getCount() > 0) {
                ActivityChooserView activityChooserView2 = ActivityChooserView.this;
                activityChooserView2.f1930o = true;
                activityChooserView2.m1889d(activityChooserView2.f1931p);
            }
            return true;
        }
    }

    public ActivityChooserView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f1926k = new C0573a();
        this.f1927l = new ViewTreeObserverOnGlobalLayoutListenerC0574b();
        this.f1931p = 4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC18824j.f54664E, i11, 0);
        ViewCompat.m7302y0(this, context, AbstractC18824j.f54664E, attributeSet, typedArrayObtainStyledAttributes, i11, 0);
        this.f1931p = typedArrayObtainStyledAttributes.getInt(AbstractC18824j.f54674G, 4);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC18824j.f54669F);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(AbstractC18821g.f54605e, (ViewGroup) this, true);
        ViewOnClickListenerC0579g viewOnClickListenerC0579g = new ViewOnClickListenerC0579g();
        this.f1917b = viewOnClickListenerC0579g;
        View viewFindViewById = findViewById(AbstractC18820f.f54584j);
        this.f1918c = viewFindViewById;
        this.f1919d = viewFindViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(AbstractC18820f.f54592r);
        this.f1922g = frameLayout;
        frameLayout.setOnClickListener(viewOnClickListenerC0579g);
        frameLayout.setOnLongClickListener(viewOnClickListenerC0579g);
        this.f1923h = (ImageView) frameLayout.findViewById(AbstractC18820f.f54597w);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(AbstractC18820f.f54594t);
        frameLayout2.setOnClickListener(viewOnClickListenerC0579g);
        frameLayout2.setAccessibilityDelegate(new C0575c());
        frameLayout2.setOnTouchListener(new C0576d(frameLayout2));
        this.f1920e = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(AbstractC18820f.f54597w);
        this.f1921f = imageView;
        imageView.setImageDrawable(drawable);
        C0578f c0578f = new C0578f();
        this.f1916a = c0578f;
        c0578f.registerDataSetObserver(new C0577e());
        Resources resources = context.getResources();
        this.f1924i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(AbstractC18818d.f54496b));
    }

    /* renamed from: a */
    public boolean m1886a() {
        if (!m1887b()) {
            return true;
        }
        getListPopupWindow().dismiss();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.f1927l);
        return true;
    }

    /* renamed from: b */
    public boolean m1887b() {
        return getListPopupWindow().mo1648b();
    }

    /* renamed from: c */
    public boolean m1888c() {
        if (m1887b() || !this.f1932q) {
            return false;
        }
        this.f1930o = false;
        m1889d(this.f1931p);
        return true;
    }

    /* renamed from: d */
    public void m1889d(int i11) {
        this.f1916a.m1892b();
        throw new IllegalStateException("No data model. Did you call #setDataModel?");
    }

    /* renamed from: e */
    public void m1890e() {
        if (this.f1916a.getCount() > 0) {
            this.f1920e.setEnabled(true);
        } else {
            this.f1920e.setEnabled(false);
        }
        int iM1891a = this.f1916a.m1891a();
        int iM1894d = this.f1916a.m1894d();
        if (iM1891a == 1 || (iM1891a > 1 && iM1894d > 0)) {
            this.f1922g.setVisibility(0);
            ResolveInfo resolveInfoM1893c = this.f1916a.m1893c();
            PackageManager packageManager = getContext().getPackageManager();
            this.f1923h.setImageDrawable(resolveInfoM1893c.loadIcon(packageManager));
            if (this.f1933r != 0) {
                this.f1922g.setContentDescription(getContext().getString(this.f1933r, resolveInfoM1893c.loadLabel(packageManager)));
            }
        } else {
            this.f1922g.setVisibility(8);
        }
        if (this.f1922g.getVisibility() == 0) {
            this.f1918c.setBackgroundDrawable(this.f1919d);
        } else {
            this.f1918c.setBackgroundDrawable(null);
        }
    }

    @RestrictTo
    public AbstractC0638c getDataModel() {
        this.f1916a.m1892b();
        return null;
    }

    public ListPopupWindow getListPopupWindow() {
        if (this.f1928m == null) {
            ListPopupWindow listPopupWindow = new ListPopupWindow(getContext());
            this.f1928m = listPopupWindow;
            listPopupWindow.mo1928n(this.f1916a);
            this.f1928m.m1984D(this);
            this.f1928m.m1990J(true);
            this.f1928m.m1992L(this.f1917b);
            this.f1928m.m1991K(this.f1917b);
        }
        return this.f1928m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1916a.m1892b();
        this.f1932q = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f1916a.m1892b();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f1927l);
        }
        if (m1887b()) {
            m1886a();
        }
        this.f1932q = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        this.f1918c.layout(0, 0, i13 - i11, i14 - i12);
        if (m1887b()) {
            return;
        }
        m1886a();
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        View view = this.f1918c;
        if (this.f1922g.getVisibility() != 0) {
            i12 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i12), UCCore.VERIFY_POLICY_QUICK);
        }
        measureChild(view, i11, i12);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @RestrictTo
    public void setActivityChooserModel(AbstractC0638c abstractC0638c) {
        this.f1916a.m1896f(abstractC0638c);
        if (m1887b()) {
            m1886a();
            m1888c();
        }
    }

    public void setDefaultActionButtonContentDescription(int i11) {
        this.f1933r = i11;
    }

    public void setExpandActivityOverflowButtonContentDescription(int i11) {
        this.f1921f.setContentDescription(getContext().getString(i11));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.f1921f.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i11) {
        this.f1931p = i11;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f1929n = onDismissListener;
    }

    @RestrictTo
    public void setProvider(AbstractC1668b abstractC1668b) {
        this.f1925j = abstractC1668b;
    }
}
