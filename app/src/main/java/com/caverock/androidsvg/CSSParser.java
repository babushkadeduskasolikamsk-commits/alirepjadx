package com.caverock.androidsvg;

import android.util.Log;
import com.aliexpress.module.productdesc.service.pojo.Block;
import com.caverock.androidsvg.SVG;
import com.caverock.androidsvg.SVGParser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.time.DurationKt;

/* loaded from: classes4.dex */
public class CSSParser {

    /* renamed from: a */
    public MediaType f26152a;

    /* renamed from: b */
    public Source f26153b;

    /* renamed from: c */
    public boolean f26154c;

    public enum AttribOp {
        EXISTS,
        EQUALS,
        INCLUDES,
        DASHMATCH
    }

    public enum Combinator {
        DESCENDANT,
        CHILD,
        FOLLOWS
    }

    public enum MediaType {
        all,
        aural,
        braille,
        embossed,
        handheld,
        print,
        projection,
        screen,
        speech,
        tty,
        tv
    }

    public enum PseudoClassIdents {
        target,
        root,
        nth_child,
        nth_last_child,
        nth_of_type,
        nth_last_of_type,
        first_child,
        last_child,
        first_of_type,
        last_of_type,
        only_child,
        only_of_type,
        empty,
        not,
        lang,
        link,
        visited,
        hover,
        active,
        focus,
        enabled,
        disabled,
        checked,
        indeterminate,
        UNSUPPORTED;

        private static final Map<String, PseudoClassIdents> cache = new HashMap();

        static {
            for (PseudoClassIdents pseudoClassIdents : values()) {
                if (pseudoClassIdents != UNSUPPORTED) {
                    cache.put(pseudoClassIdents.name().replace('_', '-'), pseudoClassIdents);
                }
            }
        }

        public static PseudoClassIdents fromString(String str) {
            PseudoClassIdents pseudoClassIdents = cache.get(str);
            return pseudoClassIdents != null ? pseudoClassIdents : UNSUPPORTED;
        }
    }

    public enum Source {
        Document,
        RenderOptions
    }

    /* renamed from: com.caverock.androidsvg.CSSParser$a */
    public static /* synthetic */ class C8456a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f26156a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f26157b;

