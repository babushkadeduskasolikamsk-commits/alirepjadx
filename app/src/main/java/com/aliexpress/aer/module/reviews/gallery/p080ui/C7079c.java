package com.aliexpress.aer.module.reviews.gallery.p080ui;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.paging.PagingDataAdapter;
import androidx.recyclerview.widget.AbstractC2602i;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageViewExt;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.module.reviews.gallery.data.pojo.AnalyticsEventDto;
import com.aliexpress.aer.module.reviews.gallery.p080ui.C7079c;
import com.aliexpress.aer.module.reviews.gallery.p080ui.model.GalleryItem;
import com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView;
import com.aliexpress.component.media.video.AEVideoPlayerView;
import com.aliexpress.component.media.video.controller.AEBaseVideoControllerView;
import com.aliexpress.component.media.video.controller.AEDetailVideoControllerView;
import com.fusion.engine.utils.AbstractC8676t;
import gq.AbstractC14943b;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nl.C19479d;
import nl.C19482g;
import p649uj.AbstractC22255g;
import p650ul.AbstractC22262a;
import p735x7.InterfaceC22929i;
import va0.AbstractC22454i;
import zd0.C23396b;

/* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.c */
/* loaded from: classes4.dex */
public final class C7079c extends PagingDataAdapter {

    /* renamed from: m */
    public static final b f22295m = new b(null);

    /* renamed from: n */
    public static final a f22296n = new a();

    /* renamed from: g */
    public final boolean f22297g;

    /* renamed from: h */
    public final C23396b f22298h;

    /* renamed from: i */
    public final Function1 f22299i;

    /* renamed from: j */
    public final Function0 f22300j;

    /* renamed from: k */
    public Function0 f22301k;

    /* renamed from: l */
    public final HashMap f22302l;

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.c$a */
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

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.c$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.c$c */
    public final class c extends d {

        /* renamed from: u */
        public final C19479d f22303u;

        /* renamed from: v */
        public final Function0 f22304v;

        /* renamed from: w */
        public final /* synthetic */ C7079c f22305w;

        /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.c$c$a */
        public static final class a implements InterfaceC22929i {

            /* renamed from: a */
            public final /* synthetic */ C19479d f22306a;

            /* renamed from: b */
            public final /* synthetic */ c f22307b;

            /* renamed from: c */
            public final /* synthetic */ GalleryItem f22308c;

            public a(C19479d c19479d, c cVar, GalleryItem galleryItem) {
                this.f22306a = c19479d;
                this.f22307b = cVar;
                this.f22308c = galleryItem;
            }

            /* renamed from: d */
            public static final void m27079d(c cVar, C19479d c19479d, GalleryItem galleryItem, View view) {
                cVar.m27077V(c19479d, galleryItem.getMedia());
            }

            @Override // p735x7.InterfaceC22929i
            /* renamed from: a */
            public boolean mo22429a(ImageView imageView, Object obj) {
                CircularProgressView progress = this.f22306a.f57109b;
                Intrinsics.checkNotNullExpressionValue(progress, "progress");
                AbstractC22255g.m70901a(progress);
                return false;
            }

