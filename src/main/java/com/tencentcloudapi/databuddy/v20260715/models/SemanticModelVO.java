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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SemanticModelVO extends AbstractModel {

    /**
    * ID
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * Identifier
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * Description.
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * Name.
    */
    @SerializedName("Label")
    @Expose
    private String Label;

    /**
    * Metadata status. 3-Draft, 1-Published, 2-Offline.
    */
    @SerializedName("MetadataStatus")
    @Expose
    private Long MetadataStatus;

    /**
    * Person in Charge ID
    */
    @SerializedName("OwnerId")
    @Expose
    private String OwnerId;

    /**
    * Owner.
    */
    @SerializedName("OwnerName")
    @Expose
    private String OwnerName;

    /**
    * List of associated metric IDs.
    */
    @SerializedName("RelatedMetricIdList")
    @Expose
    private String [] RelatedMetricIdList;

    /**
    * List of associated metrics.
    */
    @SerializedName("RelatedMetricList")
    @Expose
    private SimpleMetricVO [] RelatedMetricList;

    /**
    * Primary node.
    */
    @SerializedName("MainNode")
    @Expose
    private SourceVO MainNode;

    /**
    * Node tree.
    */
    @SerializedName("NodeTree")
    @Expose
    private NodeTreeVO NodeTree;

    /**
    * Publisher ID.
    */
    @SerializedName("PublishUserId")
    @Expose
    private String PublishUserId;

    /**
    * Publisher.
    */
    @SerializedName("PublishUserName")
    @Expose
    private String PublishUserName;

    /**
    * Publish time (a millisecond timestamp).
    */
    @SerializedName("PublishTime")
    @Expose
    private String PublishTime;

    /**
    * Application ID.
    */
    @SerializedName("TenantId")
    @Expose
    private String TenantId;

    /**
    * Root account ID.
    */
    @SerializedName("OwnerUserId")
    @Expose
    private String OwnerUserId;

    /**
    * Sub-account ID.
    */
    @SerializedName("UserId")
    @Expose
    private String UserId;

    /**
    * Unique ID
    */
    @SerializedName("UniqueId")
    @Expose
    private String UniqueId;

    /**
    * Read/write permission. Valid values: 0 (read-only) and 1 (read/write).
    */
    @SerializedName("PermissionStatus")
    @Expose
    private Long PermissionStatus;

    /**
    * Table list.
    */
    @SerializedName("TableList")
    @Expose
    private SourceVO [] TableList;

    /**
    * YAML ID
    */
    @SerializedName("YamlId")
    @Expose
    private String YamlId;

    /**
    * Creation source type. Valid values: 0 (form creation) and 1 (YAML creation).
    */
    @SerializedName("CreateSourceType")
    @Expose
    private Long CreateSourceType;

    /**
    * Creator ID.
    */
    @SerializedName("CreateUserId")
    @Expose
    private String CreateUserId;

    /**
    * Creator.
    */
    @SerializedName("CreateUserName")
    @Expose
    private String CreateUserName;

    /**
    * Creation time (a millisecond timestamp).
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * Updater ID
    */
    @SerializedName("UpdateUserId")
    @Expose
    private String UpdateUserId;

    /**
    * Updater
    */
    @SerializedName("UpdateUserName")
    @Expose
    private String UpdateUserName;

    /**
    * Update time (a millisecond timestamp).
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * Workspace ID.
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * Workspace name.
    */
    @SerializedName("WorkspaceName")
    @Expose
    private String WorkspaceName;

    /**
    * Directory ID.
    */
    @SerializedName("CatalogId")
    @Expose
    private String CatalogId;

    /**
    * Directory name.
    */
    @SerializedName("CatalogName")
    @Expose
    private String CatalogName;

    /**
    * Permission list.
    */
    @SerializedName("PermissionPoints")
    @Expose
    private Long [] PermissionPoints;

    /**
    * Associated dimension list.
    */
    @SerializedName("RelatedDimensionList")
    @Expose
    private SimpleDimensionVO [] RelatedDimensionList;

    /**
    * Tag list.
    */
    @SerializedName("Tags")
    @Expose
    private TagRefVO [] Tags;

    /**
    * Logical view list.
    */
    @SerializedName("LogicalViewList")
    @Expose
    private SimpleLogicalViewVO [] LogicalViewList;

    /**
    * <p>Directory source: TCC / SETATS. It is an empty string in direct connection scenarios.</p>
    */
    @SerializedName("CatalogSource")
    @Expose
    private String CatalogSource;

    /**
    * Main table data source type: the data source type of the main table when the main table is directly connected (such as MYSQL / DORIS); the data source type of the main logical view when the main table is a logical view; an empty string for platform access (METALAKE / SETATS) or when there is no main table.
    */
    @SerializedName("DatasourceType")
    @Expose
    private String DatasourceType;

    /**
     * Get ID 
     * @return Id ID
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set ID
     * @param Id ID
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get Identifier 
     * @return Name Identifier
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Identifier
     * @param Name Identifier
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get Description. 
     * @return Description Description.
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set Description.
     * @param Description Description.
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get Name. 
     * @return Label Name.
     */
    public String getLabel() {
        return this.Label;
    }

    /**
     * Set Name.
     * @param Label Name.
     */
    public void setLabel(String Label) {
        this.Label = Label;
    }

    /**
     * Get Metadata status. 3-Draft, 1-Published, 2-Offline. 
     * @return MetadataStatus Metadata status. 3-Draft, 1-Published, 2-Offline.
     */
    public Long getMetadataStatus() {
        return this.MetadataStatus;
    }

    /**
     * Set Metadata status. 3-Draft, 1-Published, 2-Offline.
     * @param MetadataStatus Metadata status. 3-Draft, 1-Published, 2-Offline.
     */
    public void setMetadataStatus(Long MetadataStatus) {
        this.MetadataStatus = MetadataStatus;
    }

    /**
     * Get Person in Charge ID 
     * @return OwnerId Person in Charge ID
     */
    public String getOwnerId() {
        return this.OwnerId;
    }

    /**
     * Set Person in Charge ID
     * @param OwnerId Person in Charge ID
     */
    public void setOwnerId(String OwnerId) {
        this.OwnerId = OwnerId;
    }

    /**
     * Get Owner. 
     * @return OwnerName Owner.
     */
    public String getOwnerName() {
        return this.OwnerName;
    }

    /**
     * Set Owner.
     * @param OwnerName Owner.
     */
    public void setOwnerName(String OwnerName) {
        this.OwnerName = OwnerName;
    }

    /**
     * Get List of associated metric IDs. 
     * @return RelatedMetricIdList List of associated metric IDs.
     */
    public String [] getRelatedMetricIdList() {
        return this.RelatedMetricIdList;
    }

    /**
     * Set List of associated metric IDs.
     * @param RelatedMetricIdList List of associated metric IDs.
     */
    public void setRelatedMetricIdList(String [] RelatedMetricIdList) {
        this.RelatedMetricIdList = RelatedMetricIdList;
    }

    /**
     * Get List of associated metrics. 
     * @return RelatedMetricList List of associated metrics.
     */
    public SimpleMetricVO [] getRelatedMetricList() {
        return this.RelatedMetricList;
    }

    /**
     * Set List of associated metrics.
     * @param RelatedMetricList List of associated metrics.
     */
    public void setRelatedMetricList(SimpleMetricVO [] RelatedMetricList) {
        this.RelatedMetricList = RelatedMetricList;
    }

    /**
     * Get Primary node. 
     * @return MainNode Primary node.
     */
    public SourceVO getMainNode() {
        return this.MainNode;
    }

    /**
     * Set Primary node.
     * @param MainNode Primary node.
     */
    public void setMainNode(SourceVO MainNode) {
        this.MainNode = MainNode;
    }

    /**
     * Get Node tree. 
     * @return NodeTree Node tree.
     */
    public NodeTreeVO getNodeTree() {
        return this.NodeTree;
    }

    /**
     * Set Node tree.
     * @param NodeTree Node tree.
     */
    public void setNodeTree(NodeTreeVO NodeTree) {
        this.NodeTree = NodeTree;
    }

    /**
     * Get Publisher ID. 
     * @return PublishUserId Publisher ID.
     */
    public String getPublishUserId() {
        return this.PublishUserId;
    }

    /**
     * Set Publisher ID.
     * @param PublishUserId Publisher ID.
     */
    public void setPublishUserId(String PublishUserId) {
        this.PublishUserId = PublishUserId;
    }

    /**
     * Get Publisher. 
     * @return PublishUserName Publisher.
     */
    public String getPublishUserName() {
        return this.PublishUserName;
    }

    /**
     * Set Publisher.
     * @param PublishUserName Publisher.
     */
    public void setPublishUserName(String PublishUserName) {
        this.PublishUserName = PublishUserName;
    }

    /**
     * Get Publish time (a millisecond timestamp). 
     * @return PublishTime Publish time (a millisecond timestamp).
     */
    public String getPublishTime() {
        return this.PublishTime;
    }

    /**
     * Set Publish time (a millisecond timestamp).
     * @param PublishTime Publish time (a millisecond timestamp).
     */
    public void setPublishTime(String PublishTime) {
        this.PublishTime = PublishTime;
    }

    /**
     * Get Application ID. 
     * @return TenantId Application ID.
     */
    public String getTenantId() {
        return this.TenantId;
    }

    /**
     * Set Application ID.
     * @param TenantId Application ID.
     */
    public void setTenantId(String TenantId) {
        this.TenantId = TenantId;
    }

    /**
     * Get Root account ID. 
     * @return OwnerUserId Root account ID.
     */
    public String getOwnerUserId() {
        return this.OwnerUserId;
    }

    /**
     * Set Root account ID.
     * @param OwnerUserId Root account ID.
     */
    public void setOwnerUserId(String OwnerUserId) {
        this.OwnerUserId = OwnerUserId;
    }

    /**
     * Get Sub-account ID. 
     * @return UserId Sub-account ID.
     */
    public String getUserId() {
        return this.UserId;
    }

    /**
     * Set Sub-account ID.
     * @param UserId Sub-account ID.
     */
    public void setUserId(String UserId) {
        this.UserId = UserId;
    }

    /**
     * Get Unique ID 
     * @return UniqueId Unique ID
     */
    public String getUniqueId() {
        return this.UniqueId;
    }

    /**
     * Set Unique ID
     * @param UniqueId Unique ID
     */
    public void setUniqueId(String UniqueId) {
        this.UniqueId = UniqueId;
    }

    /**
     * Get Read/write permission. Valid values: 0 (read-only) and 1 (read/write). 
     * @return PermissionStatus Read/write permission. Valid values: 0 (read-only) and 1 (read/write).
     */
    public Long getPermissionStatus() {
        return this.PermissionStatus;
    }

    /**
     * Set Read/write permission. Valid values: 0 (read-only) and 1 (read/write).
     * @param PermissionStatus Read/write permission. Valid values: 0 (read-only) and 1 (read/write).
     */
    public void setPermissionStatus(Long PermissionStatus) {
        this.PermissionStatus = PermissionStatus;
    }

    /**
     * Get Table list. 
     * @return TableList Table list.
     */
    public SourceVO [] getTableList() {
        return this.TableList;
    }

    /**
     * Set Table list.
     * @param TableList Table list.
     */
    public void setTableList(SourceVO [] TableList) {
        this.TableList = TableList;
    }

    /**
     * Get YAML ID 
     * @return YamlId YAML ID
     */
    public String getYamlId() {
        return this.YamlId;
    }

    /**
     * Set YAML ID
     * @param YamlId YAML ID
     */
    public void setYamlId(String YamlId) {
        this.YamlId = YamlId;
    }

    /**
     * Get Creation source type. Valid values: 0 (form creation) and 1 (YAML creation). 
     * @return CreateSourceType Creation source type. Valid values: 0 (form creation) and 1 (YAML creation).
     */
    public Long getCreateSourceType() {
        return this.CreateSourceType;
    }

    /**
     * Set Creation source type. Valid values: 0 (form creation) and 1 (YAML creation).
     * @param CreateSourceType Creation source type. Valid values: 0 (form creation) and 1 (YAML creation).
     */
    public void setCreateSourceType(Long CreateSourceType) {
        this.CreateSourceType = CreateSourceType;
    }

    /**
     * Get Creator ID. 
     * @return CreateUserId Creator ID.
     */
    public String getCreateUserId() {
        return this.CreateUserId;
    }

    /**
     * Set Creator ID.
     * @param CreateUserId Creator ID.
     */
    public void setCreateUserId(String CreateUserId) {
        this.CreateUserId = CreateUserId;
    }

    /**
     * Get Creator. 
     * @return CreateUserName Creator.
     */
    public String getCreateUserName() {
        return this.CreateUserName;
    }

    /**
     * Set Creator.
     * @param CreateUserName Creator.
     */
    public void setCreateUserName(String CreateUserName) {
        this.CreateUserName = CreateUserName;
    }

    /**
     * Get Creation time (a millisecond timestamp). 
     * @return CreateTime Creation time (a millisecond timestamp).
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set Creation time (a millisecond timestamp).
     * @param CreateTime Creation time (a millisecond timestamp).
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get Updater ID 
     * @return UpdateUserId Updater ID
     */
    public String getUpdateUserId() {
        return this.UpdateUserId;
    }

    /**
     * Set Updater ID
     * @param UpdateUserId Updater ID
     */
    public void setUpdateUserId(String UpdateUserId) {
        this.UpdateUserId = UpdateUserId;
    }

    /**
     * Get Updater 
     * @return UpdateUserName Updater
     */
    public String getUpdateUserName() {
        return this.UpdateUserName;
    }

    /**
     * Set Updater
     * @param UpdateUserName Updater
     */
    public void setUpdateUserName(String UpdateUserName) {
        this.UpdateUserName = UpdateUserName;
    }

    /**
     * Get Update time (a millisecond timestamp). 
     * @return UpdateTime Update time (a millisecond timestamp).
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set Update time (a millisecond timestamp).
     * @param UpdateTime Update time (a millisecond timestamp).
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get Workspace ID. 
     * @return WorkspaceId Workspace ID.
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set Workspace ID.
     * @param WorkspaceId Workspace ID.
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get Workspace name. 
     * @return WorkspaceName Workspace name.
     */
    public String getWorkspaceName() {
        return this.WorkspaceName;
    }

    /**
     * Set Workspace name.
     * @param WorkspaceName Workspace name.
     */
    public void setWorkspaceName(String WorkspaceName) {
        this.WorkspaceName = WorkspaceName;
    }

    /**
     * Get Directory ID. 
     * @return CatalogId Directory ID.
     */
    public String getCatalogId() {
        return this.CatalogId;
    }

    /**
     * Set Directory ID.
     * @param CatalogId Directory ID.
     */
    public void setCatalogId(String CatalogId) {
        this.CatalogId = CatalogId;
    }

    /**
     * Get Directory name. 
     * @return CatalogName Directory name.
     */
    public String getCatalogName() {
        return this.CatalogName;
    }

    /**
     * Set Directory name.
     * @param CatalogName Directory name.
     */
    public void setCatalogName(String CatalogName) {
        this.CatalogName = CatalogName;
    }

    /**
     * Get Permission list. 
     * @return PermissionPoints Permission list.
     */
    public Long [] getPermissionPoints() {
        return this.PermissionPoints;
    }

    /**
     * Set Permission list.
     * @param PermissionPoints Permission list.
     */
    public void setPermissionPoints(Long [] PermissionPoints) {
        this.PermissionPoints = PermissionPoints;
    }

    /**
     * Get Associated dimension list. 
     * @return RelatedDimensionList Associated dimension list.
     */
    public SimpleDimensionVO [] getRelatedDimensionList() {
        return this.RelatedDimensionList;
    }

    /**
     * Set Associated dimension list.
     * @param RelatedDimensionList Associated dimension list.
     */
    public void setRelatedDimensionList(SimpleDimensionVO [] RelatedDimensionList) {
        this.RelatedDimensionList = RelatedDimensionList;
    }

    /**
     * Get Tag list. 
     * @return Tags Tag list.
     */
    public TagRefVO [] getTags() {
        return this.Tags;
    }

    /**
     * Set Tag list.
     * @param Tags Tag list.
     */
    public void setTags(TagRefVO [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get Logical view list. 
     * @return LogicalViewList Logical view list.
     */
    public SimpleLogicalViewVO [] getLogicalViewList() {
        return this.LogicalViewList;
    }

    /**
     * Set Logical view list.
     * @param LogicalViewList Logical view list.
     */
    public void setLogicalViewList(SimpleLogicalViewVO [] LogicalViewList) {
        this.LogicalViewList = LogicalViewList;
    }

    /**
     * Get <p>Directory source: TCC / SETATS. It is an empty string in direct connection scenarios.</p> 
     * @return CatalogSource <p>Directory source: TCC / SETATS. It is an empty string in direct connection scenarios.</p>
     */
    public String getCatalogSource() {
        return this.CatalogSource;
    }

    /**
     * Set <p>Directory source: TCC / SETATS. It is an empty string in direct connection scenarios.</p>
     * @param CatalogSource <p>Directory source: TCC / SETATS. It is an empty string in direct connection scenarios.</p>
     */
    public void setCatalogSource(String CatalogSource) {
        this.CatalogSource = CatalogSource;
    }

    /**
     * Get Main table data source type: the data source type of the main table when the main table is directly connected (such as MYSQL / DORIS); the data source type of the main logical view when the main table is a logical view; an empty string for platform access (METALAKE / SETATS) or when there is no main table. 
     * @return DatasourceType Main table data source type: the data source type of the main table when the main table is directly connected (such as MYSQL / DORIS); the data source type of the main logical view when the main table is a logical view; an empty string for platform access (METALAKE / SETATS) or when there is no main table.
     */
    public String getDatasourceType() {
        return this.DatasourceType;
    }

    /**
     * Set Main table data source type: the data source type of the main table when the main table is directly connected (such as MYSQL / DORIS); the data source type of the main logical view when the main table is a logical view; an empty string for platform access (METALAKE / SETATS) or when there is no main table.
     * @param DatasourceType Main table data source type: the data source type of the main table when the main table is directly connected (such as MYSQL / DORIS); the data source type of the main logical view when the main table is a logical view; an empty string for platform access (METALAKE / SETATS) or when there is no main table.
     */
    public void setDatasourceType(String DatasourceType) {
        this.DatasourceType = DatasourceType;
    }

    public SemanticModelVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SemanticModelVO(SemanticModelVO source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Label != null) {
            this.Label = new String(source.Label);
        }
        if (source.MetadataStatus != null) {
            this.MetadataStatus = new Long(source.MetadataStatus);
        }
        if (source.OwnerId != null) {
            this.OwnerId = new String(source.OwnerId);
        }
        if (source.OwnerName != null) {
            this.OwnerName = new String(source.OwnerName);
        }
        if (source.RelatedMetricIdList != null) {
            this.RelatedMetricIdList = new String[source.RelatedMetricIdList.length];
            for (int i = 0; i < source.RelatedMetricIdList.length; i++) {
                this.RelatedMetricIdList[i] = new String(source.RelatedMetricIdList[i]);
            }
        }
        if (source.RelatedMetricList != null) {
            this.RelatedMetricList = new SimpleMetricVO[source.RelatedMetricList.length];
            for (int i = 0; i < source.RelatedMetricList.length; i++) {
                this.RelatedMetricList[i] = new SimpleMetricVO(source.RelatedMetricList[i]);
            }
        }
        if (source.MainNode != null) {
            this.MainNode = new SourceVO(source.MainNode);
        }
        if (source.NodeTree != null) {
            this.NodeTree = new NodeTreeVO(source.NodeTree);
        }
        if (source.PublishUserId != null) {
            this.PublishUserId = new String(source.PublishUserId);
        }
        if (source.PublishUserName != null) {
            this.PublishUserName = new String(source.PublishUserName);
        }
        if (source.PublishTime != null) {
            this.PublishTime = new String(source.PublishTime);
        }
        if (source.TenantId != null) {
            this.TenantId = new String(source.TenantId);
        }
        if (source.OwnerUserId != null) {
            this.OwnerUserId = new String(source.OwnerUserId);
        }
        if (source.UserId != null) {
            this.UserId = new String(source.UserId);
        }
        if (source.UniqueId != null) {
            this.UniqueId = new String(source.UniqueId);
        }
        if (source.PermissionStatus != null) {
            this.PermissionStatus = new Long(source.PermissionStatus);
        }
        if (source.TableList != null) {
            this.TableList = new SourceVO[source.TableList.length];
            for (int i = 0; i < source.TableList.length; i++) {
                this.TableList[i] = new SourceVO(source.TableList[i]);
            }
        }
        if (source.YamlId != null) {
            this.YamlId = new String(source.YamlId);
        }
        if (source.CreateSourceType != null) {
            this.CreateSourceType = new Long(source.CreateSourceType);
        }
        if (source.CreateUserId != null) {
            this.CreateUserId = new String(source.CreateUserId);
        }
        if (source.CreateUserName != null) {
            this.CreateUserName = new String(source.CreateUserName);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateUserId != null) {
            this.UpdateUserId = new String(source.UpdateUserId);
        }
        if (source.UpdateUserName != null) {
            this.UpdateUserName = new String(source.UpdateUserName);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.WorkspaceName != null) {
            this.WorkspaceName = new String(source.WorkspaceName);
        }
        if (source.CatalogId != null) {
            this.CatalogId = new String(source.CatalogId);
        }
        if (source.CatalogName != null) {
            this.CatalogName = new String(source.CatalogName);
        }
        if (source.PermissionPoints != null) {
            this.PermissionPoints = new Long[source.PermissionPoints.length];
            for (int i = 0; i < source.PermissionPoints.length; i++) {
                this.PermissionPoints[i] = new Long(source.PermissionPoints[i]);
            }
        }
        if (source.RelatedDimensionList != null) {
            this.RelatedDimensionList = new SimpleDimensionVO[source.RelatedDimensionList.length];
            for (int i = 0; i < source.RelatedDimensionList.length; i++) {
                this.RelatedDimensionList[i] = new SimpleDimensionVO(source.RelatedDimensionList[i]);
            }
        }
        if (source.Tags != null) {
            this.Tags = new TagRefVO[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new TagRefVO(source.Tags[i]);
            }
        }
        if (source.LogicalViewList != null) {
            this.LogicalViewList = new SimpleLogicalViewVO[source.LogicalViewList.length];
            for (int i = 0; i < source.LogicalViewList.length; i++) {
                this.LogicalViewList[i] = new SimpleLogicalViewVO(source.LogicalViewList[i]);
            }
        }
        if (source.CatalogSource != null) {
            this.CatalogSource = new String(source.CatalogSource);
        }
        if (source.DatasourceType != null) {
            this.DatasourceType = new String(source.DatasourceType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Label", this.Label);
        this.setParamSimple(map, prefix + "MetadataStatus", this.MetadataStatus);
        this.setParamSimple(map, prefix + "OwnerId", this.OwnerId);
        this.setParamSimple(map, prefix + "OwnerName", this.OwnerName);
        this.setParamArraySimple(map, prefix + "RelatedMetricIdList.", this.RelatedMetricIdList);
        this.setParamArrayObj(map, prefix + "RelatedMetricList.", this.RelatedMetricList);
        this.setParamObj(map, prefix + "MainNode.", this.MainNode);
        this.setParamObj(map, prefix + "NodeTree.", this.NodeTree);
        this.setParamSimple(map, prefix + "PublishUserId", this.PublishUserId);
        this.setParamSimple(map, prefix + "PublishUserName", this.PublishUserName);
        this.setParamSimple(map, prefix + "PublishTime", this.PublishTime);
        this.setParamSimple(map, prefix + "TenantId", this.TenantId);
        this.setParamSimple(map, prefix + "OwnerUserId", this.OwnerUserId);
        this.setParamSimple(map, prefix + "UserId", this.UserId);
        this.setParamSimple(map, prefix + "UniqueId", this.UniqueId);
        this.setParamSimple(map, prefix + "PermissionStatus", this.PermissionStatus);
        this.setParamArrayObj(map, prefix + "TableList.", this.TableList);
        this.setParamSimple(map, prefix + "YamlId", this.YamlId);
        this.setParamSimple(map, prefix + "CreateSourceType", this.CreateSourceType);
        this.setParamSimple(map, prefix + "CreateUserId", this.CreateUserId);
        this.setParamSimple(map, prefix + "CreateUserName", this.CreateUserName);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateUserId", this.UpdateUserId);
        this.setParamSimple(map, prefix + "UpdateUserName", this.UpdateUserName);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "WorkspaceName", this.WorkspaceName);
        this.setParamSimple(map, prefix + "CatalogId", this.CatalogId);
        this.setParamSimple(map, prefix + "CatalogName", this.CatalogName);
        this.setParamArraySimple(map, prefix + "PermissionPoints.", this.PermissionPoints);
        this.setParamArrayObj(map, prefix + "RelatedDimensionList.", this.RelatedDimensionList);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamArrayObj(map, prefix + "LogicalViewList.", this.LogicalViewList);
        this.setParamSimple(map, prefix + "CatalogSource", this.CatalogSource);
        this.setParamSimple(map, prefix + "DatasourceType", this.DatasourceType);

    }
}

