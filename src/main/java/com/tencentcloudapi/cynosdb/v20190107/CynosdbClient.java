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
package com.tencentcloudapi.cynosdb.v20190107;

import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.AbstractClient;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.JsonResponseModel;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.cynosdb.v20190107.models.*;

public class CynosdbClient extends AbstractClient{
    private static String endpoint = "cynosdb.intl.tencentcloudapi.com";
    private static String service = "cynosdb";
    private static String version = "2019-01-07";

    public CynosdbClient(Credential credential, String region) {
        this(credential, region, new ClientProfile());
    }

    public CynosdbClient(Credential credential, String region, ClientProfile profile) {
        super(CynosdbClient.endpoint, CynosdbClient.version, credential, region, profile);
    }

    /**
     *This API is used to restore access to isolated instances.
     * @param req ActivateInstanceRequest
     * @return ActivateInstanceResponse
     * @throws TencentCloudSDKException
     */
    public ActivateInstanceResponse ActivateInstance(ActivateInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ActivateInstance", ActivateInstanceResponse.class);
    }

    /**
     *Release the analysis cluster from quarantined state
     * @param req ActivateLibraDBClusterRequest
     * @return ActivateLibraDBClusterResponse
     * @throws TencentCloudSDKException
     */
    public ActivateLibraDBClusterResponse ActivateLibraDBCluster(ActivateLibraDBClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ActivateLibraDBCluster", ActivateLibraDBClusterResponse.class);
    }

    /**
     *This API is used to unbind an isolated read-only analysis engine instance.
     * @param req ActivateLibraDBInstanceRequest
     * @return ActivateLibraDBInstanceResponse
     * @throws TencentCloudSDKException
     */
    public ActivateLibraDBInstanceResponse ActivateLibraDBInstance(ActivateLibraDBInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ActivateLibraDBInstance", ActivateLibraDBInstanceResponse.class);
    }

    /**
     *This API is used to enable multi-AZ deployment for a cluster.
     * @param req AddClusterSlaveZoneRequest
     * @return AddClusterSlaveZoneResponse
     * @throws TencentCloudSDKException
     */
    public AddClusterSlaveZoneResponse AddClusterSlaveZone(AddClusterSlaveZoneRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddClusterSlaveZone", AddClusterSlaveZoneResponse.class);
    }

    /**
     *This API is used to add instances to a cluster.
     * @param req AddInstancesRequest
     * @return AddInstancesResponse
     * @throws TencentCloudSDKException
     */
    public AddInstancesResponse AddInstances(AddInstancesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddInstances", AddInstancesResponse.class);
    }

    /**
     *This API is used to add read-only analysis engine to a cluster.
     * @param req AddLibraDBInstancesRequest
     * @return AddLibraDBInstancesResponse
     * @throws TencentCloudSDKException
     */
    public AddLibraDBInstancesResponse AddLibraDBInstances(AddLibraDBInstancesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddLibraDBInstances", AddLibraDBInstancesResponse.class);
    }

    /**
     *Add a read-only instance to a serverless cluster
     * @param req AddServerlessRoInstancesRequest
     * @return AddServerlessRoInstancesResponse
     * @throws TencentCloudSDKException
     */
    public AddServerlessRoInstancesResponse AddServerlessRoInstances(AddServerlessRoInstancesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddServerlessRoInstances", AddServerlessRoInstancesResponse.class);
    }

    /**
     *This API is used to bulk bind security groups to cloud resources.
     * @param req AssociateSecurityGroupsRequest
     * @return AssociateSecurityGroupsResponse
     * @throws TencentCloudSDKException
     */
    public AssociateSecurityGroupsResponse AssociateSecurityGroups(AssociateSecurityGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AssociateSecurityGroups", AssociateSecurityGroupsResponse.class);
    }

    /**
     *This API is used to bind resource packages to a cluster.
     * @param req BindClusterResourcePackagesRequest
     * @return BindClusterResourcePackagesResponse
     * @throws TencentCloudSDKException
     */
    public BindClusterResourcePackagesResponse BindClusterResourcePackages(BindClusterResourcePackagesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BindClusterResourcePackages", BindClusterResourcePackagesResponse.class);
    }

    /**
     *Calculate the backup file list that will expire and be deleted after the backup retention period is modified.
     * @param req CalculateBackupSaveSecExpiresRequest
     * @return CalculateBackupSaveSecExpiresResponse
     * @throws TencentCloudSDKException
     */
    public CalculateBackupSaveSecExpiresResponse CalculateBackupSaveSecExpires(CalculateBackupSaveSecExpiresRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CalculateBackupSaveSecExpires", CalculateBackupSaveSecExpiresResponse.class);
    }

    /**
     *Cancel to be executed tasks
     * @param req CancelTaskRequest
     * @return CancelTaskResponse
     * @throws TencentCloudSDKException
     */
    public CancelTaskResponse CancelTask(CancelTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CancelTask", CancelTaskResponse.class);
    }

    /**
     *This API is used to verify whether it is possible to add a read-only analysis engine instance to the cluster.
     * @param req CheckCreateLibraDBInstanceRequest
     * @return CheckCreateLibraDBInstanceResponse
     * @throws TencentCloudSDKException
     */
    public CheckCreateLibraDBInstanceResponse CheckCreateLibraDBInstance(CheckCreateLibraDBInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CheckCreateLibraDBInstance", CheckCreateLibraDBInstanceResponse.class);
    }

    /**
     *This API is used to check whether cross-AZ migration can be initiated.
     * @param req CheckTransferClusterZoneRequest
     * @return CheckTransferClusterZoneResponse
     * @throws TencentCloudSDKException
     */
    public CheckTransferClusterZoneResponse CheckTransferClusterZone(CheckTransferClusterZoneRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CheckTransferClusterZone", CheckTransferClusterZoneResponse.class);
    }

    /**
     *This API is used to close the database audit service for a TDSQL-C MySQL instance.
     * @param req CloseAuditServiceRequest
     * @return CloseAuditServiceResponse
     * @throws TencentCloudSDKException
     */
    public CloseAuditServiceResponse CloseAuditService(CloseAuditServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CloseAuditService", CloseAuditServiceResponse.class);
    }

    /**
     *This API is used to disable password complexity for a cluster.
     * @param req CloseClusterPasswordComplexityRequest
     * @return CloseClusterPasswordComplexityResponse
     * @throws TencentCloudSDKException
     */
    public CloseClusterPasswordComplexityResponse CloseClusterPasswordComplexity(CloseClusterPasswordComplexityRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CloseClusterPasswordComplexity", CloseClusterPasswordComplexityResponse.class);
    }

    /**
     *This API is used to shut down the database proxy service of a cluster.
     * @param req CloseProxyRequest
     * @return CloseProxyResponse
     * @throws TencentCloudSDKException
     */
    public CloseProxyResponse CloseProxy(CloseProxyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CloseProxy", CloseProxyResponse.class);
    }

    /**
     *This API is used to close the database proxy connection address.
     * @param req CloseProxyEndPointRequest
     * @return CloseProxyEndPointResponse
     * @throws TencentCloudSDKException
     */
    public CloseProxyEndPointResponse CloseProxyEndPoint(CloseProxyEndPointRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CloseProxyEndPoint", CloseProxyEndPointResponse.class);
    }

    /**
     *This API is used to disable SSL encryption.
     * @param req CloseSSLRequest
     * @return CloseSSLResponse
     * @throws TencentCloudSDKException
     */
    public CloseSSLResponse CloseSSL(CloseSSLRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CloseSSL", CloseSSLResponse.class);
    }

    /**
     *This API is used to disable public network.
     * @param req CloseWanRequest
     * @return CloseWanResponse
     * @throws TencentCloudSDKException
     */
    public CloseWanResponse CloseWan(CloseWanRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CloseWan", CloseWanResponse.class);
    }

    /**
     *Copy the backup file to the designated backup safe.
     * @param req CopyBackupToVaultRequest
     * @return CopyBackupToVaultResponse
     * @throws TencentCloudSDKException
     */
    public CopyBackupToVaultResponse CopyBackupToVault(CopyBackupToVaultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CopyBackupToVault", CopyBackupToVaultResponse.class);
    }

    /**
     *This API is used to copy the password complexity of a replication cluster.
     * @param req CopyClusterPasswordComplexityRequest
     * @return CopyClusterPasswordComplexityResponse
     * @throws TencentCloudSDKException
     */
    public CopyClusterPasswordComplexityResponse CopyClusterPasswordComplexity(CopyClusterPasswordComplexityRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CopyClusterPasswordComplexity", CopyClusterPasswordComplexityResponse.class);
    }

    /**
     *This API is used to create user accounts.
     * @param req CreateAccountsRequest
     * @return CreateAccountsResponse
     * @throws TencentCloudSDKException
     */
    public CreateAccountsResponse CreateAccounts(CreateAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAccounts", CreateAccountsResponse.class);
    }

    /**
     *This API is used to create an audit rule template.
     * @param req CreateAuditRuleTemplateRequest
     * @return CreateAuditRuleTemplateResponse
     * @throws TencentCloudSDKException
     */
    public CreateAuditRuleTemplateResponse CreateAuditRuleTemplate(CreateAuditRuleTemplateRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAuditRuleTemplate", CreateAuditRuleTemplateResponse.class);
    }

    /**
     *This API is used to create a manual backup for a cluster.
     * @param req CreateBackupRequest
     * @return CreateBackupResponse
     * @throws TencentCloudSDKException
     */
    public CreateBackupResponse CreateBackup(CreateBackupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateBackup", CreateBackupResponse.class);
    }

    /**
     *This API is used to create log delivery.
     * @param req CreateCLSDeliveryRequest
     * @return CreateCLSDeliveryResponse
     * @throws TencentCloudSDKException
     */
    public CreateCLSDeliveryResponse CreateCLSDelivery(CreateCLSDeliveryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCLSDelivery", CreateCLSDeliveryResponse.class);
    }

    /**
     *This API is used to create a database.
     * @param req CreateClusterDatabaseRequest
     * @return CreateClusterDatabaseResponse
     * @throws TencentCloudSDKException
     */
    public CreateClusterDatabaseResponse CreateClusterDatabase(CreateClusterDatabaseRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateClusterDatabase", CreateClusterDatabaseResponse.class);
    }

    /**
     *This API is used to create a cluster.
     * @param req CreateClustersRequest
     * @return CreateClustersResponse
     * @throws TencentCloudSDKException
     */
    public CreateClustersResponse CreateClusters(CreateClustersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateClusters", CreateClustersResponse.class);
    }

