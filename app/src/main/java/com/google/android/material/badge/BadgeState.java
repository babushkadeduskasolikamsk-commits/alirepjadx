package com.google.android.material.badge;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.material.internal.AbstractC10968z;
import d20.AbstractC13952c;
import d20.C13953d;
import java.io.IOException;
import java.util.Locale;
import k10.AbstractC17637e;
import k10.AbstractC17642j;
import k10.AbstractC17643k;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import kotlin.KotlinVersion;
import org.xmlpull.v1.XmlPullParserException;
import v10.AbstractC22329c;

/* loaded from: classes5.dex */
public final class BadgeState {

    /* renamed from: a */
    public final State f32734a;

    /* renamed from: b */
    public final State f32735b;

    /* renamed from: c */
    public final float f32736c;

    /* renamed from: d */
    public final float f32737d;

    /* renamed from: e */
    public final float f32738e;

    /* renamed from: f */
    public final float f32739f;

    /* renamed from: g */
    public final float f32740g;

    /* renamed from: h */
    public final float f32741h;

    /* renamed from: i */
    public final int f32742i;

    /* renamed from: j */
    public final int f32743j;

    /* renamed from: k */
    public int f32744k;

    public BadgeState(Context context, int i11, int i12, int i13, State state) throws XmlPullParserException, Resources.NotFoundException, IOException {
        State state2 = new State();
        this.f32735b = state2;
        state = state == null ? new State() : state;
        if (i11 != 0) {
            state.f32749a = i11;
        }
        TypedArray typedArrayM37918a = m37918a(context, state.f32749a, i12, i13);
        Resources resources = context.getResources();
        this.f32736c = typedArrayM37918a.getDimensionPixelSize(AbstractC17645m.f51390K, -1);
        this.f32742i = context.getResources().getDimensionPixelSize(AbstractC17637e.f50997l0);
        this.f32743j = context.getResources().getDimensionPixelSize(AbstractC17637e.f51001n0);
        this.f32737d = typedArrayM37918a.getDimensionPixelSize(AbstractC17645m.f51530U, -1);
        this.f32738e = typedArrayM37918a.getDimension(AbstractC17645m.f51502S, resources.getDimension(AbstractC17637e.f51022y));
        this.f32740g = typedArrayM37918a.getDimension(AbstractC17645m.f51569X, resources.getDimension(AbstractC17637e.f51024z));
        this.f32739f = typedArrayM37918a.getDimension(AbstractC17645m.f51376J, resources.getDimension(AbstractC17637e.f51022y));
        this.f32741h = typedArrayM37918a.getDimension(AbstractC17645m.f51516T, resources.getDimension(AbstractC17637e.f51024z));
        boolean z11 = true;
        this.f32744k = typedArrayM37918a.getInt(AbstractC17645m.f51665e0, 1);
        state2.f32757i = state.f32757i == -2 ? KotlinVersion.MAX_COMPONENT_VALUE : state.f32757i;
        if (state.f32759k != -2) {
            state2.f32759k = state.f32759k;
        } else if (typedArrayM37918a.hasValue(AbstractC17645m.f51651d0)) {
            state2.f32759k = typedArrayM37918a.getInt(AbstractC17645m.f51651d0, 0);
        } else {
            state2.f32759k = -1;
        }
        if (state.f32758j != null) {
            state2.f32758j = state.f32758j;
        } else if (typedArrayM37918a.hasValue(AbstractC17645m.f51432N)) {
            state2.f32758j = typedArrayM37918a.getString(AbstractC17645m.f51432N);
        }
        state2.f32763o = state.f32763o;
        state2.f32764p = state.f32764p == null ? context.getString(AbstractC17643k.f51194p) : state.f32764p;
        state2.f32765q = state.f32765q == 0 ? AbstractC17642j.f51153a : state.f32765q;
        state2.f32766r = state.f32766r == 0 ? AbstractC17643k.f51199u : state.f32766r;
        if (state.f32768t != null && !state.f32768t.booleanValue()) {
            z11 = false;
        }
        state2.f32768t = Boolean.valueOf(z11);
        state2.f32760l = state.f32760l == -2 ? typedArrayM37918a.getInt(AbstractC17645m.f51623b0, -2) : state.f32760l;
        state2.f32761m = state.f32761m == -2 ? typedArrayM37918a.getInt(AbstractC17645m.f51637c0, -2) : state.f32761m;
        state2.f32753e = Integer.valueOf(state.f32753e == null ? typedArrayM37918a.getResourceId(AbstractC17645m.f51404L, AbstractC17644l.f51225b) : state.f32753e.intValue());
        state2.f32754f = Integer.valueOf(state.f32754f == null ? typedArrayM37918a.getResourceId(AbstractC17645m.f51418M, 0) : state.f32754f.intValue());
        state2.f32755g = Integer.valueOf(state.f32755g == null ? typedArrayM37918a.getResourceId(AbstractC17645m.f51543V, AbstractC17644l.f51225b) : state.f32755g.intValue());
        state2.f32756h = Integer.valueOf(state.f32756h == null ? typedArrayM37918a.getResourceId(AbstractC17645m.f51556W, 0) : state.f32756h.intValue());
        state2.f32750b = Integer.valueOf(state.f32750b == null ? m37892H(context, typedArrayM37918a, AbstractC17645m.f51348H) : state.f32750b.intValue());
        state2.f32752d = Integer.valueOf(state.f32752d == null ? typedArrayM37918a.getResourceId(AbstractC17645m.f51446O, AbstractC17644l.f51229f) : state.f32752d.intValue());
        if (state.f32751c != null) {
            state2.f32751c = state.f32751c;
        } else if (typedArrayM37918a.hasValue(AbstractC17645m.f51460P)) {
            state2.f32751c = Integer.valueOf(m37892H(context, typedArrayM37918a, AbstractC17645m.f51460P));
        } else {
            state2.f32751c = Integer.valueOf(new C13953d(context, state2.f32752d.intValue()).m49416i().getDefaultColor());
        }
        state2.f32767s = Integer.valueOf(state.f32767s == null ? typedArrayM37918a.getInt(AbstractC17645m.f51362I, 8388661) : state.f32767s.intValue());
        state2.f32769u = Integer.valueOf(state.f32769u == null ? typedArrayM37918a.getDimensionPixelSize(AbstractC17645m.f51488R, resources.getDimensionPixelSize(AbstractC17637e.f50999m0)) : state.f32769u.intValue());
        state2.f32770v = Integer.valueOf(state.f32770v == null ? typedArrayM37918a.getDimensionPixelSize(AbstractC17645m.f51474Q, resources.getDimensionPixelSize(AbstractC17637e.f50921A)) : state.f32770v.intValue());
        state2.f32771w = Integer.valueOf(state.f32771w == null ? typedArrayM37918a.getDimensionPixelOffset(AbstractC17645m.f51582Y, 0) : state.f32771w.intValue());
        state2.f32772x = Integer.valueOf(state.f32772x == null ? typedArrayM37918a.getDimensionPixelOffset(AbstractC17645m.f51679f0, 0) : state.f32772x.intValue());
        state2.f32773y = Integer.valueOf(state.f32773y == null ? typedArrayM37918a.getDimensionPixelOffset(AbstractC17645m.f51595Z, state2.f32771w.intValue()) : state.f32773y.intValue());
        state2.f32774z = Integer.valueOf(state.f32774z == null ? typedArrayM37918a.getDimensionPixelOffset(AbstractC17645m.f51693g0, state2.f32772x.intValue()) : state.f32774z.intValue());
        state2.f32747C = Integer.valueOf(state.f32747C == null ? typedArrayM37918a.getDimensionPixelOffset(AbstractC17645m.f51609a0, 0) : state.f32747C.intValue());
        state2.f32745A = Integer.valueOf(state.f32745A == null ? 0 : state.f32745A.intValue());
        state2.f32746B = Integer.valueOf(state.f32746B == null ? 0 : state.f32746B.intValue());
        state2.f32748D = Boolean.valueOf(state.f32748D == null ? typedArrayM37918a.getBoolean(AbstractC17645m.f51334G, false) : state.f32748D.booleanValue());
        typedArrayM37918a.recycle();
        if (state.f32762n == null) {
            state2.f32762n = Build.VERSION.SDK_INT >= 24 ? Locale.getDefault(Locale.Category.FORMAT) : Locale.getDefault();
        } else {
            state2.f32762n = state.f32762n;
        }
        this.f32734a = state;
    }

