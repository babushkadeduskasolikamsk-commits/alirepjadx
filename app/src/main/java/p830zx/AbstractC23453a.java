package p830zx;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: zx.a */
/* loaded from: classes.dex */
public abstract class AbstractC23453a {

    /* renamed from: a */
    public final List f69873a;

    /* renamed from: b */
    public final int f69874b;

    /* renamed from: c */
    public final int f69875c;

    /* renamed from: d */
    public final int f69876d;

    public AbstractC23453a(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        List listM74210b = m74210b(string);
        this.f69873a = listM74210b;
        this.f69874b = ((Number) listM74210b.get(0)).intValue();
        this.f69875c = ((Number) listM74210b.get(1)).intValue();
        this.f69876d = ((Number) listM74210b.get(2)).intValue();
    }

    /* renamed from: a */
    public int m74209a(AbstractC23453a other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int size = this.f69873a.size();
        int size2 = other.f69873a.size();
        int iMax = Math.max(size, size2);
        for (int i11 = 0; i11 < iMax; i11++) {
            if (i11 >= size) {
                return -1;
            }
            if (i11 >= size2) {
                return 1;
            }
            int iIntValue = ((Number) this.f69873a.get(i11)).intValue();
            int iIntValue2 = ((Number) other.f69873a.get(i11)).intValue();
            if (iIntValue != iIntValue2) {
                return Intrinsics.compare(iIntValue, iIntValue2);
            }
        }
        return 0;
    }

    /* renamed from: b */
    public final List m74210b(String str) {
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
            if (intOrNull == null) {
                throw new IllegalArgumentException((str + " is invalid. App version must contain only digits and '.'").toString());
            }
            arrayList.add(Integer.valueOf(intOrNull.intValue()));
        }
        int size = arrayList.size();
        if (size == 2) {
            return CollectionsKt.plus((Collection) arrayList, (Iterable) CollectionsKt.listOf(0));
        }
        if (size == 3) {
            return arrayList;
        }
        throw new IllegalArgumentException("Only [MAJOR.MINOR] or [MAJOR.MINOR.PATCH] versions are supported, but provided: " + CollectionsKt.joinToString$default(arrayList, ".", null, null, 0, null, null, 62, null));
    }

    public boolean equals(Object obj) {
        return (obj instanceof AbstractC23453a) && Intrinsics.areEqual(this.f69873a, ((AbstractC23453a) obj).f69873a);
    }

    public int hashCode() {
        return this.f69873a.hashCode();
    }

    public String toString() {
        return CollectionsKt.joinToString$default(this.f69873a, ".", null, null, 0, null, null, 62, null);
    }
}
