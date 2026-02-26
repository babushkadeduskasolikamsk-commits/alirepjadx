package p458oe;

import com.aliexpress.aer.core.analytics.aer.event.adjust.AdjustThirdPartyEvent;
import com.aliexpress.aer.install.source.service.InstallSource;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: oe.b */
/* loaded from: classes.dex */
public final class C19640b {

    /* renamed from: a */
    public static final C19640b f57596a = new C19640b();

    /* renamed from: b */
    public static final Map f57597b;

    /* renamed from: c */
    public static final Map f57598c;

    /* renamed from: d */
    public static InstallSource f57599d;

    /* renamed from: oe.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f57600a;

        static {
            int[] iArr = new int[InstallSource.values().length];
            try {
                iArr[InstallSource.GOOGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InstallSource.HUAWEI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f57600a = iArr;
        }
    }

    static {
        AdjustThirdPartyEvent adjustThirdPartyEvent = AdjustThirdPartyEvent.ADD_TO_CART;
        Pair pairM57998to = TuplesKt.m57998to(adjustThirdPartyEvent, "y5mwib");
        AdjustThirdPartyEvent adjustThirdPartyEvent2 = AdjustThirdPartyEvent.PURCHASE;
        Pair pairM57998to2 = TuplesKt.m57998to(adjustThirdPartyEvent2, "4n2g22");
        AdjustThirdPartyEvent adjustThirdPartyEvent3 = AdjustThirdPartyEvent.CONTENT_VIEW;
        Pair pairM57998to3 = TuplesKt.m57998to(adjustThirdPartyEvent3, "h856zw");
        AdjustThirdPartyEvent adjustThirdPartyEvent4 = AdjustThirdPartyEvent.NEW_BUYER;
        Pair pairM57998to4 = TuplesKt.m57998to(adjustThirdPartyEvent4, "aeevsn");
        AdjustThirdPartyEvent adjustThirdPartyEvent5 = AdjustThirdPartyEvent.REGISTRATION;
        Pair pairM57998to5 = TuplesKt.m57998to(adjustThirdPartyEvent5, "c74w45");
        AdjustThirdPartyEvent adjustThirdPartyEvent6 = AdjustThirdPartyEvent.OPEN_APP;
        f57597b = MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, pairM57998to5, TuplesKt.m57998to(adjustThirdPartyEvent6, "ixcdok"));
        f57598c = MapsKt.mapOf(TuplesKt.m57998to(adjustThirdPartyEvent, "s6zdez"), TuplesKt.m57998to(adjustThirdPartyEvent2, "fccuqk"), TuplesKt.m57998to(adjustThirdPartyEvent3, "jm2f05"), TuplesKt.m57998to(adjustThirdPartyEvent4, "y27xj5"), TuplesKt.m57998to(adjustThirdPartyEvent5, "cjpx96"), TuplesKt.m57998to(adjustThirdPartyEvent6, "icnm5f"));
    }

    /* renamed from: a */
    public final InstallSource m62723a() {
        return f57599d;
    }

    /* renamed from: b */
    public final void m62724b(InstallSource installSource) {
        Intrinsics.checkNotNullParameter(installSource, "installSource");
        f57599d = installSource;
    }

    /* renamed from: c */
    public final String m62725c(AdjustThirdPartyEvent adjustThirdPartyEvent) {
        Intrinsics.checkNotNullParameter(adjustThirdPartyEvent, "<this>");
        InstallSource installSource = f57599d;
        int i11 = installSource == null ? -1 : a.f57600a[installSource.ordinal()];
        return i11 != 1 ? i11 != 2 ? (String) f57598c.get(adjustThirdPartyEvent) : (String) f57597b.get(adjustThirdPartyEvent) : (String) f57598c.get(adjustThirdPartyEvent);
    }
}
