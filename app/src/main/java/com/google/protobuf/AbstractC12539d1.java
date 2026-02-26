package com.google.protobuf;

/* renamed from: com.google.protobuf.d1 */
/* loaded from: classes5.dex */
public abstract class AbstractC12539d1 {

    /* renamed from: com.google.protobuf.d1$a */
    public class a implements b {

        /* renamed from: a */
        public final /* synthetic */ ByteString f37566a;

        public a(ByteString byteString) {
            this.f37566a = byteString;
        }

        @Override // com.google.protobuf.AbstractC12539d1.b
        /* renamed from: a */
        public byte mo45313a(int i11) {
            return this.f37566a.byteAt(i11);
        }

        @Override // com.google.protobuf.AbstractC12539d1.b
        public int size() {
            return this.f37566a.size();
        }
    }

    /* renamed from: com.google.protobuf.d1$b */
    public interface b {
        /* renamed from: a */
        byte mo45313a(int i11);

        int size();
    }

    /* renamed from: a */
    public static String m45310a(ByteString byteString) {
        return m45311b(new a(byteString));
    }

    /* renamed from: b */
    public static String m45311b(b bVar) {
        StringBuilder sb2 = new StringBuilder(bVar.size());
        for (int i11 = 0; i11 < bVar.size(); i11++) {
            byte bMo45313a = bVar.mo45313a(i11);
            if (bMo45313a == 34) {
                sb2.append("\\\"");
            } else if (bMo45313a == 39) {
                sb2.append("\\'");
            } else if (bMo45313a != 92) {
                switch (bMo45313a) {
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
                        if (bMo45313a < 32 || bMo45313a > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo45313a >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo45313a >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo45313a & 7) + 48));
                            break;
                        } else {
                            sb2.append((char) bMo45313a);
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
    public static String m45312c(String str) {
        return m45310a(ByteString.copyFromUtf8(str));
    }
}
