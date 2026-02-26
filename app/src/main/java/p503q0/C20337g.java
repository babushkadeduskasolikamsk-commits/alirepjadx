package p503q0;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.view.menu.C0547f;
import androidx.appcompat.widget.AbstractC0684z;
import androidx.appcompat.widget.C0663o0;
import androidx.core.view.AbstractC1668b;
import androidx.core.view.AbstractC1688l;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p378l0.AbstractC18824j;
import p539r0.MenuItemC20575c;
import p634u2.InterfaceMenuC21972a;

/* renamed from: q0.g */
/* loaded from: classes3.dex */
public class C20337g extends MenuInflater {

    /* renamed from: e */
    public static final Class[] f59846e;

    /* renamed from: f */
    public static final Class[] f59847f;

    /* renamed from: a */
    public final Object[] f59848a;

    /* renamed from: b */
    public final Object[] f59849b;

    /* renamed from: c */
    public Context f59850c;

    /* renamed from: d */
    public Object f59851d;

    /* renamed from: q0.g$a */
    public static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c */
        public static final Class[] f59852c = {MenuItem.class};

        /* renamed from: a */
        public Object f59853a;

        /* renamed from: b */
        public Method f59854b;

        public a(Object obj, String str) {
            this.f59853a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f59854b = cls.getMethod(str, f59852c);
            } catch (Exception e11) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e11);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                if (this.f59854b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f59854b.invoke(this.f59853a, menuItem)).booleanValue();
                }
                this.f59854b.invoke(this.f59853a, menuItem);
                return true;
            } catch (Exception e11) {
                throw new RuntimeException(e11);
            }
        }
    }

    /* renamed from: q0.g$b */
    public class b {

        /* renamed from: A */
        public AbstractC1668b f59855A;

        /* renamed from: B */
        public CharSequence f59856B;

        /* renamed from: C */
        public CharSequence f59857C;

        /* renamed from: D */
        public ColorStateList f59858D = null;

        /* renamed from: E */
        public PorterDuff.Mode f59859E = null;

        /* renamed from: a */
        public Menu f59861a;

        /* renamed from: b */
        public int f59862b;

        /* renamed from: c */
        public int f59863c;

        /* renamed from: d */
        public int f59864d;

        /* renamed from: e */
        public int f59865e;

        /* renamed from: f */
        public boolean f59866f;

        /* renamed from: g */
        public boolean f59867g;

        /* renamed from: h */
        public boolean f59868h;

        /* renamed from: i */
        public int f59869i;

        /* renamed from: j */
        public int f59870j;

        /* renamed from: k */
        public CharSequence f59871k;

        /* renamed from: l */
        public CharSequence f59872l;

        /* renamed from: m */
        public int f59873m;

        /* renamed from: n */
        public char f59874n;

        /* renamed from: o */
        public int f59875o;

        /* renamed from: p */
        public char f59876p;

        /* renamed from: q */
        public int f59877q;

        /* renamed from: r */
        public int f59878r;

        /* renamed from: s */
        public boolean f59879s;

        /* renamed from: t */
        public boolean f59880t;

        /* renamed from: u */
        public boolean f59881u;

        /* renamed from: v */
        public int f59882v;

        /* renamed from: w */
        public int f59883w;

        /* renamed from: x */
        public String f59884x;

        /* renamed from: y */
        public String f59885y;

        /* renamed from: z */
        public String f59886z;

        public b(Menu menu) {
            this.f59861a = menu;
            m65055h();
        }

        /* renamed from: a */
        public void m65048a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            this.f59868h = true;
            m65056i(this.f59861a.add(this.f59862b, this.f59869i, this.f59870j, this.f59871k));
        }

        /* renamed from: b */
        public SubMenu m65049b() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            this.f59868h = true;
            SubMenu subMenuAddSubMenu = this.f59861a.addSubMenu(this.f59862b, this.f59869i, this.f59870j, this.f59871k);
            m65056i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        /* renamed from: c */
        public final char m65050c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        /* renamed from: d */
        public boolean m65051d() {
            return this.f59868h;
        }

        /* renamed from: e */
        public final Object m65052e(String str, Class[] clsArr, Object[] objArr) throws NoSuchMethodException, SecurityException {
            try {
                Constructor<?> constructor = Class.forName(str, false, C20337g.this.f59850c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception unused) {
                return null;
            }
        }

        /* renamed from: f */
        public void m65053f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = C20337g.this.f59850c.obtainStyledAttributes(attributeSet, AbstractC18824j.f54900y1);
            this.f59862b = typedArrayObtainStyledAttributes.getResourceId(AbstractC18824j.f54646A1, 0);
            this.f59863c = typedArrayObtainStyledAttributes.getInt(AbstractC18824j.f54656C1, 0);
            this.f59864d = typedArrayObtainStyledAttributes.getInt(AbstractC18824j.f54661D1, 0);
            this.f59865e = typedArrayObtainStyledAttributes.getInt(AbstractC18824j.f54666E1, 0);
            this.f59866f = typedArrayObtainStyledAttributes.getBoolean(AbstractC18824j.f54651B1, true);
            this.f59867g = typedArrayObtainStyledAttributes.getBoolean(AbstractC18824j.f54905z1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* renamed from: g */
        public void m65054g(AttributeSet attributeSet) {
            C0663o0 c0663o0M2345u = C0663o0.m2345u(C20337g.this.f59850c, attributeSet, AbstractC18824j.f54671F1);
            this.f59869i = c0663o0M2345u.m2360n(AbstractC18824j.f54686I1, 0);
            this.f59870j = (c0663o0M2345u.m2357k(AbstractC18824j.f54701L1, this.f59863c) & (-65536)) | (c0663o0M2345u.m2357k(AbstractC18824j.f54706M1, this.f59864d) & 65535);
            this.f59871k = c0663o0M2345u.m2362p(AbstractC18824j.f54711N1);
            this.f59872l = c0663o0M2345u.m2362p(AbstractC18824j.f54716O1);
            this.f59873m = c0663o0M2345u.m2360n(AbstractC18824j.f54676G1, 0);
            this.f59874n = m65050c(c0663o0M2345u.m2361o(AbstractC18824j.f54721P1));
            this.f59875o = c0663o0M2345u.m2357k(AbstractC18824j.f54756W1, 4096);
            this.f59876p = m65050c(c0663o0M2345u.m2361o(AbstractC18824j.f54726Q1));
            this.f59877q = c0663o0M2345u.m2357k(AbstractC18824j.f54777a2, 4096);
            if (c0663o0M2345u.m2365s(AbstractC18824j.f54731R1)) {
                this.f59878r = c0663o0M2345u.m2347a(AbstractC18824j.f54731R1, false) ? 1 : 0;
            } else {
                this.f59878r = this.f59865e;
            }
            this.f59879s = c0663o0M2345u.m2347a(AbstractC18824j.f54691J1, false);
            this.f59880t = c0663o0M2345u.m2347a(AbstractC18824j.f54696K1, this.f59866f);
            this.f59881u = c0663o0M2345u.m2347a(AbstractC18824j.f54681H1, this.f59867g);
            this.f59882v = c0663o0M2345u.m2357k(AbstractC18824j.f54783b2, -1);
            this.f59886z = c0663o0M2345u.m2361o(AbstractC18824j.f54736S1);
            this.f59883w = c0663o0M2345u.m2360n(AbstractC18824j.f54741T1, 0);
            this.f59884x = c0663o0M2345u.m2361o(AbstractC18824j.f54751V1);
            String strM2361o = c0663o0M2345u.m2361o(AbstractC18824j.f54746U1);
            this.f59885y = strM2361o;
            if (strM2361o != null && this.f59883w == 0 && this.f59884x == null) {
                this.f59855A = (AbstractC1668b) m65052e(strM2361o, C20337g.f59847f, C20337g.this.f59849b);
            } else {
                this.f59855A = null;
            }
            this.f59856B = c0663o0M2345u.m2362p(AbstractC18824j.f54761X1);
            this.f59857C = c0663o0M2345u.m2362p(AbstractC18824j.f54789c2);
            if (c0663o0M2345u.m2365s(AbstractC18824j.f54771Z1)) {
                this.f59859E = AbstractC0684z.m2502e(c0663o0M2345u.m2357k(AbstractC18824j.f54771Z1, -1), this.f59859E);
            } else {
                this.f59859E = null;
            }
            if (c0663o0M2345u.m2365s(AbstractC18824j.f54766Y1)) {
                this.f59858D = c0663o0M2345u.m2349c(AbstractC18824j.f54766Y1);
            } else {
                this.f59858D = null;
            }
            c0663o0M2345u.m2367x();
            this.f59868h = false;
        }

        /* renamed from: h */
        public void m65055h() {
            this.f59862b = 0;
            this.f59863c = 0;
            this.f59864d = 0;
            this.f59865e = 0;
            this.f59866f = true;
            this.f59867g = true;
        }

        /* renamed from: i */
        public final void m65056i(MenuItem menuItem) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            boolean z11 = false;
            menuItem.setChecked(this.f59879s).setVisible(this.f59880t).setEnabled(this.f59881u).setCheckable(this.f59878r >= 1).setTitleCondensed(this.f59872l).setIcon(this.f59873m);
            int i11 = this.f59882v;
            if (i11 >= 0) {
                menuItem.setShowAsAction(i11);
            }
            if (this.f59886z != null) {
                if (C20337g.this.f59850c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(C20337g.this.m65046b(), this.f59886z));
            }
            if (this.f59878r >= 2) {
                if (menuItem instanceof C0547f) {
                    ((C0547f) menuItem).m1782t(true);
                } else if (menuItem instanceof MenuItemC20575c) {
                    ((MenuItemC20575c) menuItem).m65781h(true);
                }
            }
            String str = this.f59884x;
            if (str != null) {
                menuItem.setActionView((View) m65052e(str, C20337g.f59846e, C20337g.this.f59848a));
                z11 = true;
            }
            int i12 = this.f59883w;
            if (i12 > 0 && !z11) {
                menuItem.setActionView(i12);
            }
            AbstractC1668b abstractC1668b = this.f59855A;
            if (abstractC1668b != null) {
                AbstractC1688l.m7643a(menuItem, abstractC1668b);
            }
            AbstractC1688l.m7645c(menuItem, this.f59856B);
            AbstractC1688l.m7650h(menuItem, this.f59857C);
            AbstractC1688l.m7644b(menuItem, this.f59874n, this.f59875o);
            AbstractC1688l.m7648f(menuItem, this.f59876p, this.f59877q);
            PorterDuff.Mode mode = this.f59859E;
            if (mode != null) {
                AbstractC1688l.m7647e(menuItem, mode);
            }
            ColorStateList colorStateList = this.f59858D;
            if (colorStateList != null) {
                AbstractC1688l.m7646d(menuItem, colorStateList);
            }
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f59846e = clsArr;
        f59847f = clsArr;
    }

    public C20337g(Context context) {
        super(context);
        this.f59850c = context;
        Object[] objArr = {context};
        this.f59848a = objArr;
        this.f59849b = objArr;
    }

    /* renamed from: a */
    public final Object m65045a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m65045a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* renamed from: b */
    public Object m65046b() {
        if (this.f59851d == null) {
            this.f59851d = m65045a(this.f59850c);
        }
        return this.f59851d;
    }

    /* renamed from: c */
    public final void m65047c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        String str = null;
        boolean z11 = false;
        boolean z12 = false;
        while (!z11) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z12 && name2.equals(str)) {
                        str = null;
                        z12 = false;
                    } else if (name2.equals("group")) {
                        bVar.m65055h();
                    } else if (name2.equals("item")) {
                        if (!bVar.m65051d()) {
                            AbstractC1668b abstractC1668b = bVar.f59855A;
                            if (abstractC1668b == null || !abstractC1668b.mo7550a()) {
                                bVar.m65048a();
                            } else {
                                bVar.m65049b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z11 = true;
                    }
                }
            } else if (!z12) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.m65053f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.m65054g(attributeSet);
                } else if (name3.equals("menu")) {
                    m65047c(xmlPullParser, attributeSet, bVar.m65049b());
                } else {
                    str = name3;
                    z12 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    @Override // android.view.MenuInflater
    public void inflate(int i11, Menu menu) {
        if (!(menu instanceof InterfaceMenuC21972a)) {
            super.inflate(i11, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z11 = false;
        try {
            try {
                layout = this.f59850c.getResources().getLayout(i11);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof C0545d) {
                    C0545d c0545d = (C0545d) menu;
                    if (c0545d.m1706H()) {
                        c0545d.m1742i0();
                        z11 = true;
                    }
                }
                m65047c(layout, attributeSetAsAttributeSet, menu);
                if (z11) {
                    ((C0545d) menu).m1740h0();
                }
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            } catch (XmlPullParserException e12) {
                throw new InflateException("Error inflating menu XML", e12);
            }
        } catch (Throwable th2) {
            if (z11) {
                ((C0545d) menu).m1740h0();
            }
            if (layout != null) {
                layout.close();
            }
            throw th2;
        }
    }
}
