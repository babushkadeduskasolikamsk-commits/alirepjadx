package a40;

import java.util.HashMap;

/* renamed from: a40.c */
/* loaded from: classes.dex */
public class C0112c implements InterfaceC0113d {

    /* renamed from: a */
    public final int f214a;

    public C0112c(int i11) {
        this.f214a = i11;
    }

    /* renamed from: b */
    public static boolean m384b(StackTraceElement[] stackTraceElementArr, int i11, int i12) {
        int i13 = i12 - i11;
        if (i12 + i13 > stackTraceElementArr.length) {
            return false;
        }
        for (int i14 = 0; i14 < i13; i14++) {
            if (!stackTraceElementArr[i11 + i14].equals(stackTraceElementArr[i12 + i14])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static StackTraceElement[] m385c(StackTraceElement[] stackTraceElementArr, int i11) {
        int i12;
        HashMap map = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i13 = 0;
        int i14 = 0;
        int i15 = 1;
        while (i13 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i13];
            Integer num = (Integer) map.get(stackTraceElement);
            if (num == null || !m384b(stackTraceElementArr, num.intValue(), i13)) {
                stackTraceElementArr2[i14] = stackTraceElementArr[i13];
                i14++;
                i12 = i13;
                i15 = 1;
            } else {
                int iIntValue = i13 - num.intValue();
                if (i15 < i11) {
                    System.arraycopy(stackTraceElementArr, i13, stackTraceElementArr2, i14, iIntValue);
                    i14 += iIntValue;
                    i15++;
                }
                i12 = (iIntValue - 1) + i13;
            }
            map.put(stackTraceElement, Integer.valueOf(i13));
            i13 = i12 + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i14];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i14);
        return stackTraceElementArr3;
    }

    @Override // a40.InterfaceC0113d
    /* renamed from: a */
    public StackTraceElement[] mo383a(StackTraceElement[] stackTraceElementArr) {
        StackTraceElement[] stackTraceElementArrM385c = m385c(stackTraceElementArr, this.f214a);
        return stackTraceElementArrM385c.length < stackTraceElementArr.length ? stackTraceElementArrM385c : stackTraceElementArr;
    }
}
