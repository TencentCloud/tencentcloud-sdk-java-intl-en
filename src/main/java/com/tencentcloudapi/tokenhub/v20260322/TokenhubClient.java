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
package com.tencentcloudapi.tokenhub.v20260322;

import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.AbstractClient;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.JsonResponseModel;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.tokenhub.v20260322.models.*;

public class TokenhubClient extends AbstractClient{
    private static String endpoint = "tokenhub.intl.tencentcloudapi.com";
    private static String service = "tokenhub";
    private static String version = "2026-03-22";

    public TokenhubClient(Credential credential, String region) {
        this(credential, region, new ClientProfile());
    }

    public TokenhubClient(Credential credential, String region, ClientProfile profile) {
        super(TokenhubClient.endpoint, TokenhubClient.version, credential, region, profile);
    }

    /**
     *Create an API key.

Create an API key. The API Key ID will be returned upon success. Specify the platform type, binding method, and initial status.
     * @param req CreateApiKeyRequest
     * @return CreateApiKeyResponse
     * @throws TencentCloudSDKException
     */
    public CreateApiKeyResponse CreateApiKey(CreateApiKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateApiKey", CreateApiKeyResponse.class);
    }

    /**
     *This API is used to create a termbase. A single user can create up to 50 termbases by default.

Create a new translation termbase in this application to map terms from a custom source language to a target language. Return the termbase ID upon success. You can use this ID to carry out other management operations on terminology entries.
     * @param req CreateGlossaryRequest
     * @return CreateGlossaryResponse
     * @throws TencentCloudSDKException
     */
    public CreateGlossaryResponse CreateGlossary(CreateGlossaryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateGlossary", CreateGlossaryResponse.class);
    }

    /**
     *Batch create terminology entries.

Batch create terminology entries in a specified termbase. Up to 100 entries can be created at a time.
A termbase can contain up to 10,000 term pairs by default.
     * @param req CreateGlossaryEntriesRequest
     * @return CreateGlossaryEntriesResponse
     * @throws TencentCloudSDKException
     */
    public CreateGlossaryEntriesResponse CreateGlossaryEntries(CreateGlossaryEntriesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateGlossaryEntries", CreateGlossaryEntriesResponse.class);
    }

    /**
     *This API is used to create TokenPlan API keys in batches.

Import a name prefix and quantity to automatically generate names in the `{Api Key Name}-{serial number}` format (for example, aaa-1, aaa-2). Duplicate names are allowed. Partial success is supported for up to 100 entries.
     * @param req CreateTokenPlanApiKeysRequest
     * @return CreateTokenPlanApiKeysResponse
     * @throws TencentCloudSDKException
     */
    public CreateTokenPlanApiKeysResponse CreateTokenPlanApiKeys(CreateTokenPlanApiKeysRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateTokenPlanApiKeys", CreateTokenPlanApiKeysResponse.class);
    }

    /**
     *Purchase a package (reactivating an expired package renewal is also implemented through this API, and the expired package teamId is required. Note: after the renewal is successful, the total cycle count (TotalCycles) of the package will include historical cycles. The actual effective cycle of the package is based on the effective time (StartTime) and expiration time (ExpireTime)).

Initiate an order for a TokenPlan package and complete payment. Return the order ID and associated sub-orders and resource information upon success.
     * @param req CreateTokenPlanTeamOrderAndBuyRequest
     * @return CreateTokenPlanTeamOrderAndBuyResponse
     * @throws TencentCloudSDKException
     */
    public CreateTokenPlanTeamOrderAndBuyResponse CreateTokenPlanTeamOrderAndBuy(CreateTokenPlanTeamOrderAndBuyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateTokenPlanTeamOrderAndBuy", CreateTokenPlanTeamOrderAndBuyResponse.class);
    }

    /**
     *Delete the specified API key and clean up associated model binding relationships.
     * @param req DeleteApiKeyRequest
     * @return DeleteApiKeyResponse
     * @throws TencentCloudSDKException
     */
    public DeleteApiKeyResponse DeleteApiKey(DeleteApiKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteApiKey", DeleteApiKeyResponse.class);
    }

    /**
     *This API is used to delete an inference service.

This API is used to delete a specified reasoning server endpoint. This operation is irreversible. After calling the API, if the corresponding endpoint cannot be queried through the DescribeEndpoint API, it indicates successful deletion.
     * @param req DeleteEndpointRequest
     * @return DeleteEndpointResponse
     * @throws TencentCloudSDKException
     */
    public DeleteEndpointResponse DeleteEndpoint(DeleteEndpointRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteEndpoint", DeleteEndpointResponse.class);
    }

