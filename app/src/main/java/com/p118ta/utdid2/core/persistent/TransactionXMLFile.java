package com.p118ta.utdid2.core.persistent;

import com.p118ta.utdid2.core.persistent.MySharedPreferences;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class TransactionXMLFile {
    private static final Object GLOBAL_COMMIT_LOCK = new Object();
    public static final int MODE_PRIVATE = 0;
    private File mPreferencesDir;
    private final Object mSync = new Object();
    private HashMap<File, MySharedPreferencesImpl> sSharedPrefs = new HashMap<>();

    public static final class MySharedPreferencesImpl implements MySharedPreferences {

        /* renamed from: g */
        public static final Object f38513g = new Object();

        /* renamed from: a */
        public final File f38514a;

        /* renamed from: b */
        public final File f38515b;

        /* renamed from: c */
        public final int f38516c;

        /* renamed from: d */
        public Map f38517d;

        /* renamed from: e */
        public boolean f38518e = false;

        /* renamed from: f */
        public WeakHashMap f38519f;

        public final class EditorImpl implements MySharedPreferences.MyEditor {
            private final Map<String, Object> mModified = new HashMap();
            private boolean mClear = false;

            public EditorImpl() {
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor clear() {
                synchronized (this) {
                    this.mClear = true;
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public boolean commit() {
                boolean z11;
                ArrayList arrayList;
                HashSet<MySharedPreferences.OnSharedPreferenceChangeListener> hashSet;
                boolean zM46572h;
                synchronized (TransactionXMLFile.GLOBAL_COMMIT_LOCK) {
                    try {
                        z11 = MySharedPreferencesImpl.this.f38519f.size() > 0;
                        if (z11) {
                            arrayList = new ArrayList();
                            hashSet = new HashSet(MySharedPreferencesImpl.this.f38519f.keySet());
                        } else {
                            arrayList = null;
                            hashSet = null;
                        }
                        synchronized (this) {
                            try {
                                if (this.mClear) {
                                    MySharedPreferencesImpl.this.f38517d.clear();
                                    this.mClear = false;
                                }
                                for (Map.Entry<String, Object> entry : this.mModified.entrySet()) {
                                    String key = entry.getKey();
                                    Object value = entry.getValue();
                                    if (value == this) {
                                        MySharedPreferencesImpl.this.f38517d.remove(key);
                                    } else {
                                        MySharedPreferencesImpl.this.f38517d.put(key, value);
                                    }
                                    if (z11) {
                                        arrayList.add(key);
                                    }
                                }
                                this.mModified.clear();
                            } finally {
                            }
                        }
                        zM46572h = MySharedPreferencesImpl.this.m46572h();
                        if (zM46572h) {
                            MySharedPreferencesImpl.this.m46571g(true);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (z11) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = (String) arrayList.get(size);
                        for (MySharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : hashSet) {
                            if (onSharedPreferenceChangeListener != null) {
                                onSharedPreferenceChangeListener.onSharedPreferenceChanged(MySharedPreferencesImpl.this, str);
                            }
                        }
                    }
                }
                return zM46572h;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor putBoolean(String str, boolean z11) {
                synchronized (this) {
                    this.mModified.put(str, Boolean.valueOf(z11));
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor putFloat(String str, float f11) {
                synchronized (this) {
                    this.mModified.put(str, Float.valueOf(f11));
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor putInt(String str, int i11) {
                synchronized (this) {
                    this.mModified.put(str, Integer.valueOf(i11));
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor putLong(String str, long j11) {
                synchronized (this) {
                    this.mModified.put(str, Long.valueOf(j11));
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor putString(String str, String str2) {
                synchronized (this) {
                    this.mModified.put(str, str2);
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor remove(String str) {
                synchronized (this) {
                    this.mModified.put(str, this);
                }
                return this;
            }
        }

        public MySharedPreferencesImpl(File file, int i11, Map map) {
            this.f38514a = file;
            this.f38515b = TransactionXMLFile.makeBackupFile(file);
            this.f38516c = i11;
            this.f38517d = map == null ? new HashMap() : map;
            this.f38519f = new WeakHashMap();
        }

        @Override // com.p118ta.utdid2.core.persistent.MySharedPreferences
        public boolean checkFile() {
            return this.f38514a != null && new File(this.f38514a.getAbsolutePath()).exists();
        }

        @Override // com.p118ta.utdid2.core.persistent.MySharedPreferences
        public boolean contains(String str) {
            boolean zContainsKey;
            synchronized (this) {
                zContainsKey = this.f38517d.containsKey(str);
            }
            return zContainsKey;
        }

        /* renamed from: d */
        public final FileOutputStream m46568d(File file) {
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException unused) {
                if (!file.getParentFile().mkdir()) {
                    return null;
                }
                try {
                    return new FileOutputStream(file);
                } catch (FileNotFoundException unused2) {
                    return null;
                }
            }
        }

        /* renamed from: e */
        public boolean m46569e() {
            boolean z11;
            synchronized (this) {
                z11 = this.f38518e;
            }
            return z11;
        }

        @Override // com.p118ta.utdid2.core.persistent.MySharedPreferences
        public MySharedPreferences.MyEditor edit() {
            return new EditorImpl();
        }

        /* renamed from: f */
        public void m46570f(Map map) {
            if (map != null) {
                synchronized (this) {
                    this.f38517d = map;
                }
            }
        }

        /* renamed from: g */
        public void m46571g(boolean z11) {
            synchronized (this) {
                this.f38518e = z11;
            }
        }

        @Override // com.p118ta.utdid2.core.persistent.MySharedPreferences
        public Map getAll() {
            HashMap map;
            synchronized (this) {
                map = new HashMap(this.f38517d);
            }
            return map;
        }

        @Override // com.p118ta.utdid2.core.persistent.MySharedPreferences
        public boolean getBoolean(String str, boolean z11) {
            synchronized (this) {
                try {
                    Boolean bool = (Boolean) this.f38517d.get(str);
                    if (bool != null) {
                        z11 = bool.booleanValue();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return z11;
        }

        @Override // com.p118ta.utdid2.core.persistent.MySharedPreferences
        public float getFloat(String str, float f11) {
            synchronized (this) {
                try {
                    Float f12 = (Float) this.f38517d.get(str);
                    if (f12 != null) {
                        f11 = f12.floatValue();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return f11;
        }

        @Override // com.p118ta.utdid2.core.persistent.MySharedPreferences
        public int getInt(String str, int i11) {
            synchronized (this) {
                try {
                    Integer num = (Integer) this.f38517d.get(str);
                    if (num != null) {
                        i11 = num.intValue();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return i11;
        }

        @Override // com.p118ta.utdid2.core.persistent.MySharedPreferences
        public long getLong(String str, long j11) {
            synchronized (this) {
                try {
                    Long l11 = (Long) this.f38517d.get(str);
                    if (l11 != null) {
                        j11 = l11.longValue();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return j11;
        }

        @Override // com.p118ta.utdid2.core.persistent.MySharedPreferences
        public String getString(String str, String str2) {
            synchronized (this) {
                String str3 = (String) this.f38517d.get(str);
                if (str3 != null) {
                    str2 = str3;
                }
            }
            return str2;
        }

        /* renamed from: h */
        public final boolean m46572h() throws IOException {
            if (this.f38514a.exists()) {
                if (this.f38515b.exists()) {
                    this.f38514a.delete();
                } else if (!this.f38514a.renameTo(this.f38515b)) {
                    return false;
                }
            }
            try {
                FileOutputStream fileOutputStreamM46568d = m46568d(this.f38514a);
                if (fileOutputStreamM46568d == null) {
                    return false;
                }
                AbstractC12772b.m46590j(this.f38517d, fileOutputStreamM46568d);
                fileOutputStreamM46568d.close();
                this.f38515b.delete();
                return true;
            } catch (Exception unused) {
                if (this.f38514a.exists()) {
                    this.f38514a.delete();
                }
                return false;
            }
        }

        @Override // com.p118ta.utdid2.core.persistent.MySharedPreferences
        public void registerOnSharedPreferenceChangeListener(MySharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            synchronized (this) {
                this.f38519f.put(onSharedPreferenceChangeListener, f38513g);
            }
        }

        @Override // com.p118ta.utdid2.core.persistent.MySharedPreferences
        public void unregisterOnSharedPreferenceChangeListener(MySharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            synchronized (this) {
                this.f38519f.remove(onSharedPreferenceChangeListener);
            }
        }
    }

    public TransactionXMLFile(String str) {
        if (str == null || str.length() <= 0) {
            throw new RuntimeException("Directory can not be empty");
        }
        this.mPreferencesDir = new File(str);
    }

    private File getPreferencesDir() {
        File file;
        synchronized (this.mSync) {
            file = this.mPreferencesDir;
        }
        return file;
    }

    private File getSharedPrefsFile(String str) {
        return makeFilename(getPreferencesDir(), str + ".xml");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static File makeBackupFile(File file) {
        return new File(file.getPath() + ".bak");
    }

    private File makeFilename(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009e A[Catch: all -> 0x0067, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0067, blocks: (B:34:0x0063, B:61:0x009e), top: B:81:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.p118ta.utdid2.core.persistent.MySharedPreferences getMySharedPreferences(java.lang.String r6, int r7) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 200
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p118ta.utdid2.core.persistent.TransactionXMLFile.getMySharedPreferences(java.lang.String, int):com.ta.utdid2.core.persistent.MySharedPreferences");
    }
}
