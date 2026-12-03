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
package com.tencentcloudapi.cfs.v20190719.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class LifecyclePolicy extends AbstractModel {

    /**
    * <p>Time when the lifecycle management policy was created.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Lifecycle management policy ID.</p>
    */
    @SerializedName("LifecyclePolicyID")
    @Expose
    private String LifecyclePolicyID;

    /**
    * <p>Lifecycle management policy name.</p>
    */
    @SerializedName("LifecyclePolicyName")
    @Expose
    private String LifecyclePolicyName;

    /**
    * <p>List of management rules associated with the lifecycle management policy.</p>
    */
    @SerializedName("LifecycleRules")
    @Expose
    private LifecycleRule [] LifecycleRules;

    /**
    * <p>List of absolute paths of directories associated with the lifecycle management policy.</p>
    */
    @SerializedName("Paths")
    @Expose
    private PathInfo [] Paths;

    /**
     * Get <p>Time when the lifecycle management policy was created.</p> 
     * @return CreateTime <p>Time when the lifecycle management policy was created.</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Time when the lifecycle management policy was created.</p>
     * @param CreateTime <p>Time when the lifecycle management policy was created.</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Lifecycle management policy ID.</p> 
     * @return LifecyclePolicyID <p>Lifecycle management policy ID.</p>
     */
    public String getLifecyclePolicyID() {
        return this.LifecyclePolicyID;
    }

    /**
     * Set <p>Lifecycle management policy ID.</p>
     * @param LifecyclePolicyID <p>Lifecycle management policy ID.</p>
     */
    public void setLifecyclePolicyID(String LifecyclePolicyID) {
        this.LifecyclePolicyID = LifecyclePolicyID;
    }

    /**
     * Get <p>Lifecycle management policy name.</p> 
     * @return LifecyclePolicyName <p>Lifecycle management policy name.</p>
     */
    public String getLifecyclePolicyName() {
        return this.LifecyclePolicyName;
    }

    /**
     * Set <p>Lifecycle management policy name.</p>
     * @param LifecyclePolicyName <p>Lifecycle management policy name.</p>
     */
    public void setLifecyclePolicyName(String LifecyclePolicyName) {
        this.LifecyclePolicyName = LifecyclePolicyName;
    }

    /**
     * Get <p>List of management rules associated with the lifecycle management policy.</p> 
     * @return LifecycleRules <p>List of management rules associated with the lifecycle management policy.</p>
     */
    public LifecycleRule [] getLifecycleRules() {
        return this.LifecycleRules;
    }

    /**
     * Set <p>List of management rules associated with the lifecycle management policy.</p>
     * @param LifecycleRules <p>List of management rules associated with the lifecycle management policy.</p>
     */
    public void setLifecycleRules(LifecycleRule [] LifecycleRules) {
        this.LifecycleRules = LifecycleRules;
    }

    /**
     * Get <p>List of absolute paths of directories associated with the lifecycle management policy.</p> 
     * @return Paths <p>List of absolute paths of directories associated with the lifecycle management policy.</p>
     */
    public PathInfo [] getPaths() {
        return this.Paths;
    }

    /**
     * Set <p>List of absolute paths of directories associated with the lifecycle management policy.</p>
     * @param Paths <p>List of absolute paths of directories associated with the lifecycle management policy.</p>
     */
    public void setPaths(PathInfo [] Paths) {
        this.Paths = Paths;
    }

    public LifecyclePolicy() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LifecyclePolicy(LifecyclePolicy source) {
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.LifecyclePolicyID != null) {
            this.LifecyclePolicyID = new String(source.LifecyclePolicyID);
        }
        if (source.LifecyclePolicyName != null) {
            this.LifecyclePolicyName = new String(source.LifecyclePolicyName);
        }
        if (source.LifecycleRules != null) {
            this.LifecycleRules = new LifecycleRule[source.LifecycleRules.length];
            for (int i = 0; i < source.LifecycleRules.length; i++) {
                this.LifecycleRules[i] = new LifecycleRule(source.LifecycleRules[i]);
            }
        }
        if (source.Paths != null) {
            this.Paths = new PathInfo[source.Paths.length];
            for (int i = 0; i < source.Paths.length; i++) {
                this.Paths[i] = new PathInfo(source.Paths[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "LifecyclePolicyID", this.LifecyclePolicyID);
        this.setParamSimple(map, prefix + "LifecyclePolicyName", this.LifecyclePolicyName);
        this.setParamArrayObj(map, prefix + "LifecycleRules.", this.LifecycleRules);
        this.setParamArrayObj(map, prefix + "Paths.", this.Paths);

    }
}

