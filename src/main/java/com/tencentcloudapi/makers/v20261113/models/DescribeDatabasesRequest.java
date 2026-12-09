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

public class DescribeDatabasesRequest extends AbstractModel {

    /**
    * <p>Makers site ID. The site guard is used to confirm that the site belongs to the current account.</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>Page number, starting from 1. Ignored if PageSize is not specified.</p>
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * <p>Number of items per page, from 1 to 100. If not specified, all items are returned.</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * <p>Filter condition. An object.</p>
    */
    @SerializedName("Filters")
    @Expose
    private DatabaseFilter Filters;

    /**
     * Get <p>Makers site ID. The site guard is used to confirm that the site belongs to the current account.</p> 
     * @return ZoneId <p>Makers site ID. The site guard is used to confirm that the site belongs to the current account.</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Makers site ID. The site guard is used to confirm that the site belongs to the current account.</p>
     * @param ZoneId <p>Makers site ID. The site guard is used to confirm that the site belongs to the current account.</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>Page number, starting from 1. Ignored if PageSize is not specified.</p> 
     * @return PageNumber <p>Page number, starting from 1. Ignored if PageSize is not specified.</p>
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set <p>Page number, starting from 1. Ignored if PageSize is not specified.</p>
     * @param PageNumber <p>Page number, starting from 1. Ignored if PageSize is not specified.</p>
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get <p>Number of items per page, from 1 to 100. If not specified, all items are returned.</p> 
     * @return PageSize <p>Number of items per page, from 1 to 100. If not specified, all items are returned.</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>Number of items per page, from 1 to 100. If not specified, all items are returned.</p>
     * @param PageSize <p>Number of items per page, from 1 to 100. If not specified, all items are returned.</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get <p>Filter condition. An object.</p> 
     * @return Filters <p>Filter condition. An object.</p>
     */
    public DatabaseFilter getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>Filter condition. An object.</p>
     * @param Filters <p>Filter condition. An object.</p>
     */
    public void setFilters(DatabaseFilter Filters) {
        this.Filters = Filters;
    }

    public DescribeDatabasesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeDatabasesRequest(DescribeDatabasesRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.Filters != null) {
            this.Filters = new DatabaseFilter(source.Filters);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamObj(map, prefix + "Filters.", this.Filters);

    }
}

