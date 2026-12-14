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
package com.tencentcloudapi.databuddy.v20260715;

import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.AbstractClient;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.JsonResponseModel;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.databuddy.v20260715.models.*;

public class DatabuddyClient extends AbstractClient{
    private static String endpoint = "databuddy.intl.tencentcloudapi.com";
    private static String service = "databuddy";
    private static String version = "2026-07-15";

    public DatabuddyClient(Credential credential, String region) {
        this(credential, region, new ClientProfile());
    }

    public DatabuddyClient(Credential credential, String region, ClientProfile profile) {
        super(DatabuddyClient.endpoint, DatabuddyClient.version, credential, region, profile);
    }

    /**
     *This API is used to add a console user. This is a console-level API and can only be called in the central region: for the China site, pass in `ap-guangzhou`; for the international site, pass in `ap-singapore`. Calling this API in other regions will return `UnsupportedRegion`.
     * @param req AddConsoleUsersRequest
     * @return AddConsoleUsersResponse
     * @throws TencentCloudSDKException
     */
    public AddConsoleUsersResponse AddConsoleUsers(AddConsoleUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddConsoleUsers", AddConsoleUsersResponse.class);
    }

    /**
     *This API is used to add a workspace user group.
     * @param req AddWorkspaceGroupsRequest
     * @return AddWorkspaceGroupsResponse
     * @throws TencentCloudSDKException
     */
    public AddWorkspaceGroupsResponse AddWorkspaceGroups(AddWorkspaceGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddWorkspaceGroups", AddWorkspaceGroupsResponse.class);
    }

    /**
     *This API is used to create user groups.
     * @param req AddWorkspaceUsersRequest
     * @return AddWorkspaceUsersResponse
     * @throws TencentCloudSDKException
     */
    public AddWorkspaceUsersResponse AddWorkspaceUsers(AddWorkspaceUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddWorkspaceUsers", AddWorkspaceUsersResponse.class);
    }

    /**
     *This API is used to tag multiple assets in batches, process them independently by asset dimension, and support simultaneous updates of asset-level tags and field-level tags.
     * @param req BatchAttachAssetTagRequest
     * @return BatchAttachAssetTagResponse
     * @throws TencentCloudSDKException
     */
    public BatchAttachAssetTagResponse BatchAttachAssetTag(BatchAttachAssetTagRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BatchAttachAssetTag", BatchAttachAssetTagResponse.class);
    }

    /**
     *This API is used to create an analysis space and bind four types of resources: TABLE, SEMANTIC_MODEL, ENTITY, and LOGICAL_VIEW. The backend validates the format of ResourceId and the validity of upstream resources by resource type. If the creation succeeds, AnalysisSpaceId is returned.
     * @param req CreateAnalysisSpaceRequest
     * @return CreateAnalysisSpaceResponse
     * @throws TencentCloudSDKException
     */
    public CreateAnalysisSpaceResponse CreateAnalysisSpace(CreateAnalysisSpaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAnalysisSpace", CreateAnalysisSpaceResponse.class);
    }

    /**
     *This API is used to create a data catalog.
     * @param req CreateCatalogRequest
     * @return CreateCatalogResponse
     * @throws TencentCloudSDKException
     */
    public CreateCatalogResponse CreateCatalog(CreateCatalogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCatalog", CreateCatalogResponse.class);
    }

    /**
     *This API is used to create a console user group. This is a console-level API and can only be called in central regions: for the China site, pass in ap-guangzhou; for the international site, pass in ap-singapore. If it is called in other regions, UnsupportedRegion will be returned.
     * @param req CreateConsoleGroupRequest
     * @return CreateConsoleGroupResponse
     * @throws TencentCloudSDKException
     */
    public CreateConsoleGroupResponse CreateConsoleGroup(CreateConsoleGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateConsoleGroup", CreateConsoleGroupResponse.class);
    }

    /**
     *This API is used to create an experiment. An experiment is a container for MLflow training tracking, used to hold training run records and logged models. It supports five types: MACHINE_LEARNING/CLASSIFICATION/REGRESSION/FORECASTING/AGENT. For AutoML types (classification/regression/time-series forecasting), AutoMlConf and TrainingData must also be passed in.
     * @param req CreateExperimentRequest
     * @return CreateExperimentResponse
     * @throws TencentCloudSDKException
     */
    public CreateExperimentResponse CreateExperiment(CreateExperimentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateExperiment", CreateExperimentResponse.class);
    }

    /**
     *This API is used to create a file (Notebook, SQL, Python, etc.) in the workspace file tree of Studio (unified development IDE). After successful creation, the complete metadata of the file is returned.

**Prerequisites**
1. The workspace corresponding to `WorkspaceId` exists, and the caller is a member of the workspace;
2. The parent folder corresponding to `ParentFolderPath` must exist, and the caller must have write permission on it (pass `/` for the root directory);
3. `FileName` must be unique within the same parent folder (including the file extension);
4. The extension of `FileName` must match `FileType` (`.ipynb` ↔ `NOTEBOOK_FILE`, `.sql` ↔ `SQL_FILE`);
5. To create a file with content, pass the content through `Storage` (for large files, use COS transfer; for small files, put the content in `Storage.Content`).
     * @param req CreateFileRequest
     * @return CreateFileResponse
     * @throws TencentCloudSDKException
     */
    public CreateFileResponse CreateFile(CreateFileRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateFile", CreateFileResponse.class);
    }

    /**
     *Create a folder
     * @param req CreateFolderRequest
     * @return CreateFolderResponse
     * @throws TencentCloudSDKException
     */
    public CreateFolderResponse CreateFolder(CreateFolderRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateFolder", CreateFolderResponse.class);
    }

    /**
     *This API is used to create a storage location.
Use case: This API is used to create a new storage location in a data lake warehouse.
     * @param req CreateLocationRequest
     * @return CreateLocationResponse
     * @throws TencentCloudSDKException
     */
    public CreateLocationResponse CreateLocation(CreateLocationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateLocation", CreateLocationResponse.class);
    }

    /**
     *This API is used to create a model.
     * @param req CreateModelRequest
     * @return CreateModelResponse
     * @throws TencentCloudSDKException
     */
    public CreateModelResponse CreateModel(CreateModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateModel", CreateModelResponse.class);
    }

    /**
     *This API is used to create a model version.
     * @param req CreateModelVersionRequest
     * @return CreateModelVersionResponse
     * @throws TencentCloudSDKException
     */
    public CreateModelVersionResponse CreateModelVersion(CreateModelVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateModelVersion", CreateModelVersionResponse.class);
    }

    /**
     *This API is used to create a SQL script.
     * @param req CreateQueryRequest
     * @return CreateQueryResponse
     * @throws TencentCloudSDKException
     */
    public CreateQueryResponse CreateQuery(CreateQueryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateQuery", CreateQueryResponse.class);
    }