    /* renamed from: H */
    public static int m37892H(Context context, TypedArray typedArray, int i11) {
        return AbstractC13952c.m49397a(context, typedArray, i11).getDefaultColor();
    }

    /* renamed from: A */
    public int m37893A() {
        return this.f32735b.f32752d.intValue();
    }

    /* renamed from: B */
    public int m37894B() {
        return this.f32735b.f32774z.intValue();
    }

    /* renamed from: C */
    public int m37895C() {
        return this.f32735b.f32772x.intValue();
    }

    /* renamed from: D */
    public boolean m37896D() {
        return this.f32735b.f32759k != -1;
    }

    /* renamed from: E */
    public boolean m37897E() {
        return this.f32735b.f32758j != null;
    }

    /* renamed from: F */
    public boolean m37898F() {
        return this.f32735b.f32748D.booleanValue();
    }

    /* renamed from: G */
    public boolean m37899G() {
        return this.f32735b.f32768t.booleanValue();
    }

    /* renamed from: I */
    public void m37900I(int i11) {
        this.f32734a.f32745A = Integer.valueOf(i11);
        this.f32735b.f32745A = Integer.valueOf(i11);
    }

    /* renamed from: J */
    public void m37901J(int i11) {
        this.f32734a.f32746B = Integer.valueOf(i11);
        this.f32735b.f32746B = Integer.valueOf(i11);
    }

