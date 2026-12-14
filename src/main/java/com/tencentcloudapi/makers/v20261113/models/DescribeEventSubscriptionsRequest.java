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

public class DescribeEventSubscriptionsRequest extends AbstractModel {

    /**
    * <p>Makers site ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>Page number, starting from 1</p>
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * <p>Number of entries per page. Valid values: 1 to 100</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * <p>Filter by project ID. Returns records that subscribe to the specified project or to all projects</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>Filter by event type. Returns subscriptions that include the specified event type. Valid values are the same as EventTypes in CreateEventSubscriptions</p>
    */
    @SerializedName("EventType")
    @Expose
    private String EventType;

    /**
    * <p>Filter by notification method. Valid values: webhook (Webhook push) and internal (internal message)</p>
    */
    @SerializedName("NotificationType")
    @Expose
    private String NotificationType;

    /**
    * <p>Filter by enabled status</p>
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
     * Get <p>Page number, starting from 1</p> 
     * @return PageNumber <p>Page number, starting from 1</p>
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set <p>Page number, starting from 1</p>
     * @param PageNumber <p>Page number, starting from 1</p>
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get <p>Number of entries per page. Valid values: 1 to 100</p> 
     * @return PageSize <p>Number of entries per page. Valid values: 1 to 100</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>Number of entries per page. Valid values: 1 to 100</p>
     * @param PageSize <p>Number of entries per page. Valid values: 1 to 100</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get <p>Filter by project ID. Returns records that subscribe to the specified project or to all projects</p> 
     * @return ProjectId <p>Filter by project ID. Returns records that subscribe to the specified project or to all projects</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>Filter by project ID. Returns records that subscribe to the specified project or to all projects</p>
     * @param ProjectId <p>Filter by project ID. Returns records that subscribe to the specified project or to all projects</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>Filter by event type. Returns subscriptions that include the specified event type. Valid values are the same as EventTypes in CreateEventSubscriptions</p> 
     * @return EventType <p>Filter by event type. Returns subscriptions that include the specified event type. Valid values are the same as EventTypes in CreateEventSubscriptions</p>
     */
    public String getEventType() {
        return this.EventType;
    }

    /**
     * Set <p>Filter by event type. Returns subscriptions that include the specified event type. Valid values are the same as EventTypes in CreateEventSubscriptions</p>
     * @param EventType <p>Filter by event type. Returns subscriptions that include the specified event type. Valid values are the same as EventTypes in CreateEventSubscriptions</p>
     */
    public void setEventType(String EventType) {
        this.EventType = EventType;
    }

    /**
     * Get <p>Filter by notification method. Valid values: webhook (Webhook push) and internal (internal message)</p> 
     * @return NotificationType <p>Filter by notification method. Valid values: webhook (Webhook push) and internal (internal message)</p>
     */
    public String getNotificationType() {
        return this.NotificationType;
    }

    /**
     * Set <p>Filter by notification method. Valid values: webhook (Webhook push) and internal (internal message)</p>
     * @param NotificationType <p>Filter by notification method. Valid values: webhook (Webhook push) and internal (internal message)</p>
     */
    public void setNotificationType(String NotificationType) {
        this.NotificationType = NotificationType;
    }

    /**
     * Get <p>Filter by enabled status</p> 
     * @return IsActive <p>Filter by enabled status</p>
     */
    public Boolean getIsActive() {
        return this.IsActive;
    }

    /**
     * Set <p>Filter by enabled status</p>
     * @param IsActive <p>Filter by enabled status</p>
     */
    public void setIsActive(Boolean IsActive) {
        this.IsActive = IsActive;
    }

    public DescribeEventSubscriptionsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeEventSubscriptionsRequest(DescribeEventSubscriptionsRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.EventType != null) {
            this.EventType = new String(source.EventType);
        }
        if (source.NotificationType != null) {
            this.NotificationType = new String(source.NotificationType);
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
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "EventType", this.EventType);
        this.setParamSimple(map, prefix + "NotificationType", this.NotificationType);
        this.setParamSimple(map, prefix + "IsActive", this.IsActive);

    }
}

