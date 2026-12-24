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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CNAPIGwConsumerGroup extends AbstractModel {

    /**
    * <p>Group id.</p>
    */
    @SerializedName("ConsumerGroupId")
    @Expose
    private String ConsumerGroupId;

    /**
    * <p>Name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Status: Disable/Enable.</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Creation time.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Update time yyyy-MM-dd hh:mm:ss</p>
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
    * <p>Number of bound consumers.</p>
    */
    @SerializedName("BindCount")
    @Expose
    private Long BindCount;

    /**
    * <p>Synchronization status.</p><p>Enumeration values:</p><ul><li>Fail: Failed</li><li>Succes: Succeeded</li></ul>
    */
    @SerializedName("SyncStatus")
    @Expose
    private String SyncStatus;

    /**
    * <p>Resource type.</p><p>Enumeration values:</p><ul><li>Public: Public</li><li>Private: Private</li><li>SourceDeleted: Source deleted</li></ul>
    */
    @SerializedName("SourceType")
    @Expose
    private String SourceType;

    /**
    * <p>Synchronization version.</p>
    */
    @SerializedName("SyncedVersion")
    @Expose
    private String SyncedVersion;

    /**
    * <p>Read-only external identifier of the retained organization department. Returned only for SoftDeleted objects. Used for subsequent deletion checks and not displayed on the basic information page.</p>
    */
    @SerializedName("ExternalId")
    @Expose
    private String ExternalId;

    /**
    * <p>Available scope of models in the group.</p>
    */
    @SerializedName("ModelScope")
    @Expose
    private AIGWModelScope ModelScope;

    /**
    * <p>Effective model + provider details.</p>
    */
    @SerializedName("EffectiveAllowedModels")
    @Expose
    private AIGWAllowedModel [] EffectiveAllowedModels;

    /**
     * Get <p>Group id.</p> 
     * @return ConsumerGroupId <p>Group id.</p>
     */
    public String getConsumerGroupId() {
        return this.ConsumerGroupId;
    }

    /**
     * Set <p>Group id.</p>
     * @param ConsumerGroupId <p>Group id.</p>
     */
    public void setConsumerGroupId(String ConsumerGroupId) {
        this.ConsumerGroupId = ConsumerGroupId;
    }

    /**
     * Get <p>Name.</p> 
     * @return Name <p>Name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Name.</p>
     * @param Name <p>Name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Status: Disable/Enable.</p> 
     * @return Status <p>Status: Disable/Enable.</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Status: Disable/Enable.</p>
     * @param Status <p>Status: Disable/Enable.</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Description.</p> 
     * @return Description <p>Description.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Description.</p>
     * @param Description <p>Description.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Creation time.</p> 
     * @return CreateTime <p>Creation time.</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time.</p>
     * @param CreateTime <p>Creation time.</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Update time yyyy-MM-dd hh:mm:ss</p> 
     * @return ModifyTime <p>Update time yyyy-MM-dd hh:mm:ss</p>
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set <p>Update time yyyy-MM-dd hh:mm:ss</p>
     * @param ModifyTime <p>Update time yyyy-MM-dd hh:mm:ss</p>
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    /**
     * Get <p>Number of bound consumers.</p> 
     * @return BindCount <p>Number of bound consumers.</p>
     */
    public Long getBindCount() {
        return this.BindCount;
    }

    /**
     * Set <p>Number of bound consumers.</p>
     * @param BindCount <p>Number of bound consumers.</p>
     */
    public void setBindCount(Long BindCount) {
        this.BindCount = BindCount;
    }

    /**
     * Get <p>Synchronization status.</p><p>Enumeration values:</p><ul><li>Fail: Failed</li><li>Succes: Succeeded</li></ul> 
     * @return SyncStatus <p>Synchronization status.</p><p>Enumeration values:</p><ul><li>Fail: Failed</li><li>Succes: Succeeded</li></ul>
     */
    public String getSyncStatus() {
        return this.SyncStatus;
    }

    /**
     * Set <p>Synchronization status.</p><p>Enumeration values:</p><ul><li>Fail: Failed</li><li>Succes: Succeeded</li></ul>
     * @param SyncStatus <p>Synchronization status.</p><p>Enumeration values:</p><ul><li>Fail: Failed</li><li>Succes: Succeeded</li></ul>
     */
    public void setSyncStatus(String SyncStatus) {
        this.SyncStatus = SyncStatus;
    }

    /**
     * Get <p>Resource type.</p><p>Enumeration values:</p><ul><li>Public: Public</li><li>Private: Private</li><li>SourceDeleted: Source deleted</li></ul> 
     * @return SourceType <p>Resource type.</p><p>Enumeration values:</p><ul><li>Public: Public</li><li>Private: Private</li><li>SourceDeleted: Source deleted</li></ul>
     */
    public String getSourceType() {
        return this.SourceType;
    }

    /**
     * Set <p>Resource type.</p><p>Enumeration values:</p><ul><li>Public: Public</li><li>Private: Private</li><li>SourceDeleted: Source deleted</li></ul>
     * @param SourceType <p>Resource type.</p><p>Enumeration values:</p><ul><li>Public: Public</li><li>Private: Private</li><li>SourceDeleted: Source deleted</li></ul>
     */
    public void setSourceType(String SourceType) {
        this.SourceType = SourceType;
    }

    /**
     * Get <p>Synchronization version.</p> 
     * @return SyncedVersion <p>Synchronization version.</p>
     */
    public String getSyncedVersion() {
        return this.SyncedVersion;
    }

    /**
     * Set <p>Synchronization version.</p>
     * @param SyncedVersion <p>Synchronization version.</p>
     */
    public void setSyncedVersion(String SyncedVersion) {
        this.SyncedVersion = SyncedVersion;
    }

    /**
     * Get <p>Read-only external identifier of the retained organization department. Returned only for SoftDeleted objects. Used for subsequent deletion checks and not displayed on the basic information page.</p> 
     * @return ExternalId <p>Read-only external identifier of the retained organization department. Returned only for SoftDeleted objects. Used for subsequent deletion checks and not displayed on the basic information page.</p>
     */
    public String getExternalId() {
        return this.ExternalId;
    }

    /**
     * Set <p>Read-only external identifier of the retained organization department. Returned only for SoftDeleted objects. Used for subsequent deletion checks and not displayed on the basic information page.</p>
     * @param ExternalId <p>Read-only external identifier of the retained organization department. Returned only for SoftDeleted objects. Used for subsequent deletion checks and not displayed on the basic information page.</p>
     */
    public void setExternalId(String ExternalId) {
        this.ExternalId = ExternalId;
    }

    /**
     * Get <p>Available scope of models in the group.</p> 
     * @return ModelScope <p>Available scope of models in the group.</p>
     */
    public AIGWModelScope getModelScope() {
        return this.ModelScope;
    }

    /**
     * Set <p>Available scope of models in the group.</p>
     * @param ModelScope <p>Available scope of models in the group.</p>
     */
    public void setModelScope(AIGWModelScope ModelScope) {
        this.ModelScope = ModelScope;
    }

    /**
     * Get <p>Effective model + provider details.</p> 
     * @return EffectiveAllowedModels <p>Effective model + provider details.</p>
     */
    public AIGWAllowedModel [] getEffectiveAllowedModels() {
        return this.EffectiveAllowedModels;
    }

    /**
     * Set <p>Effective model + provider details.</p>
     * @param EffectiveAllowedModels <p>Effective model + provider details.</p>
     */
    public void setEffectiveAllowedModels(AIGWAllowedModel [] EffectiveAllowedModels) {
        this.EffectiveAllowedModels = EffectiveAllowedModels;
    }

    public CNAPIGwConsumerGroup() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CNAPIGwConsumerGroup(CNAPIGwConsumerGroup source) {
        if (source.ConsumerGroupId != null) {
            this.ConsumerGroupId = new String(source.ConsumerGroupId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.BindCount != null) {
            this.BindCount = new Long(source.BindCount);
        }
        if (source.SyncStatus != null) {
            this.SyncStatus = new String(source.SyncStatus);
        }
        if (source.SourceType != null) {
            this.SourceType = new String(source.SourceType);
        }
        if (source.SyncedVersion != null) {
            this.SyncedVersion = new String(source.SyncedVersion);
        }
        if (source.ExternalId != null) {
            this.ExternalId = new String(source.ExternalId);
        }
        if (source.ModelScope != null) {
            this.ModelScope = new AIGWModelScope(source.ModelScope);
        }
        if (source.EffectiveAllowedModels != null) {
            this.EffectiveAllowedModels = new AIGWAllowedModel[source.EffectiveAllowedModels.length];
            for (int i = 0; i < source.EffectiveAllowedModels.length; i++) {
                this.EffectiveAllowedModels[i] = new AIGWAllowedModel(source.EffectiveAllowedModels[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ConsumerGroupId", this.ConsumerGroupId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamSimple(map, prefix + "BindCount", this.BindCount);
        this.setParamSimple(map, prefix + "SyncStatus", this.SyncStatus);
        this.setParamSimple(map, prefix + "SourceType", this.SourceType);
        this.setParamSimple(map, prefix + "SyncedVersion", this.SyncedVersion);
        this.setParamSimple(map, prefix + "ExternalId", this.ExternalId);
        this.setParamObj(map, prefix + "ModelScope.", this.ModelScope);
        this.setParamArrayObj(map, prefix + "EffectiveAllowedModels.", this.EffectiveAllowedModels);

    }
}

