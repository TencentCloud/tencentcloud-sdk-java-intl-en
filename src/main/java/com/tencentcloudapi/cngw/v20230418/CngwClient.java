/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.cngw.v20230418;

import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.AbstractClient;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.JsonResponseModel;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.cngw.v20230418.models.*;

public class CngwClient extends AbstractClient{
    private static String endpoint = "cngw.intl.tencentcloudapi.com";
    private static String service = "cngw";
    private static String version = "2023-04-18";

    public CngwClient(Credential credential, String region) {
        this(credential, region, new ClientProfile());
    }

    public CngwClient(Credential credential, String region, ClientProfile profile) {
        super(CngwClient.endpoint, CngwClient.version, credential, region, profile);
    }

    /**
     *This API is used to add a consumer group authorization to a resource (model API / MCP Server).
     * @param req AddCloudNativeAPIGatewayConsumerGroupAuthRequest
     * @return AddCloudNativeAPIGatewayConsumerGroupAuthResponse
     * @throws TencentCloudSDKException
     */
    public AddCloudNativeAPIGatewayConsumerGroupAuthResponse AddCloudNativeAPIGatewayConsumerGroupAuth(AddCloudNativeAPIGatewayConsumerGroupAuthRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddCloudNativeAPIGatewayConsumerGroupAuth", AddCloudNativeAPIGatewayConsumerGroupAuthResponse.class);
    }

    /**
     *This API is used to add a consumer to a consumer group.
     * @param req AddCloudNativeAPIGatewayConsumerInGroupRequest
     * @return AddCloudNativeAPIGatewayConsumerInGroupResponse
     * @throws TencentCloudSDKException
     */
    public AddCloudNativeAPIGatewayConsumerInGroupResponse AddCloudNativeAPIGatewayConsumerInGroup(AddCloudNativeAPIGatewayConsumerInGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddCloudNativeAPIGatewayConsumerInGroup", AddCloudNativeAPIGatewayConsumerInGroupResponse.class);
    }

    /**
     *This API is used to create a cache policy for a model API.
     * @param req ApplyCloudNativeAPIGatewayLLMCacheRequest
     * @return ApplyCloudNativeAPIGatewayLLMCacheResponse
     * @throws TencentCloudSDKException
     */
    public ApplyCloudNativeAPIGatewayLLMCacheResponse ApplyCloudNativeAPIGatewayLLMCache(ApplyCloudNativeAPIGatewayLLMCacheRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ApplyCloudNativeAPIGatewayLLMCache", ApplyCloudNativeAPIGatewayLLMCacheResponse.class);
    }

    /**
     *This API is used to add reference relationships between keys and resources.
     * @param req BindCloudNativeAPIGatewaySecretKeyRequest
     * @return BindCloudNativeAPIGatewaySecretKeyResponse
     * @throws TencentCloudSDKException
     */
    public BindCloudNativeAPIGatewaySecretKeyResponse BindCloudNativeAPIGatewaySecretKey(BindCloudNativeAPIGatewaySecretKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BindCloudNativeAPIGatewaySecretKey", BindCloudNativeAPIGatewaySecretKeyResponse.class);
    }

    /**
     *This API is used to check whether AI gateway quotas conflict.
     * @param req CheckCloudNativeAPIGatewayAIQuotaConflictRequest
     * @return CheckCloudNativeAPIGatewayAIQuotaConflictResponse
     * @throws TencentCloudSDKException
     */
    public CheckCloudNativeAPIGatewayAIQuotaConflictResponse CheckCloudNativeAPIGatewayAIQuotaConflict(CheckCloudNativeAPIGatewayAIQuotaConflictRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CheckCloudNativeAPIGatewayAIQuotaConflict", CheckCloudNativeAPIGatewayAIQuotaConflictResponse.class);
    }

    /**
     *This API is used to obtain COS-related information before uploading a plugin.
     * @param req CheckCloudNativeAPIGatewayMCPRouteMatchRequest
     * @return CheckCloudNativeAPIGatewayMCPRouteMatchResponse
     * @throws TencentCloudSDKException
     */
    public CheckCloudNativeAPIGatewayMCPRouteMatchResponse CheckCloudNativeAPIGatewayMCPRouteMatch(CheckCloudNativeAPIGatewayMCPRouteMatchRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CheckCloudNativeAPIGatewayMCPRouteMatch", CheckCloudNativeAPIGatewayMCPRouteMatchResponse.class);
    }

    /**
     *This API is used to modify a cloud-native intelligent gateway MCP Tool.
     * @param req CheckCloudNativeAPIGatewayMCPToolVersionExistRequest
     * @return CheckCloudNativeAPIGatewayMCPToolVersionExistResponse
     * @throws TencentCloudSDKException
     */
    public CheckCloudNativeAPIGatewayMCPToolVersionExistResponse CheckCloudNativeAPIGatewayMCPToolVersionExist(CheckCloudNativeAPIGatewayMCPToolVersionExistRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CheckCloudNativeAPIGatewayMCPToolVersionExist", CheckCloudNativeAPIGatewayMCPToolVersionExistResponse.class);
    }

    /**
     *This API is used to modify a cloud-native intelligent gateway MCP Tool.
     * @param req CompareCloudNativeAPIGatewayMCPToolVersionRequest
     * @return CompareCloudNativeAPIGatewayMCPToolVersionResponse
     * @throws TencentCloudSDKException
     */
    public CompareCloudNativeAPIGatewayMCPToolVersionResponse CompareCloudNativeAPIGatewayMCPToolVersion(CompareCloudNativeAPIGatewayMCPToolVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CompareCloudNativeAPIGatewayMCPToolVersion", CompareCloudNativeAPIGatewayMCPToolVersionResponse.class);
    }

    /**
     *This API is used to create a custom security service policy. It supports direction-based review, external authentication, review windows, and priorities. Starting from version 3.9.9, a maximum of 50 policies can be bound to each capability of each resource in total. PII is counted separately for logs and forwarding. Repeated binding of the same resource and policy does not occupy additional quota. If the limit is exceeded, LimitExceeded.LimitExceeded is returned.
     * @param req CreateAIGWCustomGuardrailPolicyRequest
     * @return CreateAIGWCustomGuardrailPolicyResponse
     * @throws TencentCloudSDKException
     */
    public CreateAIGWCustomGuardrailPolicyResponse CreateAIGWCustomGuardrailPolicy(CreateAIGWCustomGuardrailPolicyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAIGWCustomGuardrailPolicy", CreateAIGWCustomGuardrailPolicyResponse.class);
    }

    /**
     *This API is used to create an AUTO route recommendation for a specified gateway instance.
     * @param req CreateAIGWLLMAutoRouteRecommendationRequest
     * @return CreateAIGWLLMAutoRouteRecommendationResponse
     * @throws TencentCloudSDKException
     */
    public CreateAIGWLLMAutoRouteRecommendationResponse CreateAIGWLLMAutoRouteRecommendation(CreateAIGWLLMAutoRouteRecommendationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAIGWLLMAutoRouteRecommendation", CreateAIGWLLMAutoRouteRecommendationResponse.class);
    }

    /**
     *This API is used to create an AI gateway model access group.
     * @param req CreateAIGWMAGRequest
     * @return CreateAIGWMAGResponse
     * @throws TencentCloudSDKException
     */
    public CreateAIGWMAGResponse CreateAIGWMAG(CreateAIGWMAGRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAIGWMAG", CreateAIGWMAGResponse.class);
    }