    /* renamed from: K */
    public void m37902K(int i11) {
        this.f32734a.f32757i = i11;
        this.f32735b.f32757i = i11;
    }

    /* renamed from: L */
    public void m37903L(boolean z11) {
        this.f32734a.f32748D = Boolean.valueOf(z11);
        this.f32735b.f32748D = Boolean.valueOf(z11);
    }

    /* renamed from: M */
    public void m37904M(int i11) {
        this.f32734a.f32750b = Integer.valueOf(i11);
        this.f32735b.f32750b = Integer.valueOf(i11);
    }

    /* renamed from: N */
    public void m37905N(int i11) {
        this.f32734a.f32767s = Integer.valueOf(i11);
        this.f32735b.f32767s = Integer.valueOf(i11);
    }

    /* renamed from: O */
    public void m37906O(int i11) {
        this.f32734a.f32769u = Integer.valueOf(i11);
        this.f32735b.f32769u = Integer.valueOf(i11);
    }

    /* renamed from: P */
    public void m37907P(int i11) {
        this.f32734a.f32754f = Integer.valueOf(i11);
        this.f32735b.f32754f = Integer.valueOf(i11);
    }

    /* renamed from: Q */
    public void m37908Q(int i11) {
        this.f32734a.f32753e = Integer.valueOf(i11);
        this.f32735b.f32753e = Integer.valueOf(i11);
    }

    /* renamed from: R */
    public void m37909R(int i11) {
        this.f32734a.f32751c = Integer.valueOf(i11);
        this.f32735b.f32751c = Integer.valueOf(i11);
    }

    /* renamed from: S */
    public void m37910S(int i11) {
        this.f32734a.f32770v = Integer.valueOf(i11);
        this.f32735b.f32770v = Integer.valueOf(i11);
    }

    /* renamed from: T */
    public void m37911T(int i11) {
        this.f32734a.f32756h = Integer.valueOf(i11);
        this.f32735b.f32756h = Integer.valueOf(i11);
    }

