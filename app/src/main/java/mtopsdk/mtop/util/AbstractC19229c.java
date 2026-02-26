package mtopsdk.mtop.util;

import com.adjust.sdk.Constants;
import com.alibaba.fastjson.JSON;
import mb0.InterfaceC19086a;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;

/* renamed from: mtopsdk.mtop.util.c */
/* loaded from: classes6.dex */
public abstract class AbstractC19229c {
    /* renamed from: a */
    public static Object m61677a(byte[] bArr, Class cls) {
        if (cls == null || bArr == null || bArr.length == 0) {
            TBSdkLog.m61546d("mtopsdk.MtopConvert", "[jsonToOutputDO]outputClass is null or jsonData is blank");
            return null;
        }
        try {
            return JSON.parseObject(new String(bArr, Constants.ENCODING), cls);
        } catch (Throwable th2) {
            TBSdkLog.m61549g("mtopsdk.MtopConvert", "[jsonToOutputDO]invoke JSON.parseObject error ---Class=" + cls.getName(), th2);
            return null;
        }
    }

    /* renamed from: b */
    public static MtopRequest m61678b(Object obj) {
        if (obj == null) {
            return null;
        }
        return ReflectUtil.m61650a(obj);
    }

    /* renamed from: c */
    public static MtopRequest m61679c(InterfaceC19086a interfaceC19086a) {
        if (interfaceC19086a == null) {
            return null;
        }
        return ReflectUtil.m61651b(interfaceC19086a);
    }

    /* renamed from: d */
    public static BaseOutDo m61680d(byte[] bArr, Class cls) {
        if (cls == null || bArr == null || bArr.length == 0) {
            TBSdkLog.m61546d("mtopsdk.MtopConvert", "[jsonToOutputDO]outClass is null or jsonData is blank");
            return null;
        }
        try {
            return (BaseOutDo) JSON.parseObject(new String(bArr, Constants.ENCODING), cls);
        } catch (Throwable th2) {
            TBSdkLog.m61549g("mtopsdk.MtopConvert", "[jsonToOutputDO]invoke JSON.parseObject error ---Class=" + cls.getName(), th2);
            return null;
        }
    }

    /* renamed from: e */
    public static BaseOutDo m61681e(MtopResponse mtopResponse, Class cls) {
        if (cls != null && mtopResponse != null) {
            return m61680d(mtopResponse.getBytedata(), cls);
        }
        TBSdkLog.m61546d("mtopsdk.MtopConvert", "outClass is null or response is null");
        return null;
    }
}
