package sf0;

import android.content.Context;
import android.os.Build;
import android.telephony.SubscriptionManager;
import androidx.core.content.ContextCompat;
import fh0.AbstractC14498a;
import hh0.AbstractC15131a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import p212f9.C14456a;
import ru.mail.libverify.p582o0.AbstractC21229m;
import sf0.C21530b;

/* renamed from: sf0.d */
/* loaded from: classes6.dex */
public final class C21532d implements InterfaceC21531c {

    /* renamed from: a */
    public final Context f63823a;

    public C21532d(Context context) {
        this.f63823a = context;
    }

    /* renamed from: a */
    public static C21530b m69125a(AbstractC14498a abstractC14498a, String str) {
        String str2;
        C21530b.a aVar = new C21530b.a();
        int iMo51024g = abstractC14498a.mo51024g();
        switch (iMo51024g) {
            case 0:
                str2 = "unknown";
                break;
            case 1:
                str2 = "absent";
                break;
            case 2:
                str2 = "pin_required";
                break;
            case 3:
                str2 = "puk_required";
                break;
            case 4:
                str2 = "network_locked";
                break;
            case 5:
                str2 = "ready";
                break;
            case 6:
                str2 = "not_ready";
                break;
            case 7:
                str2 = "perm_disabled";
                break;
            case 8:
                str2 = "card_io_error";
                break;
            default:
                str2 = null;
                break;
        }
        aVar.m69124o(str2);
        aVar.m69115f(iMo51024g == 5);
        if (iMo51024g == 5) {
            aVar.m69123n(abstractC14498a.m51018a());
            aVar.m69112c(abstractC14498a.mo51027j());
            abstractC14498a.mo51031n();
            aVar.m69120k(abstractC14498a.mo51028k());
            aVar.m69121l(abstractC14498a.mo51029l());
            aVar.m69118i(abstractC14498a.mo51022e());
            aVar.m69119j(abstractC14498a.mo51023f());
            aVar.m69116g(abstractC14498a.mo51021d());
            aVar.m69113d(abstractC14498a.mo51033p());
            aVar.m69117h(abstractC14498a.mo51034q());
            aVar.m69111b(Integer.valueOf(abstractC14498a.m51020c()));
            String strMo51026i = abstractC14498a.mo51026i();
            if (strMo51026i != null) {
                aVar.m69122m(strMo51026i.toUpperCase(Locale.ROOT));
            } else {
                aVar.m69122m("");
            }
            aVar.m69114e(abstractC14498a.mo51019b(str));
        }
        return aVar.m69110a();
    }

