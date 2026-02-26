package com.aliexpress.aer.login.p077ui.snsList;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.aer.login.tools.LoginMethod;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p364kf.C17759a;
import p777yc.AbstractC23179a;
import p777yc.AbstractC23180b;
import p777yc.AbstractC23181c;

/* renamed from: com.aliexpress.aer.login.ui.snsList.b */
/* loaded from: classes4.dex */
public final class C6677b extends RecyclerView.Adapter {

    /* renamed from: d */
    public final List f21432d;

    /* renamed from: e */
    public final Function1 f21433e;

    /* renamed from: com.aliexpress.aer.login.ui.snsList.b$a */
    public static final class a extends RecyclerView.AbstractC2584z {

        /* renamed from: u */
        public final ImageView f21434u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = view.findViewById(AbstractC23180b.f68891R);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.f21434u = (ImageView) viewFindViewById;
        }

        /* renamed from: P */
        public final ImageView m25779P() {
            return this.f21434u;
        }
    }

    public C6677b(List snsList, Function1 onItemClickListener) {
        Intrinsics.checkNotNullParameter(snsList, "snsList");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.f21432d = snsList;
        this.f21433e = onItemClickListener;
    }

    /* renamed from: L */
    public static final void m25776L(C6677b c6677b, LoginMethod.Social social, View view) {
        c6677b.f21433e.invoke(social);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public void mo11318x(a holder, int i11) {
        int i12;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final LoginMethod.Social social = (LoginMethod.Social) this.f21432d.get(i11);
        if (Intrinsics.areEqual(social, LoginMethod.Social.Facebook.f19756a)) {
            i12 = AbstractC23179a.f68845h;
        } else if (Intrinsics.areEqual(social, LoginMethod.Social.Google.f19757a)) {
            i12 = AbstractC23179a.f68842e;
        } else if (Intrinsics.areEqual(social, LoginMethod.Social.MailRu.f19758a)) {
            i12 = AbstractC23179a.f68843f;
        } else if (Intrinsics.areEqual(social, LoginMethod.Social.C5746Ok.f19759a)) {
            i12 = AbstractC23179a.f68844g;
        } else if (Intrinsics.areEqual(social, LoginMethod.Social.TikTok.f19760a)) {
            i12 = AbstractC23179a.f68845h;
        } else if (Intrinsics.areEqual(social, LoginMethod.Social.C5748Vk.f19761a)) {
            i12 = AbstractC23179a.f68846i;
        } else {
            if (!Intrinsics.areEqual(social, LoginMethod.Social.Yandex.f19762a)) {
                throw new NoWhenBranchMatchedException();
            }
            i12 = AbstractC23179a.f68847j;
        }
        holder.m25779P().setImageResource(i12);
        holder.f9228a.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.snsList.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6677b.m25776L(this.f21430a, social, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public a mo11319z(ViewGroup parent, int i11) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C17759a.m57807F() ? AbstractC23181c.f68999M : AbstractC23181c.f68998L, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new a(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: g */
    public int mo11122g() {
        return this.f21432d.size();
    }
}