        static {
            int[] iArr = new int[PseudoClassIdents.values().length];
            f26157b = iArr;
            try {
                iArr[PseudoClassIdents.first_child.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26157b[PseudoClassIdents.last_child.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26157b[PseudoClassIdents.only_child.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26157b[PseudoClassIdents.first_of_type.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26157b[PseudoClassIdents.last_of_type.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26157b[PseudoClassIdents.only_of_type.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26157b[PseudoClassIdents.root.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26157b[PseudoClassIdents.empty.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26157b[PseudoClassIdents.nth_child.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f26157b[PseudoClassIdents.nth_last_child.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f26157b[PseudoClassIdents.nth_of_type.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f26157b[PseudoClassIdents.nth_last_of_type.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f26157b[PseudoClassIdents.not.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f26157b[PseudoClassIdents.target.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f26157b[PseudoClassIdents.lang.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f26157b[PseudoClassIdents.link.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f26157b[PseudoClassIdents.visited.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f26157b[PseudoClassIdents.hover.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f26157b[PseudoClassIdents.active.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f26157b[PseudoClassIdents.focus.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f26157b[PseudoClassIdents.enabled.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f26157b[PseudoClassIdents.disabled.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f26157b[PseudoClassIdents.checked.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f26157b[PseudoClassIdents.indeterminate.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            int[] iArr2 = new int[AttribOp.values().length];
            f26156a = iArr2;
            try {
                iArr2[AttribOp.EQUALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f26156a[AttribOp.INCLUDES.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f26156a[AttribOp.DASHMATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* renamed from: com.caverock.androidsvg.CSSParser$b */
    public static class C8457b {

        /* renamed from: a */
        public final String f26158a;

        /* renamed from: b */
        public final AttribOp f26159b;

        /* renamed from: c */
        public final String f26160c;

        public C8457b(String str, AttribOp attribOp, String str2) {
            this.f26158a = str;
            this.f26159b = attribOp;
            this.f26160c = str2;
        }
    }

    /* renamed from: com.caverock.androidsvg.CSSParser$c */
    public static class C8458c extends SVGParser.C8536g {

        /* renamed from: com.caverock.androidsvg.CSSParser$c$a */
        public static class a {

            /* renamed from: a */
            public int f26161a;

            /* renamed from: b */
            public int f26162b;

            public a(int i11, int i12) {
                this.f26161a = i11;
                this.f26162b = i12;
            }
        }

        public C8458c(String str) {
            super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
        }

        /* renamed from: C */
        public final int m31970C(int i11) {
            if (i11 >= 48 && i11 <= 57) {
                return i11 - 48;
            }
            if (i11 >= 65 && i11 <= 70) {
                return i11 - 55;
            }
            if (i11 < 97 || i11 > 102) {
                return -1;
            }
            return i11 - 87;
        }

        /* renamed from: D */
        public final a m31971D() {
            C8538a c8538aM32231c;
            a aVar;
            if (m32211h()) {
                return null;
            }
            int i11 = this.f26419b;
            if (!m32209f('(')) {
                return null;
            }
            m32203A();
            int i12 = 1;
            if (m32210g("odd")) {
                aVar = new a(2, 1);
            } else {
                if (m32210g("even")) {
                    aVar = new a(2, 0);
                } else {
                    int i13 = (!m32209f('+') && m32209f('-')) ? -1 : 1;
                    C8538a c8538aM32231c2 = C8538a.m32231c(this.f26418a, this.f26419b, this.f26420c, false);
                    if (c8538aM32231c2 != null) {
                        this.f26419b = c8538aM32231c2.m32232a();
                    }
                    if (m32209f('n') || m32209f('N')) {
                        if (c8538aM32231c2 == null) {
                            c8538aM32231c2 = new C8538a(1L, this.f26419b);
                        }
                        m32203A();
                        boolean zM32209f = m32209f('+');
                        if (!zM32209f && (zM32209f = m32209f('-'))) {
                            i12 = -1;
                        }
                        if (zM32209f) {
                            m32203A();
                            c8538aM32231c = C8538a.m32231c(this.f26418a, this.f26419b, this.f26420c, false);
                            if (c8538aM32231c == null) {
                                this.f26419b = i11;
                                return null;
                            }
                            this.f26419b = c8538aM32231c.m32232a();
                            int i14 = i12;
                            i12 = i13;
                            i13 = i14;
                        } else {
                            int i15 = i12;
                            i12 = i13;
                            i13 = i15;
                            c8538aM32231c = null;
                        }
                    } else {
                        c8538aM32231c = c8538aM32231c2;
                        c8538aM32231c2 = null;
                    }
                    aVar = new a(c8538aM32231c2 == null ? 0 : i12 * c8538aM32231c2.m32233d(), c8538aM32231c != null ? i13 * c8538aM32231c.m32233d() : 0);
                }
            }
            m32203A();
            if (m32209f(')')) {
                return aVar;
            }
            this.f26419b = i11;
            return null;
        }

        /* renamed from: E */
        public final String m31972E() {
            if (m32211h()) {
                return null;
            }
            String strM32220q = m32220q();
            return strM32220q != null ? strM32220q : m31975H();
        }

        /* renamed from: F */
        public String m31973F() {
            int iM31970C;
            if (m32211h()) {
                return null;
            }
            char cCharAt = this.f26418a.charAt(this.f26419b);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            this.f26419b++;
            int iIntValue = m32215l().intValue();
            while (iIntValue != -1 && iIntValue != cCharAt) {
                if (iIntValue == 92) {
                    iIntValue = m32215l().intValue();
                    if (iIntValue != -1) {
                        if (iIntValue == 10 || iIntValue == 13 || iIntValue == 12) {
                            iIntValue = m32215l().intValue();
                        } else {
                            int iM31970C2 = m31970C(iIntValue);
                            if (iM31970C2 != -1) {
                                for (int i11 = 1; i11 <= 5 && (iM31970C = m31970C((iIntValue = m32215l().intValue()))) != -1; i11++) {
                                    iM31970C2 = (iM31970C2 * 16) + iM31970C;
                                }
                                sb2.append((char) iM31970C2);
                            }
                        }
                    }
                }
                sb2.append((char) iIntValue);
                iIntValue = m32215l().intValue();
            }
            return sb2.toString();
        }

        /* renamed from: G */
        public final List m31974G() {
            if (m32211h()) {
                return null;
            }
            int i11 = this.f26419b;
            if (!m32209f('(')) {
                return null;
            }
            m32203A();
            ArrayList arrayList = null;
            do {
                String strM31975H = m31975H();
                if (strM31975H == null) {
                    this.f26419b = i11;
                    return null;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strM31975H);
                m32203A();
            } while (m32229z());
            if (m32209f(')')) {
                return arrayList;
            }
            this.f26419b = i11;
            return null;
        }

        /* renamed from: H */
        public String m31975H() {
            int iM31983P = m31983P();
            int i11 = this.f26419b;
            if (iM31983P == i11) {
                return null;
            }
            String strSubstring = this.f26418a.substring(i11, iM31983P);
            this.f26419b = iM31983P;
            return strSubstring;
        }

        /* renamed from: I */
        public String m31976I() {
            char cCharAt;
            int iM31970C;
            StringBuilder sb2 = new StringBuilder();
            while (!m32211h() && (cCharAt = this.f26418a.charAt(this.f26419b)) != '\'' && cCharAt != '\"' && cCharAt != '(' && cCharAt != ')' && !m32214k(cCharAt) && !Character.isISOControl((int) cCharAt)) {
                this.f26419b++;
                if (cCharAt == '\\') {
                    if (!m32211h()) {
                        String str = this.f26418a;
                        int i11 = this.f26419b;
                        this.f26419b = i11 + 1;
                        cCharAt = str.charAt(i11);
                        if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\f') {
                            int iM31970C2 = m31970C(cCharAt);
                            if (iM31970C2 != -1) {
                                for (int i12 = 1; i12 <= 5 && !m32211h() && (iM31970C = m31970C(this.f26418a.charAt(this.f26419b))) != -1; i12++) {
                                    this.f26419b++;
                                    iM31970C2 = (iM31970C2 * 16) + iM31970C;
                                }
                                sb2.append((char) iM31970C2);
                            }
                        }
                    }
                }
                sb2.append(cCharAt);
            }
            if (sb2.length() == 0) {
                return null;
            }
            return sb2.toString();
        }

        /* renamed from: J */
        public String m31977J() {
            if (m32211h()) {
                return null;
            }
            int i11 = this.f26419b;
            int iCharAt = this.f26418a.charAt(i11);
            int i12 = i11;
            while (iCharAt != -1 && iCharAt != 59 && iCharAt != 125 && iCharAt != 33 && !m32213j(iCharAt)) {
                if (!m32214k(iCharAt)) {
                    i12 = this.f26419b + 1;
                }
                iCharAt = m32204a();
            }
            if (this.f26419b > i11) {
                return this.f26418a.substring(i11, i12);
            }
            this.f26419b = i11;
            return null;
        }

        /* renamed from: K */
        public final List m31978K() {
            List list;
            List list2;
            if (m32211h()) {
                return null;
            }
            int i11 = this.f26419b;
            if (!m32209f('(')) {
                return null;
            }
            m32203A();
            List listM31979L = m31979L();
            if (listM31979L == null) {
                this.f26419b = i11;
                return null;
            }
            if (!m32209f(')')) {
                this.f26419b = i11;
                return null;
            }
            Iterator it = listM31979L.iterator();
            while (it.hasNext() && (list = ((C8470o) it.next()).f26177a) != null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext() && (list2 = ((C8471p) it2.next()).f26182d) != null) {
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        if (((InterfaceC8459d) it3.next()) instanceof C8462g) {
                            return null;
                        }
                    }
                }
            }
            return listM31979L;
        }

        /* renamed from: L */
        public final List m31979L() {
            C8456a c8456a = null;
            if (m32211h()) {
                return null;
            }
            ArrayList arrayList = new ArrayList(1);
            C8470o c8470o = new C8470o(c8456a);
            while (!m32211h() && m31980M(c8470o)) {
                if (m32229z()) {
                    arrayList.add(c8470o);
                    c8470o = new C8470o(c8456a);
                }
            }
            if (!c8470o.m31997f()) {
                arrayList.add(c8470o);
            }
            return arrayList;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
        /* renamed from: M */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean m31980M(com.caverock.androidsvg.CSSParser.C8470o r11) throws com.caverock.androidsvg.CSSParseException {
            /*
                Method dump skipped, instructions count: 310
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.CSSParser.C8458c.m31980M(com.caverock.androidsvg.CSSParser$o):boolean");
        }

        /* renamed from: N */
        public String m31981N() {
            if (m32211h()) {
                return null;
            }
            int i11 = this.f26419b;
            if (!m32210g("url(")) {
                return null;
            }
            m32203A();
            String strM31973F = m31973F();
            if (strM31973F == null) {
                strM31973F = m31976I();
            }
            if (strM31973F == null) {
                this.f26419b = i11;
                return null;
            }
            m32203A();
            if (m32211h() || m32210g(")")) {
                return strM31973F;
            }
            this.f26419b = i11;
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: O */
        public final void m31982O(C8470o c8470o, C8471p c8471p) throws CSSParseException {
            InterfaceC8459d c8464i;
            C8460e c8460e;
            C8460e c8460e2;
            String strM31975H = m31975H();
            if (strM31975H == null) {
                throw new CSSParseException("Invalid pseudo class");
            }
            PseudoClassIdents pseudoClassIdentsFromString = PseudoClassIdents.fromString(strM31975H);
            C8456a c8456a = null;
            switch (C8456a.f26157b[pseudoClassIdentsFromString.ordinal()]) {
                case 1:
                    C8460e c8460e3 = new C8460e(0, 1, true, false, null);
                    c8470o.m31993b();
                    c8460e2 = c8460e3;
                    c8464i = c8460e2;
                    c8471p.m32000b(c8464i);
                    return;
                case 2:
                    C8460e c8460e4 = new C8460e(0, 1, false, false, null);
                    c8470o.m31993b();
                    c8464i = c8460e4;
                    c8471p.m32000b(c8464i);
                    return;
                case 3:
                    c8464i = new C8464i(false, null);
                    c8470o.m31993b();
                    c8471p.m32000b(c8464i);
                    return;
                case 4:
                    c8460e = new C8460e(0, 1, true, true, c8471p.f26180b);
                    c8470o.m31993b();
                    c8464i = c8460e;
                    c8471p.m32000b(c8464i);
                    return;
                case 5:
                    C8460e c8460e5 = new C8460e(0, 1, false, true, c8471p.f26180b);
                    c8470o.m31993b();
                    c8464i = c8460e5;
                    c8471p.m32000b(c8464i);
                    return;
                case 6:
                    c8464i = new C8464i(true, c8471p.f26180b);
                    c8470o.m31993b();
                    c8471p.m32000b(c8464i);
                    return;
                case 7:
                    c8464i = new C8465j(c8456a);
                    c8470o.m31993b();
                    c8471p.m32000b(c8464i);
                    return;
                case 8:
                    c8464i = new C8461f(c8456a);
                    c8470o.m31993b();
                    c8471p.m32000b(c8464i);
                    return;
                case 9:
                case 10:
                case 11:
                case 12:
                    boolean z11 = pseudoClassIdentsFromString == PseudoClassIdents.nth_child || pseudoClassIdentsFromString == PseudoClassIdents.nth_of_type;
                    boolean z12 = pseudoClassIdentsFromString == PseudoClassIdents.nth_of_type || pseudoClassIdentsFromString == PseudoClassIdents.nth_last_of_type;
                    a aVarM31971D = m31971D();
                    if (aVarM31971D == null) {
                        throw new CSSParseException("Invalid or missing parameter section for pseudo class: " + strM31975H);
                    }
                    c8460e = new C8460e(aVarM31971D.f26161a, aVarM31971D.f26162b, z11, z12, c8471p.f26180b);
                    c8470o.m31993b();
                    c8464i = c8460e;
                    c8471p.m32000b(c8464i);
                    return;
                case 13:
                    List listM31978K = m31978K();
                    if (listM31978K == null) {
                        throw new CSSParseException("Invalid or missing parameter section for pseudo class: " + strM31975H);
                    }
                    C8462g c8462g = new C8462g(listM31978K);
                    c8470o.f26178b = c8462g.m31985b();
                    c8460e2 = c8462g;
                    c8464i = c8460e2;
                    c8471p.m32000b(c8464i);
                    return;
                case 14:
                    c8464i = new C8466k(c8456a);
                    c8470o.m31993b();
                    c8471p.m32000b(c8464i);
                    return;
                case 15:
                    m31974G();
                    c8464i = new C8463h(strM31975H);
                    c8470o.m31993b();
                    c8471p.m32000b(c8464i);
                    return;
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    c8464i = new C8463h(strM31975H);
                    c8470o.m31993b();
                    c8471p.m32000b(c8464i);
                    return;
                default:
                    throw new CSSParseException("Unsupported pseudo class: " + strM31975H);
            }
        }

        /* renamed from: P */
        public final int m31983P() {
            int i11;
            if (m32211h()) {
                return this.f26419b;
            }
            int i12 = this.f26419b;
            int iCharAt = this.f26418a.charAt(i12);
            if (iCharAt == 45) {
                iCharAt = m32204a();
            }
            if ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 97 || iCharAt > 122) && iCharAt != 95)) {
                i11 = i12;
            } else {
                int iM32204a = m32204a();
                while (true) {
                    if ((iM32204a < 65 || iM32204a > 90) && ((iM32204a < 97 || iM32204a > 122) && !((iM32204a >= 48 && iM32204a <= 57) || iM32204a == 45 || iM32204a == 95))) {
                        break;
                    }
                    iM32204a = m32204a();
                }
                i11 = this.f26419b;
            }
            this.f26419b = i12;
            return i11;
        }
    }

    /* renamed from: com.caverock.androidsvg.CSSParser$d */
    public interface InterfaceC8459d {
        /* renamed from: a */
        boolean mo31984a(C8468m c8468m, SVG.AbstractC8494j0 abstractC8494j0);
    }

    /* renamed from: com.caverock.androidsvg.CSSParser$e */
    public static class C8460e implements InterfaceC8459d {

        /* renamed from: a */
        public int f26163a;

        /* renamed from: b */
        public int f26164b;

        /* renamed from: c */
        public boolean f26165c;

        /* renamed from: d */
        public boolean f26166d;

        /* renamed from: e */
        public String f26167e;

        public C8460e(int i11, int i12, boolean z11, boolean z12, String str) {
            this.f26163a = i11;
            this.f26164b = i12;
            this.f26165c = z11;
            this.f26166d = z12;
            this.f26167e = str;
        }

        @Override // com.caverock.androidsvg.CSSParser.InterfaceC8459d
        /* renamed from: a */
        public boolean mo31984a(C8468m c8468m, SVG.AbstractC8494j0 abstractC8494j0) {
            int i11;
            int i12;
            String strMo32032o = (this.f26166d && this.f26167e == null) ? abstractC8494j0.mo32032o() : this.f26167e;
            SVG.InterfaceC8490h0 interfaceC8490h0 = abstractC8494j0.f26317b;
            if (interfaceC8490h0 != null) {
                Iterator it = interfaceC8490h0.mo32039a().iterator();
                i11 = 0;
                i12 = 0;
                while (it.hasNext()) {
                    SVG.AbstractC8494j0 abstractC8494j02 = (SVG.AbstractC8494j0) ((SVG.C8498l0) it.next());
                    if (abstractC8494j02 == abstractC8494j0) {
                        i11 = i12;
                    }
                    if (strMo32032o == null || abstractC8494j02.mo32032o().equals(strMo32032o)) {
                        i12++;
                    }
                }
            } else {
                i11 = 0;
                i12 = 1;
            }
            int i13 = this.f26165c ? i11 + 1 : i12 - i11;
            int i14 = this.f26163a;
            if (i14 == 0) {
                return i13 == this.f26164b;
            }
            int i15 = this.f26164b;
            return (i13 - i15) % i14 == 0 && (Integer.signum(i13 - i15) == 0 || Integer.signum(i13 - this.f26164b) == Integer.signum(this.f26163a));
        }

        public String toString() {
            String str = this.f26165c ? "" : "last-";
            return this.f26166d ? String.format("nth-%schild(%dn%+d of type <%s>)", str, Integer.valueOf(this.f26163a), Integer.valueOf(this.f26164b), this.f26167e) : String.format("nth-%schild(%dn%+d)", str, Integer.valueOf(this.f26163a), Integer.valueOf(this.f26164b));
        }
    }

    /* renamed from: com.caverock.androidsvg.CSSParser$f */
    public static class C8461f implements InterfaceC8459d {
        public C8461f() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.caverock.androidsvg.CSSParser.InterfaceC8459d
        /* renamed from: a */
        public boolean mo31984a(C8468m c8468m, SVG.AbstractC8494j0 abstractC8494j0) {
            return !(abstractC8494j0 instanceof SVG.InterfaceC8490h0) || ((SVG.InterfaceC8490h0) abstractC8494j0).mo32039a().size() == 0;
        }

        public String toString() {
            return "empty";
        }

        public /* synthetic */ C8461f(C8456a c8456a) {
            this();
        }
    }

    /* renamed from: com.caverock.androidsvg.CSSParser$g */
    public static class C8462g implements InterfaceC8459d {

        /* renamed from: a */
        public List f26168a;

        public C8462g(List list) {
            this.f26168a = list;
        }

        @Override // com.caverock.androidsvg.CSSParser.InterfaceC8459d
        /* renamed from: a */
        public boolean mo31984a(C8468m c8468m, SVG.AbstractC8494j0 abstractC8494j0) {
            Iterator it = this.f26168a.iterator();
            while (it.hasNext()) {
                if (CSSParser.m31959l(c8468m, (C8470o) it.next(), abstractC8494j0)) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: b */
        public int m31985b() {
            Iterator it = this.f26168a.iterator();
            int i11 = Integer.MIN_VALUE;
            while (it.hasNext()) {
                int i12 = ((C8470o) it.next()).f26178b;
                if (i12 > i11) {
                    i11 = i12;
                }
            }
            return i11;
        }

        public String toString() {
            return "not(" + this.f26168a + ")";
        }
    }

    /* renamed from: com.caverock.androidsvg.CSSParser$h */
    public static class C8463h implements InterfaceC8459d {

        /* renamed from: a */
        public String f26169a;

        public C8463h(String str) {
            this.f26169a = str;
        }

        @Override // com.caverock.androidsvg.CSSParser.InterfaceC8459d
        /* renamed from: a */
        public boolean mo31984a(C8468m c8468m, SVG.AbstractC8494j0 abstractC8494j0) {
            return false;
        }

        public String toString() {
            return this.f26169a;
        }
    }

    /* renamed from: com.caverock.androidsvg.CSSParser$i */
    public static class C8464i implements InterfaceC8459d {

        /* renamed from: a */
        public boolean f26170a;

        /* renamed from: b */
        public String f26171b;

        public C8464i(boolean z11, String str) {
            this.f26170a = z11;
            this.f26171b = str;
        }

        @Override // com.caverock.androidsvg.CSSParser.InterfaceC8459d
        /* renamed from: a */
        public boolean mo31984a(C8468m c8468m, SVG.AbstractC8494j0 abstractC8494j0) {
            int i11;
            String strMo32032o = (this.f26170a && this.f26171b == null) ? abstractC8494j0.mo32032o() : this.f26171b;
            SVG.InterfaceC8490h0 interfaceC8490h0 = abstractC8494j0.f26317b;
            if (interfaceC8490h0 != null) {
                Iterator it = interfaceC8490h0.mo32039a().iterator();
                i11 = 0;
                while (it.hasNext()) {
                    SVG.AbstractC8494j0 abstractC8494j02 = (SVG.AbstractC8494j0) ((SVG.C8498l0) it.next());
                    if (strMo32032o == null || abstractC8494j02.mo32032o().equals(strMo32032o)) {
                        i11++;
                    }
                }
            } else {
                i11 = 1;
            }
            return i11 == 1;
        }

        public String toString() {
            return this.f26170a ? String.format("only-of-type <%s>", this.f26171b) : String.format("only-child", new Object[0]);
        }
    }

    /* renamed from: com.caverock.androidsvg.CSSParser$j */
    public static class C8465j implements InterfaceC8459d {
        public C8465j() {
        }

        @Override // com.caverock.androidsvg.CSSParser.InterfaceC8459d
        /* renamed from: a */
        public boolean mo31984a(C8468m c8468m, SVG.AbstractC8494j0 abstractC8494j0) {
            return abstractC8494j0.f26317b == null;
        }

        public String toString() {
            return "root";
        }

        public /* synthetic */ C8465j(C8456a c8456a) {
            this();
        }
    }

    /* renamed from: com.caverock.androidsvg.CSSParser$k */
    public static class C8466k implements InterfaceC8459d {
        public C8466k() {
        }

        @Override // com.caverock.androidsvg.CSSParser.InterfaceC8459d
        /* renamed from: a */
        public boolean mo31984a(C8468m c8468m, SVG.AbstractC8494j0 abstractC8494j0) {
            return c8468m != null && abstractC8494j0 == c8468m.f26175a;
        }

        public String toString() {
            return "target";
        }

        public /* synthetic */ C8466k(C8456a c8456a) {
            this();
        }
    }

    /* renamed from: com.caverock.androidsvg.CSSParser$l */
    public static class C8467l {

        /* renamed from: a */
        public C8470o f26172a;

        /* renamed from: b */
        public SVG.Style f26173b;

        /* renamed from: c */
        public Source f26174c;

        public C8467l(C8470o c8470o, SVG.Style style, Source source) {
            this.f26172a = c8470o;
            this.f26173b = style;
            this.f26174c = source;
        }

        public String toString() {
            return String.valueOf(this.f26172a) + " {...} (src=" + this.f26174c + ")";
        }
    }

    /* renamed from: com.caverock.androidsvg.CSSParser$m */
    public static class C8468m {

        /* renamed from: a */
        public SVG.AbstractC8494j0 f26175a;

        public String toString() {
            SVG.AbstractC8494j0 abstractC8494j0 = this.f26175a;
            return abstractC8494j0 != null ? String.format("<%s id=\"%s\">", abstractC8494j0.mo32032o(), this.f26175a.f26305c) : "";
        }
    }

    /* renamed from: com.caverock.androidsvg.CSSParser$n */
    public static class C8469n {

        /* renamed from: a */
        public List f26176a = null;

        /* renamed from: a */
        public void m31986a(C8467l c8467l) {
            if (this.f26176a == null) {
                this.f26176a = new ArrayList();
            }
            for (int i11 = 0; i11 < this.f26176a.size(); i11++) {
                if (((C8467l) this.f26176a.get(i11)).f26172a.f26178b > c8467l.f26172a.f26178b) {
                    this.f26176a.add(i11, c8467l);
                    return;
                }
            }
            this.f26176a.add(c8467l);
        }

        /* renamed from: b */
        public void m31987b(C8469n c8469n) {
            if (c8469n.f26176a == null) {
                return;
            }
            if (this.f26176a == null) {
                this.f26176a = new ArrayList(c8469n.f26176a.size());
            }
            Iterator it = c8469n.f26176a.iterator();
            while (it.hasNext()) {
                m31986a((C8467l) it.next());
            }
        }

        /* renamed from: c */
        public List m31988c() {
            return this.f26176a;
        }

        /* renamed from: d */
        public boolean m31989d() {
            List list = this.f26176a;
            return list == null || list.isEmpty();
        }

        /* renamed from: e */
        public void m31990e(Source source) {
            List list = this.f26176a;
            if (list == null) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C8467l) it.next()).f26174c == source) {
                    it.remove();
                }
            }
        }

        /* renamed from: f */
        public int m31991f() {
            List list = this.f26176a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public String toString() {
            if (this.f26176a == null) {
                return "";
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator it = this.f26176a.iterator();
            while (it.hasNext()) {
                sb2.append(((C8467l) it.next()).toString());
                sb2.append('\n');
            }
            return sb2.toString();
        }
    }

    /* renamed from: com.caverock.androidsvg.CSSParser$p */
    public static class C8471p {

        /* renamed from: a */
        public Combinator f26179a;

        /* renamed from: b */
        public String f26180b;

        /* renamed from: c */
        public List f26181c = null;

        /* renamed from: d */
        public List f26182d = null;

        public C8471p(Combinator combinator, String str) {
            this.f26179a = null;
            this.f26180b = null;
            this.f26179a = combinator == null ? Combinator.DESCENDANT : combinator;
            this.f26180b = str;
        }

        /* renamed from: a */
        public void m31999a(String str, AttribOp attribOp, String str2) {
            if (this.f26181c == null) {
                this.f26181c = new ArrayList();
            }
            this.f26181c.add(new C8457b(str, attribOp, str2));
        }

        /* renamed from: b */
        public void m32000b(InterfaceC8459d interfaceC8459d) {
            if (this.f26182d == null) {
                this.f26182d = new ArrayList();
            }
            this.f26182d.add(interfaceC8459d);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            Combinator combinator = this.f26179a;
            if (combinator == Combinator.CHILD) {
                sb2.append("> ");
            } else if (combinator == Combinator.FOLLOWS) {
                sb2.append("+ ");
            }
            String str = this.f26180b;
            if (str == null) {
                str = "*";
            }
            sb2.append(str);
            List<C8457b> list = this.f26181c;
            if (list != null) {
                for (C8457b c8457b : list) {
                    sb2.append('[');
                    sb2.append(c8457b.f26158a);
                    int i11 = C8456a.f26156a[c8457b.f26159b.ordinal()];
                    if (i11 == 1) {
                        sb2.append('=');
                        sb2.append(c8457b.f26160c);
                    } else if (i11 == 2) {
                        sb2.append("~=");
                        sb2.append(c8457b.f26160c);
                    } else if (i11 == 3) {
                        sb2.append("|=");
                        sb2.append(c8457b.f26160c);
                    }
                    sb2.append(']');
                }
            }
            List<InterfaceC8459d> list2 = this.f26182d;
            if (list2 != null) {
                for (InterfaceC8459d interfaceC8459d : list2) {
                    sb2.append(':');
                    sb2.append(interfaceC8459d);
                }
            }
            return sb2.toString();
        }
    }

    public CSSParser(Source source) {
        this(MediaType.screen, source);
    }

    /* renamed from: a */
    public static int m31953a(List list, int i11, SVG.AbstractC8494j0 abstractC8494j0) {
        int i12 = 0;
        if (i11 < 0) {
            return 0;
        }
        Object obj = list.get(i11);
        SVG.InterfaceC8490h0 interfaceC8490h0 = abstractC8494j0.f26317b;
        if (obj != interfaceC8490h0) {
            return -1;
        }
        Iterator it = interfaceC8490h0.mo32039a().iterator();
        while (it.hasNext()) {
            if (((SVG.C8498l0) it.next()) == abstractC8494j0) {
                return i12;
            }
            i12++;
        }
        return -1;
    }

    /* renamed from: b */
    public static boolean m31954b(String str, MediaType mediaType) {
        C8458c c8458c = new C8458c(str);
        c8458c.m32203A();
        return m31955c(m31957h(c8458c), mediaType);
    }

    /* renamed from: c */
    public static boolean m31955c(List list, MediaType mediaType) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaType mediaType2 = (MediaType) it.next();
            if (mediaType2 == MediaType.all || mediaType2 == mediaType) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static List m31956f(String str) {
        C8458c c8458c = new C8458c(str);
        ArrayList arrayList = null;
        while (!c8458c.m32211h()) {
            String strM32221r = c8458c.m32221r();
            if (strM32221r != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strM32221r);
                c8458c.m32203A();
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public static List m31957h(C8458c c8458c) {
        String strM32226w;
        ArrayList arrayList = new ArrayList();
        while (!c8458c.m32211h() && (strM32226w = c8458c.m32226w()) != null) {
            try {
                arrayList.add(MediaType.valueOf(strM32226w));
            } catch (IllegalArgumentException unused) {
            }
            if (!c8458c.m32229z()) {
                break;
            }
        }
        return arrayList;
    }

    /* renamed from: k */
    public static boolean m31958k(C8468m c8468m, C8470o c8470o, int i11, List list, int i12, SVG.AbstractC8494j0 abstractC8494j0) {
        C8471p c8471pM31996e = c8470o.m31996e(i11);
        if (!m31961n(c8468m, c8471pM31996e, list, i12, abstractC8494j0)) {
            return false;
        }
        Combinator combinator = c8471pM31996e.f26179a;
        if (combinator == Combinator.DESCENDANT) {
            if (i11 == 0) {
                return true;
            }
            while (i12 >= 0) {
                if (m31960m(c8468m, c8470o, i11 - 1, list, i12)) {
                    return true;
                }
                i12--;
            }
            return false;
        }
        if (combinator == Combinator.CHILD) {
            return m31960m(c8468m, c8470o, i11 - 1, list, i12);
        }
        int iM31953a = m31953a(list, i12, abstractC8494j0);
        if (iM31953a <= 0) {
            return false;
        }
        return m31958k(c8468m, c8470o, i11 - 1, list, i12, (SVG.AbstractC8494j0) abstractC8494j0.f26317b.mo32039a().get(iM31953a - 1));
    }

    /* renamed from: l */
    public static boolean m31959l(C8468m c8468m, C8470o c8470o, SVG.AbstractC8494j0 abstractC8494j0) {
        ArrayList arrayList = new ArrayList();
        for (Object obj = abstractC8494j0.f26317b; obj != null; obj = ((SVG.C8498l0) obj).f26317b) {
            arrayList.add(0, obj);
        }
        int size = arrayList.size() - 1;
        return c8470o.m31998g() == 1 ? m31961n(c8468m, c8470o.m31996e(0), arrayList, size, abstractC8494j0) : m31958k(c8468m, c8470o, c8470o.m31998g() - 1, arrayList, size, abstractC8494j0);
    }

    /* renamed from: m */
    public static boolean m31960m(C8468m c8468m, C8470o c8470o, int i11, List list, int i12) {
        C8471p c8471pM31996e = c8470o.m31996e(i11);
        SVG.AbstractC8494j0 abstractC8494j0 = (SVG.AbstractC8494j0) list.get(i12);
        if (!m31961n(c8468m, c8471pM31996e, list, i12, abstractC8494j0)) {
            return false;
        }
        Combinator combinator = c8471pM31996e.f26179a;
        if (combinator == Combinator.DESCENDANT) {
            if (i11 == 0) {
                return true;
            }
            while (i12 > 0) {
                i12--;
                if (m31960m(c8468m, c8470o, i11 - 1, list, i12)) {
                    return true;
                }
            }
            return false;
        }
        if (combinator == Combinator.CHILD) {
            return m31960m(c8468m, c8470o, i11 - 1, list, i12 - 1);
        }
        int iM31953a = m31953a(list, i12, abstractC8494j0);
        if (iM31953a <= 0) {
            return false;
        }
        return m31958k(c8468m, c8470o, i11 - 1, list, i12, (SVG.AbstractC8494j0) abstractC8494j0.f26317b.mo32039a().get(iM31953a - 1));
    }

    /* renamed from: n */
    public static boolean m31961n(C8468m c8468m, C8471p c8471p, List list, int i11, SVG.AbstractC8494j0 abstractC8494j0) {
        List list2;
        String str = c8471p.f26180b;
        if (str != null && !str.equals(abstractC8494j0.mo32032o().toLowerCase(Locale.US))) {
            return false;
        }
        List<C8457b> list3 = c8471p.f26181c;
        if (list3 != null) {
            for (C8457b c8457b : list3) {
                String str2 = c8457b.f26158a;
                str2.getClass();
                if (str2.equals("id")) {
                    if (!c8457b.f26160c.equals(abstractC8494j0.f26305c)) {
                        return false;
                    }
                } else if (!str2.equals("class") || (list2 = abstractC8494j0.f26309g) == null || !list2.contains(c8457b.f26160c)) {
                    return false;
                }
            }
        }
        List list4 = c8471p.f26182d;
        if (list4 == null) {
            return true;
        }
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            if (!((InterfaceC8459d) it.next()).mo31984a(c8468m, abstractC8494j0)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: p */
    public static void m31962p(String str, Object... objArr) {
        String.format(str, objArr);
    }

    /* renamed from: d */
    public C8469n m31963d(String str) {
        C8458c c8458c = new C8458c(str);
        c8458c.m32203A();
        return m31967j(c8458c);
    }

    /* renamed from: e */
    public final void m31964e(C8469n c8469n, C8458c c8458c) throws CSSParseException {
        String strM31975H = c8458c.m31975H();
        c8458c.m32203A();
        if (strM31975H == null) {
            throw new CSSParseException("Invalid '@' rule");
        }
        if (!this.f26154c && strM31975H.equals(Block.BLOCK_TYPE_MEDIA)) {
            List listM31957h = m31957h(c8458c);
            if (!c8458c.m32209f('{')) {
                throw new CSSParseException("Invalid @media rule: missing rule set");
            }
            c8458c.m32203A();
            if (m31955c(listM31957h, this.f26152a)) {
                this.f26154c = true;
                c8469n.m31987b(m31967j(c8458c));
                this.f26154c = false;
            } else {
                m31967j(c8458c);
            }
            if (!c8458c.m32211h() && !c8458c.m32209f('}')) {
                throw new CSSParseException("Invalid @media rule: expected '}' at end of rule set");
            }
        } else if (this.f26154c || !strM31975H.equals("import")) {
            m31962p("Ignoring @%s rule", strM31975H);
            m31968o(c8458c);
        } else {
            String strM31981N = c8458c.m31981N();
            if (strM31981N == null) {
                strM31981N = c8458c.m31973F();
            }
            if (strM31981N == null) {
                throw new CSSParseException("Invalid @import rule: expected string or url()");
            }
            c8458c.m32203A();
            m31957h(c8458c);
            if (!c8458c.m32211h() && !c8458c.m32209f(';')) {
                throw new CSSParseException("Invalid @media rule: expected '}' at end of rule set");
            }
            SVG.m32003k();
        }
        c8458c.m32203A();
    }

    /* renamed from: g */
    public final SVG.Style m31965g(C8458c c8458c) throws CSSParseException {
        SVG.Style style = new SVG.Style();
        do {
            String strM31975H = c8458c.m31975H();
            c8458c.m32203A();
            if (!c8458c.m32209f(':')) {
                throw new CSSParseException("Expected ':'");
            }
            c8458c.m32203A();
            String strM31977J = c8458c.m31977J();
            if (strM31977J == null) {
                throw new CSSParseException("Expected property value");
            }
            c8458c.m32203A();
            if (c8458c.m32209f('!')) {
                c8458c.m32203A();
                if (!c8458c.m32210g("important")) {
                    throw new CSSParseException("Malformed rule set: found unexpected '!'");
                }
                c8458c.m32203A();
            }
            c8458c.m32209f(';');
            SVGParser.m32095S0(style, strM31975H, strM31977J);
            c8458c.m32203A();
            if (c8458c.m32211h()) {
                break;
            }
        } while (!c8458c.m32209f('}'));
        return style;
    }

    /* renamed from: i */
    public final boolean m31966i(C8469n c8469n, C8458c c8458c) throws CSSParseException {
        List listM31979L = c8458c.m31979L();
        if (listM31979L == null || listM31979L.isEmpty()) {
            return false;
        }
        if (!c8458c.m32209f('{')) {
            throw new CSSParseException("Malformed rule block: expected '{'");
        }
        c8458c.m32203A();
        SVG.Style styleM31965g = m31965g(c8458c);
        c8458c.m32203A();
        Iterator it = listM31979L.iterator();
        while (it.hasNext()) {
            c8469n.m31986a(new C8467l((C8470o) it.next(), styleM31965g, this.f26153b));
        }
        return true;
    }

    /* renamed from: j */
    public final C8469n m31967j(C8458c c8458c) {
        C8469n c8469n = new C8469n();
        while (!c8458c.m32211h()) {
            try {
                if (!c8458c.m32210g("<!--") && !c8458c.m32210g("-->")) {
                    if (!c8458c.m32209f('@')) {
                        if (!m31966i(c8469n, c8458c)) {
                            break;
                        }
                    } else {
                        m31964e(c8469n, c8458c);
                    }
                }
            } catch (CSSParseException e11) {
                Log.e("CSSParser", "CSS parser terminated early due to error: " + e11.getMessage());
                return c8469n;
            }
        }
        return c8469n;
    }

    /* renamed from: o */
    public final void m31968o(C8458c c8458c) {
        int i11 = 0;
        while (!c8458c.m32211h()) {
            int iIntValue = c8458c.m32215l().intValue();
            if (iIntValue == 59 && i11 == 0) {
                return;
            }
            if (iIntValue == 123) {
                i11++;
            } else if (iIntValue == 125 && i11 > 0 && i11 - 1 == 0) {
                return;
            }
        }
    }

    public CSSParser(MediaType mediaType, Source source) {
        this.f26154c = false;
        this.f26152a = mediaType;
        this.f26153b = source;
    }

    /* renamed from: com.caverock.androidsvg.CSSParser$o */
    public static class C8470o {

        /* renamed from: a */
        public List f26177a;

        /* renamed from: b */
        public int f26178b;

        public C8470o() {
            this.f26177a = null;
            this.f26178b = 0;
        }

        /* renamed from: a */
        public void m31992a(C8471p c8471p) {
            if (this.f26177a == null) {
                this.f26177a = new ArrayList();
            }
            this.f26177a.add(c8471p);
        }

        /* renamed from: b */
        public void m31993b() {
            this.f26178b += 1000;
        }

        /* renamed from: c */
        public void m31994c() {
            this.f26178b++;
        }

        /* renamed from: d */
        public void m31995d() {
            this.f26178b += DurationKt.NANOS_IN_MILLIS;
        }

        /* renamed from: e */
        public C8471p m31996e(int i11) {
            return (C8471p) this.f26177a.get(i11);
        }

        /* renamed from: f */
        public boolean m31997f() {
            List list = this.f26177a;
            return list == null || list.isEmpty();
        }

        /* renamed from: g */
        public int m31998g() {
            List list = this.f26177a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            Iterator it = this.f26177a.iterator();
            while (it.hasNext()) {
                sb2.append((C8471p) it.next());
                sb2.append(' ');
            }
            sb2.append('[');
            sb2.append(this.f26178b);
            sb2.append(']');
            return sb2.toString();
        }

        public /* synthetic */ C8470o(C8456a c8456a) {
            this();
        }
    }
}
