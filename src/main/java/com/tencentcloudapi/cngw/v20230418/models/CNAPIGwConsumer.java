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

public class CNAPIGwConsumer extends AbstractModel {

    /**
    * <p>Consumer ID.</p>
    */
    @SerializedName("ConsumerId")
    @Expose
    private String ConsumerId;

    /**
    * <p>Name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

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
    * <p>Consumer priority.</p><p>Enumeration values:</p><ul><li>High: High priority</li><li>Medium: Medium priority</li><li>Low: Low priority</li></ul>
    */
    @SerializedName("Priority")
    @Expose
    private String Priority;

    /**
    * <p>Description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Consumer group.</p>
    */
    @SerializedName("ConsumerGroups")
    @Expose
    private CNAPIGwConsumerGroup [] ConsumerGroups;

    /**
    * <p>Synchronization status.</p><p>Enumeration values:</p><ul><li>Fail: Failed</li></ul>
    */
    @SerializedName("SyncStatus")
    @Expose
    private String SyncStatus;

    /**
    * <p>Resource type.</p><p>Enumeration values:</p><ul><li>ModelService: Model service</li><li>Consumer: Consumer</li><li>SecretKey: Secret key</li></ul>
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
    * <p>Display name of the consumer. The directory synchronization object can be different from the login name.</p>
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
    * <p>Consumer login name.</p>
    */
    @SerializedName("UserName")
    @Expose
    private String UserName;

    /**
    * <p>Directory consumer status: active / disabled / soft_deleted. The original values of the existing API are retained and not converted to AIGW enums.</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Consumer source: manual / sync. Directory isolation and read-only rules for synchronization objects are retained.</p>
    */
    @SerializedName("Origin")
    @Expose
    private String Origin;

    /**
    * <p>ID of the synchronization source that created this consumer. This can be empty for manual consumers.</p>
    */
    @SerializedName("SyncSourceId")
    @Expose
    private String SyncSourceId;

    /**
    * <p>Stable identifier of the object in the external directory. This can be empty for manual consumers.</p>
    */
    @SerializedName("ExternalId")
    @Expose
    private String ExternalId;

    /**
    * <p>Available scope of the model.</p>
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
    * <p>Model scope inherited from the consumer group.</p>
    */
    @SerializedName("ConsumerInheritModelScope")
    @Expose
    private AIGWConsumerModelScope ConsumerInheritModelScope;

    /**
     * Get <p>Consumer ID.</p> 
     * @return ConsumerId <p>Consumer ID.</p>
     */
    public String getConsumerId() {
        return this.ConsumerId;
    }