    /**
     *Delete a termbase.

Deletes a specified Termbase and all its terminology entries. The deletion is idempotent and returns success for a non-existing Termbase. After calling the API, if the corresponding Termbase cannot be queried through the DescribeGlossaries API, it indicates successful deletion.
     * @param req DeleteGlossaryRequest
     * @return DeleteGlossaryResponse
     * @throws TencentCloudSDKException
     */
    public DeleteGlossaryResponse DeleteGlossary(DeleteGlossaryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteGlossary", DeleteGlossaryResponse.class);
    }

    /**
     *Delete terminology entries in batches.

Delete terminology entries in batches under a specified termbase. Delete up to 200 entries at a time. If the termbase does not exist or is not within this application, a ResourceNotFound error is returned.
     * @param req DeleteGlossaryEntriesRequest
     * @return DeleteGlossaryEntriesResponse
     * @throws TencentCloudSDKException
     */
    public DeleteGlossaryEntriesResponse DeleteGlossaryEntries(DeleteGlossaryEntriesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteGlossaryEntries", DeleteGlossaryEntriesResponse.class);
    }

    /**
     *Delete the TokenPlan API key.

Simultaneously delete the limit center sub-limit package and notify the Notification Gateway to purge cache.
     * @param req DeleteTokenPlanApiKeyRequest
     * @return DeleteTokenPlanApiKeyResponse
     * @throws TencentCloudSDKException
     */
    public DeleteTokenPlanApiKeyResponse DeleteTokenPlanApiKey(DeleteTokenPlanApiKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteTokenPlanApiKey", DeleteTokenPlanApiKeyResponse.class);
    }

    /**
     *This API is used to query the details of an API key by API Key ID or key value and return the plaintext key. You need to import at least one of ApiKeyId and ApiKey, preferentially use ApiKeyId.
     * @param req DescribeApiKeyRequest
     * @return DescribeApiKeyResponse
     * @throws TencentCloudSDKException
     */
    public DescribeApiKeyResponse DescribeApiKey(DescribeApiKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeApiKey", DescribeApiKeyResponse.class);
    }

    /**
     *Query the API key list.

This API is used to check the current user's API key list with masking display of key values. Pagination, filtering, and sorting are supported.
     * @param req DescribeApiKeyListRequest
     * @return DescribeApiKeyListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeApiKeyListResponse DescribeApiKeyList(DescribeApiKeyListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeApiKeyList", DescribeApiKeyListResponse.class);
    }

    /**
     *Query inference service details.

This API is used to query detailed information of an inference service by its ID, including billing information, free quota, and API call address.
     * @param req DescribeEndpointRequest
     * @return DescribeEndpointResponse
     * @throws TencentCloudSDKException
     */
    public DescribeEndpointResponse DescribeEndpoint(DescribeEndpointRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeEndpoint", DescribeEndpointResponse.class);
    }

    /**
     *Query the terminology repository list.

Query the termbase list under this application. Pagination, filtering, and sorting are supported.
     * @param req DescribeGlossariesRequest
     * @return DescribeGlossariesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeGlossariesResponse DescribeGlossaries(DescribeGlossariesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeGlossaries", DescribeGlossariesResponse.class);
    }

    /**
     *Query the terminology entry list.

Query specified terminology entries in a termbase. Pagination is supported.
     * @param req DescribeGlossaryEntriesRequest
     * @return DescribeGlossaryEntriesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeGlossaryEntriesResponse DescribeGlossaryEntries(DescribeGlossaryEntriesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeGlossaryEntries", DescribeGlossaryEntriesResponse.class);
    }

    /**
     *Queries the model capability list.

This API is used to query the ability list of all models or a specified model with pagination.
     * @param req DescribeModelCapabilityListRequest
     * @return DescribeModelCapabilityListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeModelCapabilityListResponse DescribeModelCapabilityList(DescribeModelCapabilityListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeModelCapabilityList", DescribeModelCapabilityListResponse.class);
    }

    /**
     *This API is used to query the model access point list.

Display an overview of access points for all online text type models based on the model, support conditional filtering by status, billing mode, and Create Source, and use Offset/Limit for pagination.
     * @param req DescribeModelEndpointListRequest
     * @return DescribeModelEndpointListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeModelEndpointListResponse DescribeModelEndpointList(DescribeModelEndpointListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeModelEndpointList", DescribeModelEndpointListResponse.class);
    }

    /**
     *Queries the model list.

Support filtering by model ID, model name, and other conditions, with pagination and sorting.
     * @param req DescribeModelListRequest
     * @return DescribeModelListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeModelListResponse DescribeModelList(DescribeModelListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeModelList", DescribeModelListResponse.class);
    }

    /**
     *Query the TPM and QPM quota upper limits of a specified model.
     * @param req DescribeModelQuotaRequest
     * @return DescribeModelQuotaResponse
     * @throws TencentCloudSDKException
     */
    public DescribeModelQuotaResponse DescribeModelQuota(DescribeModelQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeModelQuota", DescribeModelQuotaResponse.class);
    }

