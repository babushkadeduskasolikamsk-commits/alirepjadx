package io.michaelrocks.libphonenumber.android;

import android.content.Context;
import fa0.C14461a;
import ha0.C15076a;
import ha0.C15085j;
import ha0.InterfaceC15084i;
import io.michaelrocks.libphonenumber.android.NumberParseException;
import io.michaelrocks.libphonenumber.android.Phonenumber$PhoneNumber;
import io.michaelrocks.libphonenumber.android.internal.C16847c;
import io.michaelrocks.libphonenumber.android.internal.InterfaceC16846b;
import io.michaelrocks.libphonenumber.android.internal.RegexCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.Typography;

/* loaded from: classes6.dex */
public class PhoneNumberUtil {

    /* renamed from: A */
    public static final String f49199A;

    /* renamed from: B */
    public static final String f49200B;

    /* renamed from: C */
    public static final Pattern f49201C;

    /* renamed from: D */
    public static final String f49202D;

    /* renamed from: E */
    public static final String f49203E;

    /* renamed from: F */
    public static final String f49204F;

    /* renamed from: G */
    public static final String f49205G;

    /* renamed from: H */
    public static final Pattern f49206H;

    /* renamed from: I */
    public static final Pattern f49207I;

    /* renamed from: J */
    public static final Pattern f49208J;

    /* renamed from: K */
    public static final Pattern f49209K;

    /* renamed from: L */
    public static final Pattern f49210L;

    /* renamed from: M */
    public static final Pattern f49211M;

    /* renamed from: i */
    public static final Logger f49212i = Logger.getLogger(PhoneNumberUtil.class.getName());

    /* renamed from: j */
    public static final Map f49213j;

    /* renamed from: k */
    public static final Set f49214k;

    /* renamed from: l */
    public static final Set f49215l;

    /* renamed from: m */
    public static final Map f49216m;

    /* renamed from: n */
    public static final Map f49217n;

    /* renamed from: o */
    public static final Map f49218o;

    /* renamed from: p */
    public static final Map f49219p;

    /* renamed from: q */
    public static final Pattern f49220q;

    /* renamed from: r */
    public static final String f49221r;

    /* renamed from: s */
    public static final Pattern f49222s;

    /* renamed from: t */
    public static final Pattern f49223t;

    /* renamed from: u */
    public static final Pattern f49224u;

    /* renamed from: v */
    public static final Pattern f49225v;

    /* renamed from: w */
    public static final Pattern f49226w;

    /* renamed from: x */
    public static final Pattern f49227x;

    /* renamed from: y */
    public static final Pattern f49228y;

    /* renamed from: z */
    public static final String f49229z;

    /* renamed from: a */
    public final InterfaceC15084i f49230a;

    /* renamed from: b */
    public final C14461a f49231b;

    /* renamed from: c */
    public final Map f49232c;

    /* renamed from: d */
    public final InterfaceC16846b f49233d = C16847c.m55780b();

    /* renamed from: e */
    public final Set f49234e = new HashSet(35);

    /* renamed from: f */
    public final RegexCache f49235f = new RegexCache(100);

    /* renamed from: g */
    public final Set f49236g = new HashSet(320);

    /* renamed from: h */
    public final Set f49237h = new HashSet();

    public enum Leniency {
        POSSIBLE { // from class: io.michaelrocks.libphonenumber.android.PhoneNumberUtil.Leniency.1
            @Override // io.michaelrocks.libphonenumber.android.PhoneNumberUtil.Leniency
            public boolean verify(Phonenumber$PhoneNumber phonenumber$PhoneNumber, CharSequence charSequence, PhoneNumberUtil phoneNumberUtil, PhoneNumberMatcher phoneNumberMatcher) {
                return phoneNumberUtil.m55738F(phonenumber$PhoneNumber);
            }
        },
        VALID { // from class: io.michaelrocks.libphonenumber.android.PhoneNumberUtil.Leniency.2
            @Override // io.michaelrocks.libphonenumber.android.PhoneNumberUtil.Leniency
            public boolean verify(Phonenumber$PhoneNumber phonenumber$PhoneNumber, CharSequence charSequence, PhoneNumberUtil phoneNumberUtil, PhoneNumberMatcher phoneNumberMatcher) {
                if (phoneNumberUtil.m55741I(phonenumber$PhoneNumber) && PhoneNumberMatcher.m55714b(phonenumber$PhoneNumber, charSequence.toString(), phoneNumberUtil)) {
                    return PhoneNumberMatcher.m55715c(phonenumber$PhoneNumber, phoneNumberUtil);
                }
                return false;
            }
        },
        STRICT_GROUPING { // from class: io.michaelrocks.libphonenumber.android.PhoneNumberUtil.Leniency.3

            /* renamed from: io.michaelrocks.libphonenumber.android.PhoneNumberUtil$Leniency$3$a */
            public class a {
                public a() {
                }
            }

            @Override // io.michaelrocks.libphonenumber.android.PhoneNumberUtil.Leniency
            public boolean verify(Phonenumber$PhoneNumber phonenumber$PhoneNumber, CharSequence charSequence, PhoneNumberUtil phoneNumberUtil, PhoneNumberMatcher phoneNumberMatcher) {
                String string = charSequence.toString();
                if (!phoneNumberUtil.m55741I(phonenumber$PhoneNumber) || !PhoneNumberMatcher.m55714b(phonenumber$PhoneNumber, string, phoneNumberUtil) || PhoneNumberMatcher.m55713a(phonenumber$PhoneNumber, string) || !PhoneNumberMatcher.m55715c(phonenumber$PhoneNumber, phoneNumberUtil)) {
                    return false;
                }
                new a();
                throw null;
            }
        },
        EXACT_GROUPING { // from class: io.michaelrocks.libphonenumber.android.PhoneNumberUtil.Leniency.4

            /* renamed from: io.michaelrocks.libphonenumber.android.PhoneNumberUtil$Leniency$4$a */
            public class a {
                public a() {
                }
            }

            @Override // io.michaelrocks.libphonenumber.android.PhoneNumberUtil.Leniency
            public boolean verify(Phonenumber$PhoneNumber phonenumber$PhoneNumber, CharSequence charSequence, PhoneNumberUtil phoneNumberUtil, PhoneNumberMatcher phoneNumberMatcher) {
                String string = charSequence.toString();
                if (!phoneNumberUtil.m55741I(phonenumber$PhoneNumber) || !PhoneNumberMatcher.m55714b(phonenumber$PhoneNumber, string, phoneNumberUtil) || PhoneNumberMatcher.m55713a(phonenumber$PhoneNumber, string) || !PhoneNumberMatcher.m55715c(phonenumber$PhoneNumber, phoneNumberUtil)) {
                    return false;
                }
                new a();
                throw null;
            }
        };

