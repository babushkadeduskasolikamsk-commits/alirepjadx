package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.InterfaceC0550i;
import androidx.appcompat.widget.C0663o0;
import p378l0.AbstractC18815a;
import p378l0.AbstractC18820f;
import p378l0.AbstractC18821g;
import p378l0.AbstractC18824j;

@RestrictTo
/* loaded from: classes3.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC0550i.a, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: a */
    public C0547f f1659a;

    /* renamed from: b */
    public ImageView f1660b;

    /* renamed from: c */
    public RadioButton f1661c;

    /* renamed from: d */
    public TextView f1662d;

    /* renamed from: e */
    public CheckBox f1663e;

    /* renamed from: f */
    public TextView f1664f;

    /* renamed from: g */
    public ImageView f1665g;

    /* renamed from: h */
    public ImageView f1666h;

    /* renamed from: i */
    public LinearLayout f1667i;

    /* renamed from: j */
    public Drawable f1668j;

    /* renamed from: k */
    public int f1669k;

    /* renamed from: l */
    public Context f1670l;

    /* renamed from: m */
    public boolean f1671m;

    /* renamed from: n */
    public Drawable f1672n;

    /* renamed from: o */
    public boolean f1673o;

    /* renamed from: p */
    public LayoutInflater f1674p;

    /* renamed from: q */
    public boolean f1675q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC18815a.f54448C);
    }

    private LayoutInflater getInflater() {
        if (this.f1674p == null) {
            this.f1674p = LayoutInflater.from(getContext());
        }
        return this.f1674p;
    }

    private void setSubMenuArrowVisible(boolean z11) {
        ImageView imageView = this.f1665g;
        if (imageView != null) {
            imageView.setVisibility(z11 ? 0 : 8);
        }
    }

    /* renamed from: a */
    public final void m1670a(View view) {
        m1671b(view, -1);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f1666h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f1666h.getLayoutParams();
        rect.top += this.f1666h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* renamed from: b */
    public final void m1671b(View view, int i11) {
        LinearLayout linearLayout = this.f1667i;
        if (linearLayout != null) {
            linearLayout.addView(view, i11);
        } else {
            addView(view, i11);
        }
    }

    /* renamed from: c */
    public final void m1672c() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(AbstractC18821g.f54610j, (ViewGroup) this, false);
        this.f1663e = checkBox;
        m1670a(checkBox);
    }

    /* renamed from: d */
    public final void m1673d() {
        ImageView imageView = (ImageView) getInflater().inflate(AbstractC18821g.f54611k, (ViewGroup) this, false);
        this.f1660b = imageView;
        m1671b(imageView, 0);
    }

    /* renamed from: e */
    public final void m1674e() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(AbstractC18821g.f54613m, (ViewGroup) this, false);
        this.f1661c = radioButton;
        m1670a(radioButton);
    }

    /* renamed from: f */
    public void m1675f(boolean z11, char c11) {
        int i11 = (z11 && this.f1659a.m1762A()) ? 0 : 8;
        if (i11 == 0) {
            this.f1664f.setText(this.f1659a.m1770h());
        }
        if (this.f1664f.getVisibility() != i11) {
            this.f1664f.setVisibility(i11);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0550i.a
    public C0547f getItemData() {
        return this.f1659a;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0550i.a
    public void initialize(C0547f c0547f, int i11) {
        this.f1659a = c0547f;
        setVisibility(c0547f.isVisible() ? 0 : 8);
        setTitle(c0547f.m1771i(this));
        setCheckable(c0547f.isCheckable());
        m1675f(c0547f.m1762A(), c0547f.m1769g());
        setIcon(c0547f.getIcon());
        setEnabled(c0547f.isEnabled());
        setSubMenuArrowVisible(c0547f.hasSubMenu());
        setContentDescription(c0547f.getContentDescription());
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f1668j);
        TextView textView = (TextView) findViewById(AbstractC18820f.f54571S);
        this.f1662d = textView;
        int i11 = this.f1669k;
        if (i11 != -1) {
            textView.setTextAppearance(this.f1670l, i11);
        }
        this.f1664f = (TextView) findViewById(AbstractC18820f.f54564L);
        ImageView imageView = (ImageView) findViewById(AbstractC18820f.f54567O);
        this.f1665g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f1672n);
        }
        this.f1666h = (ImageView) findViewById(AbstractC18820f.f54595u);
        this.f1667i = (LinearLayout) findViewById(AbstractC18820f.f54587m);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        if (this.f1660b != null && this.f1671m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f1660b.getLayoutParams();
            int i13 = layoutParams.height;
            if (i13 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i13;
            }
        }
        super.onMeasure(i11, i12);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0550i.a
    public boolean prefersCondensedTitle() {
        return false;
    }

    public void setCheckable(boolean z11) {
        CompoundButton compoundButton;
        View view;
        if (!z11 && this.f1661c == null && this.f1663e == null) {
            return;
        }
        if (this.f1659a.m1775m()) {
            if (this.f1661c == null) {
                m1674e();
            }
            compoundButton = this.f1661c;
            view = this.f1663e;
        } else {
            if (this.f1663e == null) {
                m1672c();
            }
            compoundButton = this.f1663e;
            view = this.f1661c;
        }
        if (z11) {
            compoundButton.setChecked(this.f1659a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f1663e;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f1661c;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z11) {
        CompoundButton compoundButton;
        if (this.f1659a.m1775m()) {
            if (this.f1661c == null) {
                m1674e();
            }
            compoundButton = this.f1661c;
        } else {
            if (this.f1663e == null) {
                m1672c();
            }
            compoundButton = this.f1663e;
        }
        compoundButton.setChecked(z11);
    }

    public void setForceShowIcon(boolean z11) {
        this.f1675q = z11;
        this.f1671m = z11;
    }

    public void setGroupDividerEnabled(boolean z11) {
        ImageView imageView = this.f1666h;
        if (imageView != null) {
            imageView.setVisibility((this.f1673o || !z11) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z11 = this.f1659a.m1788z() || this.f1675q;
        if (z11 || this.f1671m) {
            ImageView imageView = this.f1660b;
            if (imageView == null && drawable == null && !this.f1671m) {
                return;
            }
            if (imageView == null) {
                m1673d();
            }
            if (drawable == null && !this.f1671m) {
                this.f1660b.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f1660b;
            if (!z11) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f1660b.getVisibility() != 0) {
                this.f1660b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f1662d.getVisibility() != 8) {
                this.f1662d.setVisibility(8);
            }
        } else {
            this.f1662d.setText(charSequence);
            if (this.f1662d.getVisibility() != 0) {
                this.f1662d.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet);
        C0663o0 c0663o0M2346v = C0663o0.m2346v(getContext(), attributeSet, AbstractC18824j.f54795d2, i11, 0);
        this.f1668j = c0663o0M2346v.m2353g(AbstractC18824j.f54806f2);
        this.f1669k = c0663o0M2346v.m2360n(AbstractC18824j.f54801e2, -1);
        this.f1671m = c0663o0M2346v.m2347a(AbstractC18824j.f54811g2, false);
        this.f1670l = context;
        this.f1672n = c0663o0M2346v.m2353g(AbstractC18824j.f54816h2);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, AbstractC18815a.f54485z, 0);
        this.f1673o = typedArrayObtainStyledAttributes.hasValue(0);
        c0663o0M2346v.m2367x();
        typedArrayObtainStyledAttributes.recycle();
    }
}
