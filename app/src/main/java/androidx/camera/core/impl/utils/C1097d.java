package androidx.camera.core.impl.utils;

import android.util.Size;
import java.util.Comparator;

/* renamed from: androidx.camera.core.impl.utils.d */
/* loaded from: classes3.dex */
public final class C1097d implements Comparator {

    /* renamed from: a */
    public boolean f3866a;

    public C1097d() {
        this(false);
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Size size, Size size2) {
        int iSignum = Long.signum((size.getWidth() * size.getHeight()) - (size2.getWidth() * size2.getHeight()));
        return this.f3866a ? iSignum * (-1) : iSignum;
    }

    public C1097d(boolean z11) {
        this.f3866a = z11;
    }
}
