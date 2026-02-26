package p320j3;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.core.util.AbstractC1614i;
import androidx.emoji2.text.EmojiCompat;

/* renamed from: j3.f */
/* loaded from: classes.dex */
public final class C17393f {

    /* renamed from: a */
    public final b f50369a;

    /* renamed from: j3.f$a */
    public static class a extends b {

        /* renamed from: a */
        public final TextView f50370a;

        /* renamed from: b */
        public final C17391d f50371b;

        /* renamed from: c */
        public boolean f50372c = true;

        public a(TextView textView) {
            this.f50370a = textView;
            this.f50371b = new C17391d(textView);
        }

        @Override // p320j3.C17393f.b
        /* renamed from: a */
        public InputFilter[] mo56607a(InputFilter[] inputFilterArr) {
            return !this.f50372c ? m56614h(inputFilterArr) : m56612f(inputFilterArr);
        }

        @Override // p320j3.C17393f.b
        /* renamed from: b */
        public boolean mo56608b() {
            return this.f50372c;
        }

        @Override // p320j3.C17393f.b
        /* renamed from: c */
        public void mo56609c(boolean z11) {
            if (z11) {
                m56618l();
            }
        }

        @Override // p320j3.C17393f.b
        /* renamed from: d */
        public void mo56610d(boolean z11) {
            this.f50372c = z11;
            m56618l();
            m56617k();
        }

        @Override // p320j3.C17393f.b
        /* renamed from: e */
        public TransformationMethod mo56611e(TransformationMethod transformationMethod) {
            return this.f50372c ? m56619m(transformationMethod) : m56616j(transformationMethod);
        }

        /* renamed from: f */
        public final InputFilter[] m56612f(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f50371b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f50371b;
            return inputFilterArr2;
        }

        /* renamed from: g */
        public final SparseArray m56613g(InputFilter[] inputFilterArr) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i11 = 0; i11 < inputFilterArr.length; i11++) {
                InputFilter inputFilter = inputFilterArr[i11];
                if (inputFilter instanceof C17391d) {
                    sparseArray.put(i11, inputFilter);
                }
            }
            return sparseArray;
        }

        /* renamed from: h */
        public final InputFilter[] m56614h(InputFilter[] inputFilterArr) {
            SparseArray sparseArrayM56613g = m56613g(inputFilterArr);
            if (sparseArrayM56613g.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayM56613g.size()];
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                if (sparseArrayM56613g.indexOfKey(i12) < 0) {
                    inputFilterArr2[i11] = inputFilterArr[i12];
                    i11++;
                }
            }
            return inputFilterArr2;
        }

        /* renamed from: i */
        public void m56615i(boolean z11) {
            this.f50372c = z11;
        }

        /* renamed from: j */
        public final TransformationMethod m56616j(TransformationMethod transformationMethod) {
            return transformationMethod instanceof C17395h ? ((C17395h) transformationMethod).m56625a() : transformationMethod;
        }

        /* renamed from: k */
        public final void m56617k() {
            this.f50370a.setFilters(mo56607a(this.f50370a.getFilters()));
        }

        /* renamed from: l */
        public void m56618l() {
            this.f50370a.setTransformationMethod(mo56611e(this.f50370a.getTransformationMethod()));
        }

        /* renamed from: m */
        public final TransformationMethod m56619m(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof C17395h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new C17395h(transformationMethod);
        }
    }

    /* renamed from: j3.f$b */
    public static class b {
        /* renamed from: a */
        public abstract InputFilter[] mo56607a(InputFilter[] inputFilterArr);

        /* renamed from: b */
        public abstract boolean mo56608b();

        /* renamed from: c */
        public abstract void mo56609c(boolean z11);

        /* renamed from: d */
        public abstract void mo56610d(boolean z11);

        /* renamed from: e */
        public abstract TransformationMethod mo56611e(TransformationMethod transformationMethod);
    }

    /* renamed from: j3.f$c */
    public static class c extends b {

        /* renamed from: a */
        public final a f50373a;

        public c(TextView textView) {
            this.f50373a = new a(textView);
        }

        @Override // p320j3.C17393f.b
        /* renamed from: a */
        public InputFilter[] mo56607a(InputFilter[] inputFilterArr) {
            return m56620f() ? inputFilterArr : this.f50373a.mo56607a(inputFilterArr);
        }

        @Override // p320j3.C17393f.b
        /* renamed from: b */
        public boolean mo56608b() {
            return this.f50373a.mo56608b();
        }

        @Override // p320j3.C17393f.b
        /* renamed from: c */
        public void mo56609c(boolean z11) {
            if (m56620f()) {
                return;
            }
            this.f50373a.mo56609c(z11);
        }

        @Override // p320j3.C17393f.b
        /* renamed from: d */
        public void mo56610d(boolean z11) {
            if (m56620f()) {
                this.f50373a.m56615i(z11);
            } else {
                this.f50373a.mo56610d(z11);
            }
        }

        @Override // p320j3.C17393f.b
        /* renamed from: e */
        public TransformationMethod mo56611e(TransformationMethod transformationMethod) {
            return m56620f() ? transformationMethod : this.f50373a.mo56611e(transformationMethod);
        }

        /* renamed from: f */
        public final boolean m56620f() {
            return !EmojiCompat.m9176i();
        }
    }

    public C17393f(TextView textView, boolean z11) {
        AbstractC1614i.m7169h(textView, "textView cannot be null");
        if (z11) {
            this.f50369a = new a(textView);
        } else {
            this.f50369a = new c(textView);
        }
    }

    /* renamed from: a */
    public InputFilter[] m56602a(InputFilter[] inputFilterArr) {
        return this.f50369a.mo56607a(inputFilterArr);
    }

    /* renamed from: b */
    public boolean m56603b() {
        return this.f50369a.mo56608b();
    }

    /* renamed from: c */
    public void m56604c(boolean z11) {
        this.f50369a.mo56609c(z11);
    }

    /* renamed from: d */
    public void m56605d(boolean z11) {
        this.f50369a.mo56610d(z11);
    }

    /* renamed from: e */
    public TransformationMethod m56606e(TransformationMethod transformationMethod) {
        return this.f50369a.mo56611e(transformationMethod);
    }
}
