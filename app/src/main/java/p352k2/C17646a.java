package p352k2;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import androidx.constraintlayout.widget.C1496a;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: k2.a */
/* loaded from: classes.dex */
public class C17646a {

    /* renamed from: a */
    public final ConstraintLayout f51972a;

    /* renamed from: b */
    public C1496a f51973b;

    /* renamed from: c */
    public int f51974c = -1;

    /* renamed from: d */
    public int f51975d = -1;

    /* renamed from: e */
    public SparseArray f51976e = new SparseArray();

    /* renamed from: f */
    public SparseArray f51977f = new SparseArray();

    /* renamed from: k2.a$a */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a */
        public int f51978a;

        /* renamed from: b */
        public ArrayList f51979b = new ArrayList();

        /* renamed from: c */
        public int f51980c;

        /* renamed from: d */
        public C1496a f51981d;

        public a(Context context, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
            this.f51980c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC17649d.f52154V5);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == AbstractC17649d.f52161W5) {
                    this.f51978a = typedArrayObtainStyledAttributes.getResourceId(index, this.f51978a);
                } else if (index == AbstractC17649d.f52168X5) {
                    this.f51980c = typedArrayObtainStyledAttributes.getResourceId(index, this.f51980c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f51980c);
                    context.getResources().getResourceName(this.f51980c);
                    if ("layout".equals(resourceTypeName)) {
                        C1496a c1496a = new C1496a();
                        this.f51981d = c1496a;
                        c1496a.m6444i(context, this.f51980c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public void m57517a(b bVar) {
            this.f51979b.add(bVar);
        }

        /* renamed from: b */
        public int m57518b(float f11, float f12) {
            for (int i11 = 0; i11 < this.f51979b.size(); i11++) {
                if (((b) this.f51979b.get(i11)).m57519a(f11, f12)) {
                    return i11;
                }
            }
            return -1;
        }
    }

    /* renamed from: k2.a$b */
    /* loaded from: classes3.dex */
    public static class b {

        /* renamed from: a */
        public float f51982a;

        /* renamed from: b */
        public float f51983b;

        /* renamed from: c */
        public float f51984c;

        /* renamed from: d */
        public float f51985d;

        /* renamed from: e */
        public int f51986e;

        /* renamed from: f */
        public C1496a f51987f;

        public b(Context context, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
            this.f51982a = Float.NaN;
            this.f51983b = Float.NaN;
            this.f51984c = Float.NaN;
            this.f51985d = Float.NaN;
            this.f51986e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC17649d.f52020D6);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == AbstractC17649d.f52028E6) {
                    this.f51986e = typedArrayObtainStyledAttributes.getResourceId(index, this.f51986e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f51986e);
                    context.getResources().getResourceName(this.f51986e);
                    if ("layout".equals(resourceTypeName)) {
                        C1496a c1496a = new C1496a();
                        this.f51987f = c1496a;
                        c1496a.m6444i(context, this.f51986e);
                    }
                } else if (index == AbstractC17649d.f52036F6) {
                    this.f51985d = typedArrayObtainStyledAttributes.getDimension(index, this.f51985d);
                } else if (index == AbstractC17649d.f52044G6) {
                    this.f51983b = typedArrayObtainStyledAttributes.getDimension(index, this.f51983b);
                } else if (index == AbstractC17649d.f52052H6) {
                    this.f51984c = typedArrayObtainStyledAttributes.getDimension(index, this.f51984c);
                } else if (index == AbstractC17649d.f52060I6) {
                    this.f51982a = typedArrayObtainStyledAttributes.getDimension(index, this.f51982a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public boolean m57519a(float f11, float f12) {
            if (!Float.isNaN(this.f51982a) && f11 < this.f51982a) {
                return false;
            }
            if (!Float.isNaN(this.f51983b) && f12 < this.f51983b) {
                return false;
            }
            if (Float.isNaN(this.f51984c) || f11 <= this.f51984c) {
                return Float.isNaN(this.f51985d) || f12 <= this.f51985d;
            }
            return false;
        }
    }

    public C17646a(Context context, ConstraintLayout constraintLayout, int i11) throws XmlPullParserException, Resources.NotFoundException, IOException, NumberFormatException {
        this.f51972a = constraintLayout;
        m57513a(context, i11);
    }

    /* renamed from: a */
    public final void m57513a(Context context, int i11) throws XmlPullParserException, Resources.NotFoundException, IOException, NumberFormatException {
        String str;
        XmlResourceParser xml = context.getResources().getXml(i11);
        try {
            a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                m57514b(context, xml);
                                break;
                            } else {
                                break;
                            }
                        case 80204913:
                            if (name.equals("State")) {
                                aVar = new a(context, xml);
                                this.f51976e.put(aVar.f51978a, aVar);
                                break;
                            } else {
                                break;
                            }
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b bVar = new b(context, xml);
                                if (aVar != null) {
                                    aVar.m57517a(bVar);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                    }
                }
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        } catch (XmlPullParserException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: b */
    public final void m57514b(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, NumberFormatException, IOException {
        C1496a c1496a = new C1496a();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i11 = 0; i11 < attributeCount; i11++) {
            if ("id".equals(xmlPullParser.getAttributeName(i11))) {
                String attributeValue = xmlPullParser.getAttributeValue(i11);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                c1496a.m6430D(context, xmlPullParser);
                this.f51977f.put(identifier, c1496a);
                return;
            }
        }
    }

    /* renamed from: d */
    public void m57516d(int i11, float f11, float f12) {
        int iM57518b;
        int i12 = this.f51974c;
        if (i12 != i11) {
            this.f51974c = i11;
            a aVar = (a) this.f51976e.get(i11);
            int iM57518b2 = aVar.m57518b(f11, f12);
            C1496a c1496a = iM57518b2 == -1 ? aVar.f51981d : ((b) aVar.f51979b.get(iM57518b2)).f51987f;
            if (iM57518b2 != -1) {
                int i13 = ((b) aVar.f51979b.get(iM57518b2)).f51986e;
            }
            if (c1496a == null) {
                return;
            }
            this.f51975d = iM57518b2;
            c1496a.m6439d(this.f51972a);
            return;
        }
        a aVar2 = i11 == -1 ? (a) this.f51976e.valueAt(0) : (a) this.f51976e.get(i12);
        int i14 = this.f51975d;
        if ((i14 == -1 || !((b) aVar2.f51979b.get(i14)).m57519a(f11, f12)) && this.f51975d != (iM57518b = aVar2.m57518b(f11, f12))) {
            C1496a c1496a2 = iM57518b == -1 ? this.f51973b : ((b) aVar2.f51979b.get(iM57518b)).f51987f;
            if (iM57518b != -1) {
                int i15 = ((b) aVar2.f51979b.get(iM57518b)).f51986e;
            }
            if (c1496a2 == null) {
                return;
            }
            this.f51975d = iM57518b;
            c1496a2.m6439d(this.f51972a);
        }
    }

    /* renamed from: c */
    public void m57515c(AbstractC17647b abstractC17647b) {
    }
}
