package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.view.menu.InterfaceC0550i;
import androidx.appcompat.widget.AbstractC0673t0;
import androidx.appcompat.widget.AbstractViewOnTouchListenerC0639c0;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import com.p125uc.webview.export.extension.UCCore;
import p378l0.AbstractC18824j;
import p539r0.InterfaceC20578f;

@RestrictTo
/* loaded from: classes3.dex */
public class ActionMenuItemView extends AppCompatTextView implements InterfaceC0550i.a, View.OnClickListener, ActionMenuView.InterfaceC0568a {

    /* renamed from: h */
    public C0547f f1607h;

    /* renamed from: i */
    public CharSequence f1608i;

    /* renamed from: j */
    public Drawable f1609j;

    /* renamed from: k */
    public C0545d.b f1610k;

    /* renamed from: l */
    public AbstractViewOnTouchListenerC0639c0 f1611l;

    /* renamed from: m */
    public AbstractC0537b f1612m;

    /* renamed from: n */
    public boolean f1613n;

    /* renamed from: o */
    public boolean f1614o;

    /* renamed from: p */
    public int f1615p;

    /* renamed from: q */
    public int f1616q;

    /* renamed from: r */
    public int f1617r;

    /* renamed from: androidx.appcompat.view.menu.ActionMenuItemView$a */
    public class C0536a extends AbstractViewOnTouchListenerC0639c0 {
        public C0536a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0639c0
        /* renamed from: b */
        public InterfaceC20578f mo1637b() {
            AbstractC0537b abstractC0537b = ActionMenuItemView.this.f1612m;
            if (abstractC0537b != null) {
                return abstractC0537b.mo1639a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0639c0
        /* renamed from: c */
        public boolean mo1638c() {
            InterfaceC20578f interfaceC20578fMo1637b;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            C0545d.b bVar = actionMenuItemView.f1610k;
            return bVar != null && bVar.mo1669a(actionMenuItemView.f1607h) && (interfaceC20578fMo1637b = mo1637b()) != null && interfaceC20578fMo1637b.mo1648b();
        }
    }

    /* renamed from: androidx.appcompat.view.menu.ActionMenuItemView$b */
    public static abstract class AbstractC0537b {
        /* renamed from: a */
        public abstract InterfaceC20578f mo1639a();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0568a
    /* renamed from: a */
    public boolean mo1632a() {
        return m1634q();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0568a
    /* renamed from: b */
    public boolean mo1633b() {
        return m1634q() && this.f1607h.getIcon() == null;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0550i.a
    public C0547f getItemData() {
        return this.f1607h;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0550i.a
    public void initialize(C0547f c0547f, int i11) {
        this.f1607h = c0547f;
        setIcon(c0547f.getIcon());
        setTitle(c0547f.m1771i(this));
        setId(c0547f.getItemId());
        setVisibility(c0547f.isVisible() ? 0 : 8);
        setEnabled(c0547f.isEnabled());
        if (c0547f.hasSubMenu() && this.f1611l == null) {
            this.f1611l = new C0536a();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C0545d.b bVar = this.f1610k;
        if (bVar != null) {
            bVar.mo1669a(this.f1607h);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f1613n = m1635r();
        m1636s();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i11, int i12) {
        int i13;
        boolean zM1634q = m1634q();
        if (zM1634q && (i13 = this.f1616q) >= 0) {
            super.setPadding(i13, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.f1615p) : this.f1615p;
        if (mode != 1073741824 && this.f1615p > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, UCCore.VERIFY_POLICY_QUICK), i12);
        }
        if (zM1634q || this.f1609j == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f1609j.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC0639c0 abstractViewOnTouchListenerC0639c0;
        if (this.f1607h.hasSubMenu() && (abstractViewOnTouchListenerC0639c0 = this.f1611l) != null && abstractViewOnTouchListenerC0639c0.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0550i.a
    public boolean prefersCondensedTitle() {
        return true;
    }

    /* renamed from: q */
    public boolean m1634q() {
        return !TextUtils.isEmpty(getText());
    }

    /* renamed from: r */
    public final boolean m1635r() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i11 = configuration.screenWidthDp;
        int i12 = configuration.screenHeightDp;
        if (i11 < 480) {
            return (i11 >= 640 && i12 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    /* renamed from: s */
    public final void m1636s() {
        boolean z11 = true;
        boolean z12 = !TextUtils.isEmpty(this.f1608i);
        if (this.f1609j != null && (!this.f1607h.m1763B() || (!this.f1613n && !this.f1614o))) {
            z11 = false;
        }
        boolean z13 = z12 & z11;
        setText(z13 ? this.f1608i : null);
        CharSequence contentDescription = this.f1607h.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z13 ? null : this.f1607h.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f1607h.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            AbstractC0673t0.m2476a(this, z13 ? null : this.f1607h.getTitle());
        } else {
            AbstractC0673t0.m2476a(this, tooltipText);
        }
    }

    public void setCheckable(boolean z11) {
    }

    public void setChecked(boolean z11) {
    }

    public void setExpandedFormat(boolean z11) {
        if (this.f1614o != z11) {
            this.f1614o = z11;
            C0547f c0547f = this.f1607h;
            if (c0547f != null) {
                c0547f.m1766c();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f1609j = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i11 = this.f1617r;
            if (intrinsicWidth > i11) {
                intrinsicHeight = (int) (intrinsicHeight * (i11 / intrinsicWidth));
                intrinsicWidth = i11;
            }
            if (intrinsicHeight > i11) {
                intrinsicWidth = (int) (intrinsicWidth * (i11 / intrinsicHeight));
            } else {
                i11 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i11);
        }
        setCompoundDrawables(drawable, null, null, null);
        m1636s();
    }

    public void setItemInvoker(C0545d.b bVar) {
        this.f1610k = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i11, int i12, int i13, int i14) {
        this.f1616q = i11;
        super.setPadding(i11, i12, i13, i14);
    }

    public void setPopupCallback(AbstractC0537b abstractC0537b) {
        this.f1612m = abstractC0537b;
    }

    public void setTitle(CharSequence charSequence) {
        this.f1608i = charSequence;
        m1636s();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Resources resources = context.getResources();
        this.f1613n = m1635r();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC18824j.f54883v, i11, 0);
        this.f1615p = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC18824j.f54888w, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f1617r = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f1616q = -1;
        setSaveEnabled(false);
    }
}
