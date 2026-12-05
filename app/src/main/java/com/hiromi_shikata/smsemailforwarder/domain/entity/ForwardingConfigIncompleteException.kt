package com.hiromi_shikata.smsemailforwarder.domain.entity

class ForwardingConfigIncompleteException : Exception(
    "Forwarding settings are incomplete, so the SMS was not forwarded.",
)
