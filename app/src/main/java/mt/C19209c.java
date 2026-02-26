package mt;

import android.text.TextUtils;
import com.aliexpress.service.utils.AbstractC8193l;
import java.util.HashMap;
import java.util.Map;

/* renamed from: mt.c */
/* loaded from: classes4.dex */
public class C19209c {

    /* renamed from: b */
    public static AbstractC8193l f56033b = new a();

    /* renamed from: a */
    public Map f56034a;

    /* renamed from: mt.c$a */
    public class a extends AbstractC8193l {
        @Override // com.aliexpress.service.utils.AbstractC8193l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C19209c mo15328a() {
            return new C19209c();
        }
    }

    /* renamed from: b */
    public static C19209c m61537b() {
        return (C19209c) f56033b.m30879b();
    }

    /* renamed from: a */
    public C19208b m61538a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (C19208b) this.f56034a.remove(str);
    }

    /* renamed from: c */
    public void m61539c(String str, C19208b c19208b) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f56034a.put(str, c19208b);
    }

    public C19209c() {
        this.f56034a = new HashMap();
    }
}
