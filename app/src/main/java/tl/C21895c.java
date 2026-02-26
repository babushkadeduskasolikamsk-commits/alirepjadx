package tl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.paging.PagingDataAdapter;
import androidx.recyclerview.widget.AbstractC2602i;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.module.reviews.gallery.p080ui.model.GalleryItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nl.C19478c;
import p649uj.AbstractC22255g;
import p735x7.InterfaceC22929i;
import tl.C21895c;

/* renamed from: tl.c */
/* loaded from: classes4.dex */
public final class C21895c extends PagingDataAdapter {

    /* renamed from: i */
    public static final b f65209i = new b(null);

    /* renamed from: j */
    public static final a f65210j = new a();

    /* renamed from: g */
    public final c f65211g;

    /* renamed from: h */
    public int f65212h;

    /* renamed from: tl.c$a */
    public static final class a extends AbstractC2602i.f {
        @Override // androidx.recyclerview.widget.AbstractC2602i.f
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo12371a(GalleryItem oldItem, GalleryItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.AbstractC2602i.f
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean mo12372b(GalleryItem oldItem, GalleryItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }
    }

    /* renamed from: tl.c$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* renamed from: tl.c$c */
    public interface c {
        /* renamed from: a */
        void mo27019a(int i11);
    }

    /* renamed from: tl.c$d */
    public static final class d extends RecyclerView.AbstractC2584z {

        /* renamed from: u */
        public final C19478c f65213u;

        /* renamed from: v */
        public final c f65214v;

        /* renamed from: tl.c$d$a */
        public static final class a implements InterfaceC22929i {

            /* renamed from: a */
            public final /* synthetic */ C19478c f65215a;

            /* renamed from: b */
            public final /* synthetic */ d f65216b;

            /* renamed from: c */
            public final /* synthetic */ GalleryItem f65217c;

            public a(C19478c c19478c, d dVar, GalleryItem galleryItem) {
                this.f65215a = c19478c;
                this.f65216b = dVar;
                this.f65217c = galleryItem;
            }

            /* renamed from: d */
            public static final void m69945d(d dVar, C19478c c19478c, GalleryItem galleryItem, View view) {
                dVar.m69943T(c19478c, galleryItem.getMedia().getThumbnail());
            }

            @Override // p735x7.InterfaceC22929i
            /* renamed from: a */
            public boolean mo22429a(ImageView imageView, Object obj) {
                CircularProgressView progress = this.f65215a.f57104b;
                Intrinsics.checkNotNullExpressionValue(progress, "progress");
                AbstractC22255g.m70901a(progress);
                return false;
            }

            @Override // p735x7.InterfaceC22929i
            /* renamed from: b */
            public boolean mo22430b(ImageView imageView) {
                CircularProgressView progress = this.f65215a.f57104b;
                Intrinsics.checkNotNullExpressionValue(progress, "progress");
                AbstractC22255g.m70901a(progress);
                ImageView refreshButton = this.f65215a.f57105c;
                Intrinsics.checkNotNullExpressionValue(refreshButton, "refreshButton");
                AbstractC22255g.m70904d(refreshButton);
                final C19478c c19478c = this.f65215a;
                ImageView imageView2 = c19478c.f57105c;
                final d dVar = this.f65216b;
                final GalleryItem galleryItem = this.f65217c;
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: tl.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C21895c.d.a.m69945d(dVar, c19478c, galleryItem, view);
                    }
                });
                return false;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C19478c binding, c clickListener) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(clickListener, "clickListener");
            this.f65213u = binding;
            this.f65214v = clickListener;
            binding.f57106d.setClipToOutline(true);
        }

        /* renamed from: S */
        public static final void m69941S(d dVar, View view) {
            dVar.f65214v.mo27019a(dVar.m12110j());
        }

        /* renamed from: R */
        public final void m69942R(GalleryItem galleryItem, boolean z11) {
            C19478c c19478c = this.f65213u;
            if (galleryItem == null) {
                return;
            }
            c19478c.f57106d.m17340o(new a(c19478c, this, galleryItem));
            m69943T(c19478c, galleryItem.getMedia().getThumbnail());
            View thumbnailSelectedOverlay = c19478c.f57107e;
            Intrinsics.checkNotNullExpressionValue(thumbnailSelectedOverlay, "thumbnailSelectedOverlay");
            thumbnailSelectedOverlay.setVisibility(z11 ? 0 : 8);
            c19478c.f57106d.setOnClickListener(new View.OnClickListener() { // from class: tl.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C21895c.d.m69941S(this.f65218a, view);
                }
            });
        }

        /* renamed from: T */
        public final void m69943T(C19478c c19478c, String str) {
            CircularProgressView progress = c19478c.f57104b;
            Intrinsics.checkNotNullExpressionValue(progress, "progress");
            AbstractC22255g.m70904d(progress);
            ImageView refreshButton = c19478c.f57105c;
            Intrinsics.checkNotNullExpressionValue(refreshButton, "refreshButton");
            AbstractC22255g.m70901a(refreshButton);
            c19478c.f57106d.m17335j(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21895c(c clickListener) {
        super(f65210j, null, null, 6, null);
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.f65211g = clickListener;
        this.f65212h = -1;
    }

    /* renamed from: Q */
    public final int m69933Q() {
        return this.f65212h;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public void mo11318x(d holder, int i11) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.m69942R((GalleryItem) m11117L(i11), i11 == this.f65212h);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public d mo11319z(ViewGroup parent, int i11) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C19478c c19478cM62422c = C19478c.m62422c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(c19478cM62422c, "inflate(...)");
        return new d(c19478cM62422c, this.f65211g);
    }

    /* renamed from: T */
    public final void m69936T(int i11) {
        int i12 = this.f65212h;
        this.f65212h = i11;
        m11888n(i12);
        m11888n(i11);
    }
}
