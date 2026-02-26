package com.google.android.gms.common.server.response;

import android.os.Parcel;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.converter.zaa;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import n00.AbstractC19269c;
import n00.AbstractC19279m;
import n00.AbstractC19280n;

/* loaded from: classes5.dex */
public abstract class FastJsonResponse {

    /* renamed from: com.google.android.gms.common.server.response.FastJsonResponse$a */
    public interface InterfaceC8932a {
        /* renamed from: b */
        Object mo34169b(Object obj);
    }

    /* renamed from: f */
    public static final Object m34173f(Field field, Object obj) {
        return field.m34189h2() != null ? field.m34188g2(obj) : obj;
    }

    /* renamed from: g */
    public static final void m34174g(StringBuilder sb2, Field field, Object obj) {
        int i11 = field.f28321b;
        if (i11 == 11) {
            Class cls = field.f28327h;
            AbstractC13910m.m49335l(cls);
            sb2.append(((FastJsonResponse) cls.cast(obj)).toString());
        } else {
            if (i11 != 7) {
                sb2.append(obj);
                return;
            }
            sb2.append("\"");
            sb2.append(AbstractC19279m.m61930a((String) obj));
            sb2.append("\"");
        }
    }

    /* renamed from: a */
    public abstract Map mo33841a();

    /* renamed from: b */
    public Object mo33842b(Field field) {
        String str = field.f28325f;
        if (field.f28327h == null) {
            return mo34175c(str);
        }
        AbstractC13910m.m49341r(mo34175c(str) == null, "Concrete field shouldn't be value object: %s", str);
        try {
            char upperCase = Character.toUpperCase(str.charAt(0));
            String strSubstring = str.substring(1);
            StringBuilder sb2 = new StringBuilder(String.valueOf(upperCase).length() + 3 + String.valueOf(strSubstring).length());
            sb2.append("get");
            sb2.append(upperCase);
            sb2.append(strSubstring);
            return getClass().getMethod(sb2.toString(), null).invoke(this, null);
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: c */
    public abstract Object mo34175c(String str);

    /* renamed from: d */
    public boolean mo33843d(Field field) {
        if (field.f28323d != 11) {
            return mo34176e(field.f28325f);
        }
        if (field.f28324e) {
            throw new UnsupportedOperationException("Concrete type arrays not supported");
        }
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    /* renamed from: e */
    public abstract boolean mo34176e(String str);

    public String toString() {
        Map mapMo33841a = mo33841a();
        StringBuilder sb2 = new StringBuilder(100);
        for (String str : mapMo33841a.keySet()) {
            Field field = (Field) mapMo33841a.get(str);
            if (mo33843d(field)) {
                Object objM34173f = m34173f(field, mo33842b(field));
                if (sb2.length() == 0) {
                    sb2.append("{");
                } else {
                    sb2.append(",");
                }
                sb2.append("\"");
                sb2.append(str);
                sb2.append("\":");
                if (objM34173f != null) {
                    switch (field.f28323d) {
                        case 8:
                            sb2.append("\"");
                            sb2.append(AbstractC19269c.m61910b((byte[]) objM34173f));
                            sb2.append("\"");
                            break;
                        case 9:
                            sb2.append("\"");
                            sb2.append(AbstractC19269c.m61911c((byte[]) objM34173f));
                            sb2.append("\"");
                            break;
                        case 10:
                            AbstractC19280n.m61931a(sb2, (HashMap) objM34173f);
                            break;
                        default:
                            if (field.f28322c) {
                                ArrayList arrayList = (ArrayList) objM34173f;
                                sb2.append("[");
                                int size = arrayList.size();
                                for (int i11 = 0; i11 < size; i11++) {
                                    if (i11 > 0) {
                                        sb2.append(",");
                                    }
                                    Object obj = arrayList.get(i11);
                                    if (obj != null) {
                                        m34174g(sb2, field, obj);
                                    }
                                }
                                sb2.append("]");
                                break;
                            } else {
                                m34174g(sb2, field, objM34173f);
                                break;
                            }
                    }
                } else {
                    sb2.append("null");
                }
            }
        }
        if (sb2.length() > 0) {
            sb2.append("}");
        } else {
            sb2.append("{}");
        }
        return sb2.toString();
    }

    @SafeParcelable.Class
    @ShowFirstParty
    @KeepForSdk
    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final C8933a CREATOR = new C8933a();

        /* renamed from: a */
        public final int f28320a;

        /* renamed from: b */
        public final int f28321b;

        /* renamed from: c */
        public final boolean f28322c;

        /* renamed from: d */
        public final int f28323d;

        /* renamed from: e */
        public final boolean f28324e;

        /* renamed from: f */
        public final String f28325f;

        /* renamed from: g */
        public final int f28326g;

        /* renamed from: h */
        public final Class f28327h;

        /* renamed from: i */
        public final String f28328i;

        /* renamed from: j */
        public zan f28329j;

        /* renamed from: k */
        public final InterfaceC8932a f28330k;

        public Field(int i11, int i12, boolean z11, int i13, boolean z12, String str, int i14, String str2, zaa zaaVar) {
            this.f28320a = i11;
            this.f28321b = i12;
            this.f28322c = z11;
            this.f28323d = i13;
            this.f28324e = z12;
            this.f28325f = str;
            this.f28326g = i14;
            if (str2 == null) {
                this.f28327h = null;
                this.f28328i = null;
            } else {
                this.f28327h = SafeParcelResponse.class;
                this.f28328i = str2;
            }
            if (zaaVar == null) {
                this.f28330k = null;
            } else {
                this.f28330k = zaaVar.m34172k();
            }
        }

        /* renamed from: Q0 */
        public static Field m34177Q0(String str, int i11) {
            return new Field(7, true, 7, true, str, i11, null, null);
        }

        /* renamed from: d0 */
        public static Field m34178d0(String str, int i11) {
            return new Field(0, false, 0, false, str, i11, null, null);
        }

        /* renamed from: i */
        public static Field m34179i(String str, int i11) {
            return new Field(8, false, 8, false, str, i11, null, null);
        }

        /* renamed from: k */
        public static Field m34180k(String str, int i11, Class cls) {
            return new Field(11, false, 11, false, str, i11, cls, null);
        }

        /* renamed from: t */
        public static Field m34181t(String str, int i11, Class cls) {
            return new Field(11, true, 11, true, str, i11, cls, null);
        }

        /* renamed from: x0 */
        public static Field m34182x0(String str, int i11) {
            return new Field(7, false, 7, false, str, i11, null, null);
        }

        /* renamed from: B1 */
        public final boolean m34183B1() {
            return this.f28330k != null;
        }

        /* renamed from: Y0 */
        public int m34184Y0() {
            return this.f28326g;
        }

        /* renamed from: Y1 */
        public final void m34185Y1(zan zanVar) {
            this.f28329j = zanVar;
        }

        /* renamed from: e2 */
        public final zaa m34186e2() {
            InterfaceC8932a interfaceC8932a = this.f28330k;
            if (interfaceC8932a == null) {
                return null;
            }
            return zaa.m34171i(interfaceC8932a);
        }

        /* renamed from: f2 */
        public final Map m34187f2() {
            String str = this.f28328i;
            AbstractC13910m.m49335l(str);
            AbstractC13910m.m49335l(this.f28329j);
            return (Map) AbstractC13910m.m49335l(this.f28329j.m34196k(str));
        }

        /* renamed from: g2 */
        public final Object m34188g2(Object obj) {
            InterfaceC8932a interfaceC8932a = this.f28330k;
            AbstractC13910m.m49335l(interfaceC8932a);
            return interfaceC8932a.mo34169b(obj);
        }

        /* renamed from: h2 */
        public final /* synthetic */ InterfaceC8932a m34189h2() {
            return this.f28330k;
        }

        public final String toString() {
            AbstractC13904k.a aVarM49316a = AbstractC13904k.m49315c(this).m49316a("versionCode", Integer.valueOf(this.f28320a)).m49316a("typeIn", Integer.valueOf(this.f28321b)).m49316a("typeInArray", Boolean.valueOf(this.f28322c)).m49316a("typeOut", Integer.valueOf(this.f28323d)).m49316a("typeOutArray", Boolean.valueOf(this.f28324e)).m49316a("outputFieldName", this.f28325f).m49316a("safeParcelFieldId", Integer.valueOf(this.f28326g)).m49316a("concreteTypeName", m34190u1());
            Class cls = this.f28327h;
            if (cls != null) {
                aVarM49316a.m49316a("concreteType.class", cls.getCanonicalName());
            }
            InterfaceC8932a interfaceC8932a = this.f28330k;
            if (interfaceC8932a != null) {
                aVarM49316a.m49316a("converterName", interfaceC8932a.getClass().getCanonicalName());
            }
            return aVarM49316a.toString();
        }

        /* renamed from: u1 */
        public final String m34190u1() {
            String str = this.f28328i;
            if (str == null) {
                return null;
            }
            return str;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i11) {
            int i12 = this.f28320a;
            int iM49832a = AbstractC14106a.m49832a(parcel);
            AbstractC14106a.m49844m(parcel, 1, i12);
            AbstractC14106a.m49844m(parcel, 2, this.f28321b);
            AbstractC14106a.m49834c(parcel, 3, this.f28322c);
            AbstractC14106a.m49844m(parcel, 4, this.f28323d);
            AbstractC14106a.m49834c(parcel, 5, this.f28324e);
            AbstractC14106a.m49853v(parcel, 6, this.f28325f, false);
            AbstractC14106a.m49844m(parcel, 7, m34184Y0());
            AbstractC14106a.m49853v(parcel, 8, m34190u1(), false);
            AbstractC14106a.m49851t(parcel, 9, m34186e2(), i11, false);
            AbstractC14106a.m49833b(parcel, iM49832a);
        }

        public Field(int i11, boolean z11, int i12, boolean z12, String str, int i13, Class cls, InterfaceC8932a interfaceC8932a) {
            this.f28320a = 1;
            this.f28321b = i11;
            this.f28322c = z11;
            this.f28323d = i12;
            this.f28324e = z12;
            this.f28325f = str;
            this.f28326g = i13;
            this.f28327h = cls;
            if (cls == null) {
                this.f28328i = null;
            } else {
                this.f28328i = cls.getCanonicalName();
            }
            this.f28330k = interfaceC8932a;
        }
    }
}
