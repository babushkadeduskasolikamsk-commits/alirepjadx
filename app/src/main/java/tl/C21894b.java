package tl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.paging.AbstractC2397p;
import androidx.paging.AbstractC2400q;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import nl.C19477b;
import tl.C21894b;

/* renamed from: tl.b */
/* loaded from: classes4.dex */
public final class C21894b extends AbstractC2400q {

    /* renamed from: e */
    public final Function0 f65207e;

    /* renamed from: tl.b$a */
    public static final class a extends RecyclerView.AbstractC2584z {

        /* renamed from: u */
        public final C19477b f65208u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C19477b binding, final Function0 retry) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(retry, "retry");
            this.f65208u = binding;
            binding.f57102c.setOnClickListener(new View.OnClickListener() { // from class: tl.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C21894b.a.m69931Q(retry, view);
                }
            });
        }

        /* renamed from: Q */
        public static final void m69931Q(Function0 function0, View view) {
            function0.invoke();
        }

        /* renamed from: R */
        public final void m69932R(AbstractC2397p loadState) {
            Intrinsics.checkNotNullParameter(loadState, "loadState");
            CircularProgressView progress = this.f65208u.f57101b;
            Intrinsics.checkNotNullExpressionValue(progress, "progress");
            progress.setVisibility(loadState instanceof AbstractC2397p.b ? 0 : 8);
            ImageView refreshButton = this.f65208u.f57102c;
            Intrinsics.checkNotNullExpressionValue(refreshButton, "refreshButton");
            refreshButton.setVisibility(loadState instanceof AbstractC2397p.a ? 0 : 8);
        }
    }

    public C21894b(Function0 retry) {
        Intrinsics.checkNotNullParameter(retry, "retry");
        this.f65207e = retry;
    }

    @Override // androidx.paging.AbstractC2400q
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public void mo11314L(a holder, AbstractC2397p loadState) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        holder.m69932R(loadState);
    }

    @Override // androidx.paging.AbstractC2400q
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public a mo11315M(ViewGroup parent, AbstractC2397p loadState) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        C19477b c19477bM62419c = C19477b.m62419c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(c19477bM62419c, "inflate(...)");
        return new a(c19477bM62419c, this.f65207e);
    }
}
