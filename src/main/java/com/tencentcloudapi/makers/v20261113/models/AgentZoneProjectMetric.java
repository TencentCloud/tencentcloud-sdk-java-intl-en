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

public class AgentZoneProjectMetric extends AbstractModel {

    /**
    * <p>Project ID.</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>Project name.</p>
    */
    @SerializedName("ProjectName")
    @Expose
    private String ProjectName;

    /**
    * <p>Number of Agent invocations</p>
    */
    @SerializedName("AgentCall")
    @Expose
    private Long AgentCall;

    /**
    * <p>Number of model invocations</p>
    */
    @SerializedName("ModelCall")
    @Expose
    private Long ModelCall;

    /**
     * Get <p>Project ID.</p> 
     * @return ProjectId <p>Project ID.</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>Project ID.</p>
     * @param ProjectId <p>Project ID.</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>Project name.</p> 
     * @return ProjectName <p>Project name.</p>
     */
    public String getProjectName() {
        return this.ProjectName;
    }

    /**
     * Set <p>Project name.</p>
     * @param ProjectName <p>Project name.</p>
     */
    public void setProjectName(String ProjectName) {
        this.ProjectName = ProjectName;
    }

    /**
     * Get <p>Number of Agent invocations</p> 
     * @return AgentCall <p>Number of Agent invocations</p>
     */
    public Long getAgentCall() {
        return this.AgentCall;
    }

    /**
     * Set <p>Number of Agent invocations</p>
     * @param AgentCall <p>Number of Agent invocations</p>
     */
    public void setAgentCall(Long AgentCall) {
        this.AgentCall = AgentCall;
    }

    /**
     * Get <p>Number of model invocations</p> 
     * @return ModelCall <p>Number of model invocations</p>
     */
    public Long getModelCall() {
        return this.ModelCall;
    }

    /**
     * Set <p>Number of model invocations</p>
     * @param ModelCall <p>Number of model invocations</p>
     */
    public void setModelCall(Long ModelCall) {
        this.ModelCall = ModelCall;
    }

    public AgentZoneProjectMetric() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AgentZoneProjectMetric(AgentZoneProjectMetric source) {
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.ProjectName != null) {
            this.ProjectName = new String(source.ProjectName);
        }
        if (source.AgentCall != null) {
            this.AgentCall = new Long(source.AgentCall);
        }
        if (source.ModelCall != null) {
            this.ModelCall = new Long(source.ModelCall);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "ProjectName", this.ProjectName);
        this.setParamSimple(map, prefix + "AgentCall", this.AgentCall);
        this.setParamSimple(map, prefix + "ModelCall", this.ModelCall);

    }
}

