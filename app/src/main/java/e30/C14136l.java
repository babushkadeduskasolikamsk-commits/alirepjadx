package e30;

import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import java.security.GeneralSecurityException;
import l30.C18849a;

/* renamed from: e30.l */
/* loaded from: classes.dex */
public final class C14136l implements InterfaceC14138n {

    /* renamed from: a */
    public final String f41807a;

    /* renamed from: b */
    public final C18849a f41808b;

    /* renamed from: c */
    public final ByteString f41809c;

    /* renamed from: d */
    public final KeyData.KeyMaterialType f41810d;

    /* renamed from: e */
    public final OutputPrefixType f41811e;

    /* renamed from: f */
    public final Integer f41812f;

    public C14136l(String str, ByteString byteString, KeyData.KeyMaterialType keyMaterialType, OutputPrefixType outputPrefixType, Integer num) {
        this.f41807a = str;
        this.f41808b = AbstractC14140p.m50062d(str);
        this.f41809c = byteString;
        this.f41810d = keyMaterialType;
        this.f41811e = outputPrefixType;
        this.f41812f = num;
    }

    /* renamed from: b */
    public static C14136l m50038b(String str, ByteString byteString, KeyData.KeyMaterialType keyMaterialType, OutputPrefixType outputPrefixType, Integer num) throws GeneralSecurityException {
        if (outputPrefixType == OutputPrefixType.RAW) {
            if (num != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (num == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        return new C14136l(str, byteString, keyMaterialType, outputPrefixType, num);
    }

    @Override // e30.InterfaceC14138n
    /* renamed from: a */
    public C18849a mo50039a() {
        return this.f41808b;
    }

    /* renamed from: c */
    public Integer m50040c() {
        return this.f41812f;
    }

    /* renamed from: d */
    public KeyData.KeyMaterialType m50041d() {
        return this.f41810d;
    }

    /* renamed from: e */
    public OutputPrefixType m50042e() {
        return this.f41811e;
    }

    /* renamed from: f */
    public String m50043f() {
        return this.f41807a;
    }

    /* renamed from: g */
    public ByteString m50044g() {
        return this.f41809c;
    }
}
