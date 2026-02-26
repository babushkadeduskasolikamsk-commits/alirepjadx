package com.google.common.base;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import p315j$.util.Objects;

/* renamed from: com.google.common.base.i */
/* loaded from: classes5.dex */
public class C11261i {

    /* renamed from: a */
    public final String f34944a;

    /* renamed from: com.google.common.base.i$a */
    public class a extends C11261i {

        /* renamed from: b */
        public final /* synthetic */ String f34945b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C11261i c11261i, String str) {
            super(c11261i, null);
            this.f34945b = str;
        }

        @Override // com.google.common.base.C11261i
        /* renamed from: h */
        public CharSequence mo40573h(Object obj) {
            return obj == null ? this.f34945b : C11261i.this.mo40573h(obj);
        }

        @Override // com.google.common.base.C11261i
        /* renamed from: i */
        public C11261i mo40574i(String str) {
            throw new UnsupportedOperationException("already specified useForNull");
        }
    }

    public /* synthetic */ C11261i(C11261i c11261i, a aVar) {
        this(c11261i);
    }

    /* renamed from: f */
    public static C11261i m40566f(char c11) {
        return new C11261i(String.valueOf(c11));
    }

    /* renamed from: g */
    public static C11261i m40567g(String str) {
        return new C11261i(str);
    }

    /* renamed from: a */
    public Appendable m40568a(Appendable appendable, Iterator it) throws IOException {
        AbstractC11267o.m40615p(appendable);
        if (it.hasNext()) {
            appendable.append(mo40573h(it.next()));
            while (it.hasNext()) {
                appendable.append(this.f34944a);
                appendable.append(mo40573h(it.next()));
            }
        }
        return appendable;
    }

    /* renamed from: b */
    public final StringBuilder m40569b(StringBuilder sb2, Iterator it) {
        try {
            m40568a(sb2, it);
            return sb2;
        } catch (IOException e11) {
            throw new AssertionError(e11);
        }
    }

    /* renamed from: c */
    public final String m40570c(Iterable iterable) {
        return m40571d(iterable.iterator());
    }

    /* renamed from: d */
    public final String m40571d(Iterator it) {
        return m40569b(new StringBuilder(), it).toString();
    }

    /* renamed from: e */
    public final String m40572e(Object[] objArr) {
        return m40570c(Arrays.asList(objArr));
    }

    /* renamed from: h */
    public CharSequence mo40573h(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    /* renamed from: i */
    public C11261i mo40574i(String str) {
        AbstractC11267o.m40615p(str);
        return new a(this, str);
    }

    public C11261i(String str) {
        this.f34944a = (String) AbstractC11267o.m40615p(str);
    }

    public C11261i(C11261i c11261i) {
        this.f34944a = c11261i.f34944a;
    }
}
