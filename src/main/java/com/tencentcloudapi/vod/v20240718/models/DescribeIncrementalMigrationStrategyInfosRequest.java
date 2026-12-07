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
package com.tencentcloudapi.vod.v20240718.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeIncrementalMigrationStrategyInfosRequest extends AbstractModel {

    /**
    * <b>Video-on-demand (VOD) [Professional Edition](https://www.tencentcloud.com/document/product/266/115396?from_cn_redirect=1) [application](https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1) ID.</b>
    */
    @SerializedName("SubAppId")
    @Expose
    private Long SubAppId;

    /**
    * Filter criteria. The maximum of Filters.Values is `20`. If the length of Filters is `0`, there are no filter condition restrictions during queries. Detailed filter criteria: <li>BucketId<br>   Filter by [<strong>bucket id</strong>]<br>   Type: String<br>   Required: No<br></li><li>StrategyId<br>   Filter by [<strong>policy ID</strong>].<br>   Type: String<br>   Required: No</li>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * Sorting of returned results. Valid values of SortBy.Field: <li>UpdateTime: Creation time.</li>If left blank, the default value of SortBy.Field is `UpdateTime`, and the default value of SortBy.Order is `Desc`.
    */
    @SerializedName("SortBy")
    @Expose
    private SortBy SortBy;

    /**
    * Starting offset amount for pagination return. Default value: `0`.
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * Number of records returned in pages. Default value is `20`. Maximum value is `100`.
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
     * Get <b>Video-on-demand (VOD) [Professional Edition](https://www.tencentcloud.com/document/product/266/115396?from_cn_redirect=1) [application](https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1) ID.</b> 
     * @return SubAppId <b>Video-on-demand (VOD) [Professional Edition](https://www.tencentcloud.com/document/product/266/115396?from_cn_redirect=1) [application](https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1) ID.</b>
     */
    public Long getSubAppId() {
        return this.SubAppId;
    }

    /**
     * Set <b>Video-on-demand (VOD) [Professional Edition](https://www.tencentcloud.com/document/product/266/115396?from_cn_redirect=1) [application](https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1) ID.</b>
     * @param SubAppId <b>Video-on-demand (VOD) [Professional Edition](https://www.tencentcloud.com/document/product/266/115396?from_cn_redirect=1) [application](https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1) ID.</b>
     */
    public void setSubAppId(Long SubAppId) {
        this.SubAppId = SubAppId;
    }

    /**
     * Get Filter criteria. The maximum of Filters.Values is `20`. If the length of Filters is `0`, there are no filter condition restrictions during queries. Detailed filter criteria: <li>BucketId<br>   Filter by [<strong>bucket id</strong>]<br>   Type: String<br>   Required: No<br></li><li>StrategyId<br>   Filter by [<strong>policy ID</strong>].<br>   Type: String<br>   Required: No</li> 
     * @return Filters Filter criteria. The maximum of Filters.Values is `20`. If the length of Filters is `0`, there are no filter condition restrictions during queries. Detailed filter criteria: <li>BucketId<br>   Filter by [<strong>bucket id</strong>]<br>   Type: String<br>   Required: No<br></li><li>StrategyId<br>   Filter by [<strong>policy ID</strong>].<br>   Type: String<br>   Required: No</li>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set Filter criteria. The maximum of Filters.Values is `20`. If the length of Filters is `0`, there are no filter condition restrictions during queries. Detailed filter criteria: <li>BucketId<br>   Filter by [<strong>bucket id</strong>]<br>   Type: String<br>   Required: No<br></li><li>StrategyId<br>   Filter by [<strong>policy ID</strong>].<br>   Type: String<br>   Required: No</li>
     * @param Filters Filter criteria. The maximum of Filters.Values is `20`. If the length of Filters is `0`, there are no filter condition restrictions during queries. Detailed filter criteria: <li>BucketId<br>   Filter by [<strong>bucket id</strong>]<br>   Type: String<br>   Required: No<br></li><li>StrategyId<br>   Filter by [<strong>policy ID</strong>].<br>   Type: String<br>   Required: No</li>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get Sorting of returned results. Valid values of SortBy.Field: <li>UpdateTime: Creation time.</li>If left blank, the default value of SortBy.Field is `UpdateTime`, and the default value of SortBy.Order is `Desc`. 
     * @return SortBy Sorting of returned results. Valid values of SortBy.Field: <li>UpdateTime: Creation time.</li>If left blank, the default value of SortBy.Field is `UpdateTime`, and the default value of SortBy.Order is `Desc`.
     */
    public SortBy getSortBy() {
        return this.SortBy;
    }

    /**
     * Set Sorting of returned results. Valid values of SortBy.Field: <li>UpdateTime: Creation time.</li>If left blank, the default value of SortBy.Field is `UpdateTime`, and the default value of SortBy.Order is `Desc`.
     * @param SortBy Sorting of returned results. Valid values of SortBy.Field: <li>UpdateTime: Creation time.</li>If left blank, the default value of SortBy.Field is `UpdateTime`, and the default value of SortBy.Order is `Desc`.
     */
    public void setSortBy(SortBy SortBy) {
        this.SortBy = SortBy;
    }

    /**
     * Get Starting offset amount for pagination return. Default value: `0`. 
     * @return Offset Starting offset amount for pagination return. Default value: `0`.
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set Starting offset amount for pagination return. Default value: `0`.
     * @param Offset Starting offset amount for pagination return. Default value: `0`.
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get Number of records returned in pages. Default value is `20`. Maximum value is `100`. 
     * @return Limit Number of records returned in pages. Default value is `20`. Maximum value is `100`.
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set Number of records returned in pages. Default value is `20`. Maximum value is `100`.
     * @param Limit Number of records returned in pages. Default value is `20`. Maximum value is `100`.
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeIncrementalMigrationStrategyInfosRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeIncrementalMigrationStrategyInfosRequest(DescribeIncrementalMigrationStrategyInfosRequest source) {
        if (source.SubAppId != null) {
            this.SubAppId = new Long(source.SubAppId);
        }
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
        if (source.SortBy != null) {
            this.SortBy = new SortBy(source.SortBy);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SubAppId", this.SubAppId);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamObj(map, prefix + "SortBy.", this.SortBy);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

