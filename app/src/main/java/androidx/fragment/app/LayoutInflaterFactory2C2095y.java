package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import p353k3.AbstractC17654c;

/* renamed from: androidx.fragment.app.y */
/* loaded from: classes.dex */
public class LayoutInflaterFactory2C2095y implements LayoutInflater.Factory2 {

    /* renamed from: a */
    public final FragmentManager f7614a;

    /* renamed from: androidx.fragment.app.y$a */
    /* loaded from: classes3.dex */
    public class a implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ C2071m0 f7615a;

        public a(C2071m0 c2071m0) {
            this.f7615a = c2071m0;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentM9978k = this.f7615a.m9978k();
            this.f7615a.m9980m();
            SpecialEffectsController.m9866u((ViewGroup) fragmentM9978k.f7235J.getParent(), LayoutInflaterFactory2C2095y.this.f7614a).m9881q();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public LayoutInflaterFactory2C2095y(FragmentManager fragmentManager) {
        this.f7614a = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        C2071m0 c2071m0M9693B;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f7614a);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17654c.f52417a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(AbstractC17654c.f52418b);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC17654c.f52419c, -1);
        String string = typedArrayObtainStyledAttributes.getString(AbstractC17654c.f52420d);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !AbstractC2088u.m10106b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id2 = view != null ? view.getId() : 0;
        if (id2 == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentM9789p0 = resourceId != -1 ? this.f7614a.m9789p0(resourceId) : null;
        if (fragmentM9789p0 == null && string != null) {
            fragmentM9789p0 = this.f7614a.m9792q0(string);
        }
        if (fragmentM9789p0 == null && id2 != -1) {
            fragmentM9789p0 = this.f7614a.m9789p0(id2);
        }
        if (fragmentM9789p0 == null) {
            fragmentM9789p0 = this.f7614a.m9699D0().mo9822a(context.getClassLoader(), attributeValue);
            fragmentM9789p0.f7267p = true;
            fragmentM9789p0.f7279y = resourceId != 0 ? resourceId : id2;
            fragmentM9789p0.f7280z = id2;
            fragmentM9789p0.f7226A = string;
            fragmentM9789p0.f7269q = true;
            FragmentManager fragmentManager = this.f7614a;
            fragmentM9789p0.f7275u = fragmentManager;
            fragmentM9789p0.f7276v = fragmentManager.m9708G0();
            fragmentM9789p0.mo9503A3(this.f7614a.m9708G0().m10110f(), attributeSet, fragmentM9789p0.f7251b);
            c2071m0M9693B = this.f7614a.m9777l(fragmentM9789p0);
            if (FragmentManager.m9674T0(2)) {
                fragmentM9789p0.toString();
                Integer.toHexString(resourceId);
            }
        } else {
            if (fragmentM9789p0.f7269q) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
            }
            fragmentM9789p0.f7269q = true;
            FragmentManager fragmentManager2 = this.f7614a;
            fragmentM9789p0.f7275u = fragmentManager2;
            fragmentM9789p0.f7276v = fragmentManager2.m9708G0();
            fragmentM9789p0.mo9503A3(this.f7614a.m9708G0().m10110f(), attributeSet, fragmentM9789p0.f7251b);
            c2071m0M9693B = this.f7614a.m9693B(fragmentM9789p0);
            if (FragmentManager.m9674T0(2)) {
                fragmentM9789p0.toString();
                Integer.toHexString(resourceId);
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        FragmentStrictMode.m10091g(fragmentM9789p0, viewGroup);
        fragmentM9789p0.f7234I = viewGroup;
        c2071m0M9693B.m9980m();
        c2071m0M9693B.m9977j();
        View view2 = fragmentM9789p0.f7235J;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentM9789p0.f7235J.getTag() == null) {
            fragmentM9789p0.f7235J.setTag(string);
        }
        fragmentM9789p0.f7235J.addOnAttachStateChangeListener(new a(c2071m0M9693B));
        return fragmentM9789p0.f7235J;
    }
}
