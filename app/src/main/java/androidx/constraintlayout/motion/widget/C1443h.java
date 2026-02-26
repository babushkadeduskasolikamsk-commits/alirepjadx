package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.support.v4.media.AbstractC0272a;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.constraintlayout.motion.widget.h */
/* loaded from: classes3.dex */
public class C1443h {

    /* renamed from: b */
    public static HashMap f5043b;

    /* renamed from: a */
    public HashMap f5044a = new HashMap();

    static {
        HashMap map = new HashMap();
        f5043b = map;
        try {
            map.put("KeyAttribute", AbstractC1439d.class.getConstructor(null));
            f5043b.put("KeyPosition", AbstractC1444i.class.getConstructor(null));
            f5043b.put("KeyCycle", AbstractC1441f.class.getConstructor(null));
            f5043b.put("KeyTimeCycle", AbstractC1446k.class.getConstructor(null));
            f5043b.put("KeyTrigger", AbstractC1447l.class.getConstructor(null));
        } catch (NoSuchMethodException e11) {
            Log.e("KeyFrames", "unable to load", e11);
        }
    }

    public C1443h(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (f5043b.containsKey(name)) {
                        try {
                            AbstractC0272a.m854a(((Constructor) f5043b.get(name)).newInstance(null));
                            Xml.asAttributeSet(xmlPullParser);
                            throw null;
                        } catch (Exception e11) {
                            Log.e("KeyFrames", "unable to create ", e11);
                        }
                    } else {
                        name.equalsIgnoreCase("CustomAttribute");
                    }
                } else if (eventType == 3 && "KeyFrameSet".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e12) {
            e12.printStackTrace();
        } catch (XmlPullParserException e13) {
            e13.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m5762a(C1449n c1449n) {
        ArrayList arrayList = (ArrayList) this.f5044a.get(Integer.valueOf(c1449n.f5077b));
        if (arrayList != null) {
            c1449n.m5772a(arrayList);
        }
        ArrayList arrayList2 = (ArrayList) this.f5044a.get(-1);
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                AbstractC0272a.m854a(it.next());
                String str = ((ConstraintLayout.C1493b) c1449n.f5076a.getLayoutParams()).f5714V;
                throw null;
            }
        }
    }
}
