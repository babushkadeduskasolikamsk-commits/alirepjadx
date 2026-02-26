package com.alibaba.felin.core.step.vertical;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ma.C19068b;
import ma.InterfaceC19067a;
import p620t9.AbstractC21812e;
import p620t9.AbstractC21818k;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class FelinVerticalStepperView extends FrameLayout {

    /* renamed from: a */
    public RecyclerView f15126a;

    /* renamed from: b */
    public C4373a f15127b;

    /* renamed from: c */
    public int f15128c;

    /* renamed from: d */
    public String[] f15129d;

    /* renamed from: e */
    public boolean f15130e;

    /* renamed from: f */
    public int f15131f;

    /* renamed from: g */
    public int f15132g;

    /* renamed from: h */
    public int f15133h;

    /* renamed from: i */
    public int f15134i;

    /* renamed from: j */
    public int f15135j;

    /* renamed from: k */
    public Drawable f15136k;

    /* renamed from: com.alibaba.felin.core.step.vertical.FelinVerticalStepperView$a */
    public class C4373a extends RecyclerView.Adapter {

        /* renamed from: com.alibaba.felin.core.step.vertical.FelinVerticalStepperView$a$a */
        public class a extends RecyclerView.AbstractC2584z {

            /* renamed from: u */
            public FelinVerticalStepperItemView f15138u;

            public a(FelinVerticalStepperItemView felinVerticalStepperItemView) {
                super(felinVerticalStepperItemView);
                this.f15138u = felinVerticalStepperItemView;
                this.f15138u.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            }
        }

        public C4373a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public void mo11318x(a aVar, int i11) {
            aVar.f15138u.setIndex(i11 + 1);
            aVar.f15138u.setIsLastStep(i11 == mo11122g() - 1);
            FelinVerticalStepperView.this.getStepperAdapter();
            throw null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: K, reason: merged with bridge method [inline-methods] */
        public a mo11319z(ViewGroup viewGroup, int i11) {
            return new a(new FelinVerticalStepperItemView(viewGroup.getContext()));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: g */
        public int mo11122g() {
            return FelinVerticalStepperView.this.getStepCount();
        }
    }

    public FelinVerticalStepperView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15128c = 0;
        this.f15129d = null;
        m18321a(context);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64573P2, i11, AbstractC21818k.f64471h);
            this.f15132g = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64615W2, this.f15132g);
            this.f15133h = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64579Q2, this.f15133h);
            this.f15131f = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64585R2, this.f15131f);
            this.f15130e = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64597T2, true);
            this.f15134i = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64609V2, this.f15134i);
            this.f15135j = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64603U2, this.f15135j);
            if (typedArrayObtainStyledAttributes.hasValue(AbstractC21819l.f64591S2)) {
                this.f15136k = typedArrayObtainStyledAttributes.getDrawable(AbstractC21819l.f64591S2);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        setAnimationEnabled(this.f15130e);
    }

    /* renamed from: a */
    public final void m18321a(Context context) {
        this.f15126a = new RecyclerView(context);
        this.f15127b = new C4373a();
        this.f15126a.setClipToPadding(false);
        this.f15126a.setPadding(0, getResources().getDimensionPixelSize(AbstractC21812e.f64372z), 0, 0);
        this.f15126a.m11829h(new C19068b(getResources().getDimensionPixelSize(AbstractC21812e.f64346A)));
        this.f15126a.setLayoutManager(new LinearLayoutManager(context));
        this.f15126a.setAdapter(this.f15127b);
        addView(this.f15126a, new FrameLayout.LayoutParams(-1, -1));
    }

    /* renamed from: b */
    public void m18322b() {
        String[] strArr = this.f15129d;
        if (strArr != null) {
            int length = strArr.length;
            throw null;
        }
        strArr.getClass();
        this.f15127b.m11887m();
    }

    public int getActivatedColor() {
        return this.f15133h;
    }

    public int getAnimationDuration() {
        return this.f15131f;
    }

    public int getCurrentStep() {
        return this.f15128c;
    }

    public Drawable getDoneIcon() {
        return this.f15136k;
    }

    public int getErrorColor() {
        return this.f15135j;
    }

    public int getLineColor() {
        return this.f15134i;
    }

    public int getNormalColor() {
        return this.f15132g;
    }

    public int getStepCount() {
        return 0;
    }

    public InterfaceC19067a getStepperAdapter() {
        return null;
    }

    public void setActivatedColor(@ColorInt int i11) {
        this.f15133h = i11;
        this.f15127b.m11887m();
    }

    public void setActivatedColorResource(@ColorRes int i11) {
        setActivatedColor(getResources().getColor(i11));
    }

    public void setAnimationEnabled(boolean z11) {
        this.f15130e = z11;
    }

    public void setCurrentStep(int i11) {
        int iMin = Math.min(i11, this.f15128c);
        int iAbs = Math.abs(this.f15128c - i11) + 1;
        this.f15128c = i11;
        if (this.f15130e) {
            this.f15127b.m11892r(iMin, iAbs);
        } else {
            this.f15127b.m11887m();
        }
    }

    public void setErrorColor(@ColorInt int i11) {
        this.f15135j = i11;
        this.f15127b.m11887m();
    }

    public void setErrorColorResource(@ColorRes int i11) {
        setErrorColor(getResources().getColor(i11));
    }

    public void setLineColor(@ColorInt int i11) {
        this.f15134i = i11;
        this.f15127b.m11887m();
    }

    public void setLineColorResource(@ColorRes int i11) {
        setLineColor(getResources().getColor(i11));
    }

    public void setNormalColor(@ColorInt int i11) {
        this.f15132g = i11;
        this.f15127b.m11887m();
    }

    public void setNormalColorResource(@ColorRes int i11) {
        setNormalColor(getResources().getColor(i11));
    }

    public void setStepperAdapter(InterfaceC19067a interfaceC19067a) {
        m18322b();
    }
}
