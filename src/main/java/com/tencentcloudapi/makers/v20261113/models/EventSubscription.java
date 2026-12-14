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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class EventSubscription extends AbstractModel {

    /**
    * <p>Subscription ID</p>
    */
    @SerializedName("SubscriptionId")
    @Expose
    private String SubscriptionId;

    /**
    * <p>Site ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>List of subscribed project IDs. null indicates all projects under the site are subscribed</p>
    */
    @SerializedName("ProjectIds")
    @Expose
    private String [] ProjectIds;

    /**
    * <p>List of subscribed event types</p>
    */
    @SerializedName("EventTypes")
    @Expose
    private String [] EventTypes;

    /**
    * <p>Notification method: webhook (Webhook push) or internal (inbox message)</p>
    */
    @SerializedName("NotificationType")
    @Expose
    private String NotificationType;

    /**
    * <p>Webhook push URL. null for non-webhook methods</p>
    */
    @SerializedName("TargetUrl")
    @Expose
    private String TargetUrl;

    /**
    * <p>Whether to enable.</p>
    */
    @SerializedName("IsActive")
    @Expose
    private Boolean IsActive;

    /**
    * <p>Creation time in ISO 8601 format (UTC)</p>
    */
    @SerializedName("CreatedAt")
    @Expose
    private String CreatedAt;

    /**
    * <p>Update time in ISO 8601 format (UTC)</p>
    */
    @SerializedName("UpdatedAt")
    @Expose
    private String UpdatedAt;

    /**
     * Get <p>Subscription ID</p> 
     * @return SubscriptionId <p>Subscription ID</p>
     */
    public String getSubscriptionId() {
        return this.SubscriptionId;
    }

    /**
     * Set <p>Subscription ID</p>
     * @param SubscriptionId <p>Subscription ID</p>
     */
    public void setSubscriptionId(String SubscriptionId) {
        this.SubscriptionId = SubscriptionId;
    }

    /**
     * Get <p>Site ID</p> 
     * @return ZoneId <p>Site ID</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Site ID</p>
     * @param ZoneId <p>Site ID</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>List of subscribed project IDs. null indicates all projects under the site are subscribed</p> 
     * @return ProjectIds <p>List of subscribed project IDs. null indicates all projects under the site are subscribed</p>
     */
    public String [] getProjectIds() {
        return this.ProjectIds;
    }

    /**
     * Set <p>List of subscribed project IDs. null indicates all projects under the site are subscribed</p>
     * @param ProjectIds <p>List of subscribed project IDs. null indicates all projects under the site are subscribed</p>
     */
    public void setProjectIds(String [] ProjectIds) {
        this.ProjectIds = ProjectIds;
    }

    /**
     * Get <p>List of subscribed event types</p> 
     * @return EventTypes <p>List of subscribed event types</p>
     */
    public String [] getEventTypes() {
        return this.EventTypes;
    }

    /**
     * Set <p>List of subscribed event types</p>
     * @param EventTypes <p>List of subscribed event types</p>
     */
    public void setEventTypes(String [] EventTypes) {
        this.EventTypes = EventTypes;
    }

    /**
     * Get <p>Notification method: webhook (Webhook push) or internal (inbox message)</p> 
     * @return NotificationType <p>Notification method: webhook (Webhook push) or internal (inbox message)</p>
     */
    public String getNotificationType() {
        return this.NotificationType;
    }

    /**
     * Set <p>Notification method: webhook (Webhook push) or internal (inbox message)</p>
     * @param NotificationType <p>Notification method: webhook (Webhook push) or internal (inbox message)</p>
     */
    public void setNotificationType(String NotificationType) {
        this.NotificationType = NotificationType;
    }

    /**
     * Get <p>Webhook push URL. null for non-webhook methods</p> 
     * @return TargetUrl <p>Webhook push URL. null for non-webhook methods</p>
     */
    public String getTargetUrl() {
        return this.TargetUrl;
    }

    /**
     * Set <p>Webhook push URL. null for non-webhook methods</p>
     * @param TargetUrl <p>Webhook push URL. null for non-webhook methods</p>
     */
    public void setTargetUrl(String TargetUrl) {
        this.TargetUrl = TargetUrl;
    }

    /**
     * Get <p>Whether to enable.</p> 
     * @return IsActive <p>Whether to enable.</p>
     */
    public Boolean getIsActive() {
        return this.IsActive;
    }

    /**
     * Set <p>Whether to enable.</p>
     * @param IsActive <p>Whether to enable.</p>
     */
    public void setIsActive(Boolean IsActive) {
        this.IsActive = IsActive;
    }

    /**
     * Get <p>Creation time in ISO 8601 format (UTC)</p> 
     * @return CreatedAt <p>Creation time in ISO 8601 format (UTC)</p>
     */
    public String getCreatedAt() {
        return this.CreatedAt;
    }

    /**
     * Set <p>Creation time in ISO 8601 format (UTC)</p>
     * @param CreatedAt <p>Creation time in ISO 8601 format (UTC)</p>
     */
    public void setCreatedAt(String CreatedAt) {
        this.CreatedAt = CreatedAt;
    }

    /**
     * Get <p>Update time in ISO 8601 format (UTC)</p> 
     * @return UpdatedAt <p>Update time in ISO 8601 format (UTC)</p>
     */
    public String getUpdatedAt() {
        return this.UpdatedAt;
    }

    /**
     * Set <p>Update time in ISO 8601 format (UTC)</p>
     * @param UpdatedAt <p>Update time in ISO 8601 format (UTC)</p>
     */
    public void setUpdatedAt(String UpdatedAt) {
        this.UpdatedAt = UpdatedAt;
    }

    public EventSubscription() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EventSubscription(EventSubscription source) {
        if (source.SubscriptionId != null) {
            this.SubscriptionId = new String(source.SubscriptionId);
        }
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.ProjectIds != null) {
            this.ProjectIds = new String[source.ProjectIds.length];
            for (int i = 0; i < source.ProjectIds.length; i++) {
                this.ProjectIds[i] = new String(source.ProjectIds[i]);
            }
        }
        if (source.EventTypes != null) {
            this.EventTypes = new String[source.EventTypes.length];
            for (int i = 0; i < source.EventTypes.length; i++) {
                this.EventTypes[i] = new String(source.EventTypes[i]);
            }
        }
        if (source.NotificationType != null) {
            this.NotificationType = new String(source.NotificationType);
        }
        if (source.TargetUrl != null) {
            this.TargetUrl = new String(source.TargetUrl);
        }
        if (source.IsActive != null) {
            this.IsActive = new Boolean(source.IsActive);
        }
        if (source.CreatedAt != null) {
            this.CreatedAt = new String(source.CreatedAt);
        }
        if (source.UpdatedAt != null) {
            this.UpdatedAt = new String(source.UpdatedAt);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SubscriptionId", this.SubscriptionId);
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamArraySimple(map, prefix + "ProjectIds.", this.ProjectIds);
        this.setParamArraySimple(map, prefix + "EventTypes.", this.EventTypes);
        this.setParamSimple(map, prefix + "NotificationType", this.NotificationType);
        this.setParamSimple(map, prefix + "TargetUrl", this.TargetUrl);
        this.setParamSimple(map, prefix + "IsActive", this.IsActive);
        this.setParamSimple(map, prefix + "CreatedAt", this.CreatedAt);
        this.setParamSimple(map, prefix + "UpdatedAt", this.UpdatedAt);

    }
}

