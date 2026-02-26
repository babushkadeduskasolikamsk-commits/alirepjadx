package p426n7;

import com.alibaba.fastjson.JSON;

/* renamed from: n7.a */
/* loaded from: classes.dex */
public abstract class AbstractC19397a {
    /* renamed from: a */
    public static void m62157a() {
        JSON.DEFFAULT_DATE_FORMAT = "yyyyMMddHHmmssSSSZ";
    }

    /* renamed from: b */
    public static Object m62158b(String str, Class cls) {
        return JSON.parseObject(str, cls);
    }

    /* renamed from: c */
    public static String m62159c(Object obj) {
        return JSON.toJSONString(obj);
    }
}