    /**
     *This API is used to create a scheduled task.
     * @param req CreateScheduledTaskRequest
     * @return CreateScheduledTaskResponse
     * @throws TencentCloudSDKException
     */
    public CreateScheduledTaskResponse CreateScheduledTask(CreateScheduledTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateScheduledTask", CreateScheduledTaskResponse.class);
    }

    /**
     *This API is used to create a schema.
     * @param req CreateSchemaRequest
     * @return CreateSchemaResponse
     * @throws TencentCloudSDKException
     */
    public CreateSchemaResponse CreateSchema(CreateSchemaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateSchema", CreateSchemaResponse.class);
    }

    /**
     *This API is used to create tags and supports creating tags and their tag values in batches.
     * @param req CreateTagsRequest
     * @return CreateTagsResponse
     * @throws TencentCloudSDKException
     */
    public CreateTagsResponse CreateTags(CreateTagsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateTags", CreateTagsResponse.class);
    }

    /**
     *This API is used to create a volume.
     * @param req CreateVolumeRequest
     * @return CreateVolumeResponse
     * @throws TencentCloudSDKException
     */
    public CreateVolumeResponse CreateVolume(CreateVolumeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateVolume", CreateVolumeResponse.class);
    }

    /**
     *This API is used to create a workflow.
     * @param req CreateWorkflowRequest
     * @return CreateWorkflowResponse
     * @throws TencentCloudSDKException
     */
    public CreateWorkflowResponse CreateWorkflow(CreateWorkflowRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateWorkflow", CreateWorkflowResponse.class);
    }

    /**
     *This API is used to create a workspace. This is a console-level API and can only be called in central regions: for the China site, pass in ap-guangzhou; for the international site, pass in ap-singapore. If it is called in other regions, UnsupportedRegion will be returned.
     * @param req CreateWorkspaceRequest
     * @return CreateWorkspaceResponse
     * @throws TencentCloudSDKException
     */
    public CreateWorkspaceResponse CreateWorkspace(CreateWorkspaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateWorkspace", CreateWorkspaceResponse.class);
    }

    /**
     *Creates a workspace role
     * @param req CreateWorkspaceRoleRequest
     * @return CreateWorkspaceRoleResponse
     * @throws TencentCloudSDKException
     */
    public CreateWorkspaceRoleResponse CreateWorkspaceRole(CreateWorkspaceRoleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateWorkspaceRole", CreateWorkspaceRoleResponse.class);
    }

    /**
     *This API is used to delete an analysis space (soft delete). AnalysisSpaceId can be obtained through CreateAnalysisSpace, ListAnalysisSpaces, or GetAnalysisSpace.
     * @param req DeleteAnalysisSpaceRequest
     * @return DeleteAnalysisSpaceResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAnalysisSpaceResponse DeleteAnalysisSpace(DeleteAnalysisSpaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAnalysisSpace", DeleteAnalysisSpaceResponse.class);
    }

    /**
     *This API is used to delete a catalog.
     * @param req DeleteCatalogRequest
     * @return DeleteCatalogResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCatalogResponse DeleteCatalog(DeleteCatalogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCatalog", DeleteCatalogResponse.class);
    }

    /**
     *This API is used to delete a compute resource.
     * @param req DeleteComputeRequest
     * @return DeleteComputeResponse
     * @throws TencentCloudSDKException
     */
    public DeleteComputeResponse DeleteCompute(DeleteComputeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCompute", DeleteComputeResponse.class);
    }

    /**
     *This API is used to delete a console user group. This is a console-level API and can only be called in the central region: for the China site, pass in `ap-guangzhou`; for the international site, pass in `ap-singapore`. Calling this API in other regions will return `UnsupportedRegion`.
     * @param req DeleteConsoleGroupsRequest
     * @return DeleteConsoleGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DeleteConsoleGroupsResponse DeleteConsoleGroups(DeleteConsoleGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteConsoleGroups", DeleteConsoleGroupsResponse.class);
    }

    /**
     *This API is used to move a file to the recycle bin (soft delete) and clear the version records and execution result snapshots of the file.

**Prerequisites**
1. The file corresponding to `FileId` must exist and be in the active state;
2. The caller must have the delete permission on the file;
3. The file is not referenced by any workflow task.

**Error codes (the Module is `Studio` for all)**

| Error Code | InnerCode | Description | Suggestion |
| --- | --- | --- | --- |
| `MissingParameter.WorkspaceId` | 1030001 | `WorkspaceId` is missing. | Pass in `WorkspaceId`. |
| `MissingParameter.FileId` | 1030003 | `FileId` is missing. | Pass in `FileId`. |
| `InvalidParameterValue.FileType` | 1030102 | The value of `FileType` is not supported. | Set `FileType` to `FILE`, `NOTEBOOK_FILE`, or `SQL_FILE`. |
| `ResourceNotFound.FileNotFound` | 1030203 | The file does not exist or has been deleted. | Check `FileId`. |
| `ResourceInUse.FileReferencedByTask` | 1030204 | The file is referenced by a workflow task and cannot be deleted. | Remove the reference from the task before deleting the file. |
| `UnauthorizedOperation.FileDeleteDenied` | 1030303 | You do not have the delete permission on the file. | Contact the file owner or workspace administrator for authorization. |
| `InternalError` | 1030900 | An internal service error occurred. | Contact support with the RequestId. |
     * @param req DeleteFileRequest
     * @return DeleteFileResponse
     * @throws TencentCloudSDKException
     */
    public DeleteFileResponse DeleteFile(DeleteFileRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteFile", DeleteFileResponse.class);
    }

    /**
     *Delete folder
     * @param req DeleteFolderRequest
     * @return DeleteFolderResponse
     * @throws TencentCloudSDKException
     */
    public DeleteFolderResponse DeleteFolder(DeleteFolderRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteFolder", DeleteFolderResponse.class);
    }

    /**
     *This API is used to delete a model.
     * @param req DeleteModelRequest
     * @return DeleteModelResponse
     * @throws TencentCloudSDKException
     */
    public DeleteModelResponse DeleteModel(DeleteModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteModel", DeleteModelResponse.class);
    }

    /**
     *This API is used to delete a SQL script.
     * @param req DeleteQueryRequest
     * @return DeleteQueryResponse
     * @throws TencentCloudSDKException
     */
    public DeleteQueryResponse DeleteQuery(DeleteQueryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteQuery", DeleteQueryResponse.class);
    }

    /**
     *This API is used to delete a scheduled task.
     * @param req DeleteScheduledTaskRequest
     * @return DeleteScheduledTaskResponse
     * @throws TencentCloudSDKException
     */
    public DeleteScheduledTaskResponse DeleteScheduledTask(DeleteScheduledTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteScheduledTask", DeleteScheduledTaskResponse.class);
    }

    /**
     *This API is used to delete a schema.
     * @param req DeleteSchemaRequest
     * @return DeleteSchemaResponse
     * @throws TencentCloudSDKException
     */
    public DeleteSchemaResponse DeleteSchema(DeleteSchemaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteSchema", DeleteSchemaResponse.class);
    }