    /**
     *This API is used to purchase a new cluster.
     * @param req CreateIntegrateClusterRequest
     * @return CreateIntegrateClusterResponse
     * @throws TencentCloudSDKException
     */
    public CreateIntegrateClusterResponse CreateIntegrateCluster(CreateIntegrateClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateIntegrateCluster", CreateIntegrateClusterResponse.class);
    }

    /**
     *This API is used to create an analysis cluster account.
     * @param req CreateLibraDBClusterAccountsRequest
     * @return CreateLibraDBClusterAccountsResponse
     * @throws TencentCloudSDKException
     */
    public CreateLibraDBClusterAccountsResponse CreateLibraDBClusterAccounts(CreateLibraDBClusterAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateLibraDBClusterAccounts", CreateLibraDBClusterAccountsResponse.class);
    }

    /**
     *This API is used to create a TDSQL-C analysis cluster
     * @param req CreateLibraDBClustersRequest
     * @return CreateLibraDBClustersResponse
     * @throws TencentCloudSDKException
     */
    public CreateLibraDBClustersResponse CreateLibraDBClusters(CreateLibraDBClustersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateLibraDBClusters", CreateLibraDBClustersResponse.class);
    }

    /**
     *This API is used to create a parameter template.
     * @param req CreateParamTemplateRequest
     * @return CreateParamTemplateResponse
     * @throws TencentCloudSDKException
     */
    public CreateParamTemplateResponse CreateParamTemplate(CreateParamTemplateRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateParamTemplate", CreateParamTemplateResponse.class);
    }

    /**
     *This API is used to enable the database proxy for a cluster.
     * @param req CreateProxyRequest
     * @return CreateProxyResponse
     * @throws TencentCloudSDKException
     */
    public CreateProxyResponse CreateProxy(CreateProxyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateProxy", CreateProxyResponse.class);
    }

    /**
     *This API is used to create a database proxy connection point.
     * @param req CreateProxyEndPointRequest
     * @return CreateProxyEndPointResponse
     * @throws TencentCloudSDKException
     */
    public CreateProxyEndPointResponse CreateProxyEndPoint(CreateProxyEndPointRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateProxyEndPoint", CreateProxyEndPointResponse.class);
    }

    /**
     *This API is used to create database proxy connection points in batches.
     * @param req CreateProxyEndPointsRequest
     * @return CreateProxyEndPointsResponse
     * @throws TencentCloudSDKException
     */
    public CreateProxyEndPointsResponse CreateProxyEndPoints(CreateProxyEndPointsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateProxyEndPoints", CreateProxyEndPointsResponse.class);
    }

    /**
     *This API is used to create a resource package.
     * @param req CreateResourcePackageRequest
     * @return CreateResourcePackageResponse
     * @throws TencentCloudSDKException
     */
    public CreateResourcePackageResponse CreateResourcePackage(CreateResourcePackageRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateResourcePackage", CreateResourcePackageResponse.class);
    }

    /**
     *This API is used to create a backup vault.
     * @param req CreateVaultRequest
     * @return CreateVaultResponse
     * @throws TencentCloudSDKException
     */
    public CreateVaultResponse CreateVault(CreateVaultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateVault", CreateVaultResponse.class);
    }

    /**
     *This API is used to delete user accounts.
     * @param req DeleteAccountsRequest
     * @return DeleteAccountsResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAccountsResponse DeleteAccounts(DeleteAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAccounts", DeleteAccountsResponse.class);
    }

    /**
     *This API is used to delete audit rule templates.
     * @param req DeleteAuditRuleTemplatesRequest
     * @return DeleteAuditRuleTemplatesResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAuditRuleTemplatesResponse DeleteAuditRuleTemplates(DeleteAuditRuleTemplatesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAuditRuleTemplates", DeleteAuditRuleTemplatesResponse.class);
    }

    /**
     *This API is used to delete a manual backup for a cluster. Auto-backups cannot be deleted.
     * @param req DeleteBackupRequest
     * @return DeleteBackupResponse
     * @throws TencentCloudSDKException
     */
    public DeleteBackupResponse DeleteBackup(DeleteBackupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteBackup", DeleteBackupResponse.class);
    }

    /**
     *Delete the specified backup file from the backup safe.
     * @param req DeleteBackupVaultRequest
     * @return DeleteBackupVaultResponse
     * @throws TencentCloudSDKException
     */
    public DeleteBackupVaultResponse DeleteBackupVault(DeleteBackupVaultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteBackupVault", DeleteBackupVaultResponse.class);
    }

    /**
     *This API is used to delete log delivery.
     * @param req DeleteCLSDeliveryRequest
     * @return DeleteCLSDeliveryResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCLSDeliveryResponse DeleteCLSDelivery(DeleteCLSDeliveryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCLSDelivery", DeleteCLSDeliveryResponse.class);
    }

    /**
     *This API is used to delete a database.
     * @param req DeleteClusterDatabaseRequest
     * @return DeleteClusterDatabaseResponse
     * @throws TencentCloudSDKException
     */
    public DeleteClusterDatabaseResponse DeleteClusterDatabase(DeleteClusterDatabaseRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteClusterDatabase", DeleteClusterDatabaseResponse.class);
    }

    /**
     *This API is used to delete residual backups for a cluster.
     * @param req DeleteClusterSaveBackupRequest
     * @return DeleteClusterSaveBackupResponse
     * @throws TencentCloudSDKException
     */
    public DeleteClusterSaveBackupResponse DeleteClusterSaveBackup(DeleteClusterSaveBackupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteClusterSaveBackup", DeleteClusterSaveBackupResponse.class);
    }

    /**
     *Deleting a TDSQL-C Analysis Cluster
     * @param req DeleteLibraDBClusterRequest
     * @return DeleteLibraDBClusterResponse
     * @throws TencentCloudSDKException
     */
    public DeleteLibraDBClusterResponse DeleteLibraDBCluster(DeleteLibraDBClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteLibraDBCluster", DeleteLibraDBClusterResponse.class);
    }

    /**
     *This API is used to delete cluster accounts.
     * @param req DeleteLibraDBClusterAccountsRequest
     * @return DeleteLibraDBClusterAccountsResponse
     * @throws TencentCloudSDKException
     */
    public DeleteLibraDBClusterAccountsResponse DeleteLibraDBClusterAccounts(DeleteLibraDBClusterAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteLibraDBClusterAccounts", DeleteLibraDBClusterAccountsResponse.class);
    }

    /**
     *This API is used to delete a user-created parameter template.
     * @param req DeleteParamTemplateRequest
     * @return DeleteParamTemplateResponse
     * @throws TencentCloudSDKException
     */
    public DeleteParamTemplateResponse DeleteParamTemplate(DeleteParamTemplateRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteParamTemplate", DeleteParamTemplateResponse.class);
    }

    /**
     *Bulk deletion of backup safes
     * @param req DeleteVaultsRequest
     * @return DeleteVaultsResponse
     * @throws TencentCloudSDKException
     */
    public DeleteVaultsResponse DeleteVaults(DeleteVaultsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteVaults", DeleteVaultsResponse.class);
    }

    /**
     *This API is used to query the permissions of an account.
     * @param req DescribeAccountPrivilegesRequest
     * @return DescribeAccountPrivilegesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAccountPrivilegesResponse DescribeAccountPrivileges(DescribeAccountPrivilegesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAccountPrivileges", DescribeAccountPrivilegesResponse.class);
    }

    /**
     *This API is used to query the database account list.
     * @param req DescribeAccountsRequest
     * @return DescribeAccountsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAccountsResponse DescribeAccounts(DescribeAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAccounts", DescribeAccountsResponse.class);
    }

    /**
     *This API is used to obtain the instance list of database audit.
     * @param req DescribeAuditInstanceListRequest
     * @return DescribeAuditInstanceListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAuditInstanceListResponse DescribeAuditInstanceList(DescribeAuditInstanceListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAuditInstanceList", DescribeAuditInstanceListResponse.class);
    }

    /**
     *This API is used to query database audit logs.
     * @param req DescribeAuditLogsRequest
     * @return DescribeAuditLogsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAuditLogsResponse DescribeAuditLogs(DescribeAuditLogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAuditLogs", DescribeAuditLogsResponse.class);
    }

    /**
     *This API is used to query the information of audit rule templates.
     * @param req DescribeAuditRuleTemplatesRequest
     * @return DescribeAuditRuleTemplatesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAuditRuleTemplatesResponse DescribeAuditRuleTemplates(DescribeAuditRuleTemplatesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAuditRuleTemplates", DescribeAuditRuleTemplatesResponse.class);
    }

    /**
     *This API is used to obtain audit rules of the instance.
     * @param req DescribeAuditRuleWithInstanceIdsRequest
     * @return DescribeAuditRuleWithInstanceIdsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAuditRuleWithInstanceIdsResponse DescribeAuditRuleWithInstanceIds(DescribeAuditRuleWithInstanceIdsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAuditRuleWithInstanceIds", DescribeAuditRuleWithInstanceIdsResponse.class);
    }

    /**
     *This API is used to obtain the backup configuration information of a specified cluster, including the full backup time period and backup file retention time.
     * @param req DescribeBackupConfigRequest
     * @return DescribeBackupConfigResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBackupConfigResponse DescribeBackupConfig(DescribeBackupConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBackupConfig", DescribeBackupConfigResponse.class);
    }

    /**
     *This API is used to query the default backup download access restrictions configured by the user in the current region.
     * @param req DescribeBackupDownloadRestrictionRequest
     * @return DescribeBackupDownloadRestrictionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBackupDownloadRestrictionResponse DescribeBackupDownloadRestriction(DescribeBackupDownloadRestrictionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBackupDownloadRestriction", DescribeBackupDownloadRestrictionResponse.class);
    }

    /**
     *This API is used to query the download URL of cluster backup files.
     * @param req DescribeBackupDownloadUrlRequest
     * @return DescribeBackupDownloadUrlResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBackupDownloadUrlResponse DescribeBackupDownloadUrl(DescribeBackupDownloadUrlRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBackupDownloadUrl", DescribeBackupDownloadUrlResponse.class);
    }

    /**
     *This API is used to query the default backup download access restrictions for user-level settings in the current region.
     * @param req DescribeBackupDownloadUserRestrictionRequest
     * @return DescribeBackupDownloadUserRestrictionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBackupDownloadUserRestrictionResponse DescribeBackupDownloadUserRestriction(DescribeBackupDownloadUserRestrictionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBackupDownloadUserRestriction", DescribeBackupDownloadUserRestrictionResponse.class);
    }

    /**
     *This API is used to query the backup file list of a cluster.
     * @param req DescribeBackupListRequest
     * @return DescribeBackupListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBackupListResponse DescribeBackupList(DescribeBackupListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBackupList", DescribeBackupListResponse.class);
    }

    /**
     *Query backup file list based on safe ID
     * @param req DescribeBackupListByVaultRequest
     * @return DescribeBackupListByVaultResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBackupListByVaultResponse DescribeBackupListByVault(DescribeBackupListByVaultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBackupListByVault", DescribeBackupListByVaultResponse.class);
    }

    /**
     *This API is used to query the backup usage overview.
     * @param req DescribeBackupOverviewRequest
     * @return DescribeBackupOverviewResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBackupOverviewResponse DescribeBackupOverview(DescribeBackupOverviewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBackupOverview", DescribeBackupOverviewResponse.class);
    }

    /**
     *This API is used to query the binlog configuration.
     * @param req DescribeBinlogConfigRequest
     * @return DescribeBinlogConfigResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBinlogConfigResponse DescribeBinlogConfig(DescribeBinlogConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBinlogConfig", DescribeBinlogConfigResponse.class);
    }

    /**
     *This API is used to query the download URL of a Binlog.
     * @param req DescribeBinlogDownloadUrlRequest
     * @return DescribeBinlogDownloadUrlResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBinlogDownloadUrlResponse DescribeBinlogDownloadUrl(DescribeBinlogDownloadUrlRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBinlogDownloadUrl", DescribeBinlogDownloadUrlResponse.class);
    }

    /**
     *Queries binlog backups in a vault
     * @param req DescribeBinlogListByVaultRequest
     * @return DescribeBinlogListByVaultResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBinlogListByVaultResponse DescribeBinlogListByVault(DescribeBinlogListByVaultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBinlogListByVault", DescribeBinlogListByVaultResponse.class);
    }

    /**
     *This API is used to query the Binlog retention days of a cluster.
     * @param req DescribeBinlogSaveDaysRequest
     * @return DescribeBinlogSaveDaysResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBinlogSaveDaysResponse DescribeBinlogSaveDays(DescribeBinlogSaveDaysRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBinlogSaveDays", DescribeBinlogSaveDaysResponse.class);
    }

    /**
     *This API is used to query the Binlog list of a cluster.
     * @param req DescribeBinlogsRequest
     * @return DescribeBinlogsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBinlogsResponse DescribeBinlogs(DescribeBinlogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBinlogs", DescribeBinlogsResponse.class);
    }

    /**
     *This API is used to query the parameter comparison for scaling.
     * @param req DescribeChangedParamsAfterUpgradeRequest
     * @return DescribeChangedParamsAfterUpgradeResponse
     * @throws TencentCloudSDKException
     */
    public DescribeChangedParamsAfterUpgradeResponse DescribeChangedParamsAfterUpgrade(DescribeChangedParamsAfterUpgradeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeChangedParamsAfterUpgrade", DescribeChangedParamsAfterUpgradeResponse.class);
    }

