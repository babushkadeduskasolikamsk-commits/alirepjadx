package androidx.camera.core.impl;

import java.util.Iterator;

/* renamed from: androidx.camera.core.impl.f2 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1030f2 {
    /* renamed from: a */
    public static /* synthetic */ String m4094a(CharSequence charSequence, Iterable iterable) {
        if (charSequence == null) {
            throw new NullPointerException("delimiter");
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            while (true) {
                sb2.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb2.append(charSequence);
            }
        }
        return sb2.toString();
    }
}
