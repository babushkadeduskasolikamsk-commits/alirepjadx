package android.taobao.windvane.cache;

import android.os.Process;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p235g0.AbstractC14671l;
import p315j$.util.DesugarCollections;
import p418n.AbstractC19260a;

/* loaded from: classes.dex */
public class WVFileCache {

    /* renamed from: j */
    public static String f707j = "WVFileCache";

    /* renamed from: a */
    public String f708a;

    /* renamed from: b */
    public String f709b;

    /* renamed from: c */
    public boolean f710c;

    /* renamed from: f */
    public RandomAccessFile f713f;

    /* renamed from: g */
    public FileChannel f714g;

    /* renamed from: i */
    public int f716i;

    /* renamed from: e */
    public Map f712e = DesugarCollections.synchronizedMap(new FixedSizeLinkedHashMap());

    /* renamed from: h */
    public boolean f715h = true;

    /* renamed from: d */
    public boolean f711d = false;

    public class FixedSizeLinkedHashMap<K, V> extends LinkedHashMap<K, V> {
        private static final long serialVersionUID = 1;

        public FixedSizeLinkedHashMap() {
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<K, V> entry) throws IOException {
            if (size() <= WVFileCache.this.f716i) {
                return false;
            }
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a(WVFileCache.f707j, "removeEldestEntry, size:" + size() + " " + entry.getKey());
            }
            V value = entry.getValue();
            if (!(value instanceof C0291d)) {
                return true;
            }
            C0291d c0291d = (C0291d) value;
            if (!AbstractC19260a.m61813a(new File(WVFileCache.this.f708a, c0291d.f725c))) {
                return true;
            }
            AbstractC0292e.m929d(3, c0291d, WVFileCache.this.f714g);
            return true;
        }
    }

    public WVFileCache(String str, String str2, int i11, boolean z11) {
        this.f708a = str;
        this.f709b = str2;
        this.f716i = i11;
        this.f710c = z11;
    }

    /* renamed from: e */
    public boolean m906e() {
        String[] list;
        if (!this.f711d || (list = new File(this.f708a).list()) == null) {
            return false;
        }
        boolean zM908g = true;
        for (String str : list) {
            zM908g &= m908g(str);
        }
        return zM908g;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009b  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m907f() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.taobao.windvane.cache.WVFileCache.m907f():boolean");
    }

    public void finalize() throws Throwable {
        RandomAccessFile randomAccessFile = this.f713f;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        FileChannel fileChannel = this.f714g;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        super.finalize();
    }

    /* renamed from: g */
    public boolean m908g(String str) throws IOException {
        C0291d c0291d;
        if (this.f711d && str != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            File file = new File(this.f708a, str);
            zDelete = file.isFile() ? file.delete() : false;
            if ((zDelete || !file.exists()) && (c0291d = (C0291d) this.f712e.get(str)) != null) {
                AbstractC14671l.m51719a(f707j, "delete success");
                AbstractC0292e.m929d(3, c0291d, this.f714g);
                this.f712e.remove(str);
                if (!AbstractC14671l.m51726h()) {
                    return true;
                }
                AbstractC14671l.m51719a(f707j, "delete time cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                return true;
            }
        }
        return zDelete;
    }

    /* renamed from: h */
    public String m909h() {
        return this.f708a;
    }

    /* renamed from: i */
    public synchronized boolean m910i() {
        if (!this.f711d) {
            File file = new File(this.f709b, "wv_web_info.dat");
            if (!file.exists()) {
                new File(this.f709b).mkdirs();
                try {
                    file.createNewFile();
                } catch (IOException e11) {
                    AbstractC14671l.m51722d(f707j, "init createNewFile:" + e11.getMessage());
                    return false;
                }
            }
            new File(this.f708a).mkdirs();
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file.getAbsolutePath(), "rw");
                this.f713f = randomAccessFile;
                if (this.f714g == null) {
                    this.f714g = randomAccessFile.getChannel();
                }
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51719a(f707j, "lock success process is " + Process.myPid());
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!m907f()) {
                    return false;
                }
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51719a(f707j, "init time cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
                this.f711d = true;
                m912k(this.f716i);
                if (this.f712e.size() == 0) {
                    m906e();
                }
            } catch (Exception e12) {
                AbstractC14671l.m51722d(f707j, "init fInfoOs RandomAccessFile:" + e12.getMessage());
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    public final void m911j() throws IOException {
        AbstractC14671l.m51719a(f707j, "onFileOverflow");
        ArrayList arrayList = new ArrayList();
        Set<Map.Entry> setEntrySet = this.f712e.entrySet();
        int size = this.f712e.size();
        for (Map.Entry entry : setEntrySet) {
            if (size < this.f716i) {
                break;
            }
            C0291d c0291d = (C0291d) entry.getValue();
            if (c0291d != null) {
                arrayList.add(c0291d);
            }
            size--;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m908g(((C0291d) it.next()).f725c);
        }
    }

    /* renamed from: k */
    public final void m912k(int i11) throws IOException {
        if (this.f712e.size() > i11) {
            m911j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m913l(android.taobao.windvane.cache.C0291d r8, java.nio.ByteBuffer r9) throws java.lang.Throwable {
        /*
            r7 = this;
            r0 = 0
            if (r8 == 0) goto Laa
            java.lang.String r1 = r8.f725c
            if (r1 != 0) goto L9
            goto Laa
        L9:
            boolean r2 = p235g0.AbstractC14671l.m51726h()
            if (r2 == 0) goto L25
            java.lang.String r2 = android.taobao.windvane.cache.WVFileCache.f707j
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "write:"
            r3.append(r4)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            p235g0.AbstractC14671l.m51719a(r2, r3)
        L25:
            boolean r2 = r7.f711d
            if (r2 == 0) goto Laa
            java.io.File r2 = new java.io.File
            java.lang.String r3 = r7.f708a
            r2.<init>(r3, r1)
            boolean r9 = p418n.AbstractC19260a.m61819g(r2, r9)     // Catch: android.taobao.windvane.file.NotEnoughSpace -> L35
            goto L69
        L35:
            r3 = move-exception
            java.lang.String r4 = android.taobao.windvane.cache.WVFileCache.f707j
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "write error. fileName="
            r5.append(r6)
            r5.append(r1)
            java.lang.String r6 = ". NotEnoughSpace: "
            r5.append(r6)
            java.lang.String r3 = r3.getMessage()
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            p235g0.AbstractC14671l.m51722d(r4, r3)
            boolean r3 = r7.f715h
            if (r3 == 0) goto L68
            r7.m906e()
            boolean r9 = p418n.AbstractC19260a.m61819g(r2, r9)     // Catch: android.taobao.windvane.file.NotEnoughSpace -> L64
            goto L69
        L64:
            r9 = move-exception
            r9.printStackTrace()
        L68:
            r9 = 0
        L69:
            if (r9 == 0) goto Laa
            java.util.Map r9 = r7.f712e
            java.lang.Object r9 = r9.get(r1)
            android.taobao.windvane.cache.d r9 = (android.taobao.windvane.cache.C0291d) r9
            if (r9 == 0) goto L91
            java.lang.String r0 = android.taobao.windvane.cache.WVFileCache.f707j
            java.lang.String r2 = "writed success, file exist"
            p235g0.AbstractC14671l.m51719a(r0, r2)
            long r2 = r9.f730h
            r8.f730h = r2
            r9 = 2
            java.nio.channels.FileChannel r0 = r7.f714g
            android.taobao.windvane.cache.d r8 = android.taobao.windvane.cache.AbstractC0292e.m929d(r9, r8, r0)
            java.util.Map r9 = r7.f712e
            android.taobao.windvane.cache.d r8 = r8.m925b()
            r9.put(r1, r8)
            goto La8
        L91:
            java.lang.String r9 = android.taobao.windvane.cache.WVFileCache.f707j
            java.lang.String r0 = "writed success, file do not exist"
            p235g0.AbstractC14671l.m51719a(r9, r0)
            r9 = 4
            java.nio.channels.FileChannel r0 = r7.f714g
            android.taobao.windvane.cache.d r8 = android.taobao.windvane.cache.AbstractC0292e.m929d(r9, r8, r0)
            java.util.Map r9 = r7.f712e
            android.taobao.windvane.cache.d r8 = r8.m925b()
            r9.put(r1, r8)
        La8:
            r8 = 1
            return r8
        Laa:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.taobao.windvane.cache.WVFileCache.m913l(android.taobao.windvane.cache.d, java.nio.ByteBuffer):boolean");
    }
}
