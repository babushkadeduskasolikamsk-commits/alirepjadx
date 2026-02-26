package com.aliexpress.common.util;

import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.common.apibase.pojo.Amount;
import com.aliexpress.service.utils.AbstractC8190i;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.taobao.accs.flowcontrol.FlowControl;
import com.taobao.orange.BuildConfig;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'USD' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes4.dex */
public final class CurrencyConstants {
    private static final /* synthetic */ CurrencyConstants[] $VALUES;
    public static final CurrencyConstants ADP;
    public static final CurrencyConstants AED;
    public static final CurrencyConstants AFA;
    public static final CurrencyConstants AFN;
    public static final CurrencyConstants ALL;
    public static final CurrencyConstants AMD;
    public static final CurrencyConstants ANG;
    public static final CurrencyConstants AOA;
    public static final CurrencyConstants AON;
    public static final CurrencyConstants ARS;
    public static final CurrencyConstants ATS;
    public static final CurrencyConstants AUD;
    public static final CurrencyConstants AWG;
    public static final CurrencyConstants AZM;
    public static final CurrencyConstants AZN;
    public static final CurrencyConstants BAM;
    public static final CurrencyConstants BBD;
    public static final CurrencyConstants BDT;
    public static final CurrencyConstants BEF;
    public static final CurrencyConstants BGL;
    public static final CurrencyConstants BGN;
    public static final CurrencyConstants BHD;
    public static final CurrencyConstants BIF;
    public static final CurrencyConstants BMD;
    public static final CurrencyConstants BND;
    public static final CurrencyConstants BOB;
    public static final CurrencyConstants BRL;
    public static final CurrencyConstants BSD;
    public static final CurrencyConstants BTN;
    public static final CurrencyConstants BWP;
    public static final CurrencyConstants BYN;
    public static final CurrencyConstants BYR;
    public static final CurrencyConstants BZD;
    public static final CurrencyConstants CAD;
    public static final CurrencyConstants CDF;
    public static final CurrencyConstants CFP;
    public static final CurrencyConstants CHF;
    public static final CurrencyConstants CLP;
    public static final CurrencyConstants CNY;
    public static final CurrencyConstants COP;
    public static final CurrencyConstants CRC;
    public static final CurrencyConstants CSD;
    public static final CurrencyConstants CSK;
    public static final CurrencyConstants CUC;
    public static final CurrencyConstants CUP;
    public static final CurrencyConstants CVE;
    public static final CurrencyConstants CYP;
    public static final CurrencyConstants CZK;
    public static final CurrencyConstants DEM;
    public static final CurrencyConstants DJF;
    public static final CurrencyConstants DKK;
    public static final CurrencyConstants DOP;
    public static final CurrencyConstants DZD;
    public static final CurrencyConstants ECS;
    public static final CurrencyConstants EEK;
    public static final CurrencyConstants EGP;
    public static final CurrencyConstants ERN;
    public static final CurrencyConstants ESP;
    public static final CurrencyConstants ETB;
    public static final CurrencyConstants EUR;
    public static final CurrencyConstants FIM;
    public static final CurrencyConstants FJD;
    public static final CurrencyConstants FKP;
    public static final CurrencyConstants FRF;
    public static final CurrencyConstants GBP;
    public static final CurrencyConstants GEL;
    public static final CurrencyConstants GHC;
    public static final CurrencyConstants GHS;
    public static final CurrencyConstants GIP;
    public static final CurrencyConstants GMD;
    public static final CurrencyConstants GNF;
    public static final CurrencyConstants GRD;
    public static final CurrencyConstants GTQ;
    public static final CurrencyConstants GYD;
    public static final CurrencyConstants HKD;
    public static final CurrencyConstants HNL;
    public static final CurrencyConstants HRK;
    public static final CurrencyConstants HTG;
    public static final CurrencyConstants HUF;
    public static final CurrencyConstants IDR;
    public static final CurrencyConstants IEP;
    public static final CurrencyConstants ILS;
    public static final CurrencyConstants INR;
    public static final CurrencyConstants IQD;
    public static final CurrencyConstants IRR;
    public static final CurrencyConstants ISK;
    public static final CurrencyConstants ITL;
    public static final CurrencyConstants JMD;
    public static final CurrencyConstants JOD;
    public static final CurrencyConstants JPY;
    public static final CurrencyConstants KES;
    public static final CurrencyConstants KGS;
    public static final CurrencyConstants KHR;
    public static final CurrencyConstants KMF;
    public static final CurrencyConstants KPW;
    public static final CurrencyConstants KRW;
    public static final CurrencyConstants KWD;
    public static final CurrencyConstants KYD;
    public static final CurrencyConstants KZT;
    public static final CurrencyConstants LAK;
    public static final CurrencyConstants LBP;
    public static final CurrencyConstants LKR;
    public static final CurrencyConstants LRD;
    public static final CurrencyConstants LSL;
    public static final CurrencyConstants LTL;
    public static final CurrencyConstants LUF;
    public static final CurrencyConstants LVL;
    public static final CurrencyConstants LYD;
    public static final CurrencyConstants MAD;
    public static final CurrencyConstants MDL;
    public static final CurrencyConstants MGA;
    public static final CurrencyConstants MGF;
    public static final CurrencyConstants MKD;
    public static final CurrencyConstants MMK;
    public static final CurrencyConstants MNT;
    public static final CurrencyConstants MOP;
    public static final CurrencyConstants MRO;
    public static final CurrencyConstants MTL;
    public static final CurrencyConstants MUR;
    public static final CurrencyConstants MVR;
    public static final CurrencyConstants MWK;
    public static final CurrencyConstants MXN;
    public static final CurrencyConstants MXP;
    public static final CurrencyConstants MYR;
    public static final CurrencyConstants MZM;
    public static final CurrencyConstants MZN;
    public static final CurrencyConstants NAD;
    public static final CurrencyConstants NGN;
    public static final CurrencyConstants NIO;
    public static final CurrencyConstants NLG;
    public static final CurrencyConstants NOK;
    public static final CurrencyConstants NPR;
    public static final CurrencyConstants NZD;
    public static final CurrencyConstants OMR;
    public static final CurrencyConstants PAB;
    public static final CurrencyConstants PEN;
    public static final CurrencyConstants PGK;
    public static final CurrencyConstants PHP;
    public static final CurrencyConstants PKR;
    public static final CurrencyConstants PLN;
    public static final CurrencyConstants PLZ;
    public static final CurrencyConstants PTE;
    public static final CurrencyConstants PYG;
    public static final CurrencyConstants QAR;
    public static final CurrencyConstants ROL;
    public static final CurrencyConstants RON;
    public static final CurrencyConstants RSD;
    public static final CurrencyConstants RUB;
    public static final CurrencyConstants RWF;
    public static final CurrencyConstants SAR;
    public static final CurrencyConstants SBD;
    public static final CurrencyConstants SCR;
    public static final CurrencyConstants SDD;
    public static final CurrencyConstants SDG;
    public static final CurrencyConstants SDP;
    public static final CurrencyConstants SEK;
    public static final CurrencyConstants SGD;
    public static final CurrencyConstants SHP;
    public static final CurrencyConstants SIT;
    public static final CurrencyConstants SKK;
    public static final CurrencyConstants SLL;
    public static final CurrencyConstants SOS;
    public static final CurrencyConstants SRD;
    public static final CurrencyConstants SRG;
    public static final CurrencyConstants STD;
    public static final CurrencyConstants SVC;
    public static final CurrencyConstants SYP;
    public static final CurrencyConstants SZL;
    public static final CurrencyConstants THB;
    public static final CurrencyConstants TJS;
    public static final CurrencyConstants TMM;
    public static final CurrencyConstants TMT;
    public static final CurrencyConstants TND;
    public static final CurrencyConstants TOP;
    public static final CurrencyConstants TRL;
    public static final CurrencyConstants TRY;
    public static final CurrencyConstants TTD;
    public static final CurrencyConstants TWD;
    public static final CurrencyConstants TZS;
    public static final CurrencyConstants UAH;
    public static final CurrencyConstants UGS;
    public static final CurrencyConstants UGX;
    public static final CurrencyConstants USD;
    public static final CurrencyConstants UYP;
    public static final CurrencyConstants UYU;
    public static final CurrencyConstants UZS;
    public static final CurrencyConstants VEB;
    public static final CurrencyConstants VEF;
    public static final CurrencyConstants VND;
    public static final CurrencyConstants VUV;
    public static final CurrencyConstants WST;
    public static final CurrencyConstants XAF;
    public static final CurrencyConstants XAG;
    public static final CurrencyConstants XAU;
    public static final CurrencyConstants XCD;
    public static final CurrencyConstants XEU;
    public static final CurrencyConstants XOF;
    public static final CurrencyConstants XPD;
    public static final CurrencyConstants XPF;
    public static final CurrencyConstants XPT;
    public static final CurrencyConstants YER;
    public static final CurrencyConstants YUN;
    public static final CurrencyConstants ZAR;
    public static final CurrencyConstants ZMK;
    public static final CurrencyConstants ZMW;
    public static final CurrencyConstants ZWD;
    public static final CurrencyConstants ZWL;
    private static final Map<String, CurrencyConstants> enumMap;
    private String currencyCode;
    private Locale formatLocale;
    private Boolean hasSpace;
    private int maxDigits;
    private String symbol;
    private Boolean symbolFront;

