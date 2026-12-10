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

public class DeleteQueryRsp extends AbstractModel {

    /**
    * SQL script ID
    */
    @SerializedName("QueryId")
    @Expose
    private String QueryId;

    /**
    * Operation status: true (success) or false (failure)
    */
    @SerializedName("Status")
    @Expose
    private Boolean Status;

    /**
     * Get SQL script ID 
     * @return QueryId SQL script ID
     */
    public String getQueryId() {
        return this.QueryId;
    }

    /**
     * Set SQL script ID
     * @param QueryId SQL script ID
     */
    public void setQueryId(String QueryId) {
        this.QueryId = QueryId;
    }

    /**
     * Get Operation status: true (success) or false (failure) 
     * @return Status Operation status: true (success) or false (failure)
     */
    public Boolean getStatus() {
        return this.Status;
    }

    /**
     * Set Operation status: true (success) or false (failure)
     * @param Status Operation status: true (success) or false (failure)
     */
    public void setStatus(Boolean Status) {
        this.Status = Status;
    }

    public DeleteQueryRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteQueryRsp(DeleteQueryRsp source) {
        if (source.QueryId != null) {
            this.QueryId = new String(source.QueryId);
        }
        if (source.Status != null) {
            this.Status = new Boolean(source.Status);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "QueryId", this.QueryId);
        this.setParamSimple(map, prefix + "Status", this.Status);

    }
}

