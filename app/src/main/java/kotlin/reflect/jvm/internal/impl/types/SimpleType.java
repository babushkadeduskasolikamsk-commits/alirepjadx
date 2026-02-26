package kotlin.reflect.jvm.internal.impl.types;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.IOException;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes3.dex */
public abstract class SimpleType extends UnwrappedType implements SimpleTypeMarker, TypeArgumentListMarker {
    public SimpleType() {
        super(null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    public abstract SimpleType makeNullableAsSpecified(boolean z11);

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    @NotNull
    public abstract SimpleType replaceAttributes(@NotNull TypeAttributes typeAttributes);

    @NotNull
    public String toString() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        Iterator<AnnotationDescriptor> it = getAnnotations().iterator();
        while (it.hasNext()) {
            StringsKt.append(sb2, "[", DescriptorRenderer.renderAnnotation$default(DescriptorRenderer.DEBUG_TEXT, it.next(), null, 2, null), "] ");
        }
        sb2.append(getConstructor());
        if (!getArguments().isEmpty()) {
            CollectionsKt___CollectionsKt.joinTo(getArguments(), sb2, (SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA & 2) != 0 ? AVFSCacheConstants.COMMA_SEP : AVFSCacheConstants.COMMA_SEP, (SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA & 4) != 0 ? "" : "<", (SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA & 8) == 0 ? ">" : "", (SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA & 16) != 0 ? -1 : 0, (SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA & 32) != 0 ? "..." : null, (SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA & 64) != 0 ? null : null);
        }
        if (isMarkedNullable()) {
            sb2.append(WVUtils.URL_DATA_CHAR);
        }
        return sb2.toString();
    }
}
