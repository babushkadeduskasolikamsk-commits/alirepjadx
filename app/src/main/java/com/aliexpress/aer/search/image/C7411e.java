package com.aliexpress.aer.search.image;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.search.image.e */
/* loaded from: classes4.dex */
public final class C7411e {

    /* renamed from: a */
    public static final C7411e f23098a = new C7411e();

    /* renamed from: b */
    public static final List f23099b = new ArrayList();

    /* renamed from: com.aliexpress.aer.search.image.e$a */
    public interface a {
        /* renamed from: A0 */
        void mo28217A0();

        /* renamed from: v0 */
        void mo28218v0();
    }

    /* renamed from: a */
    public final void m28213a(a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        f23099b.add(listener);
    }

    /* renamed from: b */
    public final void m28214b(a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        f23099b.remove(listener);
    }

    /* renamed from: c */
    public final void m28215c() {
        Iterator it = f23099b.iterator();
        while (it.hasNext()) {
            ((a) it.next()).mo28217A0();
        }
    }

    /* renamed from: d */
    public final void m28216d() {
        Iterator it = f23099b.iterator();
        while (it.hasNext()) {
            ((a) it.next()).mo28218v0();
        }
    }
}
