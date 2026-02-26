package p315j$.util;

import java.io.Serializable;
import java.util.Comparator;
import java.util.function.Function;

/* renamed from: j$.util.d */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17077d implements Comparator, Serializable {

    /* renamed from: a */
    public final /* synthetic */ int f49850a;

    /* renamed from: b */
    public final /* synthetic */ Comparator f49851b;

    /* renamed from: c */
    public final /* synthetic */ Object f49852c;

    public /* synthetic */ C17077d(Comparator comparator, Object obj, int i11) {
        this.f49850a = i11;
        this.f49851b = comparator;
        this.f49852c = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f49850a) {
            case 0:
                Comparator comparator = this.f49851b;
                Comparator comparator2 = (Comparator) this.f49852c;
                int iCompare = comparator.compare(obj, obj2);
                return iCompare != 0 ? iCompare : comparator2.compare(obj, obj2);
            default:
                Comparator comparator3 = this.f49851b;
                Function function = (Function) this.f49852c;
                return comparator3.compare(function.apply(obj), function.apply(obj2));
        }
    }
}
