package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.app.DialogInterfaceC0516c;
import androidx.core.util.AbstractC1609d;
import java.lang.reflect.InvocationTargetException;
import p378l0.AbstractC18815a;
import p404m0.AbstractC19008a;
import p539r0.InterfaceC20578f;

/* loaded from: classes3.dex */
public class AppCompatSpinner extends Spinner {

    /* renamed from: i */
    public static final int[] f1986i = {R.attr.spinnerMode};

    /* renamed from: a */
    public final C0640d f1987a;

    /* renamed from: b */
    public final Context f1988b;

    /* renamed from: c */
    public AbstractViewOnTouchListenerC0639c0 f1989c;

    /* renamed from: d */
    public SpinnerAdapter f1990d;

    /* renamed from: e */
    public final boolean f1991e;

    /* renamed from: f */
    public InterfaceC0588g f1992f;

    /* renamed from: g */
    public int f1993g;

    /* renamed from: h */
    public final Rect f1994h;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0581a();

        /* renamed from: a */
        public boolean f1995a;

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$SavedState$a */
        public class C0581a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeByte(this.f1995a ? (byte) 1 : (byte) 0);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f1995a = parcel.readByte() != 0;
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$a */
    public class C0582a extends AbstractViewOnTouchListenerC0639c0 {