    /**
     *This API is used to create AI gateway quotas.
     * @param req CreateCloudNativeAPIGatewayAIQuotaRequest
     * @return CreateCloudNativeAPIGatewayAIQuotaResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayAIQuotaResponse CreateCloudNativeAPIGatewayAIQuota(CreateCloudNativeAPIGatewayAIQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayAIQuota", CreateCloudNativeAPIGatewayAIQuotaResponse.class);
    }

    /**
     *This API is used to create an AI service source for a cloud-native gateway.
     * @param req CreateCloudNativeAPIGatewayAIServiceSourceRequest
     * @return CreateCloudNativeAPIGatewayAIServiceSourceResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayAIServiceSourceResponse CreateCloudNativeAPIGatewayAIServiceSource(CreateCloudNativeAPIGatewayAIServiceSourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayAIServiceSource", CreateCloudNativeAPIGatewayAIServiceSourceResponse.class);
    }

    /**
     *This API is used to create an AI gateway consumer.
[Consumer API Key Validity v1.0.7] When SecretBindType=AutoGenerate, AutoSecretKey supports an optional Validity, and the validity rules are the same as those for single creation. For Explicit Existing/None, AutoSecretKey is not allowed. If SecretBindType is omitted, the legacy binding inference is used, and AutoSecretKey is not processed. The returned ID is the consumer ID, not the key ID.
     * @param req CreateCloudNativeAPIGatewayConsumerRequest
     * @return CreateCloudNativeAPIGatewayConsumerResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayConsumerResponse CreateCloudNativeAPIGatewayConsumer(CreateCloudNativeAPIGatewayConsumerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayConsumer", CreateCloudNativeAPIGatewayConsumerResponse.class);
    }

    /**
     *This API is used to create an AI gateway consumer group.
     * @param req CreateCloudNativeAPIGatewayConsumerGroupRequest
     * @return CreateCloudNativeAPIGatewayConsumerGroupResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayConsumerGroupResponse CreateCloudNativeAPIGatewayConsumerGroup(CreateCloudNativeAPIGatewayConsumerGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayConsumerGroup", CreateCloudNativeAPIGatewayConsumerGroupResponse.class);
    }

    /**
     *This API is used to create an LLM model API. AUTO intelligent routing can enable intelligent compression through ModelServiceRoute.AutoRouteConfig.CompressionEnabled, which requires the Chat scenario, gateway version 3.9.9 or later, and context compression capability. CompressionStatus and CompressionError are read-only query fields and are ignored when submitted. Sensitive information routing can reference enabled content security policies that cover this model API through SensitiveWordRoute.PolicyIds.
     * @param req CreateCloudNativeAPIGatewayLLMModelAPIRequest
     * @return CreateCloudNativeAPIGatewayLLMModelAPIResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayLLMModelAPIResponse CreateCloudNativeAPIGatewayLLMModelAPI(CreateCloudNativeAPIGatewayLLMModelAPIRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayLLMModelAPI", CreateCloudNativeAPIGatewayLLMModelAPIResponse.class);
    }

    /**
     *This API is used to create AI gateway model unit price configurations.
     * @param req CreateCloudNativeAPIGatewayLLMModelPriceRequest
     * @return CreateCloudNativeAPIGatewayLLMModelPriceResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayLLMModelPriceResponse CreateCloudNativeAPIGatewayLLMModelPrice(CreateCloudNativeAPIGatewayLLMModelPriceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayLLMModelPrice", CreateCloudNativeAPIGatewayLLMModelPriceResponse.class);
    }

    /**
     *This API is used to create an LLM model service in a specified gateway instance. The Name must be unique within the same gateway. You can choose whether to disable upstream compression negotiation for providers that explicitly request gzip.
     * @param req CreateCloudNativeAPIGatewayLLMModelServiceRequest
     * @return CreateCloudNativeAPIGatewayLLMModelServiceResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayLLMModelServiceResponse CreateCloudNativeAPIGatewayLLMModelService(CreateCloudNativeAPIGatewayLLMModelServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayLLMModelService", CreateCloudNativeAPIGatewayLLMModelServiceResponse.class);
    }

    /**
     *This API is used to obtain COS-related information before uploading a plugin.
     * @param req CreateCloudNativeAPIGatewayMCPRouteRequest
     * @return CreateCloudNativeAPIGatewayMCPRouteResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayMCPRouteResponse CreateCloudNativeAPIGatewayMCPRoute(CreateCloudNativeAPIGatewayMCPRouteRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayMCPRoute", CreateCloudNativeAPIGatewayMCPRouteResponse.class);
    }

    /**
     *This API is used to create an AI Gateway MCP Server.
     * @param req CreateCloudNativeAPIGatewayMCPServerRequest
     * @return CreateCloudNativeAPIGatewayMCPServerResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayMCPServerResponse CreateCloudNativeAPIGatewayMCPServer(CreateCloudNativeAPIGatewayMCPServerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayMCPServer", CreateCloudNativeAPIGatewayMCPServerResponse.class);
    }

    /**
     *This API is used to create an AI Gateway MCP Tool.
     * @param req CreateCloudNativeAPIGatewayMCPToolRequest
     * @return CreateCloudNativeAPIGatewayMCPToolResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewayMCPToolResponse CreateCloudNativeAPIGatewayMCPTool(CreateCloudNativeAPIGatewayMCPToolRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewayMCPTool", CreateCloudNativeAPIGatewayMCPToolResponse.class);
    }

    /**
     *This API is used to create a consumer key.
     * @param req CreateCloudNativeAPIGatewaySecretKeyRequest
     * @return CreateCloudNativeAPIGatewaySecretKeyResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudNativeAPIGatewaySecretKeyResponse CreateCloudNativeAPIGatewaySecretKey(CreateCloudNativeAPIGatewaySecretKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudNativeAPIGatewaySecretKey", CreateCloudNativeAPIGatewaySecretKeyResponse.class);
    }

    /**
     *This API is used to create or modify the access control of a cloud-native gateway.
     * @param req CreateOrModifyCloudNativeAPIGatewayIPRestrictionRequest
     * @return CreateOrModifyCloudNativeAPIGatewayIPRestrictionResponse
     * @throws TencentCloudSDKException
     */
    public CreateOrModifyCloudNativeAPIGatewayIPRestrictionResponse CreateOrModifyCloudNativeAPIGatewayIPRestriction(CreateOrModifyCloudNativeAPIGatewayIPRestrictionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateOrModifyCloudNativeAPIGatewayIPRestriction", CreateOrModifyCloudNativeAPIGatewayIPRestrictionResponse.class);
    }

