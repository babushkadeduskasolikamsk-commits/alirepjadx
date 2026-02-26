package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.WireFormat;

/* renamed from: androidx.datastore.preferences.protobuf.g0 */
/* loaded from: classes3.dex */
public class C1898g0 {

    /* renamed from: a */
    public final a f6745a;

    /* renamed from: b */
    public final Object f6746b;

    /* renamed from: c */
    public final Object f6747c;

    /* renamed from: androidx.datastore.preferences.protobuf.g0$a */
    public static class a {

        /* renamed from: a */
        public final WireFormat.FieldType f6748a;

        /* renamed from: b */
        public final Object f6749b;

        /* renamed from: c */
        public final WireFormat.FieldType f6750c;

        /* renamed from: d */
        public final Object f6751d;

        public a(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
            this.f6748a = fieldType;
            this.f6749b = obj;
            this.f6750c = fieldType2;
            this.f6751d = obj2;
        }
    }

    public C1898g0(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        this.f6745a = new a(fieldType, obj, fieldType2, obj2);
        this.f6746b = obj;
        this.f6747c = obj2;
    }

    /* renamed from: b */
    public static int m8612b(a aVar, Object obj, Object obj2) {
        return C1925s.m9047b(aVar.f6748a, 1, obj) + C1925s.m9047b(aVar.f6750c, 2, obj2);
    }

    /* renamed from: d */
    public static C1898g0 m8613d(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        return new C1898g0(fieldType, obj, fieldType2, obj2);
    }

    /* renamed from: e */
    public static void m8614e(CodedOutputStream codedOutputStream, a aVar, Object obj, Object obj2) {
        C1925s.m9054u(codedOutputStream, aVar.f6748a, 1, obj);
        C1925s.m9054u(codedOutputStream, aVar.f6750c, 2, obj2);
    }

    /* renamed from: a */
    public int m8615a(int i11, Object obj, Object obj2) {
        return CodedOutputStream.m8165Q(i11) + CodedOutputStream.m8149A(m8612b(this.f6745a, obj, obj2));
    }

    /* renamed from: c */
    public a m8616c() {
        return this.f6745a;
    }
}
