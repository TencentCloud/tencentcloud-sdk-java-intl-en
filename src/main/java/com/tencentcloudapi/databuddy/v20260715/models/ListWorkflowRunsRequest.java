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

public class ListWorkflowRunsRequest extends AbstractModel {

    /**
    * <p>Workspace ID, which can be obtained through ListWorkspaces. Required.</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Page number, starting from 1. Optional. Default value: 1.</p>
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * <p>Number of items per page. Optional. Default value: 10. Value range: [10, 200].</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * <p>Workflow ID for exact match. Optional. Single value.</p><p>Value reference: <code>Data</code> returned by <a href="https://www.tencentcloud.com/document/api/1835/138002?from_cn_redirect=1">ListWorkflows</a></p>
    */
    @SerializedName("WorkflowId")
    @Expose
    private String WorkflowId;

    /**
    * <p>Workflow name keyword for fuzzy match on WorkflowName. Optional. Single value.</p>
    */
    @SerializedName("WorkflowNameKeyword")
    @Expose
    private String WorkflowNameKeyword;

    /**
    * <p>Lower bound of the run creation time for range match (CreateTime &gt;= this value), in milliseconds timestamp.<br>Optional. Single value. Corresponds to the output parameter WorkflowRun.CreateTime.</p>
    */
    @SerializedName("CreateStartTime")
    @Expose
    private String CreateStartTime;

    /**
    * <p>Upper bound of the run creation time for range match (CreateTime &lt;= this value), in milliseconds timestamp.<br>Optional. Single value. Corresponds to the output parameter WorkflowRun.CreateTime.</p>
    */
    @SerializedName("CreateEndTime")
    @Expose
    private String CreateEndTime;

    /**
    * <p>Run status for exact match. Optional. Multiple values (OR relationship between values). Run status. CREATE("Initializing"), QUEUED("Waiting"), PENDING("Preparing"), RUNNING("Running"), SKIPPED("Skipped"), SUCCESS("Succeeded"), FAILED("Failed"), TERMINATING("Terminating"), TERMINATED("Terminated"), CANCELLED("Manually canceled"), etc.</p>
    */
    @SerializedName("RunStates")
    @Expose
    private String [] RunStates;

    /**
    * <p>Error code for exact match. Optional. Multiple values (OR relationship between values).</p>
    */
    @SerializedName("ErrorCodeStrings")
    @Expose
    private String [] ErrorCodeStrings;

    /**
    * <p>UIN of the run creator for exact match. Optional. Multiple values (OR relationship between values).</p>
    */
    @SerializedName("RunUserUins")
    @Expose
    private String [] RunUserUins;

    /**
    * <p>Tag name ID for exact match, which can be obtained through tag-related APIs. Optional. Multiple values (OR relationship between values).</p>
    */
    @SerializedName("LabelKeyIds")
    @Expose
    private String [] LabelKeyIds;

    /**
    * <p>Tag value ID for exact match, which can be obtained through tag-related APIs. Optional. Multiple values (OR relationship between values).</p>
    */
    @SerializedName("LabelValueIds")
    @Expose
    private String [] LabelValueIds;

    /**
    * <p>Sort conditions. The priority of multiple conditions follows the array order. Optional. Default: CreateTime Desc.<br>Allowlist of sortable fields: CreateTime, EndTime, RunCostTime.</p>
    */
    @SerializedName("OrderBys")
    @Expose
    private OrderBy [] OrderBys;

    /**
     * Get <p>Workspace ID, which can be obtained through ListWorkspaces. Required.</p> 
     * @return WorkspaceId <p>Workspace ID, which can be obtained through ListWorkspaces. Required.</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Workspace ID, which can be obtained through ListWorkspaces. Required.</p>
     * @param WorkspaceId <p>Workspace ID, which can be obtained through ListWorkspaces. Required.</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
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
     * Get <p>Number of items per page. Optional. Default value: 10. Value range: [10, 200].</p> 
     * @return PageSize <p>Number of items per page. Optional. Default value: 10. Value range: [10, 200].</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>Number of items per page. Optional. Default value: 10. Value range: [10, 200].</p>
     * @param PageSize <p>Number of items per page. Optional. Default value: 10. Value range: [10, 200].</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get <p>Workflow ID for exact match. Optional. Single value.</p><p>Value reference: <code>Data</code> returned by <a href="https://www.tencentcloud.com/document/api/1835/138002?from_cn_redirect=1">ListWorkflows</a></p> 
     * @return WorkflowId <p>Workflow ID for exact match. Optional. Single value.</p><p>Value reference: <code>Data</code> returned by <a href="https://www.tencentcloud.com/document/api/1835/138002?from_cn_redirect=1">ListWorkflows</a></p>
     */
    public String getWorkflowId() {
        return this.WorkflowId;
    }

