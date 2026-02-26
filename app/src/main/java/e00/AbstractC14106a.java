package e00;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* renamed from: e00.a */
/* loaded from: classes.dex */
public abstract class AbstractC14106a {
    /* renamed from: A */
    public static void m49828A(Parcel parcel, int i11, int i12) {
        parcel.writeInt(i11 | (i12 << 16));
    }

    /* renamed from: B */
    public static int m49829B(Parcel parcel, int i11) {
        parcel.writeInt(i11 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* renamed from: C */
    public static void m49830C(Parcel parcel, int i11) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i11 - 4);
        parcel.writeInt(iDataPosition - i11);
        parcel.setDataPosition(iDataPosition);
    }

    /* renamed from: D */
    public static void m49831D(Parcel parcel, Parcelable parcelable, int i11) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i11);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }

    /* renamed from: a */
    public static int m49832a(Parcel parcel) {
        return m49829B(parcel, 20293);
    }

    /* renamed from: b */
    public static void m49833b(Parcel parcel, int i11) {
        m49830C(parcel, i11);
    }

    /* renamed from: c */
    public static void m49834c(Parcel parcel, int i11, boolean z11) {
        m49828A(parcel, i11, 4);
        parcel.writeInt(z11 ? 1 : 0);
    }

    /* renamed from: d */
    public static void m49835d(Parcel parcel, int i11, Boolean bool, boolean z11) {
        if (bool != null) {
            m49828A(parcel, i11, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z11) {
            m49828A(parcel, i11, 0);
        }
    }

    /* renamed from: e */
    public static void m49836e(Parcel parcel, int i11, Bundle bundle, boolean z11) {
        if (bundle == null) {
            if (z11) {
                m49828A(parcel, i11, 0);
            }
        } else {
            int iM49829B = m49829B(parcel, i11);
            parcel.writeBundle(bundle);
            m49830C(parcel, iM49829B);
        }
    }

    /* renamed from: f */
    public static void m49837f(Parcel parcel, int i11, byte[] bArr, boolean z11) {
        if (bArr == null) {
            if (z11) {
                m49828A(parcel, i11, 0);
            }
        } else {
            int iM49829B = m49829B(parcel, i11);
            parcel.writeByteArray(bArr);
            m49830C(parcel, iM49829B);
        }
    }

    /* renamed from: g */
    public static void m49838g(Parcel parcel, int i11, byte[][] bArr, boolean z11) {
        if (bArr == null) {
            if (z11) {
                m49828A(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM49829B = m49829B(parcel, i11);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        m49830C(parcel, iM49829B);
    }

    /* renamed from: h */
    public static void m49839h(Parcel parcel, int i11, double d11) {
        m49828A(parcel, i11, 8);
        parcel.writeDouble(d11);
    }

    /* renamed from: i */
    public static void m49840i(Parcel parcel, int i11, Double d11, boolean z11) {
        if (d11 != null) {
            m49828A(parcel, i11, 8);
            parcel.writeDouble(d11.doubleValue());
        } else if (z11) {
            m49828A(parcel, i11, 0);
        }
    }

    /* renamed from: j */
    public static void m49841j(Parcel parcel, int i11, float f11) {
        m49828A(parcel, i11, 4);
        parcel.writeFloat(f11);
    }

    /* renamed from: k */
    public static void m49842k(Parcel parcel, int i11, Float f11, boolean z11) {
        if (f11 != null) {
            m49828A(parcel, i11, 4);
            parcel.writeFloat(f11.floatValue());
        } else if (z11) {
            m49828A(parcel, i11, 0);
        }
    }

    /* renamed from: l */
    public static void m49843l(Parcel parcel, int i11, IBinder iBinder, boolean z11) {
        if (iBinder == null) {
            if (z11) {
                m49828A(parcel, i11, 0);
            }
        } else {
            int iM49829B = m49829B(parcel, i11);
            parcel.writeStrongBinder(iBinder);
            m49830C(parcel, iM49829B);
        }
    }

    /* renamed from: m */
    public static void m49844m(Parcel parcel, int i11, int i12) {
        m49828A(parcel, i11, 4);
        parcel.writeInt(i12);
    }

    /* renamed from: n */
    public static void m49845n(Parcel parcel, int i11, int[] iArr, boolean z11) {
        if (iArr == null) {
            if (z11) {
                m49828A(parcel, i11, 0);
            }
        } else {
            int iM49829B = m49829B(parcel, i11);
            parcel.writeIntArray(iArr);
            m49830C(parcel, iM49829B);
        }
    }

    /* renamed from: o */
    public static void m49846o(Parcel parcel, int i11, List list, boolean z11) {
        if (list == null) {
            if (z11) {
                m49828A(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM49829B = m49829B(parcel, i11);
        int size = list.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            parcel.writeInt(((Integer) list.get(i12)).intValue());
        }
        m49830C(parcel, iM49829B);
    }

    /* renamed from: p */
    public static void m49847p(Parcel parcel, int i11, Integer num, boolean z11) {
        if (num != null) {
            m49828A(parcel, i11, 4);
            parcel.writeInt(num.intValue());
        } else if (z11) {
            m49828A(parcel, i11, 0);
        }
    }

    /* renamed from: q */
    public static void m49848q(Parcel parcel, int i11, long j11) {
        m49828A(parcel, i11, 8);
        parcel.writeLong(j11);
    }

    /* renamed from: r */
    public static void m49849r(Parcel parcel, int i11, Long l11, boolean z11) {
        if (l11 != null) {
            m49828A(parcel, i11, 8);
            parcel.writeLong(l11.longValue());
        } else if (z11) {
            m49828A(parcel, i11, 0);
        }
    }

    /* renamed from: s */
    public static void m49850s(Parcel parcel, int i11, Parcel parcel2, boolean z11) {
        if (parcel2 == null) {
            if (z11) {
                m49828A(parcel, i11, 0);
            }
        } else {
            int iM49829B = m49829B(parcel, i11);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            m49830C(parcel, iM49829B);
        }
    }

    /* renamed from: t */
    public static void m49851t(Parcel parcel, int i11, Parcelable parcelable, int i12, boolean z11) {
        if (parcelable == null) {
            if (z11) {
                m49828A(parcel, i11, 0);
            }
        } else {
            int iM49829B = m49829B(parcel, i11);
            parcelable.writeToParcel(parcel, i12);
            m49830C(parcel, iM49829B);
        }
    }

    /* renamed from: u */
    public static void m49852u(Parcel parcel, int i11, short s11) {
        m49828A(parcel, i11, 4);
        parcel.writeInt(s11);
    }

    /* renamed from: v */
    public static void m49853v(Parcel parcel, int i11, String str, boolean z11) {
        if (str == null) {
            if (z11) {
                m49828A(parcel, i11, 0);
            }
        } else {
            int iM49829B = m49829B(parcel, i11);
            parcel.writeString(str);
            m49830C(parcel, iM49829B);
        }
    }

    /* renamed from: w */
    public static void m49854w(Parcel parcel, int i11, String[] strArr, boolean z11) {
        if (strArr == null) {
            if (z11) {
                m49828A(parcel, i11, 0);
            }
        } else {
            int iM49829B = m49829B(parcel, i11);
            parcel.writeStringArray(strArr);
            m49830C(parcel, iM49829B);
        }
    }

    /* renamed from: x */
    public static void m49855x(Parcel parcel, int i11, List list, boolean z11) {
        if (list == null) {
            if (z11) {
                m49828A(parcel, i11, 0);
            }
        } else {
            int iM49829B = m49829B(parcel, i11);
            parcel.writeStringList(list);
            m49830C(parcel, iM49829B);
        }
    }

    /* renamed from: y */
    public static void m49856y(Parcel parcel, int i11, Parcelable[] parcelableArr, int i12, boolean z11) {
        if (parcelableArr == null) {
            if (z11) {
                m49828A(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM49829B = m49829B(parcel, i11);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                m49831D(parcel, parcelable, i12);
            }
        }
        m49830C(parcel, iM49829B);
    }

    /* renamed from: z */
    public static void m49857z(Parcel parcel, int i11, List list, boolean z11) {
        if (list == null) {
            if (z11) {
                m49828A(parcel, i11, 0);
                return;
            }
            return;
        }
        int iM49829B = m49829B(parcel, i11);
        int size = list.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            Parcelable parcelable = (Parcelable) list.get(i12);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                m49831D(parcel, parcelable, 0);
            }
        }
        m49830C(parcel, iM49829B);
    }
}