            @Override // p735x7.InterfaceC22929i
            /* renamed from: b */
            public boolean mo22430b(ImageView imageView) {
                CircularProgressView progress = this.f22306a.f57109b;
                Intrinsics.checkNotNullExpressionValue(progress, "progress");
                AbstractC22255g.m70901a(progress);
                ImageView refreshButton = this.f22306a.f57110c;
                Intrinsics.checkNotNullExpressionValue(refreshButton, "refreshButton");
                AbstractC22255g.m70904d(refreshButton);
                final C19479d c19479d = this.f22306a;
                ImageView imageView2 = c19479d.f57110c;
                final c cVar = this.f22307b;
                final GalleryItem galleryItem = this.f22308c;
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C7079c.c.a.m27079d(cVar, c19479d, galleryItem, view);
                    }
                });
                return false;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public c(C7079c c7079c, C19479d binding, Function0 listenerProvider) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(listenerProvider, "listenerProvider");
            this.f22305w = c7079c;
            FrameLayout root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.f22303u = binding;
            this.f22304v = listenerProvider;
        }

        /* renamed from: T */
        public static final boolean m27074T(View view, MotionEvent motionEvent) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.aliexpress.aer.module.reviews.gallery.ui.zoom.ZoomImageView");
            ZoomImageView zoomImageView = (ZoomImageView) view;
            if (zoomImageView.m27128a0()) {
                zoomImageView.getParent().requestDisallowInterceptTouchEvent(true);
            } else {
                zoomImageView.getParent().requestDisallowInterceptTouchEvent(false);
            }
            return false;
        }

        /* renamed from: U */
        public static final void m27075U(c cVar, View view) {
            Function0 function0 = (Function0) cVar.f22304v.invoke();
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // com.aliexpress.aer.module.reviews.gallery.p080ui.C7079c.d
        /* renamed from: P */
        public void mo27076P(GalleryItem galleryItem) {
            AnalyticsEventDto galleryItemExposure;
            C19479d c19479d = this.f22303u;
            C7079c c7079c = this.f22305w;
            if (galleryItem == null) {
                return;
            }
            c19479d.f57111d.m17340o(new a(c19479d, this, galleryItem));
            m27077V(c19479d, galleryItem.getMedia());
            c19479d.f57111d.setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.d
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return C7079c.c.m27074T(view, motionEvent);
                }
            });
            c19479d.f57111d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C7079c.c.m27075U(this.f22317a, view);
                }
            });
            GalleryItem.Description description = galleryItem.getDescription();
            GalleryItem.Description.Data data = description instanceof GalleryItem.Description.Data ? (GalleryItem.Description.Data) description : null;
            if (data == null || (galleryItemExposure = data.getGalleryItemExposure()) == null) {
                return;
            }
            c7079c.f22299i.invoke(galleryItemExposure);
        }

        /* renamed from: V */
        public final void m27077V(C19479d c19479d, GalleryItem.Media media) {
            ImageView refreshButton = c19479d.f57110c;
            Intrinsics.checkNotNullExpressionValue(refreshButton, "refreshButton");
            AbstractC22255g.m70901a(refreshButton);
            CircularProgressView progress = c19479d.f57109b;
            Intrinsics.checkNotNullExpressionValue(progress, "progress");
            AbstractC22255g.m70904d(progress);
            c19479d.f57111d.m27129b0(media.getThumbnail(), media.getUrl());
        }
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.c$d */
    public static abstract class d extends RecyclerView.AbstractC2584z {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View root) {
            super(root);
            Intrinsics.checkNotNullParameter(root, "root");
        }

        /* renamed from: P */
        public abstract void mo27076P(GalleryItem galleryItem);
    }

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.ui.c$e */
    public final class e extends d {

        /* renamed from: u */
        public final C19482g f22309u;

        /* renamed from: v */
        public final Function0 f22310v;

        /* renamed from: w */
        public RemoteImageViewExt f22311w;

        /* renamed from: x */
        public final Handler f22312x;

        /* renamed from: y */
        public final /* synthetic */ C7079c f22313y;

        /* JADX WARN: Illegal instructions before constructor call */
        public e(C7079c c7079c, C19482g binding, Function0 thumbnailsYLocation) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(thumbnailsYLocation, "thumbnailsYLocation");
            this.f22313y = c7079c;
            FrameLayout root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.f22309u = binding;
            this.f22310v = thumbnailsYLocation;
            this.f22312x = new Handler(Looper.getMainLooper());
        }

        /* renamed from: V */
        public static final Unit m27085V(C19482g c19482g, int i11, int i12) {
            AEVideoPlayerView videoView = c19482g.f57129b;
            Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
            AbstractC8676t.m32855f(videoView, Integer.valueOf(i11), Integer.valueOf(i12));
            return Unit.INSTANCE;
        }

        /* renamed from: W */
        public static final void m27086W(AEDetailVideoControllerView aEDetailVideoControllerView, C19482g c19482g, View view) {
            AEDetailVideoControllerView.m29571u(aEDetailVideoControllerView, (aEDetailVideoControllerView.getIsNavigationVisible() || c19482g.f57129b.getMCurrentState() == 0) ? false : true, false, 2, null);
        }

        /* renamed from: X */
        public static final Unit m27087X(C7079c c7079c) {
            Collection collectionValues = c7079c.m27065W().values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                AEBaseVideoControllerView mController = ((AEVideoPlayerView) it.next()).getMController();
                if (mController != null) {
                    mController.setMute(AEBaseVideoControllerView.INSTANCE.m29569a());
                }
            }
            return Unit.INSTANCE;
        }

        /* renamed from: a0 */
        public static final Unit m27088a0(C7079c c7079c, C19482g c19482g) {
            C23396b c23396b = c7079c.f22298h;
            if (c23396b != null) {
                C23396b.m74045g(c23396b, "onFullscreenMediaMuteChange", AbstractC22454i.m71698a(Boolean.valueOf(c19482g.f57129b.getMMute())), null, 4, null);
            }
            return Unit.INSTANCE;
        }

        /* renamed from: c0 */
        public static final void m27089c0(AEDetailVideoControllerView aEDetailVideoControllerView, e eVar) {
            View viewFindViewById = aEDetailVideoControllerView.findViewById(AbstractC14943b.f44165r);
            Intrinsics.checkNotNull(viewFindViewById);
            int iM70921b = AbstractC22262a.m70921b(viewFindViewById);
            if (iM70921b == 0) {
                eVar.m27092b0(aEDetailVideoControllerView);
                return;
            }
            int height = iM70921b + viewFindViewById.getHeight();
            int iIntValue = ((Number) eVar.f22310v.invoke()).intValue();
            if (height >= iIntValue) {
                Context context = eVar.f22309u.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                viewFindViewById.setMinimumHeight(eVar.m27090Y(42, context));
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.height = -2;
                viewFindViewById.setLayoutParams(layoutParams2);
                Context context2 = eVar.f22309u.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                int iM27090Y = eVar.m27090Y(8, context2);
                Context context3 = eVar.f22309u.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                viewFindViewById.setPadding(iM27090Y, 0, eVar.m27090Y(8, context3), height - iIntValue);
            }
        }

        @Override // com.aliexpress.aer.module.reviews.gallery.p080ui.C7079c.d
        /* renamed from: P */
        public void mo27076P(GalleryItem galleryItem) {
            final C19482g c19482g = this.f22309u;
            final C7079c c7079c = this.f22313y;
            if (galleryItem == null) {
                return;
            }
            int iM12110j = m12110j();
            AEVideoPlayerView aEVideoPlayerView = (AEVideoPlayerView) c7079c.m27065W().get(Integer.valueOf(iM12110j));
            if (aEVideoPlayerView == null || aEVideoPlayerView.getMediaId() != galleryItem.getId()) {
                c7079c.m27065W().put(Integer.valueOf(iM12110j), c19482g.f57129b);
                final AEDetailVideoControllerView aEDetailVideoControllerViewM27091Z = m27091Z(c19482g);
                c19482g.f57129b.setMController(aEDetailVideoControllerViewM27091Z);
                c19482g.f57129b.m29531M(galleryItem.getId(), galleryItem.getMedia().getUrl(), null);
                AEVideoPlayerView videoView = c19482g.f57129b;
                Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
                m27093d0(videoView, galleryItem.getMedia().getThumbnail());
                c19482g.f57129b.setOnSurfaceTextureSizeChanged(new Function2() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C7079c.e.m27085V(c19482g, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    }
                });
                c19482g.f57129b.getRootView().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C7079c.e.m27086W(aEDetailVideoControllerViewM27091Z, c19482g, view);
                    }
                });
                Double currentPlaybackTime = galleryItem.getMedia().getCurrentPlaybackTime();
                if (currentPlaybackTime != null) {
                    c19482g.f57129b.m29533O((long) (currentPlaybackTime.doubleValue() * 1000));
                    galleryItem.getMedia().setCurrentPlaybackTime(null);
                }
                aEDetailVideoControllerViewM27091Z.setMute(c7079c.f22297g);
                aEDetailVideoControllerViewM27091Z.setOnMuteButtonTap(new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7079c.e.m27087X(c7079c);
                    }
                });
            }
        }

        /* renamed from: Y */
        public final int m27090Y(int i11, Context context) {
            return (int) TypedValue.applyDimension(1, i11, context.getResources().getDisplayMetrics());
        }

        /* renamed from: Z */
        public final AEDetailVideoControllerView m27091Z(final C19482g c19482g) {
            Context context = this.f22309u.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AEDetailVideoControllerView aEDetailVideoControllerView = new AEDetailVideoControllerView(context);
            aEDetailVideoControllerView.setVisibility(0);
            aEDetailVideoControllerView.setDisableFullScreen(true);
            aEDetailVideoControllerView.setTimerIsDisable(true);
            aEDetailVideoControllerView.setNavigationVisible(true);
            final C7079c c7079c = this.f22313y;
            aEDetailVideoControllerView.setOnMuteButtonTap(new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.j
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C7079c.e.m27088a0(c7079c, c19482g);
                }
            });
            aEDetailVideoControllerView.setToggleCallback(this.f22313y.m27063U());
            m27092b0(aEDetailVideoControllerView);
            return aEDetailVideoControllerView;
        }

        /* renamed from: b0 */
        public final void m27092b0(final AEDetailVideoControllerView aEDetailVideoControllerView) {
            this.f22312x.postDelayed(new Runnable() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.k
                @Override // java.lang.Runnable
                public final void run() {
                    C7079c.e.m27089c0(aEDetailVideoControllerView, this);
                }
            }, 100L);
        }

        /* renamed from: d0 */
        public final void m27093d0(View view, String str) {
            RemoteImageViewExt remoteImageViewExt;
            if (this.f22311w == null) {
                this.f22311w = (RemoteImageViewExt) view.findViewById(AbstractC14943b.f44169v);
            }
            RemoteImageViewExt remoteImageViewExt2 = this.f22311w;
            if (Intrinsics.areEqual(remoteImageViewExt2 != null ? remoteImageViewExt2.getImageUrl() : null, str) || (remoteImageViewExt = this.f22311w) == null) {
                return;
            }
            remoteImageViewExt.m17338m();
            remoteImageViewExt.m17339n(false);
            remoteImageViewExt.setScaleType(ImageView.ScaleType.FIT_CENTER);
            remoteImageViewExt.m17335j(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7079c(boolean z11, C23396b c23396b, Function1 imageExposure, Function0 thumbnailsYLocation) {
        super(f22296n, null, null, 6, null);
        Intrinsics.checkNotNullParameter(imageExposure, "imageExposure");
        Intrinsics.checkNotNullParameter(thumbnailsYLocation, "thumbnailsYLocation");
        this.f22297g = z11;
        this.f22298h = c23396b;
        this.f22299i = imageExposure;
        this.f22300j = thumbnailsYLocation;
        this.f22302l = new HashMap();
    }

    /* renamed from: Z */
    public static final Function0 m27062Z(C7079c c7079c) {
        return c7079c.f22301k;
    }

    /* renamed from: U */
    public final Function0 m27063U() {
        return this.f22301k;
    }

    /* renamed from: V */
    public final GalleryItem m27064V(int i11) {
        return (GalleryItem) m11117L(i11);
    }

    /* renamed from: W */
    public final HashMap m27065W() {
        return this.f22302l;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public void mo11318x(d holder, int i11) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.mo27076P((GalleryItem) m11117L(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public d mo11319z(ViewGroup parent, int i11) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i11 == 1) {
            C19482g c19482gM62432c = C19482g.m62432c(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(c19482gM62432c, "inflate(...)");
            return new e(this, c19482gM62432c, this.f22300j);
        }
        C19479d c19479dM62425c = C19479d.m62425c(layoutInflaterFrom, parent, false);
        Intrinsics.checkNotNullExpressionValue(c19479dM62425c, "inflate(...)");
        return new c(this, c19479dM62425c, new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.ui.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7079c.m27062Z(this.f22293a);
            }
        });
    }

    /* renamed from: a0 */
    public final void m27068a0(Function0 function0) {
        this.f22301k = function0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: i */
    public int mo11317i(int i11) {
        GalleryItem.Media media;
        GalleryItem galleryItemM27064V = m27064V(i11);
        return Intrinsics.areEqual((galleryItemM27064V == null || (media = galleryItemM27064V.getMedia()) == null) ? null : media.getType(), "video") ? 1 : 0;
    }
}
