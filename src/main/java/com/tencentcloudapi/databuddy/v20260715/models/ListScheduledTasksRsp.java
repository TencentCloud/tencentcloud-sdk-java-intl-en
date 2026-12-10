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

public class ListScheduledTasksRsp extends AbstractModel {

    /**
    * <p>List of tasks on the current page.</p>
    */
    @SerializedName("Tasks")
    @Expose
    private ScheduledTaskDetail [] Tasks;

    /**
    * <p>Total number of tasks that meet the filter criteria.</p>
    */
    @SerializedName("Total")
    @Expose
    private Long Total;

    /**
    * <p>Current page number, starting from 1.</p>
    */
    @SerializedName("Page")
    @Expose
    private Long Page;

    /**
    * <p>Actual number of items per page.</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
     * Get <p>List of tasks on the current page.</p> 
     * @return Tasks <p>List of tasks on the current page.</p>
     */
    public ScheduledTaskDetail [] getTasks() {
        return this.Tasks;
    }

    /**
     * Set <p>List of tasks on the current page.</p>
     * @param Tasks <p>List of tasks on the current page.</p>
     */
    public void setTasks(ScheduledTaskDetail [] Tasks) {
        this.Tasks = Tasks;
    }

    /**
     * Get <p>Total number of tasks that meet the filter criteria.</p> 
     * @return Total <p>Total number of tasks that meet the filter criteria.</p>
     */
    public Long getTotal() {
        return this.Total;
    }

    /**
     * Set <p>Total number of tasks that meet the filter criteria.</p>
     * @param Total <p>Total number of tasks that meet the filter criteria.</p>
     */
    public void setTotal(Long Total) {
        this.Total = Total;
    }

    /**
     * Get <p>Current page number, starting from 1.</p> 
     * @return Page <p>Current page number, starting from 1.</p>
     */
    public Long getPage() {
        return this.Page;
    }

    /**
     * Set <p>Current page number, starting from 1.</p>
     * @param Page <p>Current page number, starting from 1.</p>
     */
    public void setPage(Long Page) {
        this.Page = Page;
    }

    /**
     * Get <p>Actual number of items per page.</p> 
     * @return PageSize <p>Actual number of items per page.</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>Actual number of items per page.</p>
     * @param PageSize <p>Actual number of items per page.</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    public ListScheduledTasksRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListScheduledTasksRsp(ListScheduledTasksRsp source) {
        if (source.Tasks != null) {
            this.Tasks = new ScheduledTaskDetail[source.Tasks.length];
            for (int i = 0; i < source.Tasks.length; i++) {
                this.Tasks[i] = new ScheduledTaskDetail(source.Tasks[i]);
            }
        }
        if (source.Total != null) {
            this.Total = new Long(source.Total);
        }
        if (source.Page != null) {
            this.Page = new Long(source.Page);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Tasks.", this.Tasks);
        this.setParamSimple(map, prefix + "Total", this.Total);
        this.setParamSimple(map, prefix + "Page", this.Page);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);

    }
}