    /**
     *This API is used to first clean up the Route plugin projection of the policy, and then delete the policy and its bindings. If the cleanup fails, Result.Success=false is returned, and the policy is retained for retry after troubleshooting. The bound model, MCP, Agent, or audit engine service is not deleted. The gateway must meet the minimum version 3.9.6, and cngw-ai-custom-guardrail must be installed, enabled, and loaded. Creation, modification, and deletion require the gateway to be in a stable Running state. Policies cannot be modified during upgrade, rollback, or upgrade cancellation.

This product is cngw, and its version is 2023-04-18. Configure common parameters and signatures according to TencentCloud API specifications. In API Explorer, select the target environment. The sample request body contains only business parameters, and the Chinese diagnostic sample assumes the common parameter Language=zh-CN. All business fields in the response are located in Response.Result, and Response.RequestId is the TencentCloud API request ID. An HTTP success does not mean Result.Success=true. The sample IDs, domain names, and authentication values are placeholders and must be replaced with actual values.
     * @param req DeleteAIGWCustomGuardrailPolicyRequest
     * @return DeleteAIGWCustomGuardrailPolicyResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAIGWCustomGuardrailPolicyResponse DeleteAIGWCustomGuardrailPolicy(DeleteAIGWCustomGuardrailPolicyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAIGWCustomGuardrailPolicy", DeleteAIGWCustomGuardrailPolicyResponse.class);
    }

    /**
     *This API is used to delete a custom model under a specified gateway instance.
     * @param req DeleteAIGWLLMCustomModelRequest
     * @return DeleteAIGWLLMCustomModelResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAIGWLLMCustomModelResponse DeleteAIGWLLMCustomModel(DeleteAIGWLLMCustomModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAIGWLLMCustomModel", DeleteAIGWLLMCustomModelResponse.class);
    }

    /**
     *This API is used to delete an AI gateway model access group.
     * @param req DeleteAIGWMAGRequest
     * @return DeleteAIGWMAGResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAIGWMAGResponse DeleteAIGWMAG(DeleteAIGWMAGRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAIGWMAG", DeleteAIGWMAGResponse.class);
    }

    /**
     *This API is used to delete AI gateway quotas.
     * @param req DeleteCloudNativeAPIGatewayAIQuotaRequest
     * @return DeleteCloudNativeAPIGatewayAIQuotaResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayAIQuotaResponse DeleteCloudNativeAPIGatewayAIQuota(DeleteCloudNativeAPIGatewayAIQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayAIQuota", DeleteCloudNativeAPIGatewayAIQuotaResponse.class);
    }

    /**
     *This API is used to delete the AI service source of a cloud-native gateway.
     * @param req DeleteCloudNativeAPIGatewayAIServiceSourceRequest
     * @return DeleteCloudNativeAPIGatewayAIServiceSourceResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayAIServiceSourceResponse DeleteCloudNativeAPIGatewayAIServiceSource(DeleteCloudNativeAPIGatewayAIServiceSourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayAIServiceSource", DeleteCloudNativeAPIGatewayAIServiceSourceResponse.class);
    }

    /**
     *This API is used to delete an AI gateway consumer. If the consumer is bound to a consumer group/key, unbind it first.
     * @param req DeleteCloudNativeAPIGatewayConsumerRequest
     * @return DeleteCloudNativeAPIGatewayConsumerResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayConsumerResponse DeleteCloudNativeAPIGatewayConsumer(DeleteCloudNativeAPIGatewayConsumerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayConsumer", DeleteCloudNativeAPIGatewayConsumerResponse.class);
    }

    /**
     *This API is used to delete an AI gateway consumer group.
     * @param req DeleteCloudNativeAPIGatewayConsumerGroupRequest
     * @return DeleteCloudNativeAPIGatewayConsumerGroupResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayConsumerGroupResponse DeleteCloudNativeAPIGatewayConsumerGroup(DeleteCloudNativeAPIGatewayConsumerGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayConsumerGroup", DeleteCloudNativeAPIGatewayConsumerGroupResponse.class);
    }

    /**
     *This API is used to delete the access control of a cloud-native gateway.
     * @param req DeleteCloudNativeAPIGatewayIPRestrictionRequest
     * @return DeleteCloudNativeAPIGatewayIPRestrictionResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayIPRestrictionResponse DeleteCloudNativeAPIGatewayIPRestriction(DeleteCloudNativeAPIGatewayIPRestrictionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayIPRestriction", DeleteCloudNativeAPIGatewayIPRestrictionResponse.class);
    }

    /**
     *This API is used to delete a model API cache policy.
     * @param req DeleteCloudNativeAPIGatewayLLMCacheRequest
     * @return DeleteCloudNativeAPIGatewayLLMCacheResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayLLMCacheResponse DeleteCloudNativeAPIGatewayLLMCache(DeleteCloudNativeAPIGatewayLLMCacheRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayLLMCache", DeleteCloudNativeAPIGatewayLLMCacheResponse.class);
    }

    /**
     *This API is used to delete an LLM model API.
     * @param req DeleteCloudNativeAPIGatewayLLMModelAPIRequest
     * @return DeleteCloudNativeAPIGatewayLLMModelAPIResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayLLMModelAPIResponse DeleteCloudNativeAPIGatewayLLMModelAPI(DeleteCloudNativeAPIGatewayLLMModelAPIRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayLLMModelAPI", DeleteCloudNativeAPIGatewayLLMModelAPIResponse.class);
    }

    /**
     *This API is used to delete the unit price configuration of an AI Gateway LLM model.
     * @param req DeleteCloudNativeAPIGatewayLLMModelPriceRequest
     * @return DeleteCloudNativeAPIGatewayLLMModelPriceResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayLLMModelPriceResponse DeleteCloudNativeAPIGatewayLLMModelPrice(DeleteCloudNativeAPIGatewayLLMModelPriceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayLLMModelPrice", DeleteCloudNativeAPIGatewayLLMModelPriceResponse.class);
    }

    /**
     *This API is used to delete an LLM model service. If the service is bound to a model API, you must unbind it first.
     * @param req DeleteCloudNativeAPIGatewayLLMModelServiceRequest
     * @return DeleteCloudNativeAPIGatewayLLMModelServiceResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayLLMModelServiceResponse DeleteCloudNativeAPIGatewayLLMModelService(DeleteCloudNativeAPIGatewayLLMModelServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayLLMModelService", DeleteCloudNativeAPIGatewayLLMModelServiceResponse.class);
    }

    /**
     *This API is used to obtain COS-related information before uploading a plugin.
     * @param req DeleteCloudNativeAPIGatewayMCPRouteRequest
     * @return DeleteCloudNativeAPIGatewayMCPRouteResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayMCPRouteResponse DeleteCloudNativeAPIGatewayMCPRoute(DeleteCloudNativeAPIGatewayMCPRouteRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayMCPRoute", DeleteCloudNativeAPIGatewayMCPRouteResponse.class);
    }

    /**
     *This API is used to delete an AI Gateway MCP service.
     * @param req DeleteCloudNativeAPIGatewayMCPServerRequest
     * @return DeleteCloudNativeAPIGatewayMCPServerResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayMCPServerResponse DeleteCloudNativeAPIGatewayMCPServer(DeleteCloudNativeAPIGatewayMCPServerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayMCPServer", DeleteCloudNativeAPIGatewayMCPServerResponse.class);
    }

    /**
     *This API is used to delete an AI Gateway MCP Tool.
     * @param req DeleteCloudNativeAPIGatewayMCPToolRequest
     * @return DeleteCloudNativeAPIGatewayMCPToolResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayMCPToolResponse DeleteCloudNativeAPIGatewayMCPTool(DeleteCloudNativeAPIGatewayMCPToolRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayMCPTool", DeleteCloudNativeAPIGatewayMCPToolResponse.class);
    }

    /**
     *This API is used to modify a cloud-native intelligent gateway MCP Tool.
     * @param req DeleteCloudNativeAPIGatewayMCPToolVersionRequest
     * @return DeleteCloudNativeAPIGatewayMCPToolVersionResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewayMCPToolVersionResponse DeleteCloudNativeAPIGatewayMCPToolVersion(DeleteCloudNativeAPIGatewayMCPToolVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewayMCPToolVersion", DeleteCloudNativeAPIGatewayMCPToolVersionResponse.class);
    }

    /**
     *This API is used to delete a consumer key. If the key is bound, unbind it first.
     * @param req DeleteCloudNativeAPIGatewaySecretKeyRequest
     * @return DeleteCloudNativeAPIGatewaySecretKeyResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudNativeAPIGatewaySecretKeyResponse DeleteCloudNativeAPIGatewaySecretKey(DeleteCloudNativeAPIGatewaySecretKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudNativeAPIGatewaySecretKey", DeleteCloudNativeAPIGatewaySecretKeyResponse.class);
    }

    /**
     *This API is used to query the configuration reference when creating or modifying a consumer group quota. It returns AllocatedQuota and optional SuggestedQuotaLimit by the same quota type and period, without reading actual usage, reserving quota, or blocking saving. If there is no valid quota ancestor, SuggestedQuotaLimit is omitted, indicating no upper-level quota constraint. The gateway must be version 3.9.8 or later, and the target group must be active and not the system ungrouped node.
     * @param req DescribeAIGWConsumerGroupAIQuotaAllocationRequest
     * @return DescribeAIGWConsumerGroupAIQuotaAllocationResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWConsumerGroupAIQuotaAllocationResponse DescribeAIGWConsumerGroupAIQuotaAllocation(DescribeAIGWConsumerGroupAIQuotaAllocationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWConsumerGroupAIQuotaAllocation", DescribeAIGWConsumerGroupAIQuotaAllocationResponse.class);
    }

    /**
     *This API is used to query actual quota rules, usage, and alarms based on the relationship between the current group and its ancestors or descendant groups and direct members. It returns both enabled and disabled rules, does not fill zero for resources without rules, and does not return DefaultPolicy. Filtering is performed before pagination, and alarm statistics cover the full relationship scope. For both custom and synced organizations, the scope is determined by all parent edges and all member affiliations, without filtering by IsPrimary, and duplicate resources are deduplicated. The gateway version must be 3.9.8 or later, and rules can be read for invalid groups.
     * @param req DescribeAIGWConsumerGroupAIQuotaListRequest
     * @return DescribeAIGWConsumerGroupAIQuotaListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWConsumerGroupAIQuotaListResponse DescribeAIGWConsumerGroupAIQuotaList(DescribeAIGWConsumerGroupAIQuotaListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWConsumerGroupAIQuotaList", DescribeAIGWConsumerGroupAIQuotaListResponse.class);
    }

    /**
     *This API is used to paginate query binding candidates and Route occupancy by a business resource type. When editing a policy, pass PolicyId to exclude its own occupancy. When selecting, check both Supported and Occupied. Currently blocked Dify/Custom Agent and Legacy SSE MCP do not enter the bindable list. Use ResourceId instead of RouteIds when creating a policy.

This product is cngw, and its version is 2023-04-18. Configure common parameters and signatures according to TencentCloud API specifications. In API Explorer, select the target environment. The sample request body contains only business parameters, and the Chinese diagnostic sample assumes the common parameter Language=zh-CN. All business fields in the response are located in Response.Result, and Response.RequestId is the TencentCloud API request ID. An HTTP success does not mean Result.Success=true. The sample IDs, domain names, and authentication values are placeholders and must be replaced with actual values.
     * @param req DescribeAIGWCustomGuardrailBindableResourcesRequest
     * @return DescribeAIGWCustomGuardrailBindableResourcesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWCustomGuardrailBindableResourcesResponse DescribeAIGWCustomGuardrailBindableResources(DescribeAIGWCustomGuardrailBindableResourcesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWCustomGuardrailBindableResources", DescribeAIGWCustomGuardrailBindableResourcesResponse.class);
    }

    /**
     *This API is used to query the protocol categories, business resource types, review directions, and limits supported by the current control plane. It validates the gateway version and plugin availability. Limits describe capabilities and are neither fields configurable when creating/modifying policies, nor the real-time status of individual data plane instances.

This product is cngw, and its version is 2023-04-18. Configure common parameters and signatures according to TencentCloud API specifications. In API Explorer, select the target environment. The sample request body contains only business parameters, and the Chinese diagnostic sample assumes the common parameter Language=zh-CN. All business fields in the response are located in Response.Result, and Response.RequestId is the TencentCloud API request ID. An HTTP success does not mean Result.Success=true. The sample IDs, domain names, and authentication values are placeholders and must be replaced with actual values.
     * @param req DescribeAIGWCustomGuardrailCapabilitiesRequest
     * @return DescribeAIGWCustomGuardrailCapabilitiesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWCustomGuardrailCapabilitiesResponse DescribeAIGWCustomGuardrailCapabilities(DescribeAIGWCustomGuardrailCapabilitiesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWCustomGuardrailCapabilities", DescribeAIGWCustomGuardrailCapabilitiesResponse.class);
    }

    /**
     *This API is used to query audit records by pagination from the CLS topic corresponding to the gateway RuntimeEventLog. Log delivery must be enabled before calling this API. Records are returned in reverse chronological order. The query time input parameter is in Unix seconds, and the record Timestamp is in Unix milliseconds. Multiple audit records may exist for the same streaming service request. This query does not have the 1000-record truncation limit of the export API. Use Offset/Limit for pagination.

This product is cngw, and its version is 2023-04-18. Configure common parameters and signatures according to TencentCloud API specifications. In API Explorer, select the target environment. The sample request body contains only business parameters, and the Chinese diagnostic sample assumes the common parameter Language=zh-CN. All business fields in the response are located in Response.Result, and Response.RequestId is the TencentCloud API request ID. An HTTP success does not mean Result.Success=true. The sample IDs, domain names, and authentication values are placeholders and must be replaced with actual values.
     * @param req DescribeAIGWCustomGuardrailHitsRequest
     * @return DescribeAIGWCustomGuardrailHitsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWCustomGuardrailHitsResponse DescribeAIGWCustomGuardrailHits(DescribeAIGWCustomGuardrailHitsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWCustomGuardrailHits", DescribeAIGWCustomGuardrailHitsResponse.class);
    }

    /**
     *This API is used to query existing policies, desensitized authentication configurations, resource bindings, and configuration synchronization status. Result itself is the policy object, not Result.Policy. The secret key is not returned in plaintext. Omit ApiKey when editing to keep it unchanged.

This product is cngw, and its version is 2023-04-18. Configure common parameters and signatures according to TencentCloud API specifications. In API Explorer, select the target environment. The sample request body contains only business parameters, and the Chinese diagnostic sample assumes the common parameter Language=zh-CN. All business fields in the response are located in Response.Result, and Response.RequestId is the TencentCloud API request ID. An HTTP success does not mean Result.Success=true. The sample IDs, domain names, and authentication values are placeholders and must be replaced with actual values.
     * @param req DescribeAIGWCustomGuardrailPolicyRequest
     * @return DescribeAIGWCustomGuardrailPolicyResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWCustomGuardrailPolicyResponse DescribeAIGWCustomGuardrailPolicy(DescribeAIGWCustomGuardrailPolicyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWCustomGuardrailPolicy", DescribeAIGWCustomGuardrailPolicyResponse.class);
    }

    /**
     *This API is used to query policies by gateway with pagination. Limit is required and ranges from 1 to 100. Offset defaults to 0. Search by name/description and filter by configuration are supported. Multiple values within the same filter item are evaluated with OR, while different filter items are evaluated with AND. Result.DataList is the policy array.

This product is cngw, and its version is 2023-04-18. Configure common parameters and signatures according to TencentCloud API specifications. In API Explorer, select the target environment. The sample request body contains only business parameters, and the Chinese diagnostic sample assumes the common parameter Language=zh-CN. All business fields in the response are located in Response.Result, and Response.RequestId is the TencentCloud API request ID. An HTTP success does not mean Result.Success=true. The sample IDs, domain names, and authentication values are placeholders and must be replaced with actual values.
     * @param req DescribeAIGWCustomGuardrailPolicyListRequest
     * @return DescribeAIGWCustomGuardrailPolicyListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWCustomGuardrailPolicyListResponse DescribeAIGWCustomGuardrailPolicyList(DescribeAIGWCustomGuardrailPolicyListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWCustomGuardrailPolicyList", DescribeAIGWCustomGuardrailPolicyListResponse.class);
    }

    /**
     *This API is used to query the IP allowlist or blocklist configuration of a specified model API. If configured, it returns the enablement status, list type, and address list.

In control plane versions that support empty list responses, if no IP allowlist or blocklist is configured or the gateway does not support this capability, Enable=false and AddressList=[] are returned, and RestrictionType is omitted.
     * @param req DescribeAIGWLLMModelAPIIPRestrictionRequest
     * @return DescribeAIGWLLMModelAPIIPRestrictionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWLLMModelAPIIPRestrictionResponse DescribeAIGWLLMModelAPIIPRestriction(DescribeAIGWLLMModelAPIIPRestrictionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWLLMModelAPIIPRestriction", DescribeAIGWLLMModelAPIIPRestrictionResponse.class);
    }

    /**
     *This API is used to query the billing catalog of enabled multimodal models compatible with the current engine, for selecting models, pricing units, and fixed billing items.
     * @param req DescribeAIGWLLMModelBillingCatalogsRequest
     * @return DescribeAIGWLLMModelBillingCatalogsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWLLMModelBillingCatalogsResponse DescribeAIGWLLMModelBillingCatalogs(DescribeAIGWLLMModelBillingCatalogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWLLMModelBillingCatalogs", DescribeAIGWLLMModelBillingCatalogsResponse.class);
    }

    /**
     *This API is used to query the details of a model access group.
     * @param req DescribeAIGWMAGRequest
     * @return DescribeAIGWMAGResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWMAGResponse DescribeAIGWMAG(DescribeAIGWMAGRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWMAG", DescribeAIGWMAGResponse.class);
    }

    /**
     *This API is used to query the list of model access groups.
     * @param req DescribeAIGWMAGListRequest
     * @return DescribeAIGWMAGListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIGWMAGListResponse DescribeAIGWMAGList(DescribeAIGWMAGListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIGWMAGList", DescribeAIGWMAGListResponse.class);
    }

    /**
     *This API is used to query the service and route list of a cloud-native gateway.
     * @param req DescribeCNGWServicesWithRoutesRequest
     * @return DescribeCNGWServicesWithRoutesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCNGWServicesWithRoutesResponse DescribeCNGWServicesWithRoutes(DescribeCNGWServicesWithRoutesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCNGWServicesWithRoutes", DescribeCNGWServicesWithRoutesResponse.class);
    }

    /**
     *This API is used to query AI gateway quotas.
     * @param req DescribeCloudNativeAPIGatewayAIQuotaRequest
     * @return DescribeCloudNativeAPIGatewayAIQuotaResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayAIQuotaResponse DescribeCloudNativeAPIGatewayAIQuota(DescribeCloudNativeAPIGatewayAIQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayAIQuota", DescribeCloudNativeAPIGatewayAIQuotaResponse.class);
    }

    /**
     *This API is used to query the AI quota configuration list.
     * @param req DescribeCloudNativeAPIGatewayAIQuotaListRequest
     * @return DescribeCloudNativeAPIGatewayAIQuotaListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayAIQuotaListResponse DescribeCloudNativeAPIGatewayAIQuotaList(DescribeCloudNativeAPIGatewayAIQuotaListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayAIQuotaList", DescribeCloudNativeAPIGatewayAIQuotaListResponse.class);
    }

    /**
     *This API is used to query the AI service source of a cloud-native gateway.
     * @param req DescribeCloudNativeAPIGatewayAIServiceSourceListRequest
     * @return DescribeCloudNativeAPIGatewayAIServiceSourceListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayAIServiceSourceListResponse DescribeCloudNativeAPIGatewayAIServiceSourceList(DescribeCloudNativeAPIGatewayAIServiceSourceListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayAIServiceSourceList", DescribeCloudNativeAPIGatewayAIServiceSourceListResponse.class);
    }

    /**
     *This API is used to query the details of a cloud-native consumer.
     * @param req DescribeCloudNativeAPIGatewayConsumerRequest
     * @return DescribeCloudNativeAPIGatewayConsumerResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayConsumerResponse DescribeCloudNativeAPIGatewayConsumer(DescribeCloudNativeAPIGatewayConsumerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayConsumer", DescribeCloudNativeAPIGatewayConsumerResponse.class);
    }

    /**
     *This API is used to query the details of a consumer group.
     * @param req DescribeCloudNativeAPIGatewayConsumerGroupRequest
     * @return DescribeCloudNativeAPIGatewayConsumerGroupResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayConsumerGroupResponse DescribeCloudNativeAPIGatewayConsumerGroup(DescribeCloudNativeAPIGatewayConsumerGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayConsumerGroup", DescribeCloudNativeAPIGatewayConsumerGroupResponse.class);
    }

    /**
     *This API is used to query the access control of a cloud-native gateway.
     * @param req DescribeCloudNativeAPIGatewayIPRestrictionRequest
     * @return DescribeCloudNativeAPIGatewayIPRestrictionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayIPRestrictionResponse DescribeCloudNativeAPIGatewayIPRestriction(DescribeCloudNativeAPIGatewayIPRestrictionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayIPRestriction", DescribeCloudNativeAPIGatewayIPRestrictionResponse.class);
    }

    /**
     *This API is used to query the cache policy of a model API.
     * @param req DescribeCloudNativeAPIGatewayLLMCacheRequest
     * @return DescribeCloudNativeAPIGatewayLLMCacheResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMCacheResponse DescribeCloudNativeAPIGatewayLLMCache(DescribeCloudNativeAPIGatewayLLMCacheRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMCache", DescribeCloudNativeAPIGatewayLLMCacheResponse.class);
    }

    /**
     *This API is used to query the model API cache policy list by page.
     * @param req DescribeCloudNativeAPIGatewayLLMCacheListRequest
     * @return DescribeCloudNativeAPIGatewayLLMCacheListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMCacheListResponse DescribeCloudNativeAPIGatewayLLMCacheList(DescribeCloudNativeAPIGatewayLLMCacheListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMCacheList", DescribeCloudNativeAPIGatewayLLMCacheListResponse.class);
    }

    /**
     *This API is used to query the summary of cache policy configurations for model APIs.
     * @param req DescribeCloudNativeAPIGatewayLLMCacheOverviewRequest
     * @return DescribeCloudNativeAPIGatewayLLMCacheOverviewResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMCacheOverviewResponse DescribeCloudNativeAPIGatewayLLMCacheOverview(DescribeCloudNativeAPIGatewayLLMCacheOverviewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMCacheOverview", DescribeCloudNativeAPIGatewayLLMCacheOverviewResponse.class);
    }

    /**
     *This API is used to query the details of a single LLM model API.
     * @param req DescribeCloudNativeAPIGatewayLLMModelAPIRequest
     * @return DescribeCloudNativeAPIGatewayLLMModelAPIResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMModelAPIResponse DescribeCloudNativeAPIGatewayLLMModelAPI(DescribeCloudNativeAPIGatewayLLMModelAPIRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMModelAPI", DescribeCloudNativeAPIGatewayLLMModelAPIResponse.class);
    }

    /**
     *This API is used to query the list of all LLM model APIs under a specified gateway instance. It supports fuzzy search by name keyword, filtering by filter, and paginated queries. For binding scenarios, you can filter the model APIs that can be bound by using the ConsumerGroupId and UseToBind parameters.
     * @param req DescribeCloudNativeAPIGatewayLLMModelAPIsRequest
     * @return DescribeCloudNativeAPIGatewayLLMModelAPIsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMModelAPIsResponse DescribeCloudNativeAPIGatewayLLMModelAPIs(DescribeCloudNativeAPIGatewayLLMModelAPIsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMModelAPIs", DescribeCloudNativeAPIGatewayLLMModelAPIsResponse.class);
    }

    /**
     *This API is used to query the unit price list of AI Gateway LLM models.
     * @param req DescribeCloudNativeAPIGatewayLLMModelPriceListRequest
     * @return DescribeCloudNativeAPIGatewayLLMModelPriceListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMModelPriceListResponse DescribeCloudNativeAPIGatewayLLMModelPriceList(DescribeCloudNativeAPIGatewayLLMModelPriceListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMModelPriceList", DescribeCloudNativeAPIGatewayLLMModelPriceListResponse.class);
    }

    /**
     *This API is used to query the details of a single LLM ModelService.
     * @param req DescribeCloudNativeAPIGatewayLLMModelServiceRequest
     * @return DescribeCloudNativeAPIGatewayLLMModelServiceResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMModelServiceResponse DescribeCloudNativeAPIGatewayLLMModelService(DescribeCloudNativeAPIGatewayLLMModelServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMModelService", DescribeCloudNativeAPIGatewayLLMModelServiceResponse.class);
    }

    /**
     *This API is used to query the list of LLM ModelServices.
     * @param req DescribeCloudNativeAPIGatewayLLMModelServicesRequest
     * @return DescribeCloudNativeAPIGatewayLLMModelServicesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMModelServicesResponse DescribeCloudNativeAPIGatewayLLMModelServices(DescribeCloudNativeAPIGatewayLLMModelServicesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMModelServices", DescribeCloudNativeAPIGatewayLLMModelServicesResponse.class);
    }

    /**
     *This API is used to query AI gateway Token consumption statistics (consumer spending data).
     * @param req DescribeCloudNativeAPIGatewayLLMTokenUsageListRequest
     * @return DescribeCloudNativeAPIGatewayLLMTokenUsageListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMTokenUsageListResponse DescribeCloudNativeAPIGatewayLLMTokenUsageList(DescribeCloudNativeAPIGatewayLLMTokenUsageListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMTokenUsageList", DescribeCloudNativeAPIGatewayLLMTokenUsageListResponse.class);
    }

    /**
     *This API is used to query AI gateway Token consumption statistics, including consumer spending data.
     * @param req DescribeCloudNativeAPIGatewayLLMTokenUsageStatisticsRequest
     * @return DescribeCloudNativeAPIGatewayLLMTokenUsageStatisticsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayLLMTokenUsageStatisticsResponse DescribeCloudNativeAPIGatewayLLMTokenUsageStatistics(DescribeCloudNativeAPIGatewayLLMTokenUsageStatisticsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayLLMTokenUsageStatistics", DescribeCloudNativeAPIGatewayLLMTokenUsageStatisticsResponse.class);
    }

    /**
     *This API is used to obtain COS-related information before uploading a plugin.
     * @param req DescribeCloudNativeAPIGatewayMCPRouteListRequest
     * @return DescribeCloudNativeAPIGatewayMCPRouteListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPRouteListResponse DescribeCloudNativeAPIGatewayMCPRouteList(DescribeCloudNativeAPIGatewayMCPRouteListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPRouteList", DescribeCloudNativeAPIGatewayMCPRouteListResponse.class);
    }

    /**
     *This API is used to query AI Gateway MCP service information.
     * @param req DescribeCloudNativeAPIGatewayMCPServerRequest
     * @return DescribeCloudNativeAPIGatewayMCPServerResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPServerResponse DescribeCloudNativeAPIGatewayMCPServer(DescribeCloudNativeAPIGatewayMCPServerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPServer", DescribeCloudNativeAPIGatewayMCPServerResponse.class);
    }

    /**
     *This API is used to view the MCP Server ACL.
     * @param req DescribeCloudNativeAPIGatewayMCPServerACLRequest
     * @return DescribeCloudNativeAPIGatewayMCPServerACLResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPServerACLResponse DescribeCloudNativeAPIGatewayMCPServerACL(DescribeCloudNativeAPIGatewayMCPServerACLRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPServerACL", DescribeCloudNativeAPIGatewayMCPServerACLResponse.class);
    }

    /**
     *This API is used to query the authentication configuration of the MCP Server.
     * @param req DescribeCloudNativeAPIGatewayMCPServerAuthRequest
     * @return DescribeCloudNativeAPIGatewayMCPServerAuthResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPServerAuthResponse DescribeCloudNativeAPIGatewayMCPServerAuth(DescribeCloudNativeAPIGatewayMCPServerAuthRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPServerAuth", DescribeCloudNativeAPIGatewayMCPServerAuthResponse.class);
    }

    /**
     *This API is used to query the MCP service list in AI Gateway.
     * @param req DescribeCloudNativeAPIGatewayMCPServerListRequest
     * @return DescribeCloudNativeAPIGatewayMCPServerListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPServerListResponse DescribeCloudNativeAPIGatewayMCPServerList(DescribeCloudNativeAPIGatewayMCPServerListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPServerList", DescribeCloudNativeAPIGatewayMCPServerListResponse.class);
    }

    /**
     *This API is used to view an AI Gateway MCP Tool.
     * @param req DescribeCloudNativeAPIGatewayMCPToolRequest
     * @return DescribeCloudNativeAPIGatewayMCPToolResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPToolResponse DescribeCloudNativeAPIGatewayMCPTool(DescribeCloudNativeAPIGatewayMCPToolRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPTool", DescribeCloudNativeAPIGatewayMCPToolResponse.class);
    }

    /**
     *This API is used to query the ACL status overview of all tools under a cloud-native gateway MCP Server (including the Server ACLType echo).
     * @param req DescribeCloudNativeAPIGatewayMCPToolACLListRequest
     * @return DescribeCloudNativeAPIGatewayMCPToolACLListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPToolACLListResponse DescribeCloudNativeAPIGatewayMCPToolACLList(DescribeCloudNativeAPIGatewayMCPToolACLListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPToolACLList", DescribeCloudNativeAPIGatewayMCPToolACLListResponse.class);
    }

    /**
     *This API is used to query the progress of a batch import task for MCP Tools.
     * @param req DescribeCloudNativeAPIGatewayMCPToolImportTaskRequest
     * @return DescribeCloudNativeAPIGatewayMCPToolImportTaskResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPToolImportTaskResponse DescribeCloudNativeAPIGatewayMCPToolImportTask(DescribeCloudNativeAPIGatewayMCPToolImportTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPToolImportTask", DescribeCloudNativeAPIGatewayMCPToolImportTaskResponse.class);
    }

    /**
     *This API is used to query the list of AI Gateway MCP Tools.
     * @param req DescribeCloudNativeAPIGatewayMCPToolListRequest
     * @return DescribeCloudNativeAPIGatewayMCPToolListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPToolListResponse DescribeCloudNativeAPIGatewayMCPToolList(DescribeCloudNativeAPIGatewayMCPToolListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPToolList", DescribeCloudNativeAPIGatewayMCPToolListResponse.class);
    }

    /**
     *This API is used to modify a cloud-native intelligent gateway MCP Tool.
     * @param req DescribeCloudNativeAPIGatewayMCPToolVersionRequest
     * @return DescribeCloudNativeAPIGatewayMCPToolVersionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPToolVersionResponse DescribeCloudNativeAPIGatewayMCPToolVersion(DescribeCloudNativeAPIGatewayMCPToolVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPToolVersion", DescribeCloudNativeAPIGatewayMCPToolVersionResponse.class);
    }

    /**
     *This API is used to modify a cloud-native intelligent gateway MCP Tool.
     * @param req DescribeCloudNativeAPIGatewayMCPToolVersionListRequest
     * @return DescribeCloudNativeAPIGatewayMCPToolVersionListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPToolVersionListResponse DescribeCloudNativeAPIGatewayMCPToolVersionList(DescribeCloudNativeAPIGatewayMCPToolVersionListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPToolVersionList", DescribeCloudNativeAPIGatewayMCPToolVersionListResponse.class);
    }

    /**
     *This API is used to parse importable MCP tools from an OpenAPI file.
     * @param req DescribeCloudNativeAPIGatewayMCPToolsFromFileRequest
     * @return DescribeCloudNativeAPIGatewayMCPToolsFromFileResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewayMCPToolsFromFileResponse DescribeCloudNativeAPIGatewayMCPToolsFromFile(DescribeCloudNativeAPIGatewayMCPToolsFromFileRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewayMCPToolsFromFile", DescribeCloudNativeAPIGatewayMCPToolsFromFileResponse.class);
    }

    /**
     *This API is used to query key details. The SecretValue field is masked.
     * @param req DescribeCloudNativeAPIGatewaySecretKeyRequest
     * @return DescribeCloudNativeAPIGatewaySecretKeyResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewaySecretKeyResponse DescribeCloudNativeAPIGatewaySecretKey(DescribeCloudNativeAPIGatewaySecretKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewaySecretKey", DescribeCloudNativeAPIGatewaySecretKeyResponse.class);
    }

    /**
     *This API is used to query the key list.
     * @param req DescribeCloudNativeAPIGatewaySecretKeyListRequest
     * @return DescribeCloudNativeAPIGatewaySecretKeyListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewaySecretKeyListResponse DescribeCloudNativeAPIGatewaySecretKeyList(DescribeCloudNativeAPIGatewaySecretKeyListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewaySecretKeyList", DescribeCloudNativeAPIGatewaySecretKeyListResponse.class);
    }

    /**
     *This API is used to query the plaintext value of a key. The plaintext value of a KMS key cannot be obtained.
[Consumer API Key Validity v1.0.7] The plaintext of a consumer ApiKey can be read only once: in this release, a newly created private System/AutoWithConsumer (including batch System) can be atomically consumed once by an authorized user. Custom, KMS, pre-upgrade existing keys, Public/SourceDeleted replicas, or keys that have already been displayed are rejected. If decryption fails, the Key is not consumed. If the response is lost, the opportunity is not restored. The response is still Result:string. Persistence, logging, and automatic retries are prohibited. Other types follow the original contract.
     * @param req DescribeCloudNativeAPIGatewaySecretKeyValueRequest
     * @return DescribeCloudNativeAPIGatewaySecretKeyValueResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudNativeAPIGatewaySecretKeyValueResponse DescribeCloudNativeAPIGatewaySecretKeyValue(DescribeCloudNativeAPIGatewaySecretKeyValueRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudNativeAPIGatewaySecretKeyValue", DescribeCloudNativeAPIGatewaySecretKeyValueResponse.class);
    }

    /**
     *This API is used to synchronously export audit records from the CLS topic corresponding to RuntimeEventLog. Log delivery must be enabled first. A single export can return up to 1000 records. You can choose csv (default) or json. Result.Content is the Base64-encoded file content, not a download link. When Truncated=true, more records may exist. Narrow the time range and export them separately.

This product is cngw, and its version is 2023-04-18. Configure common parameters and signatures according to TencentCloud API specifications. In API Explorer, select the target environment. The sample request body contains only business parameters, and the Chinese diagnostic sample assumes the common parameter Language=zh-CN. All business fields in the response are located in Response.Result, and Response.RequestId is the TencentCloud API request ID. An HTTP success does not mean Result.Success=true. The sample IDs, domain names, and authentication values are placeholders and must be replaced with actual values.
     * @param req ExportAIGWCustomGuardrailHitsRequest
     * @return ExportAIGWCustomGuardrailHitsResponse
     * @throws TencentCloudSDKException
     */
    public ExportAIGWCustomGuardrailHitsResponse ExportAIGWCustomGuardrailHits(ExportAIGWCustomGuardrailHitsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ExportAIGWCustomGuardrailHits", ExportAIGWCustomGuardrailHitsResponse.class);
    }

