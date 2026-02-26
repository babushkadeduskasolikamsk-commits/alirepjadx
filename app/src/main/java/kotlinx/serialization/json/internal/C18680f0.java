package kotlinx.serialization.json.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Typography;

/* renamed from: kotlinx.serialization.json.internal.f0 */
/* loaded from: classes3.dex */
public final class C18680f0 implements InterfaceC18713w {

    /* renamed from: a */
    public char[] f54212a = C18689k.f54224c.m60162d();

    /* renamed from: b */
    public int f54213b;

    @Override // kotlinx.serialization.json.internal.InterfaceC18713w
    /* renamed from: a */
    public void mo60143a(char c11) {
        m60147e(1);
        char[] cArr = this.f54212a;
        int i11 = this.f54213b;
        this.f54213b = i11 + 1;
        cArr[i11] = c11;
    }

    @Override // kotlinx.serialization.json.internal.InterfaceC18713w
    /* renamed from: b */
    public void mo60144b(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        m60147e(text.length() + 2);
        char[] cArr = this.f54212a;
        int i11 = this.f54213b;
        int i12 = i11 + 1;
        cArr[i11] = Typography.quote;
        int length = text.length();
        text.getChars(0, length, cArr, i12);
        int i13 = length + i12;
        for (int i14 = i12; i14 < i13; i14++) {
            char c11 = cArr[i14];
            if (c11 < AbstractC18710u0.m60234a().length && AbstractC18710u0.m60234a()[c11] != 0) {
                m60146d(i14 - i12, i14, text);
                return;
            }
        }
        cArr[i13] = Typography.quote;
        this.f54213b = i13 + 1;
    }

    @Override // kotlinx.serialization.json.internal.InterfaceC18713w
    /* renamed from: c */
    public void mo60145c(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        m60147e(length);
        text.getChars(0, text.length(), this.f54212a, this.f54213b);
        this.f54213b += length;
    }

    /* renamed from: d */
    public final void m60146d(int i11, int i12, String str) {
        byte b11;
        int length = str.length();
        while (i11 < length) {
            int iM60148f = m60148f(i12, 2);
            char cCharAt = str.charAt(i11);
            if (cCharAt >= AbstractC18710u0.m60234a().length || (b11 = AbstractC18710u0.m60234a()[cCharAt]) == 0) {
                int i13 = iM60148f + 1;
                this.f54212a[iM60148f] = cCharAt;
                i12 = i13;
                i11++;
            } else {
                if (b11 == 1) {
                    String str2 = AbstractC18710u0.m60235b()[cCharAt];
                    Intrinsics.checkNotNull(str2);
                    int iM60148f2 = m60148f(iM60148f, str2.length());
                    str2.getChars(0, str2.length(), this.f54212a, iM60148f2);
                    i12 = iM60148f2 + str2.length();
                    this.f54213b = i12;
                } else {
                    char[] cArr = this.f54212a;
                    cArr[iM60148f] = '\\';
                    cArr[iM60148f + 1] = (char) b11;
                    i12 = iM60148f + 2;
                    this.f54213b = i12;
                }
                i11++;
            }
        }
        int iM60148f3 = m60148f(i12, 1);
        this.f54212a[iM60148f3] = Typography.quote;
        this.f54213b = iM60148f3 + 1;
    }

    /* renamed from: e */
    public final void m60147e(int i11) {
        m60148f(this.f54213b, i11);
    }

    /* renamed from: f */
    public final int m60148f(int i11, int i12) {
        int i13 = i12 + i11;
        char[] cArr = this.f54212a;
        if (cArr.length <= i13) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, RangesKt.coerceAtLeast(i13, i11 * 2));
            Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
            this.f54212a = cArrCopyOf;
        }
        return i11;
    }

    /* renamed from: g */
    public void m60149g() {
        C18689k.f54224c.m60161c(this.f54212a);
    }

    public String toString() {
        return new String(this.f54212a, 0, this.f54213b);
    }

    @Override // kotlinx.serialization.json.internal.InterfaceC18713w
    public void writeLong(long j11) {
        mo60145c(String.valueOf(j11));
    }
}
