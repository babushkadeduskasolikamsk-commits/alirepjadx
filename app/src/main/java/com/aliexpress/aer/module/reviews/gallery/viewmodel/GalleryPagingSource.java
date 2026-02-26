package com.aliexpress.aer.module.reviews.gallery.viewmodel;

import androidx.paging.AbstractC2345b1;
import androidx.paging.C2354e1;
import com.aliexpress.aer.module.reviews.gallery.data.model.MediaItem;
import com.aliexpress.aer.module.reviews.gallery.data.pojo.MediaWithReview;
import com.aliexpress.aer.module.reviews.gallery.data.pojo.ReviewDescription;
import com.aliexpress.aer.module.reviews.gallery.data.repository.AbstractC7056a;
import com.aliexpress.aer.module.reviews.gallery.data.repository.InterfaceC7057b;
import com.aliexpress.aer.module.reviews.gallery.p080ui.model.GalleryItem;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.sync.InterfaceC18492a;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes4.dex */
public final class GalleryPagingSource extends AbstractC2345b1 {

    /* renamed from: c */
    public final int f22408c;

    /* renamed from: d */
    public final List f22409d;

    /* renamed from: e */
    public final InterfaceC7057b f22410e;

    /* renamed from: f */
    public final int f22411f;

    /* renamed from: g */
    public final Lazy f22412g;

    /* renamed from: h */
    public final InterfaceC18492a f22413h;

    public GalleryPagingSource(final int i11, int i12, int i13, List media, InterfaceC7057b interfaceC7057b) {
        Intrinsics.checkNotNullParameter(media, "media");
        this.f22408c = i13;
        this.f22409d = media;
        this.f22410e = interfaceC7057b;
        this.f22411f = (i12 / i13) + 1;
        this.f22412g = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.viewmodel.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(GalleryPagingSource.m27160z(i11, this));
            }
        });
        this.f22413h = MutexKt.m59323b(false, 1, null);
    }

    /* renamed from: z */
    public static final int m27160z(int i11, GalleryPagingSource galleryPagingSource) {
        int i12 = galleryPagingSource.f22408c;
        int i13 = i11 / i12;
        return i11 % i12 > 0 ? i13 + 1 : i13;
    }

    /* renamed from: A */
    public final GalleryItem.Description m27161A(ReviewDescription reviewDescription) {
        String reviewContent = reviewDescription.getReviewContent();
        int reviewGrade = reviewDescription.getReviewGrade();
        String userName = reviewDescription.getReviewer().getUserName();
        String profileImageUrl = reviewDescription.getReviewer().getProfileImageUrl();
        String countryImageUrl = reviewDescription.getReviewer().getCountryImageUrl();
        String reviewDetailUrl = reviewDescription.getReviewDetailUrl();
        ReviewDescription.GalleryItemTrackInfo trackInfo = reviewDescription.getTrackInfo();
        return new GalleryItem.Description.Data(reviewContent, reviewGrade, userName, profileImageUrl, countryImageUrl, reviewDetailUrl, trackInfo != null ? trackInfo.getGalleryItemExposure() : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: B */
    public final GalleryItem m27162B(MediaItem mediaItem, int i11, List list) {
        GalleryItem.Description descriptionM27161A;
        ReviewDescription reviewDescription = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((ReviewDescription) next).getReviewId(), mediaItem.getReviewId())) {
                    reviewDescription = next;
                    break;
                }
            }
            reviewDescription = reviewDescription;
        }
        GalleryItem.Media mediaM27164D = m27164D(mediaItem);
        if (reviewDescription == null || (descriptionM27161A = m27161A(reviewDescription)) == null) {
            descriptionM27161A = GalleryItem.Description.Error.INSTANCE;
        }
        return new GalleryItem(i11, mediaM27164D, descriptionM27161A);
    }

    /* renamed from: C */
    public final GalleryItem m27163C(MediaWithReview mediaWithReview, int i11) {
        return new GalleryItem(i11, new GalleryItem.Media(mediaWithReview.getMedia().getUrl(), mediaWithReview.getMedia().getType(), mediaWithReview.getMedia().getThumbnailUrl(), mediaWithReview.getMedia().getCurrentPlaybackTime()), m27161A(mediaWithReview.getDescription()));
    }

    /* renamed from: D */
    public final GalleryItem.Media m27164D(MediaItem mediaItem) {
        return new GalleryItem.Media(mediaItem.getMediaUrl(), mediaItem.getMediaType(), mediaItem.getThumbnailUrl(), mediaItem.getCurrentPlaybackTime());
    }

    @Override // androidx.paging.AbstractC2345b1
    /* renamed from: f */
    public Object mo10985f(AbstractC2345b1.a aVar, Continuation continuation) {
        return AbstractC18380h.m58946g(C18527z0.m59437b(), new GalleryPagingSource$load$2(aVar, this, null), continuation);
    }

    /* renamed from: t */
    public final int m27165t(int i11, int i12) {
        return ((i11 - 1) * this.f22408c) + i12;
    }

    /* renamed from: u */
    public final Integer m27166u(int i11) {
        if (i11 >= 1 && i11 <= m27167v()) {
            return Integer.valueOf(i11);
        }
        return null;
    }

    /* renamed from: v */
    public final int m27167v() {
        return ((Number) this.f22412g.getValue()).intValue();
    }

    @Override // androidx.paging.AbstractC2345b1
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public Integer mo10984d(C2354e1 state) {
        Integer num;
        int iIntValue;
        Integer num2;
        Intrinsics.checkNotNullParameter(state, "state");
        Integer numM11194c = state.m11194c();
        if (numM11194c != null) {
            AbstractC2345b1.b.C23503b c23503bM11193b = state.m11193b(numM11194c.intValue());
            if (c23503bM11193b != null && (num2 = (Integer) c23503bM11193b.m11178e()) != null) {
                iIntValue = num2.intValue() + 1;
            } else if (c23503bM11193b != null && (num = (Integer) c23503bM11193b.m11177d()) != null) {
                iIntValue = num.intValue() - 1;
            }
            return Integer.valueOf(iIntValue);
        }
        return null;
    }

    /* renamed from: x */
    public final AbstractC2345b1.b.a m27169x(AbstractC7056a abstractC7056a) {
        Exception illegalStateException;
        AbstractC7056a.a aVar = abstractC7056a instanceof AbstractC7056a.a ? (AbstractC7056a.a) abstractC7056a : null;
        if (aVar == null || (illegalStateException = aVar.m26925a()) == null) {
            illegalStateException = new IllegalStateException("unknown error");
        }
        return new AbstractC2345b1.b.a(illegalStateException);
    }

    /* renamed from: y */
    public final boolean m27170y(AbstractC2345b1.a aVar) {
        if (aVar.mo11169a() == null) {
            return true;
        }
        Integer num = (Integer) aVar.mo11169a();
        return num != null && num.intValue() == this.f22411f;
    }
}
