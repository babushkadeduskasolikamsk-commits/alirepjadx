package com.aliexpress.aer.module.reviews.gallery.viewmodel;

import androidx.paging.AbstractC2345b1;
import androidx.paging.C2356f0;
import androidx.paging.CachedPagingDataKt;
import androidx.paging.Pager;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.module.reviews.gallery.data.model.MediaItem;
import com.aliexpress.aer.module.reviews.gallery.data.repository.InterfaceC7057b;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18294d;
import ua0.C22101f;
import va0.AbstractC22443a;
import va0.AbstractC22465t;
import va0.C22449d;

/* renamed from: com.aliexpress.aer.module.reviews.gallery.viewmodel.d */
/* loaded from: classes4.dex */
public final class C7119d extends AbstractC2165o0 {

    /* renamed from: d */
    public final AbstractC22443a f22422d;

    /* renamed from: e */
    public final InterfaceC18294d f22423e;

    public C7119d(final int i11, final int i12, final int i13, final String mediaData, final InterfaceC7057b interfaceC7057b) {
        Intrinsics.checkNotNullParameter(mediaData, "mediaData");
        this.f22422d = AbstractC22465t.m71739b(null, new Function1() { // from class: com.aliexpress.aer.module.reviews.gallery.viewmodel.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7119d.m27174V((C22449d) obj);
            }
        }, 1, null);
        this.f22423e = CachedPagingDataKt.m10958a(new Pager(new C2356f0(i12, (i12 / 2) + 1, false, 0, 0, 0, 56, null), Integer.valueOf((i11 / i12) + 1), new Function0() { // from class: com.aliexpress.aer.module.reviews.gallery.viewmodel.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7119d.m27173U(this.f22416a, mediaData, i13, i11, i12, interfaceC7057b);
            }
        }).m11113a(), AbstractC2167p0.m10401a(this));
    }

    /* renamed from: U */
    public static final AbstractC2345b1 m27173U(C7119d c7119d, String str, int i11, int i12, int i13, InterfaceC7057b interfaceC7057b) {
        AbstractC22443a abstractC22443a = c7119d.f22422d;
        abstractC22443a.mo65355a();
        return new GalleryPagingSource(i11, i12, i13, (List) abstractC22443a.mo65389c(new C22101f(MediaItem.INSTANCE.serializer()), str), interfaceC7057b);
    }

    /* renamed from: V */
    public static final Unit m27174V(C22449d Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.m71675e(true);
        return Unit.INSTANCE;
    }

    /* renamed from: T */
    public final InterfaceC18294d m27175T() {
        return this.f22423e;
    }
}
