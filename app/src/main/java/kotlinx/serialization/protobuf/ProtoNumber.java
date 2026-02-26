package kotlinx.serialization.protobuf;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.AnnotationTarget;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.SerialInfo;

@Target({})
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\u0002\u0018\u00002\u00020\u0001B\b\u0012\u0006\u0010\u0002\u001a\u00020\u0003R\u000f\u0010\u0002\u001a\u00020\u0003¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lkotlinx/serialization/protobuf/ProtoNumber;", "", "number", "", "()I", "kotlinx-serialization-protobuf"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@ExperimentalSerializationApi
@SerialInfo
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.PROPERTY})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes3.dex */
public @interface ProtoNumber {

    @Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
    /* loaded from: classes6.dex */
    public /* synthetic */ class Impl implements ProtoNumber {

        /* renamed from: x */
        public final /* synthetic */ int f54282x;

        @Override // kotlinx.serialization.protobuf.ProtoNumber
        public final /* synthetic */ int number() {
            return this.f54282x;
        }
    }

    int number();
}
