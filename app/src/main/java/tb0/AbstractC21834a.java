package tb0;

import ab0.C0172a;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.taobao.orange.OConstant;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.intf.Mtop;
import nb0.C19418a;
import nb0.C19421d;
import sb0.InterfaceC21504a;
import ya0.AbstractC23171c;

/* renamed from: tb0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC21834a implements InterfaceC21504a {

    /* renamed from: tb0.a$a */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f64861a;

        static {
            int[] iArr = new int[EnvModeEnum.values().length];
            f64861a = iArr;
            try {
                iArr[EnvModeEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f64861a[EnvModeEnum.PREPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f64861a[EnvModeEnum.TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f64861a[EnvModeEnum.TEST_SANDBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x025a A[Catch: all -> 0x0252, TryCatch #0 {all -> 0x0252, blocks: (B:117:0x027b, B:118:0x0295, B:120:0x029f, B:122:0x02ae, B:124:0x02b4, B:127:0x02c6, B:132:0x02e6, B:134:0x02ec, B:136:0x02f2, B:130:0x02da, B:137:0x0304, B:139:0x030c, B:144:0x032c, B:146:0x0332, B:148:0x0338, B:142:0x0320, B:149:0x034c, B:102:0x024c, B:107:0x025a, B:109:0x0260, B:111:0x0264, B:113:0x0270, B:115:0x0275), top: B:153:0x024c }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0212  */
    @Override // sb0.InterfaceC21504a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public yb0.C23175a mo69020a(ab0.C0172a r24) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 859
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tb0.AbstractC21834a.mo69020a(ab0.a):yb0.a");
    }

    /* renamed from: b */
    public void m69771b(Mtop mtop, Map map) {
        if (C19421d.m62241o().m62247F()) {
            for (Map.Entry entry : mtop.m61607h().m62234a().entrySet()) {
                try {
                    String str = (String) entry.getKey();
                    if (AbstractC23171c.m73458e(str) && str.startsWith("mtopsdk.")) {
                        map.put(str.substring(8), (String) entry.getValue());
                    }
                } catch (Exception unused) {
                    TBSdkLog.m61546d("mtopsdk.AbstractNetworkConverter", "[addMtopSdkProperty]get mtopsdk properties error,key=" + ((String) entry.getKey()) + ",value=" + ((String) entry.getValue()));
                }
            }
        }
    }

    /* renamed from: c */
    public String m69772c(C0172a c0172a, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(64);
        try {
            C19418a c19418aM61607h = c0172a.f429a.m61607h();
            MtopNetworkProp mtopNetworkProp = c0172a.f432d;
            mtopNetworkProp.envMode = c19418aM61607h.f56978c;
            sb2.append(mtopNetworkProp.protocol.getProtocol());
            String strM69774e = m69774e(c0172a);
            if (AbstractC23171c.m73458e(strM69774e)) {
                sb2.append(strM69774e);
            } else {
                sb2.append(c19418aM61607h.f56975L.m62235a(c0172a.f432d.envMode));
            }
            sb2.append("/");
            sb2.append(c19418aM61607h.f56979d.getEntrance());
            sb2.append("/");
            sb2.append(str);
            sb2.append("/");
            sb2.append(str2);
            sb2.append("/");
        } catch (Exception e11) {
            TBSdkLog.m61548f("mtopsdk.AbstractNetworkConverter", c0172a.f436h, "[buildBaseUrl] build mtop baseUrl error.", e11);
        }
        return sb2.toString();
    }

    /* renamed from: d */
    public Map m69773d(Map map, Map map2, boolean z11) throws UnsupportedEncodingException {
        Map mapMo69775f = mo69775f();
        if (mapMo69775f == null) {
            TBSdkLog.m61546d("mtopsdk.AbstractNetworkConverter", "[buildRequestHeaders]headerConversionMap is null,buildRequestHeaders error.");
            return map2;
        }
        HashMap map3 = new HashMap(64);
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                String str = (String) entry.getKey();
                String strEncode = (String) entry.getValue();
                if (z11) {
                    if (strEncode != null) {
                        try {
                            strEncode = URLEncoder.encode(strEncode, OConstant.UTF_8);
                        } catch (Exception unused) {
                            TBSdkLog.m61546d("mtopsdk.AbstractNetworkConverter", "[buildRequestHeaders]urlEncode " + str + "=" + strEncode + "error");
                        }
                    } else {
                        strEncode = null;
                    }
                }
                map3.put(str, strEncode);
            }
        }
        for (Map.Entry entry2 : mapMo69775f.entrySet()) {
            String str2 = (String) entry2.getKey();
            String str3 = (String) map.remove(entry2.getValue());
            if (str3 != null) {
                try {
                    map3.put(str2, URLEncoder.encode(str3, OConstant.UTF_8));
                } catch (Exception unused2) {
                    TBSdkLog.m61546d("mtopsdk.AbstractNetworkConverter", "[buildRequestHeaders]urlEncode " + str2 + "=" + str3 + "error");
                }
            }
        }
        String str4 = (String) map.remove("lng");
        String str5 = (String) map.remove(AddressConverterKt.EXTRA_LATITUDE);
        if (str4 != null && str5 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str4);
            sb2.append(",");
            sb2.append(str5);
            try {
                map3.put("x-location", URLEncoder.encode(sb2.toString(), OConstant.UTF_8));
            } catch (Exception unused3) {
                TBSdkLog.m61546d("mtopsdk.AbstractNetworkConverter", "[buildRequestHeaders]urlEncode x-location=" + sb2.toString() + "error");
            }
        }
        return map3;
    }

    /* renamed from: e */
    public final String m69774e(C0172a c0172a) {
        MtopNetworkProp mtopNetworkProp = c0172a.f432d;
        if (AbstractC23171c.m73458e(mtopNetworkProp.customDomain)) {
            return mtopNetworkProp.customDomain;
        }
        int i11 = a.f64861a[mtopNetworkProp.envMode.ordinal()];
        if (i11 == 1) {
            if (AbstractC23171c.m73458e(mtopNetworkProp.customOnlineDomain)) {
                return mtopNetworkProp.customOnlineDomain;
            }
            return null;
        }
        if (i11 == 2) {
            if (AbstractC23171c.m73458e(mtopNetworkProp.customPreDomain)) {
                return mtopNetworkProp.customPreDomain;
            }
            return null;
        }
        if (i11 == 3 && AbstractC23171c.m73458e(mtopNetworkProp.customDailyDomain)) {
            return mtopNetworkProp.customDailyDomain;
        }
        return null;
    }

    /* renamed from: f */
    public abstract Map mo69775f();
}
