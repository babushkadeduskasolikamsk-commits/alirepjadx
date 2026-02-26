package x20;

import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11884j0;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import e30.AbstractC14128d;
import java.security.GeneralSecurityException;

/* renamed from: x20.h */
/* loaded from: classes.dex */
public class C22885h implements InterfaceC22884g {

    /* renamed from: a */
    public final AbstractC14128d f67795a;

    /* renamed from: b */
    public final Class f67796b;

    /* renamed from: x20.h$a */
    public static class a {

        /* renamed from: a */
        public final AbstractC14128d.a f67797a;

        public a(AbstractC14128d.a aVar) {
            this.f67797a = aVar;
        }

        /* renamed from: a */
        public InterfaceC11884j0 m72529a(ByteString byteString) {
            return m72530b(this.f67797a.mo15669d(byteString));
        }

        /* renamed from: b */
        public final InterfaceC11884j0 m72530b(InterfaceC11884j0 interfaceC11884j0) {
            this.f67797a.mo15670e(interfaceC11884j0);
            return this.f67797a.mo15667a(interfaceC11884j0);
        }
    }

    public C22885h(AbstractC14128d abstractC14128d, Class cls) {
        if (!abstractC14128d.m50012i().contains(cls) && !Void.class.equals(cls)) {
            throw new IllegalArgumentException(String.format("Given internalKeyMananger %s does not support primitive class %s", abstractC14128d.toString(), cls.getName()));
        }
        this.f67795a = abstractC14128d;
        this.f67796b = cls;
    }

    @Override // x20.InterfaceC22884g
    /* renamed from: a */
    public final KeyData mo72523a(ByteString byteString) throws GeneralSecurityException {
        try {
            return (KeyData) KeyData.m42005P().m42015z(mo72524b()).m42013A(m72527e().m72529a(byteString).mo42312c()).m42014y(this.f67795a.mo15659g()).m42182m();
        } catch (InvalidProtocolBufferException e11) {
            throw new GeneralSecurityException("Unexpected proto", e11);
        }
    }

    @Override // x20.InterfaceC22884g
    /* renamed from: b */
    public final String mo72524b() {
        return this.f67795a.mo15657d();
    }

    @Override // x20.InterfaceC22884g
    /* renamed from: c */
    public final Object mo72525c(ByteString byteString) throws GeneralSecurityException {
        try {
            return m72528f(this.f67795a.mo15660h(byteString));
        } catch (InvalidProtocolBufferException e11) {
            throw new GeneralSecurityException("Failures parsing proto of type " + this.f67795a.m50010c().getName(), e11);
        }
    }

    @Override // x20.InterfaceC22884g
    /* renamed from: d */
    public final InterfaceC11884j0 mo72526d(ByteString byteString) throws GeneralSecurityException {
        try {
            return m72527e().m72529a(byteString);
        } catch (InvalidProtocolBufferException e11) {
            throw new GeneralSecurityException("Failures parsing proto of type " + this.f67795a.mo15658f().m50013b().getName(), e11);
        }
    }

    /* renamed from: e */
    public final a m72527e() {
        return new a(this.f67795a.mo15658f());
    }

    /* renamed from: f */
    public final Object m72528f(InterfaceC11884j0 interfaceC11884j0) throws GeneralSecurityException {
        if (Void.class.equals(this.f67796b)) {
            throw new GeneralSecurityException("Cannot create a primitive for Void");
        }
        this.f67795a.mo15661j(interfaceC11884j0);
        return this.f67795a.m50011e(interfaceC11884j0, this.f67796b);
    }
}
