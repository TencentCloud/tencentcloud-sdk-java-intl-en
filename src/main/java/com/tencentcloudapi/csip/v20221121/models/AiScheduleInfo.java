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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AiScheduleInfo extends AbstractModel {

    /**
    * <p>AI scheduled task ID.</p>
    */
    @SerializedName("ScheduleId")
    @Expose
    private String ScheduleId;

    /**
    * <p>Task name. Maximum 128 characters.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Execution prompt. Maximum 2048 characters.</p>
    */
    @SerializedName("Prompts")
    @Expose
    private String Prompts;

    /**
    * <p>Status. Valid values: 1 (enabled) and 2 (disabled).</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>Trigger</p>
    */
    @SerializedName("Triggers")
    @Expose
    private AiScheduleTriggerInfo [] Triggers;

    /**
    * <p>Maximum trigger count. 0 indicates unlimited.</p>
    */
    @SerializedName("MaxFireCount")
    @Expose
    private Long MaxFireCount;

    /**
    * <p>Triggered count.</p>
    */
    @SerializedName("CurrentFireCount")
    @Expose
    private Long CurrentFireCount;

    /**
    * <p>Effective start time, Unix timestamp in milliseconds. 0 indicates immediate effect.</p>
    */
    @SerializedName("StartTime")
    @Expose
    private Long StartTime;

    /**
    * <p>Effective end time, Unix timestamp in milliseconds. 0 indicates never expires.</p>
    */
    @SerializedName("EndTime")
    @Expose
    private Long EndTime;

    /**
    * <p>Creation time, Unix timestamp in milliseconds.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private Long CreateTime;

    /**
    * <p>Update time, Unix timestamp in milliseconds.</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private Long UpdateTime;

    /**
    * <p>Identity information.</p>
    */
    @SerializedName("Identity")
    @Expose
    private AIScheduleUserIdentity Identity;

    /**
    * <p>Scheduled task type. HUNT: scheduled task for hunting analysis. This field is not returned for general tasks (general tasks are used by default).</p><p>Valid values:</p><ul><li>HUNT: scheduled task for hunting analysis</li></ul><p>Default value: GENERAL</p>
    */
    @SerializedName("ScheduleType")
    @Expose
    private String ScheduleType;

    /**
    * <p>Primary key of the configuration for the scheduled hunting analysis task. Returned only when ScheduleType=HUNT. Used for displaying and locating the configuration record in edit mode.</p>
    */
    @SerializedName("ConfigId")
    @Expose
    private String ConfigId;

    /**
     * Get <p>AI scheduled task ID.</p> 
     * @return ScheduleId <p>AI scheduled task ID.</p>
     */
    public String getScheduleId() {
        return this.ScheduleId;
    }

    /**
     * Set <p>AI scheduled task ID.</p>
     * @param ScheduleId <p>AI scheduled task ID.</p>
     */
    public void setScheduleId(String ScheduleId) {
        this.ScheduleId = ScheduleId;
    }

    /**
     * Get <p>Task name. Maximum 128 characters.</p> 
     * @return Name <p>Task name. Maximum 128 characters.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Task name. Maximum 128 characters.</p>
     * @param Name <p>Task name. Maximum 128 characters.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Execution prompt. Maximum 2048 characters.</p> 
     * @return Prompts <p>Execution prompt. Maximum 2048 characters.</p>
     */
    public String getPrompts() {
        return this.Prompts;
    }

    /**
     * Set <p>Execution prompt. Maximum 2048 characters.</p>
     * @param Prompts <p>Execution prompt. Maximum 2048 characters.</p>
     */
    public void setPrompts(String Prompts) {
        this.Prompts = Prompts;
    }

    /**
     * Get <p>Status. Valid values: 1 (enabled) and 2 (disabled).</p> 
     * @return Status <p>Status. Valid values: 1 (enabled) and 2 (disabled).</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Status. Valid values: 1 (enabled) and 2 (disabled).</p>
     * @param Status <p>Status. Valid values: 1 (enabled) and 2 (disabled).</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Trigger</p> 
     * @return Triggers <p>Trigger</p>
     */
    public AiScheduleTriggerInfo [] getTriggers() {
        return this.Triggers;
    }

    /**
     * Set <p>Trigger</p>
     * @param Triggers <p>Trigger</p>
     */
    public void setTriggers(AiScheduleTriggerInfo [] Triggers) {
        this.Triggers = Triggers;
    }

    /**
     * Get <p>Maximum trigger count. 0 indicates unlimited.</p> 
     * @return MaxFireCount <p>Maximum trigger count. 0 indicates unlimited.</p>
     */
    public Long getMaxFireCount() {
        return this.MaxFireCount;
    }

    /**
     * Set <p>Maximum trigger count. 0 indicates unlimited.</p>
     * @param MaxFireCount <p>Maximum trigger count. 0 indicates unlimited.</p>
     */
    public void setMaxFireCount(Long MaxFireCount) {
        this.MaxFireCount = MaxFireCount;
    }

    /**
     * Get <p>Triggered count.</p> 
     * @return CurrentFireCount <p>Triggered count.</p>
     */
    public Long getCurrentFireCount() {
        return this.CurrentFireCount;
    }

    /**
     * Set <p>Triggered count.</p>
     * @param CurrentFireCount <p>Triggered count.</p>
     */
    public void setCurrentFireCount(Long CurrentFireCount) {
        this.CurrentFireCount = CurrentFireCount;
    }

    /**
     * Get <p>Effective start time, Unix timestamp in milliseconds. 0 indicates immediate effect.</p> 
     * @return StartTime <p>Effective start time, Unix timestamp in milliseconds. 0 indicates immediate effect.</p>
     */
    public Long getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>Effective start time, Unix timestamp in milliseconds. 0 indicates immediate effect.</p>
     * @param StartTime <p>Effective start time, Unix timestamp in milliseconds. 0 indicates immediate effect.</p>
     */
    public void setStartTime(Long StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>Effective end time, Unix timestamp in milliseconds. 0 indicates never expires.</p> 
     * @return EndTime <p>Effective end time, Unix timestamp in milliseconds. 0 indicates never expires.</p>
     */
    public Long getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>Effective end time, Unix timestamp in milliseconds. 0 indicates never expires.</p>
     * @param EndTime <p>Effective end time, Unix timestamp in milliseconds. 0 indicates never expires.</p>
     */
    public void setEndTime(Long EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>Creation time, Unix timestamp in milliseconds.</p> 
     * @return CreateTime <p>Creation time, Unix timestamp in milliseconds.</p>
     */
    public Long getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time, Unix timestamp in milliseconds.</p>
     * @param CreateTime <p>Creation time, Unix timestamp in milliseconds.</p>
     */
    public void setCreateTime(Long CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Update time, Unix timestamp in milliseconds.</p> 
     * @return UpdateTime <p>Update time, Unix timestamp in milliseconds.</p>
     */
    public Long getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>Update time, Unix timestamp in milliseconds.</p>
     * @param UpdateTime <p>Update time, Unix timestamp in milliseconds.</p>
     */
    public void setUpdateTime(Long UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>Identity information.</p> 
     * @return Identity <p>Identity information.</p>
     */
    public AIScheduleUserIdentity getIdentity() {
        return this.Identity;
    }

    /**
     * Set <p>Identity information.</p>
     * @param Identity <p>Identity information.</p>
     */
    public void setIdentity(AIScheduleUserIdentity Identity) {
        this.Identity = Identity;
    }

    /**
     * Get <p>Scheduled task type. HUNT: scheduled task for hunting analysis. This field is not returned for general tasks (general tasks are used by default).</p><p>Valid values:</p><ul><li>HUNT: scheduled task for hunting analysis</li></ul><p>Default value: GENERAL</p> 
     * @return ScheduleType <p>Scheduled task type. HUNT: scheduled task for hunting analysis. This field is not returned for general tasks (general tasks are used by default).</p><p>Valid values:</p><ul><li>HUNT: scheduled task for hunting analysis</li></ul><p>Default value: GENERAL</p>
     */
    public String getScheduleType() {
        return this.ScheduleType;
    }

    /**
     * Set <p>Scheduled task type. HUNT: scheduled task for hunting analysis. This field is not returned for general tasks (general tasks are used by default).</p><p>Valid values:</p><ul><li>HUNT: scheduled task for hunting analysis</li></ul><p>Default value: GENERAL</p>
     * @param ScheduleType <p>Scheduled task type. HUNT: scheduled task for hunting analysis. This field is not returned for general tasks (general tasks are used by default).</p><p>Valid values:</p><ul><li>HUNT: scheduled task for hunting analysis</li></ul><p>Default value: GENERAL</p>
     */
    public void setScheduleType(String ScheduleType) {
        this.ScheduleType = ScheduleType;
    }

    /**
     * Get <p>Primary key of the configuration for the scheduled hunting analysis task. Returned only when ScheduleType=HUNT. Used for displaying and locating the configuration record in edit mode.</p> 
     * @return ConfigId <p>Primary key of the configuration for the scheduled hunting analysis task. Returned only when ScheduleType=HUNT. Used for displaying and locating the configuration record in edit mode.</p>
     */
    public String getConfigId() {
        return this.ConfigId;
    }

    /**
     * Set <p>Primary key of the configuration for the scheduled hunting analysis task. Returned only when ScheduleType=HUNT. Used for displaying and locating the configuration record in edit mode.</p>
     * @param ConfigId <p>Primary key of the configuration for the scheduled hunting analysis task. Returned only when ScheduleType=HUNT. Used for displaying and locating the configuration record in edit mode.</p>
     */
    public void setConfigId(String ConfigId) {
        this.ConfigId = ConfigId;
    }

    public AiScheduleInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AiScheduleInfo(AiScheduleInfo source) {
        if (source.ScheduleId != null) {
            this.ScheduleId = new String(source.ScheduleId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Prompts != null) {
            this.Prompts = new String(source.Prompts);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.Triggers != null) {
            this.Triggers = new AiScheduleTriggerInfo[source.Triggers.length];
            for (int i = 0; i < source.Triggers.length; i++) {
                this.Triggers[i] = new AiScheduleTriggerInfo(source.Triggers[i]);
            }
        }
        if (source.MaxFireCount != null) {
            this.MaxFireCount = new Long(source.MaxFireCount);
        }
        if (source.CurrentFireCount != null) {
            this.CurrentFireCount = new Long(source.CurrentFireCount);
        }
        if (source.StartTime != null) {
            this.StartTime = new Long(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new Long(source.EndTime);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new Long(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new Long(source.UpdateTime);
        }
        if (source.Identity != null) {
            this.Identity = new AIScheduleUserIdentity(source.Identity);
        }
        if (source.ScheduleType != null) {
            this.ScheduleType = new String(source.ScheduleType);
        }
        if (source.ConfigId != null) {
            this.ConfigId = new String(source.ConfigId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ScheduleId", this.ScheduleId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Prompts", this.Prompts);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamArrayObj(map, prefix + "Triggers.", this.Triggers);
        this.setParamSimple(map, prefix + "MaxFireCount", this.MaxFireCount);
        this.setParamSimple(map, prefix + "CurrentFireCount", this.CurrentFireCount);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamObj(map, prefix + "Identity.", this.Identity);
        this.setParamSimple(map, prefix + "ScheduleType", this.ScheduleType);
        this.setParamSimple(map, prefix + "ConfigId", this.ConfigId);

    }
}

