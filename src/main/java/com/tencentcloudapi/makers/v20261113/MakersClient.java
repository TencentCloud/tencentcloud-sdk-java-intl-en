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
package com.tencentcloudapi.makers.v20261113;

import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.AbstractClient;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.JsonResponseModel;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.makers.v20261113.models.*;

public class MakersClient extends AbstractClient{
    private static String endpoint = "makers.intl.tencentcloudapi.com";
    private static String service = "makers";
    private static String version = "2026-11-13";

    public MakersClient(Credential credential, String region) {
        this(credential, region, new ClientProfile());
    }

    public MakersClient(Credential credential, String region, ClientProfile profile) {
        super(MakersClient.endpoint, MakersClient.version, credential, region, profile);
    }

    /**
     *This API is used to bind a READY database to a project in the same site. In the next deployment, {Alias}_URL, {Alias}_PUBLISHABLE_KEY, and {Alias}_SECRET_KEY are injected by alias. The default alias is MY_PG.
     * @param req BindDatabaseRequest
     * @return BindDatabaseResponse
     * @throws TencentCloudSDKException
     */
    public BindDatabaseResponse BindDatabase(BindDatabaseRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BindDatabase", BindDatabaseResponse.class);
    }

    /**
     *This API is used to bind the new KV namespaces under the current account and site to live projects in the same site by variable name. Old KV namespaces are not accepted. No business fields are returned upon success.
     * @param req BindKVNamespaceToProjectRequest
     * @return BindKVNamespaceToProjectResponse
     * @throws TencentCloudSDKException
     */
    public BindKVNamespaceToProjectResponse BindKVNamespaceToProject(BindKVNamespaceToProjectRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BindKVNamespaceToProject", BindKVNamespaceToProjectResponse.class);
    }

    /**
     *This API is used to ban or unban projects and domains under the specified site of the current account. Status supports Ban or Normal.
     * @param req BlockProjectRequest
     * @return BlockProjectResponse
     * @throws TencentCloudSDKException
     */
    public BlockProjectResponse BlockProject(BlockProjectRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BlockProject", BlockProjectResponse.class);
    }

    /**
     *This API is used to cancel a deployment in the Pending or Process state.
     * @param req CancelDeploymentRequest
     * @return CancelDeploymentResponse
     * @throws TencentCloudSDKException
     */
    public CancelDeploymentResponse CancelDeployment(CancelDeploymentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CancelDeployment", CancelDeploymentResponse.class);
    }

    /**
     *This API is used to create a platform-managed PostgreSQL database. It is synchronous, and Status is READY when successful. Use DatabaseRegion for the database region instead of the common Region parameter. You can optionally bind it to a project after it is ready.
     * @param req CreateDatabaseRequest
     * @return CreateDatabaseResponse
     * @throws TencentCloudSDKException
     */
    public CreateDatabaseResponse CreateDatabase(CreateDatabaseRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateDatabase", CreateDatabaseResponse.class);
    }

    /**
     *This API is used to create a deployment. When uploading an artifact, pass Upload for ViaMeta and Provider, and pass the path of the uploaded object for TempBucketPath.
     * @param req CreateDeploymentRequest
     * @return CreateDeploymentResponse
     * @throws TencentCloudSDKException
     */
    public CreateDeploymentResponse CreateDeployment(CreateDeploymentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateDeployment", CreateDeploymentResponse.class);
    }

    /**
     *This API is used to create a custom environment (`Custom` type) for a project. You can specify the environment identifier `Slug`, the associated Git branch, the auto-deployment switch, and environment-specific environment variables. The number of custom environments is limited by the site plan, and the free plan does not support them. Branch rules cannot overlap with those of other environments in the project.
     * @param req CreateEnvironmentRequest
     * @return CreateEnvironmentResponse
     * @throws TencentCloudSDKException
     */
    public CreateEnvironmentResponse CreateEnvironment(CreateEnvironmentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateEnvironment", CreateEnvironmentResponse.class);
    }

    /**
     *This API is used to create an event subscription under a site. Notifications are pushed through the specified notification method when events such as project deployment, project changes, and domain changes occur. Only one subscription can be created for each notification method per site. For the Webhook method, a push URL is required. During push, the WebhookToken is used by the receiver to verify the source, and it is automatically generated if not specified.
     * @param req CreateEventSubscriptionsRequest
     * @return CreateEventSubscriptionsResponse
     * @throws TencentCloudSDKException
     */
    public CreateEventSubscriptionsResponse CreateEventSubscriptions(CreateEventSubscriptionsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateEventSubscriptions", CreateEventSubscriptionsResponse.class);
    }

