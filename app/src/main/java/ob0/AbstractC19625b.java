package ob0;

import java.lang.reflect.Constructor;
import mtopsdk.common.util.TBSdkLog;

/* renamed from: ob0.b */
/* loaded from: classes3.dex */
public abstract class AbstractC19625b {
    /* renamed from: a */
    public static InterfaceC19624a m62648a(String str, int i11) {
        if (str == null) {
            return null;
        }
        str.getClass();
        switch (str) {
            case "SSR":
                return m62649b("mtopsdk.ssrcore.SsrMtopInitTask");
            case "CUTE":
                return m62649b("qmtopsdk.mtop.global.init.QMtopInitTask");
            case "OPEN":
                return m62649b("mtopsdk.mtop.global.init.OpenMtopInitTask");
            case "INNER":
                return m62649b("mtopsdk.mtop.global.init.InnerMtopInitTask");
            case "PRODUCT":
                return m62649b("mtopsdk.mtop.global.init.ProductMtopInitTask");
            default:
                return i11 == 0 ? m62649b("mtopsdk.mtop.global.init.InnerMtopInitTask") : 1 == i11 ? m62649b("mtopsdk.mtop.global.init.OpenMtopInitTask") : 2 == i11 ? m62649b("mtopsdk.mtop.global.init.ProductMtopInitTask") : 3 == i11 ? m62649b("qmtopsdk.mtop.global.init.QMtopInitTask") : 4 == i11 ? m62649b("mtopsdk.ssrcore.SsrMtopInitTask") : m62649b("mtopsdk.mtop.global.init.InnerMtopInitTask");
        }
    }

    /* renamed from: b */
    public static InterfaceC19624a m62649b(String str) {
        try {
            Constructor<?> declaredConstructor = Class.forName(str).getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            return (InterfaceC19624a) declaredConstructor.newInstance(null);
        } catch (Throwable unused) {
            TBSdkLog.m61546d("mtopsdk.MtopInitTaskFactory", "reflect IMtopInitTask instance error.clazzName=" + str);
            return null;
        }
    }
}
