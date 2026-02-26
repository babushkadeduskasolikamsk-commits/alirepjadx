package androidx.navigation;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.navigation.C2231d;
import androidx.navigation.C2259n;
import androidx.navigation.NavDeepLink;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParserException;
import p635u3.AbstractC21987a;

/* renamed from: androidx.navigation.m */
/* loaded from: classes3.dex */
public final class C2258m {

    /* renamed from: c */
    public static final a f8206c = new a(null);

    /* renamed from: d */
    public static final ThreadLocal f8207d = new ThreadLocal();

    /* renamed from: a */
    public final Context f8208a;

    /* renamed from: b */
    public final C2264s f8209b;

    /* renamed from: androidx.navigation.m$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AbstractC2262q m10821a(TypedValue value, AbstractC2262q abstractC2262q, AbstractC2262q expectedNavType, String str, String foundType) throws XmlPullParserException {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(expectedNavType, "expectedNavType");
            Intrinsics.checkNotNullParameter(foundType, "foundType");
            if (abstractC2262q == null || abstractC2262q == expectedNavType) {
                return abstractC2262q == null ? expectedNavType : abstractC2262q;
            }
            throw new XmlPullParserException("Type is " + str + " but found " + foundType + ": " + value.data);
        }

        public a() {
        }
    }

    public C2258m(Context context, C2264s navigatorProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        this.f8208a = context;
        this.f8209b = navigatorProvider;
    }

    /* renamed from: a */
    public final NavDestination m10814a(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i11) throws XmlPullParserException, IOException {
        int depth;
        C2264s c2264s = this.f8209b;
        String name = xmlResourceParser.getName();
        Intrinsics.checkNotNullExpressionValue(name, "parser.name");
        NavDestination navDestinationMo10524a = c2264s.m10912d(name).mo10524a();
        navDestinationMo10524a.mo10540y(this.f8208a, attributeSet);
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2) {
                String name2 = xmlResourceParser.getName();
                if (Intrinsics.areEqual("argument", name2)) {
                    m10819f(resources, navDestinationMo10524a, attributeSet, i11);
                } else if (Intrinsics.areEqual("deepLink", name2)) {
                    m10820g(resources, navDestinationMo10524a, attributeSet);
                } else if (Intrinsics.areEqual("action", name2)) {
                    m10816c(resources, navDestinationMo10524a, attributeSet, xmlResourceParser, i11);
                } else {
                    Resources resources2 = resources;
                    XmlResourceParser xmlResourceParser2 = xmlResourceParser;
                    AttributeSet attributeSet2 = attributeSet;
                    int i12 = i11;
                    if (Intrinsics.areEqual("include", name2) && (navDestinationMo10524a instanceof NavGraph)) {
                        TypedArray typedArrayObtainAttributes = resources2.obtainAttributes(attributeSet2, AbstractC2268w.f8276i);
                        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "res.obtainAttributes(att…n.R.styleable.NavInclude)");
                        ((NavGraph) navDestinationMo10524a).m10705F(m10815b(typedArrayObtainAttributes.getResourceId(AbstractC2268w.f8277j, 0)));
                        Unit unit = Unit.INSTANCE;
                        typedArrayObtainAttributes.recycle();
                    } else if (navDestinationMo10524a instanceof NavGraph) {
                        ((NavGraph) navDestinationMo10524a).m10705F(m10814a(resources2, xmlResourceParser2, attributeSet2, i12));
                    }
                    resources = resources2;
                    attributeSet = attributeSet2;
                    xmlResourceParser = xmlResourceParser2;
                    i11 = i12;
                }
            }
        }
        return navDestinationMo10524a;
    }

    /* renamed from: b */
    public final NavGraph m10815b(int i11) throws Resources.NotFoundException {
        int next;
        Resources res = this.f8208a.getResources();
        XmlResourceParser xml = res.getXml(i11);
        Intrinsics.checkNotNullExpressionValue(xml, "res.getXml(graphResId)");
        AttributeSet attrs = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e11) {
                    throw new RuntimeException("Exception inflating " + res.getResourceName(i11) + " line " + xml.getLineNumber(), e11);
                }
            } finally {
                xml.close();
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        Intrinsics.checkNotNullExpressionValue(res, "res");
        Intrinsics.checkNotNullExpressionValue(attrs, "attrs");
        NavDestination navDestinationM10814a = m10814a(res, xml, attrs, i11);
        if (navDestinationM10814a instanceof NavGraph) {
            return (NavGraph) navDestinationM10814a;
        }
        throw new IllegalArgumentException(("Root element <" + name + "> did not inflate into a NavGraph").toString());
    }

    /* renamed from: c */
    public final void m10816c(Resources resources, NavDestination navDestination, AttributeSet attributeSet, XmlResourceParser xmlResourceParser, int i11) throws XmlPullParserException, IOException {
        int depth;
        Context context = this.f8208a;
        int[] NavAction = AbstractC21987a.f65423a;
        Intrinsics.checkNotNullExpressionValue(NavAction, "NavAction");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, NavAction, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC21987a.f65424b, 0);
        C2230c c2230c = new C2230c(typedArrayObtainStyledAttributes.getResourceId(AbstractC21987a.f65425c, 0), null, null, 6, null);
        C2259n.a aVar = new C2259n.a();
        aVar.m10836d(typedArrayObtainStyledAttributes.getBoolean(AbstractC21987a.f65428f, false));
        aVar.m10841j(typedArrayObtainStyledAttributes.getBoolean(AbstractC21987a.f65434l, false));
        aVar.m10839g(typedArrayObtainStyledAttributes.getResourceId(AbstractC21987a.f65431i, -1), typedArrayObtainStyledAttributes.getBoolean(AbstractC21987a.f65432j, false), typedArrayObtainStyledAttributes.getBoolean(AbstractC21987a.f65433k, false));
        aVar.m10834b(typedArrayObtainStyledAttributes.getResourceId(AbstractC21987a.f65426d, -1));
        aVar.m10835c(typedArrayObtainStyledAttributes.getResourceId(AbstractC21987a.f65427e, -1));
        aVar.m10837e(typedArrayObtainStyledAttributes.getResourceId(AbstractC21987a.f65429g, -1));
        aVar.m10838f(typedArrayObtainStyledAttributes.getResourceId(AbstractC21987a.f65430h, -1));
        c2230c.m10742e(aVar.m10833a());
        Bundle bundle = new Bundle();
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && Intrinsics.areEqual("argument", xmlResourceParser.getName())) {
                m10818e(resources, bundle, attributeSet, i11);
            }
        }
        if (!bundle.isEmpty()) {
            c2230c.m10741d(bundle);
        }
        navDestination.m10697z(resourceId, c2230c);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    public final C2231d m10817d(TypedArray typedArray, Resources resources, int i11) throws XmlPullParserException {
        C2231d.a aVar = new C2231d.a();
        int i12 = 0;
        aVar.m10750c(typedArray.getBoolean(AbstractC21987a.f65439q, false));
        ThreadLocal threadLocal = f8207d;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        TypedValue typedValue2 = typedValue;
        String string = typedArray.getString(AbstractC21987a.f65438p);
        Object objMo10899j = null;
        AbstractC2262q abstractC2262qM10813a = string != null ? AbstractC2257l.m10813a(AbstractC2262q.f8237c, string, resources.getResourcePackageName(i11)) : null;
        if (typedArray.getValue(AbstractC21987a.f65437o, typedValue2)) {
            AbstractC2262q abstractC2262q = AbstractC2262q.f8239e;
            if (abstractC2262qM10813a == abstractC2262q) {
                int i13 = typedValue2.resourceId;
                if (i13 != 0) {
                    i12 = i13;
                } else if (typedValue2.type != 16 || typedValue2.data != 0) {
                    throw new XmlPullParserException("unsupported value '" + ((Object) typedValue2.string) + "' for " + abstractC2262qM10813a.mo10851b() + ". Must be a reference to a resource.");
                }
                objMo10899j = Integer.valueOf(i12);
            } else {
                int i14 = typedValue2.resourceId;
                if (i14 != 0) {
                    if (abstractC2262qM10813a != null) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue2.string) + "' for " + abstractC2262qM10813a.mo10851b() + ". You must use a \"" + abstractC2262q.mo10851b() + "\" type to reference other resources.");
                    }
                    objMo10899j = Integer.valueOf(i14);
                    abstractC2262qM10813a = abstractC2262q;
                } else if (abstractC2262qM10813a == AbstractC2262q.f8247m) {
                    objMo10899j = typedArray.getString(AbstractC21987a.f65437o);
                } else {
                    int i15 = typedValue2.type;
                    if (i15 == 3) {
                        String string2 = typedValue2.string.toString();
                        if (abstractC2262qM10813a == null) {
                            abstractC2262qM10813a = AbstractC2262q.f8237c.m10897b(string2);
                        }
                        objMo10899j = abstractC2262qM10813a.mo10899j(string2);
                    } else if (i15 == 4) {
                        abstractC2262qM10813a = f8206c.m10821a(typedValue2, abstractC2262qM10813a, AbstractC2262q.f8243i, string, "float");
                        objMo10899j = Float.valueOf(typedValue2.getFloat());
                    } else if (i15 == 5) {
                        abstractC2262qM10813a = f8206c.m10821a(typedValue2, abstractC2262qM10813a, AbstractC2262q.f8238d, string, "dimension");
                        objMo10899j = Integer.valueOf((int) typedValue2.getDimension(resources.getDisplayMetrics()));
                    } else if (i15 == 18) {
                        abstractC2262qM10813a = f8206c.m10821a(typedValue2, abstractC2262qM10813a, AbstractC2262q.f8245k, string, "boolean");
                        objMo10899j = Boolean.valueOf(typedValue2.data != 0);
                    } else {
                        if (i15 < 16 || i15 > 31) {
                            throw new XmlPullParserException("unsupported argument type " + typedValue2.type);
                        }
                        AbstractC2262q abstractC2262q2 = AbstractC2262q.f8243i;
                        if (abstractC2262qM10813a == abstractC2262q2) {
                            abstractC2262qM10813a = f8206c.m10821a(typedValue2, abstractC2262qM10813a, abstractC2262q2, string, "float");
                            objMo10899j = Float.valueOf(typedValue2.data);
                        } else {
                            abstractC2262qM10813a = f8206c.m10821a(typedValue2, abstractC2262qM10813a, AbstractC2262q.f8238d, string, "integer");
                            objMo10899j = Integer.valueOf(typedValue2.data);
                        }
                    }
                }
            }
        }
        if (objMo10899j != null) {
            aVar.m10749b(objMo10899j);
        }
        if (abstractC2262qM10813a != null) {
            aVar.m10751d(abstractC2262qM10813a);
        }
        return aVar.m10748a();
    }

    /* renamed from: e */
    public final void m10818e(Resources resources, Bundle bundle, AttributeSet attributeSet, int i11) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, AbstractC21987a.f65435m);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "res.obtainAttributes(att… R.styleable.NavArgument)");
        String string = typedArrayObtainAttributes.getString(AbstractC21987a.f65436n);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        Intrinsics.checkNotNullExpressionValue(string, "array.getString(R.stylea…uments must have a name\")");
        C2231d c2231dM10817d = m10817d(typedArrayObtainAttributes, resources, i11);
        if (c2231dM10817d.m10744b()) {
            c2231dM10817d.m10746d(string, bundle);
        }
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }

    /* renamed from: f */
    public final void m10819f(Resources resources, NavDestination navDestination, AttributeSet attributeSet, int i11) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, AbstractC21987a.f65435m);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "res.obtainAttributes(att… R.styleable.NavArgument)");
        String string = typedArrayObtainAttributes.getString(AbstractC21987a.f65436n);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        Intrinsics.checkNotNullExpressionValue(string, "array.getString(R.stylea…uments must have a name\")");
        navDestination.m10683d(string, m10817d(typedArrayObtainAttributes, resources, i11));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }

    /* renamed from: g */
    public final void m10820g(Resources resources, NavDestination navDestination, AttributeSet attributeSet) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, AbstractC21987a.f65440r);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "res.obtainAttributes(att… R.styleable.NavDeepLink)");
        String string = typedArrayObtainAttributes.getString(AbstractC21987a.f65443u);
        String string2 = typedArrayObtainAttributes.getString(AbstractC21987a.f65441s);
        String string3 = typedArrayObtainAttributes.getString(AbstractC21987a.f65442t);
        if ((string == null || string.length() == 0) && ((string2 == null || string2.length() == 0) && (string3 == null || string3.length() == 0))) {
            throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
        }
        NavDeepLink.C2221a c2221a = new NavDeepLink.C2221a();
        if (string != null) {
            String packageName = this.f8208a.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
            c2221a.m10670d(StringsKt.replace$default(string, "${applicationId}", packageName, false, 4, (Object) null));
        }
        if (string2 != null && string2.length() != 0) {
            String packageName2 = this.f8208a.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName2, "context.packageName");
            c2221a.m10668b(StringsKt.replace$default(string2, "${applicationId}", packageName2, false, 4, (Object) null));
        }
        if (string3 != null) {
            String packageName3 = this.f8208a.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName3, "context.packageName");
            c2221a.m10669c(StringsKt.replace$default(string3, "${applicationId}", packageName3, false, 4, (Object) null));
        }
        navDestination.m10684f(c2221a.m10667a());
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }
}
