package anet.channel;

import android.text.TextUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: anet.channel.i */
/* loaded from: classes.dex */
public class C3022i {

    /* renamed from: a */
    public Map f10990a = new HashMap();

    /* renamed from: b */
    public Map f10991b = new ConcurrentHashMap();

    /* renamed from: a */
    public int m14210a(String str) {
        Integer num;
        synchronized (this.f10990a) {
            num = (Integer) this.f10990a.get(str);
        }
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    /* renamed from: b */
    public C3024k m14211b(String str) {
        return (C3024k) this.f10991b.get(str);
    }

    /* renamed from: c */
    public Collection m14212c() {
        return this.f10991b.values();
    }

    /* renamed from: d */
    public void m14213d(String str, int i11) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("host cannot be null or empty");
        }
        synchronized (this.f10990a) {
            this.f10990a.put(str, Integer.valueOf(i11));
        }
    }

    /* renamed from: e */
    public void m14214e(C3024k c3024k) {
        if (c3024k == null) {
            throw new NullPointerException("info is null");
        }
        if (TextUtils.isEmpty(c3024k.f10992a)) {
            throw new IllegalArgumentException("host cannot be null or empty");
        }
        this.f10991b.put(c3024k.f10992a, c3024k);
    }

    /* renamed from: f */
    public C3024k m14215f(String str) {
        return (C3024k) this.f10991b.remove(str);
    }
}