        public abstract boolean verify(Phonenumber$PhoneNumber phonenumber$PhoneNumber, CharSequence charSequence, PhoneNumberUtil phoneNumberUtil, PhoneNumberMatcher phoneNumberMatcher);

        /* synthetic */ Leniency(AbstractC16843c abstractC16843c) {
            this();
        }
    }

    public enum MatchType {
        NOT_A_NUMBER,
        NO_MATCH,
        SHORT_NSN_MATCH,
        NSN_MATCH,
        EXACT_MATCH
    }

    public enum PhoneNumberFormat {
        E164,
        INTERNATIONAL,
        NATIONAL,
        RFC3966
    }

    public enum PhoneNumberType {
        FIXED_LINE,
        MOBILE,
        FIXED_LINE_OR_MOBILE,
        TOLL_FREE,
        PREMIUM_RATE,
        SHARED_COST,
        VOIP,
        PERSONAL_NUMBER,
        PAGER,
        UAN,
        VOICEMAIL,
        UNKNOWN
    }

    public enum ValidationResult {
        IS_POSSIBLE,
        IS_POSSIBLE_LOCAL_ONLY,
        INVALID_COUNTRY_CODE,
        TOO_SHORT,
        INVALID_LENGTH,
        TOO_LONG
    }

    /* renamed from: io.michaelrocks.libphonenumber.android.PhoneNumberUtil$a */
    public static /* synthetic */ class C16840a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f49240a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f49241b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f49242c;

