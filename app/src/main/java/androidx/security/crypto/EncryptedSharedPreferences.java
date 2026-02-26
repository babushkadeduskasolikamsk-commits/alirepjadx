package androidx.security.crypto;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.collection.C1379b;
import c30.AbstractC3589b;
import com.google.crypto.tink.C11779a;
import com.google.crypto.tink.KeyTemplate;
import d30.C13961a;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import k30.AbstractC17659e;
import x20.AbstractC22888k;
import x20.InterfaceC22878a;
import x20.InterfaceC22881d;
import y20.AbstractC23111a;

/* loaded from: classes.dex */
public final class EncryptedSharedPreferences implements SharedPreferences {

    /* renamed from: a */
    public final SharedPreferences f9941a;

    /* renamed from: b */
    public final CopyOnWriteArrayList f9942b = new CopyOnWriteArrayList();

    /* renamed from: c */
    public final String f9943c;

    /* renamed from: d */
    public final String f9944d;

    /* renamed from: e */
    public final InterfaceC22878a f9945e;

    /* renamed from: f */
    public final InterfaceC22881d f9946f;

    /* loaded from: classes3.dex */
    public enum EncryptedType {
        STRING(0),
        STRING_SET(1),
        INT(2),
        LONG(3),
        FLOAT(4),
        BOOLEAN(5);

        private final int mId;

        EncryptedType(int i11) {
            this.mId = i11;
        }

        @Nullable
        public static EncryptedType fromId(int i11) {
            if (i11 == 0) {
                return STRING;
            }
            if (i11 == 1) {
                return STRING_SET;
            }
            if (i11 == 2) {
                return INT;
            }
            if (i11 == 3) {
                return LONG;
            }
            if (i11 == 4) {
                return FLOAT;
            }
            if (i11 != 5) {
                return null;
            }
            return BOOLEAN;
        }

        public int getId() {
            return this.mId;
        }
    }

    public enum PrefKeyEncryptionScheme {
        AES256_SIV("AES256_SIV");

        private final String mDeterministicAeadKeyTemplateName;

        PrefKeyEncryptionScheme(String str) {
            this.mDeterministicAeadKeyTemplateName = str;
        }

        public KeyTemplate getKeyTemplate() throws GeneralSecurityException {
            return AbstractC22888k.m72545a(this.mDeterministicAeadKeyTemplateName);
        }
    }

    public enum PrefValueEncryptionScheme {
        AES256_GCM("AES256_GCM");

        private final String mAeadKeyTemplateName;

        PrefValueEncryptionScheme(String str) {
            this.mAeadKeyTemplateName = str;
        }

        public KeyTemplate getKeyTemplate() throws GeneralSecurityException {
            return AbstractC22888k.m72545a(this.mAeadKeyTemplateName);
        }
    }

    /* renamed from: androidx.security.crypto.EncryptedSharedPreferences$a */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C2772a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f9947a;