        /* renamed from: j */
        public final /* synthetic */ C0587f f1996j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0582a(View view, C0587f c0587f) {
            super(view);
            this.f1996j = c0587f;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0639c0
        /* renamed from: b */
        public InterfaceC20578f mo1637b() {
            return this.f1996j;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0639c0
        /* renamed from: c */
        public boolean mo1638c() {
            if (AppCompatSpinner.this.getInternalPopup().mo1918b()) {
                return true;
            }
            AppCompatSpinner.this.m1913b();
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$b */
    public class ViewTreeObserverOnGlobalLayoutListenerC0583b implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC0583b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!AppCompatSpinner.this.getInternalPopup().mo1918b()) {
                AppCompatSpinner.this.m1913b();
            }
            ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$c */
    public static final class C0584c {
        /* renamed from: a */
        public static void m1916a(ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (AbstractC1609d.m7151a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$d */
    public class DialogInterfaceOnClickListenerC0585d implements InterfaceC0588g, DialogInterface.OnClickListener {

        /* renamed from: a */
        public DialogInterfaceC0516c f1999a;

        /* renamed from: b */
        public ListAdapter f2000b;

        /* renamed from: c */
        public CharSequence f2001c;

        public DialogInterfaceOnClickListenerC0585d() {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0588g
        /* renamed from: a */
        public void mo1917a(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0588g
        /* renamed from: b */
        public boolean mo1918b() {
            DialogInterfaceC0516c dialogInterfaceC0516c = this.f1999a;
            if (dialogInterfaceC0516c != null) {
                return dialogInterfaceC0516c.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0588g
        /* renamed from: c */
        public Drawable mo1919c() {
            return null;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0588g
        public void dismiss() {
            DialogInterfaceC0516c dialogInterfaceC0516c = this.f1999a;
            if (dialogInterfaceC0516c != null) {
                dialogInterfaceC0516c.dismiss();
                this.f1999a = null;
            }
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0588g
        /* renamed from: e */
        public int mo1920e() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0588g
        /* renamed from: g */
        public void mo1921g(int i11) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0588g
        /* renamed from: h */
        public CharSequence mo1922h() {
            return this.f2001c;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0588g
        /* renamed from: i */
        public void mo1923i(CharSequence charSequence) {
            this.f2001c = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0588g
        /* renamed from: j */
        public void mo1924j(int i11) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0588g
        /* renamed from: k */
        public void mo1925k(int i11) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0588g
        /* renamed from: l */
        public void mo1926l(int i11, int i12) {
            if (this.f2000b == null) {
                return;
            }
            DialogInterfaceC0516c.a aVar = new DialogInterfaceC0516c.a(AppCompatSpinner.this.getPopupContext());
            CharSequence charSequence = this.f2001c;
            if (charSequence != null) {
                aVar.m1534t(charSequence);
            }
            DialogInterfaceC0516c dialogInterfaceC0516cM1515a = aVar.m1532r(this.f2000b, AppCompatSpinner.this.getSelectedItemPosition(), this).m1515a();
            this.f1999a = dialogInterfaceC0516cM1515a;
            ListView listViewM1514l = dialogInterfaceC0516cM1515a.m1514l();
            listViewM1514l.setTextDirection(i11);
            listViewM1514l.setTextAlignment(i12);
            this.f1999a.show();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0588g
        /* renamed from: m */
        public int mo1927m() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0588g
        /* renamed from: n */
        public void mo1928n(ListAdapter listAdapter) {
            this.f2000b = listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            AppCompatSpinner.this.setSelection(i11);
            if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                AppCompatSpinner.this.performItemClick(null, i11, this.f2000b.getItemId(i11));
            }
            dismiss();
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$e */
    public static class C0586e implements ListAdapter, SpinnerAdapter {

        /* renamed from: a */
        public SpinnerAdapter f2003a;

        /* renamed from: b */
        public ListAdapter f2004b;

        public C0586e(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f2003a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f2004b = (ListAdapter) spinnerAdapter;
            }
            if (theme == null || Build.VERSION.SDK_INT < 23 || !C0662o.m2343a(spinnerAdapter)) {
                return;
            }
            C0584c.m1916a(C0664p.m2368a(spinnerAdapter), theme);
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f2004b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f2003a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i11, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f2003a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i11, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i11) {
            SpinnerAdapter spinnerAdapter = this.f2003a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i11);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            SpinnerAdapter spinnerAdapter = this.f2003a;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i11);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i11) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            return getDropDownView(i11, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f2003a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i11) {
            ListAdapter listAdapter = this.f2004b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i11);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f2003a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f2003a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$f */
    public class C0587f extends ListPopupWindow implements InterfaceC0588g {

        /* renamed from: J */
        public CharSequence f2005J;

        /* renamed from: K */
        public ListAdapter f2006K;

        /* renamed from: L */
        public final Rect f2007L;

        /* renamed from: M */
        public int f2008M;

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$f$a */
        public class a implements AdapterView.OnItemClickListener {

            /* renamed from: a */
            public final /* synthetic */ AppCompatSpinner f2010a;

            public a(AppCompatSpinner appCompatSpinner) {
                this.f2010a = appCompatSpinner;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
                AppCompatSpinner.this.setSelection(i11);
                if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                    C0587f c0587f = C0587f.this;
                    AppCompatSpinner.this.performItemClick(view, i11, c0587f.f2006K.getItemId(i11));
                }
                C0587f.this.dismiss();
            }
        }

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$f$b */
        public class b implements ViewTreeObserver.OnGlobalLayoutListener {
            public b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
                C0587f c0587f = C0587f.this;
                if (!c0587f.m1932V(AppCompatSpinner.this)) {
                    C0587f.this.dismiss();
                } else {
                    C0587f.this.m1930T();
                    C0587f.super.mo1649d();
                }
            }
        }

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$f$c */
        public class c implements PopupWindow.OnDismissListener {

            /* renamed from: a */
            public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f2013a;

            public c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f2013a = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f2013a);
                }
            }
        }

        public C0587f(Context context, AttributeSet attributeSet, int i11) {
            super(context, attributeSet, i11);
            this.f2007L = new Rect();
            m1984D(AppCompatSpinner.this);
            m1990J(true);
            m1996P(0);
            m1992L(new a(AppCompatSpinner.this));
        }

        /* renamed from: T */
        public void m1930T() {
            int i11;
            Drawable drawableM2000c = m2000c();
            if (drawableM2000c != null) {
                drawableM2000c.getPadding(AppCompatSpinner.this.f1994h);
                i11 = AbstractC0685z0.m2506b(AppCompatSpinner.this) ? AppCompatSpinner.this.f1994h.right : -AppCompatSpinner.this.f1994h.left;
            } else {
                Rect rect = AppCompatSpinner.this.f1994h;
                rect.right = 0;
                rect.left = 0;
                i11 = 0;
            }
            int paddingLeft = AppCompatSpinner.this.getPaddingLeft();
            int paddingRight = AppCompatSpinner.this.getPaddingRight();
            int width = AppCompatSpinner.this.getWidth();
            AppCompatSpinner appCompatSpinner = AppCompatSpinner.this;
            int i12 = appCompatSpinner.f1993g;
            if (i12 == -2) {
                int iM1912a = appCompatSpinner.m1912a((SpinnerAdapter) this.f2006K, m2000c());
                int i13 = AppCompatSpinner.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = AppCompatSpinner.this.f1994h;
                int i14 = (i13 - rect2.left) - rect2.right;
                if (iM1912a > i14) {
                    iM1912a = i14;
                }
                m1986F(Math.max(iM1912a, (width - paddingLeft) - paddingRight));
            } else if (i12 == -1) {
                m1986F((width - paddingLeft) - paddingRight);
            } else {
                m1986F(i12);
            }
            m2002g(AbstractC0685z0.m2506b(AppCompatSpinner.this) ? i11 + (((width - paddingRight) - m2014z()) - m1931U()) : i11 + paddingLeft + m1931U());
        }

        /* renamed from: U */
        public int m1931U() {
            return this.f2008M;
        }

        /* renamed from: V */
        public boolean m1932V(View view) {
            return view.isAttachedToWindow() && view.getGlobalVisibleRect(this.f2007L);
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0588g
        /* renamed from: h */
        public CharSequence mo1922h() {
            return this.f2005J;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0588g
        /* renamed from: i */
        public void mo1923i(CharSequence charSequence) {
            this.f2005J = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0588g
        /* renamed from: k */
        public void mo1925k(int i11) {
            this.f2008M = i11;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0588g
        /* renamed from: l */
        public void mo1926l(int i11, int i12) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            ViewTreeObserver viewTreeObserver;
            boolean zMo1648b = mo1648b();
            m1930T();
            m1989I(2);
            super.mo1649d();
            ListView listViewMo1658p = mo1658p();
            listViewMo1658p.setChoiceMode(1);
            listViewMo1658p.setTextDirection(i11);
            listViewMo1658p.setTextAlignment(i12);
            m1997Q(AppCompatSpinner.this.getSelectedItemPosition());
            if (zMo1648b || (viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            m1991K(new c(bVar));
        }

        @Override // androidx.appcompat.widget.ListPopupWindow, androidx.appcompat.widget.AppCompatSpinner.InterfaceC0588g
        /* renamed from: n */
        public void mo1928n(ListAdapter listAdapter) {
            super.mo1928n(listAdapter);
            this.f2006K = listAdapter;
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$g */
    public interface InterfaceC0588g {
        /* renamed from: a */
        void mo1917a(Drawable drawable);

        /* renamed from: b */
        boolean mo1918b();

        /* renamed from: c */
        Drawable mo1919c();

        void dismiss();

        /* renamed from: e */
        int mo1920e();

        /* renamed from: g */
        void mo1921g(int i11);

        /* renamed from: h */
        CharSequence mo1922h();

        /* renamed from: i */
        void mo1923i(CharSequence charSequence);

        /* renamed from: j */
        void mo1924j(int i11);

        /* renamed from: k */
        void mo1925k(int i11);

        /* renamed from: l */
        void mo1926l(int i11, int i12);

        /* renamed from: m */
        int mo1927m();

        /* renamed from: n */
        void mo1928n(ListAdapter listAdapter);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC18815a.f54455J);
    }

    /* renamed from: a */
    public int m1912a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i11 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i11) {
                view = null;
                i11 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.f1994h);
        Rect rect = this.f1994h;
        return iMax2 + rect.left + rect.right;
    }

    /* renamed from: b */
    public void m1913b() {
        this.f1992f.mo1926l(getTextDirection(), getTextAlignment());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0640d c0640d = this.f1987a;
        if (c0640d != null) {
            c0640d.m2183b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        InterfaceC0588g interfaceC0588g = this.f1992f;
        return interfaceC0588g != null ? interfaceC0588g.mo1920e() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        InterfaceC0588g interfaceC0588g = this.f1992f;
        return interfaceC0588g != null ? interfaceC0588g.mo1927m() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f1992f != null ? this.f1993g : super.getDropDownWidth();
    }

    @VisibleForTesting
    public final InterfaceC0588g getInternalPopup() {
        return this.f1992f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        InterfaceC0588g interfaceC0588g = this.f1992f;
        return interfaceC0588g != null ? interfaceC0588g.mo1919c() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f1988b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        InterfaceC0588g interfaceC0588g = this.f1992f;
        return interfaceC0588g != null ? interfaceC0588g.mo1922h() : super.getPrompt();
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        C0640d c0640d = this.f1987a;
        if (c0640d != null) {
            return c0640d.m2184c();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0640d c0640d = this.f1987a;
        if (c0640d != null) {
            return c0640d.m2185d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC0588g interfaceC0588g = this.f1992f;
        if (interfaceC0588g == null || !interfaceC0588g.mo1918b()) {
            return;
        }
        this.f1992f.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (this.f1992f == null || View.MeasureSpec.getMode(i11) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m1912a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i11)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (!savedState.f1995a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0583b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        InterfaceC0588g interfaceC0588g = this.f1992f;
        savedState.f1995a = interfaceC0588g != null && interfaceC0588g.mo1918b();
        return savedState;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC0639c0 abstractViewOnTouchListenerC0639c0 = this.f1989c;
        if (abstractViewOnTouchListenerC0639c0 == null || !abstractViewOnTouchListenerC0639c0.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        InterfaceC0588g interfaceC0588g = this.f1992f;
        if (interfaceC0588g == null) {
            return super.performClick();
        }
        if (interfaceC0588g.mo1918b()) {
            return true;
        }
        m1913b();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0640d c0640d = this.f1987a;
        if (c0640d != null) {
            c0640d.m2187f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i11) {
        super.setBackgroundResource(i11);
        C0640d c0640d = this.f1987a;
        if (c0640d != null) {
            c0640d.m2188g(i11);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i11) {
        InterfaceC0588g interfaceC0588g = this.f1992f;
        if (interfaceC0588g == null) {
            super.setDropDownHorizontalOffset(i11);
        } else {
            interfaceC0588g.mo1925k(i11);
            this.f1992f.mo1921g(i11);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i11) {
        InterfaceC0588g interfaceC0588g = this.f1992f;
        if (interfaceC0588g != null) {
            interfaceC0588g.mo1924j(i11);
        } else {
            super.setDropDownVerticalOffset(i11);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i11) {
        if (this.f1992f != null) {
            this.f1993g = i11;
        } else {
            super.setDropDownWidth(i11);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        InterfaceC0588g interfaceC0588g = this.f1992f;
        if (interfaceC0588g != null) {
            interfaceC0588g.mo1917a(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(@DrawableRes int i11) {
        setPopupBackgroundDrawable(AbstractC19008a.m60966b(getPopupContext(), i11));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        InterfaceC0588g interfaceC0588g = this.f1992f;
        if (interfaceC0588g != null) {
            interfaceC0588g.mo1923i(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        C0640d c0640d = this.f1987a;
        if (c0640d != null) {
            c0640d.m2190i(colorStateList);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        C0640d c0640d = this.f1987a;
        if (c0640d != null) {
            c0640d.m2191j(mode);
        }
    }

    public AppCompatSpinner(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, -1);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f1991e) {
            this.f1990d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f1992f != null) {
            Context context = this.f1988b;
            if (context == null) {
                context = getContext();
            }
            this.f1992f.mo1928n(new C0586e(spinnerAdapter, context.getTheme()));
        }
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i11, int i12) {
        this(context, attributeSet, i11, i12, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AppCompatSpinner(android.content.Context r6, android.util.AttributeSet r7, int r8, int r9, android.content.res.Resources.Theme r10) throws java.lang.Throwable {
        /*
            r5 = this;
            r5.<init>(r6, r7, r8)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r5.f1994h = r0
            android.content.Context r0 = r5.getContext()
            androidx.appcompat.widget.AbstractC0655k0.m2318a(r5, r0)
            int[] r0 = p378l0.AbstractC18824j.f54682H2
            r1 = 0
            androidx.appcompat.widget.o0 r0 = androidx.appcompat.widget.C0663o0.m2346v(r6, r7, r0, r8, r1)
            androidx.appcompat.widget.d r2 = new androidx.appcompat.widget.d
            r2.<init>(r5)
            r5.f1987a = r2
            if (r10 == 0) goto L29
            q0.d r2 = new q0.d
            r2.<init>(r6, r10)
            r5.f1988b = r2
            goto L3b
        L29:
            int r10 = p378l0.AbstractC18824j.f54707M2
            int r10 = r0.m2360n(r10, r1)
            if (r10 == 0) goto L39
            q0.d r2 = new q0.d
            r2.<init>(r6, r10)
            r5.f1988b = r2
            goto L3b
        L39:
            r5.f1988b = r6
        L3b:
            r10 = -1
            r2 = 0
            if (r9 != r10) goto L67
            int[] r10 = androidx.appcompat.widget.AppCompatSpinner.f1986i     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            android.content.res.TypedArray r10 = r6.obtainStyledAttributes(r7, r10, r8, r1)     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            boolean r3 = r10.hasValue(r1)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L53
            if (r3 == 0) goto L55
            int r9 = r10.getInt(r1, r1)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L53
            goto L55
        L50:
            r6 = move-exception
            r2 = r10
            goto L5e
        L53:
            goto L64
        L55:
            r10.recycle()
            goto L67
        L59:
            r6 = move-exception
            goto L5e
        L5b:
            r10 = r2
            goto L64
        L5e:
            if (r2 == 0) goto L63
            r2.recycle()
        L63:
            throw r6
        L64:
            if (r10 == 0) goto L67
            goto L55
        L67:
            r10 = 1
            if (r9 == 0) goto La4
            if (r9 == r10) goto L6d
            goto Lb4
        L6d:
            androidx.appcompat.widget.AppCompatSpinner$f r9 = new androidx.appcompat.widget.AppCompatSpinner$f
            android.content.Context r3 = r5.f1988b
            r9.<init>(r3, r7, r8)
            android.content.Context r3 = r5.f1988b
            int[] r4 = p378l0.AbstractC18824j.f54682H2
            androidx.appcompat.widget.o0 r1 = androidx.appcompat.widget.C0663o0.m2346v(r3, r7, r4, r8, r1)
            int r3 = p378l0.AbstractC18824j.f54702L2
            r4 = -2
            int r3 = r1.m2359m(r3, r4)
            r5.f1993g = r3
            int r3 = p378l0.AbstractC18824j.f54692J2
            android.graphics.drawable.Drawable r3 = r1.m2353g(r3)
            r9.m1999a(r3)
            int r3 = p378l0.AbstractC18824j.f54697K2
            java.lang.String r3 = r0.m2361o(r3)
            r9.mo1923i(r3)
            r1.m2367x()
            r5.f1992f = r9
            androidx.appcompat.widget.AppCompatSpinner$a r1 = new androidx.appcompat.widget.AppCompatSpinner$a
            r1.<init>(r5, r9)
            r5.f1989c = r1
            goto Lb4
        La4:
            androidx.appcompat.widget.AppCompatSpinner$d r9 = new androidx.appcompat.widget.AppCompatSpinner$d
            r9.<init>()
            r5.f1992f = r9
            int r1 = p378l0.AbstractC18824j.f54697K2
            java.lang.String r1 = r0.m2361o(r1)
            r9.mo1923i(r1)
        Lb4:
            int r9 = p378l0.AbstractC18824j.f54687I2
            java.lang.CharSequence[] r9 = r0.m2363q(r9)
            if (r9 == 0) goto Lcc
            android.widget.ArrayAdapter r1 = new android.widget.ArrayAdapter
            r3 = 17367048(0x1090008, float:2.5162948E-38)
            r1.<init>(r6, r3, r9)
            int r6 = p378l0.AbstractC18821g.f54622v
            r1.setDropDownViewResource(r6)
            r5.setAdapter(r1)
        Lcc:
            r0.m2367x()
            r5.f1991e = r10
            android.widget.SpinnerAdapter r6 = r5.f1990d
            if (r6 == 0) goto Lda
            r5.setAdapter(r6)
            r5.f1990d = r2
        Lda:
            androidx.appcompat.widget.d r6 = r5.f1987a
            r6.m2186e(r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatSpinner.<init>(android.content.Context, android.util.AttributeSet, int, int, android.content.res.Resources$Theme):void");
    }
}
