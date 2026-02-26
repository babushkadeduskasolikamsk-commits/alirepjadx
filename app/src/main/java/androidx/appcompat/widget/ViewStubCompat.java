package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.ref.WeakReference;
import p378l0.AbstractC18824j;

@RestrictTo
/* loaded from: classes.dex */
public final class ViewStubCompat extends View {

    /* renamed from: a */
    public int f2274a;

    /* renamed from: b */
    public int f2275b;

    /* renamed from: c */
    public WeakReference f2276c;

    /* renamed from: d */
    public LayoutInflater f2277d;

    /* renamed from: androidx.appcompat.widget.ViewStubCompat$a */
    /* loaded from: classes3.dex */
    public interface InterfaceC0633a {
    }

    public ViewStubCompat(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public View m2141a() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        }
        if (this.f2274a == 0) {
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        LayoutInflater layoutInflaterFrom = this.f2277d;
        if (layoutInflaterFrom == null) {
            layoutInflaterFrom = LayoutInflater.from(getContext());
        }
        View viewInflate = layoutInflaterFrom.inflate(this.f2274a, viewGroup, false);
        int i11 = this.f2275b;
        if (i11 != -1) {
            viewInflate.setId(i11);
        }
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(viewInflate, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(viewInflate, iIndexOfChild);
        }
        this.f2276c = new WeakReference(viewInflate);
        return viewInflate;
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    public int getInflatedId() {
        return this.f2275b;
    }

    public LayoutInflater getLayoutInflater() {
        return this.f2277d;
    }

    public int getLayoutResource() {
        return this.f2274a;
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int i11) {
        this.f2275b = i11;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.f2277d = layoutInflater;
    }

    public void setLayoutResource(int i11) {
        this.f2274a = i11;
    }

    public void setOnInflateListener(InterfaceC0633a interfaceC0633a) {
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        WeakReference weakReference = this.f2276c;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (view == null) {
                throw new IllegalStateException("setVisibility called on un-referenced view");
            }
            view.setVisibility(i11);
            return;
        }
        super.setVisibility(i11);
        if (i11 == 0 || i11 == 4) {
            m2141a();
        }
    }

    public ViewStubCompat(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f2274a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC18824j.f54779a4, i11, 0);
        this.f2275b = typedArrayObtainStyledAttributes.getResourceId(AbstractC18824j.f54797d4, -1);
        this.f2274a = typedArrayObtainStyledAttributes.getResourceId(AbstractC18824j.f54791c4, 0);
        setId(typedArrayObtainStyledAttributes.getResourceId(AbstractC18824j.f54785b4, -1));
        typedArrayObtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }
}
