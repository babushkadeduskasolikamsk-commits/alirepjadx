package com.google.firebase.messaging;

import com.alibaba.analytics.core.model.Log;
import com.google.firebase.encoders.proto.AtProtobuf;
import com.google.firebase.messaging.reporting.MessagingClientEvent;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import e40.C14146c;
import e40.InterfaceC14147d;
import e40.InterfaceC14148e;
import f40.InterfaceC14423a;
import f40.InterfaceC14424b;
import java.io.IOException;

/* loaded from: classes5.dex */
public final class AutoProtoEncoderDoNotUseEncoder implements InterfaceC14423a {
    public static final int CODEGEN_VERSION = 2;
    public static final InterfaceC14423a CONFIG = new AutoProtoEncoderDoNotUseEncoder();

    public static final class MessagingClientEventEncoder implements InterfaceC14147d {
        static final MessagingClientEventEncoder INSTANCE = new MessagingClientEventEncoder();
        private static final C14146c PROJECTNUMBER_DESCRIPTOR = C14146c.m50072a("projectNumber").m50077b(AtProtobuf.m43449b().m43451c(1).m43450a()).m50076a();
        private static final C14146c MESSAGEID_DESCRIPTOR = C14146c.m50072a("messageId").m50077b(AtProtobuf.m43449b().m43451c(2).m43450a()).m50076a();
        private static final C14146c INSTANCEID_DESCRIPTOR = C14146c.m50072a("instanceId").m50077b(AtProtobuf.m43449b().m43451c(3).m43450a()).m50076a();
        private static final C14146c MESSAGETYPE_DESCRIPTOR = C14146c.m50072a("messageType").m50077b(AtProtobuf.m43449b().m43451c(4).m43450a()).m50076a();
        private static final C14146c SDKPLATFORM_DESCRIPTOR = C14146c.m50072a("sdkPlatform").m50077b(AtProtobuf.m43449b().m43451c(5).m43450a()).m50076a();
        private static final C14146c PACKAGENAME_DESCRIPTOR = C14146c.m50072a(com.taobao.accs.common.Constants.KEY_PACKAGE_NAME).m50077b(AtProtobuf.m43449b().m43451c(6).m43450a()).m50076a();
        private static final C14146c COLLAPSEKEY_DESCRIPTOR = C14146c.m50072a("collapseKey").m50077b(AtProtobuf.m43449b().m43451c(7).m43450a()).m50076a();
        private static final C14146c PRIORITY_DESCRIPTOR = C14146c.m50072a(Log.FIELD_NAME_PRIORITY).m50077b(AtProtobuf.m43449b().m43451c(8).m43450a()).m50076a();
        private static final C14146c TTL_DESCRIPTOR = C14146c.m50072a("ttl").m50077b(AtProtobuf.m43449b().m43451c(9).m43450a()).m50076a();
        private static final C14146c TOPIC_DESCRIPTOR = C14146c.m50072a("topic").m50077b(AtProtobuf.m43449b().m43451c(10).m43450a()).m50076a();
        private static final C14146c BULKID_DESCRIPTOR = C14146c.m50072a("bulkId").m50077b(AtProtobuf.m43449b().m43451c(11).m43450a()).m50076a();
        private static final C14146c EVENT_DESCRIPTOR = C14146c.m50072a("event").m50077b(AtProtobuf.m43449b().m43451c(12).m43450a()).m50076a();
        private static final C14146c ANALYTICSLABEL_DESCRIPTOR = C14146c.m50072a("analyticsLabel").m50077b(AtProtobuf.m43449b().m43451c(13).m43450a()).m50076a();
        private static final C14146c CAMPAIGNID_DESCRIPTOR = C14146c.m50072a("campaignId").m50077b(AtProtobuf.m43449b().m43451c(14).m43450a()).m50076a();
        private static final C14146c COMPOSERLABEL_DESCRIPTOR = C14146c.m50072a("composerLabel").m50077b(AtProtobuf.m43449b().m43451c(15).m43450a()).m50076a();

