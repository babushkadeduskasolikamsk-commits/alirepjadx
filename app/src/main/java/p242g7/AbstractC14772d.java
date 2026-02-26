package p242g7;

import android.os.Build;
import com.alibaba.aliexpress.gundam.ocean.AbstractC4064f;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.NetWorkUtil;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import p035b7.C3317h;

/* renamed from: g7.d */
/* loaded from: classes.dex */
public abstract class AbstractC14772d {

    /* renamed from: a */
    public static final String f43676a = "d";

    /* renamed from: b */
    public static HashSet f43677b;

    static {
        HashSet hashSet = new HashSet();
        f43677b = hashSet;
        hashSet.add("order.placeOrder");
        f43677b.add("order.placeOrder_coin");
        f43677b.add("mtop.aer.order.place");
    }

    /* renamed from: a */
    public static void m51937a(String str, C3317h.a aVar) {
        Iterator it = f43677b.iterator();
        while (it.hasNext()) {
            if (str.contains((String) it.next())) {
                aVar.m15034b("sit", m51938b());
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* renamed from: b */
    public static String m51938b() {
        String strM17068k;
        String strM30840s;
        String strM51924b;
        String strM51924b2;
        String str;
        String strM30800e;
        String strM30839r;
        String str2;
        String strM51924b3;
        String language;
        String str3;
        String strM17069l;
        String str4 = "";
        try {
            strM17068k = AbstractC4064f.m17068k(AbstractC8160a.m30717b());
            try {
                strM30840s = AbstractC8182a.m30840s(AbstractC8160a.m30717b());
                try {
                    strM51924b = AbstractC14769a.m51924b(Build.BRAND);
                } catch (Exception e11) {
                    e = e11;
                    strM51924b = "";
                    strM51924b2 = strM51924b;
                    str = strM51924b2;
                    strM30800e = str;
                    strM30839r = strM30800e;
                    str2 = strM30839r;
                    strM51924b3 = str2;
                    language = strM51924b3;
                    str3 = language;
                    strM17069l = str3;
                    AbstractC8190i.m30866d(f43676a, e, new Object[0]);
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(strM17068k);
                    stringBuffer.append("|");
                    stringBuffer.append(strM30840s);
                    stringBuffer.append("|");
                    stringBuffer.append(strM51924b);
                    stringBuffer.append("|");
                    stringBuffer.append(strM51924b2);
                    stringBuffer.append("|");
                    stringBuffer.append(str);
                    stringBuffer.append("|");
                    stringBuffer.append(strM30800e);
                    stringBuffer.append("|");
                    stringBuffer.append(strM30839r);
                    stringBuffer.append("|");
                    stringBuffer.append(str2);
                    stringBuffer.append("|");
                    stringBuffer.append(strM51924b3);
                    stringBuffer.append("|");
                    stringBuffer.append(language);
                    stringBuffer.append("|");
                    stringBuffer.append(str3);
                    stringBuffer.append("|");
                    stringBuffer.append(strM17069l);
                    stringBuffer.append("|");
                    stringBuffer.append(str4);
                    return stringBuffer.toString();
                }
            } catch (Exception e12) {
                e = e12;
                strM30840s = "";
                strM51924b = strM30840s;
                strM51924b2 = strM51924b;
                str = strM51924b2;
                strM30800e = str;
                strM30839r = strM30800e;
                str2 = strM30839r;
                strM51924b3 = str2;
                language = strM51924b3;
                str3 = language;
                strM17069l = str3;
                AbstractC8190i.m30866d(f43676a, e, new Object[0]);
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(strM17068k);
                stringBuffer2.append("|");
                stringBuffer2.append(strM30840s);
                stringBuffer2.append("|");
                stringBuffer2.append(strM51924b);
                stringBuffer2.append("|");
                stringBuffer2.append(strM51924b2);
                stringBuffer2.append("|");
                stringBuffer2.append(str);
                stringBuffer2.append("|");
                stringBuffer2.append(strM30800e);
                stringBuffer2.append("|");
                stringBuffer2.append(strM30839r);
                stringBuffer2.append("|");
                stringBuffer2.append(str2);
                stringBuffer2.append("|");
                stringBuffer2.append(strM51924b3);
                stringBuffer2.append("|");
                stringBuffer2.append(language);
                stringBuffer2.append("|");
                stringBuffer2.append(str3);
                stringBuffer2.append("|");
                stringBuffer2.append(strM17069l);
                stringBuffer2.append("|");
                stringBuffer2.append(str4);
                return stringBuffer2.toString();
            }
        } catch (Exception e13) {
            e = e13;
            strM17068k = "";
            strM30840s = strM17068k;
        }
        try {
            strM51924b2 = AbstractC14769a.m51924b(Build.MODEL);
            try {
                str = Build.VERSION.RELEASE;
                try {
                    strM30800e = NetWorkUtil.m30800e();
                    try {
                        strM30839r = AbstractC8182a.m30839r(AbstractC8160a.m30717b());
                        str2 = "mobile";
                    } catch (Exception e14) {
                        e = e14;
                        strM30839r = "";
                        str2 = strM30839r;
                        strM51924b3 = str2;
                        language = strM51924b3;
                        str3 = language;
                        strM17069l = str3;
                        AbstractC8190i.m30866d(f43676a, e, new Object[0]);
                        StringBuffer stringBuffer22 = new StringBuffer();
                        stringBuffer22.append(strM17068k);
                        stringBuffer22.append("|");
                        stringBuffer22.append(strM30840s);
                        stringBuffer22.append("|");
                        stringBuffer22.append(strM51924b);
                        stringBuffer22.append("|");
                        stringBuffer22.append(strM51924b2);
                        stringBuffer22.append("|");
                        stringBuffer22.append(str);
                        stringBuffer22.append("|");
                        stringBuffer22.append(strM30800e);
                        stringBuffer22.append("|");
                        stringBuffer22.append(strM30839r);
                        stringBuffer22.append("|");
                        stringBuffer22.append(str2);
                        stringBuffer22.append("|");
                        stringBuffer22.append(strM51924b3);
                        stringBuffer22.append("|");
                        stringBuffer22.append(language);
                        stringBuffer22.append("|");
                        stringBuffer22.append(str3);
                        stringBuffer22.append("|");
                        stringBuffer22.append(strM17069l);
                        stringBuffer22.append("|");
                        stringBuffer22.append(str4);
                        return stringBuffer22.toString();
                    }
                } catch (Exception e15) {
                    e = e15;
                    strM30800e = "";
                    strM30839r = strM30800e;
                    str2 = strM30839r;
                    strM51924b3 = str2;
                    language = strM51924b3;
                    str3 = language;
                    strM17069l = str3;
                    AbstractC8190i.m30866d(f43676a, e, new Object[0]);
                    StringBuffer stringBuffer222 = new StringBuffer();
                    stringBuffer222.append(strM17068k);
                    stringBuffer222.append("|");
                    stringBuffer222.append(strM30840s);
                    stringBuffer222.append("|");
                    stringBuffer222.append(strM51924b);
                    stringBuffer222.append("|");
                    stringBuffer222.append(strM51924b2);
                    stringBuffer222.append("|");
                    stringBuffer222.append(str);
                    stringBuffer222.append("|");
                    stringBuffer222.append(strM30800e);
                    stringBuffer222.append("|");
                    stringBuffer222.append(strM30839r);
                    stringBuffer222.append("|");
                    stringBuffer222.append(str2);
                    stringBuffer222.append("|");
                    stringBuffer222.append(strM51924b3);
                    stringBuffer222.append("|");
                    stringBuffer222.append(language);
                    stringBuffer222.append("|");
                    stringBuffer222.append(str3);
                    stringBuffer222.append("|");
                    stringBuffer222.append(strM17069l);
                    stringBuffer222.append("|");
                    stringBuffer222.append(str4);
                    return stringBuffer222.toString();
                }
            } catch (Exception e16) {
                e = e16;
                str = "";
                strM30800e = str;
                strM30839r = strM30800e;
                str2 = strM30839r;
                strM51924b3 = str2;
                language = strM51924b3;
                str3 = language;
                strM17069l = str3;
                AbstractC8190i.m30866d(f43676a, e, new Object[0]);
                StringBuffer stringBuffer2222 = new StringBuffer();
                stringBuffer2222.append(strM17068k);
                stringBuffer2222.append("|");
                stringBuffer2222.append(strM30840s);
                stringBuffer2222.append("|");
                stringBuffer2222.append(strM51924b);
                stringBuffer2222.append("|");
                stringBuffer2222.append(strM51924b2);
                stringBuffer2222.append("|");
                stringBuffer2222.append(str);
                stringBuffer2222.append("|");
                stringBuffer2222.append(strM30800e);
                stringBuffer2222.append("|");
                stringBuffer2222.append(strM30839r);
                stringBuffer2222.append("|");
                stringBuffer2222.append(str2);
                stringBuffer2222.append("|");
                stringBuffer2222.append(strM51924b3);
                stringBuffer2222.append("|");
                stringBuffer2222.append(language);
                stringBuffer2222.append("|");
                stringBuffer2222.append(str3);
                stringBuffer2222.append("|");
                stringBuffer2222.append(strM17069l);
                stringBuffer2222.append("|");
                stringBuffer2222.append(str4);
                return stringBuffer2222.toString();
            }
            try {
                strM51924b3 = AbstractC14769a.m51924b(AbstractC8182a.m30829h());
                try {
                    language = Locale.getDefault().getLanguage();
                    try {
                        str3 = AbstractC8182a.m30828g(AbstractC8160a.m30717b()) + "x" + AbstractC8182a.m30826e(AbstractC8160a.m30717b());
                        try {
                            strM17069l = AbstractC4064f.m17069l(AbstractC8160a.m30717b());
                        } catch (Exception e17) {
                            e = e17;
                            strM17069l = "";
                        }
                    } catch (Exception e18) {
                        e = e18;
                        str3 = "";
                        strM17069l = str3;
                        AbstractC8190i.m30866d(f43676a, e, new Object[0]);
                        StringBuffer stringBuffer22222 = new StringBuffer();
                        stringBuffer22222.append(strM17068k);
                        stringBuffer22222.append("|");
                        stringBuffer22222.append(strM30840s);
                        stringBuffer22222.append("|");
                        stringBuffer22222.append(strM51924b);
                        stringBuffer22222.append("|");
                        stringBuffer22222.append(strM51924b2);
                        stringBuffer22222.append("|");
                        stringBuffer22222.append(str);
                        stringBuffer22222.append("|");
                        stringBuffer22222.append(strM30800e);
                        stringBuffer22222.append("|");
                        stringBuffer22222.append(strM30839r);
                        stringBuffer22222.append("|");
                        stringBuffer22222.append(str2);
                        stringBuffer22222.append("|");
                        stringBuffer22222.append(strM51924b3);
                        stringBuffer22222.append("|");
                        stringBuffer22222.append(language);
                        stringBuffer22222.append("|");
                        stringBuffer22222.append(str3);
                        stringBuffer22222.append("|");
                        stringBuffer22222.append(strM17069l);
                        stringBuffer22222.append("|");
                        stringBuffer22222.append(str4);
                        return stringBuffer22222.toString();
                    }
                } catch (Exception e19) {
                    e = e19;
                    language = "";
                    str3 = language;
                    strM17069l = str3;
                    AbstractC8190i.m30866d(f43676a, e, new Object[0]);
                    StringBuffer stringBuffer222222 = new StringBuffer();
                    stringBuffer222222.append(strM17068k);
                    stringBuffer222222.append("|");
                    stringBuffer222222.append(strM30840s);
                    stringBuffer222222.append("|");
                    stringBuffer222222.append(strM51924b);
                    stringBuffer222222.append("|");
                    stringBuffer222222.append(strM51924b2);
                    stringBuffer222222.append("|");
                    stringBuffer222222.append(str);
                    stringBuffer222222.append("|");
                    stringBuffer222222.append(strM30800e);
                    stringBuffer222222.append("|");
                    stringBuffer222222.append(strM30839r);
                    stringBuffer222222.append("|");
                    stringBuffer222222.append(str2);
                    stringBuffer222222.append("|");
                    stringBuffer222222.append(strM51924b3);
                    stringBuffer222222.append("|");
                    stringBuffer222222.append(language);
                    stringBuffer222222.append("|");
                    stringBuffer222222.append(str3);
                    stringBuffer222222.append("|");
                    stringBuffer222222.append(strM17069l);
                    stringBuffer222222.append("|");
                    stringBuffer222222.append(str4);
                    return stringBuffer222222.toString();
                }
            } catch (Exception e21) {
                e = e21;
                strM51924b3 = "";
                language = strM51924b3;
                str3 = language;
                strM17069l = str3;
                AbstractC8190i.m30866d(f43676a, e, new Object[0]);
                StringBuffer stringBuffer2222222 = new StringBuffer();
                stringBuffer2222222.append(strM17068k);
                stringBuffer2222222.append("|");
                stringBuffer2222222.append(strM30840s);
                stringBuffer2222222.append("|");
                stringBuffer2222222.append(strM51924b);
                stringBuffer2222222.append("|");
                stringBuffer2222222.append(strM51924b2);
                stringBuffer2222222.append("|");
                stringBuffer2222222.append(str);
                stringBuffer2222222.append("|");
                stringBuffer2222222.append(strM30800e);
                stringBuffer2222222.append("|");
                stringBuffer2222222.append(strM30839r);
                stringBuffer2222222.append("|");
                stringBuffer2222222.append(str2);
                stringBuffer2222222.append("|");
                stringBuffer2222222.append(strM51924b3);
                stringBuffer2222222.append("|");
                stringBuffer2222222.append(language);
                stringBuffer2222222.append("|");
                stringBuffer2222222.append(str3);
                stringBuffer2222222.append("|");
                stringBuffer2222222.append(strM17069l);
                stringBuffer2222222.append("|");
                stringBuffer2222222.append(str4);
                return stringBuffer2222222.toString();
            }
            try {
                str4 = "" + AbstractC4064f.m17067j();
            } catch (Exception e22) {
                e = e22;
                AbstractC8190i.m30866d(f43676a, e, new Object[0]);
                StringBuffer stringBuffer22222222 = new StringBuffer();
                stringBuffer22222222.append(strM17068k);
                stringBuffer22222222.append("|");
                stringBuffer22222222.append(strM30840s);
                stringBuffer22222222.append("|");
                stringBuffer22222222.append(strM51924b);
                stringBuffer22222222.append("|");
                stringBuffer22222222.append(strM51924b2);
                stringBuffer22222222.append("|");
                stringBuffer22222222.append(str);
                stringBuffer22222222.append("|");
                stringBuffer22222222.append(strM30800e);
                stringBuffer22222222.append("|");
                stringBuffer22222222.append(strM30839r);
                stringBuffer22222222.append("|");
                stringBuffer22222222.append(str2);
                stringBuffer22222222.append("|");
                stringBuffer22222222.append(strM51924b3);
                stringBuffer22222222.append("|");
                stringBuffer22222222.append(language);
                stringBuffer22222222.append("|");
                stringBuffer22222222.append(str3);
                stringBuffer22222222.append("|");
                stringBuffer22222222.append(strM17069l);
                stringBuffer22222222.append("|");
                stringBuffer22222222.append(str4);
                return stringBuffer22222222.toString();
            }
        } catch (Exception e23) {
            e = e23;
            strM51924b2 = "";
            str = strM51924b2;
            strM30800e = str;
            strM30839r = strM30800e;
            str2 = strM30839r;
            strM51924b3 = str2;
            language = strM51924b3;
            str3 = language;
            strM17069l = str3;
            AbstractC8190i.m30866d(f43676a, e, new Object[0]);
            StringBuffer stringBuffer222222222 = new StringBuffer();
            stringBuffer222222222.append(strM17068k);
            stringBuffer222222222.append("|");
            stringBuffer222222222.append(strM30840s);
            stringBuffer222222222.append("|");
            stringBuffer222222222.append(strM51924b);
            stringBuffer222222222.append("|");
            stringBuffer222222222.append(strM51924b2);
            stringBuffer222222222.append("|");
            stringBuffer222222222.append(str);
            stringBuffer222222222.append("|");
            stringBuffer222222222.append(strM30800e);
            stringBuffer222222222.append("|");
            stringBuffer222222222.append(strM30839r);
            stringBuffer222222222.append("|");
            stringBuffer222222222.append(str2);
            stringBuffer222222222.append("|");
            stringBuffer222222222.append(strM51924b3);
            stringBuffer222222222.append("|");
            stringBuffer222222222.append(language);
            stringBuffer222222222.append("|");
            stringBuffer222222222.append(str3);
            stringBuffer222222222.append("|");
            stringBuffer222222222.append(strM17069l);
            stringBuffer222222222.append("|");
            stringBuffer222222222.append(str4);
            return stringBuffer222222222.toString();
        }
        StringBuffer stringBuffer2222222222 = new StringBuffer();
        stringBuffer2222222222.append(strM17068k);
        stringBuffer2222222222.append("|");
        stringBuffer2222222222.append(strM30840s);
        stringBuffer2222222222.append("|");
        stringBuffer2222222222.append(strM51924b);
        stringBuffer2222222222.append("|");
        stringBuffer2222222222.append(strM51924b2);
        stringBuffer2222222222.append("|");
        stringBuffer2222222222.append(str);
        stringBuffer2222222222.append("|");
        stringBuffer2222222222.append(strM30800e);
        stringBuffer2222222222.append("|");
        stringBuffer2222222222.append(strM30839r);
        stringBuffer2222222222.append("|");
        stringBuffer2222222222.append(str2);
        stringBuffer2222222222.append("|");
        stringBuffer2222222222.append(strM51924b3);
        stringBuffer2222222222.append("|");
        stringBuffer2222222222.append(language);
        stringBuffer2222222222.append("|");
        stringBuffer2222222222.append(str3);
        stringBuffer2222222222.append("|");
        stringBuffer2222222222.append(strM17069l);
        stringBuffer2222222222.append("|");
        stringBuffer2222222222.append(str4);
        return stringBuffer2222222222.toString();
    }
}