    /**
     *Access the table list.
     * @param req DescribeClusterDatabaseTablesRequest
     * @return DescribeClusterDatabaseTablesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterDatabaseTablesResponse DescribeClusterDatabaseTables(DescribeClusterDatabaseTablesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterDatabaseTables", DescribeClusterDatabaseTablesResponse.class);
    }

    /**
     *This API is used to obtain the cluster database list.
     * @param req DescribeClusterDatabasesRequest
     * @return DescribeClusterDatabasesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterDatabasesResponse DescribeClusterDatabases(DescribeClusterDatabasesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterDatabases", DescribeClusterDatabasesResponse.class);
    }

    /**
     *This API is used to display cluster details.
     * @param req DescribeClusterDetailRequest
     * @return DescribeClusterDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterDetailResponse DescribeClusterDetail(DescribeClusterDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterDetail", DescribeClusterDetailResponse.class);
    }

    /**
     *This API is used to query the database list.
     * @param req DescribeClusterDetailDatabasesRequest
     * @return DescribeClusterDetailDatabasesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterDetailDatabasesResponse DescribeClusterDetailDatabases(DescribeClusterDetailDatabasesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterDetailDatabases", DescribeClusterDetailDatabasesResponse.class);
    }

    /**
     *This API is used to query instance group information.
     * @param req DescribeClusterInstanceGroupsRequest
     * @return DescribeClusterInstanceGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterInstanceGroupsResponse DescribeClusterInstanceGroups(DescribeClusterInstanceGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterInstanceGroups", DescribeClusterInstanceGroupsResponse.class);
    }

    /**
     *This API is used to query instance group information. This API is deprecated. DescribeClusterInstanceGroups is recommended.
     * @param req DescribeClusterInstanceGrpsRequest
     * @return DescribeClusterInstanceGrpsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterInstanceGrpsResponse DescribeClusterInstanceGrps(DescribeClusterInstanceGrpsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterInstanceGrps", DescribeClusterInstanceGrpsResponse.class);
    }

    /**
     *This API is used to query cluster parameters.
     * @param req DescribeClusterParamsRequest
     * @return DescribeClusterParamsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterParamsResponse DescribeClusterParams(DescribeClusterParamsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterParams", DescribeClusterParamsResponse.class);
    }

    /**
     *This API is used to view the password complexity details of a cluster.
     * @param req DescribeClusterPasswordComplexityRequest
     * @return DescribeClusterPasswordComplexityResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterPasswordComplexityResponse DescribeClusterPasswordComplexity(DescribeClusterPasswordComplexityRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterPasswordComplexity", DescribeClusterPasswordComplexityResponse.class);
    }

    /**
     *This API is used to query the cluster read-only switch.
     * @param req DescribeClusterReadOnlyRequest
     * @return DescribeClusterReadOnlyResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterReadOnlyResponse DescribeClusterReadOnly(DescribeClusterReadOnlyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterReadOnly", DescribeClusterReadOnlyResponse.class);
    }

    /**
     *This API is used to query the automated storage expansion configuration.
     * @param req DescribeClusterStorageAutoExpandRequest
     * @return DescribeClusterStorageAutoExpandResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterStorageAutoExpandResponse DescribeClusterStorageAutoExpand(DescribeClusterStorageAutoExpandRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterStorageAutoExpand", DescribeClusterStorageAutoExpandResponse.class);
    }

    /**
     *Queries cluster transparent encryption information
     * @param req DescribeClusterTransparentEncryptInfoRequest
     * @return DescribeClusterTransparentEncryptInfoResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClusterTransparentEncryptInfoResponse DescribeClusterTransparentEncryptInfo(DescribeClusterTransparentEncryptInfoRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusterTransparentEncryptInfo", DescribeClusterTransparentEncryptInfoResponse.class);
    }

    /**
     *This API is used to describe clusters.
     * @param req DescribeClustersRequest
     * @return DescribeClustersResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClustersResponse DescribeClusters(DescribeClustersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClusters", DescribeClustersResponse.class);
    }

    /**
     *This API is used to query instance security group information.
     * @param req DescribeDBSecurityGroupsRequest
     * @return DescribeDBSecurityGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDBSecurityGroupsResponse DescribeDBSecurityGroups(DescribeDBSecurityGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDBSecurityGroups", DescribeDBSecurityGroupsResponse.class);
    }

    /**
     *This API is used to query task flow information.
     * @param req DescribeFlowRequest
     * @return DescribeFlowResponse
     * @throws TencentCloudSDKException
     */
    public DescribeFlowResponse DescribeFlow(DescribeFlowRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeFlow", DescribeFlowResponse.class);
    }

    /**
     *This API is used to query instance log delivery information.
     * @param req DescribeInstanceCLSLogDeliveryRequest
     * @return DescribeInstanceCLSLogDeliveryResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceCLSLogDeliveryResponse DescribeInstanceCLSLogDelivery(DescribeInstanceCLSLogDeliveryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceCLSLogDelivery", DescribeInstanceCLSLogDeliveryResponse.class);
    }

    /**
     *This API is used to query instance details.
     * @param req DescribeInstanceDetailRequest
     * @return DescribeInstanceDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceDetailResponse DescribeInstanceDetail(DescribeInstanceDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceDetail", DescribeInstanceDetailResponse.class);
    }

    /**
     *This API is used to query the list of instance error logs.
     * @param req DescribeInstanceErrorLogsRequest
     * @return DescribeInstanceErrorLogsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceErrorLogsResponse DescribeInstanceErrorLogs(DescribeInstanceErrorLogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceErrorLogs", DescribeInstanceErrorLogsResponse.class);
    }

    /**
     *This API is used to query the instance parameter list.
     * @param req DescribeInstanceParamsRequest
     * @return DescribeInstanceParamsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceParamsResponse DescribeInstanceParams(DescribeInstanceParamsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceParams", DescribeInstanceParamsResponse.class);
    }

    /**
     *This API is used to query the serverless elastic configuration of a cluster.
     * @param req DescribeInstanceServerlessQuotaRequest
     * @return DescribeInstanceServerlessQuotaResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceServerlessQuotaResponse DescribeInstanceServerlessQuota(DescribeInstanceServerlessQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceServerlessQuota", DescribeInstanceServerlessQuotaResponse.class);
    }

    /**
     *This API is used to query the slow log details of an instance. Subject to platform return size limits, return results may be truncated if they are too large.
     * @param req DescribeInstanceSlowQueriesRequest
     * @return DescribeInstanceSlowQueriesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceSlowQueriesResponse DescribeInstanceSlowQueries(DescribeInstanceSlowQueriesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceSlowQueries", DescribeInstanceSlowQueriesResponse.class);
    }

    /**
     *This API is used to query the instance specifications available for purchase on the purchase page.
     * @param req DescribeInstanceSpecsRequest
     * @return DescribeInstanceSpecsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceSpecsResponse DescribeInstanceSpecs(DescribeInstanceSpecsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceSpecs", DescribeInstanceSpecsResponse.class);
    }

    /**
     *Query instance specifications according to the operation type.
     * @param req DescribeInstanceSpecsByOperationTypeRequest
     * @return DescribeInstanceSpecsByOperationTypeResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceSpecsByOperationTypeResponse DescribeInstanceSpecsByOperationType(DescribeInstanceSpecsByOperationTypeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceSpecsByOperationType", DescribeInstanceSpecsByOperationTypeResponse.class);
    }

    /**
     *This API is used to query the instance list.
     * @param req DescribeInstancesRequest
     * @return DescribeInstancesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstancesResponse DescribeInstances(DescribeInstancesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstances", DescribeInstancesResponse.class);
    }

    /**
     *This API is used to query the instance list under the same cluster.
     * @param req DescribeInstancesWithinSameClusterRequest
     * @return DescribeInstancesWithinSameClusterResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstancesWithinSameClusterResponse DescribeInstancesWithinSameCluster(DescribeInstancesWithinSameClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstancesWithinSameCluster", DescribeInstancesWithinSameClusterResponse.class);
    }

    /**
     *This API is used to query cluster tasks.
     * @param req DescribeIntegrateTaskRequest
     * @return DescribeIntegrateTaskResponse
     * @throws TencentCloudSDKException
     */
    public DescribeIntegrateTaskResponse DescribeIntegrateTask(DescribeIntegrateTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeIntegrateTask", DescribeIntegrateTaskResponse.class);
    }

