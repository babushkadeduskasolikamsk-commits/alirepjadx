package androidx.emoji2.text;

import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import androidx.core.util.AbstractC1614i;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: androidx.emoji2.text.m */
/* loaded from: classes.dex */
public final class C1979m extends SpannableStringBuilder {

    /* renamed from: a */
    public final Class f7068a;

    /* renamed from: b */
    public final List f7069b;

    /* renamed from: androidx.emoji2.text.m$a */
    /* loaded from: classes3.dex */
    public static class a implements TextWatcher, SpanWatcher {

        /* renamed from: a */
        public final Object f7070a;

        /* renamed from: b */
        public final AtomicInteger f7071b = new AtomicInteger(0);

        public a(Object obj) {
            this.f7070a = obj;
        }

        /* renamed from: a */
        public final void m9327a() {
            this.f7071b.incrementAndGet();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ((TextWatcher) this.f7070a).afterTextChanged(editable);
        }

        /* renamed from: b */
        public final boolean m9328b(Object obj) {
            return obj instanceof AbstractC1974h;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            ((TextWatcher) this.f7070a).beforeTextChanged(charSequence, i11, i12, i13);
        }

        /* renamed from: c */
        public final void m9329c() {
            this.f7071b.decrementAndGet();
        }

        @Override // android.text.SpanWatcher
        public void onSpanAdded(Spannable spannable, Object obj, int i11, int i12) {
            if (this.f7071b.get() <= 0 || !m9328b(obj)) {
                ((SpanWatcher) this.f7070a).onSpanAdded(spannable, obj, i11, i12);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001e A[PHI: r11
  0x001e: PHI (r11v1 int) = (r11v0 int), (r11v3 int) binds: [B:8:0x0013, B:12:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // android.text.SpanWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onSpanChanged(android.text.Spannable r9, java.lang.Object r10, int r11, int r12, int r13, int r14) {
            /*
                r8 = this;
                java.util.concurrent.atomic.AtomicInteger r0 = r8.f7071b
                int r0 = r0.get()
                if (r0 <= 0) goto Lf
                boolean r0 = r8.m9328b(r10)
                if (r0 == 0) goto Lf
                return
            Lf:
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 28
                if (r0 >= r1) goto L1e
                r0 = 0
                if (r11 <= r12) goto L19
                r11 = 0
            L19:
                if (r13 <= r14) goto L1e
                r4 = r11
                r6 = 0
                goto L20
            L1e:
                r4 = r11
                r6 = r13
            L20:
                java.lang.Object r11 = r8.f7070a
                r1 = r11
                android.text.SpanWatcher r1 = (android.text.SpanWatcher) r1
                r2 = r9
                r3 = r10
                r5 = r12
                r7 = r14
                r1.onSpanChanged(r2, r3, r4, r5, r6, r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.C1979m.a.onSpanChanged(android.text.Spannable, java.lang.Object, int, int, int, int):void");
        }

        @Override // android.text.SpanWatcher
        public void onSpanRemoved(Spannable spannable, Object obj, int i11, int i12) {
            if (this.f7071b.get() <= 0 || !m9328b(obj)) {
                ((SpanWatcher) this.f7070a).onSpanRemoved(spannable, obj, i11, i12);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            ((TextWatcher) this.f7070a).onTextChanged(charSequence, i11, i12, i13);
        }
    }

    public C1979m(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.f7069b = new ArrayList();
        AbstractC1614i.m7169h(cls, "watcherClass cannot be null");
        this.f7068a = cls;
    }

    /* renamed from: c */
    public static C1979m m9318c(Class cls, CharSequence charSequence) {
        return new C1979m(cls, charSequence);
    }

    /* renamed from: a */
    public void m9319a() {
        m9320b();
    }

    /* renamed from: b */
    public final void m9320b() {
        for (int i11 = 0; i11 < this.f7069b.size(); i11++) {
            ((a) this.f7069b.get(i11)).m9327a();
        }
    }

    /* renamed from: d */
    public void m9321d() {
        m9326i();
        m9322e();
    }

    /* renamed from: e */
    public final void m9322e() {
        for (int i11 = 0; i11 < this.f7069b.size(); i11++) {
            ((a) this.f7069b.get(i11)).onTextChanged(this, 0, length(), length());
        }
    }

    /* renamed from: f */
    public final a m9323f(Object obj) {
        for (int i11 = 0; i11 < this.f7069b.size(); i11++) {
            a aVar = (a) this.f7069b.get(i11);
            if (aVar.f7070a == obj) {
                return aVar;
            }
        }
        return null;
    }

    /* renamed from: g */
    public final boolean m9324g(Class cls) {
        return this.f7068a == cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanEnd(Object obj) {
        a aVarM9323f;
        if (m9325h(obj) && (aVarM9323f = m9323f(obj)) != null) {
            obj = aVarM9323f;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanFlags(Object obj) {
        a aVarM9323f;
        if (m9325h(obj) && (aVarM9323f = m9323f(obj)) != null) {
            obj = aVarM9323f;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanStart(Object obj) {
        a aVarM9323f;
        if (m9325h(obj) && (aVarM9323f = m9323f(obj)) != null) {
            obj = aVarM9323f;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public Object[] getSpans(int i11, int i12, Class cls) {
        if (!m9324g(cls)) {
            return super.getSpans(i11, i12, cls);
        }
        a[] aVarArr = (a[]) super.getSpans(i11, i12, a.class);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, aVarArr.length);
        for (int i13 = 0; i13 < aVarArr.length; i13++) {
            objArr[i13] = aVarArr[i13].f7070a;
        }
        return objArr;
    }

    /* renamed from: h */
    public final boolean m9325h(Object obj) {
        return obj != null && m9324g(obj.getClass());
    }

    /* renamed from: i */
    public final void m9326i() {
        for (int i11 = 0; i11 < this.f7069b.size(); i11++) {
            ((a) this.f7069b.get(i11)).m9329c();
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int nextSpanTransition(int i11, int i12, Class cls) {
        if (cls == null || m9324g(cls)) {
            cls = a.class;
        }
        return super.nextSpanTransition(i11, i12, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void removeSpan(Object obj) {
        a aVarM9323f;
        if (m9325h(obj)) {
            aVarM9323f = m9323f(obj);
            if (aVarM9323f != null) {
                obj = aVarM9323f;
            }
        } else {
            aVarM9323f = null;
        }
        super.removeSpan(obj);
        if (aVarM9323f != null) {
            this.f7069b.remove(aVarM9323f);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void setSpan(Object obj, int i11, int i12, int i13) {
        if (m9325h(obj)) {
            a aVar = new a(obj);
            this.f7069b.add(aVar);
            obj = aVar;
        }
        super.setSpan(obj, i11, i12, i13);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public CharSequence subSequence(int i11, int i12) {
        return new C1979m(this.f7068a, this, i11, i12);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder delete(int i11, int i12) {
        super.delete(i11, i12);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder insert(int i11, CharSequence charSequence) {
        super.insert(i11, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder replace(int i11, int i12, CharSequence charSequence) {
        m9320b();
        super.replace(i11, i12, charSequence);
        m9326i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder insert(int i11, CharSequence charSequence, int i12, int i13) {
        super.insert(i11, charSequence, i12, i13);
        return this;
    }

    public C1979m(Class cls, CharSequence charSequence, int i11, int i12) {
        super(charSequence, i11, i12);
        this.f7069b = new ArrayList();
        AbstractC1614i.m7169h(cls, "watcherClass cannot be null");
        this.f7068a = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder replace(int i11, int i12, CharSequence charSequence, int i13, int i14) {
        m9320b();
        super.replace(i11, i12, charSequence, i13, i14);
        m9326i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(char c11) {
        super.append(c11);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(CharSequence charSequence, int i11, int i12) {
        super.append(charSequence, i11, i12);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public SpannableStringBuilder append(CharSequence charSequence, Object obj, int i11) {
        super.append(charSequence, obj, i11);
        return this;
    }
}
