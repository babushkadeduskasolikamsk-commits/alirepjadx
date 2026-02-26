package t20;

import android.util.Log;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: t20.v */
/* loaded from: classes5.dex */
public abstract class AbstractC21717v {
    /* renamed from: a */
    public static final C21687e0 m69517a(XmlPullParser xmlPullParser, C21683c0 c21683c0) {
        while (xmlPullParser.next() != 1) {
            try {
                if (xmlPullParser.getEventType() == 2) {
                    if (xmlPullParser.getName().equals("splits")) {
                        while (xmlPullParser.next() != 3) {
                            if (xmlPullParser.getEventType() == 2) {
                                if (xmlPullParser.getName().equals("module")) {
                                    String strM69518b = m69518b("name", xmlPullParser, c21683c0);
                                    if (strM69518b != null) {
                                        while (xmlPullParser.next() != 3) {
                                            if (xmlPullParser.getEventType() == 2) {
                                                if (xmlPullParser.getName().equals("language")) {
                                                    while (xmlPullParser.next() != 3) {
                                                        if (xmlPullParser.getEventType() == 2) {
                                                            if (xmlPullParser.getName().equals("entry")) {
                                                                String strM69518b2 = m69518b(ExperimentGroupDO.COLUMN_KEY, xmlPullParser, c21683c0);
                                                                String strM69518b3 = m69518b("split", xmlPullParser, c21683c0);
                                                                m69519c(xmlPullParser, c21683c0);
                                                                if (strM69518b2 != null && strM69518b3 != null) {
                                                                    c21683c0.m69489a(strM69518b, strM69518b2, strM69518b3);
                                                                }
                                                            } else {
                                                                m69519c(xmlPullParser, c21683c0);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    m69519c(xmlPullParser, c21683c0);
                                                }
                                            }
                                        }
                                    } else {
                                        m69519c(xmlPullParser, c21683c0);
                                    }
                                } else {
                                    m69519c(xmlPullParser, c21683c0);
                                }
                            }
                        }
                    } else {
                        m69519c(xmlPullParser, c21683c0);
                    }
                }
            } catch (IOException | IllegalStateException | XmlPullParserException e11) {
                Log.e("SplitInstall", "Error while parsing splits.xml", e11);
                return null;
            }
        }
        return c21683c0.m69490b();
    }

    /* renamed from: b */
    public static final String m69518b(String str, XmlPullParser xmlPullParser, C21683c0 c21683c0) {
        for (int i11 = 0; i11 < xmlPullParser.getAttributeCount(); i11++) {
            if (xmlPullParser.getAttributeName(i11).equals(str)) {
                return xmlPullParser.getAttributeValue(i11);
            }
        }
        return null;
    }

    /* renamed from: c */
    public static final void m69519c(XmlPullParser xmlPullParser, C21683c0 c21683c0) throws XmlPullParserException, IOException {
        int i11 = 1;
        while (i11 != 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i11++;
            } else if (next == 3) {
                i11--;
            }
        }
    }
}
