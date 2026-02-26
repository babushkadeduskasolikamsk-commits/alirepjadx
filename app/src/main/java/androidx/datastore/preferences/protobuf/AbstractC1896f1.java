package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.f1 */
/* loaded from: classes3.dex */
public abstract class AbstractC1896f1 {

    /* renamed from: androidx.datastore.preferences.protobuf.f1$a */
    public class a implements b {

        /* renamed from: a */
        public final /* synthetic */ ByteString f6741a;

        public a(ByteString byteString) {
            this.f6741a = byteString;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1896f1.b
        /* renamed from: a */
        public byte mo8603a(int i11) {
            return this.f6741a.byteAt(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1896f1.b
        public int size() {
            return this.f6741a.size();
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.f1$b */
    public interface b {
        /* renamed from: a */
        byte mo8603a(int i11);

        int size();
    }

    /* renamed from: a */
    public static String m8600a(ByteString byteString) {
        return m8601b(new a(byteString));
    }

    /* renamed from: b */
    public static String m8601b(b bVar) {
        StringBuilder sb2 = new StringBuilder(bVar.size());
        for (int i11 = 0; i11 < bVar.size(); i11++) {
            byte bMo8603a = bVar.mo8603a(i11);
            if (bMo8603a == 34) {
                sb2.append("\\\"");
            } else if (bMo8603a == 39) {
                sb2.append("\\'");
            } else if (bMo8603a != 92) {
                switch (bMo8603a) {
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
                        if (bMo8603a < 32 || bMo8603a > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo8603a >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo8603a >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo8603a & 7) + 48));
                            break;
                        } else {
                            sb2.append((char) bMo8603a);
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
    public static String m8602c(String str) {
        return m8600a(ByteString.copyFromUtf8(str));
    }
}
