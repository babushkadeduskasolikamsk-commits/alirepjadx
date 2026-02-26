package ru.mail.libverify.p589v;

import hh0.AbstractC15131a;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p588t.InterfaceC21267y;
import zg0.C23408a;

/* renamed from: ru.mail.libverify.v.c */
/* loaded from: classes6.dex */
public final class C21272c implements InterfaceC21271b {

    /* renamed from: a */
    public final InterfaceC21267y f63105a;

    /* renamed from: b */
    public final Lazy f63106b = LazyKt.lazy(new a());

    /* renamed from: ru.mail.libverify.v.c$a */
    public static final class a extends Lambda implements Function0<C23408a> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final C23408a invoke() {
            try {
                return C23408a.m74093t(C21272c.this.f63105a.getCacheFolder());
            } catch (IOException e11) {
                AbstractC15131a.m52858g("DiskCache", "Failed to init disk cache", e11);
                return null;
            }
        }
    }

    public C21272c(InterfaceC21267y interfaceC21267y) {
        this.f63105a = interfaceC21267y;
    }

    @Override // ru.mail.libverify.p589v.InterfaceC21271b
    /* renamed from: a */
    public final InputStream mo68353a(String str) {
        C23408a c23408a = (C23408a) this.f63106b.getValue();
        if (c23408a != null) {
            try {
                C23408a.e eVarM74096I = c23408a.m74096I(AbstractC21229m.m68289s(str));
                if (eVarM74096I != null) {
                    AbstractC15131a.m52863l("DiskCache", "Cached item found for key: %s", str);
                    return eVarM74096I.m74117a();
                }
                AbstractC15131a.m52855d("DiskCache", "Cached item not found for key: %s", str);
                return null;
            } catch (IOException e11) {
                AbstractC15131a.m52860i("DiskCache", e11, "Failed to get cached item for key: %s", str);
            }
        }
        return null;
    }

    @Override // ru.mail.libverify.p589v.InterfaceC21271b
    /* renamed from: b */
    public final C21273d mo68354b(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        String str2;
        C23408a c23408a = (C23408a) this.f63106b.getValue();
        if (c23408a != null) {
            String strM68289s = AbstractC21229m.m68289s(str);
            try {
                C23408a.c cVarM74102s = c23408a.m74102s(strM68289s);
                if (cVarM74102s == null) {
                    AbstractC15131a.m52859h("DiskCache", "Editor is in use for key: %s", str);
                    return null;
                }
                str2 = str;
                try {
                    return new C21273d(cVarM74102s.m74108f(), cVarM74102s, c23408a, str2, strM68289s);
                } catch (IOException e11) {
                    e = e11;
                    AbstractC15131a.m52860i("DiskCache", e, "Failed to open cache editor for key: %s", str2);
                    return null;
                }
            } catch (IOException e12) {
                e = e12;
                str2 = str;
            }
        }
        return null;
    }
}
