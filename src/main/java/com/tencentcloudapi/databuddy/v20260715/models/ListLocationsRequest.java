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

public class ListLocationsRequest extends AbstractModel {

    /**
    * <p>Unique id of the workspace where the call is made. Required.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Storage location name matching pattern. SQL LIKE syntax is supported.</p>
    */
    @SerializedName("LocationNamePattern")
    @Expose
    private String LocationNamePattern;

    /**
    * <p>Indicates whether to paginate by snapshot.</p>
    */
    @SerializedName("SnapshotBased")
    @Expose
    private Boolean SnapshotBased;

    /**
    * <p>Snapshot ID</p>
    */
    @SerializedName("SnapshotId")
    @Expose
    private String SnapshotId;

    /**
    * <p>Page number, starting from 1. Optional. Default value: 1.</p>
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * <p>Number of entries per page. Default value: 10. Value range: 1–500.</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
     * Get <p>Unique id of the workspace where the call is made. Required.</p> 
     * @return WorkspaceId <p>Unique id of the workspace where the call is made. Required.</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Unique id of the workspace where the call is made. Required.</p>
     * @param WorkspaceId <p>Unique id of the workspace where the call is made. Required.</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>Storage location name matching pattern. SQL LIKE syntax is supported.</p> 
     * @return LocationNamePattern <p>Storage location name matching pattern. SQL LIKE syntax is supported.</p>
     */
    public String getLocationNamePattern() {
        return this.LocationNamePattern;
    }

    /**
     * Set <p>Storage location name matching pattern. SQL LIKE syntax is supported.</p>
     * @param LocationNamePattern <p>Storage location name matching pattern. SQL LIKE syntax is supported.</p>
     */
    public void setLocationNamePattern(String LocationNamePattern) {
        this.LocationNamePattern = LocationNamePattern;
    }

    /**
     * Get <p>Indicates whether to paginate by snapshot.</p> 
     * @return SnapshotBased <p>Indicates whether to paginate by snapshot.</p>
     */
    public Boolean getSnapshotBased() {
        return this.SnapshotBased;
    }

    /**
     * Set <p>Indicates whether to paginate by snapshot.</p>
     * @param SnapshotBased <p>Indicates whether to paginate by snapshot.</p>
     */
    public void setSnapshotBased(Boolean SnapshotBased) {
        this.SnapshotBased = SnapshotBased;
    }

    /**
     * Get <p>Snapshot ID</p> 
     * @return SnapshotId <p>Snapshot ID</p>
     */
    public String getSnapshotId() {
        return this.SnapshotId;
    }

    /**
     * Set <p>Snapshot ID</p>
     * @param SnapshotId <p>Snapshot ID</p>
     */
    public void setSnapshotId(String SnapshotId) {
        this.SnapshotId = SnapshotId;
    }

    /**
     * Get <p>Page number, starting from 1. Optional. Default value: 1.</p> 
     * @return PageNumber <p>Page number, starting from 1. Optional. Default value: 1.</p>
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set <p>Page number, starting from 1. Optional. Default value: 1.</p>
     * @param PageNumber <p>Page number, starting from 1. Optional. Default value: 1.</p>
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get <p>Number of entries per page. Default value: 10. Value range: 1–500.</p> 
     * @return PageSize <p>Number of entries per page. Default value: 10. Value range: 1–500.</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>Number of entries per page. Default value: 10. Value range: 1–500.</p>
     * @param PageSize <p>Number of entries per page. Default value: 10. Value range: 1–500.</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    public ListLocationsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListLocationsRequest(ListLocationsRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.LocationNamePattern != null) {
            this.LocationNamePattern = new String(source.LocationNamePattern);
        }
        if (source.SnapshotBased != null) {
            this.SnapshotBased = new Boolean(source.SnapshotBased);
        }
        if (source.SnapshotId != null) {
            this.SnapshotId = new String(source.SnapshotId);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "LocationNamePattern", this.LocationNamePattern);
        this.setParamSimple(map, prefix + "SnapshotBased", this.SnapshotBased);
        this.setParamSimple(map, prefix + "SnapshotId", this.SnapshotId);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);

    }
}