    /**
     * Set <p>Consumer ID.</p>
     * @param ConsumerId <p>Consumer ID.</p>
     */
    public void setConsumerId(String ConsumerId) {
        this.ConsumerId = ConsumerId;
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
     * Get <p>Consumer priority.</p><p>Enumeration values:</p><ul><li>High: High priority</li><li>Medium: Medium priority</li><li>Low: Low priority</li></ul> 
     * @return Priority <p>Consumer priority.</p><p>Enumeration values:</p><ul><li>High: High priority</li><li>Medium: Medium priority</li><li>Low: Low priority</li></ul>
     */
    public String getPriority() {
        return this.Priority;
    }

    /**
     * Set <p>Consumer priority.</p><p>Enumeration values:</p><ul><li>High: High priority</li><li>Medium: Medium priority</li><li>Low: Low priority</li></ul>
     * @param Priority <p>Consumer priority.</p><p>Enumeration values:</p><ul><li>High: High priority</li><li>Medium: Medium priority</li><li>Low: Low priority</li></ul>
     */
    public void setPriority(String Priority) {
        this.Priority = Priority;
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
     * Get <p>Consumer group.</p> 
     * @return ConsumerGroups <p>Consumer group.</p>
     */
    public CNAPIGwConsumerGroup [] getConsumerGroups() {
        return this.ConsumerGroups;
    }

    /**
     * Set <p>Consumer group.</p>
     * @param ConsumerGroups <p>Consumer group.</p>
     */
    public void setConsumerGroups(CNAPIGwConsumerGroup [] ConsumerGroups) {
        this.ConsumerGroups = ConsumerGroups;
    }

    /**
     * Get <p>Synchronization status.</p><p>Enumeration values:</p><ul><li>Fail: Failed</li></ul> 
     * @return SyncStatus <p>Synchronization status.</p><p>Enumeration values:</p><ul><li>Fail: Failed</li></ul>
     */
    public String getSyncStatus() {
        return this.SyncStatus;
    }

    /**
     * Set <p>Synchronization status.</p><p>Enumeration values:</p><ul><li>Fail: Failed</li></ul>
     * @param SyncStatus <p>Synchronization status.</p><p>Enumeration values:</p><ul><li>Fail: Failed</li></ul>
     */
    public void setSyncStatus(String SyncStatus) {
        this.SyncStatus = SyncStatus;
    }

    /**
     * Get <p>Resource type.</p><p>Enumeration values:</p><ul><li>ModelService: Model service</li><li>Consumer: Consumer</li><li>SecretKey: Secret key</li></ul> 
     * @return SourceType <p>Resource type.</p><p>Enumeration values:</p><ul><li>ModelService: Model service</li><li>Consumer: Consumer</li><li>SecretKey: Secret key</li></ul>
     */
    public String getSourceType() {
        return this.SourceType;
    }

    /**
     * Set <p>Resource type.</p><p>Enumeration values:</p><ul><li>ModelService: Model service</li><li>Consumer: Consumer</li><li>SecretKey: Secret key</li></ul>
     * @param SourceType <p>Resource type.</p><p>Enumeration values:</p><ul><li>ModelService: Model service</li><li>Consumer: Consumer</li><li>SecretKey: Secret key</li></ul>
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
     * Get <p>Display name of the consumer. The directory synchronization object can be different from the login name.</p> 
     * @return DisplayName <p>Display name of the consumer. The directory synchronization object can be different from the login name.</p>
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set <p>Display name of the consumer. The directory synchronization object can be different from the login name.</p>
     * @param DisplayName <p>Display name of the consumer. The directory synchronization object can be different from the login name.</p>
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    /**
     * Get <p>Consumer login name.</p> 
     * @return UserName <p>Consumer login name.</p>
     */
    public String getUserName() {
        return this.UserName;
    }

    /**
     * Set <p>Consumer login name.</p>
     * @param UserName <p>Consumer login name.</p>
     */
    public void setUserName(String UserName) {
        this.UserName = UserName;
    }

    /**
     * Get <p>Directory consumer status: active / disabled / soft_deleted. The original values of the existing API are retained and not converted to AIGW enums.</p> 
     * @return Status <p>Directory consumer status: active / disabled / soft_deleted. The original values of the existing API are retained and not converted to AIGW enums.</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Directory consumer status: active / disabled / soft_deleted. The original values of the existing API are retained and not converted to AIGW enums.</p>
     * @param Status <p>Directory consumer status: active / disabled / soft_deleted. The original values of the existing API are retained and not converted to AIGW enums.</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Consumer source: manual / sync. Directory isolation and read-only rules for synchronization objects are retained.</p> 
     * @return Origin <p>Consumer source: manual / sync. Directory isolation and read-only rules for synchronization objects are retained.</p>
     */
    public String getOrigin() {
        return this.Origin;
    }

    /**
     * Set <p>Consumer source: manual / sync. Directory isolation and read-only rules for synchronization objects are retained.</p>
     * @param Origin <p>Consumer source: manual / sync. Directory isolation and read-only rules for synchronization objects are retained.</p>
     */
    public void setOrigin(String Origin) {
        this.Origin = Origin;
    }

    /**
     * Get <p>ID of the synchronization source that created this consumer. This can be empty for manual consumers.</p> 
     * @return SyncSourceId <p>ID of the synchronization source that created this consumer. This can be empty for manual consumers.</p>
     */
    public String getSyncSourceId() {
        return this.SyncSourceId;
    }

    /**
     * Set <p>ID of the synchronization source that created this consumer. This can be empty for manual consumers.</p>
     * @param SyncSourceId <p>ID of the synchronization source that created this consumer. This can be empty for manual consumers.</p>
     */
    public void setSyncSourceId(String SyncSourceId) {
        this.SyncSourceId = SyncSourceId;
    }

    /**
     * Get <p>Stable identifier of the object in the external directory. This can be empty for manual consumers.</p> 
     * @return ExternalId <p>Stable identifier of the object in the external directory. This can be empty for manual consumers.</p>
     */
    public String getExternalId() {
        return this.ExternalId;
    }

    /**
     * Set <p>Stable identifier of the object in the external directory. This can be empty for manual consumers.</p>
     * @param ExternalId <p>Stable identifier of the object in the external directory. This can be empty for manual consumers.</p>
     */
    public void setExternalId(String ExternalId) {
        this.ExternalId = ExternalId;
    }

    /**
     * Get <p>Available scope of the model.</p> 
     * @return ModelScope <p>Available scope of the model.</p>
     */
    public AIGWModelScope getModelScope() {
        return this.ModelScope;
    }

    /**
     * Set <p>Available scope of the model.</p>
     * @param ModelScope <p>Available scope of the model.</p>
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

    /**
     * Get <p>Model scope inherited from the consumer group.</p> 
     * @return ConsumerInheritModelScope <p>Model scope inherited from the consumer group.</p>
     */
    public AIGWConsumerModelScope getConsumerInheritModelScope() {
        return this.ConsumerInheritModelScope;
    }

    /**
     * Set <p>Model scope inherited from the consumer group.</p>
     * @param ConsumerInheritModelScope <p>Model scope inherited from the consumer group.</p>
     */
    public void setConsumerInheritModelScope(AIGWConsumerModelScope ConsumerInheritModelScope) {
        this.ConsumerInheritModelScope = ConsumerInheritModelScope;
    }

    public CNAPIGwConsumer() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CNAPIGwConsumer(CNAPIGwConsumer source) {
        if (source.ConsumerId != null) {
            this.ConsumerId = new String(source.ConsumerId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.Priority != null) {
            this.Priority = new String(source.Priority);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ConsumerGroups != null) {
            this.ConsumerGroups = new CNAPIGwConsumerGroup[source.ConsumerGroups.length];
            for (int i = 0; i < source.ConsumerGroups.length; i++) {
                this.ConsumerGroups[i] = new CNAPIGwConsumerGroup(source.ConsumerGroups[i]);
            }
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
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
        if (source.UserName != null) {
            this.UserName = new String(source.UserName);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Origin != null) {
            this.Origin = new String(source.Origin);
        }
        if (source.SyncSourceId != null) {
            this.SyncSourceId = new String(source.SyncSourceId);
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
        if (source.ConsumerInheritModelScope != null) {
            this.ConsumerInheritModelScope = new AIGWConsumerModelScope(source.ConsumerInheritModelScope);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ConsumerId", this.ConsumerId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamSimple(map, prefix + "Priority", this.Priority);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamArrayObj(map, prefix + "ConsumerGroups.", this.ConsumerGroups);
        this.setParamSimple(map, prefix + "SyncStatus", this.SyncStatus);
        this.setParamSimple(map, prefix + "SourceType", this.SourceType);
        this.setParamSimple(map, prefix + "SyncedVersion", this.SyncedVersion);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);
        this.setParamSimple(map, prefix + "UserName", this.UserName);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Origin", this.Origin);
        this.setParamSimple(map, prefix + "SyncSourceId", this.SyncSourceId);
        this.setParamSimple(map, prefix + "ExternalId", this.ExternalId);
        this.setParamObj(map, prefix + "ModelScope.", this.ModelScope);
        this.setParamArrayObj(map, prefix + "EffectiveAllowedModels.", this.EffectiveAllowedModels);
        this.setParamObj(map, prefix + "ConsumerInheritModelScope.", this.ConsumerInheritModelScope);

    }
}

