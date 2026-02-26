package p342jt;

import bt.AbstractC3452d;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.fastjson.JSON;
import com.aliexpress.module.share.service.ShareCacheService;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.pojo.ShareChannelListResult;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Properties;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import st.C21597e;

/* renamed from: jt.e */
/* loaded from: classes4.dex */
public final class C17541e {

    /* renamed from: a */
    public static final C17541e f50671a = new C17541e();

    /* renamed from: b */
    public static List f50672b = new ArrayList();

    /* renamed from: c */
    public static final void m57287c(ShareChannelListResult data) {
        Intrinsics.checkNotNullParameter(data, "data");
        f50672b.clear();
        int size = data.result.size();
        for (int i11 = 0; i11 < size; i11++) {
            f50672b.add(new C17542f((String) AbstractC3452d.f12048a.get(data.result.get(i11)), data.result.get(i11)));
        }
        ShareCacheService.getInstance().put("share_channel_cache_key", JSON.toJSONString(f50672b));
    }

    /* renamed from: e */
    public static final int m57288e(C17542f c17542f, C17542f c17542f2) {
        return Intrinsics.compare(c17542f2.f50673a, c17542f.f50673a);
    }

    /* renamed from: b */
    public final List m57289b() {
        List arrayList;
        if (!f50672b.isEmpty()) {
            return f50672b;
        }
        try {
            List array = JSON.parseArray(ShareCacheService.getInstance().get("share_channel_cache_key"), C17542f.class);
            Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.collections.MutableList<@[FlexibleNullability] com.aliexpress.module.share.domain.ShareClickModel?>");
            arrayList = TypeIntrinsics.asMutableList(array);
        } catch (Exception unused) {
            arrayList = new ArrayList();
        }
        f50672b = arrayList;
        return arrayList;
    }

    /* renamed from: d */
    public final void m57290d(String str) {
        for (C17542f c17542f : f50672b) {
            if (Intrinsics.areEqual(c17542f.f50675c, ShareConstants.SNS_NAMES.get(str))) {
                c17542f.f50673a++;
            }
        }
        C21597e c21597e = C21597e.f63959a;
        long jM69274b = c21597e.m69274b();
        if (jM69274b > 0 && (System.currentTimeMillis() - c21597e.m69273a()) / 1000 > jM69274b) {
            List listSortedWith = CollectionsKt.sortedWith(f50672b, new Comparator() { // from class: jt.d
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C17541e.m57288e((C17542f) obj, (C17542f) obj2);
                }
            });
            Intrinsics.checkNotNull(listSortedWith, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.module.share.domain.ShareClickModel>");
            f50672b = TypeIntrinsics.asMutableList(listSortedWith);
            c21597e.m69275c(System.currentTimeMillis());
            TrackUtil.commitEvent("AEShareChannelsUpdated", new Properties());
        }
        ShareCacheService.getInstance().put("share_channel_cache_key", JSON.toJSONString(f50672b));
    }
}
