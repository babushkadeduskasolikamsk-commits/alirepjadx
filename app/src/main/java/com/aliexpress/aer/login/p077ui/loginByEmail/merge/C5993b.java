package com.aliexpress.aer.login.p077ui.loginByEmail.merge;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.AccountUiModel;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import p394ll.C18944b;
import p649uj.AbstractC22255g;
import p777yc.AbstractC23180b;
import p777yc.AbstractC23181c;
import p777yc.AbstractC23182d;

/* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.b */
/* loaded from: classes4.dex */
public final class C5993b extends RecyclerView.Adapter {

    /* renamed from: d */
    public final AccountUiModel[] f20289d;

    /* renamed from: e */
    public final Function3 f20290e;

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.b$a */
    public static final class a extends RecyclerView.AbstractC2584z {

        /* renamed from: u */
        public final TextView f20291u;

        /* renamed from: v */
        public final TextView f20292v;

        /* renamed from: w */
        public final ImageView f20293w;

        /* renamed from: x */
        public final TextView f20294x;

        /* renamed from: y */
        public final AerButton f20295y;

        /* renamed from: z */
        public final RecyclerView f20296z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View v11) {
            super(v11);
            Intrinsics.checkNotNullParameter(v11, "v");
            View viewFindViewById = this.f9228a.findViewById(AbstractC23180b.f68865E0);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.f20291u = (TextView) viewFindViewById;
            View viewFindViewById2 = this.f9228a.findViewById(AbstractC23180b.f68948n);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.f20292v = (TextView) viewFindViewById2;
            View viewFindViewById3 = this.f9228a.findViewById(AbstractC23180b.f68921e);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.f20293w = (ImageView) viewFindViewById3;
            View viewFindViewById4 = this.f9228a.findViewById(AbstractC23180b.f68893S);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.f20294x = (TextView) viewFindViewById4;
            View viewFindViewById5 = this.f9228a.findViewById(AbstractC23180b.f68927g);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.f20295y = (AerButton) viewFindViewById5;
            View viewFindViewById6 = this.f9228a.findViewById(AbstractC23180b.f68880L0);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.f20296z = (RecyclerView) viewFindViewById6;
        }

        /* renamed from: P */
        public final ImageView m24068P() {
            return this.f20293w;
        }

        /* renamed from: Q */
        public final AerButton m24069Q() {
            return this.f20295y;
        }

        /* renamed from: R */
        public final TextView m24070R() {
            return this.f20292v;
        }

        /* renamed from: S */
        public final TextView m24071S() {
            return this.f20294x;
        }

        /* renamed from: T */
        public final TextView m24072T() {
            return this.f20291u;
        }

        /* renamed from: U */
        public final RecyclerView m24073U() {
            return this.f20296z;
        }
    }

    public C5993b(AccountUiModel[] accounts, Function3 onItemClick) {
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        this.f20289d = accounts;
        this.f20290e = onItemClick;
    }

    /* renamed from: L */
    public static final void m24065L(C5993b c5993b, AccountUiModel accountUiModel, View view) {
        c5993b.f20290e.invoke(accountUiModel.getAccountId(), accountUiModel.getEmail(), accountUiModel.getPhone());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public void mo11318x(a holder, int i11) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final AccountUiModel accountUiModel = this.f20289d[i11];
        holder.m24072T().setText(accountUiModel.getFirstName() + " " + accountUiModel.getLastName());
        TextView textViewM24070R = holder.m24070R();
        String email = accountUiModel.getEmail();
        if (email == null) {
            AccountUiModel.Phone phone = accountUiModel.getPhone();
            email = phone != null ? phone.getFormattedPhone() : null;
        }
        textViewM24070R.setText(email);
        C18944b.f55278a.m60848e(holder.m24068P(), accountUiModel.getAvatarUrl(), accountUiModel.getFirstName());
        RecyclerView recyclerViewM24073U = holder.m24073U();
        recyclerViewM24073U.setLayoutManager(new LinearLayoutManager(recyclerViewM24073U.getContext(), 0, false));
        recyclerViewM24073U.setAdapter(new C5995c(accountUiModel.getLastOrder().getImageUrls()));
        if (accountUiModel.getLastOrder().getImageUrls().isEmpty()) {
            AbstractC22255g.m70901a(holder.m24071S());
        }
        if (accountUiModel.getLastOrder().getCreatedAt().length() == 0) {
            AbstractC22255g.m70901a(holder.m24071S());
        } else {
            holder.m24071S().setText(holder.f9228a.getContext().getString(AbstractC23182d.f69037F0, accountUiModel.getLastOrder().getCreatedAt()));
        }
        holder.m24069Q().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.loginByEmail.merge.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5993b.m24065L(this.f20286a, accountUiModel, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public a mo11319z(ViewGroup parent, int i11) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(AbstractC23181c.f69002c, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: g */
    public int mo11122g() {
        return this.f20289d.length;
    }
}
