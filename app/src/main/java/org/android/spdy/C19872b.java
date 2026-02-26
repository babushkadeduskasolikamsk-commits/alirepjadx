package org.android.spdy;

import android.util.LruCache;
import com.taobao.orange.OConstant;
import java.nio.ByteBuffer;

/* renamed from: org.android.spdy.b */
/* loaded from: classes6.dex */
public class C19872b {

    /* renamed from: b */
    public static final C19872b f58632b = new C19872b();

    /* renamed from: a */
    public final LruCache f58633a = new LruCache(128);

    /* renamed from: b */
    public static C19872b m64111b() {
        return f58632b;
    }

    /* renamed from: a */
    public String m64112a(ByteBuffer byteBuffer) {
        String str = (String) this.f58633a.get(byteBuffer);
        if (str != null) {
            return str;
        }
        try {
            str = new String(byteBuffer.array(), byteBuffer.position(), byteBuffer.limit() - byteBuffer.position(), OConstant.UTF_8);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f58633a.put(byteBuffer, str);
        return str;
    }
}
