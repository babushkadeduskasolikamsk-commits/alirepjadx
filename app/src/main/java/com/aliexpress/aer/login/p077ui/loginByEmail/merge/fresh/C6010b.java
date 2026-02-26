package com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.AccountUiModel;
import com.bumptech.glide.C8307i;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.load.resource.bitmap.C8396b0;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import p394ll.C18944b;
import p649uj.AbstractC22255g;
import p777yc.AbstractC23180b;
import p777yc.AbstractC23181c;
import p777yc.AbstractC23182d;

/* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.b */
/* loaded from: classes4.dex */
public final class C6010b extends RecyclerView.Adapter {

    /* renamed from: d */
    public final AccountUiModel[] f20347d;

    /* renamed from: e */
    public final Function3 f20348e;

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.b$a */
    public static final class a extends RecyclerView.AbstractC2584z {

        /* renamed from: A */
        public final TextView f20349A;

        /* renamed from: u */
        public final TextView f20350u;

        /* renamed from: v */
        public final TextView f20351v;

        /* renamed from: w */
        public final TextView f20352w;

        /* renamed from: x */
        public final ImageView f20353x;

        /* renamed from: y */
        public final AerButton f20354y;

        /* renamed from: z */
        public final ImageView f20355z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View v11) {
            super(v11);
            Intrinsics.checkNotNullParameter(v11, "v");
            View viewFindViewById = this.f9228a.findViewById(AbstractC23180b.f68865E0);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.f20350u = (TextView) viewFindViewById;
            View viewFindViewById2 = this.f9228a.findViewById(AbstractC23180b.f68948n);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.f20351v = (TextView) viewFindViewById2;
            View viewFindViewById3 = this.f9228a.findViewById(AbstractC23180b.f68893S);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.f20352w = (TextView) viewFindViewById3;
            View viewFindViewById4 = this.f9228a.findViewById(AbstractC23180b.f68921e);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.f20353x = (ImageView) viewFindViewById4;
            View viewFindViewById5 = this.f9228a.findViewById(AbstractC23180b.f68963s);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.f20354y = (AerButton) viewFindViewById5;
            View viewFindViewById6 = this.f9228a.findViewById(AbstractC23180b.f68878K0);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.f20355z = (ImageView) viewFindViewById6;
            View viewFindViewById7 = this.f9228a.findViewById(AbstractC23180b.f68876J0);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.f20349A = (TextView) viewFindViewById7;
        }

        /* renamed from: P */
        public final ImageView m24158P() {
            return this.f20353x;
        }

        /* renamed from: Q */
        public final TextView m24159Q() {
            return this.f20351v;
        }

        /* renamed from: R */
        public final AerButton m24160R() {
            return this.f20354y;
        }

        /* renamed from: S */
        public final TextView m24161S() {
            return this.f20352w;
        }

        /* renamed from: T */
        public final TextView m24162T() {
            return this.f20350u;
        }

        /* renamed from: U */
        public final TextView m24163U() {
            return this.f20349A;
        }

        /* renamed from: V */
        public final ImageView m24164V() {
            return this.f20355z;
        }
    }

    public C6010b(AccountUiModel[] accounts, Function3 onItemClick) {
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        this.f20347d = accounts;
        this.f20348e = onItemClick;
    }

    /* renamed from: L */
    public static final void m24155L(C6010b c6010b, AccountUiModel accountUiModel, View view) {
        c6010b.f20348e.invoke(accountUiModel.getAccountId(), accountUiModel.getEmail(), accountUiModel.getPhone());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public void mo11318x(a holder, int i11) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final AccountUiModel accountUiModel = this.f20347d[i11];
        holder.m24162T().setText(accountUiModel.getFirstName() + " " + accountUiModel.getLastName());
        TextView textViewM24159Q = holder.m24159Q();
        String email = accountUiModel.getEmail();
        if (email == null) {
            AccountUiModel.Phone phone = accountUiModel.getPhone();
            email = phone != null ? phone.getFormattedPhone() : null;
        }
        textViewM24159Q.setText(email);
        C18944b.f55278a.m60848e(holder.m24158P(), accountUiModel.getAvatarUrl(), accountUiModel.getFirstName());
        if (accountUiModel.getLastOrder().getImageUrls().isEmpty()) {
            AbstractC22255g.m70901a(holder.m24164V());
            AbstractC22255g.m70901a(holder.m24163U());
            AbstractC22255g.m70901a(holder.m24161S());
        } else {
            if (accountUiModel.getLastOrder().getImageUrls().size() == 1) {
                AbstractC22255g.m70901a(holder.m24163U());
            }
            if (accountUiModel.getLastOrder().getCreatedAt().length() == 0) {
                AbstractC22255g.m70901a(holder.m24161S());
            } else {
                holder.m24161S().setText(holder.f9228a.getContext().getString(AbstractC23182d.f69037F0, accountUiModel.getLastOrder().getCreatedAt()));
            }
            holder.m24163U().setText("+" + (accountUiModel.getLastOrder().getImageUrls().size() - 1));
            Intrinsics.checkNotNull(((C8307i) ComponentCallbacks2C8299c.m31211w(holder.m24164V().getContext()).mo31328w((String) CollectionsKt.first(accountUiModel.getLastOrder().getImageUrls())).mo31895u0(new C8396b0(8))).m31290N0(holder.m24164V()));
        }
        holder.m24160R().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6010b.m24155L(this.f20345a, accountUiModel, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public a mo11319z(ViewGroup parent, int i11) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(AbstractC23181c.f69001b, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: g */
    public int mo11122g() {
        return this.f20347d.length;
    }
}