    @Override // sf0.InterfaceC21531c
    public final C21529a getSimCardData() {
        char c11;
        C21529a c21529a;
        Integer numValueOf;
        AbstractC14498a abstractC14498aM51035a;
        Integer numValueOf2;
        Integer numValueOf3;
        C21530b c21530bM69125a;
        AbstractC14498a abstractC14498aM51035a2;
        AbstractC15131a.m52861j("SimCardReader", "sim card read start");
        String strM68287q = AbstractC21229m.m68287q(this.f63823a);
        if (strM68287q == null) {
            strM68287q = "";
        }
        String str = strM68287q;
        String[] strArr = {"android.permission.READ_PHONE_STATE"};
        char c12 = 0;
        C21530b c21530b = null;
        try {
        } catch (Exception unused) {
            c11 = 0;
            AbstractC15131a.m52859h("Utils", "Failed to check self permission %s", Arrays.toString(strArr));
        }
        if (ContextCompat.m6897a(this.f63823a, strArr[0]) != 0) {
            c11 = 0;
            Object[] objArr = new Object[1];
            objArr[c11] = "android.permission.READ_PHONE_STATE";
            AbstractC15131a.m52863l("SimCardReader", "can't read sim data without %s", objArr);
            if (Build.VERSION.SDK_INT >= 22) {
                SubscriptionManager subscriptionManagerM50893a = C14456a.m50893a(this.f63823a.getSystemService("telephony_subscription_service"));
                numValueOf = subscriptionManagerM50893a != null ? Integer.valueOf(subscriptionManagerM50893a.getActiveSubscriptionInfoCountMax()) : null;
            } else {
                numValueOf = 1;
            }
            C21529a c21529a2 = new C21529a(numValueOf, null, null, CollectionsKt.emptyList());
            c21529a2.m69096q();
            c21529a = c21529a2;
            Object[] objArr2 = new Object[1];
            objArr2[c11] = Boolean.valueOf(c21529a.m69095p());
            AbstractC15131a.m52863l("SimCardReader", "sim card read result %s", objArr2);
            return c21529a;
        }
        AbstractC15131a.m52861j("SimCardReader", "readData started");
        ArrayList arrayList = new ArrayList();
        try {
            try {
                abstractC14498aM51035a = AbstractC14498a.a.m51035a(this.f63823a, null);
            } catch (Exception e11) {
                e = e11;
                c11 = 0;
                numValueOf2 = null;
                numValueOf3 = null;
                Object[] objArr3 = new Object[1];
                objArr3[c11] = e.getMessage();
                AbstractC15131a.m52859h("SimCardReader", "readData failed to read sim card data items", objArr3);
                c21530bM69125a = c21530b;
                c21529a = new C21529a(numValueOf3, numValueOf2, c21530bM69125a, arrayList);
                Object[] objArr22 = new Object[1];
                objArr22[c11] = Boolean.valueOf(c21529a.m69095p());
                AbstractC15131a.m52863l("SimCardReader", "sim card read result %s", objArr22);
                return c21529a;
            }
        } catch (Exception e12) {
            AbstractC15131a.m52859h("SimCardReader", "Failed to getTelephonyManager: ", e12.getMessage());
            abstractC14498aM51035a = null;
        }
        if (abstractC14498aM51035a == null) {
            c11 = 0;
            try {
                throw new IllegalStateException("Can not create telephonyManager");
            } catch (Exception e13) {
                e = e13;
                numValueOf2 = null;
                numValueOf3 = null;
                Object[] objArr32 = new Object[1];
                objArr32[c11] = e.getMessage();
                AbstractC15131a.m52859h("SimCardReader", "readData failed to read sim card data items", objArr32);
                c21530bM69125a = c21530b;
                c21529a = new C21529a(numValueOf3, numValueOf2, c21530bM69125a, arrayList);
                Object[] objArr222 = new Object[1];
                objArr222[c11] = Boolean.valueOf(c21529a.m69095p());
                AbstractC15131a.m52863l("SimCardReader", "sim card read result %s", objArr222);
                return c21529a;
            }
        }
        numValueOf2 = Integer.valueOf(abstractC14498aM51035a.m51025h());
        try {
            int iM51030m = abstractC14498aM51035a.m51030m();
            numValueOf3 = Integer.valueOf(iM51030m);
            try {
                c21530bM69125a = m69125a(abstractC14498aM51035a, str);
                int i11 = 0;
                while (i11 < iM51030m) {
                    try {
                        try {
                            abstractC14498aM51035a2 = AbstractC14498a.a.m51035a(this.f63823a, Integer.valueOf(i11));
                        } catch (Exception e14) {
                            Object[] objArr4 = new Object[1];
                            objArr4[c12] = e14.getMessage();
                            AbstractC15131a.m52859h("SimCardReader", "Failed to getTelephonyManager: ", objArr4);
                            abstractC14498aM51035a2 = null;
                        }
                    } catch (Exception e15) {
                        try {
                            c11 = 0;
                            try {
                                AbstractC15131a.m52859h("SimCardReader", "readData failed to read sim card item", e15.getMessage());
                            } catch (Exception e16) {
                                e = e16;
                                c21530b = c21530bM69125a;
                                Object[] objArr322 = new Object[1];
                                objArr322[c11] = e.getMessage();
                                AbstractC15131a.m52859h("SimCardReader", "readData failed to read sim card data items", objArr322);
                                c21530bM69125a = c21530b;
                                c21529a = new C21529a(numValueOf3, numValueOf2, c21530bM69125a, arrayList);
                                Object[] objArr2222 = new Object[1];
                                objArr2222[c11] = Boolean.valueOf(c21529a.m69095p());
                                AbstractC15131a.m52863l("SimCardReader", "sim card read result %s", objArr2222);
                                return c21529a;
                            }
                        } catch (Exception e17) {
                            e = e17;
                            c11 = 0;
                        }
                    }
                    if (abstractC14498aM51035a2 == null) {
                        throw new IllegalStateException("Can not create telephonyManager");
                    }
                    arrayList.add(m69125a(abstractC14498aM51035a2, str));
                    i11++;
                    c12 = 0;
                }
                c11 = 0;
            } catch (Exception e18) {
                e = e18;
                c11 = 0;
            }
        } catch (Exception e19) {
            e = e19;
            c11 = 0;
            numValueOf3 = null;
        }
        c21529a = new C21529a(numValueOf3, numValueOf2, c21530bM69125a, arrayList);
        Object[] objArr22222 = new Object[1];
        objArr22222[c11] = Boolean.valueOf(c21529a.m69095p());
        AbstractC15131a.m52863l("SimCardReader", "sim card read result %s", objArr22222);
        return c21529a;
    }
}
