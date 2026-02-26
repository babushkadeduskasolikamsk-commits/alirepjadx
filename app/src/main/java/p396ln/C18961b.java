package p396ln;

import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.AbstractC2602i;
import androidx.recyclerview.widget.AbstractC2608o;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.aer.search.image.AbstractC7412e0;
import com.aliexpress.aer.search.image.AbstractC7414f0;
import com.bumptech.glide.C8307i;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.ComponentCallbacks2C8308j;
import com.bumptech.glide.load.resource.bitmap.C8408k;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p396ln.C18961b;

/* renamed from: ln.b */
/* loaded from: classes4.dex */
public final class C18961b extends AbstractC2608o {

    /* renamed from: h */
    public static final b f55297h = new b(null);

    /* renamed from: i */
    public static final AbstractC2602i.f f55298i = new a();

    /* renamed from: f */
    public List f55299f;

    /* renamed from: g */
    public Function1 f55300g;

    /* renamed from: ln.b$a */
    public static final class a extends AbstractC2602i.f {
        @Override // androidx.recyclerview.widget.AbstractC2602i.f
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo12371a(String oldItem, String newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.AbstractC2602i.f
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean mo12372b(String oldItem, String newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

    /* renamed from: ln.b$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* renamed from: ln.b$c */
    public final class c extends RecyclerView.AbstractC2584z {

        /* renamed from: u */
        public final /* synthetic */ C18961b f55301u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C18961b c18961b, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.f55301u = c18961b;
        }

        /* renamed from: R */
        public static final void m60869R(C18961b c18961b, String str, View view) {
            Function1 function1M60861P = c18961b.m60861P();
            if (function1M60861P != null) {
                function1M60861P.invoke(str);
            }
        }

        /* renamed from: Q */
        public final void m60870Q(final String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            ImageView imageView = (ImageView) this.f9228a.findViewById(AbstractC7412e0.f23119p);
            if (imageView == null) {
                return;
            }
            View view = this.f9228a;
            final C18961b c18961b = this.f55301u;
            view.setOnClickListener(new View.OnClickListener() { // from class: ln.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C18961b.c.m60869R(c18961b, data, view2);
                }
            });
            ComponentCallbacks2C8308j componentCallbacks2C8308jM31211w = ComponentCallbacks2C8299c.m31211w(imageView.getContext());
            String path = Uri.parse(data).getPath();
            ((C8307i) componentCallbacks2C8308jM31211w.mo31326u(path != null ? new File(path) : null).mo31895u0(new C8408k())).m31290N0(imageView);
        }
    }

    public C18961b() {
        super(f55298i);
        this.f55299f = CollectionsKt.emptyList();
    }

    /* renamed from: O */
    public final List m60860O() {
        return this.f55299f;
    }

    /* renamed from: P */
    public final Function1 m60861P() {
        return this.f55300g;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void mo11318x(c holder, int i11) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.m60870Q((String) this.f55299f.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public c mo11319z(ViewGroup parent, int i11) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), AbstractC7414f0.f23133c, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new c(this, viewInflate);
    }

    /* renamed from: S */
    public final void m60864S(List value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f55299f = value;
        m12438M(value);
    }

    /* renamed from: T */
    public final void m60865T(Function1 function1) {
        this.f55300g = function1;
    }

    @Override // androidx.recyclerview.widget.AbstractC2608o, androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: g */
    public int mo11122g() {
        return this.f55299f.size();
    }
}
