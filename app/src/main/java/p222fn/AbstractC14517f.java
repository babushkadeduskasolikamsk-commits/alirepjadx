package p222fn;

import android.content.Context;
import androidx.core.os.AbstractC1586d;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.module.reviews.gallery.data.model.MediaItem;
import com.aliexpress.aer.reviews.product.p084ui.InterfaceC7312h;
import com.aliexpress.aer.reviews.product.viewmodel.model.ReviewBroadcastButton;
import com.aliexpress.module.productdesc.service.pojo.Block;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.service.nav.Nav;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import ua0.C22101f;
import va0.AbstractC22443a;

/* renamed from: fn.f */
/* loaded from: classes4.dex */
public abstract class AbstractC14517f {
    /* renamed from: a */
    public static final void m51081a(Context context, boolean z11, String fromPage, Long l11, long j11, int i11, String orderId, String[] mixerIds) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(mixerIds, "mixerIds");
        MixerArgs.Builder builder = new MixerArgs.Builder("mobile-layout/review-detailization");
        builder.m20734o("{\"productId\":\"" + j11 + "\",\"productSource\":\"" + i11 + "\"}");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("isAdditional", Boolean.valueOf(z11));
        linkedHashMap.put("fromPage", fromPage);
        linkedHashMap.put("productId", Long.valueOf(j11));
        linkedHashMap.put("orderId", orderId);
        if (l11 != null) {
            linkedHashMap.put("reviewId", l11);
        }
        if (!(mixerIds.length == 0)) {
            linkedHashMap.put("mixerIds", mixerIds);
        }
        builder.m20733n(linkedHashMap);
        Nav.m30740h(context).m30750D(builder.m20723c(MixerArgs.Builder.ScreenType.FULLSCREEN));
    }

    /* renamed from: b */
    public static final void m51082b(Context context, String headerText, String bodyText, Map buttonActions, String buttonsAlign) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(bodyText, "bodyText");
        Intrinsics.checkNotNullParameter(buttonActions, "buttonActions");
        Intrinsics.checkNotNullParameter(buttonsAlign, "buttonsAlign");
        MixerArgs.Builder builder = new MixerArgs.Builder("mobile-layout/review-bottom-sheet");
        Pair pairM57998to = TuplesKt.m57998to(ShareConstants.SHARE_TITLE, headerText);
        Pair pairM57998to2 = TuplesKt.m57998to("content", bodyText);
        ArrayList arrayList = new ArrayList(buttonActions.size());
        for (Map.Entry entry : buttonActions.entrySet()) {
            arrayList.add(new ReviewBroadcastButton(((InterfaceC7312h) entry.getValue()).mo27830a(), (String) entry.getKey(), ((InterfaceC7312h) entry.getValue()).getStyle()));
        }
        builder.m20733n(MapsKt.mapOf(pairM57998to, pairM57998to2, TuplesKt.m57998to("buttons", arrayList), TuplesKt.m57998to("buttonsAlign", buttonsAlign)));
        Nav.m30740h(context).m30750D(builder.m20723c(MixerArgs.Builder.ScreenType.BOTTOM_SHEET));
    }

    /* renamed from: c */
    public static /* synthetic */ void m51083c(Context context, String str, String str2, Map map, String str3, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str3 = "vertical";
        }
        m51082b(context, str, str2, map, str3);
    }

    /* renamed from: d */
    public static final void m51084d(Context context, String str, List mediaList, int i11, int i12) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        Pair pairM57998to = TuplesKt.m57998to("totalCount", String.valueOf(i12));
        Pair pairM57998to2 = TuplesKt.m57998to("position", String.valueOf(i11));
        AbstractC22443a.a aVar = AbstractC22443a.f66721d;
        aVar.mo65355a();
        Nav.m30740h(context).m30755I(AbstractC1586d.m7068b(pairM57998to, pairM57998to2, TuplesKt.m57998to(Block.BLOCK_TYPE_MEDIA, aVar.mo65388b(new C22101f(MediaItem.INSTANCE.serializer()), mediaList)), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, str), TuplesKt.m57998to("needLeftTopBarButton", Boolean.FALSE))).m30750D("https://m.aliexpress.ru/reviews/gallery.html");
    }

    /* renamed from: e */
    public static final void m51085e(Context context, String str, String[] mixerIds) {
        String str2;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(mixerIds, "mixerIds");
        MixerArgs.Builder builder = new MixerArgs.Builder("mobile-layout/rate-more-products");
        if (str != null) {
            str2 = "{\"orderId\":\"" + str + "\"}";
        } else {
            str2 = null;
        }
        builder.m20734o(str2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            linkedHashMap.put("orderId", str);
        }
        if (!(mixerIds.length == 0)) {
            linkedHashMap.put("mixerIds", mixerIds);
        }
        builder.m20733n(linkedHashMap);
        Nav.m30740h(context).m30750D(builder.m20723c(MixerArgs.Builder.ScreenType.FULLSCREEN));
    }
}
