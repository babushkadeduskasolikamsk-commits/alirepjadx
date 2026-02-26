package com.fusion.identifiers;

import kotlin.Metadata;
import kotlinx.serialization.protobuf.ProtoNumber;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
/* renamed from: com.fusion.identifiers.MoleculeFileHeader$ConstantsStoreMetaInfo$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0 */
/* loaded from: classes.dex */
public /* synthetic */ class C8778x65407edd implements ProtoNumber {

    /* renamed from: x */
    public final /* synthetic */ int f27148x;

    public C8778x65407edd(int i11) {
        this.f27148x = i11;
    }

    @Override // java.lang.annotation.Annotation
    public final /* synthetic */ Class annotationType() {
        return ProtoNumber.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        return (obj instanceof ProtoNumber) && number() == ((ProtoNumber) obj).number();
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return 1779747127 ^ this.f27148x;
    }

    @Override // kotlinx.serialization.protobuf.ProtoNumber
    public final /* synthetic */ int number() {
        return this.f27148x;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@kotlinx.serialization.protobuf.ProtoNumber(number=" + this.f27148x + ")";
    }
}