    /**
     *This API is used to create a new KV namespace in an explicitly specified site and return its NamespaceId. NamespaceId cannot be passed in during creation.
     * @param req CreateKVNamespaceRequest
     * @return CreateKVNamespaceResponse
     * @throws TencentCloudSDKException
     */
    public CreateKVNamespaceResponse CreateKVNamespace(CreateKVNamespaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateKVNamespace", CreateKVNamespaceResponse.class);
    }

    /**
     *This API is used to create a project. When uploading artifacts, pass `Upload` for `Provider` and `Custom` for `Channel`.
     * @param req CreateProjectRequest
     * @return CreateProjectResponse
     * @throws TencentCloudSDKException
     */
    public CreateProjectResponse CreateProject(CreateProjectRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateProject", CreateProjectResponse.class);
    }

    /**
     *This API is used to issue a sub-API token for a tenant (Type is tenant). A sub-token can only access projects with the same TenantId. A tenant can have only one sub-token. Issuing it again renews the same token with the new Expired value and returns the same token. You can delete it by TenantId using the DeleteTokens API.
     * @param req CreateTenantTokenRequest
     * @return CreateTenantTokenResponse
     * @throws TencentCloudSDKException
     */
    public CreateTenantTokenResponse CreateTenantToken(CreateTenantTokenRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateTenantToken", CreateTenantTokenResponse.class);
    }

    /**
     *Bind a custom domain name to a specified environment of a project.
     * @param req CreateZoneCustomDomainRequest
     * @return CreateZoneCustomDomainResponse
     * @throws TencentCloudSDKException
     */
    public CreateZoneCustomDomainResponse CreateZoneCustomDomain(CreateZoneCustomDomainRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateZoneCustomDomain", CreateZoneCustomDomainResponse.class);
    }

    /**
     *This API is used to delete a platform-managed PostgreSQL database. If the database is already in the DELETED state, the API returns success directly. If the database is in the MIGRATING state, the API rejects the request.
     * @param req DeleteDatabaseRequest
     * @return DeleteDatabaseResponse
     * @throws TencentCloudSDKException
     */
    public DeleteDatabaseResponse DeleteDatabase(DeleteDatabaseRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteDatabase", DeleteDatabaseResponse.class);
    }

    /**
     *This API is used to delete a custom environment of a project. Built-in environments (`Production` and `Preview`) cannot be deleted. After deletion, the deployment records under the environment are moved to the `Preview` environment. Environment variables that apply only to the environment are deleted, and for variables shared by multiple environments, only the scope of the environment is removed.
     * @param req DeleteEnvironmentRequest
     * @return DeleteEnvironmentResponse
     * @throws TencentCloudSDKException
     */
    public DeleteEnvironmentResponse DeleteEnvironment(DeleteEnvironmentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteEnvironment", DeleteEnvironmentResponse.class);
    }

    /**
     *This API is used to delete event subscriptions under a site in batches, with a maximum of 100 per request. Duplicate IDs are automatically deduplicated. If any subscription does not exist or does not belong to the site, the entire batch is not deleted and an error is returned.
     * @param req DeleteEventSubscriptionsRequest
     * @return DeleteEventSubscriptionsResponse
     * @throws TencentCloudSDKException
     */
    public DeleteEventSubscriptionsResponse DeleteEventSubscriptions(DeleteEventSubscriptionsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteEventSubscriptions", DeleteEventSubscriptionsResponse.class);
    }

    /**
     *This API is used to delete a new KV namespace that is not bound to any project in the specified site. If the namespace is still bound to any project, `ResourceInUse.KVNamespaceBound` is returned, and all bindings must be removed first. The `Force` parameter is not supported, and cascading unbinding is not performed. If the namespace does not exist, an error is returned instead of treating the deletion as successful. No business fields are returned upon success.
     * @param req DeleteKVNamespaceRequest
     * @return DeleteKVNamespaceResponse
     * @throws TencentCloudSDKException
     */
    public DeleteKVNamespaceResponse DeleteKVNamespace(DeleteKVNamespaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteKVNamespace", DeleteKVNamespaceResponse.class);
    }