    private static /* synthetic */ CurrencyConstants[] $values() {
        return new CurrencyConstants[]{USD, EUR, RUB, GBP, BRL, CAD, AUD, INR, UAH, JPY, HKD, MXN, CLP, KRW, SEK, VEB, IDR, KZT, COP, SAR, OMR, QAR, IRR, PHP, AED, EGP, NGN, PKR, MAD, THB, ZAR, MYR, PLN, CHF, SGD, NZD, JMD, ARS, PEN, DKK, LKR, TRY, RON, FJD, CZK, TTD, GHS, MUR, CRC, AMD, JOD, ILS, BGN, BND, NOK, KWD, HRK, ADP, AFA, AFN, ALL, ANG, AOA, AON, ATS, AWG, AZM, AZN, BAM, BBD, BDT, BEF, BGL, BHD, BIF, BMD, BOB, BSD, BTN, BWP, BYR, BZD, CDF, CFP, CNY, CSD, CSK, CUC, CUP, CVE, CYP, DEM, DJF, DOP, DZD, ECS, EEK, ERN, ESP, ETB, FIM, FKP, FRF, GEL, GHC, GIP, GMD, GNF, GRD, GTQ, GYD, HNL, HTG, HUF, IEP, IQD, ISK, ITL, KES, KGS, KHR, KMF, KPW, KYD, LAK, LBP, LRD, LSL, LTL, LUF, LVL, LYD, MDL, MGA, MGF, MKD, MMK, MNT, MOP, MRO, MTL, MVR, MWK, MXP, MZM, MZN, NAD, NIO, NLG, NPR, PAB, PGK, PLZ, PTE, PYG, ROL, RSD, RWF, SBD, SCR, SDD, SDG, SDP, SHP, SIT, SKK, SLL, SOS, SRD, SRG, STD, SVC, SYP, SZL, TJS, TMM, TMT, TND, TOP, TRL, TWD, TZS, UGS, UGX, UYP, UYU, UZS, VEF, VND, VUV, WST, XAF, XAG, XAU, XCD, XEU, XOF, XPD, XPF, XPT, YER, YUN, ZMK, ZMW, ZWD, ZWL, BYN};
    }