    /**
     * Set <p>Workflow ID for exact match. Optional. Single value.</p><p>Value reference: <code>Data</code> returned by <a href="https://www.tencentcloud.com/document/api/1835/138002?from_cn_redirect=1">ListWorkflows</a></p>
     * @param WorkflowId <p>Workflow ID for exact match. Optional. Single value.</p><p>Value reference: <code>Data</code> returned by <a href="https://www.tencentcloud.com/document/api/1835/138002?from_cn_redirect=1">ListWorkflows</a></p>
     */
    public void setWorkflowId(String WorkflowId) {
        this.WorkflowId = WorkflowId;
    }

    /**
     * Get <p>Workflow name keyword for fuzzy match on WorkflowName. Optional. Single value.</p> 
     * @return WorkflowNameKeyword <p>Workflow name keyword for fuzzy match on WorkflowName. Optional. Single value.</p>
     */
    public String getWorkflowNameKeyword() {
        return this.WorkflowNameKeyword;
    }

    /**
     * Set <p>Workflow name keyword for fuzzy match on WorkflowName. Optional. Single value.</p>
     * @param WorkflowNameKeyword <p>Workflow name keyword for fuzzy match on WorkflowName. Optional. Single value.</p>
     */
    public void setWorkflowNameKeyword(String WorkflowNameKeyword) {
        this.WorkflowNameKeyword = WorkflowNameKeyword;
    }

    /**
     * Get <p>Lower bound of the run creation time for range match (CreateTime &gt;= this value), in milliseconds timestamp.<br>Optional. Single value. Corresponds to the output parameter WorkflowRun.CreateTime.</p> 
     * @return CreateStartTime <p>Lower bound of the run creation time for range match (CreateTime &gt;= this value), in milliseconds timestamp.<br>Optional. Single value. Corresponds to the output parameter WorkflowRun.CreateTime.</p>
     */
    public String getCreateStartTime() {
        return this.CreateStartTime;
    }

    /**
     * Set <p>Lower bound of the run creation time for range match (CreateTime &gt;= this value), in milliseconds timestamp.<br>Optional. Single value. Corresponds to the output parameter WorkflowRun.CreateTime.</p>
     * @param CreateStartTime <p>Lower bound of the run creation time for range match (CreateTime &gt;= this value), in milliseconds timestamp.<br>Optional. Single value. Corresponds to the output parameter WorkflowRun.CreateTime.</p>
     */
    public void setCreateStartTime(String CreateStartTime) {
        this.CreateStartTime = CreateStartTime;
    }

    /**
     * Get <p>Upper bound of the run creation time for range match (CreateTime &lt;= this value), in milliseconds timestamp.<br>Optional. Single value. Corresponds to the output parameter WorkflowRun.CreateTime.</p> 
     * @return CreateEndTime <p>Upper bound of the run creation time for range match (CreateTime &lt;= this value), in milliseconds timestamp.<br>Optional. Single value. Corresponds to the output parameter WorkflowRun.CreateTime.</p>
     */
    public String getCreateEndTime() {
        return this.CreateEndTime;
    }

    /**
     * Set <p>Upper bound of the run creation time for range match (CreateTime &lt;= this value), in milliseconds timestamp.<br>Optional. Single value. Corresponds to the output parameter WorkflowRun.CreateTime.</p>
     * @param CreateEndTime <p>Upper bound of the run creation time for range match (CreateTime &lt;= this value), in milliseconds timestamp.<br>Optional. Single value. Corresponds to the output parameter WorkflowRun.CreateTime.</p>
     */
    public void setCreateEndTime(String CreateEndTime) {
        this.CreateEndTime = CreateEndTime;
    }