    /**
     *Query the TokenPlan package details.

Return the package basic info and the remaining quota of the package.
     * @param req DescribeTokenPlanRequest
     * @return DescribeTokenPlanResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTokenPlanResponse DescribeTokenPlan(DescribeTokenPlanRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTokenPlan", DescribeTokenPlanResponse.class);
    }

    /**
     *Query TokenPlan APIKey details.

Return the complete APIKey information (including the plaintext key) and the remaining quota of the sub-quota package.
     * @param req DescribeTokenPlanApiKeyRequest
     * @return DescribeTokenPlanApiKeyResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTokenPlanApiKeyResponse DescribeTokenPlanApiKey(DescribeTokenPlanApiKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTokenPlanApiKey", DescribeTokenPlanApiKeyResponse.class);
    }

    /**
     *Query the list of Token Plan API keys.

Returns the API key list under a specified package. Keys are masked. Root accounts can view all keys, while sub-accounts can only view keys created by themselves.
     * @param req DescribeTokenPlanApiKeyListRequest
     * @return DescribeTokenPlanApiKeyListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTokenPlanApiKeyListResponse DescribeTokenPlanApiKeyList(DescribeTokenPlanApiKeyListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTokenPlanApiKeyList", DescribeTokenPlanApiKeyListResponse.class);
    }

    /**
     *Query the TokenPlan APIKey (plaintext).

Return the plaintext key value of the designated APIKey. Keep it safe.
     * @param req DescribeTokenPlanApiKeySecretRequest
     * @return DescribeTokenPlanApiKeySecretResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTokenPlanApiKeySecretResponse DescribeTokenPlanApiKeySecret(DescribeTokenPlanApiKeySecretRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTokenPlanApiKeySecret", DescribeTokenPlanApiKeySecretResponse.class);
    }

    /**
     *Query the API call details of TokenPlan APIKey.

This API is used to query call details under a package from CLS log service, filter by team_id, and support cursor-based pagination.
     * @param req DescribeTokenPlanApiKeyUsageDetailRequest
     * @return DescribeTokenPlanApiKeyUsageDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTokenPlanApiKeyUsageDetailResponse DescribeTokenPlanApiKeyUsageDetail(DescribeTokenPlanApiKeyUsageDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTokenPlanApiKeyUsageDetail", DescribeTokenPlanApiKeyUsageDetailResponse.class);
    }

    /**
     *Query the list of TokenPlan package options.

Supports pagination, filtering, and sorting. Root accounts can view all packages, while sub-accounts can only view packages created by themselves. Returned results include the main limit package details associated with each package in the limit center.
     * @param req DescribeTokenPlanListRequest
     * @return DescribeTokenPlanListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTokenPlanListResponse DescribeTokenPlanList(DescribeTokenPlanListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTokenPlanList", DescribeTokenPlanListResponse.class);
    }

    /**
     *Query the details of a personal edition plan.

Queries the status, limit, and renewal information of the personal edition Token Plan package for a specified product type.
     * @param req DescribeTokenPlanPersonalPackageRequest
     * @return DescribeTokenPlanPersonalPackageResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTokenPlanPersonalPackageResponse DescribeTokenPlanPersonalPackage(DescribeTokenPlanPersonalPackageRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTokenPlanPersonalPackage", DescribeTokenPlanPersonalPackageResponse.class);
    }

    /**
     *Query the usage ranking list.

Metric type
- `tokens` (default): Token usage statistics. Supports Dimension = apikey / endpoint / model.
Returned metrics: TotalToken (total) / InputTotalToken (input) / OutputTotalToken (output) / CacheTotalToken (read cache).
- `search`: Online search usage statistics. Supports Dimension = apikey / endpoint / model.
Returns metrics: SearchRequestCount (search request count) / SearchCount (search engine call count).
- `apikey_usage`: APIKey anchored usage statistics (unfolded by model or access point under an APIKey). Supports Dimension = endpoint / model.
Returned metrics: TotalToken (total tokens) / InputTotalToken (input tokens) / OutputTotalToken (output tokens) / CacheTotalToken (read cache) / RequestCount (request count) / SuccessCount (number of successes).

content
-The MetricType field is used to switch metric families, and the response echoes back MetricType and MetricKeys.
-TotalStats: The aggregated value of all objects within the time window.
-PageStats: The aggregated value of the entire segment of objects on the current page.
- TopList: A list of objects sorted by MetricKeys[0] in descending order, including the aggregated value for the entire period and the curve at each time point.
     * @param req DescribeUsageRankListRequest
     * @return DescribeUsageRankListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeUsageRankListResponse DescribeUsageRankList(DescribeUsageRankListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeUsageRankList", DescribeUsageRankListResponse.class);
    }

    /**
     *Update API key binding.

Update the binding relationship and binding type of an API key. When BindType is all, Bindings must be empty. When BindType includes custom, Bindings is the bound list.
     * @param req ModifyApiKeyBindingsRequest
     * @return ModifyApiKeyBindingsResponse
     * @throws TencentCloudSDKException
     */
    public ModifyApiKeyBindingsResponse ModifyApiKeyBindings(ModifyApiKeyBindingsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyApiKeyBindings", ModifyApiKeyBindingsResponse.class);
    }