    static {
        Boolean bool = Boolean.TRUE;
        Locale locale = Locale.US;
        Boolean bool2 = Boolean.FALSE;
        USD = new CurrencyConstants("USD", 0, "USD", "US $", bool, locale, 2, bool2);
        Locale locale2 = Locale.GERMAN;
        EUR = new CurrencyConstants("EUR", 1, "EUR", "€", bool, locale2, 2, bool);
        Locale locale3 = Locale.FRENCH;
        RUB = new CurrencyConstants("RUB", 2, "RUB", "руб.", bool2, locale3, 2, bool);
        GBP = new CurrencyConstants("GBP", 3, "GBP", "￡", bool, locale, 2, bool2);
        BRL = new CurrencyConstants("BRL", 4, "BRL", "R$", bool, locale2, 2, bool);
        CAD = new CurrencyConstants("CAD", 5, "CAD", "C$", bool, locale, 2, bool);
        AUD = new CurrencyConstants("AUD", 6, "AUD", "AU $", bool, locale, 2, bool2);
        INR = new CurrencyConstants("INR", 7, "INR", "Rs.", bool, locale, 2, bool);
        UAH = new CurrencyConstants("UAH", 8, "UAH", "грн.", bool2, locale3, 2, bool);
        Locale locale4 = Locale.JAPAN;
        JPY = new CurrencyConstants("JPY", 9, "JPY", "¥", bool, locale4, 0, bool);
        HKD = new CurrencyConstants("HKD", 10, "HKD", "HK $", bool, locale, 2, bool2);
        MXN = new CurrencyConstants("MXN", 11, "MXN", "MXN$", bool2, locale, 2, bool2);
        CLP = new CurrencyConstants("CLP", 12, "CLP", "CLP", bool, locale4, 0, bool);
        KRW = new CurrencyConstants("KRW", 13, "KRW", "₩", bool, locale4, 0, bool);
        SEK = new CurrencyConstants("SEK", 14, "SEK", "SEK", bool, locale2, 2, bool);
        VEB = new CurrencyConstants("VEB", 15, "VEB", "Bs.", bool, locale2, 2, bool);
        IDR = new CurrencyConstants("IDR", 16, "IDR", "Rp", bool, locale, 2, bool);
        KZT = new CurrencyConstants("KZT", 17, "KZT", "KZT", bool, locale, 2, bool);
        COP = new CurrencyConstants("COP", 18, "COP", "COP", bool, locale, 0, bool);
        SAR = new CurrencyConstants("SAR", 19, "SAR", "SAR", bool, locale, 2, bool);
        OMR = new CurrencyConstants("OMR", 20, "OMR", "OMR", bool, locale, 3, bool);
        QAR = new CurrencyConstants("QAR", 21, "QAR", "QAR", bool, locale, 2, bool);
        IRR = new CurrencyConstants("IRR", 22, "IRR", "IRR", bool, locale, 0, bool);
        PHP = new CurrencyConstants("PHP", 23, "PHP", "PHP", bool, locale, 2, bool);
        AED = new CurrencyConstants("AED", 24, "AED", "AED", bool, locale, 2, bool);
        EGP = new CurrencyConstants("EGP", 25, "EGP", "EGP", bool, locale, 2, bool);
        NGN = new CurrencyConstants("NGN", 26, "NGN", "NGN", bool, locale, 2, bool);
        PKR = new CurrencyConstants("PKR", 27, "PKR", "PKR", bool, locale, 0, bool);
        MAD = new CurrencyConstants("MAD", 28, "MAD", "MAD", bool, locale, 2, bool);
        THB = new CurrencyConstants("THB", 29, "THB", "THB", bool, locale, 2, bool);
        ZAR = new CurrencyConstants("ZAR", 30, "ZAR", "ZAR", bool, locale, 2, bool);
        MYR = new CurrencyConstants("MYR", 31, "MYR", "MYR", bool, locale, 2, bool);
        PLN = new CurrencyConstants("PLN", 32, "PLN", "PLN", bool, locale, 2, bool);
        CHF = new CurrencyConstants("CHF", 33, "CHF", "CHF", bool, locale, 2, bool);
        SGD = new CurrencyConstants("SGD", 34, "SGD", "SG$", bool, locale, 2, bool);
        NZD = new CurrencyConstants("NZD", 35, "NZD", "NZ$", bool, locale, 2, bool);
        JMD = new CurrencyConstants("JMD", 36, "JMD", "JMD", bool, locale, 2, bool);
        ARS = new CurrencyConstants("ARS", 37, "ARS", "ARS", bool, locale, 2, bool);
        PEN = new CurrencyConstants("PEN", 38, "PEN", "PEN", bool, locale, 2, bool);
        DKK = new CurrencyConstants("DKK", 39, "DKK", "DKK", bool, locale, 2, bool);
        LKR = new CurrencyConstants("LKR", 40, "LKR", "LKR", bool, locale, 2, bool);
        TRY = new CurrencyConstants("TRY", 41, "TRY", "TRY", bool, locale, 2, bool);
        RON = new CurrencyConstants("RON", 42, "RON", "RON", bool, locale, 2, bool);
        FJD = new CurrencyConstants("FJD", 43, "FJD", "FJD", bool, locale, 2, bool);
        CZK = new CurrencyConstants("CZK", 44, "CZK", "CZK", bool, locale, 2, bool);
        TTD = new CurrencyConstants("TTD", 45, "TTD", "TTD", bool, locale, 2, bool);
        GHS = new CurrencyConstants("GHS", 46, "GHS", "GHS", bool, locale, 2, bool);
        MUR = new CurrencyConstants("MUR", 47, "MUR", "MUR", bool, locale, 0, bool);
        CRC = new CurrencyConstants("CRC", 48, "CRC", "CRC", bool, locale, 0, bool);
        AMD = new CurrencyConstants("AMD", 49, "AMD", "AMD", bool, locale, 2, bool);
        JOD = new CurrencyConstants("JOD", 50, "JOD", "JOD", bool, locale, 3, bool);
        ILS = new CurrencyConstants("ILS", 51, "ILS", "₪", bool, locale, 2, bool);
        BGN = new CurrencyConstants("BGN", 52, "BGN", "BGN", bool, locale, 2, bool);
        BND = new CurrencyConstants("BND", 53, "BND", "BND", bool, locale, 2, bool);
        NOK = new CurrencyConstants("NOK", 54, "NOK", "NOK", bool, locale, 2, bool);
        KWD = new CurrencyConstants("KWD", 55, "KWD", "KWD", bool, locale, 3, bool);
        HRK = new CurrencyConstants("HRK", 56, "HRK", "HRK", bool, locale, 2, bool);
        ADP = new CurrencyConstants("ADP", 57, "ADP", "ADP", bool, locale, 0, bool);
        AFA = new CurrencyConstants("AFA", 58, "AFA", "AFA", bool, locale, 2, bool);
        AFN = new CurrencyConstants("AFN", 59, "AFN", "AFN", bool, locale, 0, bool);
        ALL = new CurrencyConstants(FlowControl.SERVICE_ALL, 60, FlowControl.SERVICE_ALL, FlowControl.SERVICE_ALL, bool, locale, 0, bool);
        ANG = new CurrencyConstants("ANG", 61, "ANG", "ANG", bool, locale, 2, bool);
        AOA = new CurrencyConstants("AOA", 62, "AOA", "AOA", bool, locale, 2, bool);
        AON = new CurrencyConstants("AON", 63, "AON", "AON", bool, locale, 2, bool);
        ATS = new CurrencyConstants("ATS", 64, "ATS", "ATS", bool, locale, 2, bool);
        AWG = new CurrencyConstants("AWG", 65, "AWG", "AWG", bool, locale, 2, bool);
        AZM = new CurrencyConstants("AZM", 66, "AZM", "AZM", bool, locale, 2, bool);
        AZN = new CurrencyConstants("AZN", 67, "AZN", "AZN", bool, locale, 2, bool);
        BAM = new CurrencyConstants("BAM", 68, "BAM", "BAM", bool, locale, 2, bool);
        BBD = new CurrencyConstants("BBD", 69, "BBD", "BBD", bool, locale, 2, bool);
        BDT = new CurrencyConstants("BDT", 70, "BDT", "BDT", bool, locale, 2, bool);
        BEF = new CurrencyConstants("BEF", 71, "BEF", "BEF", bool, locale, 2, bool);
        BGL = new CurrencyConstants("BGL", 72, "BGL", "BGL", bool, locale, 2, bool);
        BHD = new CurrencyConstants("BHD", 73, "BHD", "BHD", bool, locale, 3, bool);
        BIF = new CurrencyConstants("BIF", 74, "BIF", "BIF", bool, locale, 0, bool);
        BMD = new CurrencyConstants("BMD", 75, "BMD", "BMD", bool, locale, 2, bool);
        BOB = new CurrencyConstants("BOB", 76, "BOB", "BOB", bool, locale, 2, bool);
        BSD = new CurrencyConstants("BSD", 77, "BSD", "BSD", bool, locale, 2, bool);
        BTN = new CurrencyConstants("BTN", 78, "BTN", "BTN", bool, locale, 2, bool);
        BWP = new CurrencyConstants("BWP", 79, "BWP", "BWP", bool, locale, 2, bool);
        BYR = new CurrencyConstants("BYR", 80, "BYR", "BYR", bool, locale, 0, bool);
        BZD = new CurrencyConstants("BZD", 81, "BZD", "BZD", bool, locale, 2, bool);
        CDF = new CurrencyConstants("CDF", 82, "CDF", "CDF", bool, locale, 2, bool);
        CFP = new CurrencyConstants("CFP", 83, "CFP", "CFPF", bool, locale, 0, bool);
        CNY = new CurrencyConstants("CNY", 84, "CNY", "CN¥", bool, locale, 2, bool);
        CSD = new CurrencyConstants("CSD", 85, "CSD", "CSD", bool, locale, 2, bool);
        CSK = new CurrencyConstants("CSK", 86, "CSK", "CSK", bool, locale, 2, bool);
        CUC = new CurrencyConstants("CUC", 87, "CUC", "CUC", bool, locale, 2, bool);
        CUP = new CurrencyConstants("CUP", 88, "CUP", "CUP", bool, locale, 2, bool);
        CVE = new CurrencyConstants("CVE", 89, "CVE", "CVE", bool, locale, 2, bool);
        CYP = new CurrencyConstants("CYP", 90, "CYP", "CYP", bool, locale, 2, bool);
        DEM = new CurrencyConstants("DEM", 91, "DEM", "DEM", bool, locale, 2, bool);
        DJF = new CurrencyConstants("DJF", 92, "DJF", "DJF", bool, locale, 0, bool);
        DOP = new CurrencyConstants("DOP", 93, "DOP", "DOP", bool, locale, 2, bool);
        DZD = new CurrencyConstants("DZD", 94, "DZD", "DZD", bool, locale, 2, bool);
        ECS = new CurrencyConstants("ECS", 95, "ECS", "ECS", bool, locale, 2, bool);
        EEK = new CurrencyConstants("EEK", 96, "EEK", "EEK", bool, locale, 2, bool);
        ERN = new CurrencyConstants("ERN", 97, "ERN", "ERN", bool, locale, 2, bool);
        ESP = new CurrencyConstants("ESP", 98, "ESP", "ESP", bool, locale, 0, bool);
        ETB = new CurrencyConstants("ETB", 99, "ETB", "ETB", bool, locale, 2, bool);
        FIM = new CurrencyConstants("FIM", 100, "FIM", "FIM", bool, locale, 2, bool);
        FKP = new CurrencyConstants("FKP", 101, "FKP", "FKP", bool, locale, 2, bool);
        FRF = new CurrencyConstants("FRF", 102, "FRF", "FRF", bool, locale, 2, bool);
        GEL = new CurrencyConstants("GEL", 103, "GEL", "GEL", bool, locale, 2, bool);
        GHC = new CurrencyConstants("GHC", 104, "GHC", "GHC", bool, locale, 2, bool);
        GIP = new CurrencyConstants("GIP", 105, "GIP", "GIP", bool, locale, 2, bool);
        GMD = new CurrencyConstants("GMD", 106, "GMD", "GMD", bool, locale, 2, bool);
        GNF = new CurrencyConstants("GNF", 107, "GNF", "GNF", bool, locale, 0, bool);
        GRD = new CurrencyConstants("GRD", 108, "GRD", "GRD", bool, locale, 2, bool);
        GTQ = new CurrencyConstants("GTQ", 109, "GTQ", "GTQ", bool, locale, 2, bool);
        GYD = new CurrencyConstants("GYD", 110, "GYD", "GYD", bool, locale, 0, bool);
        HNL = new CurrencyConstants("HNL", SecExceptionCode.SEC_ERROR_INIT_PLUGIN_LOAD_FAILED, "HNL", "HNL", bool, locale, 2, bool);
        HTG = new CurrencyConstants("HTG", SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, "HTG", "HTG", bool, locale, 2, bool);
        HUF = new CurrencyConstants("HUF", 113, "HUF", "HUF", bool, locale, 2, bool);
        IEP = new CurrencyConstants("IEP", SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED, "IEP", "IEP", bool, locale, 2, bool);
        IQD = new CurrencyConstants("IQD", SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, "IQD", "IQD", bool, locale, 0, bool);
        ISK = new CurrencyConstants("ISK", SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT, "ISK", "ISK", bool, locale, 0, bool);
        ITL = new CurrencyConstants("ITL", SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET, "ITL", "ITL", bool, locale, 0, bool);
        KES = new CurrencyConstants("KES", SecExceptionCode.SEC_ERROR_INIT_INVALID_PARAM, "KES", "KES", bool, locale, 2, bool);
        KGS = new CurrencyConstants("KGS", SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, "KGS", "KGS", bool, locale, 2, bool);
        KHR = new CurrencyConstants("KHR", 120, "KHR", "KHR", bool, locale, 2, bool);
        KMF = new CurrencyConstants("KMF", SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH, "KMF", "KMF", bool, locale, 0, bool);
        KPW = new CurrencyConstants("KPW", SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE, "KPW", "KPW", bool, locale, 0, bool);
        KYD = new CurrencyConstants("KYD", SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, "KYD", "KYD", bool, locale, 2, bool);
        LAK = new CurrencyConstants("LAK", SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA, "LAK", "LAK", bool, locale, 0, bool);
        LBP = new CurrencyConstants("LBP", SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR, "LBP", "LBP", bool, locale, 0, bool);
        LRD = new CurrencyConstants("LRD", SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR, "LRD", "LRD", bool, locale, 2, bool);
        LSL = new CurrencyConstants("LSL", 127, "LSL", "LSL", bool, locale, 2, bool);
        LTL = new CurrencyConstants("LTL", 128, "LTL", "LTL", bool, locale, 2, bool);
        LUF = new CurrencyConstants("LUF", SecExceptionCode.SEC_ERROR_INIT_INDEX_ERROR, "LUF", "LUF", bool, locale, 0, bool);
        LVL = new CurrencyConstants("LVL", 130, "LVL", "LVL", bool, locale, 2, bool);
        LYD = new CurrencyConstants("LYD", SecExceptionCode.SEC_ERROR_INIT_NAME_VERSION_REVERSE_ERROR, "LYD", "LYD", bool, locale, 3, bool);
        MDL = new CurrencyConstants("MDL", SecExceptionCode.SEC_ERROR_INIT_LOAD_CLASS_ERROR, "MDL", "MDL", bool, locale, 2, bool);
        MGA = new CurrencyConstants("MGA", SecExceptionCode.SEC_ERROR_INIT_PACKAGE_EXCEPTION_ERROR, "MGA", "MGA", bool, locale, 0, bool);
        MGF = new CurrencyConstants("MGF", SecExceptionCode.SEC_ERROR_INIT_PACKAGE_NULL_ERROR, "MGF", "MGF", bool, locale, 0, bool);
        MKD = new CurrencyConstants("MKD", SecExceptionCode.SEC_ERROR_INIT_DYNAMIC_UPDATE_ERROR, "MKD", "MKD", bool, locale, 2, bool);
        MMK = new CurrencyConstants("MMK", SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR, "MMK", "MMK", bool, locale, 0, bool);
        MNT = new CurrencyConstants("MNT", SecExceptionCode.SEC_ERROR_INIT_MEET_REVERSE_ERROR, "MNT", "MNT", bool, locale, 0, bool);
        MOP = new CurrencyConstants("MOP", SecExceptionCode.SEC_ERROR_INIT_PLUGIN_CLASS_ERROR, "MOP", "MOP", bool, locale, 2, bool);
        MRO = new CurrencyConstants("MRO", SecExceptionCode.SEC_ERROR_INIT_CLAZZ_NULL_ERROR, "MRO", "MRO", bool, locale, 0, bool);
        MTL = new CurrencyConstants("MTL", SecExceptionCode.SEC_ERROR_INIT_DELAY_REPORT_ERROR, "MTL", "MTL", bool, locale, 2, bool);
        MVR = new CurrencyConstants("MVR", 141, "MVR", "MVR", bool, locale, 2, bool);
        MWK = new CurrencyConstants("MWK", 142, "MWK", "MWK", bool, locale, 2, bool);
        MXP = new CurrencyConstants("MXP", 143, "MXP", "MXP", bool, locale, 2, bool);
        MZM = new CurrencyConstants("MZM", 144, "MZM", "MZM", bool, locale, 2, bool);
        MZN = new CurrencyConstants("MZN", 145, "MZN", "MZN", bool, locale, 2, bool);
        NAD = new CurrencyConstants("NAD", 146, "NAD", "NAD", bool, locale, 2, bool);
        NIO = new CurrencyConstants("NIO", 147, "NIO", "NIO", bool, locale, 2, bool);
        NLG = new CurrencyConstants("NLG", 148, "NLG", "NLG", bool, locale, 2, bool);
        NPR = new CurrencyConstants("NPR", 149, "NPR", "NPR", bool, locale, 2, bool);
        PAB = new CurrencyConstants("PAB", 150, "PAB", "PAB", bool, locale, 2, bool);
        PGK = new CurrencyConstants("PGK", 151, "PGK", "PGK", bool, locale, 2, bool);
        PLZ = new CurrencyConstants("PLZ", ModuleDescriptor.MODULE_VERSION, "PLZ", "PLZ", bool, locale, 2, bool);
        PTE = new CurrencyConstants("PTE", 153, "PTE", "PTE", bool, locale, 2, bool);
        PYG = new CurrencyConstants("PYG", 154, "PYG", "PYG", bool, locale, 0, bool);
        ROL = new CurrencyConstants("ROL", 155, "ROL", "ROL", bool, locale, 2, bool);
        RSD = new CurrencyConstants("RSD", 156, "RSD", "RSD", bool, locale, 0, bool);
        RWF = new CurrencyConstants("RWF", 157, "RWF", "RWF", bool, locale, 0, bool);
        SBD = new CurrencyConstants("SBD", 158, "SBD", "SBD", bool, locale, 2, bool);
        SCR = new CurrencyConstants("SCR", 159, "SCR", "SCR", bool, locale, 2, bool);
        SDD = new CurrencyConstants("SDD", 160, "SDD", "SDD", bool, locale, 2, bool);
        SDG = new CurrencyConstants("SDG", 161, "SDG", "SDG", bool, locale, 2, bool);
        SDP = new CurrencyConstants("SDP", 162, "SDP", "SDP", bool, locale, 2, bool);
        SHP = new CurrencyConstants("SHP", 163, "SHP", "SHP", bool, locale, 2, bool);
        SIT = new CurrencyConstants("SIT", 164, "SIT", "SIT", bool, locale, 2, bool);
        SKK = new CurrencyConstants("SKK", 165, "SKK", "SKK", bool, locale, 2, bool);
        SLL = new CurrencyConstants("SLL", 166, "SLL", "SLL", bool, locale, 0, bool);
        SOS = new CurrencyConstants("SOS", 167, "SOS", "SOS", bool, locale, 0, bool);
        SRD = new CurrencyConstants("SRD", 168, "SRD", "SRD", bool, locale, 2, bool);
        SRG = new CurrencyConstants("SRG", 169, "SRG", "SRG", bool, locale, 2, bool);
        STD = new CurrencyConstants("STD", 170, "STD", "STD", bool, locale, 0, bool);
        SVC = new CurrencyConstants("SVC", 171, "SVC", "SVC", bool, locale, 2, bool);
        SYP = new CurrencyConstants("SYP", 172, "SYP", "SYP", bool, locale, 0, bool);
        SZL = new CurrencyConstants("SZL", 173, "SZL", "SZL", bool, locale, 2, bool);
        TJS = new CurrencyConstants("TJS", 174, "TJS", "TJS", bool, locale, 2, bool);
        TMM = new CurrencyConstants("TMM", 175, "TMM", "TMM", bool, locale, 0, bool);
        TMT = new CurrencyConstants("TMT", 176, "TMT", "TMT", bool, locale, 2, bool);
        TND = new CurrencyConstants("TND", 177, "TND", "TND", bool, locale, 3, bool);
        TOP = new CurrencyConstants("TOP", 178, "TOP", "TOP", bool, locale, 2, bool);
        TRL = new CurrencyConstants("TRL", 179, "TRL", "TRL", bool, locale, 0, bool);
        TWD = new CurrencyConstants("TWD", 180, "TWD", "NT$", bool, locale, 2, bool);
        TZS = new CurrencyConstants("TZS", 181, "TZS", "TZS", bool, locale, 0, bool);
        UGS = new CurrencyConstants("UGS", 182, "UGS", "UGS", bool, locale, 2, bool);
        UGX = new CurrencyConstants("UGX", 183, "UGX", "UGX", bool, locale, 0, bool);
        UYP = new CurrencyConstants("UYP", 184, "UYP", "UYP", bool, locale, 2, bool);
        UYU = new CurrencyConstants("UYU", 185, "UYU", "UYU", bool, locale, 2, bool);
        UZS = new CurrencyConstants("UZS", 186, "UZS", "UZS", bool, locale, 0, bool);
        VEF = new CurrencyConstants("VEF", 187, "VEF", "VEF", bool, locale, 2, bool);
        VND = new CurrencyConstants("VND", 188, "VND", "₫", bool, locale, 0, bool);
        VUV = new CurrencyConstants("VUV", 189, "VUV", "VUV", bool, locale, 0, bool);
        WST = new CurrencyConstants("WST", 190, "WST", "WST", bool, locale, 2, bool);
        XAF = new CurrencyConstants("XAF", 191, "XAF", "FCFA", bool, locale, 0, bool);
        XAG = new CurrencyConstants("XAG", 192, "XAG", "XAG", bool, locale, 2, bool);
        XAU = new CurrencyConstants("XAU", 193, "XAU", "XAU", bool, locale, 2, bool);
        XCD = new CurrencyConstants("XCD", 194, "XCD", "EC$", bool, locale, 2, bool);
        XEU = new CurrencyConstants("XEU", 195, "XEU", "XEU", bool, locale, 2, bool);
        XOF = new CurrencyConstants("XOF", 196, "XOF", "CFA", bool, locale, 0, bool);
        XPD = new CurrencyConstants("XPD", 197, "XPD", "XPD", bool, locale, 2, bool);
        XPF = new CurrencyConstants("XPF", 198, "XPF", "CFPF", bool, locale, 0, bool);
        XPT = new CurrencyConstants("XPT", SecExceptionCode.SEC_ERROR_INIT_UNKNOWN_ERROR, "XPT", "XPT", bool, locale, 2, bool);
        YER = new CurrencyConstants("YER", 200, "YER", "YER", bool, locale, 0, bool);
        YUN = new CurrencyConstants("YUN", 201, "YUN", "YUN", bool, locale, 2, bool);
        ZMK = new CurrencyConstants("ZMK", 202, "ZMK", "ZMK", bool, locale, 0, bool);
        ZMW = new CurrencyConstants("ZMW", 203, "ZMW", "ZMW", bool, locale, 2, bool);
        ZWD = new CurrencyConstants("ZWD", 204, "ZWD", "ZWD", bool, locale, 0, bool);
        ZWL = new CurrencyConstants("ZWL", 205, "ZWL", "ZWL", bool, locale, 2, bool);
        BYN = new CurrencyConstants("BYN", 206, "BYN", "BYN", bool, locale3, 2, bool);
        $VALUES = $values();
        enumMap = new HashMap();
        for (CurrencyConstants currencyConstants : values()) {
            enumMap.put(currencyConstants.getCurrencyCode(), currencyConstants);
        }
    }