    /**
     *This API is used to modify a custom security service policy. It supports direction-based review, external authentication, review windows, and priorities. Starting from version 3.9.9, a maximum of 50 policies can be bound to each capability of each resource in total. PII is counted separately for logs and forwarding. Repeated binding of the same resource and policy does not occupy additional quota. If the limit is exceeded, LimitExceeded.LimitExceeded is returned.
     * @param req ModifyAIGWCustomGuardrailPolicyRequest
     * @return ModifyAIGWCustomGuardrailPolicyResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAIGWCustomGuardrailPolicyResponse ModifyAIGWCustomGuardrailPolicy(ModifyAIGWCustomGuardrailPolicyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAIGWCustomGuardrailPolicy", ModifyAIGWCustomGuardrailPolicyResponse.class);
    }

    /**
     *This API is used to enable, update, or disable an IP allowlist or blocklist for a specified model API. When enabling, you must provide the list type and IP address list. Each request overwrites the original configuration.
     * @param req ModifyAIGWLLMModelAPIIPRestrictionRequest
     * @return ModifyAIGWLLMModelAPIIPRestrictionResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAIGWLLMModelAPIIPRestrictionResponse ModifyAIGWLLMModelAPIIPRestriction(ModifyAIGWLLMModelAPIIPRestrictionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAIGWLLMModelAPIIPRestriction", ModifyAIGWLLMModelAPIIPRestrictionResponse.class);
    }

    /**
     *This API is used to modify an AI gateway model access group.
     * @param req ModifyAIGWMAGRequest
     * @return ModifyAIGWMAGResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAIGWMAGResponse ModifyAIGWMAG(ModifyAIGWMAGRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAIGWMAG", ModifyAIGWMAGResponse.class);
    }

    /**
     *This API is used to modify AI gateway quotas.
     * @param req ModifyCloudNativeAPIGatewayAIQuotaRequest
     * @return ModifyCloudNativeAPIGatewayAIQuotaResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayAIQuotaResponse ModifyCloudNativeAPIGatewayAIQuota(ModifyCloudNativeAPIGatewayAIQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayAIQuota", ModifyCloudNativeAPIGatewayAIQuotaResponse.class);
    }

    /**
     *This API is used to modify the AI service source of a cloud-native gateway.
     * @param req ModifyCloudNativeAPIGatewayAIServiceSourceRequest
     * @return ModifyCloudNativeAPIGatewayAIServiceSourceResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayAIServiceSourceResponse ModifyCloudNativeAPIGatewayAIServiceSource(ModifyCloudNativeAPIGatewayAIServiceSourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayAIServiceSource", ModifyCloudNativeAPIGatewayAIServiceSourceResponse.class);
    }

    /**
     *This API is used to modify an AI gateway consumer.
     * @param req ModifyCloudNativeAPIGatewayConsumerRequest
     * @return ModifyCloudNativeAPIGatewayConsumerResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayConsumerResponse ModifyCloudNativeAPIGatewayConsumer(ModifyCloudNativeAPIGatewayConsumerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayConsumer", ModifyCloudNativeAPIGatewayConsumerResponse.class);
    }

    /**
     *This API is used to modify a consumer group.
     * @param req ModifyCloudNativeAPIGatewayConsumerGroupRequest
     * @return ModifyCloudNativeAPIGatewayConsumerGroupResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayConsumerGroupResponse ModifyCloudNativeAPIGatewayConsumerGroup(ModifyCloudNativeAPIGatewayConsumerGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayConsumerGroup", ModifyCloudNativeAPIGatewayConsumerGroupResponse.class);
    }

    /**
     *This API is used to modify an LLM model API. AUTO intelligent routing can enable intelligent compression through ModelServiceRoute.AutoRouteConfig.CompressionEnabled, which requires the Chat scenario, gateway version 3.9.9 or later, and context compression capability. CompressionStatus and CompressionError are read-only query fields and are ignored when submitted. Sensitive information routing can reference enabled content security policies that cover this model API through SensitiveWordRoute.PolicyIds.
     * @param req ModifyCloudNativeAPIGatewayLLMModelAPIRequest
     * @return ModifyCloudNativeAPIGatewayLLMModelAPIResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayLLMModelAPIResponse ModifyCloudNativeAPIGatewayLLMModelAPI(ModifyCloudNativeAPIGatewayLLMModelAPIRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayLLMModelAPI", ModifyCloudNativeAPIGatewayLLMModelAPIResponse.class);
    }

    /**
     *This API is used to modify the unit price configuration of an LLM model.
     * @param req ModifyCloudNativeAPIGatewayLLMModelPriceRequest
     * @return ModifyCloudNativeAPIGatewayLLMModelPriceResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayLLMModelPriceResponse ModifyCloudNativeAPIGatewayLLMModelPrice(ModifyCloudNativeAPIGatewayLLMModelPriceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayLLMModelPrice", ModifyCloudNativeAPIGatewayLLMModelPriceResponse.class);
    }

    /**
     *This API is used to modify an LLM ModelService.
     * @param req ModifyCloudNativeAPIGatewayLLMModelServiceRequest
     * @return ModifyCloudNativeAPIGatewayLLMModelServiceResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayLLMModelServiceResponse ModifyCloudNativeAPIGatewayLLMModelService(ModifyCloudNativeAPIGatewayLLMModelServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayLLMModelService", ModifyCloudNativeAPIGatewayLLMModelServiceResponse.class);
    }

    /**
     *This API is used to obtain COS-related information before uploading a plugin.
     * @param req ModifyCloudNativeAPIGatewayMCPRouteRequest
     * @return ModifyCloudNativeAPIGatewayMCPRouteResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPRouteResponse ModifyCloudNativeAPIGatewayMCPRoute(ModifyCloudNativeAPIGatewayMCPRouteRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPRoute", ModifyCloudNativeAPIGatewayMCPRouteResponse.class);
    }

    /**
     *This API is used to obtain COS-related information before uploading a plugin.
     * @param req ModifyCloudNativeAPIGatewayMCPRouteStatusRequest
     * @return ModifyCloudNativeAPIGatewayMCPRouteStatusResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPRouteStatusResponse ModifyCloudNativeAPIGatewayMCPRouteStatus(ModifyCloudNativeAPIGatewayMCPRouteStatusRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPRouteStatus", ModifyCloudNativeAPIGatewayMCPRouteStatusResponse.class);
    }

    /**
     *This API is used to modify the MCP service configuration.
     * @param req ModifyCloudNativeAPIGatewayMCPServerRequest
     * @return ModifyCloudNativeAPIGatewayMCPServerResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPServerResponse ModifyCloudNativeAPIGatewayMCPServer(ModifyCloudNativeAPIGatewayMCPServerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPServer", ModifyCloudNativeAPIGatewayMCPServerResponse.class);
    }

    /**
     *This API is used to modify the MCP Server ACL.
     * @param req ModifyCloudNativeAPIGatewayMCPServerACLRequest
     * @return ModifyCloudNativeAPIGatewayMCPServerACLResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPServerACLResponse ModifyCloudNativeAPIGatewayMCPServerACL(ModifyCloudNativeAPIGatewayMCPServerACLRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPServerACL", ModifyCloudNativeAPIGatewayMCPServerACLResponse.class);
    }

    /**
     *This API is used to modify the authentication configuration of an MCP Server.
     * @param req ModifyCloudNativeAPIGatewayMCPServerAuthRequest
     * @return ModifyCloudNativeAPIGatewayMCPServerAuthResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPServerAuthResponse ModifyCloudNativeAPIGatewayMCPServerAuth(ModifyCloudNativeAPIGatewayMCPServerAuthRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPServerAuth", ModifyCloudNativeAPIGatewayMCPServerAuthResponse.class);
    }

    /**
     *This API is used to create an AI Gateway MCP Server.
     * @param req ModifyCloudNativeAPIGatewayMCPServerStatusRequest
     * @return ModifyCloudNativeAPIGatewayMCPServerStatusResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPServerStatusResponse ModifyCloudNativeAPIGatewayMCPServerStatus(ModifyCloudNativeAPIGatewayMCPServerStatusRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPServerStatus", ModifyCloudNativeAPIGatewayMCPServerStatusResponse.class);
    }

    /**
     *This API is used to modify an AI Gateway MCP Tool.
     * @param req ModifyCloudNativeAPIGatewayMCPToolRequest
     * @return ModifyCloudNativeAPIGatewayMCPToolResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPToolResponse ModifyCloudNativeAPIGatewayMCPTool(ModifyCloudNativeAPIGatewayMCPToolRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPTool", ModifyCloudNativeAPIGatewayMCPToolResponse.class);
    }

    /**
     *This API is used to modify the MCP Server Tool ACL.
     * @param req ModifyCloudNativeAPIGatewayMCPToolACLRequest
     * @return ModifyCloudNativeAPIGatewayMCPToolACLResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPToolACLResponse ModifyCloudNativeAPIGatewayMCPToolACL(ModifyCloudNativeAPIGatewayMCPToolACLRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPToolACL", ModifyCloudNativeAPIGatewayMCPToolACLResponse.class);
    }

    /**
     *This API is used to modify the online/offline status of an AI Gateway MCP Tool.
     * @param req ModifyCloudNativeAPIGatewayMCPToolStatusRequest
     * @return ModifyCloudNativeAPIGatewayMCPToolStatusResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewayMCPToolStatusResponse ModifyCloudNativeAPIGatewayMCPToolStatus(ModifyCloudNativeAPIGatewayMCPToolStatusRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewayMCPToolStatus", ModifyCloudNativeAPIGatewayMCPToolStatusResponse.class);
    }

    /**
     *This API is used to modify an AI gateway key.
     * @param req ModifyCloudNativeAPIGatewaySecretKeyRequest
     * @return ModifyCloudNativeAPIGatewaySecretKeyResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCloudNativeAPIGatewaySecretKeyResponse ModifyCloudNativeAPIGatewaySecretKey(ModifyCloudNativeAPIGatewaySecretKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCloudNativeAPIGatewaySecretKey", ModifyCloudNativeAPIGatewaySecretKeyResponse.class);
    }

    /**
     *This API is used to remove a consumer group authorization from a resource (model API / MCP Server).
     * @param req RemoveCloudNativeAPIGatewayConsumerGroupAuthRequest
     * @return RemoveCloudNativeAPIGatewayConsumerGroupAuthResponse
     * @throws TencentCloudSDKException
     */
    public RemoveCloudNativeAPIGatewayConsumerGroupAuthResponse RemoveCloudNativeAPIGatewayConsumerGroupAuth(RemoveCloudNativeAPIGatewayConsumerGroupAuthRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RemoveCloudNativeAPIGatewayConsumerGroupAuth", RemoveCloudNativeAPIGatewayConsumerGroupAuthResponse.class);
    }

