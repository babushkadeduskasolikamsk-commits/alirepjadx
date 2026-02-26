package p551rc;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.Feature;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

/* renamed from: rc.c */
/* loaded from: classes4.dex */
public abstract class AbstractC20727c {
    /* renamed from: a */
    public static Object m66338a(String str, Class cls) {
        try {
            return JSON.parseObject(str, cls);
        } catch (Exception e11) {
            AbstractC20728d.m66351i("JsonUtil", "json can not convert to " + cls.getName(), e11);
            return null;
        }
    }

    /* renamed from: b */
    public static Object m66339b(String str, Type type) {
        try {
            return JSON.parseObject(str, type, new Feature[0]);
        } catch (Exception e11) {
            AbstractC20728d.m66351i("JsonUtil", "json can not convert to " + type.getClass().getName(), e11);
            return null;
        }
    }

    /* renamed from: c */
    public static String m66340c(Object obj) {
        return JSON.toJSONString(obj);
    }

    /* renamed from: d */
    public static String m66341d(List list) {
        return JSON.toJSONString(list);
    }

    /* renamed from: e */
    public static String m66342e(Map map) {
        return JSON.toJSONString(map);
    }
}
