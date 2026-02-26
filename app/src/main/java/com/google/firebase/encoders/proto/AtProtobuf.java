package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.proto.Protobuf;

/* loaded from: classes.dex */
public final class AtProtobuf {

    /* renamed from: a */
    public int f36425a;

    /* renamed from: b */
    public Protobuf.IntEncoding f36426b = Protobuf.IntEncoding.DEFAULT;

    public static final class ProtobufImpl implements Protobuf {

        /* renamed from: x */
        public final int f36427x;

        /* renamed from: y */
        public final Protobuf.IntEncoding f36428y;

        public ProtobufImpl(int i11, Protobuf.IntEncoding intEncoding) {
            this.f36427x = i11;
            this.f36428y = intEncoding;
        }

        @Override // java.lang.annotation.Annotation
        public Class annotationType() {
            return Protobuf.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Protobuf)) {
                return false;
            }
            Protobuf protobuf = (Protobuf) obj;
            return this.f36427x == protobuf.tag() && this.f36428y.equals(protobuf.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f36427x) + (this.f36428y.hashCode() ^ 2041407134);
        }

        @Override // com.google.firebase.encoders.proto.Protobuf
        public Protobuf.IntEncoding intEncoding() {
            return this.f36428y;
        }

        @Override // com.google.firebase.encoders.proto.Protobuf
        public int tag() {
            return this.f36427x;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f36427x + "intEncoding=" + this.f36428y + ')';
        }
    }

    /* renamed from: b */
    public static AtProtobuf m43449b() {
        return new AtProtobuf();
    }

    /* renamed from: a */
    public Protobuf m43450a() {
        return new ProtobufImpl(this.f36425a, this.f36426b);
    }

    /* renamed from: c */
    public AtProtobuf m43451c(int i11) {
        this.f36425a = i11;
        return this;
    }
}