    private CurrencyConstants(String str, int i11, String str2, String str3, Boolean bool, Locale locale, int i12, Boolean bool2) {
        this.currencyCode = str2;
        this.symbol = str3;
        this.symbolFront = bool;
        this.formatLocale = locale;
        this.maxDigits = i12;
        this.hasSpace = bool2;
    }

    private static String formatNum(double d11, CurrencyConstants currencyConstants, boolean z11) {
        try {
            NumberFormat numberInstance = NumberFormat.getNumberInstance(currencyConstants.getFormatLocale());
            if (z11 || d11 < 1000.0d) {
                numberInstance.setMaximumFractionDigits(currencyConstants.maxDigits);
                numberInstance.setMinimumFractionDigits(currencyConstants.maxDigits);
            } else {
                numberInstance.setMaximumFractionDigits(0);
                numberInstance.setMinimumFractionDigits(0);
            }
            numberInstance.setRoundingMode(RoundingMode.HALF_UP);
            return numberInstance.format(d11);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            return String.valueOf(d11);
        }
    }

    public static CurrencyConstants getCurrencyConstantsByValue(String str) {
        return enumMap.get(str);
    }

    public static String getCurrencySymbolByCode(String str) {
        Map<String, CurrencyConstants> map = enumMap;
        return map.containsKey(str) ? map.get(str).symbol : str;
    }