    /**
     *Update API key information.

This API is used to update the remark information, IP allowlist, and Token quota of an API key. To modify the quota, the QuotaDesired parameter is recommended. If all optional parameters are not passed, no modification is made.
     * @param req ModifyApiKeyInfoRequest
     * @return ModifyApiKeyInfoResponse
     * @throws TencentCloudSDKException
     */
    public ModifyApiKeyInfoResponse ModifyApiKeyInfo(ModifyApiKeyInfoRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyApiKeyInfo", ModifyApiKeyInfoResponse.class);
    }

    /**
     *Update the enable or disable status of an API key.
     * @param req ModifyApiKeyStatusRequest
     * @return ModifyApiKeyStatusResponse
     * @throws TencentCloudSDKException
     */
    public ModifyApiKeyStatusResponse ModifyApiKeyStatus(ModifyApiKeyStatusRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyApiKeyStatus", ModifyApiKeyStatusResponse.class);
    }

    /**
     *Batch modify terminology entries.

Batch modify terminology entries in a specified termbase. Up to 200 entries can be modified at a time.
     * @param req ModifyGlossaryEntriesRequest
     * @return ModifyGlossaryEntriesResponse
     * @throws TencentCloudSDKException
     */
    public ModifyGlossaryEntriesResponse ModifyGlossaryEntries(ModifyGlossaryEntriesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyGlossaryEntries", ModifyGlossaryEntriesResponse.class);
    }

    /**
     *Modify the TokenPlan APIKey configuration (gateway focus field).

After modification, automatically notify the gateway to update the cache and sync the limit center.
     * @param req ModifyTokenPlanApiKeyRequest
     * @return ModifyTokenPlanApiKeyResponse
     * @throws TencentCloudSDKException
     */
    public ModifyTokenPlanApiKeyResponse ModifyTokenPlanApiKey(ModifyTokenPlanApiKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyTokenPlanApiKey", ModifyTokenPlanApiKeyResponse.class);
    }

    /**
     *Reset the TokenPlan APIKey.

Regenerate the key value. The key version increments and the old key expires immediately. The API Key ID remains unchanged. After resetting, the new key can be queried through DescribeTokenPlanApiKeySecret.
     * @param req ModifyTokenPlanApiKeySecretRequest
     * @return ModifyTokenPlanApiKeySecretResponse
     * @throws TencentCloudSDKException
     */
    public ModifyTokenPlanApiKeySecretResponse ModifyTokenPlanApiKeySecret(ModifyTokenPlanApiKeySecretRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyTokenPlanApiKeySecret", ModifyTokenPlanApiKeySecretResponse.class);
    }

    /**
     *Renew a package.

Initiate a renewal order for an existing Token Plan package and complete payment. Return the order ID and associated sub-orders and resource information upon success.
     * @param req RenewTokenPlanTeamOrderRequest
     * @return RenewTokenPlanTeamOrderResponse
     * @throws TencentCloudSDKException
     */
    public RenewTokenPlanTeamOrderResponse RenewTokenPlanTeamOrder(RenewTokenPlanTeamOrderRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RenewTokenPlanTeamOrder", RenewTokenPlanTeamOrderResponse.class);
    }

    /**
     *Upgrade the package.

Initiate an upgrade order for an existing Token Plan package and complete payment to expand point or token limits. Return the order ID and associated sub-orders and resource information upon success. The new limit must be greater than the current limit.
     * @param req UpgradeTokenPlanTeamOrderRequest
     * @return UpgradeTokenPlanTeamOrderResponse
     * @throws TencentCloudSDKException
     */
    public UpgradeTokenPlanTeamOrderResponse UpgradeTokenPlanTeamOrder(UpgradeTokenPlanTeamOrderRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpgradeTokenPlanTeamOrder", UpgradeTokenPlanTeamOrderResponse.class);
    }

}