        private MessagingClientEventEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(MessagingClientEvent messagingClientEvent, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36456d(PROJECTNUMBER_DESCRIPTOR, messagingClientEvent.getProjectNumber());
            interfaceC14148e.mo36454b(MESSAGEID_DESCRIPTOR, messagingClientEvent.getMessageId());
            interfaceC14148e.mo36454b(INSTANCEID_DESCRIPTOR, messagingClientEvent.getInstanceId());
            interfaceC14148e.mo36454b(MESSAGETYPE_DESCRIPTOR, messagingClientEvent.getMessageType());
            interfaceC14148e.mo36454b(SDKPLATFORM_DESCRIPTOR, messagingClientEvent.getSdkPlatform());
            interfaceC14148e.mo36454b(PACKAGENAME_DESCRIPTOR, messagingClientEvent.getPackageName());
            interfaceC14148e.mo36454b(COLLAPSEKEY_DESCRIPTOR, messagingClientEvent.getCollapseKey());
            interfaceC14148e.mo36455c(PRIORITY_DESCRIPTOR, messagingClientEvent.getPriority());
            interfaceC14148e.mo36455c(TTL_DESCRIPTOR, messagingClientEvent.getTtl());
            interfaceC14148e.mo36454b(TOPIC_DESCRIPTOR, messagingClientEvent.getTopic());
            interfaceC14148e.mo36456d(BULKID_DESCRIPTOR, messagingClientEvent.getBulkId());
            interfaceC14148e.mo36454b(EVENT_DESCRIPTOR, messagingClientEvent.getEvent());
            interfaceC14148e.mo36454b(ANALYTICSLABEL_DESCRIPTOR, messagingClientEvent.getAnalyticsLabel());
            interfaceC14148e.mo36456d(CAMPAIGNID_DESCRIPTOR, messagingClientEvent.getCampaignId());
            interfaceC14148e.mo36454b(COMPOSERLABEL_DESCRIPTOR, messagingClientEvent.getComposerLabel());
        }
    }

    public static final class MessagingClientEventExtensionEncoder implements InterfaceC14147d {
        static final MessagingClientEventExtensionEncoder INSTANCE = new MessagingClientEventExtensionEncoder();
        private static final C14146c MESSAGINGCLIENTEVENT_DESCRIPTOR = C14146c.m50072a("messagingClientEvent").m50077b(AtProtobuf.m43449b().m43451c(1).m43450a()).m50076a();

        private MessagingClientEventExtensionEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(MessagingClientEventExtension messagingClientEventExtension, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(MESSAGINGCLIENTEVENT_DESCRIPTOR, messagingClientEventExtension.getMessagingClientEventInternal());
        }
    }

    public static final class ProtoEncoderDoNotUseEncoder implements InterfaceC14147d {
        static final ProtoEncoderDoNotUseEncoder INSTANCE = new ProtoEncoderDoNotUseEncoder();
        private static final C14146c MESSAGINGCLIENTEVENTEXTENSION_DESCRIPTOR = C14146c.m50073d("messagingClientEventExtension");

        private ProtoEncoderDoNotUseEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(ProtoEncoderDoNotUse protoEncoderDoNotUse, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(MESSAGINGCLIENTEVENTEXTENSION_DESCRIPTOR, protoEncoderDoNotUse.getMessagingClientEventExtension());
        }
    }

    private AutoProtoEncoderDoNotUseEncoder() {
    }

    @Override // f40.InterfaceC14423a
    public void configure(InterfaceC14424b interfaceC14424b) {
        interfaceC14424b.mo36256a(ProtoEncoderDoNotUse.class, ProtoEncoderDoNotUseEncoder.INSTANCE);
        interfaceC14424b.mo36256a(MessagingClientEventExtension.class, MessagingClientEventExtensionEncoder.INSTANCE);
        interfaceC14424b.mo36256a(MessagingClientEvent.class, MessagingClientEventEncoder.INSTANCE);
    }
}
