package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.m0 */
/* loaded from: classes3.dex */
public interface InterfaceC1914m0 extends InterfaceC1916n0 {

    /* renamed from: androidx.datastore.preferences.protobuf.m0$a */
    public interface a extends InterfaceC1916n0, Cloneable {
        /* renamed from: i */
        InterfaceC1914m0 mo8303i();

        /* renamed from: k */
        a mo8438k(byte[] bArr);
    }

    /* renamed from: a */
    byte[] mo8430a();

    /* renamed from: c */
    void mo8285c(CodedOutputStream codedOutputStream);

    int getSerializedSize();

    a newBuilderForType();
}
