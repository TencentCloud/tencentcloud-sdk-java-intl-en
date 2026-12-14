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

public class ListAnalysisSpacesRequest extends AbstractModel {

    /**
    * <p>Workspace ID, which can be obtained from the current DataBuddy workspace context.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Filter by analysis space type. Valid values: 1 (regular space, default) and 2 (temporary analysis space). null or 0 is treated as 1.</p>
    */
    @SerializedName("SpaceType")
    @Expose
    private Long SpaceType;

    /**
    * <p>Page number, starting from 1. If not specified, the default value is 1. If explicitly specified, the value must be greater than or equal to 1.</p>
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * <p>Number of items per page. If not specified, the default value is 10. If explicitly specified, the value must be between 10 and 200.</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * <p>Name keyword.</p>
    */
    @SerializedName("Keyword")
    @Expose
    private String Keyword;

    /**
    * <p>List of analysis space IDs, which can be obtained through the ListAnalysisSpaces API.</p>
    */
    @SerializedName("AnalysisSpaceIds")
    @Expose
    private String [] AnalysisSpaceIds;

    /**
    * <p>Start update time, in milliseconds timestamp.</p>
    */
    @SerializedName("StartUpdateTime")
    @Expose
    private Long StartUpdateTime;

    /**
     * Get <p>Workspace ID, which can be obtained from the current DataBuddy workspace context.</p> 
     * @return WorkspaceId <p>Workspace ID, which can be obtained from the current DataBuddy workspace context.</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Workspace ID, which can be obtained from the current DataBuddy workspace context.</p>
     * @param WorkspaceId <p>Workspace ID, which can be obtained from the current DataBuddy workspace context.</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>Filter by analysis space type. Valid values: 1 (regular space, default) and 2 (temporary analysis space). null or 0 is treated as 1.</p> 
     * @return SpaceType <p>Filter by analysis space type. Valid values: 1 (regular space, default) and 2 (temporary analysis space). null or 0 is treated as 1.</p>
     */
    public Long getSpaceType() {
        return this.SpaceType;
    }

    /**
     * Set <p>Filter by analysis space type. Valid values: 1 (regular space, default) and 2 (temporary analysis space). null or 0 is treated as 1.</p>
     * @param SpaceType <p>Filter by analysis space type. Valid values: 1 (regular space, default) and 2 (temporary analysis space). null or 0 is treated as 1.</p>
     */
    public void setSpaceType(Long SpaceType) {
        this.SpaceType = SpaceType;
    }

    /**
     * Get <p>Page number, starting from 1. If not specified, the default value is 1. If explicitly specified, the value must be greater than or equal to 1.</p> 
     * @return PageNumber <p>Page number, starting from 1. If not specified, the default value is 1. If explicitly specified, the value must be greater than or equal to 1.</p>
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set <p>Page number, starting from 1. If not specified, the default value is 1. If explicitly specified, the value must be greater than or equal to 1.</p>
     * @param PageNumber <p>Page number, starting from 1. If not specified, the default value is 1. If explicitly specified, the value must be greater than or equal to 1.</p>
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get <p>Number of items per page. If not specified, the default value is 10. If explicitly specified, the value must be between 10 and 200.</p> 
     * @return PageSize <p>Number of items per page. If not specified, the default value is 10. If explicitly specified, the value must be between 10 and 200.</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>Number of items per page. If not specified, the default value is 10. If explicitly specified, the value must be between 10 and 200.</p>
     * @param PageSize <p>Number of items per page. If not specified, the default value is 10. If explicitly specified, the value must be between 10 and 200.</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get <p>Name keyword.</p> 
     * @return Keyword <p>Name keyword.</p>
     */
    public String getKeyword() {
        return this.Keyword;
    }

    /**
     * Set <p>Name keyword.</p>
     * @param Keyword <p>Name keyword.</p>
     */
    public void setKeyword(String Keyword) {
        this.Keyword = Keyword;
    }

    /**
     * Get <p>List of analysis space IDs, which can be obtained through the ListAnalysisSpaces API.</p> 
     * @return AnalysisSpaceIds <p>List of analysis space IDs, which can be obtained through the ListAnalysisSpaces API.</p>
     */
    public String [] getAnalysisSpaceIds() {
        return this.AnalysisSpaceIds;
    }

    /**
     * Set <p>List of analysis space IDs, which can be obtained through the ListAnalysisSpaces API.</p>
     * @param AnalysisSpaceIds <p>List of analysis space IDs, which can be obtained through the ListAnalysisSpaces API.</p>
     */
    public void setAnalysisSpaceIds(String [] AnalysisSpaceIds) {
        this.AnalysisSpaceIds = AnalysisSpaceIds;
    }

    /**
     * Get <p>Start update time, in milliseconds timestamp.</p> 
     * @return StartUpdateTime <p>Start update time, in milliseconds timestamp.</p>
     */
    public Long getStartUpdateTime() {
        return this.StartUpdateTime;
    }

    /**
     * Set <p>Start update time, in milliseconds timestamp.</p>
     * @param StartUpdateTime <p>Start update time, in milliseconds timestamp.</p>
     */
    public void setStartUpdateTime(Long StartUpdateTime) {
        this.StartUpdateTime = StartUpdateTime;
    }

    public ListAnalysisSpacesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListAnalysisSpacesRequest(ListAnalysisSpacesRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.SpaceType != null) {
            this.SpaceType = new Long(source.SpaceType);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.Keyword != null) {
            this.Keyword = new String(source.Keyword);
        }
        if (source.AnalysisSpaceIds != null) {
            this.AnalysisSpaceIds = new String[source.AnalysisSpaceIds.length];
            for (int i = 0; i < source.AnalysisSpaceIds.length; i++) {
                this.AnalysisSpaceIds[i] = new String(source.AnalysisSpaceIds[i]);
            }
        }
        if (source.StartUpdateTime != null) {
            this.StartUpdateTime = new Long(source.StartUpdateTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "SpaceType", this.SpaceType);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamSimple(map, prefix + "Keyword", this.Keyword);
        this.setParamArraySimple(map, prefix + "AnalysisSpaceIds.", this.AnalysisSpaceIds);
        this.setParamSimple(map, prefix + "StartUpdateTime", this.StartUpdateTime);

    }
}

