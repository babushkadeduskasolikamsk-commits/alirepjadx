package p344jv;

import com.bumptech.glide.load.engine.InterfaceC8365s;
import tv.AbstractC21945k;

/* renamed from: jv.b */
/* loaded from: classes4.dex */
public class C17550b implements InterfaceC8365s {

    /* renamed from: a */
    public final byte[] f50702a;

    public C17550b(byte[] bArr) {
        this.f50702a = (byte[]) AbstractC21945k.m70053d(bArr);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f50702a;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    /* renamed from: b */
    public Class mo31588b() {
        return byte[].class;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    public int getSize() {
        return this.f50702a.length;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8365s
    /* renamed from: l */
    public void mo31592l() {
    }
}
