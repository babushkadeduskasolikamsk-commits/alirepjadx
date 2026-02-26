package m60;

import android.view.ViewGroup;
import androidx.collection.C1392h0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: m60.d */
/* loaded from: classes4.dex */
public final class C19046d {

    /* renamed from: c */
    public static final a f55494c = new a(null);

    /* renamed from: d */
    public static final List f55495d = new ArrayList();

    /* renamed from: a */
    public final C1392h0 f55496a;

    /* renamed from: b */
    public AbstractC19044b f55497b;

    /* renamed from: m60.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C19046d() {
        this.f55496a = new C1392h0();
    }

    /* renamed from: a */
    public final C19046d m61062a(int i11, boolean z11, AbstractC19044b delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        if (i11 == 2147483646) {
            throw new IllegalArgumentException("The view type = 2147483646 is reserved for fallback adapter delegate (see setFallbackDelegate() ). Please use another view type.");
        }
        if (z11 || this.f55496a.m5530e(i11) == null) {
            this.f55496a.m5535m(i11, delegate);
            return this;
        }
        throw new IllegalArgumentException("An AdapterDelegate is already registered for the viewType = " + i11 + ". Already registered AdapterDelegate is " + this.f55496a.m5530e(i11));
    }

    /* renamed from: b */
    public final C19046d m61063b(AbstractC19044b delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        int iM5538p = this.f55496a.m5538p();
        while (this.f55496a.m5530e(iM5538p) != null) {
            iM5538p++;
            if (iM5538p >= 2147483646) {
                throw new IllegalArgumentException("Oops, we are very close to Integer.MAX_VALUE.");
            }
        }
        return m61062a(iM5538p, false, delegate);
    }

    /* renamed from: c */
    public final AbstractC19044b m61064c(int i11) {
        Object objM5531f = this.f55496a.m5531f(i11, this.f55497b);
        Intrinsics.checkNotNullExpressionValue(objM5531f, "get(...)");
        return (AbstractC19044b) objM5531f;
    }

    /* renamed from: d */
    public final int m61065d(Object obj, int i11) {
        int iM5538p = this.f55496a.m5538p();
        for (int i12 = 0; i12 < iM5538p; i12++) {
            if (((AbstractC19044b) this.f55496a.m5539q(i12)).mo61049a(obj, i11)) {
                return this.f55496a.m5534l(i12);
            }
        }
        if (this.f55497b != null) {
            return 2147483646;
        }
        throw new NullPointerException(obj instanceof List ? "No AdapterDelegate added that matches item=" + String.valueOf(((List) obj).get(i11)) + " at position=" + i11 + " in data source" : "No AdapterDelegate added for item at position=" + i11 + ". items=" + obj);
    }

    /* renamed from: e */
    public final void m61066e(Object obj, int i11, RecyclerView.AbstractC2584z holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        m61067f(obj, i11, holder, f55495d);
    }

    /* renamed from: f */
    public final void m61067f(Object obj, int i11, RecyclerView.AbstractC2584z holder, List list) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AbstractC19044b abstractC19044bM61064c = m61064c(holder.m12113m());
        if (list == null) {
            list = f55495d;
        }
        abstractC19044bM61064c.mo61050b(obj, i11, holder, list);
    }

    /* renamed from: g */
    public final RecyclerView.AbstractC2584z m61068g(ViewGroup parent, int i11) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return m61064c(i11).mo61055c(parent);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C19046d(AbstractC19044b... delegates) {
        this();
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        for (AbstractC19044b abstractC19044b : delegates) {
            m61063b(abstractC19044b);
        }
    }
}