    /**
     *This API is used to remove a consumer from a consumer group.
     * @param req RemoveCloudNativeAPIGatewayConsumerInGroupRequest
     * @return RemoveCloudNativeAPIGatewayConsumerInGroupResponse
     * @throws TencentCloudSDKException
     */
    public RemoveCloudNativeAPIGatewayConsumerInGroupResponse RemoveCloudNativeAPIGatewayConsumerInGroup(RemoveCloudNativeAPIGatewayConsumerInGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RemoveCloudNativeAPIGatewayConsumerInGroup", RemoveCloudNativeAPIGatewayConsumerInGroupResponse.class);
    }

    /**
     *This API is used to modify a cloud-native intelligent gateway MCP Tool.
     * @param req RollbackCloudNativeAPIGatewayMCPToolVersionRequest
     * @return RollbackCloudNativeAPIGatewayMCPToolVersionResponse
     * @throws TencentCloudSDKException
     */
    public RollbackCloudNativeAPIGatewayMCPToolVersionResponse RollbackCloudNativeAPIGatewayMCPToolVersion(RollbackCloudNativeAPIGatewayMCPToolVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RollbackCloudNativeAPIGatewayMCPToolVersion", RollbackCloudNativeAPIGatewayMCPToolVersionResponse.class);
    }

    /**
     *This API is used to unbind a key.
     * @param req UnbindCloudNativeAPIGatewaySecretKeyRequest
     * @return UnbindCloudNativeAPIGatewaySecretKeyResponse
     * @throws TencentCloudSDKException
     */
    public UnbindCloudNativeAPIGatewaySecretKeyResponse UnbindCloudNativeAPIGatewaySecretKey(UnbindCloudNativeAPIGatewaySecretKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UnbindCloudNativeAPIGatewaySecretKey", UnbindCloudNativeAPIGatewaySecretKeyResponse.class);
    }

    /**
     *This API is used to import MCP Tools parsed from OpenAPI files in batches.
     * @param req UpdateCloudNativeAPIGatewayMCPToolsRequest
     * @return UpdateCloudNativeAPIGatewayMCPToolsResponse
     * @throws TencentCloudSDKException
     */
    public UpdateCloudNativeAPIGatewayMCPToolsResponse UpdateCloudNativeAPIGatewayMCPTools(UpdateCloudNativeAPIGatewayMCPToolsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateCloudNativeAPIGatewayMCPTools", UpdateCloudNativeAPIGatewayMCPToolsResponse.class);
    }

}