    /**
     *This API is used to delete a single record by its full key name. No business fields are returned upon success. If the key is confirmed to not exist, the deletion is also considered successful. If the namespace does not exist, you do not have the required permissions, or a service error occurs, the deletion is not considered successful.
     * @param req DeleteKVRecordRequest
     * @return DeleteKVRecordResponse
     * @throws TencentCloudSDKException
     */
    public DeleteKVRecordResponse DeleteKVRecord(DeleteKVRecordRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteKVRecord", DeleteKVRecordResponse.class);
    }

    /**
     *This API is used to delete the platform request middleware.
     * @param req DeletePlatformMiddlewareRequest
     * @return DeletePlatformMiddlewareResponse
     * @throws TencentCloudSDKException
     */
    public DeletePlatformMiddlewareResponse DeletePlatformMiddleware(DeletePlatformMiddlewareRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeletePlatformMiddleware", DeletePlatformMiddlewareResponse.class);
    }

    /**
     *Delete a project. In-progress builds prevent deletion.
     * @param req DeleteProjectRequest
     * @return DeleteProjectResponse
     * @throws TencentCloudSDKException
     */
    public DeleteProjectResponse DeleteProject(DeleteProjectRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteProject", DeleteProjectResponse.class);
    }

    /**
     *Unbind a custom domain name from a project by domain name.
     * @param req DeleteProjectCustomDomainsRequest
     * @return DeleteProjectCustomDomainsResponse
     * @throws TencentCloudSDKException
     */
    public DeleteProjectCustomDomainsResponse DeleteProjectCustomDomains(DeleteProjectCustomDomainsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteProjectCustomDomains", DeleteProjectCustomDomainsResponse.class);
    }

    /**
     *Delete environment variables by EnvVars. Match by Id or Key. Value is required but not used for matching. You can pass any value.
     * @param req DeleteProjectEnvsRequest
     * @return DeleteProjectEnvsResponse
     * @throws TencentCloudSDKException
     */
    public DeleteProjectEnvsResponse DeleteProjectEnvs(DeleteProjectEnvsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteProjectEnvs", DeleteProjectEnvsResponse.class);
    }

    /**
     *This API is used to delete an API token by TokenId, or invalidate all sub-tokens under a tenant by TenantId. At least one of TokenIds and TenantId must be passed. If no matching token is found, FailedOperation is returned.
     * @param req DeleteTokensRequest
     * @return DeleteTokensResponse
     * @throws TencentCloudSDKException
     */
    public DeleteTokensResponse DeleteTokens(DeleteTokensRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteTokens", DeleteTokensResponse.class);
    }