    /**
     *This API is used to query the recycle bin instance list.
     * @param req DescribeIsolatedInstancesRequest
     * @return DescribeIsolatedInstancesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeIsolatedInstancesResponse DescribeIsolatedInstances(DescribeIsolatedInstancesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeIsolatedInstances", DescribeIsolatedInstancesResponse.class);
    }

    /**
     *This API is used to query and analyze all permissions of a cluster account.
     * @param req DescribeLibraDBClusterAccountAllPrivilegesRequest
     * @return DescribeLibraDBClusterAccountAllPrivilegesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBClusterAccountAllPrivilegesResponse DescribeLibraDBClusterAccountAllPrivileges(DescribeLibraDBClusterAccountAllPrivilegesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBClusterAccountAllPrivileges", DescribeLibraDBClusterAccountAllPrivilegesResponse.class);
    }

    /**
     *This API is used to query the permissions of a cluster account.
     * @param req DescribeLibraDBClusterAccountPrivilegesRequest
     * @return DescribeLibraDBClusterAccountPrivilegesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBClusterAccountPrivilegesResponse DescribeLibraDBClusterAccountPrivileges(DescribeLibraDBClusterAccountPrivilegesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBClusterAccountPrivileges", DescribeLibraDBClusterAccountPrivilegesResponse.class);
    }

    /**
     *This API is used to query and analyze cluster accounts.
     * @param req DescribeLibraDBClusterAccountsRequest
     * @return DescribeLibraDBClusterAccountsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBClusterAccountsResponse DescribeLibraDBClusterAccounts(DescribeLibraDBClusterAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBClusterAccounts", DescribeLibraDBClusterAccountsResponse.class);
    }

    /**
     *This API is used to view advanced mapping rules for an analysis cluster.
     * @param req DescribeLibraDBClusterAutoMapRuleRequest
     * @return DescribeLibraDBClusterAutoMapRuleResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBClusterAutoMapRuleResponse DescribeLibraDBClusterAutoMapRule(DescribeLibraDBClusterAutoMapRuleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBClusterAutoMapRule", DescribeLibraDBClusterAutoMapRuleResponse.class);
    }

    /**
     *Queries TDSQL-C analysis cluster information
     * @param req DescribeLibraDBClusterDetailRequest
     * @return DescribeLibraDBClusterDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBClusterDetailResponse DescribeLibraDBClusterDetail(DescribeLibraDBClusterDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBClusterDetail", DescribeLibraDBClusterDetailResponse.class);
    }

    /**
     *This API is used to view the mapping relationship between databases and tables in an analysis cluster.
     * @param req DescribeLibraDBClusterTableMappingRequest
     * @return DescribeLibraDBClusterTableMappingResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBClusterTableMappingResponse DescribeLibraDBClusterTableMapping(DescribeLibraDBClusterTableMappingRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBClusterTableMapping", DescribeLibraDBClusterTableMappingResponse.class);
    }

    /**
     *This API is used to query the list of analysis clusters.
     * @param req DescribeLibraDBClustersRequest
     * @return DescribeLibraDBClustersResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBClustersResponse DescribeLibraDBClusters(DescribeLibraDBClustersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBClusters", DescribeLibraDBClustersResponse.class);
    }

    /**
     *This API is used to query source instance information of the analysis cluster.
     * @param req DescribeLibraDBDataSourceRequest
     * @return DescribeLibraDBDataSourceResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBDataSourceResponse DescribeLibraDBDataSource(DescribeLibraDBDataSourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBDataSource", DescribeLibraDBDataSourceResponse.class);
    }

    /**
     *This API is used to query the forwarding parameters of the analysis engine.
     * @param req DescribeLibraDBForwardConfigRequest
     * @return DescribeLibraDBForwardConfigResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBForwardConfigResponse DescribeLibraDBForwardConfig(DescribeLibraDBForwardConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBForwardConfig", DescribeLibraDBForwardConfigResponse.class);
    }

    /**
     *This API is used to query read-only analysis engine details.
     * @param req DescribeLibraDBInstanceDetailRequest
     * @return DescribeLibraDBInstanceDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBInstanceDetailResponse DescribeLibraDBInstanceDetail(DescribeLibraDBInstanceDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBInstanceDetail", DescribeLibraDBInstanceDetailResponse.class);
    }

    /**
     *This API is used to query the specification information list supported for read-only analysis engines in the region.
     * @param req DescribeLibraDBInstanceSpecsRequest
     * @return DescribeLibraDBInstanceSpecsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBInstanceSpecsResponse DescribeLibraDBInstanceSpecs(DescribeLibraDBInstanceSpecsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBInstanceSpecs", DescribeLibraDBInstanceSpecsResponse.class);
    }

    /**
     *This API is used to query slow SQL details of the read-only analysis engine.
     * @param req DescribeLibraDBSlowLogsRequest
     * @return DescribeLibraDBSlowLogsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBSlowLogsResponse DescribeLibraDBSlowLogs(DescribeLibraDBSlowLogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBSlowLogs", DescribeLibraDBSlowLogsResponse.class);
    }

    /**
     *This API is used to query the list of supported versions for the read-only analysis engine.
     * @param req DescribeLibraDBVersionRequest
     * @return DescribeLibraDBVersionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLibraDBVersionResponse DescribeLibraDBVersion(DescribeLibraDBVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLibraDBVersion", DescribeLibraDBVersionResponse.class);
    }

    /**
     *This API is used to query instance maintenance window.
     * @param req DescribeMaintainPeriodRequest
     * @return DescribeMaintainPeriodResponse
     * @throws TencentCloudSDKException
     */
    public DescribeMaintainPeriodResponse DescribeMaintainPeriod(DescribeMaintainPeriodRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeMaintainPeriod", DescribeMaintainPeriodResponse.class);
    }

    /**
     *This API is used to query user parameter template details.
     * @param req DescribeParamTemplateDetailRequest
     * @return DescribeParamTemplateDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeParamTemplateDetailResponse DescribeParamTemplateDetail(DescribeParamTemplateDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeParamTemplateDetail", DescribeParamTemplateDetailResponse.class);
    }

    /**
     *This API is used to query all parameter template information under a user-specified product.
     * @param req DescribeParamTemplatesRequest
     * @return DescribeParamTemplatesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeParamTemplatesResponse DescribeParamTemplates(DescribeParamTemplatesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeParamTemplates", DescribeParamTemplatesResponse.class);
    }

    /**
     *This API is used to query project security group information.
     * @param req DescribeProjectSecurityGroupsRequest
     * @return DescribeProjectSecurityGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProjectSecurityGroupsResponse DescribeProjectSecurityGroups(DescribeProjectSecurityGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProjectSecurityGroups", DescribeProjectSecurityGroupsResponse.class);
    }

    /**
     *This API is used to query the database proxy list.
     * @param req DescribeProxiesRequest
     * @return DescribeProxiesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProxiesResponse DescribeProxies(DescribeProxiesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProxies", DescribeProxiesResponse.class);
    }

    /**
     *This API is used to query the proxy node list.
     * @param req DescribeProxyNodesRequest
     * @return DescribeProxyNodesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProxyNodesResponse DescribeProxyNodes(DescribeProxyNodesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProxyNodes", DescribeProxyNodesResponse.class);
    }

    /**
     *This API is used to query database proxy specifications.
     * @param req DescribeProxySpecsRequest
     * @return DescribeProxySpecsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProxySpecsResponse DescribeProxySpecs(DescribeProxySpecsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProxySpecs", DescribeProxySpecsResponse.class);
    }

    /**
     *This API is used to query regional inventory for database proxy.
     * @param req DescribeProxyZoneStocksRequest
     * @return DescribeProxyZoneStocksResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProxyZoneStocksResponse DescribeProxyZoneStocks(DescribeProxyZoneStocksRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProxyZoneStocks", DescribeProxyZoneStocksResponse.class);
    }

    /**
     *Query RedoLog backups
     * @param req DescribeRedoLogListByVaultRequest
     * @return DescribeRedoLogListByVaultResponse
     * @throws TencentCloudSDKException
     */
    public DescribeRedoLogListByVaultResponse DescribeRedoLogListByVault(DescribeRedoLogListByVaultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeRedoLogListByVault", DescribeRedoLogListByVaultResponse.class);
    }

    /**
     *This API is used to query the redo log list.
     * @param req DescribeRedoLogsRequest
     * @return DescribeRedoLogsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeRedoLogsResponse DescribeRedoLogs(DescribeRedoLogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeRedoLogs", DescribeRedoLogsResponse.class);
    }

    /**
     *This API is used to query resource package usage details.
     * @param req DescribeResourcePackageDetailRequest
     * @return DescribeResourcePackageDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourcePackageDetailResponse DescribeResourcePackageDetail(DescribeResourcePackageDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourcePackageDetail", DescribeResourcePackageDetailResponse.class);
    }

    /**
     *This API is used to query the resource package list.
     * @param req DescribeResourcePackageListRequest
     * @return DescribeResourcePackageListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourcePackageListResponse DescribeResourcePackageList(DescribeResourcePackageListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourcePackageList", DescribeResourcePackageListResponse.class);
    }

    /**
     *This API is used to query resource package specifications.
     * @param req DescribeResourcePackageSaleSpecRequest
     * @return DescribeResourcePackageSaleSpecResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourcePackageSaleSpecResponse DescribeResourcePackageSaleSpec(DescribeResourcePackageSaleSpecRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourcePackageSaleSpec", DescribeResourcePackageSaleSpecResponse.class);
    }

    /**
     *This API is used to query order associated instances.
     * @param req DescribeResourcesByDealNameRequest
     * @return DescribeResourcesByDealNameResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourcesByDealNameResponse DescribeResourcesByDealName(DescribeResourcesByDealNameRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourcesByDealName", DescribeResourcesByDealNameResponse.class);
    }

    /**
     *This API is used to query the rollback time range.
     * @param req DescribeRollbackTimeRangeRequest
     * @return DescribeRollbackTimeRangeResponse
     * @throws TencentCloudSDKException
     */
    public DescribeRollbackTimeRangeResponse DescribeRollbackTimeRange(DescribeRollbackTimeRangeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeRollbackTimeRange", DescribeRollbackTimeRangeResponse.class);
    }

