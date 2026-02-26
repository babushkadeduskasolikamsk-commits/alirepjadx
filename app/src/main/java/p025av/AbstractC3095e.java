package p025av;

import bv.AbstractC3455a;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import p027b.C3124a;
import p027b.C3125b;

/* renamed from: av.e */
/* loaded from: classes4.dex */
public abstract class AbstractC3095e {

    /* renamed from: a */
    public static List f11277a;

    static {
        ArrayList arrayList = new ArrayList();
        f11277a = arrayList;
        arrayList.add(new C3102l());
        f11277a.add(new C3094d());
        f11277a.add(new C3093c());
        f11277a.add(new C3098h());
        f11277a.add(new C3101k());
        f11277a.add(new C3092b());
        f11277a.add(new C3091a());
        f11277a.add(new C3097g());
    }

    /* renamed from: a */
    public static final Object m14455a(Object obj, Type type) {
        Object objMo14453b;
        for (InterfaceC3099i interfaceC3099i : f11277a) {
            if (interfaceC3099i.mo14452a(AbstractC3455a.m15351a(type)) && (objMo14453b = interfaceC3099i.mo14453b(obj, type)) != null) {
                return objMo14453b;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static final Object m14456b(String str, Type type) {
        if (str == null || str.length() == 0) {
            return null;
        }
        String strTrim = str.trim();
        return (strTrim.startsWith("[") && strTrim.endsWith("]")) ? m14455a(new C3124a(strTrim), type) : (strTrim.startsWith("{") && strTrim.endsWith("}")) ? m14455a(new C3125b(strTrim), type) : m14455a(strTrim, type);
    }
}
