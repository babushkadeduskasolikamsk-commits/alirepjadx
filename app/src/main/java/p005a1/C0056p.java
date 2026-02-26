package p005a1;

import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.AbstractC0967c1;
import androidx.core.util.AbstractC1614i;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import p005a1.C0050j;
import p315j$.util.Objects;

/* renamed from: a1.p */
/* loaded from: classes3.dex */
public class C0056p implements C0050j.a {

    /* renamed from: a */
    public final Object f84a;

    /* renamed from: a1.p$a */
    public static final class a {

        /* renamed from: a */
        public final List f85a;

        /* renamed from: b */
        public final Size f86b;

        /* renamed from: c */
        public final int f87c;

        /* renamed from: d */
        public final int f88d;

        /* renamed from: e */
        public String f89e;

        /* renamed from: f */
        public boolean f90f = false;

        /* renamed from: g */
        public long f91g = 1;

        public a(Surface surface) {
            AbstractC1614i.m7169h(surface, "Surface must not be null");
            this.f85a = Collections.singletonList(surface);
            this.f86b = m134c(surface);
            this.f87c = m132a(surface);
            this.f88d = m133b(surface);
        }

        /* renamed from: a */
        public static int m132a(Surface surface) throws NoSuchMethodException, SecurityException {
            try {
                Method declaredMethod = Class.forName("android.hardware.camera2.legacy.LegacyCameraDevice").getDeclaredMethod("detectSurfaceType", Surface.class);
                if (Build.VERSION.SDK_INT < 22) {
                    declaredMethod.setAccessible(true);
                }
                return ((Integer) declaredMethod.invoke(null, surface)).intValue();
            } catch (ClassNotFoundException e11) {
                e = e11;
                AbstractC0967c1.m3809d("OutputConfigCompat", "Unable to retrieve surface format.", e);
                return 0;
            } catch (IllegalAccessException e12) {
                e = e12;
                AbstractC0967c1.m3809d("OutputConfigCompat", "Unable to retrieve surface format.", e);
                return 0;
            } catch (NoSuchMethodException e13) {
                e = e13;
                AbstractC0967c1.m3809d("OutputConfigCompat", "Unable to retrieve surface format.", e);
                return 0;
            } catch (InvocationTargetException e14) {
                e = e14;
                AbstractC0967c1.m3809d("OutputConfigCompat", "Unable to retrieve surface format.", e);
                return 0;
            }
        }

        /* renamed from: b */
        public static int m133b(Surface surface) {
            try {
                return ((Integer) Surface.class.getDeclaredMethod("getGenerationId", null).invoke(surface, null)).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e11) {
                AbstractC0967c1.m3809d("OutputConfigCompat", "Unable to retrieve surface generation id.", e11);
                return -1;
            }
        }

        /* renamed from: c */
        public static Size m134c(Surface surface) throws NoSuchMethodException, SecurityException {
            try {
                Method declaredMethod = Class.forName("android.hardware.camera2.legacy.LegacyCameraDevice").getDeclaredMethod("getSurfaceSize", Surface.class);
                declaredMethod.setAccessible(true);
                return (Size) declaredMethod.invoke(null, surface);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e11) {
                AbstractC0967c1.m3809d("OutputConfigCompat", "Unable to retrieve surface size.", e11);
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f86b.equals(aVar.f86b) || this.f87c != aVar.f87c || this.f88d != aVar.f88d || this.f90f != aVar.f90f || this.f91g != aVar.f91g || !Objects.equals(this.f89e, aVar.f89e)) {
                return false;
            }
            int iMin = Math.min(this.f85a.size(), aVar.f85a.size());
            for (int i11 = 0; i11 < iMin; i11++) {
                if (this.f85a.get(i11) != aVar.f85a.get(i11)) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            int iHashCode = this.f85a.hashCode() ^ 31;
            int i11 = this.f88d ^ ((iHashCode << 5) - iHashCode);
            int iHashCode2 = this.f86b.hashCode() ^ ((i11 << 5) - i11);
            int i12 = this.f87c ^ ((iHashCode2 << 5) - iHashCode2);
            int i13 = (this.f90f ? 1 : 0) ^ ((i12 << 5) - i12);
            int i14 = (i13 << 5) - i13;
            String str = this.f89e;
            int iHashCode3 = (str == null ? 0 : str.hashCode()) ^ i14;
            return AbstractC0051k.m126a(this.f91g) ^ ((iHashCode3 << 5) - iHashCode3);
        }
    }

    public C0056p(Surface surface) {
        this.f84a = new a(surface);
    }

    @Override // p005a1.C0050j.a
    /* renamed from: b */
    public void mo119b(Surface surface) {
        AbstractC1614i.m7169h(surface, "Surface must not be null");
        if (getSurface() == surface) {
            throw new IllegalStateException("Surface is already added!");
        }
        if (!mo128i()) {
            throw new IllegalStateException("Cannot have 2 surfaces for a non-sharing configuration");
        }
        throw new IllegalArgumentException("Exceeds maximum number of surfaces");
    }

    @Override // p005a1.C0050j.a
    /* renamed from: c */
    public void mo120c(long j11) {
        ((a) this.f84a).f91g = j11;
    }

    @Override // p005a1.C0050j.a
    /* renamed from: d */
    public void mo121d(String str) {
        ((a) this.f84a).f89e = str;
    }

    @Override // p005a1.C0050j.a
    /* renamed from: e */
    public String mo122e() {
        return ((a) this.f84a).f89e;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C0056p) {
            return Objects.equals(this.f84a, ((C0056p) obj).f84a);
        }
        return false;
    }

    @Override // p005a1.C0050j.a
    /* renamed from: f */
    public void mo123f() {
        ((a) this.f84a).f90f = true;
    }

    @Override // p005a1.C0050j.a
    public Surface getSurface() {
        List list = ((a) this.f84a).f85a;
        if (list.size() == 0) {
            return null;
        }
        return (Surface) list.get(0);
    }

    @Override // p005a1.C0050j.a
    /* renamed from: h */
    public Object mo125h() {
        return null;
    }

    public int hashCode() {
        return this.f84a.hashCode();
    }

    /* renamed from: i */
    public boolean mo128i() {
        return ((a) this.f84a).f90f;
    }

    public C0056p(Object obj) {
        this.f84a = obj;
    }

    @Override // p005a1.C0050j.a
    /* renamed from: a */
    public void mo118a(long j11) {
    }

    @Override // p005a1.C0050j.a
    /* renamed from: g */
    public void mo124g(int i11) {
    }
}
