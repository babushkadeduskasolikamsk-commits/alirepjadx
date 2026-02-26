package com.google.protobuf;

import com.google.protobuf.WireFormat;

/* renamed from: com.google.protobuf.f0 */
/* loaded from: classes.dex */
public class C12544f0 {

    /* renamed from: a */
    public final a f37577a;

    /* renamed from: b */
    public final Object f37578b;

    /* renamed from: c */
    public final Object f37579c;

    /* renamed from: com.google.protobuf.f0$a */
    public static class a {

        /* renamed from: a */
        public final WireFormat.FieldType f37580a;

        /* renamed from: b */
        public final Object f37581b;

        /* renamed from: c */
        public final WireFormat.FieldType f37582c;

        /* renamed from: d */
        public final Object f37583d;

        public a(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
            this.f37580a = fieldType;
            this.f37581b = obj;
            this.f37582c = fieldType2;
            this.f37583d = obj2;
        }
    }

    public C12544f0(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        this.f37577a = new a(fieldType, obj, fieldType2, obj2);
        this.f37578b = obj;
        this.f37579c = obj2;
    }

    /* renamed from: b */
    public static int m45376b(a aVar, Object obj, Object obj2) {
        return C12571r.m45669b(aVar.f37580a, 1, obj) + C12571r.m45669b(aVar.f37582c, 2, obj2);
    }

    /* renamed from: d */
    public static C12544f0 m45377d(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        return new C12544f0(fieldType, obj, fieldType2, obj2);
    }

    /* renamed from: e */
    public static void m45378e(CodedOutputStream codedOutputStream, a aVar, Object obj, Object obj2) {
        C12571r.m45676u(codedOutputStream, aVar.f37580a, 1, obj);
        C12571r.m45676u(codedOutputStream, aVar.f37582c, 2, obj2);
    }

    /* renamed from: a */
    public int m45379a(int i11, Object obj, Object obj2) {
        return CodedOutputStream.m44946P(i11) + CodedOutputStream.m44931A(m45376b(this.f37577a, obj, obj2));
    }

    /* renamed from: c */
    public a m45380c() {
        return this.f37577a;
    }
}