    /**
     *This API is used to delete a semantic entity (in YAML format).
     * @param req DeleteSemanticModelRequest
     * @return DeleteSemanticModelResponse
     * @throws TencentCloudSDKException
     */
    public DeleteSemanticModelResponse DeleteSemanticModel(DeleteSemanticModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteSemanticModel", DeleteSemanticModelResponse.class);
    }

    /**
     *This API is used to delete a table.
     * @param req DeleteTableRequest
     * @return DeleteTableResponse
     * @throws TencentCloudSDKException
     */
    public DeleteTableResponse DeleteTable(DeleteTableRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteTable", DeleteTableResponse.class);
    }

    /**
     *This API is used to delete tags in batches. Governance tags are converted to custom tags instead of being physically deleted.
     * @param req DeleteTagsRequest
     * @return DeleteTagsResponse
     * @throws TencentCloudSDKException
     */
    public DeleteTagsResponse DeleteTags(DeleteTagsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteTags", DeleteTagsResponse.class);
    }

    /**
     *This API is used to delete a view.
     * @param req DeleteViewRequest
     * @return DeleteViewResponse
     * @throws TencentCloudSDKException
     */
    public DeleteViewResponse DeleteView(DeleteViewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteView", DeleteViewResponse.class);
    }

    /**
     *This API is used to delete a data volume.
     * @param req DeleteVolumeRequest
     * @return DeleteVolumeResponse
     * @throws TencentCloudSDKException
     */
    public DeleteVolumeResponse DeleteVolume(DeleteVolumeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteVolume", DeleteVolumeResponse.class);
    }

    /**
     *Deletes a workflow
     * @param req DeleteWorkflowRequest
     * @return DeleteWorkflowResponse
     * @throws TencentCloudSDKException
     */
    public DeleteWorkflowResponse DeleteWorkflow(DeleteWorkflowRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteWorkflow", DeleteWorkflowResponse.class);
    }

    /**
     *Delete a workspace.
     * @param req DeleteWorkspaceRequest
     * @return DeleteWorkspaceResponse
     * @throws TencentCloudSDKException
     */
    public DeleteWorkspaceResponse DeleteWorkspace(DeleteWorkspaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteWorkspace", DeleteWorkspaceResponse.class);
    }

    /**
     *Delete a workspace role.
     * @param req DeleteWorkspaceRoleRequest
     * @return DeleteWorkspaceRoleResponse
     * @throws TencentCloudSDKException
     */
    public DeleteWorkspaceRoleResponse DeleteWorkspaceRole(DeleteWorkspaceRoleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteWorkspaceRole", DeleteWorkspaceRoleResponse.class);
    }

    /**
     *This API is used to take a semantic entity offline (in YAML format).
     * @param req DisableSemanticModelRequest
     * @return DisableSemanticModelResponse
     * @throws TencentCloudSDKException
     */
    public DisableSemanticModelResponse DisableSemanticModel(DisableSemanticModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DisableSemanticModel", DisableSemanticModelResponse.class);
    }

