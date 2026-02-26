package gl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC2608o;
import androidx.recyclerview.widget.RecyclerView;
import gl.C14921d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p678vk.C22524f;

/* renamed from: gl.d */
/* loaded from: classes4.dex */
public final class C14921d extends AbstractC2608o {

    /* renamed from: f */
    public final Function1 f44086f;

    /* renamed from: gl.d$a */
    public static final class a extends RecyclerView.AbstractC2584z {

        /* renamed from: u */
        public final C22524f f44087u;

        /* renamed from: v */
        public final Function1 f44088v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C22524f binding, Function1 onClickListener) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
            this.f44087u = binding;
            this.f44088v = onClickListener;
        }

        /* renamed from: R */
        public static final void m52286R(a aVar, String str, View view) {
            aVar.f44088v.invoke(str);
        }

        /* renamed from: Q */
        public final void m52287Q(final String emailDomain) {
            Intrinsics.checkNotNullParameter(emailDomain, "emailDomain");
            m52288S().requestLayout();
            this.f44087u.f66943b.setText(emailDomain);
            m52288S().setOnClickListener(new View.OnClickListener() { // from class: gl.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C14921d.a.m52286R(this.f44084a, emailDomain, view);
                }
            });
        }

        /* renamed from: S */
        public View m52288S() {
            TextView root = this.f44087u.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            return root;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14921d(Function1 onClickListener) {
        super(new C14922e(new Function2() { // from class: gl.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(C14921d.m52282P((String) obj, (String) obj2));
            }
        }));
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.f44086f = onClickListener;
    }

    /* renamed from: P */
    public static final boolean m52282P(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void mo11318x(a holder, int i11) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        String str = (String) m12436K(i11);
        Intrinsics.checkNotNull(str);
        holder.m52287Q(str);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public a mo11319z(ViewGroup parent, int i11) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C22524f c22524fM71848c = C22524f.m71848c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(c22524fM71848c, "inflate(...)");
        return new a(c22524fM71848c, this.f44086f);
    }
}
