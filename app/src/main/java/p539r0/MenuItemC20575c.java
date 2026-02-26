package p539r0;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.AbstractC1668b;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p503q0.InterfaceC20333c;
import p634u2.InterfaceMenuItemC21973b;

/* renamed from: r0.c */
/* loaded from: classes3.dex */
public class MenuItemC20575c extends AbstractC20574b implements MenuItem {

    /* renamed from: d */
    public final InterfaceMenuItemC21973b f60625d;

    /* renamed from: e */
    public Method f60626e;

    /* renamed from: r0.c$a */
    public class a extends AbstractC1668b implements ActionProvider.VisibilityListener {

        /* renamed from: d */
        public AbstractC1668b.b f60627d;

        /* renamed from: e */
        public final ActionProvider f60628e;

        public a(Context context, ActionProvider actionProvider) {
            super(context);
            this.f60628e = actionProvider;
        }

        @Override // androidx.core.view.AbstractC1668b
        /* renamed from: a */
        public boolean mo7550a() {
            return this.f60628e.hasSubMenu();
        }

        @Override // androidx.core.view.AbstractC1668b
        /* renamed from: b */
        public boolean mo7551b() {
            return this.f60628e.isVisible();
        }

        @Override // androidx.core.view.AbstractC1668b
        /* renamed from: c */
        public View mo7552c(MenuItem menuItem) {
            return this.f60628e.onCreateActionView(menuItem);
        }

        @Override // androidx.core.view.AbstractC1668b
        /* renamed from: d */
        public boolean mo7553d() {
            return this.f60628e.onPerformDefaultAction();
        }

        @Override // androidx.core.view.AbstractC1668b
        /* renamed from: e */
        public void mo7554e(SubMenu subMenu) {
            this.f60628e.onPrepareSubMenu(MenuItemC20575c.this.m65777d(subMenu));
        }

        @Override // androidx.core.view.AbstractC1668b
        /* renamed from: f */
        public boolean mo7555f() {
            return this.f60628e.overridesItemVisibility();
        }

        @Override // androidx.core.view.AbstractC1668b
        /* renamed from: i */
        public void mo7558i(AbstractC1668b.b bVar) {
            this.f60627d = bVar;
            this.f60628e.setVisibilityListener(bVar != null ? this : null);
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z11) {
            AbstractC1668b.b bVar = this.f60627d;
            if (bVar != null) {
                bVar.onActionProviderVisibilityChanged(z11);
            }
        }
    }

    /* renamed from: r0.c$b */
    public static class b extends FrameLayout implements InterfaceC20333c {

        /* renamed from: a */
        public final CollapsibleActionView f60630a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(View view) {
            super(view.getContext());
            this.f60630a = (CollapsibleActionView) view;
            addView(view);
        }

        /* renamed from: a */
        public View m65783a() {
            return (View) this.f60630a;
        }

        @Override // p503q0.InterfaceC20333c
        public void onActionViewCollapsed() {
            this.f60630a.onActionViewCollapsed();
        }

        @Override // p503q0.InterfaceC20333c
        public void onActionViewExpanded() {
            this.f60630a.onActionViewExpanded();
        }
    }

    /* renamed from: r0.c$c */
    public class c implements MenuItem.OnActionExpandListener {

        /* renamed from: a */
        public final MenuItem.OnActionExpandListener f60631a;

        public c(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.f60631a = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f60631a.onMenuItemActionCollapse(MenuItemC20575c.this.m65776c(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f60631a.onMenuItemActionExpand(MenuItemC20575c.this.m65776c(menuItem));
        }
    }

    /* renamed from: r0.c$d */
    public class d implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a */
        public final MenuItem.OnMenuItemClickListener f60633a;

        public d(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.f60633a = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.f60633a.onMenuItemClick(MenuItemC20575c.this.m65776c(menuItem));
        }
    }

    public MenuItemC20575c(Context context, InterfaceMenuItemC21973b interfaceMenuItemC21973b) {
        super(context);
        if (interfaceMenuItemC21973b == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f60625d = interfaceMenuItemC21973b;
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.f60625d.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.f60625d.expandActionView();
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        AbstractC1668b abstractC1668bMo1764a = this.f60625d.mo1764a();
        if (abstractC1668bMo1764a instanceof a) {
            return ((a) abstractC1668bMo1764a).f60628e;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = this.f60625d.getActionView();
        return actionView instanceof b ? ((b) actionView).m65783a() : actionView;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f60625d.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f60625d.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f60625d.getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f60625d.getGroupId();
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f60625d.getIcon();
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f60625d.getIconTintList();
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f60625d.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f60625d.getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f60625d.getItemId();
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f60625d.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.f60625d.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f60625d.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f60625d.getOrder();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return m65777d(this.f60625d.getSubMenu());
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f60625d.getTitle();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.f60625d.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f60625d.getTooltipText();
    }

    /* renamed from: h */
    public void m65781h(boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            if (this.f60626e == null) {
                this.f60626e = this.f60625d.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
            }
            this.f60626e.invoke(this.f60625d, Boolean.valueOf(z11));
        } catch (Exception unused) {
        }
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f60625d.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f60625d.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.f60625d.isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.f60625d.isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.f60625d.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.f60625d.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        a aVar = new a(this.f60622a, actionProvider);
        InterfaceMenuItemC21973b interfaceMenuItemC21973b = this.f60625d;
        if (actionProvider == null) {
            aVar = null;
        }
        interfaceMenuItemC21973b.mo1765b(aVar);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new b(view);
        }
        this.f60625d.setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c11) {
        this.f60625d.setAlphabeticShortcut(c11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z11) {
        this.f60625d.setCheckable(z11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z11) {
        this.f60625d.setChecked(z11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f60625d.setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z11) {
        this.f60625d.setEnabled(z11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f60625d.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f60625d.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f60625d.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f60625d.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c11) {
        this.f60625d.setNumericShortcut(c11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f60625d.setOnActionExpandListener(onActionExpandListener != null ? new c(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f60625d.setOnMenuItemClickListener(onMenuItemClickListener != null ? new d(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c11, char c12) {
        this.f60625d.setShortcut(c11, c12);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i11) {
        this.f60625d.setShowAsAction(i11);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i11) {
        this.f60625d.setShowAsActionFlags(i11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f60625d.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f60625d.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f60625d.setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z11) {
        return this.f60625d.setVisible(z11);
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c11, int i11) {
        this.f60625d.setAlphabeticShortcut(c11, i11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i11) {
        this.f60625d.setIcon(i11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c11, int i11) {
        this.f60625d.setNumericShortcut(c11, i11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c11, char c12, int i11, int i12) {
        this.f60625d.setShortcut(c11, c12, i11, i12);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i11) {
        this.f60625d.setTitle(i11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i11) {
        this.f60625d.setActionView(i11);
        View actionView = this.f60625d.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.f60625d.setActionView(new b(actionView));
        }
        return this;
    }
}
