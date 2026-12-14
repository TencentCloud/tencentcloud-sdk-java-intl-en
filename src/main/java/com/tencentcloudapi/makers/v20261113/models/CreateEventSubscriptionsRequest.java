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

public class CreateEventSubscriptionsRequest extends AbstractModel {

    /**
    * <p>Makers site ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>List of subscribed event types. At least 1 event type is required. Valid values: deployment.created (deployment created), deployment.building (deployment building), deployment.succeeded (deployment succeeded), deployment.failed (deployment failed), deployment.promoted (deployment promoted), project.created (project created), project.deleted (project deleted), project.updated (project updated), domain.added (domain added), domain.verified (domain verified), domain.ssl.issued (domain SSL certificate issued)</p>
    */
    @SerializedName("EventTypes")
    @Expose
    private String [] EventTypes;

    /**
    * <p>Notification method. Valid values: webhook (Webhook push) and internal (in-app message)</p>
    */
    @SerializedName("NotificationType")
    @Expose
    private String NotificationType;

    /**
    * <p>List of subscribed project IDs. Each ID is 6 to 64 characters in length. If not specified, all projects under the site are subscribed (including projects created later)</p>
    */
    @SerializedName("ProjectIds")
    @Expose
    private String [] ProjectIds;

    /**
    * <p>Webhook push URL. It must start with http:// or https:// and can contain up to 500 characters. This parameter is required when NotificationType is webhook</p>
    */
    @SerializedName("TargetUrl")
    @Expose
    private String TargetUrl;

    /**
    * <p>Webhook authentication Token, 8 to 128 characters in length. It is carried during push for the receiver to verify the source. If not specified, it is automatically generated and returned in the output parameters</p>
    */
    @SerializedName("WebhookToken")
    @Expose
    private String WebhookToken;

    /**
    * <p>Whether to enable the subscription. Default value: true</p>
    */
    @SerializedName("IsActive")
    @Expose
    private Boolean IsActive;

    /**
     * Get <p>Makers site ID</p> 
     * @return ZoneId <p>Makers site ID</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Makers site ID</p>
     * @param ZoneId <p>Makers site ID</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>List of subscribed event types. At least 1 event type is required. Valid values: deployment.created (deployment created), deployment.building (deployment building), deployment.succeeded (deployment succeeded), deployment.failed (deployment failed), deployment.promoted (deployment promoted), project.created (project created), project.deleted (project deleted), project.updated (project updated), domain.added (domain added), domain.verified (domain verified), domain.ssl.issued (domain SSL certificate issued)</p> 
     * @return EventTypes <p>List of subscribed event types. At least 1 event type is required. Valid values: deployment.created (deployment created), deployment.building (deployment building), deployment.succeeded (deployment succeeded), deployment.failed (deployment failed), deployment.promoted (deployment promoted), project.created (project created), project.deleted (project deleted), project.updated (project updated), domain.added (domain added), domain.verified (domain verified), domain.ssl.issued (domain SSL certificate issued)</p>
     */
    public String [] getEventTypes() {
        return this.EventTypes;
    }

    /**
     * Set <p>List of subscribed event types. At least 1 event type is required. Valid values: deployment.created (deployment created), deployment.building (deployment building), deployment.succeeded (deployment succeeded), deployment.failed (deployment failed), deployment.promoted (deployment promoted), project.created (project created), project.deleted (project deleted), project.updated (project updated), domain.added (domain added), domain.verified (domain verified), domain.ssl.issued (domain SSL certificate issued)</p>
     * @param EventTypes <p>List of subscribed event types. At least 1 event type is required. Valid values: deployment.created (deployment created), deployment.building (deployment building), deployment.succeeded (deployment succeeded), deployment.failed (deployment failed), deployment.promoted (deployment promoted), project.created (project created), project.deleted (project deleted), project.updated (project updated), domain.added (domain added), domain.verified (domain verified), domain.ssl.issued (domain SSL certificate issued)</p>
     */
    public void setEventTypes(String [] EventTypes) {
        this.EventTypes = EventTypes;
    }

    /**
     * Get <p>Notification method. Valid values: webhook (Webhook push) and internal (in-app message)</p> 
     * @return NotificationType <p>Notification method. Valid values: webhook (Webhook push) and internal (in-app message)</p>
     */
    public String getNotificationType() {
        return this.NotificationType;
    }

