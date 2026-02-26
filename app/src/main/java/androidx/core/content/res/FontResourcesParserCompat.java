package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p421n2.AbstractC19340d;
import p767y2.C23109c;

/* loaded from: classes3.dex */
public abstract class FontResourcesParserCompat {

    @Retention(RetentionPolicy.SOURCE)
    public @interface FetchStrategy {
    }

    /* renamed from: androidx.core.content.res.FontResourcesParserCompat$a */
    public static class C1571a {
        /* renamed from: a */
        public static int m6987a(TypedArray typedArray, int i11) {
            return typedArray.getType(i11);
        }
    }

    /* renamed from: androidx.core.content.res.FontResourcesParserCompat$b */
    public interface InterfaceC1572b {
    }

    /* renamed from: androidx.core.content.res.FontResourcesParserCompat$c */
    public static final class C1573c implements InterfaceC1572b {

        /* renamed from: a */
        public final C1574d[] f6179a;

        public C1573c(C1574d[] c1574dArr) {
            this.f6179a = c1574dArr;
        }

        /* renamed from: a */
        public C1574d[] m6988a() {
            return this.f6179a;
        }
    }

    /* renamed from: androidx.core.content.res.FontResourcesParserCompat$d */
    public static final class C1574d {

        /* renamed from: a */
        public final String f6180a;

        /* renamed from: b */
        public final int f6181b;

        /* renamed from: c */
        public final boolean f6182c;

        /* renamed from: d */
        public final String f6183d;

        /* renamed from: e */
        public final int f6184e;

        /* renamed from: f */
        public final int f6185f;

        public C1574d(String str, int i11, boolean z11, String str2, int i12, int i13) {
            this.f6180a = str;
            this.f6181b = i11;
            this.f6182c = z11;
            this.f6183d = str2;
            this.f6184e = i12;
            this.f6185f = i13;
        }

        /* renamed from: a */
        public String m6989a() {
            return this.f6180a;
        }

        /* renamed from: b */
        public int m6990b() {
            return this.f6185f;
        }

        /* renamed from: c */
        public int m6991c() {
            return this.f6184e;
        }

        /* renamed from: d */
        public String m6992d() {
            return this.f6183d;
        }

        /* renamed from: e */
        public int m6993e() {
            return this.f6181b;
        }

        /* renamed from: f */
        public boolean m6994f() {
            return this.f6182c;
        }
    }

    /* renamed from: androidx.core.content.res.FontResourcesParserCompat$e */
    public static final class C1575e implements InterfaceC1572b {

        /* renamed from: a */
        public final C23109c f6186a;

        /* renamed from: b */
        public final int f6187b;

        /* renamed from: c */
        public final int f6188c;

        /* renamed from: d */
        public final String f6189d;

        public C1575e(C23109c c23109c, int i11, int i12, String str) {
            this.f6186a = c23109c;
            this.f6188c = i11;
            this.f6187b = i12;
            this.f6189d = str;
        }

        /* renamed from: a */
        public int m6995a() {
            return this.f6188c;
        }

        /* renamed from: b */
        public C23109c m6996b() {
            return this.f6186a;
        }

        /* renamed from: c */
        public String m6997c() {
            return this.f6189d;
        }

        /* renamed from: d */
        public int m6998d() {
            return this.f6187b;
        }
    }

    /* renamed from: a */
    public static int m6979a(TypedArray typedArray, int i11) {
        return C1571a.m6987a(typedArray, i11);
    }

    /* renamed from: b */
    public static InterfaceC1572b m6980b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m6982d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* renamed from: c */
    public static List m6981c(Resources resources, int i11) throws Resources.NotFoundException {
        if (i11 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i11);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (m6979a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i12 = 0; i12 < typedArrayObtainTypedArray.length(); i12++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i12, 0);
                    if (resourceId != 0) {
                        arrayList.add(m6986h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(m6986h(resources.getStringArray(i11)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    /* renamed from: d */
    public static InterfaceC1572b m6982d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return m6983e(xmlPullParser, resources);
        }
        m6985g(xmlPullParser);
        return null;
    }

    /* renamed from: e */
    public static InterfaceC1572b m6983e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC19340d.f56710h);
        String string = typedArrayObtainAttributes.getString(AbstractC19340d.f56711i);
        String string2 = typedArrayObtainAttributes.getString(AbstractC19340d.f56715m);
        String string3 = typedArrayObtainAttributes.getString(AbstractC19340d.f56716n);
        int resourceId = typedArrayObtainAttributes.getResourceId(AbstractC19340d.f56712j, 0);
        int integer = typedArrayObtainAttributes.getInteger(AbstractC19340d.f56713k, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(AbstractC19340d.f56714l, 500);
        String string4 = typedArrayObtainAttributes.getString(AbstractC19340d.f56717o);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                m6985g(xmlPullParser);
            }
            return new C1575e(new C23109c(string, string2, string3, m6981c(resources, resourceId)), integer, integer2, string4);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(m6984f(xmlPullParser, resources));
                } else {
                    m6985g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C1573c((C1574d[]) arrayList.toArray(new C1574d[0]));
    }

    /* renamed from: f */
    public static C1574d m6984f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC19340d.f56718p);
        int i11 = typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(AbstractC19340d.f56727y) ? AbstractC19340d.f56727y : AbstractC19340d.f56720r, 400);
        boolean z11 = 1 == typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(AbstractC19340d.f56725w) ? AbstractC19340d.f56725w : AbstractC19340d.f56721s, 0);
        int i12 = typedArrayObtainAttributes.hasValue(AbstractC19340d.f56728z) ? AbstractC19340d.f56728z : AbstractC19340d.f56722t;
        String string = typedArrayObtainAttributes.getString(typedArrayObtainAttributes.hasValue(AbstractC19340d.f56726x) ? AbstractC19340d.f56726x : AbstractC19340d.f56723u);
        int i13 = typedArrayObtainAttributes.getInt(i12, 0);
        int i14 = typedArrayObtainAttributes.hasValue(AbstractC19340d.f56724v) ? AbstractC19340d.f56724v : AbstractC19340d.f56719q;
        int resourceId = typedArrayObtainAttributes.getResourceId(i14, 0);
        String string2 = typedArrayObtainAttributes.getString(i14);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            m6985g(xmlPullParser);
        }
        return new C1574d(string2, i11, z11, string, i13, resourceId);
    }

    /* renamed from: g */
    public static void m6985g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i11 = 1;
        while (i11 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i11++;
            } else if (next == 3) {
                i11--;
            }
        }
    }

    /* renamed from: h */
    public static List m6986h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
