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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CustomGuardrailSyncFailure extends AbstractModel {

    /**
    * <p>Resource type. If the error is at the policy level, this value is policy.</p>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>Resource ID.</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>Underlying Kong Route ID.</p>
    */
    @SerializedName("RouteId")
    @Expose
    private String RouteId;

    /**
    * <p>Error summary.</p>
    */
    @SerializedName("Error")
    @Expose
    private String Error;

    /**
     * Get <p>Resource type. If the error is at the policy level, this value is policy.</p> 
     * @return ResourceType <p>Resource type. If the error is at the policy level, this value is policy.</p>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>Resource type. If the error is at the policy level, this value is policy.</p>
     * @param ResourceType <p>Resource type. If the error is at the policy level, this value is policy.</p>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>Resource ID.</p> 
     * @return ResourceId <p>Resource ID.</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>Resource ID.</p>
     * @param ResourceId <p>Resource ID.</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>Underlying Kong Route ID.</p> 
     * @return RouteId <p>Underlying Kong Route ID.</p>
     */
    public String getRouteId() {
        return this.RouteId;
    }

    /**
     * Set <p>Underlying Kong Route ID.</p>
     * @param RouteId <p>Underlying Kong Route ID.</p>
     */
    public void setRouteId(String RouteId) {
        this.RouteId = RouteId;
    }

    /**
     * Get <p>Error summary.</p> 
     * @return Error <p>Error summary.</p>
     */
    public String getError() {
        return this.Error;
    }

    /**
     * Set <p>Error summary.</p>
     * @param Error <p>Error summary.</p>
     */
    public void setError(String Error) {
        this.Error = Error;
    }

    public CustomGuardrailSyncFailure() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomGuardrailSyncFailure(CustomGuardrailSyncFailure source) {
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.RouteId != null) {
            this.RouteId = new String(source.RouteId);
        }
        if (source.Error != null) {
            this.Error = new String(source.Error);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "RouteId", this.RouteId);
        this.setParamSimple(map, prefix + "Error", this.Error);

    }
}