    /**
     *This API is used to query the details of a query execution plan.
     * @param req DescribeSQLExecutionPlanRequest
     * @return DescribeSQLExecutionPlanResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSQLExecutionPlanResponse DescribeSQLExecutionPlan(DescribeSQLExecutionPlanRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSQLExecutionPlan", DescribeSQLExecutionPlanResponse.class);
    }

    /**
     *This API is used to query the SSL status of an instance.
     * @param req DescribeSSLStatusRequest
     * @return DescribeSSLStatusResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSSLStatusResponse DescribeSSLStatus(DescribeSSLStatusRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSSLStatus", DescribeSSLStatusResponse.class);
    }

    /**
     *This API is used to query legacy backup cluster information.
     * @param req DescribeSaveBackupClustersRequest
     * @return DescribeSaveBackupClustersResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSaveBackupClustersResponse DescribeSaveBackupClusters(DescribeSaveBackupClustersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSaveBackupClusters", DescribeSaveBackupClustersResponse.class);
    }

    /**
     *Query the available specifications of a Serverless instance
     * @param req DescribeServerlessInstanceSpecsRequest
     * @return DescribeServerlessInstanceSpecsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeServerlessInstanceSpecsResponse DescribeServerlessInstanceSpecs(DescribeServerlessInstanceSpecsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeServerlessInstanceSpecs", DescribeServerlessInstanceSpecsResponse.class);
    }

    /**
     *Queries a serverless policy.
     * @param req DescribeServerlessStrategyRequest
     * @return DescribeServerlessStrategyResponse
     * @throws TencentCloudSDKException
     */
    public DescribeServerlessStrategyResponse DescribeServerlessStrategy(DescribeServerlessStrategyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeServerlessStrategy", DescribeServerlessStrategyResponse.class);
    }

    /**
     *Query the secondary AZ
     * @param req DescribeSlaveZonesRequest
     * @return DescribeSlaveZonesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSlaveZonesResponse DescribeSlaveZones(DescribeSlaveZonesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSlaveZones", DescribeSlaveZonesResponse.class);
    }

    /**
     *This API is used to query supported database proxy versions.
     * @param req DescribeSupportProxyVersionRequest
     * @return DescribeSupportProxyVersionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSupportProxyVersionResponse DescribeSupportProxyVersion(DescribeSupportProxyVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSupportProxyVersion", DescribeSupportProxyVersionResponse.class);
    }

    /**
     *This API is used to query the task list.
     * @param req DescribeTasksRequest
     * @return DescribeTasksResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTasksResponse DescribeTasks(DescribeTasksRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTasks", DescribeTasksResponse.class);
    }

    /**
     *This API is used to query the cluster information list associated with a backup safe.
     * @param req DescribeVaultBackupClusterInfoRequest
     * @return DescribeVaultBackupClusterInfoResponse
     * @throws TencentCloudSDKException
     */
    public DescribeVaultBackupClusterInfoResponse DescribeVaultBackupClusterInfo(DescribeVaultBackupClusterInfoRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeVaultBackupClusterInfo", DescribeVaultBackupClusterInfoResponse.class);
    }

    /**
     *Queries the backup vault list, supporting pagination, filtering, and sorting.
     * @param req DescribeVaultsRequest
     * @return DescribeVaultsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeVaultsResponse DescribeVaults(DescribeVaultsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeVaults", DescribeVaultsResponse.class);
    }

    /**
     *This API is used to query the information of marketable regional availability zones.
     * @param req DescribeZonesRequest
     * @return DescribeZonesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeZonesResponse DescribeZones(DescribeZonesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeZones", DescribeZonesResponse.class);
    }

    /**
     *This API is used to unbind cloud resources from security groups in batches.
     * @param req DisassociateSecurityGroupsRequest
     * @return DisassociateSecurityGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DisassociateSecurityGroupsResponse DisassociateSecurityGroups(DisassociateSecurityGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DisassociateSecurityGroups", DisassociateSecurityGroupsResponse.class);
    }

    /**
     *Download the analysis cluster list
     * @param req DownloadLibraDBClusterListRequest
     * @return DownloadLibraDBClusterListResponse
     * @throws TencentCloudSDKException
     */
    public DownloadLibraDBClusterListResponse DownloadLibraDBClusterList(DownloadLibraDBClusterListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DownloadLibraDBClusterList", DownloadLibraDBClusterListResponse.class);
    }

    /**
     *This API is used to export instance error logs.
     * @param req ExportInstanceErrorLogsRequest
     * @return ExportInstanceErrorLogsResponse
     * @throws TencentCloudSDKException
     */
    public ExportInstanceErrorLogsResponse ExportInstanceErrorLogs(ExportInstanceErrorLogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ExportInstanceErrorLogs", ExportInstanceErrorLogsResponse.class);
    }

    /**
     *This API is used to export slow logs of an instance.
     * @param req ExportInstanceSlowQueriesRequest
     * @return ExportInstanceSlowQueriesResponse
     * @throws TencentCloudSDKException
     */
    public ExportInstanceSlowQueriesResponse ExportInstanceSlowQueries(ExportInstanceSlowQueriesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ExportInstanceSlowQueries", ExportInstanceSlowQueriesResponse.class);
    }

    /**
     *Export resource package usage details
     * @param req ExportResourcePackageDeductDetailsRequest
     * @return ExportResourcePackageDeductDetailsResponse
     * @throws TencentCloudSDKException
     */
    public ExportResourcePackageDeductDetailsResponse ExportResourcePackageDeductDetails(ExportResourcePackageDeductDetailsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ExportResourcePackageDeductDetails", ExportResourcePackageDeductDetailsResponse.class);
    }

    /**
     *This API is used to grant account permissions in batches.
     * @param req GrantAccountPrivilegesRequest
     * @return GrantAccountPrivilegesResponse
     * @throws TencentCloudSDKException
     */
    public GrantAccountPrivilegesResponse GrantAccountPrivileges(GrantAccountPrivilegesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GrantAccountPrivileges", GrantAccountPrivilegesResponse.class);
    }

