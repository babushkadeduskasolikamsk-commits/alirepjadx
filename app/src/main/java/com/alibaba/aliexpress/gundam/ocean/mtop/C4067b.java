package com.alibaba.aliexpress.gundam.ocean.mtop;

import anet.channel.AbstractC3018e;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.GdmHttpItemCache;
import com.alibaba.aliexpress.gundam.ocean.GdmNetworkProtocol;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.HashMap;
import java.util.Map;
import p035b7.C3314e;
import p035b7.C3317h;
import p210f7.C14450a;
import p242g7.AbstractC14769a;

/* renamed from: com.alibaba.aliexpress.gundam.ocean.mtop.b */
/* loaded from: classes.dex */
public class C4067b {

    /* renamed from: b */
    public static C4067b f13880b;

    /* renamed from: a */
    public HashMap f13881a = new HashMap();

    /* renamed from: c */
    public static synchronized C4067b m17097c() {
        try {
            if (f13880b == null) {
                f13880b = new C4067b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f13880b;
    }

    /* renamed from: a */
    public Map m17098a(GdmOceanNetScene gdmOceanNetScene) {
        HashMap map = new HashMap();
        if (GdmNetConfig.m16987v().m17015w() != null) {
            GdmNetConfig.m16987v().m17015w().mo479a(map);
            C3317h extraHeaders = gdmOceanNetScene.getExtraHeaders();
            if (extraHeaders != null) {
                try {
                    for (String str : extraHeaders.m15030d()) {
                        map.put(str, extraHeaders.m15028a(str));
                    }
                } catch (Exception e11) {
                    AbstractC8190i.m30866d("Network.mtop", e11, new Object[0]);
                }
            }
        }
        if (AbstractC8160a.m30716a() != null) {
            map.put("dia", AbstractC8160a.m30716a());
        }
        return map;
    }

    /* renamed from: b */
    public String m17099b(String str, String str2) {
        try {
            C3317h.a aVar = new C3317h.a();
            AbstractC14769a.m51923a(AbstractC3018e.m14179c(), str2, GdmNetworkProtocol.mtop, aVar);
            C3314e.b bVarM50872b = C14450a.m50870c().m50872b();
            if (bVarM50872b != null) {
                bVarM50872b.mo15022a(null, null, aVar);
            }
            AbstractC14769a.m51926d(AbstractC8160a.m30717b(), str, aVar);
            aVar.m15034b("rts", GdmHttpItemCache.m17049c());
            return aVar.m15036d().toString();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("NetworkHeader", e11, new Object[0]);
            return "";
        }
    }
}
