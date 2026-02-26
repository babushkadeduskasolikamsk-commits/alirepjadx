package u20;

import com.google.android.play.core.splitinstall.internal.C11166a1;
import com.google.android.play.core.splitinstall.model.zza;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* renamed from: u20.c */
/* loaded from: classes5.dex */
public final class C21976c {

    /* renamed from: c */
    public static final C11166a1 f65408c = new C11166a1("LocalTestingConfigParser");

    /* renamed from: a */
    public final XmlPullParser f65409a;

    /* renamed from: b */
    public final AbstractC21981h f65410b = AbstractC21982i.m70162c();

    public C21976c(XmlPullParser xmlPullParser) {
        this.f65409a = xmlPullParser;
    }

    /* renamed from: a */
    public static AbstractC21982i m70154a(File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        File file2 = new File(file, "local_testing_config.xml");
        if (!file2.exists()) {
            return AbstractC21982i.f65418a;
        }
        try {
            FileReader fileReader = new FileReader(file2);
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                xmlPullParserNewPullParser.setInput(fileReader);
                final C21976c c21976c = new C21976c(xmlPullParserNewPullParser);
                c21976c.m70158e("local-testing-config", new InterfaceC21986m() { // from class: u20.l
                    @Override // u20.InterfaceC21986m
                    public final void zza() throws XmlPullParserException, IOException {
                        this.f65421a.m70157d();
                    }
                });
                AbstractC21982i abstractC21982iM70161e = c21976c.f65410b.m70161e();
                fileReader.close();
                return abstractC21982iM70161e;
            } catch (Throwable th2) {
                try {
                    fileReader.close();
                } catch (Throwable th3) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                    } catch (Exception unused) {
                    }
                }
                throw th2;
            }
        } catch (IOException | RuntimeException | XmlPullParserException e11) {
            f65408c.m40448d("%s can not be parsed, using default. Error: %s", "local_testing_config.xml", e11.getMessage());
            return AbstractC21982i.f65418a;
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m70155b(final C21976c c21976c) throws XmlPullParserException, IOException {
        for (int i11 = 0; i11 < c21976c.f65409a.getAttributeCount(); i11++) {
            if ("defaultErrorCode".equals(c21976c.f65409a.getAttributeName(i11))) {
                c21976c.f65410b.mo70150a(zza.zza(c21976c.f65409a.getAttributeValue(i11)));
            }
        }
        c21976c.m70158e("split-install-error", new InterfaceC21986m() { // from class: u20.j
            @Override // u20.InterfaceC21986m
            public final void zza() throws XmlPullParserException {
                C21976c.m70156c(this.f65419a);
            }
        });
    }

    /* renamed from: c */
    public static /* synthetic */ void m70156c(C21976c c21976c) throws XmlPullParserException {
        String attributeValue = null;
        String attributeValue2 = null;
        for (int i11 = 0; i11 < c21976c.f65409a.getAttributeCount(); i11++) {
            if ("module".equals(c21976c.f65409a.getAttributeName(i11))) {
                attributeValue = c21976c.f65409a.getAttributeValue(i11);
            }
            if ("errorCode".equals(c21976c.f65409a.getAttributeName(i11))) {
                attributeValue2 = c21976c.f65409a.getAttributeValue(i11);
            }
        }
        if (attributeValue == null || attributeValue2 == null) {
            throw new XmlPullParserException(String.format("'%s' element does not contain 'module'/'errorCode' attributes.", "split-install-error"), c21976c.f65409a, null);
        }
        c21976c.f65410b.mo70153d().put(attributeValue, Integer.valueOf(zza.zza(attributeValue2)));
        while (c21976c.f65409a.next() != 3) {
        }
    }

    /* renamed from: d */
    public final /* synthetic */ void m70157d() throws XmlPullParserException, IOException {
        m70158e("split-install-errors", new InterfaceC21986m() { // from class: u20.k
            @Override // u20.InterfaceC21986m
            public final void zza() throws XmlPullParserException, IOException {
                C21976c.m70155b(this.f65420a);
            }
        });
    }

    /* renamed from: e */
    public final void m70158e(String str, InterfaceC21986m interfaceC21986m) throws XmlPullParserException, IOException {
        while (true) {
            int next = this.f65409a.next();
            if (next == 3 || next == 1) {
                return;
            }
            if (this.f65409a.getEventType() == 2) {
                if (!this.f65409a.getName().equals(str)) {
                    throw new XmlPullParserException(String.format("Expected '%s' tag but found '%s'.", str, this.f65409a.getName()), this.f65409a, null);
                }
                interfaceC21986m.zza();
            }
        }
    }
}