    /**
     *This API is used to query the price of a newly purchased cluster.
     * @param req InquirePriceCreateRequest
     * @return InquirePriceCreateResponse
     * @throws TencentCloudSDKException
     */
    public InquirePriceCreateResponse InquirePriceCreate(InquirePriceCreateRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "InquirePriceCreate", InquirePriceCreateResponse.class);
    }

    /**
     *Inquires about the price of changing the configuration of a prepaid cluster
     * @param req InquirePriceModifyRequest
     * @return InquirePriceModifyResponse
     * @throws TencentCloudSDKException
     */
    public InquirePriceModifyResponse InquirePriceModify(InquirePriceModifyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "InquirePriceModify", InquirePriceModifyResponse.class);
    }

    /**
     *This API is used to batch inquire prices.
     * @param req InquirePriceMultiSpecRequest
     * @return InquirePriceMultiSpecResponse
     * @throws TencentCloudSDKException
     */
    public InquirePriceMultiSpecResponse InquirePriceMultiSpec(InquirePriceMultiSpecRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "InquirePriceMultiSpec", InquirePriceMultiSpecResponse.class);
    }

    /**
     *This API is used to query the renewal price of a cluster.
     * @param req InquirePriceRenewRequest
     * @return InquirePriceRenewResponse
     * @throws TencentCloudSDKException
     */
    public InquirePriceRenewResponse InquirePriceRenew(InquirePriceRenewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "InquirePriceRenew", InquirePriceRenewResponse.class);
    }

    /**
     *This API is used to isolate a cluster.
     * @param req IsolateClusterRequest
     * @return IsolateClusterResponse
     * @throws TencentCloudSDKException
     */
    public IsolateClusterResponse IsolateCluster(IsolateClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "IsolateCluster", IsolateClusterResponse.class);
    }

    /**
     *This API is used to isolate an instance.
     * @param req IsolateInstanceRequest
     * @return IsolateInstanceResponse
     * @throws TencentCloudSDKException
     */
    public IsolateInstanceResponse IsolateInstance(IsolateInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "IsolateInstance", IsolateInstanceResponse.class);
    }

    /**
     *Isolate a TDSQL-C analysis cluster
     * @param req IsolateLibraDBClusterRequest
     * @return IsolateLibraDBClusterResponse
     * @throws TencentCloudSDKException
     */
    public IsolateLibraDBClusterResponse IsolateLibraDBCluster(IsolateLibraDBClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "IsolateLibraDBCluster", IsolateLibraDBClusterResponse.class);
    }

    /**
     *This API is used to isolate a read-only analysis engine instance.
     * @param req IsolateLibraDBInstanceRequest
     * @return IsolateLibraDBInstanceResponse
     * @throws TencentCloudSDKException
     */
    public IsolateLibraDBInstanceResponse IsolateLibraDBInstance(IsolateLibraDBInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "IsolateLibraDBInstance", IsolateLibraDBInstanceResponse.class);
    }

    /**
     *This API is used to modify database account description information.
     * @param req ModifyAccountDescriptionRequest
     * @return ModifyAccountDescriptionResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAccountDescriptionResponse ModifyAccountDescription(ModifyAccountDescriptionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAccountDescription", ModifyAccountDescriptionResponse.class);
    }

    /**
     *This API is used to modify the account host.
     * @param req ModifyAccountHostRequest
     * @return ModifyAccountHostResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAccountHostResponse ModifyAccountHost(ModifyAccountHostRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAccountHost", ModifyAccountHostResponse.class);
    }

    /**
     *This API is used to modify account database/table permissions.
     * @param req ModifyAccountPrivilegesRequest
     * @return ModifyAccountPrivilegesResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAccountPrivilegesResponse ModifyAccountPrivileges(ModifyAccountPrivilegesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAccountPrivileges", ModifyAccountPrivilegesResponse.class);
    }

    /**
     *This API is used to modify an audit rule template.
     * @param req ModifyAuditRuleTemplatesRequest
     * @return ModifyAuditRuleTemplatesResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAuditRuleTemplatesResponse ModifyAuditRuleTemplates(ModifyAuditRuleTemplatesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAuditRuleTemplates", ModifyAuditRuleTemplatesResponse.class);
    }

    /**
     *This API is used to modify the audit log retention period, audit rules, and other service settings of CDB.
     * @param req ModifyAuditServiceRequest
     * @return ModifyAuditServiceResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAuditServiceResponse ModifyAuditService(ModifyAuditServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAuditService", ModifyAuditServiceResponse.class);
    }

    /**
     *This API is used to modify the backup configuration of a specified cluster.
     * @param req ModifyBackupConfigRequest
     * @return ModifyBackupConfigResponse
     * @throws TencentCloudSDKException
     */
    public ModifyBackupConfigResponse ModifyBackupConfig(ModifyBackupConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyBackupConfig", ModifyBackupConfigResponse.class);
    }

    /**
     *This API is used to modify the backup file download access restrictions for users in the current region. It can be set to allow downloads from both private and public networks, only private networks, or designated VPCs and IPs within the private network.
     * @param req ModifyBackupDownloadRestrictionRequest
     * @return ModifyBackupDownloadRestrictionResponse
     * @throws TencentCloudSDKException
     */
    public ModifyBackupDownloadRestrictionResponse ModifyBackupDownloadRestriction(ModifyBackupDownloadRestrictionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyBackupDownloadRestriction", ModifyBackupDownloadRestrictionResponse.class);
    }

    /**
     *This API is used to modify the download source limits for backup files of a user in the current region. It can be set to allow downloads from both private and public networks, only from a private network, or from designated VPCs and IPs within a private network.
     * @param req ModifyBackupDownloadUserRestrictionRequest
     * @return ModifyBackupDownloadUserRestrictionResponse
     * @throws TencentCloudSDKException
     */
    public ModifyBackupDownloadUserRestrictionResponse ModifyBackupDownloadUserRestriction(ModifyBackupDownloadUserRestrictionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyBackupDownloadUserRestriction", ModifyBackupDownloadUserRestrictionResponse.class);
    }

    /**
     *This API is used to modify the backup file remark name.
     * @param req ModifyBackupNameRequest
     * @return ModifyBackupNameResponse
     * @throws TencentCloudSDKException
     */
    public ModifyBackupNameResponse ModifyBackupName(ModifyBackupNameRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyBackupName", ModifyBackupNameResponse.class);
    }

    /**
     *This API is used to modify the Binlog configuration.
     * @param req ModifyBinlogConfigRequest
     * @return ModifyBinlogConfigResponse
     * @throws TencentCloudSDKException
     */
    public ModifyBinlogConfigResponse ModifyBinlogConfig(ModifyBinlogConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyBinlogConfig", ModifyBinlogConfigResponse.class);
    }

    /**
     *This API is used to modify the retention days of cluster binlogs.
     * @param req ModifyBinlogSaveDaysRequest
     * @return ModifyBinlogSaveDaysResponse
     * @throws TencentCloudSDKException
     */
    public ModifyBinlogSaveDaysResponse ModifyBinlogSaveDays(ModifyBinlogSaveDaysRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyBinlogSaveDays", ModifyBinlogSaveDaysResponse.class);
    }

    /**
     *Modify the configuration for automatically copying cluster Binlog and RedoLog to the safe.
     * @param req ModifyClusterBinlogRedoLogAutoCopyVaultRequest
     * @return ModifyClusterBinlogRedoLogAutoCopyVaultResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterBinlogRedoLogAutoCopyVaultResponse ModifyClusterBinlogRedoLogAutoCopyVault(ModifyClusterBinlogRedoLogAutoCopyVaultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterBinlogRedoLogAutoCopyVault", ModifyClusterBinlogRedoLogAutoCopyVaultResponse.class);
    }

    /**
     *This API is used to modify account authorization for a database.
     * @param req ModifyClusterDatabaseRequest
     * @return ModifyClusterDatabaseResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterDatabaseResponse ModifyClusterDatabase(ModifyClusterDatabaseRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterDatabase", ModifyClusterDatabaseResponse.class);
    }

    /**
     *Toggle global encryption
     * @param req ModifyClusterGlobalEncryptionRequest
     * @return ModifyClusterGlobalEncryptionResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterGlobalEncryptionResponse ModifyClusterGlobalEncryption(ModifyClusterGlobalEncryptionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterGlobalEncryption", ModifyClusterGlobalEncryptionResponse.class);
    }

    /**
     *Modify cluster
     * @param req ModifyClusterLevelRequest
     * @return ModifyClusterLevelResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterLevelResponse ModifyClusterLevel(ModifyClusterLevelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterLevel", ModifyClusterLevelResponse.class);
    }

    /**
     *This API is used to modify cluster names.
     * @param req ModifyClusterNameRequest
     * @return ModifyClusterNameResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterNameResponse ModifyClusterName(ModifyClusterNameRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterName", ModifyClusterNameResponse.class);
    }

    /**
     *This API is used to modify cluster parameters.
     * @param req ModifyClusterParamRequest
     * @return ModifyClusterParamResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterParamResponse ModifyClusterParam(ModifyClusterParamRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterParam", ModifyClusterParamResponse.class);
    }

    /**
     *This API is used to modify or enable cluster password complexity.
     * @param req ModifyClusterPasswordComplexityRequest
     * @return ModifyClusterPasswordComplexityResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterPasswordComplexityResponse ModifyClusterPasswordComplexity(ModifyClusterPasswordComplexityRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterPasswordComplexity", ModifyClusterPasswordComplexityResponse.class);
    }

    /**
     *This API is used to modify the read-only switch of a cluster.
     * @param req ModifyClusterReadOnlyRequest
     * @return ModifyClusterReadOnlyResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterReadOnlyResponse ModifyClusterReadOnly(ModifyClusterReadOnlyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterReadOnly", ModifyClusterReadOnlyResponse.class);
    }

    /**
     *This API is used to modify the replica AZ of a cluster.
     * @param req ModifyClusterSlaveZoneRequest
     * @return ModifyClusterSlaveZoneResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClusterSlaveZoneResponse ModifyClusterSlaveZone(ModifyClusterSlaveZoneRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClusterSlaveZone", ModifyClusterSlaveZoneResponse.class);
    }

    /**
     *This API is used to modify the security group bound to the instance.
     * @param req ModifyDBInstanceSecurityGroupsRequest
     * @return ModifyDBInstanceSecurityGroupsResponse
     * @throws TencentCloudSDKException
     */
    public ModifyDBInstanceSecurityGroupsResponse ModifyDBInstanceSecurityGroups(ModifyDBInstanceSecurityGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyDBInstanceSecurityGroups", ModifyDBInstanceSecurityGroupsResponse.class);
    }

    /**
     *This API is used to modify instance name.
     * @param req ModifyInstanceNameRequest
     * @return ModifyInstanceNameResponse
     * @throws TencentCloudSDKException
     */
    public ModifyInstanceNameResponse ModifyInstanceName(ModifyInstanceNameRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyInstanceName", ModifyInstanceNameResponse.class);
    }

    /**
     *This API is used to modify instance parameters.
     * @param req ModifyInstanceParamRequest
     * @return ModifyInstanceParamResponse
     * @throws TencentCloudSDKException
     */
    public ModifyInstanceParamResponse ModifyInstanceParam(ModifyInstanceParamRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyInstanceParam", ModifyInstanceParamResponse.class);
    }

    /**
     *This API is used to modify the upgrade time limit for the kernel minor version of an instance.
     * @param req ModifyInstanceUpgradeLimitDaysRequest
     * @return ModifyInstanceUpgradeLimitDaysResponse
     * @throws TencentCloudSDKException
     */
    public ModifyInstanceUpgradeLimitDaysResponse ModifyInstanceUpgradeLimitDays(ModifyInstanceUpgradeLimitDaysRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyInstanceUpgradeLimitDays", ModifyInstanceUpgradeLimitDaysResponse.class);
    }

    /**
     *This API is used to modify the account description of an analysis cluster.
     * @param req ModifyLibraDBClusterAccountDescriptionRequest
     * @return ModifyLibraDBClusterAccountDescriptionResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLibraDBClusterAccountDescriptionResponse ModifyLibraDBClusterAccountDescription(ModifyLibraDBClusterAccountDescriptionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLibraDBClusterAccountDescription", ModifyLibraDBClusterAccountDescriptionResponse.class);
    }

    /**
     *This API is used to modify the login host info of an analysis cluster account.
     * @param req ModifyLibraDBClusterAccountHostRequest
     * @return ModifyLibraDBClusterAccountHostResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLibraDBClusterAccountHostResponse ModifyLibraDBClusterAccountHost(ModifyLibraDBClusterAccountHostRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLibraDBClusterAccountHost", ModifyLibraDBClusterAccountHostResponse.class);
    }

    /**
     *This API is used to modify account permissions of an analysis cluster.
     * @param req ModifyLibraDBClusterAccountPrivilegeRequest
     * @return ModifyLibraDBClusterAccountPrivilegeResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLibraDBClusterAccountPrivilegeResponse ModifyLibraDBClusterAccountPrivilege(ModifyLibraDBClusterAccountPrivilegeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLibraDBClusterAccountPrivilege", ModifyLibraDBClusterAccountPrivilegeResponse.class);
    }

    /**
     *This API is used to modify the data source of a TDSQL-C analytical cluster.
     * @param req ModifyLibraDBClusterDataSourceRequest
     * @return ModifyLibraDBClusterDataSourceResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLibraDBClusterDataSourceResponse ModifyLibraDBClusterDataSource(ModifyLibraDBClusterDataSourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLibraDBClusterDataSource", ModifyLibraDBClusterDataSourceResponse.class);
    }

    /**
     *Modify the analytical cluster name
     * @param req ModifyLibraDBClusterNameRequest
     * @return ModifyLibraDBClusterNameResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLibraDBClusterNameResponse ModifyLibraDBClusterName(ModifyLibraDBClusterNameRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLibraDBClusterName", ModifyLibraDBClusterNameResponse.class);
    }

    /**
     *Modifies the project ID of an analysis cluster
     * @param req ModifyLibraDBClusterProjectRequest
     * @return ModifyLibraDBClusterProjectResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLibraDBClusterProjectResponse ModifyLibraDBClusterProject(ModifyLibraDBClusterProjectRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLibraDBClusterProject", ModifyLibraDBClusterProjectResponse.class);
    }

    /**
     *This API is used to modify the sync objects of an analysis cluster.
     * @param req ModifyLibraDBClusterReplicationObjectRequest
     * @return ModifyLibraDBClusterReplicationObjectResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLibraDBClusterReplicationObjectResponse ModifyLibraDBClusterReplicationObject(ModifyLibraDBClusterReplicationObjectRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLibraDBClusterReplicationObject", ModifyLibraDBClusterReplicationObjectResponse.class);
    }

    /**
     *This API is used to modify the automatic forwarding parameters of a read-only analysis instance.
     * @param req ModifyLibraDBForwardConfigRequest
     * @return ModifyLibraDBForwardConfigResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLibraDBForwardConfigResponse ModifyLibraDBForwardConfig(ModifyLibraDBForwardConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLibraDBForwardConfig", ModifyLibraDBForwardConfigResponse.class);
    }

    /**
     *This API is used to modify the maintenance time configuration.
     * @param req ModifyMaintainPeriodConfigRequest
     * @return ModifyMaintainPeriodConfigResponse
     * @throws TencentCloudSDKException
     */
    public ModifyMaintainPeriodConfigResponse ModifyMaintainPeriodConfig(ModifyMaintainPeriodConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyMaintainPeriodConfig", ModifyMaintainPeriodConfigResponse.class);
    }

    /**
     *This API is used to modify user parameter templates.
     * @param req ModifyParamTemplateRequest
     * @return ModifyParamTemplateResponse
     * @throws TencentCloudSDKException
     */
    public ModifyParamTemplateResponse ModifyParamTemplate(ModifyParamTemplateRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyParamTemplate", ModifyParamTemplateResponse.class);
    }

    /**
     *This API is used to modify the description of a database proxy.
     * @param req ModifyProxyDescRequest
     * @return ModifyProxyDescResponse
     * @throws TencentCloudSDKException
     */
    public ModifyProxyDescResponse ModifyProxyDesc(ModifyProxyDescRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyProxyDesc", ModifyProxyDescResponse.class);
    }

    /**
     *This API is used to configure read-write separation for database proxy.
     * @param req ModifyProxyRwSplitRequest
     * @return ModifyProxyRwSplitResponse
     * @throws TencentCloudSDKException
     */
    public ModifyProxyRwSplitResponse ModifyProxyRwSplit(ModifyProxyRwSplitRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyProxyRwSplit", ModifyProxyRwSplitResponse.class);
    }

    /**
     *This API is used to modify the binding relationship between a resource package and clusters.
     * @param req ModifyResourcePackageClustersRequest
     * @return ModifyResourcePackageClustersResponse
     * @throws TencentCloudSDKException
     */
    public ModifyResourcePackageClustersResponse ModifyResourcePackageClusters(ModifyResourcePackageClustersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyResourcePackageClusters", ModifyResourcePackageClustersResponse.class);
    }

    /**
     *This API is used to modify resource package name.
     * @param req ModifyResourcePackageNameRequest
     * @return ModifyResourcePackageNameResponse
     * @throws TencentCloudSDKException
     */
    public ModifyResourcePackageNameResponse ModifyResourcePackageName(ModifyResourcePackageNameRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyResourcePackageName", ModifyResourcePackageNameResponse.class);
    }

    /**
     *Modify the deduction priority of bound resource packages.
     * @param req ModifyResourcePackagesDeductionPriorityRequest
     * @return ModifyResourcePackagesDeductionPriorityResponse
     * @throws TencentCloudSDKException
     */
    public ModifyResourcePackagesDeductionPriorityResponse ModifyResourcePackagesDeductionPriority(ModifyResourcePackagesDeductionPriorityRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyResourcePackagesDeductionPriority", ModifyResourcePackagesDeductionPriorityResponse.class);
    }

    /**
     *This API is used to replace an SSL certificate.
     * @param req ModifySSLRequest
     * @return ModifySSLResponse
     * @throws TencentCloudSDKException
     */
    public ModifySSLResponse ModifySSL(ModifySSLRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifySSL", ModifySSLResponse.class);
    }

    /**
     *Modify a serverless policy
     * @param req ModifyServerlessStrategyRequest
     * @return ModifyServerlessStrategyResponse
     * @throws TencentCloudSDKException
     */
    public ModifyServerlessStrategyResponse ModifyServerlessStrategy(ModifyServerlessStrategyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyServerlessStrategy", ModifyServerlessStrategyResponse.class);
    }

    /**
     *This API is used to modify the cross-region configuration for snapshot backup of a specified cluster.
     * @param req ModifySnapBackupCrossRegionConfigRequest
     * @return ModifySnapBackupCrossRegionConfigResponse
     * @throws TencentCloudSDKException
     */
    public ModifySnapBackupCrossRegionConfigResponse ModifySnapBackupCrossRegionConfig(ModifySnapBackupCrossRegionConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifySnapBackupCrossRegionConfig", ModifySnapBackupCrossRegionConfigResponse.class);
    }

    /**
     *Modify the configuration of a backup safe, including the name, description, retention duration, encryption key, and lock time.
     * @param req ModifyVaultRequest
     * @return ModifyVaultResponse
     * @throws TencentCloudSDKException
     */
    public ModifyVaultResponse ModifyVault(ModifyVaultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyVault", ModifyVaultResponse.class);
    }

    /**
     *This API is used to modify the ip and port of an instance group.
     * @param req ModifyVipVportRequest
     * @return ModifyVipVportResponse
     * @throws TencentCloudSDKException
     */
    public ModifyVipVportResponse ModifyVipVport(ModifyVipVportRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyVipVport", ModifyVipVportResponse.class);
    }

    /**
     *This API is used to terminate clusters.
     * @param req OfflineClusterRequest
     * @return OfflineClusterResponse
     * @throws TencentCloudSDKException
     */
    public OfflineClusterResponse OfflineCluster(OfflineClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OfflineCluster", OfflineClusterResponse.class);
    }

    /**
     *This API is used to destroy an instance.
     * @param req OfflineInstanceRequest
     * @return OfflineInstanceResponse
     * @throws TencentCloudSDKException
     */
    public OfflineInstanceResponse OfflineInstance(OfflineInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OfflineInstance", OfflineInstanceResponse.class);
    }

    /**
     *This API is used to decommission an analysis cluster.
     * @param req OfflineLibraDBClusterRequest
     * @return OfflineLibraDBClusterResponse
     * @throws TencentCloudSDKException
     */
    public OfflineLibraDBClusterResponse OfflineLibraDBCluster(OfflineLibraDBClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OfflineLibraDBCluster", OfflineLibraDBClusterResponse.class);
    }

    /**
     *This API is used to decommission a read-only analysis engine instance.
     * @param req OfflineLibraDBInstanceRequest
     * @return OfflineLibraDBInstanceResponse
     * @throws TencentCloudSDKException
     */
    public OfflineLibraDBInstanceResponse OfflineLibraDBInstance(OfflineLibraDBInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OfflineLibraDBInstance", OfflineLibraDBInstanceResponse.class);
    }

    /**
     *This API is used to enable the AI optimizer switch for an instance.
     * @param req OpenAIOptimizerRequest
     * @return OpenAIOptimizerResponse
     * @throws TencentCloudSDKException
     */
    public OpenAIOptimizerResponse OpenAIOptimizer(OpenAIOptimizerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenAIOptimizer", OpenAIOptimizerResponse.class);
    }

    /**
     *This API is used to enable the database audit service for an instance.
     * @param req OpenAuditServiceRequest
     * @return OpenAuditServiceResponse
     * @throws TencentCloudSDKException
     */
    public OpenAuditServiceResponse OpenAuditService(OpenAuditServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenAuditService", OpenAuditServiceResponse.class);
    }

    /**
     *This API is used to enable the custom password complexity feature.
     * @param req OpenClusterPasswordComplexityRequest
     * @return OpenClusterPasswordComplexityResponse
     * @throws TencentCloudSDKException
     */
    public OpenClusterPasswordComplexityResponse OpenClusterPasswordComplexity(OpenClusterPasswordComplexityRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenClusterPasswordComplexity", OpenClusterPasswordComplexityResponse.class);
    }

    /**
     *This API is used to enable read-only instance group access.
     * @param req OpenClusterReadOnlyInstanceGroupAccessRequest
     * @return OpenClusterReadOnlyInstanceGroupAccessResponse
     * @throws TencentCloudSDKException
     */
    public OpenClusterReadOnlyInstanceGroupAccessResponse OpenClusterReadOnlyInstanceGroupAccess(OpenClusterReadOnlyInstanceGroupAccessRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenClusterReadOnlyInstanceGroupAccess", OpenClusterReadOnlyInstanceGroupAccessResponse.class);
    }

    /**
     *Enable transparent encryption for the cluster.
     * @param req OpenClusterTransparentEncryptRequest
     * @return OpenClusterTransparentEncryptResponse
     * @throws TencentCloudSDKException
     */
    public OpenClusterTransparentEncryptResponse OpenClusterTransparentEncrypt(OpenClusterTransparentEncryptRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenClusterTransparentEncrypt", OpenClusterTransparentEncryptResponse.class);
    }

    /**
     *This API is used to enable dedicated access groups for read-only instances.
     * @param req OpenReadOnlyInstanceExclusiveAccessRequest
     * @return OpenReadOnlyInstanceExclusiveAccessResponse
     * @throws TencentCloudSDKException
     */
    public OpenReadOnlyInstanceExclusiveAccessResponse OpenReadOnlyInstanceExclusiveAccess(OpenReadOnlyInstanceExclusiveAccessRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenReadOnlyInstanceExclusiveAccess", OpenReadOnlyInstanceExclusiveAccessResponse.class);
    }

    /**
     *This API is used to enable SSL encryption.
     * @param req OpenSSLRequest
     * @return OpenSSLResponse
     * @throws TencentCloudSDKException
     */
    public OpenSSLResponse OpenSSL(OpenSSLRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenSSL", OpenSSLResponse.class);
    }

    /**
     *This API is used to enable public network access.
     * @param req OpenWanRequest
     * @return OpenWanResponse
     * @throws TencentCloudSDKException
     */
    public OpenWanResponse OpenWan(OpenWanRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "OpenWan", OpenWanResponse.class);
    }

    /**
     *This API is used to suspend a serverless cluster.
     * @param req PauseServerlessRequest
     * @return PauseServerlessResponse
     * @throws TencentCloudSDKException
     */
    public PauseServerlessResponse PauseServerless(PauseServerlessRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "PauseServerless", PauseServerlessResponse.class);
    }

    /**
     *This API is used to refund a resource package.
     * @param req RefundResourcePackageRequest
     * @return RefundResourcePackageResponse
     * @throws TencentCloudSDKException
     */
    public RefundResourcePackageResponse RefundResourcePackage(RefundResourcePackageRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RefundResourcePackage", RefundResourcePackageResponse.class);
    }

    /**
     *This API is used to load balance database proxy.
     * @param req ReloadBalanceProxyNodeRequest
     * @return ReloadBalanceProxyNodeResponse
     * @throws TencentCloudSDKException
     */
    public ReloadBalanceProxyNodeResponse ReloadBalanceProxyNode(ReloadBalanceProxyNodeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ReloadBalanceProxyNode", ReloadBalanceProxyNodeResponse.class);
    }

    /**
     *This API is used to disable multi-AZ deployment for a cluster.
     * @param req RemoveClusterSlaveZoneRequest
     * @return RemoveClusterSlaveZoneResponse
     * @throws TencentCloudSDKException
     */
    public RemoveClusterSlaveZoneResponse RemoveClusterSlaveZone(RemoveClusterSlaveZoneRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RemoveClusterSlaveZone", RemoveClusterSlaveZoneResponse.class);
    }

    /**
     *Renew a cluster
     * @param req RenewClustersRequest
     * @return RenewClustersResponse
     * @throws TencentCloudSDKException
     */
    public RenewClustersResponse RenewClusters(RenewClustersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RenewClusters", RenewClustersResponse.class);
    }

    /**
     *Renews an analysis cluster
     * @param req RenewLibraDBClustersRequest
     * @return RenewLibraDBClustersResponse
     * @throws TencentCloudSDKException
     */
    public RenewLibraDBClustersResponse RenewLibraDBClusters(RenewLibraDBClustersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RenewLibraDBClusters", RenewLibraDBClustersResponse.class);
    }

    /**
     *Replay instance audit logs
     * @param req ReplayInstanceAuditLogRequest
     * @return ReplayInstanceAuditLogResponse
     * @throws TencentCloudSDKException
     */
    public ReplayInstanceAuditLogResponse ReplayInstanceAuditLog(ReplayInstanceAuditLogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ReplayInstanceAuditLog", ReplayInstanceAuditLogResponse.class);
    }

    /**
     *This API is used to modify database account passwords.
     * @param req ResetAccountPasswordRequest
     * @return ResetAccountPasswordResponse
     * @throws TencentCloudSDKException
     */
    public ResetAccountPasswordResponse ResetAccountPassword(ResetAccountPasswordRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ResetAccountPassword", ResetAccountPasswordResponse.class);
    }

    /**
     *Modifies the account password of an analysis cluster
     * @param req ResetLibraDBClusterAccountPasswordRequest
     * @return ResetLibraDBClusterAccountPasswordResponse
     * @throws TencentCloudSDKException
     */
    public ResetLibraDBClusterAccountPasswordResponse ResetLibraDBClusterAccountPassword(ResetLibraDBClusterAccountPasswordRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ResetLibraDBClusterAccountPassword", ResetLibraDBClusterAccountPasswordResponse.class);
    }

    /**
     *This API is used to reboot an instance.
     * @param req RestartInstanceRequest
     * @return RestartInstanceResponse
     * @throws TencentCloudSDKException
     */
    public RestartInstanceResponse RestartInstance(RestartInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RestartInstance", RestartInstanceResponse.class);
    }

    /**
     *Restart the read-only analysis engine
     * @param req RestartLibraDBInstanceRequest
     * @return RestartLibraDBInstanceResponse
     * @throws TencentCloudSDKException
     */
    public RestartLibraDBInstanceResponse RestartLibraDBInstance(RestartLibraDBInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RestartLibraDBInstance", RestartLibraDBInstanceResponse.class);
    }

    /**
     *This API is used to resume a serverless cluster.
     * @param req ResumeServerlessRequest
     * @return ResumeServerlessResponse
     * @throws TencentCloudSDKException
     */
    public ResumeServerlessResponse ResumeServerless(ResumeServerlessRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ResumeServerless", ResumeServerlessResponse.class);
    }

    /**
     *This API is used to roll back a cluster.
     * @param req RollBackClusterRequest
     * @return RollBackClusterResponse
     * @throws TencentCloudSDKException
     */
    public RollBackClusterResponse RollBackCluster(RollBackClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RollBackCluster", RollBackClusterResponse.class);
    }

    /**
     *This API is used to roll back to a new cluster.
     * @param req RollbackToNewClusterRequest
     * @return RollbackToNewClusterResponse
     * @throws TencentCloudSDKException
     */
    public RollbackToNewClusterResponse RollbackToNewCluster(RollbackToNewClusterRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RollbackToNewCluster", RollbackToNewClusterResponse.class);
    }

    /**
     *This API is used to search the cluster database list.
     * @param req SearchClusterDatabasesRequest
     * @return SearchClusterDatabasesResponse
     * @throws TencentCloudSDKException
     */
    public SearchClusterDatabasesResponse SearchClusterDatabases(SearchClusterDatabasesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SearchClusterDatabases", SearchClusterDatabasesResponse.class);
    }

    /**
     *This API is used to search the cluster data table list.
     * @param req SearchClusterTablesRequest
     * @return SearchClusterTablesResponse
     * @throws TencentCloudSDKException
     */
    public SearchClusterTablesResponse SearchClusterTables(SearchClusterTablesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SearchClusterTables", SearchClusterTablesResponse.class);
    }

    /**
     *This API is used to convert a standard cluster into a Serverless cluster.
     * @param req SetInstanceServerlessQuotaRequest
     * @return SetInstanceServerlessQuotaResponse
     * @throws TencentCloudSDKException
     */
    public SetInstanceServerlessQuotaResponse SetInstanceServerlessQuota(SetInstanceServerlessQuotaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SetInstanceServerlessQuota", SetInstanceServerlessQuotaResponse.class);
    }

    /**
     *Set whether to renew a TDSQL-C analysis cluster
     * @param req SetLibraDBClusterRenewFlagRequest
     * @return SetLibraDBClusterRenewFlagResponse
     * @throws TencentCloudSDKException
     */
    public SetLibraDBClusterRenewFlagResponse SetLibraDBClusterRenewFlag(SetLibraDBClusterRenewFlagRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SetLibraDBClusterRenewFlag", SetLibraDBClusterRenewFlagResponse.class);
    }

    /**
     *This API is used to set the auto-renewal feature of an instance.
     * @param req SetRenewFlagRequest
     * @return SetRenewFlagResponse
     * @throws TencentCloudSDKException
     */
    public SetRenewFlagResponse SetRenewFlag(SetRenewFlagRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SetRenewFlag", SetRenewFlagResponse.class);
    }

    /**
     *This API is used to enable log delivery.
     * @param req StartCLSDeliveryRequest
     * @return StartCLSDeliveryResponse
     * @throws TencentCloudSDKException
     */
    public StartCLSDeliveryResponse StartCLSDelivery(StartCLSDeliveryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "StartCLSDelivery", StartCLSDeliveryResponse.class);
    }

    /**
     *This API is used to disable the log delivery feature.
     * @param req StopCLSDeliveryRequest
     * @return StopCLSDeliveryResponse
     * @throws TencentCloudSDKException
     */
    public StopCLSDeliveryResponse StopCLSDelivery(StopCLSDeliveryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "StopCLSDelivery", StopCLSDeliveryResponse.class);
    }

    /**
     *This API is used to replace the cluster vpc.
     * @param req SwitchClusterVpcRequest
     * @return SwitchClusterVpcResponse
     * @throws TencentCloudSDKException
     */
    public SwitchClusterVpcResponse SwitchClusterVpc(SwitchClusterVpcRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SwitchClusterVpc", SwitchClusterVpcResponse.class);
    }

    /**
     *This API is used to switch the primary and secondary AZs of a cluster.
     * @param req SwitchClusterZoneRequest
     * @return SwitchClusterZoneResponse
     * @throws TencentCloudSDKException
     */
    public SwitchClusterZoneResponse SwitchClusterZone(SwitchClusterZoneRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SwitchClusterZone", SwitchClusterZoneResponse.class);
    }

    /**
     *This API is used to replace the vpc of a database proxy.
     * @param req SwitchProxyVpcRequest
     * @return SwitchProxyVpcResponse
     * @throws TencentCloudSDKException
     */
    public SwitchProxyVpcResponse SwitchProxyVpc(SwitchProxyVpcRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SwitchProxyVpc", SwitchProxyVpcResponse.class);
    }

    /**
     *This API is used to convert a prepaid cluster to a postpaid cluster.
     * @param req TransferClusterPrepayToPostpayRequest
     * @return TransferClusterPrepayToPostpayResponse
     * @throws TencentCloudSDKException
     */
    public TransferClusterPrepayToPostpayResponse TransferClusterPrepayToPostpay(TransferClusterPrepayToPostpayRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "TransferClusterPrepayToPostpay", TransferClusterPrepayToPostpayResponse.class);
    }

    /**
     *This API is used to initiate cross-AZ migration.
     * @param req TransferClusterZoneRequest
     * @return TransferClusterZoneResponse
     * @throws TencentCloudSDKException
     */
    public TransferClusterZoneResponse TransferClusterZone(TransferClusterZoneRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "TransferClusterZone", TransferClusterZoneResponse.class);
    }

    /**
     *This API is used to convert prepaid storage to postpaid storage.
     * @param req TransferStoragePrepayToPostpayRequest
     * @return TransferStoragePrepayToPostpayResponse
     * @throws TencentCloudSDKException
     */
    public TransferStoragePrepayToPostpayResponse TransferStoragePrepayToPostpay(TransferStoragePrepayToPostpayRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "TransferStoragePrepayToPostpay", TransferStoragePrepayToPostpayResponse.class);
    }

    /**
     *This API is used to unbind resource packages from clusters.
     * @param req UnbindClusterResourcePackagesRequest
     * @return UnbindClusterResourcePackagesResponse
     * @throws TencentCloudSDKException
     */
    public UnbindClusterResourcePackagesResponse UnbindClusterResourcePackages(UnbindClusterResourcePackagesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UnbindClusterResourcePackages", UnbindClusterResourcePackagesResponse.class);
    }

    /**
     *This API is used to update the kernel minor version.
     * @param req UpgradeClusterVersionRequest
     * @return UpgradeClusterVersionResponse
     * @throws TencentCloudSDKException
     */
    public UpgradeClusterVersionResponse UpgradeClusterVersion(UpgradeClusterVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpgradeClusterVersion", UpgradeClusterVersionResponse.class);
    }

    /**
     *This API is used to upgrade or downgrade the configuration of an instance.
     * @param req UpgradeInstanceRequest
     * @return UpgradeInstanceResponse
     * @throws TencentCloudSDKException
     */
    public UpgradeInstanceResponse UpgradeInstance(UpgradeInstanceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpgradeInstance", UpgradeInstanceResponse.class);
    }

    /**
     *This API is used to upgrade the database proxy configuration.
     * @param req UpgradeProxyRequest
     * @return UpgradeProxyResponse
     * @throws TencentCloudSDKException
     */
    public UpgradeProxyResponse UpgradeProxy(UpgradeProxyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpgradeProxy", UpgradeProxyResponse.class);
    }

    /**
     *This API is used to upgrade the database proxy version.
     * @param req UpgradeProxyVersionRequest
     * @return UpgradeProxyVersionResponse
     * @throws TencentCloudSDKException
     */
    public UpgradeProxyVersionResponse UpgradeProxyVersion(UpgradeProxyVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpgradeProxyVersion", UpgradeProxyVersionResponse.class);
    }

}
