package com.aliexpress.aer.login.p077ui.loginByEmail.merge;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.C8307i;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.load.resource.bitmap.C8396b0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p777yc.AbstractC23180b;
import p777yc.AbstractC23181c;

/* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.c */
/* loaded from: classes4.dex */
public final class C5995c extends RecyclerView.Adapter {

    /* renamed from: d */
    public final List f20298d;

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.c$a */
    public static final class a extends RecyclerView.AbstractC2584z {

        /* renamed from: u */
        public final ImageView f20299u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View v11) {
            super(v11);
            Intrinsics.checkNotNullParameter(v11, "v");
            View viewFindViewById = this.f9228a.findViewById(AbstractC23180b.f68878K0);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.f20299u = (ImageView) viewFindViewById;
        }

        /* renamed from: P */
        public final ImageView m24076P() {
            return this.f20299u;
        }
    }

    public C5995c(List urls) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        this.f20298d = urls;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public void mo11318x(a holder, int i11) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((C8307i) ComponentCallbacks2C8299c.m31211w(holder.m24076P().getContext()).mo31328w((String) this.f20298d.get(i11)).mo31895u0(new C8396b0(8))).m31290N0(holder.m24076P());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public a mo11319z(ViewGroup parent, int i11) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(AbstractC23181c.f69021v, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: g */
    public int mo11122g() {
        return this.f20298d.size();
    }
}
