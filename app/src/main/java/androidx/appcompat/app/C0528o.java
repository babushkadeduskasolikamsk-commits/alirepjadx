package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.AppCompatToggleButton;
import androidx.appcompat.widget.C0657l0;
import androidx.collection.C1390g0;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p378l0.AbstractC18824j;
import p503q0.C20334d;

/* renamed from: androidx.appcompat.app.o */
/* loaded from: classes.dex */
public class C0528o {

    /* renamed from: b */
    public static final Class[] f1509b = {Context.class, AttributeSet.class};

    /* renamed from: c */
    public static final int[] f1510c = {R.attr.onClick};

    /* renamed from: d */
    public static final int[] f1511d = {R.attr.accessibilityHeading};

    /* renamed from: e */
    public static final int[] f1512e = {R.attr.accessibilityPaneTitle};

    /* renamed from: f */
    public static final int[] f1513f = {R.attr.screenReaderFocusable};

    /* renamed from: g */
    public static final String[] f1514g = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: h */
    public static final C1390g0 f1515h = new C1390g0();

    /* renamed from: a */
    public final Object[] f1516a = new Object[2];

    /* renamed from: androidx.appcompat.app.o$a */
    /* loaded from: classes3.dex */
    public static class a implements View.OnClickListener {

        /* renamed from: a */
        public final View f1517a;

        /* renamed from: b */
        public final String f1518b;

        /* renamed from: c */
        public Method f1519c;

        /* renamed from: d */
        public Context f1520d;

        public a(View view, String str) {
            this.f1517a = view;
            this.f1518b = str;
        }

