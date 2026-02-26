package l10;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Property;
import androidx.collection.C1390g0;
import java.util.ArrayList;
import java.util.List;

/* renamed from: l10.g */
/* loaded from: classes5.dex */
public class C18840g {

    /* renamed from: a */
    public final C1390g0 f54924a = new C1390g0();

    /* renamed from: b */
    public final C1390g0 f54925b = new C1390g0();

    /* renamed from: a */
    public static void m60544a(C18840g c18840g, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            c18840g.m60554k(objectAnimator.getPropertyName(), objectAnimator.getValues());
            c18840g.m60555l(objectAnimator.getPropertyName(), C18841h.m60556b(objectAnimator));
        } else {
            throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
        }
    }

    /* renamed from: c */
    public static C18840g m60545c(Context context, TypedArray typedArray, int i11) {
        int resourceId;
        if (!typedArray.hasValue(i11) || (resourceId = typedArray.getResourceId(i11, 0)) == 0) {
            return null;
        }
        return m60546d(context, resourceId);
    }

    /* renamed from: d */
    public static C18840g m60546d(Context context, int i11) throws Resources.NotFoundException {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i11);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return m60547e(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return m60547e(arrayList);
        } catch (Exception unused) {
            Integer.toHexString(i11);
            return null;
        }
    }

    /* renamed from: e */
    public static C18840g m60547e(List list) {
        C18840g c18840g = new C18840g();
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            m60544a(c18840g, (Animator) list.get(i11));
        }
        return c18840g;
    }

    /* renamed from: b */
    public final PropertyValuesHolder[] m60548b(PropertyValuesHolder[] propertyValuesHolderArr) {
        PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[propertyValuesHolderArr.length];
        for (int i11 = 0; i11 < propertyValuesHolderArr.length; i11++) {
            propertyValuesHolderArr2[i11] = propertyValuesHolderArr[i11].clone();
        }
        return propertyValuesHolderArr2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18840g) {
            return this.f54924a.equals(((C18840g) obj).f54924a);
        }
        return false;
    }

    /* renamed from: f */
    public ObjectAnimator m60549f(String str, Object obj, Property property) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(obj, m60550g(str));
        objectAnimatorOfPropertyValuesHolder.setProperty(property);
        m60551h(str).m60558a(objectAnimatorOfPropertyValuesHolder);
        return objectAnimatorOfPropertyValuesHolder;
    }

    /* renamed from: g */
    public PropertyValuesHolder[] m60550g(String str) {
        if (m60552i(str)) {
            return m60548b((PropertyValuesHolder[]) this.f54925b.get(str));
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: h */
    public C18841h m60551h(String str) {
        if (m60553j(str)) {
            return (C18841h) this.f54924a.get(str);
        }
        throw new IllegalArgumentException();
    }

    public int hashCode() {
        return this.f54924a.hashCode();
    }

    /* renamed from: i */
    public boolean m60552i(String str) {
        return this.f54925b.get(str) != null;
    }

    /* renamed from: j */
    public boolean m60553j(String str) {
        return this.f54924a.get(str) != null;
    }

    /* renamed from: k */
    public void m60554k(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f54925b.put(str, propertyValuesHolderArr);
    }

    /* renamed from: l */
    public void m60555l(String str, C18841h c18841h) {
        this.f54924a.put(str, c18841h);
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f54924a + "}\n";
    }
}
