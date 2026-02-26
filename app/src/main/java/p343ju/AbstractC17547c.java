package p343ju;

import android.content.Context;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.aliexpress.service.utils.AbstractC8190i;
import p343ju.C17545a;

/* renamed from: ju.c */
/* loaded from: classes.dex */
public abstract class AbstractC17547c {
    private static final int MAX_ELEMENTS_IN_CACHE = 5;
    private static final String TAG = "CacheManager";
    private C17545a mCache;

    public AbstractC17547c(Context context) {
        this(context, null, 5, 0L, 0L);
    }

    /* renamed from: a */
    public static String m57324a(String str, int i11) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str + "_" + i11;
    }

    /* renamed from: b */
    public final void m57325b(Exception exc) {
        if (exc != null) {
            AbstractC8190i.m30865c(TAG, exc.toString(), new Object[0]);
        }
    }

    public void flush() {
        C17545a c17545a = this.mCache;
        if (c17545a != null) {
            try {
                c17545a.m57302d();
            } catch (Exception e11) {
                m57325b(e11);
            }
        }
    }

    public String get(String str, int i11) {
        return get(m57324a(str, i11));
    }

    public byte[] getBytes(String str, String str2, int i11) {
        return getBytes(str, m57324a(str2, i11));
    }

    public C17546b getConfiguration() {
        return this.mCache.m57305g();
    }

    public void put(String str, String str2, int i11) {
        put(m57324a(str, i11), str2);
    }

    public void remove(String str, String str2, int i11) {
        if (this.mCache == null || str2 == null) {
            return;
        }
        remove(str, m57324a(str2, i11));
    }

    public AbstractC17547c(Context context, String str, int i11, long j11, long j12) {
        this.mCache = null;
        this.mCache = new C17545a(context, str, i11, j11, j12);
    }

    public String get(String str) {
        C17545a c17545a = this.mCache;
        if (c17545a != null && str != null) {
            try {
                C17545a.c cVarM57303e = c17545a.m57303e(str);
                if (cVarM57303e != null) {
                    return new String(cVarM57303e.m57316c(), Constants.ENCODING);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    public byte[] getBytes(String str, String str2) {
        C17545a c17545a = this.mCache;
        if (c17545a != null && str2 != null) {
            try {
                C17545a.c cVarM57304f = c17545a.m57304f(str, str2);
                if (cVarM57304f != null) {
                    return cVarM57304f.m57316c();
                }
            } catch (Exception e11) {
                m57325b(e11);
            }
        }
        return null;
    }

    public void put(String str, String str2) {
        C17545a c17545a = this.mCache;
        if (c17545a == null || str == null || str2 == null) {
            return;
        }
        try {
            c17545a.m57307i(str, str2.getBytes(Constants.ENCODING));
        } catch (Exception e11) {
            m57325b(e11);
        }
    }

    public void remove(String str, String str2) {
        try {
            this.mCache.m57310l(str, str2);
        } catch (Exception e11) {
            m57325b(e11);
        }
    }

    public void put(String str, String str2, String str3) {
        C17545a c17545a = this.mCache;
        if (c17545a == null || str2 == null || str3 == null) {
            return;
        }
        try {
            c17545a.m57306h(str, str2, str3.getBytes(Constants.ENCODING));
        } catch (Exception e11) {
            m57325b(e11);
        }
    }

    public void remove(String str, int i11) {
        remove(m57324a(str, i11));
    }

    public String get(String str, String str2) {
        C17545a c17545a = this.mCache;
        if (c17545a != null && str2 != null) {
            try {
                C17545a.c cVarM57304f = c17545a.m57304f(str, str2);
                if (cVarM57304f != null) {
                    return new String(cVarM57304f.m57316c(), Constants.ENCODING);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    public void remove(String str) {
        try {
            this.mCache.m57309k(str);
        } catch (Exception e11) {
            m57325b(e11);
        }
    }

    public void put(String str, String str2, String str3, int i11) {
        C17545a c17545a = this.mCache;
        if (c17545a == null || str2 == null || str3 == null) {
            return;
        }
        try {
            c17545a.m57306h(str, m57324a(str2, i11), str3.getBytes(Constants.ENCODING));
        } catch (Exception e11) {
            m57325b(e11);
        }
    }

    public String get(String str, String str2, int i11) {
        return get(str, m57324a(str2, i11));
    }

    public void put(String str, String str2, byte[] bArr) {
        C17545a c17545a = this.mCache;
        if (c17545a == null || str2 == null || bArr == null) {
            return;
        }
        try {
            c17545a.m57306h(str, str2, bArr);
        } catch (Exception e11) {
            m57325b(e11);
        }
    }

    public void put(String str, String str2, byte[] bArr, int i11) {
        C17545a c17545a = this.mCache;
        if (c17545a == null || str2 == null || bArr == null) {
            return;
        }
        try {
            c17545a.m57306h(str, m57324a(str2, i11), bArr);
        } catch (Exception e11) {
            m57325b(e11);
        }
    }
}