    public static String getLocalMonetaryUnitByAmount(Amount amount) {
        return (amount == null || TextUtils.isEmpty(amount.currency)) ? "" : getCurrencyConstantsByValue(amount.currency).symbol;
    }

    public static String getLocalPriceDigits(Amount amount, Amount amount2) {
        return getLocalPriceView(amount, amount2, false);
    }

    public static String getLocalPriceView(Amount amount) {
        return getLocalPriceView(amount, true);
    }

    public static String getLocalPriceViewNullZero(Amount amount) {
        return amount == null ? "0.00" : getLocalPriceView(amount, true);
    }

    private static String getView(Amount amount, boolean z11) {
        return amount == null ? "" : !TextUtils.isEmpty(amount.formatedAmount) ? amount.formatedAmount : getView(amount.currency, amount.value, z11);
    }

    public static boolean isDefined(String str) {
        return enumMap.containsKey(str);
    }

    public static boolean isNotUSDCurrency(String str) {
        return USD.getCurrencyCode().equals(str);
    }

    public static boolean isSpecifiedCurrency(String str, CurrencyConstants currencyConstants) {
        CurrencyConstants currencyConstants2 = enumMap.get(str);
        return currencyConstants2 != null && currencyConstants2 == currencyConstants;
    }

    public static void testCurrencyFormat() {
        HashMap<String, String> map = new HashMap<String, String>() { // from class: com.aliexpress.common.util.CurrencyConstants.1
            {
                put("USD", "US $1,337.34");
                put("HKD", "HK $1,337.34");
                put("AUD", "AU $1,337.34");
                put("GBP", "￡1,337.34");
                put("BRL", "R$ 1.337,34");
                put("CAD", "C$ 1,337.34");
                put("EUR", "€ 1.337,34");
                put("INR", "Rs. 1,337.34");
                put("CNY", "¥ 1,337.34");
                put("JPY", "¥ 1,337");
                put("ARS", "ARS 1,337.34");
                put("CLP", "CLP 1,337");
                put("JOD", "JOD 1,337.344");
                put("KRW", "₩ 1,337");
                put("PEN", "PEN 1,337.34");
                put("SEK", "SEK 1.337,34");
                put("VEB", "Bs. 1.337,34");
                put("IDR", "Rp 1,337.34");
                put("MXN", "1,337.34MXN$");
                put("RUB", "1 337,34 руб.");
                put("UAH", "1 337,34 грн.");
                put("DZD", "1,337 DA");
                put("TRY", "TRY 1,337.34");
                put("KZT", "KZT 1,337.34");
                put("COP", "COP 1,337");
                put("SAR", "SAR 1,337.34");
                put("OMR", "OMR 1,337.344");
                put("QAR", "QAR 1,337.34");
                put("IRR", "IRR 1,337");
                put("PHP", "PHP 1,337.34");
                put("AED", "AED 1,337.34");
                put("EGP", "EGP 1,337.34");
                put("NGN", "NGN 1,337.34");
                put("PKR", "PKR 1,337");
                put("MAD", "MAD 1,337.34");
                put("THB", "THB 1,337.34");
                put("ZAR", "ZAR 1,337.34");
                put("MYR", "MYR 1,337.34");
                put("PLN", "PLN 1,337.34");
                put("SGD", "SG$ 1,337.34");
                put("NZD", "NZ$ 1,337.34");
                put("CHF", "CHF 1,337.34");
                put("JMD", "JMD 1,337.34");
                put("DKK", "DKK 1,337.34");
                put("LKR", "LKR 1,337.34");
                put("RON", "RON 1,337.34");
                put("FJD", "FJD 1,337.34");
                put("CZK", "CZK 1,337.34");
                put("TTD", "TTD 1,337.34");
                put("GHS", "GHS 1,337.34");
                put("MUR", "MUR 1,337");
                put("CRC", "CRC 1,337");
                put("AMD", "AMD 1,337.34");
                put("ILS", "₪ 1,337.34");
                put("BGN", "BGN 1,337.34");
                put("BND", "BND 1,337.34");
                put("NOK", "NOK 1,337.34");
                put("KWD", "KWD 1,337.344");
                put("HRK", "HRK 1,337.34");
                put("ADP", "ADP 1,337");
                put("AFA", "AFA 1,337.34");
                put("AFN", "AFN 1,337");
                put(FlowControl.SERVICE_ALL, "ALL 1,337");
                put("ANG", "ANG 1,337.34");
                put("AOA", "AOA 1,337.34");
                put("AON", "AON 1,337.34");
                put("ATS", "ATS 1,337.34");
                put("AWG", "AWG 1,337.34");
                put("AZM", "AZM 1,337.34");
                put("AZN", "AZN 1,337.34");
                put("BAM", "BAM 1,337.34");
                put("BBD", "BBD 1,337.34");
                put("BDT", "BDT 1,337.34");
                put("BEF", "BEF 1,337.34");
                put("BGL", "BGL 1,337.34");
                put("BHD", "BHD 1,337.344");
                put("BIF", "BIF 1,337");
                put("BMD", "BMD 1,337.34");
                put("BOB", "BOB 1,337.34");
                put("BSD", "BSD 1,337.34");
                put("BTN", "BTN 1,337.34");
                put("BWP", "BWP 1,337.34");
                put("BYR", "BYR 1,337");
                put("BZD", "BZD 1,337.34");
                put("CDF", "CDF 1,337.34");
                put("CNY", "CN¥ 1,337.34");
                put("CSD", "CSD 1,337.34");
                put("CSK", "CSK 1,337.34");
                put("CUC", "CUC 1,337.34");
                put("CUP", "CUP 1,337.34");
                put("CVE", "CVE 1,337.34");
                put("CYP", "CYP 1,337.34");
                put("DEM", "DEM 1,337.34");
                put("DJF", "DJF 1,337");
                put("DOP", "DOP 1,337.34");
                put("DZD", "DZD 1,337.34");
                put("ECS", "ECS 1,337.34");
                put("EEK", "EEK 1,337.34");
                put("ERN", "ERN 1,337.34");
                put("ESP", "ESP 1,337");
                put("ETB", "ETB 1,337.34");
                put("FIM", "FIM 1,337.34");
                put("FKP", "FKP 1,337.34");
                put("FRF", "FRF 1,337.34");
                put("GEL", "GEL 1,337.34");
                put("GHC", "GHC 1,337.34");
                put("GIP", "GIP 1,337.34");
                put("GMD", "GMD 1,337.34");
                put("GNF", "GNF 1,337");
                put("GRD", "GRD 1,337.34");
                put("GTQ", "GTQ 1,337.34");
                put("GYD", "GYD 1,337");
                put("HNL", "HNL 1,337.34");
                put("HTG", "HTG 1,337.34");
                put("HUF", "HUF 1,337.34");
                put("IEP", "IEP 1,337.34");
                put("IQD", "IQD 1,337");
                put("ISK", "ISK 1,337");
                put("ITL", "ITL 1,337");
                put("KES", "KES 1,337.34");
                put("KGS", "KGS 1,337.34");
                put("KHR", "KHR 1,337.34");
                put("KMF", "KMF 1,337");
                put("KPW", "KPW 1,337");
                put("KYD", "KYD 1,337.34");
                put("LAK", "LAK 1,337");
                put("LBP", "LBP 1,337");
                put("LRD", "LRD 1,337.34");
                put("LSL", "LSL 1,337.34");
                put("LTL", "LTL 1,337.34");
                put("LUF", "LUF 1,337");
                put("LVL", "LVL 1,337.34");
                put("LYD", "LYD 1,337.344");
                put("MDL", "MDL 1,337.34");
                put("MGA", "MGA 1,337");
                put("MGF", "MGF 1,337");
                put("MKD", "MKD 1,337.34");
                put("MMK", "MMK 1,337");
                put("MNT", "MNT 1,337");
                put("MOP", "MOP 1,337.34");
                put("MRO", "MRO 1,337");
                put("MTL", "MTL 1,337.34");
                put("MVR", "MVR 1,337.34");
                put("MWK", "MWK 1,337.34");
                put("MXP", "MXP 1,337.34");
                put("MZM", "MZM 1,337.34");
                put("MZN", "MZN 1,337.34");
                put("NAD", "NAD 1,337.34");
                put("NIO", "NIO 1,337.34");
                put("NLG", "NLG 1,337.34");
                put("NPR", "NPR 1,337.34");
                put("PAB", "PAB 1,337.34");
                put("PGK", "PGK 1,337.34");
                put("PLZ", "PLZ 1,337.34");
                put("PTE", "PTE 1,337.34");
                put("PYG", "PYG 1,337");
                put("ROL", "ROL 1,337.34");
                put("RSD", "RSD 1,337");
                put("RWF", "RWF 1,337");
                put("SBD", "SBD 1,337.34");
                put("SCR", "SCR 1,337.34");
                put("SDD", "SDD 1,337.34");
                put("SDG", "SDG 1,337.34");
                put("SDP", "SDP 1,337.34");
                put("SHP", "SHP 1,337.34");
                put("SIT", "SIT 1,337.34");
                put("SKK", "SKK 1,337.34");
                put("SLL", "SLL 1,337");
                put("SOS", "SOS 1,337");
                put("SRD", "SRD 1,337.34");
                put("SRG", "SRG 1,337.34");
                put("STD", "STD 1,337");
                put("SVC", "SVC 1,337.34");
                put("SYP", "SYP 1,337");
                put("SZL", "SZL 1,337.34");
                put("TJS", "TJS 1,337.34");
                put("TMM", "TMM 1,337");
                put("TMT", "TMT 1,337.34");
                put("TND", "TND 1,337.344");
                put("TOP", "TOP 1,337.34");
                put("TRL", "TRL 1,337");
                put("TWD", "NT$ 1,337.34");
                put("TZS", "TZS 1,337");
                put("UGS", "UGS 1,337.34");
                put("UGX", "UGX 1,337");
                put("UYP", "UYP 1,337.34");
                put("UYU", "UYU 1,337.34");
                put("UZS", "UZS 1,337");
                put("VEF", "VEF 1,337.34");
                put("VND", "₫ 1,337");
                put("VUV", "VUV 1,337");
                put("WST", "WST 1,337.34");
                put("XAF", "FCFA 1,337");
                put("XAG", "XAG 1,337.34");
                put("XAU", "XAU 1,337.34");
                put("XCD", "EC$ 1,337.34");
                put("XEU", "XEU 1,337.34");
                put("XOF", "CFA 1,337");
                put("XPD", "XPD 1,337.34");
                put("XPF", "CFPF 1,337");
                put("XPT", "XPT 1,337.34");
                put("YER", "YER 1,337");
                put("YUN", "YUN 1,337.34");
                put("ZMK", "ZMK 1,337");
                put("ZMW", "ZMW 1,337.34");
                put("ZWD", "ZWD 1,337");
                put("ZWL", "ZWL 1,337.34");
                put("BYN", "BYN 1 337,34");
            }
        };
        Amount amount = new Amount();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            amount.currency = key;
            amount.value = 1337.343994140625d;
            String localPriceView = getLocalPriceView(amount);
            if (value != null && !value.equals(localPriceView)) {
                AbstractC8190i.m30863a(BuildConfig.BUILD_TYPE, "Currency local format check error,  currency code: " + key + ", expected: " + value + ", actual: " + localPriceView, new Object[0]);
            }
        }
    }

    public static CurrencyConstants valueOf(String str) {
        return (CurrencyConstants) Enum.valueOf(CurrencyConstants.class, str);
    }

    public static CurrencyConstants[] values() {
        return (CurrencyConstants[]) $VALUES.clone();
    }

    public String getCurrencyCode() {
        return this.currencyCode;
    }

    public Locale getFormatLocale() {
        return this.formatLocale;
    }

    @Deprecated
    public String getLable() {
        return this.symbol;
    }

    public int getMaxDigits() {
        return this.maxDigits;
    }

    public String getSymbol() {
        return this.symbol;
    }

    @Deprecated
    public String getValue() {
        return this.currencyCode;
    }

    public Boolean isHasSpace() {
        return this.hasSpace;
    }

    public Boolean isSymbolFront() {
        return this.symbolFront;
    }

    public static String getLocalPriceDigits(Amount amount) {
        return amount == null ? "" : getLocalPriceView(amount, false);
    }

    public static String getLocalPriceView(String str, double d11) {
        return getView(str, d11, true);
    }

    private static String getLocalPriceView(Amount amount, boolean z11) {
        return getView(amount, z11);
    }

    public static String getLocalPriceView(Amount amount, Amount amount2) {
        return getLocalPriceView(amount, amount2, true);
    }

    private static String getLocalPriceView(Amount amount, Amount amount2, boolean z11) {
        if (amount2 != null && amount != null) {
            CurrencyConstants currencyConstantsByValue = getCurrencyConstantsByValue(amount2.currency);
            CurrencyConstants currencyConstantsByValue2 = getCurrencyConstantsByValue(amount.currency);
            if (currencyConstantsByValue != null && currencyConstantsByValue2 != null) {
                if (currencyConstantsByValue.symbolFront.booleanValue()) {
                    return getView(amount2, z11).trim() + " - " + formatNum(amount.value, currencyConstantsByValue2, z11).trim();
                }
                return formatNum(amount2.value, currencyConstantsByValue, z11).trim() + " - " + getView(amount, z11).trim();
            }
        }
        return "";
    }

    private static String getView(String str, double d11, boolean z11) {
        CurrencyConstants currencyConstantsByValue = getCurrencyConstantsByValue(str);
        String str2 = "";
        if (currencyConstantsByValue == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        String num = formatNum(d11, currencyConstantsByValue, z11);
        if (currencyConstantsByValue.isHasSpace().booleanValue()) {
            str2 = " ";
        }
        if (currencyConstantsByValue.isSymbolFront().booleanValue()) {
            stringBuffer.append(currencyConstantsByValue.getSymbol());
            stringBuffer.append(str2);
            stringBuffer.append(num);
        } else {
            stringBuffer.append(num);
            stringBuffer.append(str2);
            stringBuffer.append(currencyConstantsByValue.getSymbol());
        }
        return stringBuffer.toString();
    }
}