    /* renamed from: U */
    public void m37912U(int i11) {
        this.f32734a.f32755g = Integer.valueOf(i11);
        this.f32735b.f32755g = Integer.valueOf(i11);
    }

    /* renamed from: V */
    public void m37913V(int i11) {
        this.f32734a.f32766r = i11;
        this.f32735b.f32766r = i11;
    }

    /* renamed from: W */
    public void m37914W(CharSequence charSequence) {
        this.f32734a.f32763o = charSequence;
        this.f32735b.f32763o = charSequence;
    }

    /* renamed from: X */
    public void m37915X(CharSequence charSequence) {
        this.f32734a.f32764p = charSequence;
        this.f32735b.f32764p = charSequence;
    }

    /* renamed from: Y */
    public void m37916Y(int i11) {
        this.f32734a.f32765q = i11;
        this.f32735b.f32765q = i11;
    }

    /* renamed from: Z */
    public void m37917Z(int i11) {
        this.f32734a.f32773y = Integer.valueOf(i11);
        this.f32735b.f32773y = Integer.valueOf(i11);
    }

    /* renamed from: a */
    public final TypedArray m37918a(Context context, int i11, int i12, int i13) throws XmlPullParserException, Resources.NotFoundException, IOException {
        AttributeSet attributeSetM71226k;
        int styleAttribute;
        if (i11 != 0) {
            attributeSetM71226k = AbstractC22329c.m71226k(context, i11, "badge");
            styleAttribute = attributeSetM71226k.getStyleAttribute();
        } else {
            attributeSetM71226k = null;
            styleAttribute = 0;
        }
        return AbstractC10968z.m39242i(context, attributeSetM71226k, AbstractC17645m.f51320F, i12, styleAttribute == 0 ? i13 : styleAttribute, new int[0]);
    }

    /* renamed from: a0 */
    public void m37919a0(int i11) {
        this.f32734a.f32771w = Integer.valueOf(i11);
        this.f32735b.f32771w = Integer.valueOf(i11);
    }

    /* renamed from: b */
    public int m37920b() {
        return this.f32735b.f32745A.intValue();
    }

    /* renamed from: b0 */
    public void m37921b0(int i11) {
        this.f32734a.f32747C = Integer.valueOf(i11);
        this.f32735b.f32747C = Integer.valueOf(i11);
    }

    /* renamed from: c */
    public int m37922c() {
        return this.f32735b.f32746B.intValue();
    }

    /* renamed from: c0 */
    public void m37923c0(int i11) {
        this.f32734a.f32760l = i11;
        this.f32735b.f32760l = i11;
    }

    /* renamed from: d */
    public int m37924d() {
        return this.f32735b.f32757i;
    }

    /* renamed from: d0 */
    public void m37925d0(int i11) {
        this.f32734a.f32761m = i11;
        this.f32735b.f32761m = i11;
    }

    /* renamed from: e */
    public int m37926e() {
        return this.f32735b.f32750b.intValue();
    }

    /* renamed from: e0 */
    public void m37927e0(int i11) {
        this.f32734a.f32759k = i11;
        this.f32735b.f32759k = i11;
    }

    /* renamed from: f */
    public int m37928f() {
        return this.f32735b.f32767s.intValue();
    }

    /* renamed from: f0 */
    public void m37929f0(Locale locale) {
        this.f32734a.f32762n = locale;
        this.f32735b.f32762n = locale;
    }

    /* renamed from: g */
    public int m37930g() {
        return this.f32735b.f32769u.intValue();
    }

    /* renamed from: g0 */
    public void m37931g0(String str) {
        this.f32734a.f32758j = str;
        this.f32735b.f32758j = str;
    }

    /* renamed from: h */
    public int m37932h() {
        return this.f32735b.f32754f.intValue();
    }

    /* renamed from: h0 */
    public void m37933h0(int i11) {
        this.f32734a.f32752d = Integer.valueOf(i11);
        this.f32735b.f32752d = Integer.valueOf(i11);
    }

    /* renamed from: i */
    public int m37934i() {
        return this.f32735b.f32753e.intValue();
    }