    /**
     * Set <p>Notification method. Valid values: webhook (Webhook push) and internal (in-app message)</p>
     * @param NotificationType <p>Notification method. Valid values: webhook (Webhook push) and internal (in-app message)</p>
     */
    public void setNotificationType(String NotificationType) {
        this.NotificationType = NotificationType;
    }

    /**
     * Get <p>List of subscribed project IDs. Each ID is 6 to 64 characters in length. If not specified, all projects under the site are subscribed (including projects created later)</p> 
     * @return ProjectIds <p>List of subscribed project IDs. Each ID is 6 to 64 characters in length. If not specified, all projects under the site are subscribed (including projects created later)</p>
     */
    public String [] getProjectIds() {
        return this.ProjectIds;
    }

    /**
     * Set <p>List of subscribed project IDs. Each ID is 6 to 64 characters in length. If not specified, all projects under the site are subscribed (including projects created later)</p>
     * @param ProjectIds <p>List of subscribed project IDs. Each ID is 6 to 64 characters in length. If not specified, all projects under the site are subscribed (including projects created later)</p>
     */
    public void setProjectIds(String [] ProjectIds) {
        this.ProjectIds = ProjectIds;
    }

    /**
     * Get <p>Webhook push URL. It must start with http:// or https:// and can contain up to 500 characters. This parameter is required when NotificationType is webhook</p> 
     * @return TargetUrl <p>Webhook push URL. It must start with http:// or https:// and can contain up to 500 characters. This parameter is required when NotificationType is webhook</p>
     */
    public String getTargetUrl() {
        return this.TargetUrl;
    }

    /**
     * Set <p>Webhook push URL. It must start with http:// or https:// and can contain up to 500 characters. This parameter is required when NotificationType is webhook</p>
     * @param TargetUrl <p>Webhook push URL. It must start with http:// or https:// and can contain up to 500 characters. This parameter is required when NotificationType is webhook</p>
     */
    public void setTargetUrl(String TargetUrl) {
        this.TargetUrl = TargetUrl;
    }

    /**
     * Get <p>Webhook authentication Token, 8 to 128 characters in length. It is carried during push for the receiver to verify the source. If not specified, it is automatically generated and returned in the output parameters</p> 
     * @return WebhookToken <p>Webhook authentication Token, 8 to 128 characters in length. It is carried during push for the receiver to verify the source. If not specified, it is automatically generated and returned in the output parameters</p>
     */
    public String getWebhookToken() {
        return this.WebhookToken;
    }

    /**
     * Set <p>Webhook authentication Token, 8 to 128 characters in length. It is carried during push for the receiver to verify the source. If not specified, it is automatically generated and returned in the output parameters</p>
     * @param WebhookToken <p>Webhook authentication Token, 8 to 128 characters in length. It is carried during push for the receiver to verify the source. If not specified, it is automatically generated and returned in the output parameters</p>
     */
    public void setWebhookToken(String WebhookToken) {
        this.WebhookToken = WebhookToken;
    }

    /**
     * Get <p>Whether to enable the subscription. Default value: true</p> 
     * @return IsActive <p>Whether to enable the subscription. Default value: true</p>
     */
    public Boolean getIsActive() {
        return this.IsActive;
    }

    /**
     * Set <p>Whether to enable the subscription. Default value: true</p>
     * @param IsActive <p>Whether to enable the subscription. Default value: true</p>
     */
    public void setIsActive(Boolean IsActive) {
        this.IsActive = IsActive;
    }

    public CreateEventSubscriptionsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateEventSubscriptionsRequest(CreateEventSubscriptionsRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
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
        if (source.ProjectIds != null) {
            this.ProjectIds = new String[source.ProjectIds.length];
            for (int i = 0; i < source.ProjectIds.length; i++) {
                this.ProjectIds[i] = new String(source.ProjectIds[i]);
            }
        }
        if (source.TargetUrl != null) {
            this.TargetUrl = new String(source.TargetUrl);
        }
        if (source.WebhookToken != null) {
            this.WebhookToken = new String(source.WebhookToken);
        }
        if (source.IsActive != null) {
            this.IsActive = new Boolean(source.IsActive);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamArraySimple(map, prefix + "EventTypes.", this.EventTypes);
        this.setParamSimple(map, prefix + "NotificationType", this.NotificationType);
        this.setParamArraySimple(map, prefix + "ProjectIds.", this.ProjectIds);
        this.setParamSimple(map, prefix + "TargetUrl", this.TargetUrl);
        this.setParamSimple(map, prefix + "WebhookToken", this.WebhookToken);
        this.setParamSimple(map, prefix + "IsActive", this.IsActive);

    }
}

