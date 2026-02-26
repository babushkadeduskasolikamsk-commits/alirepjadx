package com.alibaba.felin.core.nav;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.bottomnavigation.BottomNavigationItemView;
import com.google.android.material.bottomnavigation.BottomNavigationMenuView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes4.dex */
public class BottomNavigationViewEx extends BottomNavigationView {

    /* renamed from: a */
    public boolean f14773a;

    /* renamed from: b */
    public float f14774b;

    /* renamed from: c */
    public float f14775c;

    /* renamed from: d */
    public boolean f14776d;

    /* renamed from: e */
    public boolean f14777e;

    /* renamed from: f */
    public int f14778f;

    /* renamed from: g */
    public boolean f14779g;

    /* renamed from: h */
    public ViewPager f14780h;

    /* renamed from: i */
    public C4308c f14781i;

    /* renamed from: j */
    public C4307b f14782j;

    /* renamed from: k */
    public BottomNavigationMenuView f14783k;

    /* renamed from: l */
    public BottomNavigationItemView[] f14784l;

    /* renamed from: com.alibaba.felin.core.nav.BottomNavigationViewEx$a */
    public class RunnableC4306a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ ImageView f14785a;

        public RunnableC4306a(ImageView imageView) {
            this.f14785a = imageView;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomNavigationViewEx bottomNavigationViewEx = BottomNavigationViewEx.this;
            bottomNavigationViewEx.setItemHeight(bottomNavigationViewEx.f14778f - this.f14785a.getMeasuredHeight());
        }
    }

    /* renamed from: com.alibaba.felin.core.nav.BottomNavigationViewEx$b */
    public static class C4307b implements ViewPager.InterfaceC2847i {

        /* renamed from: a */
        public final WeakReference f14787a;

        public C4307b(BottomNavigationViewEx bottomNavigationViewEx) {
            this.f14787a = new WeakReference(bottomNavigationViewEx);
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: a */
        public void mo13475a(int i11, float f11, int i12) {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: b */
        public void mo13476b(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
        /* renamed from: c */
        public void mo13477c(int i11) {
            try {
                BottomNavigationViewEx bottomNavigationViewEx = (BottomNavigationViewEx) this.f14787a.get();
                if (bottomNavigationViewEx != null) {
                    bottomNavigationViewEx.setCurrentItem(i11);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: com.alibaba.felin.core.nav.BottomNavigationViewEx$c */
    public static class C4308c implements BottomNavigationView.InterfaceC10813c {

        /* renamed from: a */
        public BottomNavigationView.InterfaceC10813c f14788a;

        /* renamed from: b */
        public final WeakReference f14789b;

        /* renamed from: c */
        public boolean f14790c;

        /* renamed from: d */
        public SparseIntArray f14791d;

        /* renamed from: e */
        public int f14792e = -1;

        public C4308c(ViewPager viewPager, BottomNavigationViewEx bottomNavigationViewEx, boolean z11, BottomNavigationView.InterfaceC10813c interfaceC10813c) {
            this.f14789b = new WeakReference(viewPager);
            this.f14788a = interfaceC10813c;
            this.f14790c = z11;
            try {
                Menu menu = bottomNavigationViewEx.getMenu();
                int size = menu.size();
                this.f14791d = new SparseIntArray(size);
                for (int i11 = 0; i11 < size; i11++) {
                    this.f14791d.put(menu.getItem(i11).getItemId(), i11);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // com.google.android.material.navigation.NavigationBarView.InterfaceC10973c
        /* renamed from: a */
        public boolean mo17742a(MenuItem menuItem) {
            int i11;
            ViewPager viewPager;
            try {
                i11 = this.f14791d.get(menuItem.getItemId());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (this.f14792e == i11) {
                return true;
            }
            BottomNavigationView.InterfaceC10813c interfaceC10813c = this.f14788a;
            if ((interfaceC10813c != null && !interfaceC10813c.mo17742a(menuItem)) || (viewPager = (ViewPager) this.f14789b.get()) == null) {
                return false;
            }
            viewPager.m13437N(this.f14791d.get(menuItem.getItemId()), this.f14790c);
            this.f14792e = i11;
            return true;
        }

        /* renamed from: b */
        public void m18163b(BottomNavigationView.InterfaceC10813c interfaceC10813c) {
            this.f14788a = interfaceC10813c;
        }
    }

    public BottomNavigationViewEx(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14779g = true;
        m18159g();
    }

    /* renamed from: d */
    public static int m18154d(float f11) {
        Paint paint = new Paint();
        paint.setTextSize(f11);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return ((int) Math.ceil(fontMetrics.descent - fontMetrics.top)) + 2;
    }

    private BottomNavigationMenuView getBottomNavigationMenuView() {
        if (this.f14783k == null) {
            this.f14783k = (BottomNavigationMenuView) m18156c(BottomNavigationView.class, this, "menuView");
        }
        return this.f14783k;
    }

    /* renamed from: b */
    public BottomNavigationItemView m18155b(int i11) {
        return getBottomNavigationItemViews()[i11];
    }

    /* renamed from: c */
    public final Object m18156c(Class cls, Object obj, String str) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
            return null;
        } catch (NoSuchFieldException e12) {
            e12.printStackTrace();
            return null;
        } catch (Exception e13) {
            e13.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public TextView m18157e(int i11) {
        return (TextView) m18156c(BottomNavigationItemView.class, m18155b(i11), "largeLabel");
    }

    /* renamed from: f */
    public TextView m18158f(int i11) {
        return (TextView) m18156c(BottomNavigationItemView.class, m18155b(i11), "smallLabel");
    }

    /* renamed from: g */
    public final void m18159g() {
    }

    public BottomNavigationItemView[] getBottomNavigationItemViews() {
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f14784l;
        if (bottomNavigationItemViewArr != null) {
            return bottomNavigationItemViewArr;
        }
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        BottomNavigationItemView[] bottomNavigationItemViewArr2 = (BottomNavigationItemView[]) m18156c(bottomNavigationMenuView.getClass(), bottomNavigationMenuView, "buttons");
        this.f14784l = bottomNavigationItemViewArr2;
        return bottomNavigationItemViewArr2;
    }

    public int getCurrentItem() {
        try {
            BottomNavigationItemView[] bottomNavigationItemViews = getBottomNavigationItemViews();
            Menu menu = getMenu();
            for (int i11 = 0; i11 < bottomNavigationItemViews.length; i11++) {
                if (menu.getItem(i11).isChecked()) {
                    return i11;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return 0;
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getItemBackgroundResource() {
        try {
            return super.getItemBackgroundResource();
        } catch (Exception unused) {
            return 0;
        }
    }

    public int getItemCount() {
        BottomNavigationItemView[] bottomNavigationItemViews = getBottomNavigationItemViews();
        if (bottomNavigationItemViews == null) {
            return 0;
        }
        return bottomNavigationItemViews.length;
    }

    public int getItemHeight() {
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        return ((Integer) m18156c(bottomNavigationMenuView.getClass(), bottomNavigationMenuView, "itemHeight")).intValue();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    @Nullable
    public ColorStateList getItemIconTintList() {
        try {
            return super.getItemIconTintList();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    @Nullable
    public ColorStateList getItemTextColor() {
        try {
            return super.getItemTextColor();
        } catch (Exception unused) {
            return null;
        }
    }

    public BottomNavigationView.InterfaceC10813c getOnNavigationItemSelectedListener() {
        return (BottomNavigationView.InterfaceC10813c) m18156c(BottomNavigationView.class, this, "selectedListener");
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getSelectedItemId() {
        try {
            return super.getSelectedItemId();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: h */
    public final void m18160h(Class cls, Object obj, String str, Object obj2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(obj, obj2);
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
        } catch (NoSuchFieldException e12) {
            e12.printStackTrace();
        } catch (Exception e13) {
            e13.printStackTrace();
        }
    }

    /* renamed from: i */
    public void m18161i(int i11, int i12) {
        try {
            m18160h(BottomNavigationItemView.class, m18155b(i11), "defaultMargin", Integer.valueOf(i12));
            this.f14783k.updateMenuView();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public void inflateMenu(int i11) {
        try {
            super.inflateMenu(i11);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: j */
    public void m18162j(ViewPager viewPager, boolean z11) {
        C4307b c4307b;
        ViewPager viewPager2 = this.f14780h;
        if (viewPager2 != null && (c4307b = this.f14782j) != null) {
            viewPager2.m13433J(c4307b);
        }
        if (viewPager == null) {
            this.f14780h = null;
            super.setOnNavigationItemSelectedListener(null);
            return;
        }
        this.f14780h = viewPager;
        if (this.f14782j == null) {
            this.f14782j = new C4307b(this);
        }
        viewPager.m13446c(this.f14782j);
        C4308c c4308c = new C4308c(viewPager, this, z11, getOnNavigationItemSelectedListener());
        this.f14781i = c4308c;
        super.setOnNavigationItemSelectedListener(c4308c);
    }

    public void setCurrentItem(int i11) {
        if (i11 < 0 || i11 >= getMaxItemCount()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("item is out of bounds, we expected 0 - ");
            sb2.append(getMaxItemCount() - 1);
            sb2.append(". Actually ");
            sb2.append(i11);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        }
        try {
            BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
            ((View.OnClickListener) m18156c(bottomNavigationMenuView.getClass(), bottomNavigationMenuView, "onClickListener")).onClick(getBottomNavigationItemViews()[i11]);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void setIconVisibility(boolean z11) {
        ImageView imageView;
        try {
            BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
            BottomNavigationItemView[] bottomNavigationItemViews = getBottomNavigationItemViews();
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViews) {
                ((ImageView) m18156c(bottomNavigationItemView.getClass(), bottomNavigationItemView, "icon")).setVisibility(z11 ? 0 : 4);
            }
            if (!z11) {
                if (!this.f14777e) {
                    this.f14777e = true;
                    this.f14778f = getItemHeight();
                }
                BottomNavigationItemView bottomNavigationItemView2 = bottomNavigationItemViews[0];
                if (bottomNavigationItemView2 != null && (imageView = (ImageView) m18156c(bottomNavigationItemView2.getClass(), bottomNavigationItemView2, "icon")) != null) {
                    imageView.post(new RunnableC4306a(imageView));
                }
            } else if (!this.f14777e) {
                return;
            } else {
                setItemHeight(this.f14778f);
            }
            bottomNavigationMenuView.updateMenuView();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void setIconsMarginTop(int i11) {
        for (int i12 = 0; i12 < getItemCount(); i12++) {
            try {
                m18161i(i12, i11);
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public void setItemBackgroundResource(int i11) {
        try {
            super.setItemBackgroundResource(i11);
        } catch (Exception unused) {
        }
    }

    public void setItemHeight(int i11) {
        try {
            BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
            m18160h(bottomNavigationMenuView.getClass(), bottomNavigationMenuView, "itemHeight", Integer.valueOf(i11));
            bottomNavigationMenuView.updateMenuView();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        try {
            super.setItemIconTintList(colorStateList);
        } catch (Exception unused) {
        }
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        try {
            super.setItemTextColor(colorStateList);
        } catch (Exception unused) {
        }
    }

    public void setLargeTextSize(float f11) {
        try {
            int itemCount = getItemCount();
            for (int i11 = 0; i11 < itemCount; i11++) {
                m18157e(i11).setTextSize(f11);
            }
            this.f14783k.updateMenuView();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.google.android.material.bottomnavigation.BottomNavigationView
    public void setOnNavigationItemSelectedListener(@Nullable BottomNavigationView.InterfaceC10813c interfaceC10813c) {
        C4308c c4308c = this.f14781i;
        if (c4308c == null) {
            super.setOnNavigationItemSelectedListener(interfaceC10813c);
        } else {
            c4308c.m18163b(interfaceC10813c);
        }
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public void setSelectedItemId(int i11) {
        try {
            super.setSelectedItemId(i11);
        } catch (Exception unused) {
        }
    }

    public void setSmallTextSize(float f11) {
        try {
            int itemCount = getItemCount();
            for (int i11 = 0; i11 < itemCount; i11++) {
                m18158f(i11).setTextSize(f11);
            }
            this.f14783k.updateMenuView();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void setTextSize(float f11) {
        try {
            setLargeTextSize(f11);
            setSmallTextSize(f11);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void setTextVisibility(boolean z11) {
        this.f14779g = z11;
        try {
            BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
            for (BottomNavigationItemView bottomNavigationItemView : getBottomNavigationItemViews()) {
                TextView textView = (TextView) m18156c(bottomNavigationItemView.getClass(), bottomNavigationItemView, "largeLabel");
                TextView textView2 = (TextView) m18156c(bottomNavigationItemView.getClass(), bottomNavigationItemView, "smallLabel");
                if (!z11) {
                    if (!this.f14776d && !this.f14773a) {
                        this.f14776d = true;
                        this.f14774b = textView.getTextSize();
                        this.f14775c = textView2.getTextSize();
                    }
                    textView.setTextSize(0, 0.0f);
                    textView2.setTextSize(0, 0.0f);
                } else {
                    if (!this.f14776d) {
                        break;
                    }
                    textView.setTextSize(0, this.f14774b);
                    textView2.setTextSize(0, this.f14775c);
                }
            }
            if (!z11) {
                if (!this.f14777e) {
                    this.f14777e = true;
                    this.f14778f = getItemHeight();
                }
                setItemHeight(this.f14778f - m18154d(this.f14775c));
            } else if (!this.f14777e) {
                return;
            } else {
                setItemHeight(this.f14778f);
            }
            bottomNavigationMenuView.updateMenuView();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void setTypeface(Typeface typeface) {
        int itemCount = getItemCount();
        for (int i11 = 0; i11 < itemCount; i11++) {
            m18157e(i11).setTypeface(typeface);
            m18158f(i11).setTypeface(typeface);
        }
        this.f14783k.updateMenuView();
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        m18162j(viewPager, false);
    }
}