    /**
     *This API is used to query site-level Agent invocations, model invocations, error rate, average latency, Token consumption KPI overview, time series charts, and paginated details by project.
     * @param req DescribeAgentMetricsByZoneRequest
     * @return DescribeAgentMetricsByZoneResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAgentMetricsByZoneResponse DescribeAgentMetricsByZone(DescribeAgentMetricsByZoneRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAgentMetricsByZone", DescribeAgentMetricsByZoneResponse.class);
    }

    /**
     *This API is used to query the read/write request count, upstream/downstream traffic time series, and storage capacity snapshot curves of Blobs under a site or a specified project.
     * @param req DescribeBlobStatsRequest
     * @return DescribeBlobStatsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBlobStatsResponse DescribeBlobStats(DescribeBlobStatsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBlobStats", DescribeBlobStatsResponse.class);
    }

    /**
     *This API is used to query the invocation count, execution duration, memory usage, resource usage, status code distribution, error rate, and Top path time series data of cloud functions or agents.
     * @param req DescribeCloudFunctionMetricsRequest
     * @return DescribeCloudFunctionMetricsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudFunctionMetricsResponse DescribeCloudFunctionMetrics(DescribeCloudFunctionMetricsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudFunctionMetrics", DescribeCloudFunctionMetricsResponse.class);
    }

    /**
     *This API is used to query the total number of cloud function or Agent requests for each project under a site within a specified time range, and return up to 1,000 projects in descending order by request count.
     * @param req DescribeCloudFunctionProjectRequestCountRequest
     * @return DescribeCloudFunctionProjectRequestCountResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudFunctionProjectRequestCountResponse DescribeCloudFunctionProjectRequestCount(DescribeCloudFunctionProjectRequestCountRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudFunctionProjectRequestCount", DescribeCloudFunctionProjectRequestCountResponse.class);
    }

    /**
     *Get the COS bucket, region, target path, and temporary key for uploading artifacts.
     * @param req DescribeCosTempTokenRequest
     * @return DescribeCosTempTokenResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCosTempTokenResponse DescribeCosTempToken(DescribeCosTempTokenRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCosTempToken", DescribeCosTempTokenResponse.class);
    }

    /**
     *This API is used to list the projects bound to a database in descending order by binding time.
     * @param req DescribeDatabaseBindingsRequest
     * @return DescribeDatabaseBindingsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDatabaseBindingsResponse DescribeDatabaseBindings(DescribeDatabaseBindingsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDatabaseBindings", DescribeDatabaseBindingsResponse.class);
    }

    /**
     *This API is used to query a single platform-managed PostgreSQL. If it does not exist or does not belong to the current account, InvalidParameter is returned.
     * @param req DescribeDatabaseDetailRequest
     * @return DescribeDatabaseDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDatabaseDetailResponse DescribeDatabaseDetail(DescribeDatabaseDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDatabaseDetail", DescribeDatabaseDetailResponse.class);
    }

    /**
     *This API is used to list tables and views under the public schema. The database must be in the READY state.
     * @param req DescribeDatabaseObjectsRequest
     * @return DescribeDatabaseObjectsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDatabaseObjectsResponse DescribeDatabaseObjects(DescribeDatabaseObjectsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDatabaseObjects", DescribeDatabaseObjectsResponse.class);
    }

    /**
     *This API is used to query the account database quota. Used counts the undeleted databases by AppId. Limit is determined by the input parameter Plan, and defaults to plan-free.
     * @param req DescribeDatabaseQuotaRequest
     * @return DescribeDatabaseQuotaResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDatabaseQuotaResponse DescribeDatabaseQuota(DescribeDatabaseQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDatabaseQuota", DescribeDatabaseQuotaResponse.class);
    }

    /**
     *This API is used to list the undeleted databases under the specified AppId in descending order by creation time. If PageSize is not specified, all databases are returned.
     * @param req DescribeDatabasesRequest
     * @return DescribeDatabasesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDatabasesResponse DescribeDatabases(DescribeDatabasesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDatabases", DescribeDatabasesResponse.class);
    }

    /**
     *Return the access address of the build log.
     * @param req DescribeDeploymentLogRequest
     * @return DescribeDeploymentLogResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDeploymentLogResponse DescribeDeploymentLog(DescribeDeploymentLogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDeploymentLog", DescribeDeploymentLogResponse.class);
    }

    /**
     *Query deployment records of a project.
     * @param req DescribeDeploymentsRequest
     * @return DescribeDeploymentsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDeploymentsResponse DescribeDeployments(DescribeDeploymentsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDeployments", DescribeDeploymentsResponse.class);
    }

    /**
     *Query environments in a project, including built-in Production, Preview, and custom environments.
     * @param req DescribeEnvironmentsRequest
     * @return DescribeEnvironmentsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeEnvironmentsResponse DescribeEnvironments(DescribeEnvironmentsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeEnvironments", DescribeEnvironmentsResponse.class);
    }

    /**
     *This API is used to query event subscriptions under a site with pagination. It supports filtering by project, event type, notification method, and enablement status, and returns results in ascending order by subscription ID.
     * @param req DescribeEventSubscriptionsRequest
     * @return DescribeEventSubscriptionsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeEventSubscriptionsResponse DescribeEventSubscriptions(DescribeEventSubscriptionsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeEventSubscriptions", DescribeEventSubscriptionsResponse.class);
    }

    /**
     *This API is used to query the new KV project bindings of the current account in the specified site. If all filter conditions are omitted, all new KV bindings in the site are listed. If both `NamespaceId` and `ProjectId` are specified, the intersection is returned. When querying by `ProjectId`, project validation may return `ResourceNotFound`.
     * @param req DescribeKVBindingsRequest
     * @return DescribeKVBindingsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeKVBindingsResponse DescribeKVBindings(DescribeKVBindingsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeKVBindings", DescribeKVBindingsResponse.class);
    }

    /**
     *This API is used to list key names by page in a specified namespace, with optional prefix filtering. Values are not returned. Stop paging when `NextCursor` is an empty string.
     * @param req DescribeKVKeysRequest
     * @return DescribeKVKeysResponse
     * @throws TencentCloudSDKException
     */
    public DescribeKVKeysResponse DescribeKVKeys(DescribeKVKeysRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeKVKeys", DescribeKVKeysResponse.class);
    }