    /**
     * Get <p>Run status for exact match. Optional. Multiple values (OR relationship between values). Run status. CREATE("Initializing"), QUEUED("Waiting"), PENDING("Preparing"), RUNNING("Running"), SKIPPED("Skipped"), SUCCESS("Succeeded"), FAILED("Failed"), TERMINATING("Terminating"), TERMINATED("Terminated"), CANCELLED("Manually canceled"), etc.</p> 
     * @return RunStates <p>Run status for exact match. Optional. Multiple values (OR relationship between values). Run status. CREATE("Initializing"), QUEUED("Waiting"), PENDING("Preparing"), RUNNING("Running"), SKIPPED("Skipped"), SUCCESS("Succeeded"), FAILED("Failed"), TERMINATING("Terminating"), TERMINATED("Terminated"), CANCELLED("Manually canceled"), etc.</p>
     */
    public String [] getRunStates() {
        return this.RunStates;
    }

    /**
     * Set <p>Run status for exact match. Optional. Multiple values (OR relationship between values). Run status. CREATE("Initializing"), QUEUED("Waiting"), PENDING("Preparing"), RUNNING("Running"), SKIPPED("Skipped"), SUCCESS("Succeeded"), FAILED("Failed"), TERMINATING("Terminating"), TERMINATED("Terminated"), CANCELLED("Manually canceled"), etc.</p>
     * @param RunStates <p>Run status for exact match. Optional. Multiple values (OR relationship between values). Run status. CREATE("Initializing"), QUEUED("Waiting"), PENDING("Preparing"), RUNNING("Running"), SKIPPED("Skipped"), SUCCESS("Succeeded"), FAILED("Failed"), TERMINATING("Terminating"), TERMINATED("Terminated"), CANCELLED("Manually canceled"), etc.</p>
     */
    public void setRunStates(String [] RunStates) {
        this.RunStates = RunStates;
    }

    /**
     * Get <p>Error code for exact match. Optional. Multiple values (OR relationship between values).</p> 
     * @return ErrorCodeStrings <p>Error code for exact match. Optional. Multiple values (OR relationship between values).</p>
     */
    public String [] getErrorCodeStrings() {
        return this.ErrorCodeStrings;
    }

    /**
     * Set <p>Error code for exact match. Optional. Multiple values (OR relationship between values).</p>
     * @param ErrorCodeStrings <p>Error code for exact match. Optional. Multiple values (OR relationship between values).</p>
     */
    public void setErrorCodeStrings(String [] ErrorCodeStrings) {
        this.ErrorCodeStrings = ErrorCodeStrings;
    }

    /**
     * Get <p>UIN of the run creator for exact match. Optional. Multiple values (OR relationship between values).</p> 
     * @return RunUserUins <p>UIN of the run creator for exact match. Optional. Multiple values (OR relationship between values).</p>
     */
    public String [] getRunUserUins() {
        return this.RunUserUins;
    }

    /**
     * Set <p>UIN of the run creator for exact match. Optional. Multiple values (OR relationship between values).</p>
     * @param RunUserUins <p>UIN of the run creator for exact match. Optional. Multiple values (OR relationship between values).</p>
     */
    public void setRunUserUins(String [] RunUserUins) {
        this.RunUserUins = RunUserUins;
    }

    /**
     * Get <p>Tag name ID for exact match, which can be obtained through tag-related APIs. Optional. Multiple values (OR relationship between values).</p> 
     * @return LabelKeyIds <p>Tag name ID for exact match, which can be obtained through tag-related APIs. Optional. Multiple values (OR relationship between values).</p>
     */
    public String [] getLabelKeyIds() {
        return this.LabelKeyIds;
    }

    /**
     * Set <p>Tag name ID for exact match, which can be obtained through tag-related APIs. Optional. Multiple values (OR relationship between values).</p>
     * @param LabelKeyIds <p>Tag name ID for exact match, which can be obtained through tag-related APIs. Optional. Multiple values (OR relationship between values).</p>
     */
    public void setLabelKeyIds(String [] LabelKeyIds) {
        this.LabelKeyIds = LabelKeyIds;
    }

    /**
     * Get <p>Tag value ID for exact match, which can be obtained through tag-related APIs. Optional. Multiple values (OR relationship between values).</p> 
     * @return LabelValueIds <p>Tag value ID for exact match, which can be obtained through tag-related APIs. Optional. Multiple values (OR relationship between values).</p>
     */
    public String [] getLabelValueIds() {
        return this.LabelValueIds;
    }

    /**
     * Set <p>Tag value ID for exact match, which can be obtained through tag-related APIs. Optional. Multiple values (OR relationship between values).</p>
     * @param LabelValueIds <p>Tag value ID for exact match, which can be obtained through tag-related APIs. Optional. Multiple values (OR relationship between values).</p>
     */
    public void setLabelValueIds(String [] LabelValueIds) {
        this.LabelValueIds = LabelValueIds;
    }

