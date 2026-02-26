package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import p320j3.C17393f;
import p378l0.AbstractC18824j;

/* renamed from: androidx.appcompat.widget.i */
/* loaded from: classes.dex */
public class C0650i {

    /* renamed from: a */
    public final TextView f2375a;

    /* renamed from: b */
    public final C17393f f2376b;

    public C0650i(TextView textView) {
        this.f2375a = textView;
        this.f2376b = new C17393f(textView, false);
    }

    /* renamed from: a */
    public InputFilter[] m2277a(InputFilter[] inputFilterArr) {
        return this.f2376b.m56602a(inputFilterArr);
    }

    /* renamed from: b */
    public boolean m2278b() {
        return this.f2376b.m56603b();
    }

    /* renamed from: c */
    public void m2279c(AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = this.f2375a.getContext().obtainStyledAttributes(attributeSet, AbstractC18824j.f54819i0, i11, 0);
        try {
            boolean z11 = typedArrayObtainStyledAttributes.hasValue(AbstractC18824j.f54889w0) ? typedArrayObtainStyledAttributes.getBoolean(AbstractC18824j.f54889w0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m2281e(z11);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* renamed from: d */
    public void m2280d(boolean z11) {
        this.f2376b.m56604c(z11);
    }

    /* renamed from: e */
    public void m2281e(boolean z11) {
        this.f2376b.m56605d(z11);
    }

    /* renamed from: f */
    public TransformationMethod m2282f(TransformationMethod transformationMethod) {
        return this.f2376b.m56606e(transformationMethod);
    }
}