    /**
     *This API is used to query the new KV namespaces of the current account in the specified site. If all filter conditions are omitted, all new KV namespaces in the site are listed. If both NamespaceId and Name are specified, the intersection is returned. Name is matched exactly, and fuzzy matching with LIKE is not supported.
     * @param req DescribeKVNamespacesRequest
     * @return DescribeKVNamespacesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeKVNamespacesResponse DescribeKVNamespaces(DescribeKVNamespacesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeKVNamespaces", DescribeKVNamespacesResponse.class);
    }

    /**
     *This API is used to read a single record by its full key name. Found=false and Value=null are returned only when the key is confirmed to not exist. Lack of permissions, a nonexistent namespace, or a service error are not considered as a missing key.
     * @param req DescribeKVRecordRequest
     * @return DescribeKVRecordResponse
     * @throws TencentCloudSDKException
     */
    public DescribeKVRecordResponse DescribeKVRecord(DescribeKVRecordRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeKVRecord", DescribeKVRecordResponse.class);
    }

    /**
     *This API is used to query the platform request middleware.
     * @param req DescribePlatformMiddlewareRequest
     * @return DescribePlatformMiddlewareResponse
     * @throws TencentCloudSDKException
     */
    public DescribePlatformMiddlewareResponse DescribePlatformMiddleware(DescribePlatformMiddlewareRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribePlatformMiddleware", DescribePlatformMiddlewareResponse.class);
    }

    /**
     *This API is used to query the upload Token of the platform middleware.
     * @param req DescribePlatformMiddlewareTokenRequest
     * @return DescribePlatformMiddlewareTokenResponse
     * @throws TencentCloudSDKException
     */
    public DescribePlatformMiddlewareTokenResponse DescribePlatformMiddlewareToken(DescribePlatformMiddlewareTokenRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribePlatformMiddlewareToken", DescribePlatformMiddlewareTokenResponse.class);
    }

    /**
     *This API is used to list the databases bound to a project in descending order by binding time. Deleted databases are not displayed.
     * @param req DescribeProjectDatabasesRequest
     * @return DescribeProjectDatabasesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProjectDatabasesResponse DescribeProjectDatabases(DescribeProjectDatabasesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProjectDatabases", DescribeProjectDatabasesResponse.class);
    }

    /**
     *Query project environment variables. If Env is not specified, return all application scopes.
     * @param req DescribeProjectEnvsRequest
     * @return DescribeProjectEnvsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProjectEnvsResponse DescribeProjectEnvs(DescribeProjectEnvsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProjectEnvs", DescribeProjectEnvsResponse.class);
    }

    /**
     *This API is used to query projects under a site by page. Offset is the page number offset, and the backend skips Offset * Limit items.
     * @param req DescribeProjectsRequest
     * @return DescribeProjectsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProjectsResponse DescribeProjects(DescribeProjectsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProjects", DescribeProjectsResponse.class);
    }

    /**
     *This API is used to query the execution count, CPU time, wall-clock time, and quantile time series data of edge functions under a site or project.
     * @param req DescribeTimingFunctionAnalysisDataRequest
     * @return DescribeTimingFunctionAnalysisDataResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTimingFunctionAnalysisDataResponse DescribeTimingFunctionAnalysisData(DescribeTimingFunctionAnalysisDataRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTimingFunctionAnalysisData", DescribeTimingFunctionAnalysisDataResponse.class);
    }

    /**
     *This API is used to query the three time series curves of total requests, successful executions, and abnormal executions of edge functions under a site or project.
     * @param req DescribeTimingFunctionRequestCountDataRequest
     * @return DescribeTimingFunctionRequestCountDataResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTimingFunctionRequestCountDataResponse DescribeTimingFunctionRequestCountData(DescribeTimingFunctionRequestCountDataRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTimingFunctionRequestCountData", DescribeTimingFunctionRequestCountDataResponse.class);
    }

    /**
     *This API is used to query the time series curves of L7 status code request counts for the five categories 1XX, 2XX, 3XX, 4XX, and 5XX under a site or a specified project.
     * @param req DescribeTimingL7StatusCategoryDataRequest
     * @return DescribeTimingL7StatusCategoryDataResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTimingL7StatusCategoryDataResponse DescribeTimingL7StatusCategoryData(DescribeTimingL7StatusCategoryDataRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTimingL7StatusCategoryData", DescribeTimingL7StatusCategoryDataResponse.class);
    }

    /**
     *Queries the custom and preset domain names of a project under a site.
     * @param req DescribeZoneCustomDomainsRequest
     * @return DescribeZoneCustomDomainsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeZoneCustomDomainsResponse DescribeZoneCustomDomains(DescribeZoneCustomDomainsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeZoneCustomDomains", DescribeZoneCustomDomainsResponse.class);
    }

    /**
     *This API is used to query site-level L7 access time series data (traffic, number of requests, and bandwidth) for Makers. Usage of wildcard domains and non-wildcard domains is automatically merged in the backend.
     * @param req DescribeZoneL7AnalysisDataRequest
     * @return DescribeZoneL7AnalysisDataResponse
     * @throws TencentCloudSDKException
     */
    public DescribeZoneL7AnalysisDataResponse DescribeZoneL7AnalysisData(DescribeZoneL7AnalysisDataRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeZoneL7AnalysisData", DescribeZoneL7AnalysisDataResponse.class);
    }

