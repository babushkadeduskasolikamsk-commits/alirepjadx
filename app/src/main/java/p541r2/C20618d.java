package p541r2;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: r2.d */
/* loaded from: classes3.dex */
public final class C20618d {

    /* renamed from: a */
    public final Shader f60732a;

    /* renamed from: b */
    public final ColorStateList f60733b;

    /* renamed from: c */
    public int f60734c;

    public C20618d(Shader shader, ColorStateList colorStateList, int i11) {
        this.f60732a = shader;
        this.f60733b = colorStateList;
        this.f60734c = i11;
    }

    /* renamed from: a */
    public static C20618d m65962a(Resources resources, int i11, Resources.Theme theme) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int next;
        XmlResourceParser xml = resources.getXml(i11);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (name.equals("gradient")) {
            return m65965d(AbstractC20619e.m65975b(resources, xml, attributeSetAsAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return m65964c(AbstractC20617c.m65955b(resources, xml, attributeSetAsAttributeSet, theme));
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    /* renamed from: b */
    public static C20618d m65963b(int i11) {
        return new C20618d(null, null, i11);
    }

    /* renamed from: c */
    public static C20618d m65964c(ColorStateList colorStateList) {
        return new C20618d(null, colorStateList, colorStateList.getDefaultColor());
    }

    /* renamed from: d */
    public static C20618d m65965d(Shader shader) {
        return new C20618d(shader, null, 0);
    }

    /* renamed from: g */
    public static C20618d m65966g(Resources resources, int i11, Resources.Theme theme) {
        try {
            return m65962a(resources, i11, theme);
        } catch (Exception e11) {
            Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e11);
            return null;
        }
    }

    /* renamed from: e */
    public int m65967e() {
        return this.f60734c;
    }

    /* renamed from: f */
    public Shader m65968f() {
        return this.f60732a;
    }

    /* renamed from: h */
    public boolean m65969h() {
        return this.f60732a != null;
    }

    /* renamed from: i */
    public boolean m65970i() {
        ColorStateList colorStateList;
        return this.f60732a == null && (colorStateList = this.f60733b) != null && colorStateList.isStateful();
    }

    /* renamed from: j */
    public boolean m65971j(int[] iArr) {
        if (!m65970i()) {
            return false;
        }
        ColorStateList colorStateList = this.f60733b;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (colorForState == this.f60734c) {
            return false;
        }
        this.f60734c = colorForState;
        return true;
    }

    /* renamed from: k */
    public void m65972k(int i11) {
        this.f60734c = i11;
    }

    /* renamed from: l */
    public boolean m65973l() {
        return m65969h() || this.f60734c != 0;
    }
}
