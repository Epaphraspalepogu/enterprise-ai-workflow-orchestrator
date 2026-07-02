package com.orchestrator.platform.apiplatform.sdk;

public interface SdkFactory {
    SdkClient javaClient();

    SdkClient pythonClient();

    SdkClient typeScriptClient();

    SdkClient goClient();

    SdkClient dotNetClient();
}