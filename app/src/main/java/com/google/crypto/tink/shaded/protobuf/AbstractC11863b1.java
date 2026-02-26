package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.b1 */
/* loaded from: classes5.dex */
public abstract class AbstractC11863b1 {

    /* renamed from: com.google.crypto.tink.shaded.protobuf.b1$a */
    public class a implements b {

        /* renamed from: a */
        public final /* synthetic */ ByteString f35862a;

        public a(ByteString byteString) {
            this.f35862a = byteString;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11863b1.b
        /* renamed from: a */
        public byte mo42334a(int i11) {
            return this.f35862a.byteAt(i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11863b1.b
        public int size() {
            return this.f35862a.size();
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.b1$b */
    public interface b {
        /* renamed from: a */
        byte mo42334a(int i11);

        int size();
    }

    /* renamed from: a */
    public static String m42331a(ByteString byteString) {
        return m42332b(new a(byteString));
    }

    /* renamed from: b */
    public static String m42332b(b bVar) {
        StringBuilder sb2 = new StringBuilder(bVar.size());
        for (int i11 = 0; i11 < bVar.size(); i11++) {
            byte bMo42334a = bVar.mo42334a(i11);
            if (bMo42334a == 34) {
                sb2.append("\\\"");
            } else if (bMo42334a == 39) {
                sb2.append("\\'");
            } else if (bMo42334a != 92) {
                switch (bMo42334a) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bMo42334a < 32 || bMo42334a > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo42334a >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo42334a >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo42334a & 7) + 48));
                            break;
                        } else {
                            sb2.append((char) bMo42334a);
                            break;
                        }
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    /* renamed from: c */
    public static String m42333c(String str) {
        return m42331a(ByteString.copyFromUtf8(str));
    }
}
