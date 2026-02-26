package coil.util;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Xml;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.AbstractC1576a;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParserException;
import p257h4.C15034c;
import p257h4.C15039h;
import p404m0.AbstractC19008a;

/* renamed from: coil.util.d */
/* loaded from: classes3.dex */
public abstract class AbstractC3820d {
    /* renamed from: a */
    public static final Drawable m16514a(Context context, int i11) {
        Drawable drawableM60966b = AbstractC19008a.m60966b(context, i11);
        if (drawableM60966b != null) {
            return drawableM60966b;
        }
        throw new IllegalStateException(("Invalid resource ID: " + i11).toString());
    }

    /* renamed from: b */
    public static final Drawable m16515b(Resources resources, int i11, Resources.Theme theme) {
        Drawable drawableM7004f = AbstractC1576a.m7004f(resources, i11, theme);
        if (drawableM7004f != null) {
            return drawableM7004f;
        }
        throw new IllegalStateException(("Invalid resource ID: " + i11).toString());
    }

    /* renamed from: c */
    public static final Lifecycle m16516c(Context context) {
        Object baseContext = context;
        while (!(baseContext instanceof InterfaceC2178v)) {
            if (!(baseContext instanceof ContextWrapper)) {
                return null;
            }
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
        }
        return ((InterfaceC2178v) baseContext).mo1133U1();
    }

    /* renamed from: d */
    public static final Drawable m16517d(Context context, Resources resources, int i11) throws XmlPullParserException, Resources.NotFoundException, IOException {
        XmlResourceParser xml = resources.getXml(i11);
        int next = xml.next();
        while (next != 2 && next != 1) {
            next = xml.next();
        }
        if (next != 2) {
            throw new XmlPullParserException("No start tag found.");
        }
        if (Build.VERSION.SDK_INT < 24) {
            String name = xml.getName();
            if (Intrinsics.areEqual(name, "vector")) {
                return C15039h.m52553c(resources, xml, Xml.asAttributeSet(xml), context.getTheme());
            }
            if (Intrinsics.areEqual(name, "animated-vector")) {
                return C15034c.m52521b(context, resources, xml, Xml.asAttributeSet(xml), context.getTheme());
            }
        }
        return m16515b(resources, i11, context.getTheme());
    }

    /* renamed from: e */
    public static final boolean m16518e(Context context, String str) {
        return ContextCompat.m6897a(context, str) == 0;
    }
}
