package com.alibaba.aliexpress.gundam.ocean.mtop;

import com.alibaba.aliexpress.gundam.ocean.netscene.C4074b;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.util.ReflectUtil;
import p385l7.AbstractC18883b;

/* renamed from: com.alibaba.aliexpress.gundam.ocean.mtop.e */
/* loaded from: classes.dex */
public final class C4070e {

    /* renamed from: a */
    public static final a f13884a = new a(null);

    /* renamed from: b */
    public static String f13885b = "Network.MtopRequestParser";

    /* renamed from: com.alibaba.aliexpress.gundam.ocean.mtop.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    public final void m17105a(boolean z11, String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("request id: ");
        sb2.append(str);
        if (z11) {
            sb2.append(" request data ");
            sb2.append(str2);
        }
        AbstractC8190i.m30867e(f13885b, sb2.toString(), new Object[0]);
    }

    /* renamed from: b */
    public final MtopRequest m17106b(GdmOceanNetScene netScene, boolean z11) {
        Intrinsics.checkNotNullParameter(netScene, "netScene");
        MtopRequest mtopRequest = new MtopRequest();
        mtopRequest.setApiName(netScene.getMtopApiName());
        mtopRequest.setVersion(netScene.getMtopApiVersion());
        mtopRequest.setNeedSession(netScene.needToken());
        mtopRequest.setNeedEcode(false);
        C4074b c4074b = netScene.f13900rr;
        if ((c4074b != null ? c4074b.f13893a : null) != null) {
            Map<String, String> mapM17132b = c4074b.f13893a.m17132b();
            try {
                String strConvertMapToDataStr = ReflectUtil.convertMapToDataStr(mapM17132b);
                mtopRequest.setData(strConvertMapToDataStr);
                mtopRequest.dataParams = mapM17132b;
                String logReqId = netScene.getLogReqId();
                Intrinsics.checkNotNullExpressionValue(logReqId, "getLogReqId(...)");
                Intrinsics.checkNotNull(strConvertMapToDataStr);
                m17105a(z11, logReqId, strConvertMapToDataStr);
            } catch (Exception e11) {
                AbstractC8190i.m30866d(f13885b, e11, new Object[0]);
            }
            if (z11) {
                AbstractC18883b.m60713b(netScene.getMtopApiName(), mapM17132b);
            } else {
                AbstractC18883b.m60712a(netScene.getMtopApiName());
            }
        }
        return mtopRequest;
    }
}
