package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.proto.C12094f;
import e40.InterfaceC14147d;
import e40.InterfaceC14148e;
import f40.InterfaceC14423a;
import f40.InterfaceC14424b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.firebase.encoders.proto.f */
/* loaded from: classes.dex */
public class C12094f {

    /* renamed from: a */
    public final Map f36440a;

    /* renamed from: b */
    public final Map f36441b;

    /* renamed from: c */
    public final InterfaceC14147d f36442c;

    /* renamed from: com.google.firebase.encoders.proto.f$a */
    public static final class a implements InterfaceC14424b {

        /* renamed from: d */
        public static final InterfaceC14147d f36443d = new InterfaceC14147d() { // from class: com.google.firebase.encoders.proto.e
            @Override // e40.InterfaceC14145b
            public final void encode(Object obj, Object obj2) {
                C12094f.a.m43475b(obj, (InterfaceC14148e) obj2);
            }
        };

        /* renamed from: a */
        public final Map f36444a = new HashMap();

        /* renamed from: b */
        public final Map f36445b = new HashMap();

        /* renamed from: c */
        public InterfaceC14147d f36446c = f36443d;

        /* renamed from: b */
        public static /* synthetic */ void m43475b(Object obj, InterfaceC14148e interfaceC14148e) {
            throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        /* renamed from: c */
        public C12094f m43476c() {
            return new C12094f(new HashMap(this.f36444a), new HashMap(this.f36445b), this.f36446c);
        }

        /* renamed from: d */
        public a m43477d(InterfaceC14423a interfaceC14423a) {
            interfaceC14423a.configure(this);
            return this;
        }

        @Override // f40.InterfaceC14424b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public a mo36256a(Class cls, InterfaceC14147d interfaceC14147d) {
            this.f36444a.put(cls, interfaceC14147d);
            this.f36445b.remove(cls);
            return this;
        }
    }

    public C12094f(Map map, Map map2, InterfaceC14147d interfaceC14147d) {
        this.f36440a = map;
        this.f36441b = map2;
        this.f36442c = interfaceC14147d;
    }

    /* renamed from: a */
    public static a m43472a() {
        return new a();
    }

    /* renamed from: b */
    public void m43473b(Object obj, OutputStream outputStream) {
        new C12092d(outputStream, this.f36440a, this.f36441b, this.f36442c).m43469t(obj);
    }

    /* renamed from: c */
    public byte[] m43474c(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m43473b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
