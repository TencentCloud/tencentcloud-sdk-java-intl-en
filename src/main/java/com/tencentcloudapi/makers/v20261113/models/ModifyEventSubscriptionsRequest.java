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

public class ModifyEventSubscriptionsRequest extends AbstractModel {

    /**
    * <p>Makers site ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>ID of the subscription to modify, that is, the SubscriptionId returned by CreateEventSubscriptions / DescribeEventSubscriptions</p>
    */
    @SerializedName("SubscriptionId")
    @Expose
    private String SubscriptionId;

    /**
    * <p>List of subscribed project IDs. Each ID is 6 to 64 characters in length. If specified, the entire list is replaced. If not specified, the existing list remains unchanged</p>
    */
    @SerializedName("ProjectIds")
    @Expose
    private String [] ProjectIds;

    /**
    * <p>List of subscribed event types. If specified, at least 1 event type is required and the entire list is replaced. If not specified, the existing list remains unchanged. Valid values: deployment.created (deployment created), deployment.building (deployment building), deployment.succeeded (deployment succeeded), deployment.failed (deployment failed), deployment.promoted (deployment promoted), project.created (project created), project.deleted (project deleted), project.updated (project updated), domain.added (domain added), domain.verified (domain verified), domain.ssl.issued (domain certificate issued)</p>
    */
    @SerializedName("EventTypes")
    @Expose
    private String [] EventTypes;

    /**
    * <p>Webhook push URL, up to 500 characters in length. If not specified, the existing URL remains unchanged</p>
    */
    @SerializedName("TargetUrl")
    @Expose
    private String TargetUrl;

    /**
    * <p>Webhook authentication token, 8 to 128 characters in length. If not specified, the existing token remains unchanged</p>
    */
    @SerializedName("WebhookToken")
    @Expose
    private String WebhookToken;

    /**
    * <p>Whether to enable the subscription. If not specified, the existing setting remains unchanged</p>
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
     * Get <p>ID of the subscription to modify, that is, the SubscriptionId returned by CreateEventSubscriptions / DescribeEventSubscriptions</p> 
     * @return SubscriptionId <p>ID of the subscription to modify, that is, the SubscriptionId returned by CreateEventSubscriptions / DescribeEventSubscriptions</p>
     */
    public String getSubscriptionId() {
        return this.SubscriptionId;
    }

    /**
     * Set <p>ID of the subscription to modify, that is, the SubscriptionId returned by CreateEventSubscriptions / DescribeEventSubscriptions</p>
     * @param SubscriptionId <p>ID of the subscription to modify, that is, the SubscriptionId returned by CreateEventSubscriptions / DescribeEventSubscriptions</p>
     */
    public void setSubscriptionId(String SubscriptionId) {
        this.SubscriptionId = SubscriptionId;
    }

    /**
     * Get <p>List of subscribed project IDs. Each ID is 6 to 64 characters in length. If specified, the entire list is replaced. If not specified, the existing list remains unchanged</p> 
     * @return ProjectIds <p>List of subscribed project IDs. Each ID is 6 to 64 characters in length. If specified, the entire list is replaced. If not specified, the existing list remains unchanged</p>
     */
    public String [] getProjectIds() {
        return this.ProjectIds;
    }

    /**
     * Set <p>List of subscribed project IDs. Each ID is 6 to 64 characters in length. If specified, the entire list is replaced. If not specified, the existing list remains unchanged</p>
     * @param ProjectIds <p>List of subscribed project IDs. Each ID is 6 to 64 characters in length. If specified, the entire list is replaced. If not specified, the existing list remains unchanged</p>
     */
    public void setProjectIds(String [] ProjectIds) {
        this.ProjectIds = ProjectIds;
    }

    /**
     * Get <p>List of subscribed event types. If specified, at least 1 event type is required and the entire list is replaced. If not specified, the existing list remains unchanged. Valid values: deployment.created (deployment created), deployment.building (deployment building), deployment.succeeded (deployment succeeded), deployment.failed (deployment failed), deployment.promoted (deployment promoted), project.created (project created), project.deleted (project deleted), project.updated (project updated), domain.added (domain added), domain.verified (domain verified), domain.ssl.issued (domain certificate issued)</p> 
     * @return EventTypes <p>List of subscribed event types. If specified, at least 1 event type is required and the entire list is replaced. If not specified, the existing list remains unchanged. Valid values: deployment.created (deployment created), deployment.building (deployment building), deployment.succeeded (deployment succeeded), deployment.failed (deployment failed), deployment.promoted (deployment promoted), project.created (project created), project.deleted (project deleted), project.updated (project updated), domain.added (domain added), domain.verified (domain verified), domain.ssl.issued (domain certificate issued)</p>
     */
    public String [] getEventTypes() {
        return this.EventTypes;
    }

