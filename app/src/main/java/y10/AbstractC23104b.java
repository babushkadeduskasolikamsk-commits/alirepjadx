package y10;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import androidx.core.util.AbstractC1614i;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.InterfaceC10928b;
import java.util.ArrayList;
import java.util.List;
import l10.AbstractC18834a;
import l10.AbstractC18835b;
import l10.C18840g;

/* renamed from: y10.b */
/* loaded from: classes5.dex */
public abstract class AbstractC23104b implements InterfaceC10928b {

    /* renamed from: a */
    public final Context f68498a;

    /* renamed from: b */
    public final ExtendedFloatingActionButton f68499b;

    /* renamed from: c */
    public final ArrayList f68500c = new ArrayList();

    /* renamed from: d */
    public final C23103a f68501d;

    /* renamed from: e */
    public C18840g f68502e;

    /* renamed from: f */
    public C18840g f68503f;

    /* renamed from: y10.b$a */
    public class a extends Property {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            return Float.valueOf(AbstractC18834a.m60534a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.f33455H.getColorForState(extendedFloatingActionButton.getDrawableState(), AbstractC23104b.this.f68499b.f33455H.getDefaultColor()))));
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f11) {
            int colorForState = extendedFloatingActionButton.f33455H.getColorForState(extendedFloatingActionButton.getDrawableState(), AbstractC23104b.this.f68499b.f33455H.getDefaultColor());
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(Color.argb((int) (AbstractC18834a.m60534a(0.0f, Color.alpha(colorForState) / 255.0f, f11.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f11.floatValue() == 1.0f) {
                extendedFloatingActionButton.m38804C(extendedFloatingActionButton.f33455H);
            } else {
                extendedFloatingActionButton.m38804C(colorStateListValueOf);
            }
        }
    }

    public AbstractC23104b(ExtendedFloatingActionButton extendedFloatingActionButton, C23103a c23103a) {
        this.f68499b = extendedFloatingActionButton;
        this.f68498a = extendedFloatingActionButton.getContext();
        this.f68501d = c23103a;
    }

    @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
    /* renamed from: b */
    public C18840g mo38931b() {
        return this.f68503f;
    }

    @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
    /* renamed from: d */
    public final void mo38932d(C18840g c18840g) {
        this.f68503f = c18840g;
    }

    @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
    /* renamed from: e */
    public void mo38833e() {
        this.f68501d.m73084b();
    }

    @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
    /* renamed from: g */
    public void mo38830g() {
        this.f68501d.m73084b();
    }

    @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
    /* renamed from: h */
    public AnimatorSet mo38831h() {
        return m73087l(m73088m());
    }

    @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
    /* renamed from: i */
    public final List mo38933i() {
        return this.f68500c;
    }

    /* renamed from: l */
    public AnimatorSet m73087l(C18840g c18840g) {
        ArrayList arrayList = new ArrayList();
        if (c18840g.m60552i("opacity")) {
            arrayList.add(c18840g.m60549f("opacity", this.f68499b, View.ALPHA));
        }
        if (c18840g.m60552i("scale")) {
            arrayList.add(c18840g.m60549f("scale", this.f68499b, View.SCALE_Y));
            arrayList.add(c18840g.m60549f("scale", this.f68499b, View.SCALE_X));
        }
        if (c18840g.m60552i("width")) {
            arrayList.add(c18840g.m60549f("width", this.f68499b, ExtendedFloatingActionButton.f33444M));
        }
        if (c18840g.m60552i("height")) {
            arrayList.add(c18840g.m60549f("height", this.f68499b, ExtendedFloatingActionButton.f33445N));
        }
        if (c18840g.m60552i("paddingStart")) {
            arrayList.add(c18840g.m60549f("paddingStart", this.f68499b, ExtendedFloatingActionButton.f33446O));
        }
        if (c18840g.m60552i("paddingEnd")) {
            arrayList.add(c18840g.m60549f("paddingEnd", this.f68499b, ExtendedFloatingActionButton.f33447P));
        }
        if (c18840g.m60552i("labelOpacity")) {
            arrayList.add(c18840g.m60549f("labelOpacity", this.f68499b, new a(Float.class, "LABEL_OPACITY_PROPERTY")));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        AbstractC18835b.m60537a(animatorSet, arrayList);
        return animatorSet;
    }

    /* renamed from: m */
    public final C18840g m73088m() {
        C18840g c18840g = this.f68503f;
        if (c18840g != null) {
            return c18840g;
        }
        if (this.f68502e == null) {
            this.f68502e = C18840g.m60546d(this.f68498a, mo38829f());
        }
        return (C18840g) AbstractC1614i.m7168g(this.f68502e);
    }

    @Override // com.google.android.material.floatingactionbutton.InterfaceC10928b
    public void onAnimationStart(Animator animator) {
        this.f68501d.m73085c(animator);
    }
}