    /**
     *This API is used to bring a semantic entity online (in YAML format).
     * @param req EnableSemanticModelRequest
     * @return EnableSemanticModelResponse
     * @throws TencentCloudSDKException
     */
    public EnableSemanticModelResponse EnableSemanticModel(EnableSemanticModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "EnableSemanticModel", EnableSemanticModelResponse.class);
    }

    /**
     *This API is used to export semantic assets in YAML format.
     * @param req ExportSemanticModelRequest
     * @return ExportSemanticModelResponse
     * @throws TencentCloudSDKException
     */
    public ExportSemanticModelResponse ExportSemanticModel(ExportSemanticModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ExportSemanticModel", ExportSemanticModelResponse.class);
    }

    /**
     *This API is used to obtain the details of an analysis space (basic information only, excluding the resource list). To obtain the resource list, call ListAnalysisSpaceResources.
     * @param req GetAnalysisSpaceRequest
     * @return GetAnalysisSpaceResponse
     * @throws TencentCloudSDKException
     */
    public GetAnalysisSpaceResponse GetAnalysisSpace(GetAnalysisSpaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetAnalysisSpace", GetAnalysisSpaceResponse.class);
    }

    /**
     *This API is used to query the tag information of assets in batches.
     * @param req GetAssetTagsRequest
     * @return GetAssetTagsResponse
     * @throws TencentCloudSDKException
     */
    public GetAssetTagsResponse GetAssetTags(GetAssetTagsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetAssetTags", GetAssetTagsResponse.class);
    }

    /**
     *This API is used to query catalog details.
     * @param req GetCatalogRequest
     * @return GetCatalogResponse
     * @throws TencentCloudSDKException
     */
    public GetCatalogResponse GetCatalog(GetCatalogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetCatalog", GetCatalogResponse.class);
    }

    /**
     *This API is used to obtain file metadata, optionally including file content, and supports reading historical snapshots by version.

**Prerequisites**
1. Pass in either `FileId` or `FilePath`, at least one is required. If both are passed in, `FileId` takes precedence;
2. The corresponding file must exist, and the caller must have read permission on the file;
3. If `VersionId` is passed in, the version must exist.

**Error codes (the Module for all is `Studio`)**

| Error Code | InnerCode | Description | Troubleshooting Suggestion |
| --- | --- | --- | --- |
| `MissingParameter.WorkspaceId` | 1030001 | `WorkspaceId` is missing. | Pass in `WorkspaceId`. |
| `MissingParameter.FileId` | 1030003 | Both `FileId` and `FilePath` are empty. | Pass in either `FileId` or `FilePath`, at least one is required. |
| `InvalidParameterValue.FileType` | 1030102 | The value of `FileType` is not supported. | Set `FileType` to `FILE`, `NOTEBOOK_FILE`, or `SQL_FILE`. |
| `ResourceNotFound.FileNotFound` | 1030203 | The file does not exist or has been deleted. | Check `FileId` or `FilePath`. |
| `ResourceNotFound.FileVersionNotFound` | 1030205 | The specified file version does not exist. | Check `VersionId`, or call `ListFileVersions` to obtain it. |
| `UnauthorizedOperation.FileReadDenied` | 1030304 | You do not have read permission on the file. | Contact the file owner or workspace administrator for authorization. |
| `InternalError` | 1030900 | Internal service error. | Contact support with the `RequestId`. |
     * @param req GetFileRequest
     * @return GetFileResponse
     * @throws TencentCloudSDKException
     */
    public GetFileResponse GetFile(GetFileRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetFile", GetFileResponse.class);
    }

    /**
     *Get folder details.
     * @param req GetFolderRequest
     * @return GetFolderResponse
     * @throws TencentCloudSDKException
     */
    public GetFolderResponse GetFolder(GetFolderRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetFolder", GetFolderResponse.class);
    }

    /**
     *This API is used to obtain model details.
     * @param req GetModelRequest
     * @return GetModelResponse
     * @throws TencentCloudSDKException
     */
    public GetModelResponse GetModel(GetModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetModel", GetModelResponse.class);
    }

    /**
     *This API is used to obtain model version details.
     * @param req GetModelVersionRequest
     * @return GetModelVersionResponse
     * @throws TencentCloudSDKException
     */
    public GetModelVersionResponse GetModelVersion(GetModelVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetModelVersion", GetModelVersionResponse.class);
    }

    /**
     *This API is used to obtain SQL script details.
     * @param req GetQueryRequest
     * @return GetQueryResponse
     * @throws TencentCloudSDKException
     */
    public GetQueryResponse GetQuery(GetQueryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetQuery", GetQueryResponse.class);
    }

    /**
     *This API is used to obtain the result of an SQL script execution record.
     * @param req GetQueryRunRequest
     * @return GetQueryRunResponse
     * @throws TencentCloudSDKException
     */
    public GetQueryRunResponse GetQueryRun(GetQueryRunRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetQueryRun", GetQueryRunResponse.class);
    }

    /**
     *This API is used to query schema details.
     * @param req GetSchemaRequest
     * @return GetSchemaResponse
     * @throws TencentCloudSDKException
     */
    public GetSchemaResponse GetSchema(GetSchemaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetSchema", GetSchemaResponse.class);
    }

    /**
     *This API is used to query the details of a semantic model.
     * @param req GetSemanticModelRequest
     * @return GetSemanticModelResponse
     * @throws TencentCloudSDKException
     */
    public GetSemanticModelResponse GetSemanticModel(GetSemanticModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetSemanticModel", GetSemanticModelResponse.class);
    }

    /**
     *This API is used to query table details.
     * @param req GetTableRequest
     * @return GetTableResponse
     * @throws TencentCloudSDKException
     */
    public GetTableResponse GetTable(GetTableRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetTable", GetTableResponse.class);
    }

    /**
     *This API is used to obtain table metadata in batches. Use case: obtain detailed metadata of tables in batches based on a list of full table names (catalogName.schemaName.tableName). Prerequisites: read permission on the corresponding workspace is required, and only tables in catalogs for which the current workspace has permissions are returned. Permission check: filter tables by obtaining authorized catalog names through getAuthedCatalogNames. Tables that are not within the permission scope are silently skipped. Limitation: FullNames supports a maximum of 20 full table names.
     * @param req GetTablesRequest
     * @return GetTablesResponse
     * @throws TencentCloudSDKException
     */
    public GetTablesResponse GetTables(GetTablesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetTables", GetTablesResponse.class);
    }

    /**
     *This API is used to query tag names and tag values in batches by tag ID and value ID. The results correspond to the order of the requested QueryItems.
     * @param req GetTagsRequest
     * @return GetTagsResponse
     * @throws TencentCloudSDKException
     */
    public GetTagsResponse GetTags(GetTagsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetTags", GetTagsResponse.class);
    }

    /**
     *This API is used to query view details.
     * @param req GetViewRequest
     * @return GetViewResponse
     * @throws TencentCloudSDKException
     */
    public GetViewResponse GetView(GetViewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetView", GetViewResponse.class);
    }

    /**
     *This API is used to get model details.
     * @param req GetVolumeRequest
     * @return GetVolumeResponse
     * @throws TencentCloudSDKException
     */
    public GetVolumeResponse GetVolume(GetVolumeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetVolume", GetVolumeResponse.class);
    }

    /**
     *This API is used to query workflow details.
     * @param req GetWorkflowRequest
     * @return GetWorkflowResponse
     * @throws TencentCloudSDKException
     */
    public GetWorkflowResponse GetWorkflow(GetWorkflowRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetWorkflow", GetWorkflowResponse.class);
    }

    /**
     *Queries workflow running details.
     * @param req GetWorkflowRunRequest
     * @return GetWorkflowRunResponse
     * @throws TencentCloudSDKException
     */
    public GetWorkflowRunResponse GetWorkflowRun(GetWorkflowRunRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetWorkflowRun", GetWorkflowRunResponse.class);
    }

    /**
     *Query task execution details
     * @param req GetWorkflowTaskRunRequest
     * @return GetWorkflowTaskRunResponse
     * @throws TencentCloudSDKException
     */
    public GetWorkflowTaskRunResponse GetWorkflowTaskRun(GetWorkflowTaskRunRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetWorkflowTaskRun", GetWorkflowTaskRunResponse.class);
    }

    /**
     *Queries the details of a workspace.
     * @param req GetWorkspaceRequest
     * @return GetWorkspaceResponse
     * @throws TencentCloudSDKException
     */
    public GetWorkspaceResponse GetWorkspace(GetWorkspaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetWorkspace", GetWorkspaceResponse.class);
    }

    /**
     *This API is used to grant operation permissions to entities in batches.
     * @param req GrantEntityPermissionRequest
     * @return GrantEntityPermissionResponse
     * @throws TencentCloudSDKException
     */
    public GrantEntityPermissionResponse GrantEntityPermission(GrantEntityPermissionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GrantEntityPermission", GrantEntityPermissionResponse.class);
    }

    /**
     *This API is used to terminate a workflow run.
     * @param req KillWorkflowRunRequest
     * @return KillWorkflowRunResponse
     * @throws TencentCloudSDKException
     */
    public KillWorkflowRunResponse KillWorkflowRun(KillWorkflowRunRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "KillWorkflowRun", KillWorkflowRunResponse.class);
    }

    /**
     *This API is used to query the list of analysis spaces with page-based pagination. Enterprise sharing: visible to all members in the same workspace of the enterprise. The list is sorted by creation time in descending order.
     * @param req ListAnalysisSpacesRequest
     * @return ListAnalysisSpacesResponse
     * @throws TencentCloudSDKException
     */
    public ListAnalysisSpacesResponse ListAnalysisSpaces(ListAnalysisSpacesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListAnalysisSpaces", ListAnalysisSpacesResponse.class);
    }

    /**
     *This API is used to query the data catalog name list by page.
     * @param req ListCatalogNamesRequest
     * @return ListCatalogNamesResponse
     * @throws TencentCloudSDKException
     */
    public ListCatalogNamesResponse ListCatalogNames(ListCatalogNamesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListCatalogNames", ListCatalogNamesResponse.class);
    }

    /**
     *This API is used to obtain a paginated list of data catalogs.
     * @param req ListCatalogsRequest
     * @return ListCatalogsResponse
     * @throws TencentCloudSDKException
     */
    public ListCatalogsResponse ListCatalogs(ListCatalogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListCatalogs", ListCatalogsResponse.class);
    }

    /**
     *Queries the console user group member list. This API is a console-level API and is only supported in the central region: use ap-guangzhou for the Chinese site and ap-singapore for the international site. Calls from other regions will return UnsupportedRegion.
     * @param req ListConsoleGroupUsersRequest
     * @return ListConsoleGroupUsersResponse
     * @throws TencentCloudSDKException
     */
    public ListConsoleGroupUsersResponse ListConsoleGroupUsers(ListConsoleGroupUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListConsoleGroupUsers", ListConsoleGroupUsersResponse.class);
    }

    /**
     *Queries the console user group list. This API is a console-level API and is only supported in the central region: use ap-guangzhou for the Chinese site and ap-singapore for the international site. Calls from other regions will return UnsupportedRegion.
     * @param req ListConsoleGroupsRequest
     * @return ListConsoleGroupsResponse
     * @throws TencentCloudSDKException
     */
    public ListConsoleGroupsResponse ListConsoleGroups(ListConsoleGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListConsoleGroups", ListConsoleGroupsResponse.class);
    }

    /**
     *Queries the console role list. This API is a console-level API and is only supported in the central region: use ap-guangzhou for the Chinese site and ap-singapore for the international site. Calls from other regions will return UnsupportedRegion.
     * @param req ListConsoleRolesRequest
     * @return ListConsoleRolesResponse
     * @throws TencentCloudSDKException
     */
    public ListConsoleRolesResponse ListConsoleRoles(ListConsoleRolesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListConsoleRoles", ListConsoleRolesResponse.class);
    }

    /**
     *Queries the console user list. This API is a console-level API and is only supported in the central region: use ap-guangzhou for the Chinese site and ap-singapore for the international site. Calls from other regions will return UnsupportedRegion.
     * @param req ListConsoleUsersRequest
     * @return ListConsoleUsersResponse
     * @throws TencentCloudSDKException
     */
    public ListConsoleUsersResponse ListConsoleUsers(ListConsoleUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListConsoleUsers", ListConsoleUsersResponse.class);
    }

    /**
     *This API is used to query entity permission types.
     * @param req ListEntityPermissionScopesRequest
     * @return ListEntityPermissionScopesResponse
     * @throws TencentCloudSDKException
     */
    public ListEntityPermissionScopesResponse ListEntityPermissionScopes(ListEntityPermissionScopesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListEntityPermissionScopes", ListEntityPermissionScopesResponse.class);
    }

    /**
     *This API is used to query the list of authorized entities.
     * @param req ListEntityPermissionsRequest
     * @return ListEntityPermissionsResponse
     * @throws TencentCloudSDKException
     */
    public ListEntityPermissionsResponse ListEntityPermissions(ListEntityPermissionsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListEntityPermissions", ListEntityPermissionsResponse.class);
    }

    /**
     *This API is used to query all supported entity types and their display names.
     * @param req ListEntityTypeMetasRequest
     * @return ListEntityTypeMetasResponse
     * @throws TencentCloudSDKException
     */
    public ListEntityTypeMetasResponse ListEntityTypeMetas(ListEntityTypeMetasRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListEntityTypeMetas", ListEntityTypeMetasResponse.class);
    }

    /**
     *This API is used to query the feature table list.
     * @param req ListFeatureTablesRequest
     * @return ListFeatureTablesResponse
     * @throws TencentCloudSDKException
     */
    public ListFeatureTablesResponse ListFeatureTables(ListFeatureTablesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListFeatureTables", ListFeatureTablesResponse.class);
    }

    /**
     *Get the folder and file list
     * @param req ListFilesRequest
     * @return ListFilesResponse
     * @throws TencentCloudSDKException
     */
    public ListFilesResponse ListFiles(ListFilesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListFiles", ListFilesResponse.class);
    }

    /**
     *This API is used to query the storage location list by page.
Use case: This API is used to query the storage location details list in a data lake warehouse by page, with support for pattern matching and snapshot pagination.
     * @param req ListLocationsRequest
     * @return ListLocationsResponse
     * @throws TencentCloudSDKException
     */
    public ListLocationsResponse ListLocations(ListLocationsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListLocations", ListLocationsResponse.class);
    }

    /**
     *This API is used to obtain model information by page.
     * @param req ListModelsRequest
     * @return ListModelsResponse
     * @throws TencentCloudSDKException
     */
    public ListModelsResponse ListModels(ListModelsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListModels", ListModelsResponse.class);
    }

    /**
     *This API is used to obtain the SQL script list.
     * @param req ListQueriesRequest
     * @return ListQueriesResponse
     * @throws TencentCloudSDKException
     */
    public ListQueriesResponse ListQueries(ListQueriesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListQueries", ListQueriesResponse.class);
    }

    /**
     *This API is used to obtain all running records of a SQL script.
     * @param req ListQueryRunsRequest
     * @return ListQueryRunsResponse
     * @throws TencentCloudSDKException
     */
    public ListQueryRunsResponse ListQueryRuns(ListQueryRunsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListQueryRuns", ListQueryRunsResponse.class);
    }

    /**
     *This API is used to obtain the list of published SQL scripts.
     * @param req ListReleasedQueriesRequest
     * @return ListReleasedQueriesResponse
     * @throws TencentCloudSDKException
     */
    public ListReleasedQueriesResponse ListReleasedQueries(ListReleasedQueriesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListReleasedQueries", ListReleasedQueriesResponse.class);
    }

    /**
     *This API is used to query the execution record list.
     * @param req ListScheduledTaskLogsRequest
     * @return ListScheduledTaskLogsResponse
     * @throws TencentCloudSDKException
     */
    public ListScheduledTaskLogsResponse ListScheduledTaskLogs(ListScheduledTaskLogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListScheduledTaskLogs", ListScheduledTaskLogsResponse.class);
    }

    /**
     *This API is used to query the scheduled task list in a workspace by page. It supports filtering by SessionType, AnalysisSpaceId, and TaskName. The response contains the complete task details, including SkillIds and MCPIds.
     * @param req ListScheduledTasksRequest
     * @return ListScheduledTasksResponse
     * @throws TencentCloudSDKException
     */
    public ListScheduledTasksResponse ListScheduledTasks(ListScheduledTasksRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListScheduledTasks", ListScheduledTasksResponse.class);
    }

    /**
     *This API is used to query the database name list by page.
     * @param req ListSchemaNamesRequest
     * @return ListSchemaNamesResponse
     * @throws TencentCloudSDKException
     */
    public ListSchemaNamesResponse ListSchemaNames(ListSchemaNamesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListSchemaNames", ListSchemaNamesResponse.class);
    }

    /**
     *This API is used to get the schema list.
     * @param req ListSchemasRequest
     * @return ListSchemasResponse
     * @throws TencentCloudSDKException
     */
    public ListSchemasResponse ListSchemas(ListSchemasRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListSchemas", ListSchemasResponse.class);
    }

    /**
     *This API is used to query the list of semantic models.
     * @param req ListSemanticModelsRequest
     * @return ListSemanticModelsResponse
     * @throws TencentCloudSDKException
     */
    public ListSemanticModelsResponse ListSemanticModels(ListSemanticModelsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListSemanticModels", ListSemanticModelsResponse.class);
    }

    /**
     *This API is used to query the data table name list by page.
     * @param req ListTableNamesRequest
     * @return ListTableNamesResponse
     * @throws TencentCloudSDKException
     */
    public ListTableNamesResponse ListTableNames(ListTableNamesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListTableNames", ListTableNamesResponse.class);
    }

    /**
     *This API is used to get the table list.
     * @param req ListTablesRequest
     * @return ListTablesResponse
     * @throws TencentCloudSDKException
     */
    public ListTablesResponse ListTables(ListTablesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListTables", ListTablesResponse.class);
    }

    /**
     *This API is used to query the tag list. It supports filtering by conditions and includes pagination.
     * @param req ListTagsRequest
     * @return ListTagsResponse
     * @throws TencentCloudSDKException
     */
    public ListTagsResponse ListTags(ListTagsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListTags", ListTagsResponse.class);
    }

    /**
     *This API is used to query the list of view names with pagination.
     * @param req ListViewNamesRequest
     * @return ListViewNamesResponse
     * @throws TencentCloudSDKException
     */
    public ListViewNamesResponse ListViewNames(ListViewNamesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListViewNames", ListViewNamesResponse.class);
    }

    /**
     *This API is used to obtain the view list.
     * @param req ListViewsRequest
     * @return ListViewsResponse
     * @throws TencentCloudSDKException
     */
    public ListViewsResponse ListViews(ListViewsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListViews", ListViewsResponse.class);
    }

    /**
     *This API is used to obtain volume information with pagination.
     * @param req ListVolumesRequest
     * @return ListVolumesResponse
     * @throws TencentCloudSDKException
     */
    public ListVolumesResponse ListVolumes(ListVolumesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListVolumes", ListVolumesResponse.class);
    }

    /**
     *This API is used to list workflow runs.
     * @param req ListWorkflowRunsRequest
     * @return ListWorkflowRunsResponse
     * @throws TencentCloudSDKException
     */
    public ListWorkflowRunsResponse ListWorkflowRuns(ListWorkflowRunsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListWorkflowRuns", ListWorkflowRunsResponse.class);
    }

    /**
     *Query the historical operation list of workflow tasks
     * @param req ListWorkflowTaskRunsRequest
     * @return ListWorkflowTaskRunsResponse
     * @throws TencentCloudSDKException
     */
    public ListWorkflowTaskRunsResponse ListWorkflowTaskRuns(ListWorkflowTaskRunsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListWorkflowTaskRuns", ListWorkflowTaskRunsResponse.class);
    }

    /**
     *This API is used to query the list of workflows.
     * @param req ListWorkflowsRequest
     * @return ListWorkflowsResponse
     * @throws TencentCloudSDKException
     */
    public ListWorkflowsResponse ListWorkflows(ListWorkflowsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListWorkflows", ListWorkflowsResponse.class);
    }

    /**
     *This API is used to query the list of users in a workspace user group.
     * @param req ListWorkspaceGroupUsersRequest
     * @return ListWorkspaceGroupUsersResponse
     * @throws TencentCloudSDKException
     */
    public ListWorkspaceGroupUsersResponse ListWorkspaceGroupUsers(ListWorkspaceGroupUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListWorkspaceGroupUsers", ListWorkspaceGroupUsersResponse.class);
    }

    /**
     *This API is used to query the list of user groups in a workspace.
     * @param req ListWorkspaceGroupsRequest
     * @return ListWorkspaceGroupsResponse
     * @throws TencentCloudSDKException
     */
    public ListWorkspaceGroupsResponse ListWorkspaceGroups(ListWorkspaceGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListWorkspaceGroups", ListWorkspaceGroupsResponse.class);
    }

    /**
     *This API is used to query the list of workspace roles.
     * @param req ListWorkspaceRolesRequest
     * @return ListWorkspaceRolesResponse
     * @throws TencentCloudSDKException
     */
    public ListWorkspaceRolesResponse ListWorkspaceRoles(ListWorkspaceRolesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListWorkspaceRoles", ListWorkspaceRolesResponse.class);
    }

    /**
     *Queries the list of users in a workspace.
     * @param req ListWorkspaceUsersRequest
     * @return ListWorkspaceUsersResponse
     * @throws TencentCloudSDKException
     */
    public ListWorkspaceUsersResponse ListWorkspaceUsers(ListWorkspaceUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListWorkspaceUsers", ListWorkspaceUsersResponse.class);
    }

    /**
     *This API is used to query the workspace list. This is a console-level API and can only be called in the central region: for the China site, pass in `ap-guangzhou`; for the international site, pass in `ap-singapore`. Calling this API in other regions will return `UnsupportedRegion`.
     * @param req ListWorkspacesRequest
     * @return ListWorkspacesResponse
     * @throws TencentCloudSDKException
     */
    public ListWorkspacesResponse ListWorkspaces(ListWorkspacesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListWorkspaces", ListWorkspacesResponse.class);
    }

    /**
     *This API is used to publish a SQL script.
     * @param req PublishQueryRequest
     * @return PublishQueryResponse
     * @throws TencentCloudSDKException
     */
    public PublishQueryResponse PublishQuery(PublishQueryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "PublishQuery", PublishQueryResponse.class);
    }

    /**
     *<p>This API is used to remove console users in batches (up to 10 at a time; if any precheck fails, the entire request is rejected; during execution, a single failure does not interrupt subsequent deletions, and the final result is determined by SuccessUins/FailItems). This is a console-level API and can only be called in the central region: for the China site, pass in ap-guangzhou; for the international site, pass in ap-singapore. Calling it in other regions returns UnsupportedRegion.</p>
     * @param req RemoveConsoleUsersRequest
     * @return RemoveConsoleUsersResponse
     * @throws TencentCloudSDKException
     */
    public RemoveConsoleUsersResponse RemoveConsoleUsers(RemoveConsoleUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RemoveConsoleUsers", RemoveConsoleUsersResponse.class);
    }

    /**
     *Remove a user group from a workspace.
     * @param req RemoveWorkspaceGroupsRequest
     * @return RemoveWorkspaceGroupsResponse
     * @throws TencentCloudSDKException
     */
    public RemoveWorkspaceGroupsResponse RemoveWorkspaceGroups(RemoveWorkspaceGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RemoveWorkspaceGroups", RemoveWorkspaceGroupsResponse.class);
    }

    /**
     *<p>This API is used to remove workspace users in batches (up to 10 at a time). The failure of a single UIN does not affect the removal of other UINs. The success or failure is determined by SuccessUins/FailItems.</p>
     * @param req RemoveWorkspaceUsersRequest
     * @return RemoveWorkspaceUsersResponse
     * @throws TencentCloudSDKException
     */
    public RemoveWorkspaceUsersResponse RemoveWorkspaceUsers(RemoveWorkspaceUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RemoveWorkspaceUsers", RemoveWorkspaceUsersResponse.class);
    }

    /**
     *Rerun a workflow
     * @param req RerunWorkflowRunRequest
     * @return RerunWorkflowRunResponse
     * @throws TencentCloudSDKException
     */
    public RerunWorkflowRunResponse RerunWorkflowRun(RerunWorkflowRunRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RerunWorkflowRun", RerunWorkflowRunResponse.class);
    }

    /**
     *This API is used to revoke entity operation permissions in batches.
     * @param req RevokeEntityPermissionRequest
     * @return RevokeEntityPermissionResponse
     * @throws TencentCloudSDKException
     */
    public RevokeEntityPermissionResponse RevokeEntityPermission(RevokeEntityPermissionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RevokeEntityPermission", RevokeEntityPermissionResponse.class);
    }

    /**
     *Runs the workflow
     * @param req RunWorkflowRequest
     * @return RunWorkflowResponse
     * @throws TencentCloudSDKException
     */
    public RunWorkflowResponse RunWorkflow(RunWorkflowRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RunWorkflow", RunWorkflowResponse.class);
    }

    /**
     *This API is used to perform unified asset search.
     * @param req SearchAssetRequest
     * @return SearchAssetResponse
     * @throws TencentCloudSDKException
     */
    public SearchAssetResponse SearchAsset(SearchAssetRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SearchAsset", SearchAssetResponse.class);
    }

    /**
     *This API is used to start a compute resource.
     * @param req StartComputeRequest
     * @return StartComputeResponse
     * @throws TencentCloudSDKException
     */
    public StartComputeResponse StartCompute(StartComputeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "StartCompute", StartComputeResponse.class);
    }

    /**
     *This API is used to stop a compute resource.
     * @param req StopComputeRequest
     * @return StopComputeResponse
     * @throws TencentCloudSDKException
     */
    public StopComputeResponse StopCompute(StopComputeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "StopCompute", StopComputeResponse.class);
    }

    /**
     *Unbind workflow Bundle info
Description: This interface is semantically equivalent to Detach in the standard verb list. The name Unbind is retained for compatibility with existing product forms.
     * @param req UnbindWorkflowBundleRequest
     * @return UnbindWorkflowBundleResponse
     * @throws TencentCloudSDKException
     */
    public UnbindWorkflowBundleResponse UnbindWorkflowBundle(UnbindWorkflowBundleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UnbindWorkflowBundle", UnbindWorkflowBundleResponse.class);
    }

    /**
     *This API is used to update the basic information of an analysis space, including its name, description, and sample questions. If Name and Description are not passed in, they remain unchanged. ExampleQuestions is a required field and overwrites the existing value. To update resource binding, call UpdateAnalysisSpaceResources.
     * @param req UpdateAnalysisSpaceRequest
     * @return UpdateAnalysisSpaceResponse
     * @throws TencentCloudSDKException
     */
    public UpdateAnalysisSpaceResponse UpdateAnalysisSpace(UpdateAnalysisSpaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateAnalysisSpace", UpdateAnalysisSpaceResponse.class);
    }

    /**
     *This API is used to modify data catalog information.
Use case: Modify the comment of a data catalog. Pass the `NewComment` field as needed.
Prerequisite: The data catalog must exist.
     * @param req UpdateCatalogRequest
     * @return UpdateCatalogResponse
     * @throws TencentCloudSDKException
     */
    public UpdateCatalogResponse UpdateCatalog(UpdateCatalogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateCatalog", UpdateCatalogResponse.class);
    }

    /**
     *This API is used to modify a console user group. This is a console-level API and can only be called in the central region: for the China site, pass in ap-guangzhou; for the international site, pass in ap-singapore. If it is called in other regions, UnsupportedRegion will be returned.
     * @param req UpdateConsoleGroupRequest
     * @return UpdateConsoleGroupResponse
     * @throws TencentCloudSDKException
     */
    public UpdateConsoleGroupResponse UpdateConsoleGroup(UpdateConsoleGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateConsoleGroup", UpdateConsoleGroupResponse.class);
    }

    /**
     *This API is used to modify a console user role. This is a console-level API and can only be called in the central region: for the China site, pass in ap-guangzhou; for the international site, pass in ap-singapore. If it is called in other regions, UnsupportedRegion will be returned.
     * @param req UpdateConsoleUsersRequest
     * @return UpdateConsoleUsersResponse
     * @throws TencentCloudSDKException
     */
    public UpdateConsoleUsersResponse UpdateConsoleUsers(UpdateConsoleUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateConsoleUsers", UpdateConsoleUsersResponse.class);
    }

    /**
     *This API is used to update entity operation permissions in batches.
     * @param req UpdateEntityPermissionRequest
     * @return UpdateEntityPermissionResponse
     * @throws TencentCloudSDKException
     */
    public UpdateEntityPermissionResponse UpdateEntityPermission(UpdateEntityPermissionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateEntityPermission", UpdateEntityPermissionResponse.class);
    }

    /**
     *Update file contents and running configuration (computational resource, default catalog/schema, parameters), and return the file metadata after the update.

**Prerequisite**
1. The file corresponding to FileId must exist and be in active status;
2. The caller has write permission on the file;
3. To update only the configuration, do not pass in Storage. To update only the content, do not pass in FileConfig.
4. If FileConfig.ResourceId is not empty, the match between the resource type and file type will be validated.

**Error codes (Module: `Studio`)**

| Error Code (Code) | InnerCode | Description | Handling Suggestions |
| --- | --- | --- | --- |
| `MissingParameter.WorkspaceId` | 1030001 | lack of WorkspaceId | Please input WorkspaceId |
| `MissingParameter.FileId` | 1030003 | lack of FileId | Please import FileId |
| `InvalidParameterValue.FileType` | 1030102 | FileType value not supported | FileType takes FILE/NOTEBOOK_FILE/SQL_FILE |
| `InvalidParameterValue.ResourceId` | 1030104 | Compute resource type and file type mismatch | Select a computational resource for Python/Notebook and a data analysis resource for SQL |
| `ResourceNotFound.FileNotFound` | 1030203 | File does not exist or has been deleted | confirm the FileId or call GetFile to check the file status |
| `UnauthorizedOperation.FileWriteDenied` | 1030302 | No write permission for this file | Contact the file owner or space admin for authorization |
| `FailedOperation.FileStorageUpdateFailed` | 1030401 | Failed to write file content to storage | Try again later. If the failure persists, contact support with the RequestId. |
| `InternalError` | 1030900 | Internal service error | Please carry the RequestId and contact support |
     * @param req UpdateFileRequest
     * @return UpdateFileResponse
     * @throws TencentCloudSDKException
     */
    public UpdateFileResponse UpdateFile(UpdateFileRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateFile", UpdateFileResponse.class);
    }

    /**
     *Update folder (supports rename and move)
     * @param req UpdateFolderRequest
     * @return UpdateFolderResponse
     * @throws TencentCloudSDKException
     */
    public UpdateFolderResponse UpdateFolder(UpdateFolderRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateFolder", UpdateFolderResponse.class);
    }

    /**
     *Modify the storage location
Use case: Modify the name, description, or attribute information of a storage location
Prerequisite: The storage location name must exist
Error code: MetaLakeNotFound - The storage location does not exist.
     * @param req UpdateLocationRequest
     * @return UpdateLocationResponse
     * @throws TencentCloudSDKException
     */
    public UpdateLocationResponse UpdateLocation(UpdateLocationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateLocation", UpdateLocationResponse.class);
    }

    /**
     *This API is used to modify model version information.
Use case: Modify the alias or comment of a model version. Pass the corresponding fields as needed.
Prerequisite: The model version must exist.
     * @param req UpdateModelVersionRequest
     * @return UpdateModelVersionResponse
     * @throws TencentCloudSDKException
     */
    public UpdateModelVersionResponse UpdateModelVersion(UpdateModelVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateModelVersion", UpdateModelVersionResponse.class);
    }

    /**
     *This API is used to update a SQL script.
     * @param req UpdateQueryRequest
     * @return UpdateQueryResponse
     * @throws TencentCloudSDKException
     */
    public UpdateQueryResponse UpdateQuery(UpdateQueryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateQuery", UpdateQueryResponse.class);
    }

    /**
     *This API is used to update a scheduled task (PATCH semantics; only fields that need to be updated are passed in). If SkillIds/ModelId changes, the sandbox Runtime is rebuilt at the next execution. If MCPIds changes, only the prompt soft guidance is refreshed, and the Runtime is not rebuilt. For tri-state fields (SkillIds and MCPIds): if not passed in, the original values are retained; if an empty string is passed in, the values are cleared; if a non-empty value is passed in, the values are overwritten.
     * @param req UpdateScheduledTaskRequest
     * @return UpdateScheduledTaskResponse
     * @throws TencentCloudSDKException
     */
    public UpdateScheduledTaskResponse UpdateScheduledTask(UpdateScheduledTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateScheduledTask", UpdateScheduledTaskResponse.class);
    }

    /**
     *This API is used to modify schema information.
Use case: This API is used to modify the comment of a schema. Pass in the NewComment field as needed.
Prerequisite: The schema must exist.
     * @param req UpdateSchemaRequest
     * @return UpdateSchemaResponse
     * @throws TencentCloudSDKException
     */
    public UpdateSchemaResponse UpdateSchema(UpdateSchemaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateSchema", UpdateSchemaResponse.class);
    }

    /**
     *This API is used to modify table information.
Use case: Modify the name or comment of a table by passing in the NewName/NewComment fields as needed.
Prerequisite: The table must exist.
     * @param req UpdateTableRequest
     * @return UpdateTableResponse
     * @throws TencentCloudSDKException
     */
    public UpdateTableResponse UpdateTable(UpdateTableRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateTable", UpdateTableResponse.class);
    }

    /**
     *This API is used to modify the description of a table field.
Use case: Modify the comments of one or more fields in a table.
Prerequisites: The user must have write permission on the target table. The field names must exist in the target table.
     * @param req UpdateTableColumnRequest
     * @return UpdateTableColumnResponse
     * @throws TencentCloudSDKException
     */
    public UpdateTableColumnResponse UpdateTableColumn(UpdateTableColumnRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateTableColumn", UpdateTableColumnResponse.class);
    }

    /**
     *This API is used to modify the basic information and values of a tag.
     * @param req UpdateTagsRequest
     * @return UpdateTagsResponse
     * @throws TencentCloudSDKException
     */
    public UpdateTagsResponse UpdateTags(UpdateTagsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateTags", UpdateTagsResponse.class);
    }

    /**
     *Updating a Workflow
     * @param req UpdateWorkflowRequest
     * @return UpdateWorkflowResponse
     * @throws TencentCloudSDKException
     */
    public UpdateWorkflowResponse UpdateWorkflow(UpdateWorkflowRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateWorkflow", UpdateWorkflowResponse.class);
    }

    /**
     *This API is used to modify a workspace. This is a console-level API and can only be called in central regions: for the China site, pass in ap-guangzhou; for the international site, pass in ap-singapore. If it is called in other regions, UnsupportedRegion will be returned.
     * @param req UpdateWorkspaceRequest
     * @return UpdateWorkspaceResponse
     * @throws TencentCloudSDKException
     */
    public UpdateWorkspaceResponse UpdateWorkspace(UpdateWorkspaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateWorkspace", UpdateWorkspaceResponse.class);
    }

    /**
     *This API is used to update the role of a user group in a workspace.
     * @param req UpdateWorkspaceGroupsRolesRequest
     * @return UpdateWorkspaceGroupsRolesResponse
     * @throws TencentCloudSDKException
     */
    public UpdateWorkspaceGroupsRolesResponse UpdateWorkspaceGroupsRoles(UpdateWorkspaceGroupsRolesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateWorkspaceGroupsRoles", UpdateWorkspaceGroupsRolesResponse.class);
    }

    /**
     *This API is used to modify the user group tag of a workspace.
     * @param req UpdateWorkspaceGroupsTagsRequest
     * @return UpdateWorkspaceGroupsTagsResponse
     * @throws TencentCloudSDKException
     */
    public UpdateWorkspaceGroupsTagsResponse UpdateWorkspaceGroupsTags(UpdateWorkspaceGroupsTagsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateWorkspaceGroupsTags", UpdateWorkspaceGroupsTagsResponse.class);
    }

    /**
     *Updates a workspace role
     * @param req UpdateWorkspaceRoleRequest
     * @return UpdateWorkspaceRoleResponse
     * @throws TencentCloudSDKException
     */
    public UpdateWorkspaceRoleResponse UpdateWorkspaceRole(UpdateWorkspaceRoleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateWorkspaceRole", UpdateWorkspaceRoleResponse.class);
    }

    /**
     *This API is used to modify the role of a user in a workspace.
     * @param req UpdateWorkspaceUsersRolesRequest
     * @return UpdateWorkspaceUsersRolesResponse
     * @throws TencentCloudSDKException
     */
    public UpdateWorkspaceUsersRolesResponse UpdateWorkspaceUsersRoles(UpdateWorkspaceUsersRolesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateWorkspaceUsersRoles", UpdateWorkspaceUsersRolesResponse.class);
    }

    /**
     *This API is used to modify the user tag of a workspace.
This API performs a full overwrite modification: each call replaces all directly bound tags of the specified user with the Tags in the request, rather than appending incrementally.
1. If Tags (including TagId/TagValueId) are passed in: replace with this batch of tags
2. If Tags is not passed in or an empty array is passed in ("Tags": []): all directly bound tags of all users in UserUins will be cleared. This operation is irreversible, so call it with caution.
3. Multiple users will share the same batch of Tags. To modify only a single user, pass only that user in UserUins.
4. Only tags directly bound to users (Source=1) are cleared. Tags inherited from user groups (Source=2) are not affected.
     * @param req UpdateWorkspaceUsersTagsRequest
     * @return UpdateWorkspaceUsersTagsResponse
     * @throws TencentCloudSDKException
     */
    public UpdateWorkspaceUsersTagsResponse UpdateWorkspaceUsersTags(UpdateWorkspaceUsersTagsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateWorkspaceUsersTags", UpdateWorkspaceUsersTagsResponse.class);
    }

}