    /* renamed from: i0 */
    public void m37935i0(int i11) {
        this.f32734a.f32774z = Integer.valueOf(i11);
        this.f32735b.f32774z = Integer.valueOf(i11);
    }

    /* renamed from: j */
    public int m37936j() {
        return this.f32735b.f32751c.intValue();
    }

    /* renamed from: j0 */
    public void m37937j0(int i11) {
        this.f32734a.f32772x = Integer.valueOf(i11);
        this.f32735b.f32772x = Integer.valueOf(i11);
    }

    /* renamed from: k */
    public int m37938k() {
        return this.f32735b.f32770v.intValue();
    }

    /* renamed from: k0 */
    public void m37939k0(boolean z11) {
        this.f32734a.f32768t = Boolean.valueOf(z11);
        this.f32735b.f32768t = Boolean.valueOf(z11);
    }

    /* renamed from: l */
    public int m37940l() {
        return this.f32735b.f32756h.intValue();
    }

    /* renamed from: m */
    public int m37941m() {
        return this.f32735b.f32755g.intValue();
    }

    /* renamed from: n */
    public int m37942n() {
        return this.f32735b.f32766r;
    }

    /* renamed from: o */
    public CharSequence m37943o() {
        return this.f32735b.f32763o;
    }

    /* renamed from: p */
    public CharSequence m37944p() {
        return this.f32735b.f32764p;
    }

    /* renamed from: q */
    public int m37945q() {
        return this.f32735b.f32765q;
    }

    /* renamed from: r */
    public int m37946r() {
        return this.f32735b.f32773y.intValue();
    }

    /* renamed from: s */
    public int m37947s() {
        return this.f32735b.f32771w.intValue();
    }

    /* renamed from: t */
    public int m37948t() {
        return this.f32735b.f32747C.intValue();
    }

    /* renamed from: u */
    public int m37949u() {
        return this.f32735b.f32760l;
    }

    /* renamed from: v */
    public int m37950v() {
        return this.f32735b.f32761m;
    }

    /* renamed from: w */
    public int m37951w() {
        return this.f32735b.f32759k;
    }

    /* renamed from: x */
    public Locale m37952x() {
        return this.f32735b.f32762n;
    }

    /* renamed from: y */
    public State m37953y() {
        return this.f32734a;
    }

    /* renamed from: z */
    public String m37954z() {
        return this.f32735b.f32758j;
    }

    public static final class State implements Parcelable {
        public static final Parcelable.Creator<State> CREATOR = new C10791a();

        /* renamed from: A */
        public Integer f32745A;

        /* renamed from: B */
        public Integer f32746B;

        /* renamed from: C */
        public Integer f32747C;

        /* renamed from: D */
        public Boolean f32748D;

        /* renamed from: a */
        public int f32749a;

        /* renamed from: b */
        public Integer f32750b;

        /* renamed from: c */
        public Integer f32751c;

        /* renamed from: d */
        public Integer f32752d;

        /* renamed from: e */
        public Integer f32753e;

        /* renamed from: f */
        public Integer f32754f;

        /* renamed from: g */
        public Integer f32755g;

        /* renamed from: h */
        public Integer f32756h;

        /* renamed from: i */
        public int f32757i;

        /* renamed from: j */
        public String f32758j;

        /* renamed from: k */
        public int f32759k;

        /* renamed from: l */
        public int f32760l;

        /* renamed from: m */
        public int f32761m;

        /* renamed from: n */
        public Locale f32762n;

        /* renamed from: o */
        public CharSequence f32763o;

        /* renamed from: p */
        public CharSequence f32764p;

        /* renamed from: q */
        public int f32765q;

        /* renamed from: r */
        public int f32766r;

        /* renamed from: s */
        public Integer f32767s;

        /* renamed from: t */
        public Boolean f32768t;

        /* renamed from: u */
        public Integer f32769u;

        /* renamed from: v */
        public Integer f32770v;

        /* renamed from: w */
        public Integer f32771w;

