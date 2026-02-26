package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.m */
/* loaded from: classes.dex */
public class C8348m implements InterfaceC8346k {

    /* renamed from: d */
    public static final Bitmap.Config[] f25730d;

    /* renamed from: e */
    public static final Bitmap.Config[] f25731e;

    /* renamed from: f */
    public static final Bitmap.Config[] f25732f;

    /* renamed from: g */
    public static final Bitmap.Config[] f25733g;

    /* renamed from: h */
    public static final Bitmap.Config[] f25734h;

    /* renamed from: a */
    public final c f25735a = new c();

    /* renamed from: b */
    public final C8342g f25736b = new C8342g();

    /* renamed from: c */
    public final Map f25737c = new HashMap();

    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.m$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f25738a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f25738a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25738a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25738a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25738a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.m$b */
    public static final class b implements InterfaceC8347l {

        /* renamed from: a */
        public final c f25739a;

        /* renamed from: b */
        public int f25740b;

        /* renamed from: c */
        public Bitmap.Config f25741c;

        public b(c cVar) {
            this.f25739a = cVar;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8347l
        /* renamed from: a */
        public void mo31483a() {
            this.f25739a.m31453c(this);
        }

        /* renamed from: b */
        public void m31511b(int i11, Bitmap.Config config) {
            this.f25740b = i11;
            this.f25741c = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f25740b == bVar.f25740b && AbstractC21946l.m70059e(this.f25741c, bVar.f25741c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i11 = this.f25740b * 31;
            Bitmap.Config config = this.f25741c;
            return i11 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return C8348m.m31506h(this.f25740b, this.f25741c);
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.m$c */
    public static class c extends AbstractC8338c {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.AbstractC8338c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public b mo31451a() {
            return new b(this);
        }

        /* renamed from: e */
        public b m31513e(int i11, Bitmap.Config config) {
            b bVar = (b) m31452b();
            bVar.m31511b(i11, config);
            return bVar;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f25730d = configArr;
        f25731e = configArr;
        f25732f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f25733g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f25734h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    /* renamed from: h */
    public static String m31506h(int i11, Bitmap.Config config) {
        return "[" + i11 + "](" + config + ")";
    }

    /* renamed from: i */
    public static Bitmap.Config[] m31507i(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return f25731e;
        }
        int i11 = a.f25738a[config.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? new Bitmap.Config[]{config} : f25734h : f25733g : f25732f : f25730d;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8346k
    /* renamed from: a */
    public String mo31501a(Bitmap bitmap) {
        return m31506h(AbstractC21946l.m70063i(bitmap), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8346k
    /* renamed from: b */
    public void mo31502b(Bitmap bitmap) {
        b bVarM31513e = this.f25735a.m31513e(AbstractC21946l.m70063i(bitmap), bitmap.getConfig());
        this.f25736b.m31465d(bVarM31513e, bitmap);
        NavigableMap navigableMapM31510j = m31510j(bitmap.getConfig());
        Integer num = (Integer) navigableMapM31510j.get(Integer.valueOf(bVarM31513e.f25740b));
        navigableMapM31510j.put(Integer.valueOf(bVarM31513e.f25740b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8346k
    /* renamed from: c */
    public Bitmap mo31503c(int i11, int i12, Bitmap.Config config) {
        b bVarM31509g = m31509g(AbstractC21946l.m70062h(i11, i12, config), config);
        Bitmap bitmap = (Bitmap) this.f25736b.m31462a(bVarM31509g);
        if (bitmap != null) {
            m31508f(Integer.valueOf(bVarM31509g.f25740b), bitmap);
            bitmap.reconfigure(i11, i12, config);
        }
        return bitmap;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8346k
    /* renamed from: d */
    public String mo31504d(int i11, int i12, Bitmap.Config config) {
        return m31506h(AbstractC21946l.m70062h(i11, i12, config), config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8346k
    /* renamed from: e */
    public int mo31505e(Bitmap bitmap) {
        return AbstractC21946l.m70063i(bitmap);
    }

    /* renamed from: f */
    public final void m31508f(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapM31510j = m31510j(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapM31510j.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapM31510j.remove(num);
                return;
            } else {
                navigableMapM31510j.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + mo31501a(bitmap) + ", this: " + this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        return r0;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.bumptech.glide.load.engine.bitmap_recycle.C8348m.b m31509g(int r9, android.graphics.Bitmap.Config r10) {
        /*
            r8 = this;
            com.bumptech.glide.load.engine.bitmap_recycle.m$c r0 = r8.f25735a
            com.bumptech.glide.load.engine.bitmap_recycle.m$b r0 = r0.m31513e(r9, r10)
            android.graphics.Bitmap$Config[] r1 = m31507i(r10)
            int r2 = r1.length
            r3 = 0
        Lc:
            if (r3 >= r2) goto L4c
            r4 = r1[r3]
            java.util.NavigableMap r5 = r8.m31510j(r4)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)
            java.lang.Object r5 = r5.ceilingKey(r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L49
            int r6 = r5.intValue()
            int r7 = r9 * 8
            if (r6 > r7) goto L49
            int r1 = r5.intValue()
            if (r1 != r9) goto L39
            if (r4 != 0) goto L33
            if (r10 == 0) goto L4c
            goto L39
        L33:
            boolean r9 = r4.equals(r10)
            if (r9 != 0) goto L4c
        L39:
            com.bumptech.glide.load.engine.bitmap_recycle.m$c r9 = r8.f25735a
            r9.m31453c(r0)
            com.bumptech.glide.load.engine.bitmap_recycle.m$c r9 = r8.f25735a
            int r10 = r5.intValue()
            com.bumptech.glide.load.engine.bitmap_recycle.m$b r9 = r9.m31513e(r10, r4)
            return r9
        L49:
            int r3 = r3 + 1
            goto Lc
        L4c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.C8348m.m31509g(int, android.graphics.Bitmap$Config):com.bumptech.glide.load.engine.bitmap_recycle.m$b");
    }

    /* renamed from: j */
    public final NavigableMap m31510j(Bitmap.Config config) {
        NavigableMap navigableMap = (NavigableMap) this.f25737c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f25737c.put(config, treeMap);
        return treeMap;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8346k
    public Bitmap removeLast() {
        Bitmap bitmap = (Bitmap) this.f25736b.m31466f();
        if (bitmap != null) {
            m31508f(Integer.valueOf(AbstractC21946l.m70063i(bitmap)), bitmap);
        }
        return bitmap;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SizeConfigStrategy{groupedMap=");
        sb2.append(this.f25736b);
        sb2.append(", sortedSizes=(");
        for (Map.Entry entry : this.f25737c.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append('[');
            sb2.append(entry.getValue());
            sb2.append("], ");
        }
        if (!this.f25737c.isEmpty()) {
            sb2.replace(sb2.length() - 2, sb2.length(), "");
        }
        sb2.append(")}");
        return sb2.toString();
    }
}