    /**
     *This API is used to perform PostgreSQL database management operations through the customer's own admin account.
     * @param req ExecuteDatabaseStatementRequest
     * @return ExecuteDatabaseStatementResponse
     * @throws TencentCloudSDKException
     */
    public ExecuteDatabaseStatementResponse ExecuteDatabaseStatement(ExecuteDatabaseStatementRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ExecuteDatabaseStatement", ExecuteDatabaseStatementResponse.class);
    }

    /**
     *This API is used to modify the alias of an existing binding. If the alias remains unchanged, the operation succeeds directly. If the binding does not exist, ResourceNotFound is returned.
     * @param req ModifyDatabaseBindingRequest
     * @return ModifyDatabaseBindingResponse
     * @throws TencentCloudSDKException
     */
    public ModifyDatabaseBindingResponse ModifyDatabaseBinding(ModifyDatabaseBindingRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyDatabaseBinding", ModifyDatabaseBindingResponse.class);
    }

    /**
     *This API is used to modify the name, associated branch, auto-deployment switch, or environment-specific environment variables of a project environment. The environment is located by `ProjectId` + `Slug`, and `Slug` cannot be modified. The name of built-in environments (`Production` and `Preview`) cannot be modified. `Production` is always auto-deployed, and `AutoDeploy` does not take effect for it. When `EnvVars` is passed in, all environment variables visible under the environment are replaced.
     * @param req ModifyEnvironmentRequest
     * @return ModifyEnvironmentResponse
     * @throws TencentCloudSDKException
     */
    public ModifyEnvironmentResponse ModifyEnvironment(ModifyEnvironmentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyEnvironment", ModifyEnvironmentResponse.class);
    }

    /**
     *This API is used to modify the project scope, event types, push URL, authentication Token, or enablement status of an existing event subscription under a site. The subscription is located by `SubscriptionId`, and the notification method cannot be modified. Fields that are not passed in remain unchanged. If `ProjectIds` or `EventTypes` is passed in, it is replaced as a whole. At least one modifiable field must be passed in.
     * @param req ModifyEventSubscriptionsRequest
     * @return ModifyEventSubscriptionsResponse
     * @throws TencentCloudSDKException
     */
    public ModifyEventSubscriptionsResponse ModifyEventSubscriptions(ModifyEventSubscriptionsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyEventSubscriptions", ModifyEventSubscriptionsResponse.class);
    }

    /**
     *This API is used to modify the platform request middleware.
This API cannot be used to directly upload files or code content. The correct steps are as follows:

1. First, use DescribePlatformMiddlewareToken to query the Tencent Cloud COS temporary secret key.
2. Use the temporary secret key obtained in step 1 to upload the middleware content to the platform COS bucket.
3. Call this API and pass in the SourceKey and FileName returned by DescribePlatformMiddlewareToken.

Otherwise, this API reports an error.
     * @param req ModifyPlatformMiddlewareRequest
     * @return ModifyPlatformMiddlewareResponse
     * @throws TencentCloudSDKException
     */
    public ModifyPlatformMiddlewareResponse ModifyPlatformMiddleware(ModifyPlatformMiddlewareRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyPlatformMiddleware", ModifyPlatformMiddlewareResponse.class);
    }

