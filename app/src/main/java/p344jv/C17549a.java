package p344jv;

import com.bumptech.glide.load.data.InterfaceC8317e;
import java.nio.ByteBuffer;

/* renamed from: jv.a */
/* loaded from: classes.dex */
public class C17549a implements InterfaceC8317e {

    /* renamed from: a */
    public final ByteBuffer f50701a;

    /* renamed from: jv.a$a */
    public static class a implements InterfaceC8317e.a {
        @Override // com.bumptech.glide.load.data.InterfaceC8317e.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC8317e mo31358a(ByteBuffer byteBuffer) {
            return new C17549a(byteBuffer);
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8317e.a
        public Class getDataClass() {
            return ByteBuffer.class;
        }
    }

    public C17549a(ByteBuffer byteBuffer) {
        this.f50701a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8317e
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ByteBuffer mo31356a() {
        this.f50701a.position(0);
        return this.f50701a;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8317e
    public void cleanup() {
    }
}
