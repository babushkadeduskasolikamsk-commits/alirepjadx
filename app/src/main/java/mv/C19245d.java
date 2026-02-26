package mv;

import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import java.io.File;
import java.io.IOException;
import p197ev.C14301e;
import p197ev.InterfaceC14303g;
import tv.AbstractC21935a;

/* renamed from: mv.d */
/* loaded from: classes.dex */
public class C19245d implements InterfaceC14303g {
    @Override // p197ev.InterfaceC14303g
    /* renamed from: a */
    public EncodeStrategy mo31665a(C14301e c14301e) {
        return EncodeStrategy.SOURCE;
    }

    @Override // p197ev.InterfaceC14297a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean encode(InterfaceC8365s interfaceC8365s, File file, C14301e c14301e) throws Throwable {
        try {
            AbstractC21935a.m70033f(((C19244c) interfaceC8365s.get()).getBuffer(), file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("GifEncoder", 5);
            return false;
        }
    }
}
