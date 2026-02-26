package com.google.firebase.messaging;

import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.C12094f;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import java.io.IOException;
import java.io.OutputStream;

@Encodable
/* loaded from: classes5.dex */
public abstract class ProtoEncoderDoNotUse {
    private static final C12094f ENCODER = C12094f.m43472a().m43477d(AutoProtoEncoderDoNotUseEncoder.CONFIG).m43476c();

    private ProtoEncoderDoNotUse() {
    }

    public static byte[] encode(Object obj) {
        return ENCODER.m43474c(obj);
    }

    public abstract MessagingClientEventExtension getMessagingClientEventExtension();

    public static void encode(Object obj, OutputStream outputStream) throws IOException {
        ENCODER.m43473b(obj, outputStream);
    }
}
