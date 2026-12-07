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
package com.tencentcloudapi.tcsas.v20250106.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeAppReportDetailRes extends AbstractModel {

    /**
    * <p>List of daily report data.</p>
    */
    @SerializedName("DataList")
    @Expose
    private DescribeAppReportDetailedData [] DataList;

    /**
    * <p>Total number of entries.</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
     * Get <p>List of daily report data.</p> 
     * @return DataList <p>List of daily report data.</p>
     */
    public DescribeAppReportDetailedData [] getDataList() {
        return this.DataList;
    }

    /**
     * Set <p>List of daily report data.</p>
     * @param DataList <p>List of daily report data.</p>
     */
    public void setDataList(DescribeAppReportDetailedData [] DataList) {
        this.DataList = DataList;
    }

    /**
     * Get <p>Total number of entries.</p> 
     * @return TotalCount <p>Total number of entries.</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>Total number of entries.</p>
     * @param TotalCount <p>Total number of entries.</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    public DescribeAppReportDetailRes() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAppReportDetailRes(DescribeAppReportDetailRes source) {
        if (source.DataList != null) {
            this.DataList = new DescribeAppReportDetailedData[source.DataList.length];
            for (int i = 0; i < source.DataList.length; i++) {
                this.DataList[i] = new DescribeAppReportDetailedData(source.DataList[i]);
            }
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "DataList.", this.DataList);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);

    }
}

