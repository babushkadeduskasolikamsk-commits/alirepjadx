package p352k2;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: k2.e */
/* loaded from: classes3.dex */
public class C17650e {

    /* renamed from: a */
    public int f52391a = -1;

    /* renamed from: b */
    public int f52392b = -1;

    /* renamed from: c */
    public int f52393c = -1;

    /* renamed from: d */
    public SparseArray f52394d = new SparseArray();

    /* renamed from: e */
    public SparseArray f52395e = new SparseArray();

    /* renamed from: k2.e$a */
    public static class a {

        /* renamed from: a */
        public int f52396a;

        /* renamed from: b */
        public ArrayList f52397b = new ArrayList();

        /* renamed from: c */
        public int f52398c;

        /* renamed from: d */
        public boolean f52399d;

        public a(Context context, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
            this.f52398c = -1;
            this.f52399d = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC17649d.f52154V5);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == AbstractC17649d.f52161W5) {
                    this.f52396a = typedArrayObtainStyledAttributes.getResourceId(index, this.f52396a);
                } else if (index == AbstractC17649d.f52168X5) {
                    this.f52398c = typedArrayObtainStyledAttributes.getResourceId(index, this.f52398c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f52398c);
                    context.getResources().getResourceName(this.f52398c);
                    if ("layout".equals(resourceTypeName)) {
                        this.f52399d = true;
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public void m57524a(b bVar) {
            this.f52397b.add(bVar);
        }

        /* renamed from: b */
        public int m57525b(float f11, float f12) {
            for (int i11 = 0; i11 < this.f52397b.size(); i11++) {
                if (((b) this.f52397b.get(i11)).m57526a(f11, f12)) {
                    return i11;
                }
            }
            return -1;
        }
    }

    /* renamed from: k2.e$b */
    public static class b {

        /* renamed from: a */
        public float f52400a;

        /* renamed from: b */
        public float f52401b;

        /* renamed from: c */
        public float f52402c;

        /* renamed from: d */
        public float f52403d;

        /* renamed from: e */
        public int f52404e;

        /* renamed from: f */
        public boolean f52405f;

        public b(Context context, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
            this.f52400a = Float.NaN;
            this.f52401b = Float.NaN;
            this.f52402c = Float.NaN;
            this.f52403d = Float.NaN;
            this.f52404e = -1;
            this.f52405f = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC17649d.f52020D6);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == AbstractC17649d.f52028E6) {
                    this.f52404e = typedArrayObtainStyledAttributes.getResourceId(index, this.f52404e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f52404e);
                    context.getResources().getResourceName(this.f52404e);
                    if ("layout".equals(resourceTypeName)) {
                        this.f52405f = true;
                    }
                } else if (index == AbstractC17649d.f52036F6) {
                    this.f52403d = typedArrayObtainStyledAttributes.getDimension(index, this.f52403d);
                } else if (index == AbstractC17649d.f52044G6) {
                    this.f52401b = typedArrayObtainStyledAttributes.getDimension(index, this.f52401b);
                } else if (index == AbstractC17649d.f52052H6) {
                    this.f52402c = typedArrayObtainStyledAttributes.getDimension(index, this.f52402c);
                } else if (index == AbstractC17649d.f52060I6) {
                    this.f52400a = typedArrayObtainStyledAttributes.getDimension(index, this.f52400a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public boolean m57526a(float f11, float f12) {
            if (!Float.isNaN(this.f52400a) && f11 < this.f52400a) {
                return false;
            }
            if (!Float.isNaN(this.f52401b) && f12 < this.f52401b) {
                return false;
            }
            if (Float.isNaN(this.f52402c) || f11 <= this.f52402c) {
                return Float.isNaN(this.f52403d) || f12 <= this.f52403d;
            }
            return false;
        }
    }

    public C17650e(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        m57521b(context, xmlPullParser);
    }

    /* renamed from: a */
    public int m57520a(int i11, int i12, float f11, float f12) {
        a aVar = (a) this.f52394d.get(i12);
        if (aVar == null) {
            return i12;
        }
        if (f11 != -1.0f && f12 != -1.0f) {
            Iterator it = aVar.f52397b.iterator();
            b bVar = null;
            while (it.hasNext()) {
                b bVar2 = (b) it.next();
                if (bVar2.m57526a(f11, f12)) {
                    if (i11 != bVar2.f52404e) {
                        bVar = bVar2;
                    }
                }
            }
            return bVar != null ? bVar.f52404e : aVar.f52398c;
        }
        if (aVar.f52398c != i11) {
            Iterator it2 = aVar.f52397b.iterator();
            while (it2.hasNext()) {
                if (i11 == ((b) it2.next()).f52404e) {
                }
            }
            return aVar.f52398c;
        }
        return i11;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: b */
    public final void m57521b(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC17649d.f52190a6);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            if (index == AbstractC17649d.f52198b6) {
                this.f52391a = typedArrayObtainStyledAttributes.getResourceId(index, this.f52391a);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        try {
            int eventType = xmlPullParser.getEventType();
            a aVar = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                aVar = new a(context, xmlPullParser);
                                this.f52394d.put(aVar.f52396a, aVar);
                                break;
                            } else {
                                break;
                            }
                        case 1301459538:
                            name.equals("LayoutDescription");
                            break;
                        case 1382829617:
                            name.equals("StateSet");
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b bVar = new b(context, xmlPullParser);
                                if (aVar != null) {
                                    aVar.m57524a(bVar);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                    }
                } else if (eventType != 3) {
                    continue;
                } else if ("StateSet".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        } catch (XmlPullParserException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: c */
    public int m57522c(int i11, int i12, int i13) {
        return m57523d(-1, i11, i12, i13);
    }

    /* renamed from: d */
    public int m57523d(int i11, int i12, float f11, float f12) {
        int iM57525b;
        if (i11 == i12) {
            a aVar = i12 == -1 ? (a) this.f52394d.valueAt(0) : (a) this.f52394d.get(this.f52392b);
            if (aVar == null) {
                return -1;
            }
            return ((this.f52393c == -1 || !((b) aVar.f52397b.get(i11)).m57526a(f11, f12)) && i11 != (iM57525b = aVar.m57525b(f11, f12))) ? iM57525b == -1 ? aVar.f52398c : ((b) aVar.f52397b.get(iM57525b)).f52404e : i11;
        }
        a aVar2 = (a) this.f52394d.get(i12);
        if (aVar2 == null) {
            return -1;
        }
        int iM57525b2 = aVar2.m57525b(f11, f12);
        return iM57525b2 == -1 ? aVar2.f52398c : ((b) aVar2.f52397b.get(iM57525b2)).f52404e;
    }
}