        /* renamed from: x */
        public Integer f32772x;

        /* renamed from: y */
        public Integer f32773y;

        /* renamed from: z */
        public Integer f32774z;

        /* renamed from: com.google.android.material.badge.BadgeState$State$a */
        public class C10791a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public State createFromParcel(Parcel parcel) {
                return new State(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public State[] newArray(int i11) {
                return new State[i11];
            }
        }

        public State() {
            this.f32757i = KotlinVersion.MAX_COMPONENT_VALUE;
            this.f32759k = -2;
            this.f32760l = -2;
            this.f32761m = -2;
            this.f32768t = Boolean.TRUE;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.f32749a);
            parcel.writeSerializable(this.f32750b);
            parcel.writeSerializable(this.f32751c);
            parcel.writeSerializable(this.f32752d);
            parcel.writeSerializable(this.f32753e);
            parcel.writeSerializable(this.f32754f);
            parcel.writeSerializable(this.f32755g);
            parcel.writeSerializable(this.f32756h);
            parcel.writeInt(this.f32757i);
            parcel.writeString(this.f32758j);
            parcel.writeInt(this.f32759k);
            parcel.writeInt(this.f32760l);
            parcel.writeInt(this.f32761m);
            CharSequence charSequence = this.f32763o;
            parcel.writeString(charSequence != null ? charSequence.toString() : null);
            CharSequence charSequence2 = this.f32764p;
            parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
            parcel.writeInt(this.f32765q);
            parcel.writeSerializable(this.f32767s);
            parcel.writeSerializable(this.f32769u);
            parcel.writeSerializable(this.f32770v);
            parcel.writeSerializable(this.f32771w);
            parcel.writeSerializable(this.f32772x);
            parcel.writeSerializable(this.f32773y);
            parcel.writeSerializable(this.f32774z);
            parcel.writeSerializable(this.f32747C);
            parcel.writeSerializable(this.f32745A);
            parcel.writeSerializable(this.f32746B);
            parcel.writeSerializable(this.f32768t);
            parcel.writeSerializable(this.f32762n);
            parcel.writeSerializable(this.f32748D);
        }

        public State(Parcel parcel) {
            this.f32757i = KotlinVersion.MAX_COMPONENT_VALUE;
            this.f32759k = -2;
            this.f32760l = -2;
            this.f32761m = -2;
            this.f32768t = Boolean.TRUE;
            this.f32749a = parcel.readInt();
            this.f32750b = (Integer) parcel.readSerializable();
            this.f32751c = (Integer) parcel.readSerializable();
            this.f32752d = (Integer) parcel.readSerializable();
            this.f32753e = (Integer) parcel.readSerializable();
            this.f32754f = (Integer) parcel.readSerializable();
            this.f32755g = (Integer) parcel.readSerializable();
            this.f32756h = (Integer) parcel.readSerializable();
            this.f32757i = parcel.readInt();
            this.f32758j = parcel.readString();
            this.f32759k = parcel.readInt();
            this.f32760l = parcel.readInt();
            this.f32761m = parcel.readInt();
            this.f32763o = parcel.readString();
            this.f32764p = parcel.readString();
            this.f32765q = parcel.readInt();
            this.f32767s = (Integer) parcel.readSerializable();
            this.f32769u = (Integer) parcel.readSerializable();
            this.f32770v = (Integer) parcel.readSerializable();
            this.f32771w = (Integer) parcel.readSerializable();
            this.f32772x = (Integer) parcel.readSerializable();
            this.f32773y = (Integer) parcel.readSerializable();
            this.f32774z = (Integer) parcel.readSerializable();
            this.f32747C = (Integer) parcel.readSerializable();
            this.f32745A = (Integer) parcel.readSerializable();
            this.f32746B = (Integer) parcel.readSerializable();
            this.f32768t = (Boolean) parcel.readSerializable();
            this.f32762n = (Locale) parcel.readSerializable();
            this.f32748D = (Boolean) parcel.readSerializable();
        }
    }
}