        static {
            int[] iArr = new int[EncryptedType.values().length];
            f9947a = iArr;
            try {
                iArr[EncryptedType.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9947a[EncryptedType.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9947a[EncryptedType.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9947a[EncryptedType.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9947a[EncryptedType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9947a[EncryptedType.STRING_SET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: androidx.security.crypto.EncryptedSharedPreferences$b */
    /* loaded from: classes3.dex */
    public static final class SharedPreferencesEditorC2773b implements SharedPreferences.Editor {

        /* renamed from: a */
        public final EncryptedSharedPreferences f9948a;

        /* renamed from: b */
        public final SharedPreferences.Editor f9949b;

        /* renamed from: d */
        public AtomicBoolean f9951d = new AtomicBoolean(false);

        /* renamed from: c */
        public final List f9950c = new CopyOnWriteArrayList();

        public SharedPreferencesEditorC2773b(EncryptedSharedPreferences encryptedSharedPreferences, SharedPreferences.Editor editor) {
            this.f9948a = encryptedSharedPreferences;
            this.f9949b = editor;
        }

        /* renamed from: a */
        public final void m13095a() {
            if (this.f9951d.getAndSet(false)) {
                for (String str : this.f9948a.getAll().keySet()) {
                    if (!this.f9950c.contains(str) && !this.f9948a.m13094g(str)) {
                        this.f9949b.remove(this.f9948a.m13091d(str));
                    }
                }
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            m13095a();
            this.f9949b.apply();
            m13096b();
            this.f9950c.clear();
        }

        /* renamed from: b */
        public final void m13096b() {
            Iterator it = this.f9948a.f9942b.iterator();
            while (it.hasNext()) {
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) it.next();
                Iterator it2 = this.f9950c.iterator();
                while (it2.hasNext()) {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(this.f9948a, (String) it2.next());
                }
            }
        }

        /* renamed from: c */
        public final void m13097c(String str, byte[] bArr) {
            if (this.f9948a.m13094g(str)) {
                throw new SecurityException(str + " is a reserved key for the encryption keyset.");
            }
            this.f9950c.add(str);
            if (str == null) {
                str = "__NULL__";
            }
            try {
                Pair pairM13092e = this.f9948a.m13092e(str, bArr);
                this.f9949b.putString((String) pairM13092e.first, (String) pairM13092e.second);
            } catch (GeneralSecurityException e11) {
                throw new SecurityException("Could not encrypt data: " + e11.getMessage(), e11);
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            this.f9951d.set(true);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            m13095a();
            try {
                return this.f9949b.commit();
            } finally {
                m13096b();
                this.f9950c.clear();
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z11) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
            byteBufferAllocate.putInt(EncryptedType.BOOLEAN.getId());
            byteBufferAllocate.put(z11 ? (byte) 1 : (byte) 0);
            m13097c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f11) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(EncryptedType.FLOAT.getId());
            byteBufferAllocate.putFloat(f11);
            m13097c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i11) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(EncryptedType.INT.getId());
            byteBufferAllocate.putInt(i11);
            m13097c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j11) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
            byteBufferAllocate.putInt(EncryptedType.LONG.getId());
            byteBufferAllocate.putLong(j11);
            m13097c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            if (str2 == null) {
                str2 = "__NULL__";
            }
            byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
            int length = bytes.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 8);
            byteBufferAllocate.putInt(EncryptedType.STRING.getId());
            byteBufferAllocate.putInt(length);
            byteBufferAllocate.put(bytes);
            m13097c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set set) {
            if (set == null) {
                set = new C1379b();
                set.add("__NULL__");
            }
            ArrayList<byte[]> arrayList = new ArrayList(set.size());
            int size = set.size() * 4;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                byte[] bytes = ((String) it.next()).getBytes(StandardCharsets.UTF_8);
                arrayList.add(bytes);
                size += bytes.length;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size + 4);
            byteBufferAllocate.putInt(EncryptedType.STRING_SET.getId());
            for (byte[] bArr : arrayList) {
                byteBufferAllocate.putInt(bArr.length);
                byteBufferAllocate.put(bArr);
            }
            m13097c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            if (!this.f9948a.m13094g(str)) {
                this.f9949b.remove(this.f9948a.m13091d(str));
                this.f9950c.add(str);
                return this;
            }
            throw new SecurityException(str + " is a reserved key for the encryption keyset.");
        }
    }

    public EncryptedSharedPreferences(String str, String str2, SharedPreferences sharedPreferences, InterfaceC22878a interfaceC22878a, InterfaceC22881d interfaceC22881d) {
        this.f9943c = str;
        this.f9941a = sharedPreferences;
        this.f9944d = str2;
        this.f9945e = interfaceC22878a;
        this.f9946f = interfaceC22881d;
    }

    /* renamed from: a */
    public static SharedPreferences m13088a(Context context, String str, MasterKey masterKey, PrefKeyEncryptionScheme prefKeyEncryptionScheme, PrefValueEncryptionScheme prefValueEncryptionScheme) {
        return m13089b(str, masterKey.m13098a(), context, prefKeyEncryptionScheme, prefValueEncryptionScheme);
    }

    /* renamed from: b */
    public static SharedPreferences m13089b(String str, String str2, Context context, PrefKeyEncryptionScheme prefKeyEncryptionScheme, PrefValueEncryptionScheme prefValueEncryptionScheme) {
        AbstractC3589b.m15674a();
        AbstractC23111a.m73113b();
        Context applicationContext = context.getApplicationContext();
        C11779a c11779aM49436c = new C13961a.b().m49444h(prefKeyEncryptionScheme.getKeyTemplate()).m49446j(applicationContext, "__androidx_security_crypto_encrypted_prefs_key_keyset__", str).m49445i("android-keystore://" + str2).m49440d().m49436c();
        C11779a c11779aM49436c2 = new C13961a.b().m49444h(prefValueEncryptionScheme.getKeyTemplate()).m49446j(applicationContext, "__androidx_security_crypto_encrypted_prefs_value_keyset__", str).m49445i("android-keystore://" + str2).m49440d().m49436c();
        return new EncryptedSharedPreferences(str, str2, applicationContext.getSharedPreferences(str, 0), (InterfaceC22878a) c11779aM49436c2.m41944h(InterfaceC22878a.class), (InterfaceC22881d) c11779aM49436c.m41944h(InterfaceC22881d.class));
    }

    /* renamed from: c */
    public String m13090c(String str) {
        try {
            String str2 = new String(this.f9946f.mo15682b(AbstractC17659e.m57540a(str, 0), this.f9943c.getBytes()), StandardCharsets.UTF_8);
            if (str2.equals("__NULL__")) {
                return null;
            }
            return str2;
        } catch (GeneralSecurityException e11) {
            throw new SecurityException("Could not decrypt key. " + e11.getMessage(), e11);
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        if (!m13094g(str)) {
            return this.f9941a.contains(m13091d(str));
        }
        throw new SecurityException(str + " is a reserved key for the encryption keyset.");
    }

    /* renamed from: d */
    public String m13091d(String str) {
        if (str == null) {
            str = "__NULL__";
        }
        try {
            return AbstractC17659e.m57543d(this.f9946f.mo15681a(str.getBytes(StandardCharsets.UTF_8), this.f9943c.getBytes()));
        } catch (GeneralSecurityException e11) {
            throw new SecurityException("Could not encrypt key. " + e11.getMessage(), e11);
        }
    }

    /* renamed from: e */
    public Pair m13092e(String str, byte[] bArr) {
        String strM13091d = m13091d(str);
        return new Pair(strM13091d, AbstractC17659e.m57543d(this.f9945e.mo377a(bArr, strM13091d.getBytes(StandardCharsets.UTF_8))));
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new SharedPreferencesEditorC2773b(this, this.f9941a.edit());
    }

    /* renamed from: f */
    public final Object m13093f(String str) {
        if (m13094g(str)) {
            throw new SecurityException(str + " is a reserved key for the encryption keyset.");
        }
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String strM13091d = m13091d(str);
            String string = this.f9941a.getString(strM13091d, null);
            if (string == null) {
                return null;
            }
            byte[] bArrM57540a = AbstractC17659e.m57540a(string, 0);
            InterfaceC22878a interfaceC22878a = this.f9945e;
            Charset charset = StandardCharsets.UTF_8;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(interfaceC22878a.mo378b(bArrM57540a, strM13091d.getBytes(charset)));
            byteBufferWrap.position(0);
            int i11 = byteBufferWrap.getInt();
            EncryptedType encryptedTypeFromId = EncryptedType.fromId(i11);
            if (encryptedTypeFromId == null) {
                throw new SecurityException("Unknown type ID for encrypted pref value: " + i11);
            }
            switch (C2772a.f9947a[encryptedTypeFromId.ordinal()]) {
                case 1:
                    int i12 = byteBufferWrap.getInt();
                    ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                    byteBufferWrap.limit(i12);
                    String string2 = charset.decode(byteBufferSlice).toString();
                    if (string2.equals("__NULL__")) {
                        return null;
                    }
                    return string2;
                case 2:
                    return Integer.valueOf(byteBufferWrap.getInt());
                case 3:
                    return Long.valueOf(byteBufferWrap.getLong());
                case 4:
                    return Float.valueOf(byteBufferWrap.getFloat());
                case 5:
                    return Boolean.valueOf(byteBufferWrap.get() != 0);
                case 6:
                    C1379b c1379b = new C1379b();
                    while (byteBufferWrap.hasRemaining()) {
                        int i13 = byteBufferWrap.getInt();
                        ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                        byteBufferSlice2.limit(i13);
                        byteBufferWrap.position(byteBufferWrap.position() + i13);
                        c1379b.add(StandardCharsets.UTF_8.decode(byteBufferSlice2).toString());
                    }
                    if (c1379b.size() == 1 && "__NULL__".equals(c1379b.m5488r(0))) {
                        return null;
                    }
                    return c1379b;
                default:
                    throw new SecurityException("Unhandled type for encrypted pref value: " + encryptedTypeFromId);
            }
        } catch (GeneralSecurityException e11) {
            throw new SecurityException("Could not decrypt value. " + e11.getMessage(), e11);
        }
    }

    /* renamed from: g */
    public boolean m13094g(String str) {
        return "__androidx_security_crypto_encrypted_prefs_key_keyset__".equals(str) || "__androidx_security_crypto_encrypted_prefs_value_keyset__".equals(str);
    }

    @Override // android.content.SharedPreferences
    public Map getAll() {
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : this.f9941a.getAll().entrySet()) {
            if (!m13094g(entry.getKey())) {
                String strM13090c = m13090c(entry.getKey());
                map.put(strM13090c, m13093f(strM13090c));
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z11) {
        Object objM13093f = m13093f(str);
        return (objM13093f == null || !(objM13093f instanceof Boolean)) ? z11 : ((Boolean) objM13093f).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f11) {
        Object objM13093f = m13093f(str);
        return (objM13093f == null || !(objM13093f instanceof Float)) ? f11 : ((Float) objM13093f).floatValue();
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i11) {
        Object objM13093f = m13093f(str);
        return (objM13093f == null || !(objM13093f instanceof Integer)) ? i11 : ((Integer) objM13093f).intValue();
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j11) {
        Object objM13093f = m13093f(str);
        return (objM13093f == null || !(objM13093f instanceof Long)) ? j11 : ((Long) objM13093f).longValue();
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        Object objM13093f = m13093f(str);
        return (objM13093f == null || !(objM13093f instanceof String)) ? str2 : (String) objM13093f;
    }

    @Override // android.content.SharedPreferences
    public Set getStringSet(String str, Set set) {
        Object objM13093f = m13093f(str);
        Set c1379b = objM13093f instanceof Set ? (Set) objM13093f : new C1379b();
        return c1379b.size() > 0 ? c1379b : set;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f9942b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f9942b.remove(onSharedPreferenceChangeListener);
    }
}
