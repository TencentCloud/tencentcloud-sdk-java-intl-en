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

public class KongServiceRoute extends AbstractModel {

    /**
    * <p>Service information.</p>
    */
    @SerializedName("Service")
    @Expose
    private KongServicePreview Service;

    /**
    * <p>Total number of routes.</p>
    */
    @SerializedName("RouteTotalCount")
    @Expose
    private Long RouteTotalCount;

    /**
    * <p>Indicates whether there are more routes.</p>
    */
    @SerializedName("RouteHasMore")
    @Expose
    private Boolean RouteHasMore;

    /**
    * <p>List of routes.</p>
    */
    @SerializedName("Routes")
    @Expose
    private KongRoutePreview [] Routes;

    /**
     * Get <p>Service information.</p> 
     * @return Service <p>Service information.</p>
     */
    public KongServicePreview getService() {
        return this.Service;
    }

    /**
     * Set <p>Service information.</p>
     * @param Service <p>Service information.</p>
     */
    public void setService(KongServicePreview Service) {
        this.Service = Service;
    }

    /**
     * Get <p>Total number of routes.</p> 
     * @return RouteTotalCount <p>Total number of routes.</p>
     */
    public Long getRouteTotalCount() {
        return this.RouteTotalCount;
    }

    /**
     * Set <p>Total number of routes.</p>
     * @param RouteTotalCount <p>Total number of routes.</p>
     */
    public void setRouteTotalCount(Long RouteTotalCount) {
        this.RouteTotalCount = RouteTotalCount;
    }

    /**
     * Get <p>Indicates whether there are more routes.</p> 
     * @return RouteHasMore <p>Indicates whether there are more routes.</p>
     */
    public Boolean getRouteHasMore() {
        return this.RouteHasMore;
    }

    /**
     * Set <p>Indicates whether there are more routes.</p>
     * @param RouteHasMore <p>Indicates whether there are more routes.</p>
     */
    public void setRouteHasMore(Boolean RouteHasMore) {
        this.RouteHasMore = RouteHasMore;
    }

    /**
     * Get <p>List of routes.</p> 
     * @return Routes <p>List of routes.</p>
     */
    public KongRoutePreview [] getRoutes() {
        return this.Routes;
    }

    /**
     * Set <p>List of routes.</p>
     * @param Routes <p>List of routes.</p>
     */
    public void setRoutes(KongRoutePreview [] Routes) {
        this.Routes = Routes;
    }

    public KongServiceRoute() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public KongServiceRoute(KongServiceRoute source) {
        if (source.Service != null) {
            this.Service = new KongServicePreview(source.Service);
        }
        if (source.RouteTotalCount != null) {
            this.RouteTotalCount = new Long(source.RouteTotalCount);
        }
        if (source.RouteHasMore != null) {
            this.RouteHasMore = new Boolean(source.RouteHasMore);
        }
        if (source.Routes != null) {
            this.Routes = new KongRoutePreview[source.Routes.length];
            for (int i = 0; i < source.Routes.length; i++) {
                this.Routes[i] = new KongRoutePreview(source.Routes[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Service.", this.Service);
        this.setParamSimple(map, prefix + "RouteTotalCount", this.RouteTotalCount);
        this.setParamSimple(map, prefix + "RouteHasMore", this.RouteHasMore);
        this.setParamArrayObj(map, prefix + "Routes.", this.Routes);

    }
}

