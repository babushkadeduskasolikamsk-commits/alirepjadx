package p025av;

import bv.AbstractC3455a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import p027b.C3124a;
import p027b.C3125b;

/* renamed from: av.f */
/* loaded from: classes4.dex */
public abstract class AbstractC3096f {

    /* renamed from: a */
    public static List f11278a;

    static {
        ArrayList arrayList = new ArrayList();
        f11278a = arrayList;
        arrayList.add(new C3102l());
        f11278a.add(new C3094d());
        f11278a.add(new C3093c());
        f11278a.add(new C3098h());
        f11278a.add(new C3092b());
        f11278a.add(new C3091a());
        f11278a.add(new C3097g());
    }

    /* renamed from: a */
    public static String m14457a(Object obj) {
        if (obj == null) {
            return null;
        }
        Object objM14458b = m14458b(obj);
        if (AbstractC3455a.m15352b(objM14458b.getClass())) {
            return C3125b.m14560d(objM14458b.toString());
        }
        if (Collection.class.isAssignableFrom(objM14458b.getClass())) {
            return new C3124a((Collection) objM14458b).toString();
        }
        if (Map.class.isAssignableFrom(objM14458b.getClass())) {
            return new C3125b((Map) objM14458b).toString();
        }
        throw new IllegalArgumentException("Unsupported Class : " + objM14458b.getClass());
    }

    /* renamed from: b */
    public static Object m14458b(Object obj) {
        Object objMo14451a;
        if (obj == null) {
            return null;
        }
        for (InterfaceC3100j interfaceC3100j : f11278a) {
            if (interfaceC3100j.mo14452a((Class) obj.getClass()) && (objMo14451a = interfaceC3100j.mo14451a(obj)) != null) {
                return objMo14451a;
            }
        }
        throw new IllegalArgumentException("Unsupported Class : " + obj.getClass());
    }
}
