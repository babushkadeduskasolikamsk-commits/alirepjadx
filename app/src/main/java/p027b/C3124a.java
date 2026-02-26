package p027b;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import p001a.p002a.p003a.C0003b;

/* renamed from: b.a */
/* loaded from: classes3.dex */
public class C3124a {

    /* renamed from: a */
    public ArrayList f11345a;

    public C3124a() {
        this.f11345a = new ArrayList();
    }

    /* renamed from: a */
    public final Object m14557a(int i11) throws C0003b {
        Object obj = (i11 < 0 || i11 >= this.f11345a.size()) ? null : this.f11345a.get(i11);
        if (obj != null) {
            return obj;
        }
        throw new C0003b("JSONArray[" + i11 + "] not found.");
    }

    /* renamed from: b */
    public final String m14558b(String str) {
        int size = this.f11345a.size();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 > 0) {
                stringBuffer.append(str);
            }
            stringBuffer.append(C3125b.m14559b(this.f11345a.get(i11)));
        }
        return stringBuffer.toString();
    }

    public String toString() {
        try {
            return "[" + m14558b(",") + ']';
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
    
        if (r0 != r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0063, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0080, code lost:
    
        throw r7.m14564a("Expected a '" + new java.lang.Character(r0) + "'");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C3124a(p027b.C3126c r7) throws p001a.p002a.p003a.C0003b {
        /*
            r6 = this;
            r6.<init>()
            char r0 = r7.m14568e()
            r1 = 91
            r2 = 41
            r3 = 93
            if (r0 != r1) goto L12
            r0 = 93
            goto L18
        L12:
            r1 = 40
            if (r0 != r1) goto L81
            r0 = 41
        L18:
            char r1 = r7.m14568e()
            if (r1 != r3) goto L1f
            goto L63
        L1f:
            r7.m14566c()
        L22:
            char r1 = r7.m14568e()
            r4 = 44
            if (r1 != r4) goto L34
            r7.m14566c()
            java.util.ArrayList r1 = r6.f11345a
            r5 = 0
            r1.add(r5)
            goto L40
        L34:
            r7.m14566c()
            java.util.ArrayList r1 = r6.f11345a
            java.lang.Object r5 = r7.m14569f()
            r1.add(r5)
        L40:
            char r1 = r7.m14568e()
            if (r1 == r2) goto L61
            if (r1 == r4) goto L56
            r4 = 59
            if (r1 == r4) goto L56
            if (r1 != r3) goto L4f
            goto L61
        L4f:
            java.lang.String r0 = "Expected a ',' or ']'"
            a.a.a.b r7 = r7.m14564a(r0)
            throw r7
        L56:
            char r1 = r7.m14568e()
            if (r1 != r3) goto L5d
            goto L63
        L5d:
            r7.m14566c()
            goto L22
        L61:
            if (r0 != r1) goto L64
        L63:
            return
        L64:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected a '"
            r1.<init>(r2)
            java.lang.Character r2 = new java.lang.Character
            r2.<init>(r0)
            r1.append(r2)
            java.lang.String r0 = "'"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            a.a.a.b r7 = r7.m14564a(r0)
            throw r7
        L81:
            java.lang.String r0 = "A JSONArray text must start with '['"
            a.a.a.b r7 = r7.m14564a(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p027b.C3124a.<init>(b.c):void");
    }

    public C3124a(String str) {
        this(new C3126c(str));
    }

    public C3124a(Collection collection) {
        this.f11345a = collection == null ? new ArrayList() : new ArrayList(collection);
    }

    public C3124a(Object obj) throws C0003b, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        this();
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            for (int i11 = 0; i11 < length; i11++) {
                this.f11345a.add(Array.get(obj, i11));
            }
            return;
        }
        throw new C0003b("JSONArray initial value should be a string or collection or array.");
    }
}