        static {
            int[] iArr = new int[PhoneNumberType.values().length];
            f49242c = iArr;
            try {
                iArr[PhoneNumberType.PREMIUM_RATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f49242c[PhoneNumberType.TOLL_FREE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f49242c[PhoneNumberType.MOBILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f49242c[PhoneNumberType.FIXED_LINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f49242c[PhoneNumberType.FIXED_LINE_OR_MOBILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f49242c[PhoneNumberType.SHARED_COST.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f49242c[PhoneNumberType.VOIP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f49242c[PhoneNumberType.PERSONAL_NUMBER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f49242c[PhoneNumberType.PAGER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f49242c[PhoneNumberType.UAN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f49242c[PhoneNumberType.VOICEMAIL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            int[] iArr2 = new int[PhoneNumberFormat.values().length];
            f49241b = iArr2;
            try {
                iArr2[PhoneNumberFormat.E164.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f49241b[PhoneNumberFormat.INTERNATIONAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f49241b[PhoneNumberFormat.RFC3966.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f49241b[PhoneNumberFormat.NATIONAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            int[] iArr3 = new int[Phonenumber$PhoneNumber.CountryCodeSource.values().length];
            f49240a = iArr3;
            try {
                iArr3[Phonenumber$PhoneNumber.CountryCodeSource.FROM_NUMBER_WITH_PLUS_SIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f49240a[Phonenumber$PhoneNumber.CountryCodeSource.FROM_NUMBER_WITH_IDD.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f49240a[Phonenumber$PhoneNumber.CountryCodeSource.FROM_NUMBER_WITHOUT_PLUS_SIGN.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f49240a[Phonenumber$PhoneNumber.CountryCodeSource.FROM_DEFAULT_COUNTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused19) {
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(54, "9");
        f49213j = Collections.unmodifiableMap(map);
        HashSet hashSet = new HashSet();
        hashSet.add(86);
        f49214k = Collections.unmodifiableSet(hashSet);
        HashSet hashSet2 = new HashSet();
        hashSet2.add(52);
        hashSet2.add(54);
        hashSet2.add(55);
        hashSet2.add(62);
        hashSet2.addAll(hashSet);
        f49215l = Collections.unmodifiableSet(hashSet2);
        HashMap map2 = new HashMap();
        map2.put('0', '0');
        map2.put('1', '1');
        map2.put('2', '2');
        map2.put('3', '3');
        map2.put('4', '4');
        map2.put('5', '5');
        map2.put('6', '6');
        map2.put('7', '7');
        map2.put('8', '8');
        map2.put('9', '9');
        HashMap map3 = new HashMap(40);
        map3.put('A', '2');
        map3.put('B', '2');
        map3.put('C', '2');
        map3.put('D', '3');
        map3.put('E', '3');
        map3.put('F', '3');
        map3.put('G', '4');
        map3.put('H', '4');
        map3.put('I', '4');
        map3.put('J', '5');
        map3.put('K', '5');
        map3.put('L', '5');
        map3.put('M', '6');
        map3.put('N', '6');
        map3.put('O', '6');
        map3.put('P', '7');
        map3.put('Q', '7');
        map3.put('R', '7');
        map3.put('S', '7');
        map3.put('T', '8');
        map3.put('U', '8');
        map3.put('V', '8');
        map3.put('W', '9');
        map3.put('X', '9');
        map3.put('Y', '9');
        map3.put('Z', '9');
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map3);
        f49217n = mapUnmodifiableMap;
        HashMap map4 = new HashMap(100);
        map4.putAll(mapUnmodifiableMap);
        map4.putAll(map2);
        f49218o = Collections.unmodifiableMap(map4);
        HashMap map5 = new HashMap();
        map5.putAll(map2);
        map5.put('+', '+');
        map5.put('*', '*');
        map5.put('#', '#');
        f49216m = Collections.unmodifiableMap(map5);
        HashMap map6 = new HashMap();
        for (Character ch2 : mapUnmodifiableMap.keySet()) {
            map6.put(Character.valueOf(Character.toLowerCase(ch2.charValue())), ch2);
            map6.put(ch2, ch2);
        }
        map6.putAll(map2);
        map6.put('-', '-');
        map6.put((char) 65293, '-');
        map6.put((char) 8208, '-');
        map6.put((char) 8209, '-');
        map6.put((char) 8210, '-');
        map6.put(Character.valueOf(Typography.ndash), '-');
        map6.put(Character.valueOf(Typography.mdash), '-');
        map6.put((char) 8213, '-');
        map6.put((char) 8722, '-');
        map6.put('/', '/');
        map6.put((char) 65295, '/');
        map6.put(' ', ' ');
        map6.put((char) 12288, ' ');
        map6.put((char) 8288, ' ');
        map6.put('.', '.');
        map6.put((char) 65294, '.');
        f49219p = Collections.unmodifiableMap(map6);
        f49220q = Pattern.compile("[\\d]+(?:[~⁓∼～][\\d]+)?");
        StringBuilder sb2 = new StringBuilder();
        Map map7 = f49217n;
        sb2.append(Arrays.toString(map7.keySet().toArray()).replaceAll("[, \\[\\]]", ""));
        sb2.append(Arrays.toString(map7.keySet().toArray()).toLowerCase().replaceAll("[, \\[\\]]", ""));
        String string = sb2.toString();
        f49221r = string;
        f49222s = Pattern.compile("[+＋]+");
        f49223t = Pattern.compile("[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]+");
        f49224u = Pattern.compile("(\\p{Nd})");
        f49225v = Pattern.compile("[+＋\\p{Nd}]");
        f49226w = Pattern.compile("[\\\\/] *x");
        f49227x = Pattern.compile("[[\\P{N}&&\\P{L}]&&[^#]]+$");
        f49228y = Pattern.compile("(?:.*?[A-Za-z]){3}.*");
        String str = "\\p{Nd}{2}|[+＋]*+(?:[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～*]*\\p{Nd}){3,}[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～*" + string + "\\p{Nd}]*";
        f49229z = str;
        String strM55724e = m55724e(true);
        f49199A = strM55724e;
        f49200B = m55724e(false);
        f49201C = Pattern.compile("^\\+(\\p{Nd}|[\\-\\.\\(\\)]?)*\\p{Nd}(\\p{Nd}|[\\-\\.\\(\\)]?)*$");
        String str2 = string + "\\p{Nd}";
        f49202D = str2;
        String str3 = "[" + str2 + "]+((\\-)*[" + str2 + "])*";
        f49203E = str3;
        String str4 = "[" + string + "]+((\\-)*[" + str2 + "])*";
        f49204F = str4;
        String str5 = "^(" + str3 + "\\.)*" + str4 + "\\.?$";
        f49205G = str5;
        f49206H = Pattern.compile(str5);
        f49207I = Pattern.compile("(?:" + strM55724e + ")$", 66);
        f49208J = Pattern.compile(str + "(?:" + strM55724e + ")?", 66);
        f49209K = Pattern.compile("(\\D+)");
        f49210L = Pattern.compile("(\\$\\d)");
        f49211M = Pattern.compile("\\(?\\$1\\)?");
    }

    public PhoneNumberUtil(InterfaceC15084i interfaceC15084i, C14461a c14461a, Map map) {
        this.f49230a = interfaceC15084i;
        this.f49231b = c14461a;
        this.f49232c = map;
        for (Map.Entry entry : map.entrySet()) {
            List list = (List) entry.getValue();
            if (list.size() == 1 && "001".equals(list.get(0))) {
                this.f49237h.add((Integer) entry.getKey());
            } else {
                this.f49236g.addAll(list);
            }
        }
        if (this.f49236g.remove("001")) {
            f49212i.log(Level.WARNING, "invalid metadata (country calling code was mapped to the non-geo entity as well as specific region(s))");
        }
        this.f49234e.addAll((Collection) map.get(1));
    }

    /* renamed from: L */
    public static boolean m55717L(CharSequence charSequence) {
        if (charSequence.length() < 2) {
            return false;
        }
        return f49208J.matcher(charSequence).matches();
    }

    /* renamed from: Q */
    public static StringBuilder m55718Q(StringBuilder sb2) {
        if (f49228y.matcher(sb2).matches()) {
            sb2.replace(0, sb2.length(), m55721T(sb2, f49218o, true));
            return sb2;
        }
        sb2.replace(0, sb2.length(), m55720S(sb2));
        return sb2;
    }

    /* renamed from: R */
    public static StringBuilder m55719R(CharSequence charSequence, boolean z11) {
        StringBuilder sb2 = new StringBuilder(charSequence.length());
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            int iDigit = Character.digit(cCharAt, 10);
            if (iDigit != -1) {
                sb2.append(iDigit);
            } else if (z11) {
                sb2.append(cCharAt);
            }
        }
        return sb2;
    }

    /* renamed from: S */
    public static String m55720S(CharSequence charSequence) {
        return m55719R(charSequence, false).toString();
    }

    /* renamed from: T */
    public static String m55721T(CharSequence charSequence, Map map, boolean z11) {
        StringBuilder sb2 = new StringBuilder(charSequence.length());
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            Character ch2 = (Character) map.get(Character.valueOf(Character.toUpperCase(cCharAt)));
            if (ch2 != null) {
                sb2.append(ch2);
            } else if (!z11) {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    /* renamed from: a0 */
    public static void m55722a0(CharSequence charSequence, Phonenumber$PhoneNumber phonenumber$PhoneNumber) {
        if (charSequence.length() <= 1 || charSequence.charAt(0) != '0') {
            return;
        }
        phonenumber$PhoneNumber.setItalianLeadingZero(true);
        int i11 = 1;
        while (i11 < charSequence.length() - 1 && charSequence.charAt(i11) == '0') {
            i11++;
        }
        if (i11 != 1) {
            phonenumber$PhoneNumber.setNumberOfLeadingZeros(i11);
        }
    }

    /* renamed from: d */
    public static Phonenumber$PhoneNumber m55723d(Phonenumber$PhoneNumber phonenumber$PhoneNumber) {
        Phonenumber$PhoneNumber phonenumber$PhoneNumber2 = new Phonenumber$PhoneNumber();
        phonenumber$PhoneNumber2.setCountryCode(phonenumber$PhoneNumber.getCountryCode());
        phonenumber$PhoneNumber2.setNationalNumber(phonenumber$PhoneNumber.getNationalNumber());
        if (phonenumber$PhoneNumber.getExtension().length() > 0) {
            phonenumber$PhoneNumber2.setExtension(phonenumber$PhoneNumber.getExtension());
        }
        if (phonenumber$PhoneNumber.isItalianLeadingZero()) {
            phonenumber$PhoneNumber2.setItalianLeadingZero(true);
            phonenumber$PhoneNumber2.setNumberOfLeadingZeros(phonenumber$PhoneNumber.getNumberOfLeadingZeros());
        }
        return phonenumber$PhoneNumber2;
    }

    /* renamed from: e */
    public static String m55724e(boolean z11) {
        String str = (";ext=" + m55730k(20)) + "|" + ("[  \\t,]*(?:e?xt(?:ensi(?:ó?|ó))?n?|ｅ?ｘｔｎ?|доб|anexo)[:\\.．]?[  \\t,-]*" + m55730k(20) + "#?") + "|" + ("[  \\t,]*(?:[xｘ#＃~～]|int|ｉｎｔ)[:\\.．]?[  \\t,-]*" + m55730k(9) + "#?") + "|" + ("[- ]+" + m55730k(6) + "#");
        if (!z11) {
            return str;
        }
        return str + "|" + ("[  \\t]*(?:,{2}|;)[:\\.．]?[  \\t,-]*" + m55730k(15) + "#?") + "|" + ("[  \\t]*(?:,)+[:\\.．]?[  \\t,-]*" + m55730k(9) + "#?");
    }

    /* renamed from: f */
    public static PhoneNumberUtil m55725f(Context context) {
        if (context != null) {
            return m55727h(new C15076a(context.getAssets()));
        }
        throw new IllegalArgumentException("context could not be null.");
    }

    /* renamed from: g */
    public static PhoneNumberUtil m55726g(InterfaceC15084i interfaceC15084i, C14461a c14461a) {
        if (interfaceC15084i == null) {
            throw new IllegalArgumentException("metadataSource could not be null.");
        }
        if (c14461a != null) {
            return new PhoneNumberUtil(interfaceC15084i, c14461a, AbstractC16841a.m55772a());
        }
        throw new IllegalArgumentException("metadataDependenciesProvider could not be null.");
    }

    /* renamed from: h */
    public static PhoneNumberUtil m55727h(InterfaceC16842b interfaceC16842b) {
        if (interfaceC16842b == null) {
            throw new IllegalArgumentException("metadataLoader could not be null.");
        }
        C14461a c14461a = new C14461a(interfaceC16842b);
        return m55726g(new C15085j(c14461a.m50922b(), interfaceC16842b, c14461a.m50921a()), c14461a);
    }

    /* renamed from: i */
    public static boolean m55728i(Phonemetadata$PhoneNumberDesc phonemetadata$PhoneNumberDesc) {
        return (phonemetadata$PhoneNumberDesc.getPossibleLengthCount() == 1 && phonemetadata$PhoneNumberDesc.getPossibleLength(0) == -1) ? false : true;
    }

    /* renamed from: j */
    public static void m55729j(Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata, String str) {
        if (phonemetadata$PhoneMetadata == null) {
            throw new MissingMetadataException(str);
        }
    }

    /* renamed from: k */
    public static String m55730k(int i11) {
        return "(\\p{Nd}{1," + i11 + "})";
    }

    /* renamed from: n */
    public static CharSequence m55731n(CharSequence charSequence) {
        Matcher matcher = f49225v.matcher(charSequence);
        if (!matcher.find()) {
            return "";
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(matcher.start(), charSequence.length());
        Matcher matcher2 = f49227x.matcher(charSequenceSubSequence);
        if (matcher2.find()) {
            charSequenceSubSequence = charSequenceSubSequence.subSequence(0, matcher2.start());
        }
        Matcher matcher3 = f49226w.matcher(charSequenceSubSequence);
        return matcher3.find() ? charSequenceSubSequence.subSequence(0, matcher3.start()) : charSequenceSubSequence;
    }

    /* renamed from: o */
    public static boolean m55732o(String str) {
        return str.length() == 0 || f49211M.matcher(str).matches();
    }

    /* renamed from: A */
    public final boolean m55733A(Phonenumber$PhoneNumber phonenumber$PhoneNumber, Phonenumber$PhoneNumber phonenumber$PhoneNumber2) {
        String strValueOf = String.valueOf(phonenumber$PhoneNumber.getNationalNumber());
        String strValueOf2 = String.valueOf(phonenumber$PhoneNumber2.getNationalNumber());
        return strValueOf.endsWith(strValueOf2) || strValueOf2.endsWith(strValueOf);
    }

    /* renamed from: B */
    public MatchType m55734B(Phonenumber$PhoneNumber phonenumber$PhoneNumber, Phonenumber$PhoneNumber phonenumber$PhoneNumber2) {
        Phonenumber$PhoneNumber phonenumber$PhoneNumberM55723d = m55723d(phonenumber$PhoneNumber);
        Phonenumber$PhoneNumber phonenumber$PhoneNumberM55723d2 = m55723d(phonenumber$PhoneNumber2);
        if (phonenumber$PhoneNumberM55723d.hasExtension() && phonenumber$PhoneNumberM55723d2.hasExtension() && !phonenumber$PhoneNumberM55723d.getExtension().equals(phonenumber$PhoneNumberM55723d2.getExtension())) {
            return MatchType.NO_MATCH;
        }
        int countryCode = phonenumber$PhoneNumberM55723d.getCountryCode();
        int countryCode2 = phonenumber$PhoneNumberM55723d2.getCountryCode();
        if (countryCode != 0 && countryCode2 != 0) {
            return phonenumber$PhoneNumberM55723d.exactlySameAs(phonenumber$PhoneNumberM55723d2) ? MatchType.EXACT_MATCH : (countryCode == countryCode2 && m55733A(phonenumber$PhoneNumberM55723d, phonenumber$PhoneNumberM55723d2)) ? MatchType.SHORT_NSN_MATCH : MatchType.NO_MATCH;
        }
        phonenumber$PhoneNumberM55723d.setCountryCode(countryCode2);
        return phonenumber$PhoneNumberM55723d.exactlySameAs(phonenumber$PhoneNumberM55723d2) ? MatchType.NSN_MATCH : m55733A(phonenumber$PhoneNumberM55723d, phonenumber$PhoneNumberM55723d2) ? MatchType.SHORT_NSN_MATCH : MatchType.NO_MATCH;
    }

    /* renamed from: C */
    public MatchType m55735C(Phonenumber$PhoneNumber phonenumber$PhoneNumber, CharSequence charSequence) throws NumberFormatException {
        try {
            return m55734B(phonenumber$PhoneNumber, m55748U(charSequence, "ZZ"));
        } catch (NumberParseException e11) {
            if (e11.getErrorType() == NumberParseException.ErrorType.INVALID_COUNTRY_CODE) {
                String strM55768w = m55768w(phonenumber$PhoneNumber.getCountryCode());
                try {
                    if (!strM55768w.equals("ZZ")) {
                        MatchType matchTypeM55734B = m55734B(phonenumber$PhoneNumber, m55748U(charSequence, strM55768w));
                        return matchTypeM55734B == MatchType.EXACT_MATCH ? MatchType.NSN_MATCH : matchTypeM55734B;
                    }
                    Phonenumber$PhoneNumber phonenumber$PhoneNumber2 = new Phonenumber$PhoneNumber();
                    try {
                        m55752Y(charSequence, null, false, false, phonenumber$PhoneNumber2);
                        return m55734B(phonenumber$PhoneNumber, phonenumber$PhoneNumber2);
                    } catch (NumberParseException unused) {
                        return MatchType.NOT_A_NUMBER;
                    }
                } catch (NumberParseException unused2) {
                    return MatchType.NOT_A_NUMBER;
                }
            }
            return MatchType.NOT_A_NUMBER;
        }
    }

    /* renamed from: D */
    public boolean m55736D(String str, Phonemetadata$PhoneNumberDesc phonemetadata$PhoneNumberDesc) {
        int length = str.length();
        List<Integer> possibleLengthList = phonemetadata$PhoneNumberDesc.getPossibleLengthList();
        if (possibleLengthList.size() <= 0 || possibleLengthList.contains(Integer.valueOf(length))) {
            return this.f49233d.mo55779a(str, phonemetadata$PhoneNumberDesc, false);
        }
        return false;
    }

    /* renamed from: E */
    public final boolean m55737E(String str) {
        if (str == null) {
            return true;
        }
        if (str.length() == 0) {
            return false;
        }
        return f49201C.matcher(str).matches() || f49206H.matcher(str).matches();
    }

    /* renamed from: F */
    public boolean m55738F(Phonenumber$PhoneNumber phonenumber$PhoneNumber) {
        ValidationResult validationResultM55740H = m55740H(phonenumber$PhoneNumber);
        return validationResultM55740H == ValidationResult.IS_POSSIBLE || validationResultM55740H == ValidationResult.IS_POSSIBLE_LOCAL_ONLY;
    }

    /* renamed from: G */
    public ValidationResult m55739G(Phonenumber$PhoneNumber phonenumber$PhoneNumber, PhoneNumberType phoneNumberType) {
        String strM55765t = m55765t(phonenumber$PhoneNumber);
        int countryCode = phonenumber$PhoneNumber.getCountryCode();
        return !m55771z(countryCode) ? ValidationResult.INVALID_COUNTRY_CODE : m55758c0(strM55765t, m55764s(countryCode, m55768w(countryCode)), phoneNumberType);
    }

    /* renamed from: H */
    public ValidationResult m55740H(Phonenumber$PhoneNumber phonenumber$PhoneNumber) {
        return m55739G(phonenumber$PhoneNumber, PhoneNumberType.UNKNOWN);
    }

    /* renamed from: I */
    public boolean m55741I(Phonenumber$PhoneNumber phonenumber$PhoneNumber) {
        return m55742J(phonenumber$PhoneNumber, m55769x(phonenumber$PhoneNumber));
    }

    /* renamed from: J */
    public boolean m55742J(Phonenumber$PhoneNumber phonenumber$PhoneNumber, String str) {
        int countryCode = phonenumber$PhoneNumber.getCountryCode();
        Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadataM55764s = m55764s(countryCode, str);
        return phonemetadata$PhoneMetadataM55764s != null && ("001".equals(str) || countryCode == m55761p(str)) && m55767v(m55765t(phonenumber$PhoneNumber), phonemetadata$PhoneMetadataM55764s) != PhoneNumberType.UNKNOWN;
    }

    /* renamed from: K */
    public final boolean m55743K(String str) {
        return str != null && this.f49236g.contains(str);
    }

    /* renamed from: M */
    public int m55744M(CharSequence charSequence, Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata, StringBuilder sb2, boolean z11, Phonenumber$PhoneNumber phonenumber$PhoneNumber) throws NumberParseException, NumberFormatException {
        if (charSequence.length() == 0) {
            return 0;
        }
        StringBuilder sb3 = new StringBuilder(charSequence);
        Phonenumber$PhoneNumber.CountryCodeSource countryCodeSourceM55746O = m55746O(sb3, phonemetadata$PhoneMetadata != null ? phonemetadata$PhoneMetadata.getInternationalPrefix() : "NonMatch");
        if (z11) {
            phonenumber$PhoneNumber.setCountryCodeSource(countryCodeSourceM55746O);
        }
        if (countryCodeSourceM55746O != Phonenumber$PhoneNumber.CountryCodeSource.FROM_DEFAULT_COUNTRY) {
            if (sb3.length() <= 2) {
                throw new NumberParseException(NumberParseException.ErrorType.TOO_SHORT_AFTER_IDD, "Phone number had an IDD, but after this was not long enough to be a viable phone number.");
            }
            int iM55759l = m55759l(sb3, sb2);
            if (iM55759l == 0) {
                throw new NumberParseException(NumberParseException.ErrorType.INVALID_COUNTRY_CODE, "Country calling code supplied was not recognised.");
            }
            phonenumber$PhoneNumber.setCountryCode(iM55759l);
            return iM55759l;
        }
        if (phonemetadata$PhoneMetadata != null) {
            int countryCode = phonemetadata$PhoneMetadata.getCountryCode();
            String strValueOf = String.valueOf(countryCode);
            String string = sb3.toString();
            if (string.startsWith(strValueOf)) {
                StringBuilder sb4 = new StringBuilder(string.substring(strValueOf.length()));
                Phonemetadata$PhoneNumberDesc generalDesc = phonemetadata$PhoneMetadata.getGeneralDesc();
                m55747P(sb4, phonemetadata$PhoneMetadata, null);
                if ((!this.f49233d.mo55779a(sb3, generalDesc, false) && this.f49233d.mo55779a(sb4, generalDesc, false)) || m55756b0(sb3, phonemetadata$PhoneMetadata) == ValidationResult.TOO_LONG) {
                    sb2.append((CharSequence) sb4);
                    if (z11) {
                        phonenumber$PhoneNumber.setCountryCodeSource(Phonenumber$PhoneNumber.CountryCodeSource.FROM_NUMBER_WITHOUT_PLUS_SIGN);
                    }
                    phonenumber$PhoneNumber.setCountryCode(countryCode);
                    return countryCode;
                }
            }
        }
        phonenumber$PhoneNumber.setCountryCode(0);
        return 0;
    }

    /* renamed from: N */
    public String m55745N(StringBuilder sb2) {
        Matcher matcher = f49207I.matcher(sb2);
        if (!matcher.find() || !m55717L(sb2.substring(0, matcher.start()))) {
            return "";
        }
        int iGroupCount = matcher.groupCount();
        for (int i11 = 1; i11 <= iGroupCount; i11++) {
            if (matcher.group(i11) != null) {
                String strGroup = matcher.group(i11);
                sb2.delete(matcher.start(), sb2.length());
                return strGroup;
            }
        }
        return "";
    }

    /* renamed from: O */
    public Phonenumber$PhoneNumber.CountryCodeSource m55746O(StringBuilder sb2, String str) {
        if (sb2.length() == 0) {
            return Phonenumber$PhoneNumber.CountryCodeSource.FROM_DEFAULT_COUNTRY;
        }
        Matcher matcher = f49222s.matcher(sb2);
        if (matcher.lookingAt()) {
            sb2.delete(0, matcher.end());
            m55718Q(sb2);
            return Phonenumber$PhoneNumber.CountryCodeSource.FROM_NUMBER_WITH_PLUS_SIGN;
        }
        Pattern patternM55773a = this.f49235f.m55773a(str);
        m55718Q(sb2);
        return m55753Z(patternM55773a, sb2) ? Phonenumber$PhoneNumber.CountryCodeSource.FROM_NUMBER_WITH_IDD : Phonenumber$PhoneNumber.CountryCodeSource.FROM_DEFAULT_COUNTRY;
    }

    /* renamed from: P */
    public boolean m55747P(StringBuilder sb2, Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata, StringBuilder sb3) {
        int length = sb2.length();
        String nationalPrefixForParsing = phonemetadata$PhoneMetadata.getNationalPrefixForParsing();
        if (length != 0 && nationalPrefixForParsing.length() != 0) {
            Matcher matcher = this.f49235f.m55773a(nationalPrefixForParsing).matcher(sb2);
            if (matcher.lookingAt()) {
                Phonemetadata$PhoneNumberDesc generalDesc = phonemetadata$PhoneMetadata.getGeneralDesc();
                boolean zMo55779a = this.f49233d.mo55779a(sb2, generalDesc, false);
                int iGroupCount = matcher.groupCount();
                String nationalPrefixTransformRule = phonemetadata$PhoneMetadata.getNationalPrefixTransformRule();
                if (nationalPrefixTransformRule == null || nationalPrefixTransformRule.length() == 0 || matcher.group(iGroupCount) == null) {
                    if (zMo55779a && !this.f49233d.mo55779a(sb2.substring(matcher.end()), generalDesc, false)) {
                        return false;
                    }
                    if (sb3 != null && iGroupCount > 0 && matcher.group(iGroupCount) != null) {
                        sb3.append(matcher.group(1));
                    }
                    sb2.delete(0, matcher.end());
                    return true;
                }
                StringBuilder sb4 = new StringBuilder(sb2);
                sb4.replace(0, length, matcher.replaceFirst(nationalPrefixTransformRule));
                if (zMo55779a && !this.f49233d.mo55779a(sb4.toString(), generalDesc, false)) {
                    return false;
                }
                if (sb3 != null && iGroupCount > 1) {
                    sb3.append(matcher.group(1));
                }
                sb2.replace(0, sb2.length(), sb4.toString());
                return true;
            }
        }
        return false;
    }

    /* renamed from: U */
    public Phonenumber$PhoneNumber m55748U(CharSequence charSequence, String str) throws NumberParseException, NumberFormatException {
        Phonenumber$PhoneNumber phonenumber$PhoneNumber = new Phonenumber$PhoneNumber();
        m55749V(charSequence, str, phonenumber$PhoneNumber);
        return phonenumber$PhoneNumber;
    }

    /* renamed from: V */
    public void m55749V(CharSequence charSequence, String str, Phonenumber$PhoneNumber phonenumber$PhoneNumber) throws NumberParseException, NumberFormatException {
        m55752Y(charSequence, str, false, true, phonenumber$PhoneNumber);
    }

    /* renamed from: W */
    public Phonenumber$PhoneNumber m55750W(CharSequence charSequence, String str) throws NumberParseException, NumberFormatException {
        Phonenumber$PhoneNumber phonenumber$PhoneNumber = new Phonenumber$PhoneNumber();
        m55751X(charSequence, str, phonenumber$PhoneNumber);
        return phonenumber$PhoneNumber;
    }

    /* renamed from: X */
    public void m55751X(CharSequence charSequence, String str, Phonenumber$PhoneNumber phonenumber$PhoneNumber) throws NumberParseException, NumberFormatException {
        m55752Y(charSequence, str, true, true, phonenumber$PhoneNumber);
    }

    /* renamed from: Y */
    public final void m55752Y(CharSequence charSequence, String str, boolean z11, boolean z12, Phonenumber$PhoneNumber phonenumber$PhoneNumber) throws NumberParseException, NumberFormatException {
        int iM55744M;
        if (charSequence == null) {
            throw new NumberParseException(NumberParseException.ErrorType.NOT_A_NUMBER, "The phone number supplied was null.");
        }
        if (charSequence.length() > 250) {
            throw new NumberParseException(NumberParseException.ErrorType.TOO_LONG, "The string supplied was too long to parse.");
        }
        StringBuilder sb2 = new StringBuilder();
        String string = charSequence.toString();
        m55754a(string, sb2);
        if (!m55717L(sb2)) {
            throw new NumberParseException(NumberParseException.ErrorType.NOT_A_NUMBER, "The string supplied did not seem to be a phone number.");
        }
        if (z12 && !m55755b(sb2, str)) {
            throw new NumberParseException(NumberParseException.ErrorType.INVALID_COUNTRY_CODE, "Missing or invalid default region.");
        }
        if (z11) {
            phonenumber$PhoneNumber.setRawInput(string);
        }
        String strM55745N = m55745N(sb2);
        if (strM55745N.length() > 0) {
            phonenumber$PhoneNumber.setExtension(strM55745N);
        }
        Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadataM55763r = m55763r(str);
        StringBuilder sb3 = new StringBuilder();
        boolean z13 = z11;
        Phonenumber$PhoneNumber phonenumber$PhoneNumber2 = phonenumber$PhoneNumber;
        try {
            iM55744M = m55744M(sb2, phonemetadata$PhoneMetadataM55763r, sb3, z13, phonenumber$PhoneNumber2);
        } catch (NumberParseException e11) {
            Matcher matcher = f49222s.matcher(sb2);
            if (e11.getErrorType() != NumberParseException.ErrorType.INVALID_COUNTRY_CODE || !matcher.lookingAt()) {
                throw new NumberParseException(e11.getErrorType(), e11.getMessage());
            }
            iM55744M = m55744M(sb2.substring(matcher.end()), phonemetadata$PhoneMetadataM55763r, sb3, z13, phonenumber$PhoneNumber2);
            phonemetadata$PhoneMetadataM55763r = phonemetadata$PhoneMetadataM55763r;
            sb3 = sb3;
            z13 = z13;
            phonenumber$PhoneNumber2 = phonenumber$PhoneNumber2;
            if (iM55744M == 0) {
                throw new NumberParseException(NumberParseException.ErrorType.INVALID_COUNTRY_CODE, "Could not interpret numbers after plus-sign.");
            }
        }
        if (iM55744M != 0) {
            String strM55768w = m55768w(iM55744M);
            if (!strM55768w.equals(str)) {
                phonemetadata$PhoneMetadataM55763r = m55764s(iM55744M, strM55768w);
            }
        } else {
            sb3.append((CharSequence) m55718Q(sb2));
            if (str != null) {
                phonenumber$PhoneNumber2.setCountryCode(phonemetadata$PhoneMetadataM55763r.getCountryCode());
            } else if (z13) {
                phonenumber$PhoneNumber2.clearCountryCodeSource();
            }
        }
        if (sb3.length() < 2) {
            throw new NumberParseException(NumberParseException.ErrorType.TOO_SHORT_NSN, "The string supplied is too short to be a phone number.");
        }
        if (phonemetadata$PhoneMetadataM55763r != null) {
            StringBuilder sb4 = new StringBuilder();
            StringBuilder sb5 = new StringBuilder(sb3);
            m55747P(sb5, phonemetadata$PhoneMetadataM55763r, sb4);
            ValidationResult validationResultM55756b0 = m55756b0(sb5, phonemetadata$PhoneMetadataM55763r);
            if (validationResultM55756b0 != ValidationResult.TOO_SHORT && validationResultM55756b0 != ValidationResult.IS_POSSIBLE_LOCAL_ONLY && validationResultM55756b0 != ValidationResult.INVALID_LENGTH) {
                if (z13 && sb4.length() > 0) {
                    phonenumber$PhoneNumber2.setPreferredDomesticCarrierCode(sb4.toString());
                }
                sb3 = sb5;
            }
        }
        int length = sb3.length();
        if (length < 2) {
            throw new NumberParseException(NumberParseException.ErrorType.TOO_SHORT_NSN, "The string supplied is too short to be a phone number.");
        }
        if (length > 17) {
            throw new NumberParseException(NumberParseException.ErrorType.TOO_LONG, "The string supplied is too long to be a phone number.");
        }
        m55722a0(sb3, phonenumber$PhoneNumber2);
        phonenumber$PhoneNumber2.setNationalNumber(Long.parseLong(sb3.toString()));
    }

    /* renamed from: Z */
    public final boolean m55753Z(Pattern pattern, StringBuilder sb2) {
        Matcher matcher = pattern.matcher(sb2);
        if (!matcher.lookingAt()) {
            return false;
        }
        int iEnd = matcher.end();
        Matcher matcher2 = f49224u.matcher(sb2.substring(iEnd));
        if (matcher2.find() && m55720S(matcher2.group(1)).equals("0")) {
            return false;
        }
        sb2.delete(0, iEnd);
        return true;
    }

    /* renamed from: a */
    public final void m55754a(String str, StringBuilder sb2) throws NumberParseException {
        int iIndexOf = str.indexOf(";phone-context=");
        String strM55760m = m55760m(str, iIndexOf);
        if (!m55737E(strM55760m)) {
            throw new NumberParseException(NumberParseException.ErrorType.NOT_A_NUMBER, "The phone-context value is invalid.");
        }
        if (strM55760m != null) {
            if (strM55760m.charAt(0) == '+') {
                sb2.append(strM55760m);
            }
            int iIndexOf2 = str.indexOf("tel:");
            sb2.append(str.substring(iIndexOf2 >= 0 ? iIndexOf2 + 4 : 0, iIndexOf));
        } else {
            sb2.append(m55731n(str));
        }
        int iIndexOf3 = sb2.indexOf(";isub=");
        if (iIndexOf3 > 0) {
            sb2.delete(iIndexOf3, sb2.length());
        }
    }

    /* renamed from: b */
    public final boolean m55755b(CharSequence charSequence, String str) {
        if (m55743K(str)) {
            return true;
        }
        return (charSequence == null || charSequence.length() == 0 || !f49222s.matcher(charSequence).lookingAt()) ? false : true;
    }

    /* renamed from: b0 */
    public final ValidationResult m55756b0(CharSequence charSequence, Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata) {
        return m55758c0(charSequence, phonemetadata$PhoneMetadata, PhoneNumberType.UNKNOWN);
    }

    /* renamed from: c */
    public Phonemetadata$NumberFormat m55757c(List list, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Phonemetadata$NumberFormat phonemetadata$NumberFormat = (Phonemetadata$NumberFormat) it.next();
            int leadingDigitsPatternCount = phonemetadata$NumberFormat.getLeadingDigitsPatternCount();
            if (leadingDigitsPatternCount == 0 || this.f49235f.m55773a(phonemetadata$NumberFormat.getLeadingDigitsPattern(leadingDigitsPatternCount - 1)).matcher(str).lookingAt()) {
                if (this.f49235f.m55773a(phonemetadata$NumberFormat.getPattern()).matcher(str).matches()) {
                    return phonemetadata$NumberFormat;
                }
            }
        }
        return null;
    }

    /* renamed from: c0 */
    public final ValidationResult m55758c0(CharSequence charSequence, Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata, PhoneNumberType phoneNumberType) {
        Phonemetadata$PhoneNumberDesc phonemetadata$PhoneNumberDescM55766u = m55766u(phonemetadata$PhoneMetadata, phoneNumberType);
        List<Integer> possibleLengthList = phonemetadata$PhoneNumberDescM55766u.getPossibleLengthList().isEmpty() ? phonemetadata$PhoneMetadata.getGeneralDesc().getPossibleLengthList() : phonemetadata$PhoneNumberDescM55766u.getPossibleLengthList();
        List<Integer> possibleLengthLocalOnlyList = phonemetadata$PhoneNumberDescM55766u.getPossibleLengthLocalOnlyList();
        if (phoneNumberType == PhoneNumberType.FIXED_LINE_OR_MOBILE) {
            if (!m55728i(m55766u(phonemetadata$PhoneMetadata, PhoneNumberType.FIXED_LINE))) {
                return m55758c0(charSequence, phonemetadata$PhoneMetadata, PhoneNumberType.MOBILE);
            }
            Phonemetadata$PhoneNumberDesc phonemetadata$PhoneNumberDescM55766u2 = m55766u(phonemetadata$PhoneMetadata, PhoneNumberType.MOBILE);
            if (m55728i(phonemetadata$PhoneNumberDescM55766u2)) {
                ArrayList arrayList = new ArrayList(possibleLengthList);
                arrayList.addAll(phonemetadata$PhoneNumberDescM55766u2.getPossibleLengthCount() == 0 ? phonemetadata$PhoneMetadata.getGeneralDesc().getPossibleLengthList() : phonemetadata$PhoneNumberDescM55766u2.getPossibleLengthList());
                Collections.sort(arrayList);
                if (possibleLengthLocalOnlyList.isEmpty()) {
                    possibleLengthLocalOnlyList = phonemetadata$PhoneNumberDescM55766u2.getPossibleLengthLocalOnlyList();
                } else {
                    ArrayList arrayList2 = new ArrayList(possibleLengthLocalOnlyList);
                    arrayList2.addAll(phonemetadata$PhoneNumberDescM55766u2.getPossibleLengthLocalOnlyList());
                    Collections.sort(arrayList2);
                    possibleLengthLocalOnlyList = arrayList2;
                }
                possibleLengthList = arrayList;
            }
        }
        if (possibleLengthList.get(0).intValue() == -1) {
            return ValidationResult.INVALID_LENGTH;
        }
        int length = charSequence.length();
        if (possibleLengthLocalOnlyList.contains(Integer.valueOf(length))) {
            return ValidationResult.IS_POSSIBLE_LOCAL_ONLY;
        }
        int iIntValue = possibleLengthList.get(0).intValue();
        return iIntValue == length ? ValidationResult.IS_POSSIBLE : iIntValue > length ? ValidationResult.TOO_SHORT : possibleLengthList.get(possibleLengthList.size() - 1).intValue() < length ? ValidationResult.TOO_LONG : possibleLengthList.subList(1, possibleLengthList.size()).contains(Integer.valueOf(length)) ? ValidationResult.IS_POSSIBLE : ValidationResult.INVALID_LENGTH;
    }

    /* renamed from: l */
    public int m55759l(StringBuilder sb2, StringBuilder sb3) throws NumberFormatException {
        if (sb2.length() != 0 && sb2.charAt(0) != '0') {
            int length = sb2.length();
            for (int i11 = 1; i11 <= 3 && i11 <= length; i11++) {
                int i12 = Integer.parseInt(sb2.substring(0, i11));
                if (this.f49232c.containsKey(Integer.valueOf(i12))) {
                    sb3.append(sb2.substring(i11));
                    return i12;
                }
            }
        }
        return 0;
    }

    /* renamed from: m */
    public final String m55760m(String str, int i11) {
        if (i11 == -1) {
            return null;
        }
        int i12 = i11 + 15;
        if (i12 >= str.length()) {
            return "";
        }
        int iIndexOf = str.indexOf(59, i12);
        return iIndexOf != -1 ? str.substring(i12, iIndexOf) : str.substring(i12);
    }

    /* renamed from: p */
    public final int m55761p(String str) {
        Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadataM55763r = m55763r(str);
        if (phonemetadata$PhoneMetadataM55763r != null) {
            return phonemetadata$PhoneMetadataM55763r.getCountryCode();
        }
        throw new IllegalArgumentException("Invalid region code: " + str);
    }

    /* renamed from: q */
    public Phonemetadata$PhoneMetadata m55762q(int i11) {
        if (!this.f49237h.contains(Integer.valueOf(i11))) {
            return null;
        }
        Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadataMo52680b = this.f49230a.mo52680b(i11);
        m55729j(phonemetadata$PhoneMetadataMo52680b, "Missing metadata for country code " + i11);
        return phonemetadata$PhoneMetadataMo52680b;
    }

    /* renamed from: r */
    public Phonemetadata$PhoneMetadata m55763r(String str) {
        if (!m55743K(str)) {
            return null;
        }
        Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadataMo52679a = this.f49230a.mo52679a(str);
        m55729j(phonemetadata$PhoneMetadataMo52679a, "Missing metadata for region code " + str);
        return phonemetadata$PhoneMetadataMo52679a;
    }

    /* renamed from: s */
    public final Phonemetadata$PhoneMetadata m55764s(int i11, String str) {
        return "001".equals(str) ? m55762q(i11) : m55763r(str);
    }

    /* renamed from: t */
    public String m55765t(Phonenumber$PhoneNumber phonenumber$PhoneNumber) {
        StringBuilder sb2 = new StringBuilder();
        if (phonenumber$PhoneNumber.isItalianLeadingZero() && phonenumber$PhoneNumber.getNumberOfLeadingZeros() > 0) {
            char[] cArr = new char[phonenumber$PhoneNumber.getNumberOfLeadingZeros()];
            Arrays.fill(cArr, '0');
            sb2.append(new String(cArr));
        }
        sb2.append(phonenumber$PhoneNumber.getNationalNumber());
        return sb2.toString();
    }

    /* renamed from: u */
    public Phonemetadata$PhoneNumberDesc m55766u(Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata, PhoneNumberType phoneNumberType) {
        switch (C16840a.f49242c[phoneNumberType.ordinal()]) {
            case 1:
                return phonemetadata$PhoneMetadata.getPremiumRate();
            case 2:
                return phonemetadata$PhoneMetadata.getTollFree();
            case 3:
                return phonemetadata$PhoneMetadata.getMobile();
            case 4:
            case 5:
                return phonemetadata$PhoneMetadata.getFixedLine();
            case 6:
                return phonemetadata$PhoneMetadata.getSharedCost();
            case 7:
                return phonemetadata$PhoneMetadata.getVoip();
            case 8:
                return phonemetadata$PhoneMetadata.getPersonalNumber();
            case 9:
                return phonemetadata$PhoneMetadata.getPager();
            case 10:
                return phonemetadata$PhoneMetadata.getUan();
            case 11:
                return phonemetadata$PhoneMetadata.getVoicemail();
            default:
                return phonemetadata$PhoneMetadata.getGeneralDesc();
        }
    }

    /* renamed from: v */
    public final PhoneNumberType m55767v(String str, Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata) {
        return !m55736D(str, phonemetadata$PhoneMetadata.getGeneralDesc()) ? PhoneNumberType.UNKNOWN : m55736D(str, phonemetadata$PhoneMetadata.getPremiumRate()) ? PhoneNumberType.PREMIUM_RATE : m55736D(str, phonemetadata$PhoneMetadata.getTollFree()) ? PhoneNumberType.TOLL_FREE : m55736D(str, phonemetadata$PhoneMetadata.getSharedCost()) ? PhoneNumberType.SHARED_COST : m55736D(str, phonemetadata$PhoneMetadata.getVoip()) ? PhoneNumberType.VOIP : m55736D(str, phonemetadata$PhoneMetadata.getPersonalNumber()) ? PhoneNumberType.PERSONAL_NUMBER : m55736D(str, phonemetadata$PhoneMetadata.getPager()) ? PhoneNumberType.PAGER : m55736D(str, phonemetadata$PhoneMetadata.getUan()) ? PhoneNumberType.UAN : m55736D(str, phonemetadata$PhoneMetadata.getVoicemail()) ? PhoneNumberType.VOICEMAIL : m55736D(str, phonemetadata$PhoneMetadata.getFixedLine()) ? phonemetadata$PhoneMetadata.getSameMobileAndFixedLinePattern() ? PhoneNumberType.FIXED_LINE_OR_MOBILE : m55736D(str, phonemetadata$PhoneMetadata.getMobile()) ? PhoneNumberType.FIXED_LINE_OR_MOBILE : PhoneNumberType.FIXED_LINE : (phonemetadata$PhoneMetadata.getSameMobileAndFixedLinePattern() || !m55736D(str, phonemetadata$PhoneMetadata.getMobile())) ? PhoneNumberType.UNKNOWN : PhoneNumberType.MOBILE;
    }

    /* renamed from: w */
    public String m55768w(int i11) {
        List list = (List) this.f49232c.get(Integer.valueOf(i11));
        return list == null ? "ZZ" : (String) list.get(0);
    }

    /* renamed from: x */
    public String m55769x(Phonenumber$PhoneNumber phonenumber$PhoneNumber) {
        int countryCode = phonenumber$PhoneNumber.getCountryCode();
        List list = (List) this.f49232c.get(Integer.valueOf(countryCode));
        if (list != null) {
            return list.size() == 1 ? (String) list.get(0) : m55770y(phonenumber$PhoneNumber, list);
        }
        f49212i.log(Level.INFO, "Missing/invalid country_code (" + countryCode + ")");
        return null;
    }

    /* renamed from: y */
    public final String m55770y(Phonenumber$PhoneNumber phonenumber$PhoneNumber, List list) {
        String strM55765t = m55765t(phonenumber$PhoneNumber);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadataM55763r = m55763r(str);
            if (phonemetadata$PhoneMetadataM55763r.hasLeadingDigits()) {
                if (this.f49235f.m55773a(phonemetadata$PhoneMetadataM55763r.getLeadingDigits()).matcher(strM55765t).lookingAt()) {
                    return str;
                }
            } else if (m55767v(strM55765t, phonemetadata$PhoneMetadataM55763r) != PhoneNumberType.UNKNOWN) {
                return str;
            }
        }
        return null;
    }

    /* renamed from: z */
    public final boolean m55771z(int i11) {
        return this.f49232c.containsKey(Integer.valueOf(i11));
    }
}
