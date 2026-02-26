package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.widget.AbstractC1436a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import kotlin.KotlinVersion;
import org.xmlpull.v1.XmlPullParser;
import p352k2.AbstractC17649d;

/* loaded from: classes.dex */
public class ConstraintAttribute {

    /* renamed from: a */
    public String f5652a;

    /* renamed from: b */
    public AttributeType f5653b;

    /* renamed from: c */
    public int f5654c;

    /* renamed from: d */
    public float f5655d;

    /* renamed from: e */
    public String f5656e;

    /* renamed from: f */
    public boolean f5657f;

    /* renamed from: g */
    public int f5658g;

    /* loaded from: classes3.dex */
    public enum AttributeType {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE
    }

    /* renamed from: androidx.constraintlayout.widget.ConstraintAttribute$a */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C1491a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5659a;

        static {
            int[] iArr = new int[AttributeType.values().length];
            f5659a = iArr;
            try {
                iArr[AttributeType.COLOR_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5659a[AttributeType.COLOR_DRAWABLE_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5659a[AttributeType.INT_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5659a[AttributeType.FLOAT_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5659a[AttributeType.STRING_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5659a[AttributeType.BOOLEAN_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5659a[AttributeType.DIMENSION_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public ConstraintAttribute(String str, AttributeType attributeType, Object obj) {
        this.f5652a = str;
        this.f5653b = attributeType;
        m6379j(obj);
    }

    /* renamed from: a */
    public static int m6370a(int i11) {
        int i12 = (i11 & (~(i11 >> 31))) - 255;
        return (i12 & (i12 >> 31)) + KotlinVersion.MAX_COMPONENT_VALUE;
    }

    /* renamed from: b */
    public static HashMap m6371b(HashMap map, View view) {
        HashMap map2 = new HashMap();
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) map.get(str);
            try {
                if (str.equals("BackgroundColor")) {
                    map2.put(str, new ConstraintAttribute(constraintAttribute, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())));
                } else {
                    map2.put(str, new ConstraintAttribute(constraintAttribute, cls.getMethod("getMap" + str, null).invoke(view, null)));
                }
            } catch (IllegalAccessException e11) {
                e11.printStackTrace();
            } catch (NoSuchMethodException e12) {
                e12.printStackTrace();
            } catch (InvocationTargetException e13) {
                e13.printStackTrace();
            }
        }
        return map2;
    }

    /* renamed from: g */
    public static void m6372g(Context context, XmlPullParser xmlPullParser, HashMap map) {
        AttributeType attributeType;
        Object string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC17649d.f52211d3);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string2 = null;
        Object objValueOf = null;
        AttributeType attributeType2 = null;
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            if (index == AbstractC17649d.f52219e3) {
                string2 = typedArrayObtainStyledAttributes.getString(index);
                if (string2 != null && string2.length() > 0) {
                    string2 = Character.toUpperCase(string2.charAt(0)) + string2.substring(1);
                }
            } else if (index == AbstractC17649d.f52227f3) {
                objValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                attributeType2 = AttributeType.BOOLEAN_TYPE;
            } else {
                if (index == AbstractC17649d.f52243h3) {
                    attributeType = AttributeType.COLOR_TYPE;
                    string = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == AbstractC17649d.f52235g3) {
                    attributeType = AttributeType.COLOR_DRAWABLE_TYPE;
                    string = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == AbstractC17649d.f52275l3) {
                    attributeType = AttributeType.DIMENSION_TYPE;
                    string = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == AbstractC17649d.f52251i3) {
                    attributeType = AttributeType.DIMENSION_TYPE;
                    string = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == AbstractC17649d.f52259j3) {
                    attributeType = AttributeType.FLOAT_TYPE;
                    string = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == AbstractC17649d.f52267k3) {
                    attributeType = AttributeType.INT_TYPE;
                    string = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == AbstractC17649d.f52283m3) {
                    attributeType = AttributeType.STRING_TYPE;
                    string = typedArrayObtainStyledAttributes.getString(index);
                }
                Object obj = string;
                attributeType2 = attributeType;
                objValueOf = obj;
            }
        }
        if (string2 != null && objValueOf != null) {
            map.put(string2, new ConstraintAttribute(string2, attributeType2, objValueOf));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: h */
    public static void m6373h(View view, HashMap map) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) map.get(str);
            String str2 = "set" + str;
            try {
                int i11 = C1491a.f5659a[constraintAttribute.f5653b.ordinal()];
                Class<?> cls2 = Integer.TYPE;
                Class<?> cls3 = Float.TYPE;
                switch (i11) {
                    case 1:
                        cls.getMethod(str2, cls2).invoke(view, Integer.valueOf(constraintAttribute.f5658g));
                        break;
                    case 2:
                        Method method = cls.getMethod(str2, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(constraintAttribute.f5658g);
                        method.invoke(view, colorDrawable);
                        break;
                    case 3:
                        cls.getMethod(str2, cls2).invoke(view, Integer.valueOf(constraintAttribute.f5654c));
                        break;
                    case 4:
                        cls.getMethod(str2, cls3).invoke(view, Float.valueOf(constraintAttribute.f5655d));
                        break;
                    case 5:
                        cls.getMethod(str2, CharSequence.class).invoke(view, constraintAttribute.f5656e);
                        break;
                    case 6:
                        cls.getMethod(str2, Boolean.TYPE).invoke(view, Boolean.valueOf(constraintAttribute.f5657f));
                        break;
                    case 7:
                        cls.getMethod(str2, cls3).invoke(view, Float.valueOf(constraintAttribute.f5655d));
                        break;
                }
            } catch (IllegalAccessException e11) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e11.printStackTrace();
            } catch (NoSuchMethodException e12) {
                Log.e("TransitionLayout", e12.getMessage());
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(cls.getName());
                sb2.append(" must have a method ");
                sb2.append(str2);
                Log.e("TransitionLayout", sb2.toString());
            } catch (InvocationTargetException e13) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e13.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public AttributeType m6374c() {
        return this.f5653b;
    }

    /* renamed from: d */
    public float m6375d() {
        switch (C1491a.f5659a[this.f5653b.ordinal()]) {
            case 1:
            case 2:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 3:
                return this.f5654c;
            case 4:
                return this.f5655d;
            case 5:
                throw new RuntimeException("Cannot interpolate String");
            case 6:
                return this.f5657f ? 1.0f : 0.0f;
            case 7:
                return this.f5655d;
            default:
                return Float.NaN;
        }
    }

    /* renamed from: e */
    public void m6376e(float[] fArr) {
        switch (C1491a.f5659a[this.f5653b.ordinal()]) {
            case 1:
            case 2:
                int i11 = this.f5658g;
                int i12 = (i11 >> 24) & KotlinVersion.MAX_COMPONENT_VALUE;
                int i13 = (i11 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE;
                int i14 = (i11 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE;
                int i15 = i11 & KotlinVersion.MAX_COMPONENT_VALUE;
                float fPow = (float) Math.pow(i13 / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(i14 / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow(i15 / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i12 / 255.0f;
                return;
            case 3:
                fArr[0] = this.f5654c;
                return;
            case 4:
                fArr[0] = this.f5655d;
                return;
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                fArr[0] = this.f5657f ? 1.0f : 0.0f;
                return;
            case 7:
                fArr[0] = this.f5655d;
                return;
            default:
                return;
        }
    }

    /* renamed from: f */
    public int m6377f() {
        int i11 = C1491a.f5659a[this.f5653b.ordinal()];
        return (i11 == 1 || i11 == 2) ? 4 : 1;
    }

    /* renamed from: i */
    public void m6378i(View view, float[] fArr) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls = view.getClass();
        String str = "set" + this.f5652a;
        try {
            int i11 = C1491a.f5659a[this.f5653b.ordinal()];
            Class<?> cls2 = Integer.TYPE;
            Class<?> cls3 = Float.TYPE;
            switch (i11) {
                case 1:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf((m6370a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (m6370a((int) (fArr[3] * 255.0f)) << 24) | (m6370a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | m6370a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f))));
                    return;
                case 2:
                    Method method = cls.getMethod(str, Drawable.class);
                    int iM6370a = (m6370a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (m6370a((int) (fArr[3] * 255.0f)) << 24) | (m6370a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | m6370a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(iM6370a);
                    method.invoke(view, colorDrawable);
                    return;
                case 3:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf((int) fArr[0]));
                    return;
                case 4:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                case 5:
                    throw new RuntimeException("unable to interpolate strings " + this.f5652a);
                case 6:
                    cls.getMethod(str, Boolean.TYPE).invoke(view, Boolean.valueOf(fArr[0] > 0.5f));
                    return;
                case 7:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException e11) {
            Log.e("TransitionLayout", "cannot access method " + str + "on View \"" + AbstractC1436a.m5746c(view) + "\"");
            e11.printStackTrace();
        } catch (NoSuchMethodException e12) {
            Log.e("TransitionLayout", "no method " + str + "on View \"" + AbstractC1436a.m5746c(view) + "\"");
            e12.printStackTrace();
        } catch (InvocationTargetException e13) {
            e13.printStackTrace();
        }
    }

    /* renamed from: j */
    public void m6379j(Object obj) {
        switch (C1491a.f5659a[this.f5653b.ordinal()]) {
            case 1:
            case 2:
                this.f5658g = ((Integer) obj).intValue();
                break;
            case 3:
                this.f5654c = ((Integer) obj).intValue();
                break;
            case 4:
                this.f5655d = ((Float) obj).floatValue();
                break;
            case 5:
                this.f5656e = (String) obj;
                break;
            case 6:
                this.f5657f = ((Boolean) obj).booleanValue();
                break;
            case 7:
                this.f5655d = ((Float) obj).floatValue();
                break;
        }
    }

    public ConstraintAttribute(ConstraintAttribute constraintAttribute, Object obj) {
        this.f5652a = constraintAttribute.f5652a;
        this.f5653b = constraintAttribute.f5653b;
        m6379j(obj);
    }
}
