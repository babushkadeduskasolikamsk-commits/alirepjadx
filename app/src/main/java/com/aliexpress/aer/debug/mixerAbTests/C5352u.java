package com.aliexpress.aer.debug.mixerAbTests;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC2602i;
import androidx.recyclerview.widget.AbstractC2608o;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.aer.debug.mixerAbTests.C5352u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p556ri.C20824b;

/* renamed from: com.aliexpress.aer.debug.mixerAbTests.u */
/* loaded from: classes4.dex */
public final class C5352u extends AbstractC2608o {

    /* renamed from: g */
    public static final b f18446g = new b(null);

    /* renamed from: h */
    public static final a f18447h = new a();

    /* renamed from: f */
    public final c f18448f;

    /* renamed from: com.aliexpress.aer.debug.mixerAbTests.u$a */
    public static final class a extends AbstractC2602i.f {
        @Override // androidx.recyclerview.widget.AbstractC2602i.f
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo12371a(MixerAbTest oldItem, MixerAbTest newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.AbstractC2602i.f
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean mo12372b(MixerAbTest oldItem, MixerAbTest newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getAlias(), newItem.getAlias());
        }
    }

    /* renamed from: com.aliexpress.aer.debug.mixerAbTests.u$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* renamed from: com.aliexpress.aer.debug.mixerAbTests.u$c */
    public interface c {
        /* renamed from: a */
        void mo21653a(MixerAbTest mixerAbTest);

        /* renamed from: b */
        void mo21654b(MixerAbTest mixerAbTest, boolean z11);

        /* renamed from: c */
        void mo21655c(MixerAbTest mixerAbTest);

        /* renamed from: d */
        void mo21656d(MixerAbTest mixerAbTest);

        /* renamed from: e */
        void mo21657e(MixerAbTest mixerAbTest);
    }

    /* renamed from: com.aliexpress.aer.debug.mixerAbTests.u$d */
    public static final class d extends RecyclerView.AbstractC2584z {

        /* renamed from: u */
        public final C20824b f18449u;

        /* renamed from: v */
        public final c f18450v;

        /* renamed from: w */
        public MixerAbTest f18451w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C20824b binding, c listener) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.f18449u = binding;
            this.f18450v = listener;
            binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C5352u.d.m21732Q(this.f18452a, view);
                }
            });
            binding.f61600e.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C5352u.d.m21731P(this.f18453a, view);
                }
            });
            binding.f61599d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C5352u.d.m21733R(this.f18454a, view);
                }
            });
            binding.f61602g.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.y
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C5352u.d.m21734S(this.f18455a, view);
                }
            });
            binding.getRoot().setOnLongClickListener(new View.OnLongClickListener() { // from class: com.aliexpress.aer.debug.mixerAbTests.z
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return C5352u.d.m21735T(this.f18456a, view);
                }
            });
        }

        /* renamed from: P */
        public static void m21731P(d dVar, View view) {
            MixerAbTest mixerAbTest = dVar.f18451w;
            if (mixerAbTest != null) {
                dVar.f18450v.mo21655c(mixerAbTest);
            }
        }

        /* renamed from: Q */
        public static void m21732Q(d dVar, View view) {
            MixerAbTest mixerAbTest = dVar.f18451w;
            if (mixerAbTest != null) {
                dVar.f18450v.mo21657e(mixerAbTest);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: R */
        public static void m21733R(d dVar, View view) {
            MixerAbTest mixerAbTest;
            Checkable checkable = view instanceof Checkable ? (Checkable) view : null;
            if (checkable == null || (mixerAbTest = dVar.f18451w) == null || checkable.isChecked() == mixerAbTest.getEnabled()) {
                return;
            }
            dVar.f18450v.mo21654b(mixerAbTest, checkable.isChecked());
        }

        /* renamed from: S */
        public static void m21734S(d dVar, View view) {
            MixerAbTest mixerAbTest = dVar.f18451w;
            if (mixerAbTest != null) {
                dVar.f18450v.mo21656d(mixerAbTest);
            }
        }

        /* renamed from: T */
        public static boolean m21735T(d dVar, View view) {
            MixerAbTest mixerAbTest = dVar.f18451w;
            if (mixerAbTest == null) {
                return true;
            }
            dVar.f18450v.mo21653a(mixerAbTest);
            return true;
        }

        /* renamed from: U */
        public final void m21736U(MixerAbTest data) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(data, "data");
            C20824b c20824b = this.f18449u;
            this.f18451w = data;
            c20824b.f61599d.setChecked(data.getEnabled());
            TextView abTestNameText = c20824b.f61598c;
            Intrinsics.checkNotNullExpressionValue(abTestNameText, "abTestNameText");
            abTestNameText.setVisibility(data.getIsPredefined() ? 0 : 8);
            TextView abTestVariantsText = c20824b.f61601f;
            Intrinsics.checkNotNullExpressionValue(abTestVariantsText, "abTestVariantsText");
            abTestVariantsText.setVisibility(data.getIsPredefined() ? 0 : 8);
            ImageView deleteButton = c20824b.f61602g;
            Intrinsics.checkNotNullExpressionValue(deleteButton, "deleteButton");
            deleteButton.setVisibility(data.getIsPredefined() ? 8 : 0);
            c20824b.f61597b.setText(data.toHeaderValue());
            c20824b.f61598c.setText(data.getName());
            c20824b.f61601f.setText(data.variantsWithNumbersCaption());
            c20824b.f61600e.setText(String.valueOf(data.getVariant()));
        }

        /* renamed from: V */
        public final C20824b m21737V() {
            return this.f18449u;
        }

        /* renamed from: W */
        public final void m21738W(MixerAbTest mixerAbTest) {
            this.f18451w = mixerAbTest;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5352u(c listener) {
        super(f18447h);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f18448f = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public void mo11318x(d holder, int i11) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object objM12436K = m12436K(i11);
        Intrinsics.checkNotNullExpressionValue(objM12436K, "getItem(...)");
        holder.m21736U((MixerAbTest) objM12436K);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public d mo11319z(ViewGroup parent, int i11) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C20824b c20824bM66682c = C20824b.m66682c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(c20824bM66682c, "inflate(...)");
        return new d(c20824bM66682c, this.f18448f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void mo11671E(d holder) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.m21737V().f61599d.setChecked(false);
        holder.m21738W(null);
        super.mo11671E(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: h */
    public long mo11123h(int i11) {
        return i11;
    }
}