        /* renamed from: a */
        public final void m1570a(Context context) {
            String str;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f1518b, View.class)) != null) {
                        this.f1519c = method;
                        this.f1520d = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            int id2 = this.f1517a.getId();
            if (id2 == -1) {
                str = "";
            } else {
                str = " with id '" + this.f1517a.getContext().getResources().getResourceEntryName(id2) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.f1518b + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.f1517a.getClass() + str);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (this.f1519c == null) {
                m1570a(this.f1517a.getContext());
            }
            try {
                this.f1519c.invoke(this.f1520d, view);
            } catch (IllegalAccessException e11) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e11);
            } catch (InvocationTargetException e12) {
                throw new IllegalStateException("Could not execute method for android:onClick", e12);
            }
        }
    }

    /* renamed from: u */
    public static Context m1548u(Context context, AttributeSet attributeSet, boolean z11, boolean z12) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC18824j.f54743T3, 0, 0);
        int resourceId = z11 ? typedArrayObtainStyledAttributes.getResourceId(AbstractC18824j.f54748U3, 0) : 0;
        if (z12 && resourceId == 0) {
            resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC18824j.f54753V3, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
        return (resourceId == 0 || ((context instanceof C20334d) && ((C20334d) context).m65040c() == resourceId)) ? context : new C20334d(context, resourceId);
    }

    /* renamed from: a */
    public final void m1549a(Context context, View view, AttributeSet attributeSet) {
        if (Build.VERSION.SDK_INT > 28) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1511d);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            ViewCompat.m7198B0(view, typedArrayObtainStyledAttributes.getBoolean(0, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f1512e);
        if (typedArrayObtainStyledAttributes2.hasValue(0)) {
            ViewCompat.m7202D0(view, typedArrayObtainStyledAttributes2.getString(0));
        }
        typedArrayObtainStyledAttributes2.recycle();
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f1513f);
        if (typedArrayObtainStyledAttributes3.hasValue(0)) {
            ViewCompat.m7238V0(view, typedArrayObtainStyledAttributes3.getBoolean(0, false));
        }
        typedArrayObtainStyledAttributes3.recycle();
    }

    /* renamed from: b */
    public final void m1550b(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if ((context instanceof ContextWrapper) && view.hasOnClickListeners()) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1510c);
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new a(view, string));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: c */
    public AppCompatAutoCompleteTextView mo1551c(Context context, AttributeSet attributeSet) {
        return new AppCompatAutoCompleteTextView(context, attributeSet);
    }

    /* renamed from: d */
    public AppCompatButton mo1552d(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    /* renamed from: e */
    public AppCompatCheckBox mo1553e(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    /* renamed from: f */
    public AppCompatCheckedTextView m1554f(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckedTextView(context, attributeSet);
    }

    /* renamed from: g */
    public AppCompatEditText m1555g(Context context, AttributeSet attributeSet) {
        return new AppCompatEditText(context, attributeSet);
    }

    /* renamed from: h */
    public AppCompatImageButton m1556h(Context context, AttributeSet attributeSet) {
        return new AppCompatImageButton(context, attributeSet);
    }

    /* renamed from: i */
    public AppCompatImageView m1557i(Context context, AttributeSet attributeSet) {
        return new AppCompatImageView(context, attributeSet);
    }

    /* renamed from: j */
    public AppCompatMultiAutoCompleteTextView m1558j(Context context, AttributeSet attributeSet) {
        return new AppCompatMultiAutoCompleteTextView(context, attributeSet);
    }

    /* renamed from: k */
    public AppCompatRadioButton mo1559k(Context context, AttributeSet attributeSet) {
        return new AppCompatRadioButton(context, attributeSet);
    }

    /* renamed from: l */
    public AppCompatRatingBar m1560l(Context context, AttributeSet attributeSet) {
        return new AppCompatRatingBar(context, attributeSet);
    }

    /* renamed from: m */
    public AppCompatSeekBar m1561m(Context context, AttributeSet attributeSet) {
        return new AppCompatSeekBar(context, attributeSet);
    }

    /* renamed from: n */
    public AppCompatSpinner m1562n(Context context, AttributeSet attributeSet) {
        return new AppCompatSpinner(context, attributeSet);
    }

    /* renamed from: o */
    public AppCompatTextView mo1563o(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    /* renamed from: p */
    public AppCompatToggleButton m1564p(Context context, AttributeSet attributeSet) {
        return new AppCompatToggleButton(context, attributeSet);
    }

    /* renamed from: q */
    public View m1565q(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    /* renamed from: r */
    public final View m1566r(View view, String str, Context context, AttributeSet attributeSet, boolean z11, boolean z12, boolean z13, boolean z14) {
        Context context2;
        View viewM1560l;
        context2 = (!z11 || view == null) ? context : view.getContext();
        if (z12 || z13) {
            context2 = m1548u(context2, attributeSet, z12, z13);
        }
        if (z14) {
            context2 = C0657l0.m2331b(context2);
        }
        str.getClass();
        switch (str) {
            case "RatingBar":
                viewM1560l = m1560l(context2, attributeSet);
                m1569v(viewM1560l, str);
                break;
            case "CheckedTextView":
                viewM1560l = m1554f(context2, attributeSet);
                m1569v(viewM1560l, str);
                break;
            case "MultiAutoCompleteTextView":
                viewM1560l = m1558j(context2, attributeSet);
                m1569v(viewM1560l, str);
                break;
            case "TextView":
                viewM1560l = mo1563o(context2, attributeSet);
                m1569v(viewM1560l, str);
                break;
            case "ImageButton":
                viewM1560l = m1556h(context2, attributeSet);
                m1569v(viewM1560l, str);
                break;
            case "SeekBar":
                viewM1560l = m1561m(context2, attributeSet);
                m1569v(viewM1560l, str);
                break;
            case "Spinner":
                viewM1560l = m1562n(context2, attributeSet);
                m1569v(viewM1560l, str);
                break;
            case "RadioButton":
                viewM1560l = mo1559k(context2, attributeSet);
                m1569v(viewM1560l, str);
                break;
            case "ToggleButton":
                viewM1560l = m1564p(context2, attributeSet);
                m1569v(viewM1560l, str);
                break;
            case "ImageView":
                viewM1560l = m1557i(context2, attributeSet);
                m1569v(viewM1560l, str);
                break;
            case "AutoCompleteTextView":
                viewM1560l = mo1551c(context2, attributeSet);
                m1569v(viewM1560l, str);
                break;
            case "CheckBox":
                viewM1560l = mo1553e(context2, attributeSet);
                m1569v(viewM1560l, str);
                break;
            case "EditText":
                viewM1560l = m1555g(context2, attributeSet);
                m1569v(viewM1560l, str);
                break;
            case "Button":
                viewM1560l = mo1552d(context2, attributeSet);
                m1569v(viewM1560l, str);
                break;
            default:
                viewM1560l = m1565q(context2, str, attributeSet);
                break;
        }
        if (viewM1560l == null && context != context2) {
            viewM1560l = m1568t(context2, str, attributeSet);
        }
        if (viewM1560l != null) {
            m1550b(viewM1560l, attributeSet);
            m1549a(context2, viewM1560l, attributeSet);
        }
        return viewM1560l;
    }

    /* renamed from: s */
    public final View m1567s(Context context, String str, String str2) throws NoSuchMethodException, SecurityException {
        String str3;
        C1390g0 c1390g0 = f1515h;
        Constructor constructor = (Constructor) c1390g0.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f1509b);
            c1390g0.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f1516a);
    }

    /* renamed from: t */
    public final View m1568t(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.f1516a;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return m1567s(context, str, null);
            }
            int i11 = 0;
            while (true) {
                String[] strArr = f1514g;
                if (i11 >= strArr.length) {
                    return null;
                }
                View viewM1567s = m1567s(context, str, strArr[i11]);
                if (viewM1567s != null) {
                    return viewM1567s;
                }
                i11++;
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.f1516a;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    /* renamed from: v */
    public final void m1569v(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }
}
