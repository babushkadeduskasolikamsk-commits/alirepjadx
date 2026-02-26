package androidx.media;

import androidx.annotation.RestrictTo;
import java.util.Arrays;

@RestrictTo
/* loaded from: classes3.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a */
    public int f7913a = 0;

    /* renamed from: b */
    public int f7914b = 0;

    /* renamed from: c */
    public int f7915c = 0;

    /* renamed from: d */
    public int f7916d = -1;

    @RestrictTo
    public AudioAttributesImplBase() {
    }

    /* renamed from: a */
    public int m10463a() {
        return this.f7914b;
    }

    /* renamed from: b */
    public int m10464b() {
        int i11 = this.f7915c;
        int iM10465c = m10465c();
        if (iM10465c == 6) {
            i11 |= 4;
        } else if (iM10465c == 7) {
            i11 |= 1;
        }
        return i11 & 273;
    }

    /* renamed from: c */
    public int m10465c() {
        int i11 = this.f7916d;
        return i11 != -1 ? i11 : AudioAttributesCompat.m10461a(false, this.f7915c, this.f7913a);
    }

    /* renamed from: d */
    public int m10466d() {
        return this.f7913a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f7914b == audioAttributesImplBase.m10463a() && this.f7915c == audioAttributesImplBase.m10464b() && this.f7913a == audioAttributesImplBase.m10466d() && this.f7916d == audioAttributesImplBase.f7916d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7914b), Integer.valueOf(this.f7915c), Integer.valueOf(this.f7913a), Integer.valueOf(this.f7916d)});
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f7916d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f7916d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        sb2.append(AudioAttributesCompat.m10462b(this.f7913a));
        sb2.append(" content=");
        sb2.append(this.f7914b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.f7915c).toUpperCase());
        return sb2.toString();
    }
}