    /**
     * Get <p>Sort conditions. The priority of multiple conditions follows the array order. Optional. Default: CreateTime Desc.<br>Allowlist of sortable fields: CreateTime, EndTime, RunCostTime.</p> 
     * @return OrderBys <p>Sort conditions. The priority of multiple conditions follows the array order. Optional. Default: CreateTime Desc.<br>Allowlist of sortable fields: CreateTime, EndTime, RunCostTime.</p>
     */
    public OrderBy [] getOrderBys() {
        return this.OrderBys;
    }

    /**
     * Set <p>Sort conditions. The priority of multiple conditions follows the array order. Optional. Default: CreateTime Desc.<br>Allowlist of sortable fields: CreateTime, EndTime, RunCostTime.</p>
     * @param OrderBys <p>Sort conditions. The priority of multiple conditions follows the array order. Optional. Default: CreateTime Desc.<br>Allowlist of sortable fields: CreateTime, EndTime, RunCostTime.</p>
     */
    public void setOrderBys(OrderBy [] OrderBys) {
        this.OrderBys = OrderBys;
    }

    public ListWorkflowRunsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListWorkflowRunsRequest(ListWorkflowRunsRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.WorkflowId != null) {
            this.WorkflowId = new String(source.WorkflowId);
        }
        if (source.WorkflowNameKeyword != null) {
            this.WorkflowNameKeyword = new String(source.WorkflowNameKeyword);
        }
        if (source.CreateStartTime != null) {
            this.CreateStartTime = new String(source.CreateStartTime);
        }
        if (source.CreateEndTime != null) {
            this.CreateEndTime = new String(source.CreateEndTime);
        }
        if (source.RunStates != null) {
            this.RunStates = new String[source.RunStates.length];
            for (int i = 0; i < source.RunStates.length; i++) {
                this.RunStates[i] = new String(source.RunStates[i]);
            }
        }
        if (source.ErrorCodeStrings != null) {
            this.ErrorCodeStrings = new String[source.ErrorCodeStrings.length];
            for (int i = 0; i < source.ErrorCodeStrings.length; i++) {
                this.ErrorCodeStrings[i] = new String(source.ErrorCodeStrings[i]);
            }
        }
        if (source.RunUserUins != null) {
            this.RunUserUins = new String[source.RunUserUins.length];
            for (int i = 0; i < source.RunUserUins.length; i++) {
                this.RunUserUins[i] = new String(source.RunUserUins[i]);
            }
        }
        if (source.LabelKeyIds != null) {
            this.LabelKeyIds = new String[source.LabelKeyIds.length];
            for (int i = 0; i < source.LabelKeyIds.length; i++) {
                this.LabelKeyIds[i] = new String(source.LabelKeyIds[i]);
            }
        }
        if (source.LabelValueIds != null) {
            this.LabelValueIds = new String[source.LabelValueIds.length];
            for (int i = 0; i < source.LabelValueIds.length; i++) {
                this.LabelValueIds[i] = new String(source.LabelValueIds[i]);
            }
        }
        if (source.OrderBys != null) {
            this.OrderBys = new OrderBy[source.OrderBys.length];
            for (int i = 0; i < source.OrderBys.length; i++) {
                this.OrderBys[i] = new OrderBy(source.OrderBys[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamSimple(map, prefix + "WorkflowId", this.WorkflowId);
        this.setParamSimple(map, prefix + "WorkflowNameKeyword", this.WorkflowNameKeyword);
        this.setParamSimple(map, prefix + "CreateStartTime", this.CreateStartTime);
        this.setParamSimple(map, prefix + "CreateEndTime", this.CreateEndTime);
        this.setParamArraySimple(map, prefix + "RunStates.", this.RunStates);
        this.setParamArraySimple(map, prefix + "ErrorCodeStrings.", this.ErrorCodeStrings);
        this.setParamArraySimple(map, prefix + "RunUserUins.", this.RunUserUins);
        this.setParamArraySimple(map, prefix + "LabelKeyIds.", this.LabelKeyIds);
        this.setParamArraySimple(map, prefix + "LabelValueIds.", this.LabelValueIds);
        this.setParamArrayObj(map, prefix + "OrderBys.", this.OrderBys);

    }
}

