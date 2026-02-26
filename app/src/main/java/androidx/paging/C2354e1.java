package androidx.paging;

import androidx.paging.AbstractC2345b1;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.paging.e1 */
/* loaded from: classes3.dex */
public final class C2354e1 {

    /* renamed from: a */
    public final List f8499a;

    /* renamed from: b */
    public final Integer f8500b;

    /* renamed from: c */
    public final C2356f0 f8501c;

    /* renamed from: d */
    public final int f8502d;

    public C2354e1(List pages, Integer num, C2356f0 config, int i11) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f8499a = pages;
        this.f8500b = num;
        this.f8501c = config;
        this.f8502d = i11;
    }

    /* renamed from: b */
    public final AbstractC2345b1.b.C23503b m11193b(int i11) {
        List list = this.f8499a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!((AbstractC2345b1.b.C23503b) it.next()).m11174a().isEmpty()) {
                int size = i11 - this.f8502d;
                int i12 = 0;
                while (i12 < CollectionsKt.getLastIndex(m11195d()) && size > CollectionsKt.getLastIndex(((AbstractC2345b1.b.C23503b) m11195d().get(i12)).m11174a())) {
                    size -= ((AbstractC2345b1.b.C23503b) m11195d().get(i12)).m11174a().size();
                    i12++;
                }
                return size < 0 ? (AbstractC2345b1.b.C23503b) CollectionsKt.first(this.f8499a) : (AbstractC2345b1.b.C23503b) this.f8499a.get(i12);
            }
        }
        return null;
    }

    /* renamed from: c */
    public final Integer m11194c() {
        return this.f8500b;
    }

    /* renamed from: d */
    public final List m11195d() {
        return this.f8499a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2354e1)) {
            return false;
        }
        C2354e1 c2354e1 = (C2354e1) obj;
        return Intrinsics.areEqual(this.f8499a, c2354e1.f8499a) && Intrinsics.areEqual(this.f8500b, c2354e1.f8500b) && Intrinsics.areEqual(this.f8501c, c2354e1.f8501c) && this.f8502d == c2354e1.f8502d;
    }

    public int hashCode() {
        int iHashCode = this.f8499a.hashCode();
        Integer num = this.f8500b;
        return iHashCode + (num != null ? num.hashCode() : 0) + this.f8501c.hashCode() + this.f8502d;
    }

    public String toString() {
        return "PagingState(pages=" + this.f8499a + ", anchorPosition=" + this.f8500b + ", config=" + this.f8501c + AVFSCacheConstants.COMMA_SEP + "leadingPlaceholderCount=" + this.f8502d + ')';
    }
}