    /**
     *This API is used to modify the project name and build configuration. Fields that are not passed retain their original values.
     * @param req ModifyProjectRequest
     * @return ModifyProjectResponse
     * @throws TencentCloudSDKException
     */
    public ModifyProjectResponse ModifyProject(ModifyProjectRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyProject", ModifyProjectResponse.class);
    }

    /**
     *Write environment variables based on the passed-in EnvVars.
     * @param req ModifyProjectEnvsRequest
     * @return ModifyProjectEnvsResponse
     * @throws TencentCloudSDKException
     */
    public ModifyProjectEnvsResponse ModifyProjectEnvs(ModifyProjectEnvsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyProjectEnvs", ModifyProjectEnvsResponse.class);
    }

    /**
     *Switch a bound custom domain name to another environment.
     * @param req ModifyZoneCustomDomainEnvRequest
     * @return ModifyZoneCustomDomainEnvResponse
     * @throws TencentCloudSDKException
     */
    public ModifyZoneCustomDomainEnvResponse ModifyZoneCustomDomainEnv(ModifyZoneCustomDomainEnvRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyZoneCustomDomainEnv", ModifyZoneCustomDomainEnvResponse.class);
    }

    /**
     *This API is used to write a single text record. If the key already exists, its value is overwritten. Setting an expiration time is not supported. Storage capacity limits only prevent writes. If the write operation quota is also reached, LimitExceeded.CreateKvStorageQuotaExceeded is returned first. No business fields are returned upon success.
     * @param req PutKVRecordRequest
     * @return PutKVRecordResponse
     * @throws TencentCloudSDKException
     */
    public PutKVRecordResponse PutKVRecord(PutKVRecordRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "PutKVRecord", PutKVRecordResponse.class);
    }

    /**
     *This API is used to deliver the pk_, sk_, and address of the Data API. The database must be READY. Scope only accepts authenticator. The database password is not returned.
     * @param req RevealDatabaseCredentialRequest
     * @return RevealDatabaseCredentialResponse
     * @throws TencentCloudSDKException
     */
    public RevealDatabaseCredentialResponse RevealDatabaseCredential(RevealDatabaseCredentialRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RevealDatabaseCredential", RevealDatabaseCredentialResponse.class);
    }

    /**
     *This API is used to switch the production environment to a specified historical deployment. The default domain and the Production custom domain point to it, and it is set as the current production version. You can only switch to a deployment whose Env is Production and Status is Success. Otherwise, ResourceNotFound is returned.
     * @param req RevertDeploymentRequest
     * @return RevertDeploymentResponse
     * @throws TencentCloudSDKException
     */
    public RevertDeploymentResponse RevertDeployment(RevertDeploymentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RevertDeployment", RevertDeploymentResponse.class);
    }

    /**
     *This API is used to update the key information PUBLISHABLE_KEY and SECRET_KEY. The old keys become invalid immediately after the update. The project needs to be redeployed to use the new keys, and access will be interrupted during the process.
     * @param req RotateDatabaseCredentialRequest
     * @return RotateDatabaseCredentialResponse
     * @throws TencentCloudSDKException
     */
    public RotateDatabaseCredentialResponse RotateDatabaseCredential(RotateDatabaseCredentialRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RotateDatabaseCredential", RotateDatabaseCredentialResponse.class);
    }

    /**
     *This API is used to delete a binding between a database and a project. It does not delete the database or the project. If the binding does not exist, ResourceNotFound is returned.
     * @param req UnbindDatabaseRequest
     * @return UnbindDatabaseResponse
     * @throws TencentCloudSDKException
     */
    public UnbindDatabaseResponse UnbindDatabase(UnbindDatabaseRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UnbindDatabase", UnbindDatabaseResponse.class);
    }

    /**
     *This API is used to unbind a new KV namespace from a project in the specified site. If both the namespace and the project are still valid, repeated unbinding succeeds even if the binding no longer exists. Project validation may return `ResourceNotFound`. Unbinding only modifies the management plane configuration and does not revoke access rights of deployed versions in real time. The change takes effect only after the original deployment is redeployed or the related configuration is refreshed. No business fields are returned upon success.
     * @param req UnbindKVNamespaceFromProjectRequest
     * @return UnbindKVNamespaceFromProjectResponse
     * @throws TencentCloudSDKException
     */
    public UnbindKVNamespaceFromProjectResponse UnbindKVNamespaceFromProject(UnbindKVNamespaceFromProjectRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UnbindKVNamespaceFromProject", UnbindKVNamespaceFromProjectResponse.class);
    }

}