    /**
     * Set <p>List of subscribed event types. If specified, at least 1 event type is required and the entire list is replaced. If not specified, the existing list remains unchanged. Valid values: deployment.created (deployment created), deployment.building (deployment building), deployment.succeeded (deployment succeeded), deployment.failed (deployment failed), deployment.promoted (deployment promoted), project.created (project created), project.deleted (project deleted), project.updated (project updated), domain.added (domain added), domain.verified (domain verified), domain.ssl.issued (domain certificate issued)</p>
     * @param EventTypes <p>List of subscribed event types. If specified, at least 1 event type is required and the entire list is replaced. If not specified, the existing list remains unchanged. Valid values: deployment.created (deployment created), deployment.building (deployment building), deployment.succeeded (deployment succeeded), deployment.failed (deployment failed), deployment.promoted (deployment promoted), project.created (project created), project.deleted (project deleted), project.updated (project updated), domain.added (domain added), domain.verified (domain verified), domain.ssl.issued (domain certificate issued)</p>
     */
    public void setEventTypes(String [] EventTypes) {
        this.EventTypes = EventTypes;
    }

    /**
     * Get <p>Webhook push URL, up to 500 characters in length. If not specified, the existing URL remains unchanged</p> 
     * @return TargetUrl <p>Webhook push URL, up to 500 characters in length. If not specified, the existing URL remains unchanged</p>
     */
    public String getTargetUrl() {
        return this.TargetUrl;
    }

    /**
     * Set <p>Webhook push URL, up to 500 characters in length. If not specified, the existing URL remains unchanged</p>
     * @param TargetUrl <p>Webhook push URL, up to 500 characters in length. If not specified, the existing URL remains unchanged</p>
     */
    public void setTargetUrl(String TargetUrl) {
        this.TargetUrl = TargetUrl;
    }

    /**
     * Get <p>Webhook authentication token, 8 to 128 characters in length. If not specified, the existing token remains unchanged</p> 
     * @return WebhookToken <p>Webhook authentication token, 8 to 128 characters in length. If not specified, the existing token remains unchanged</p>
     */
    public String getWebhookToken() {
        return this.WebhookToken;
    }

    /**
     * Set <p>Webhook authentication token, 8 to 128 characters in length. If not specified, the existing token remains unchanged</p>
     * @param WebhookToken <p>Webhook authentication token, 8 to 128 characters in length. If not specified, the existing token remains unchanged</p>
     */
    public void setWebhookToken(String WebhookToken) {
        this.WebhookToken = WebhookToken;
    }

    /**
     * Get <p>Whether to enable the subscription. If not specified, the existing setting remains unchanged</p> 
     * @return IsActive <p>Whether to enable the subscription. If not specified, the existing setting remains unchanged</p>
     */
    public Boolean getIsActive() {
        return this.IsActive;
    }

    /**
     * Set <p>Whether to enable the subscription. If not specified, the existing setting remains unchanged</p>
     * @param IsActive <p>Whether to enable the subscription. If not specified, the existing setting remains unchanged</p>
     */
    public void setIsActive(Boolean IsActive) {
        this.IsActive = IsActive;
    }

    public ModifyEventSubscriptionsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyEventSubscriptionsRequest(ModifyEventSubscriptionsRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.SubscriptionId != null) {
            this.SubscriptionId = new String(source.SubscriptionId);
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
        this.setParamSimple(map, prefix + "SubscriptionId", this.SubscriptionId);
        this.setParamArraySimple(map, prefix + "ProjectIds.", this.ProjectIds);
        this.setParamArraySimple(map, prefix + "EventTypes.", this.EventTypes);
        this.setParamSimple(map, prefix + "TargetUrl", this.TargetUrl);
        this.setParamSimple(map, prefix + "WebhookToken", this.WebhookToken);
        this.setParamSimple(map, prefix + "IsActive", this.IsActive);

    }
}

