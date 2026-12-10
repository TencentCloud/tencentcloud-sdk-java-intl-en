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

public class BlobTimeSeriesItem extends AbstractModel {

    /**
    * <p>Time bucket ID</p>
    */
    @SerializedName("TimeBucket")
    @Expose
    private String TimeBucket;

    /**
    * <p>Number of simple operations (reads)</p>
    */
    @SerializedName("SimpleOps")
    @Expose
    private Long SimpleOps;

    /**
    * <p>Number of complex operations (writes)</p>
    */
    @SerializedName("ComplexOps")
    @Expose
    private Long ComplexOps;

    /**
    * <p>Outbound public traffic (bytes)</p>
    */
    @SerializedName("EgressBytes")
    @Expose
    private Long EgressBytes;

    /**
    * <p>Inbound traffic (bytes)</p>
    */
    @SerializedName("IngressBytes")
    @Expose
    private Long IngressBytes;

    /**
     * Get <p>Time bucket ID</p> 
     * @return TimeBucket <p>Time bucket ID</p>
     */
    public String getTimeBucket() {
        return this.TimeBucket;
    }

    /**
     * Set <p>Time bucket ID</p>
     * @param TimeBucket <p>Time bucket ID</p>
     */
    public void setTimeBucket(String TimeBucket) {
        this.TimeBucket = TimeBucket;
    }

    /**
     * Get <p>Number of simple operations (reads)</p> 
     * @return SimpleOps <p>Number of simple operations (reads)</p>
     */
    public Long getSimpleOps() {
        return this.SimpleOps;
    }

    /**
     * Set <p>Number of simple operations (reads)</p>
     * @param SimpleOps <p>Number of simple operations (reads)</p>
     */
    public void setSimpleOps(Long SimpleOps) {
        this.SimpleOps = SimpleOps;
    }

    /**
     * Get <p>Number of complex operations (writes)</p> 
     * @return ComplexOps <p>Number of complex operations (writes)</p>
     */
    public Long getComplexOps() {
        return this.ComplexOps;
    }

    /**
     * Set <p>Number of complex operations (writes)</p>
     * @param ComplexOps <p>Number of complex operations (writes)</p>
     */
    public void setComplexOps(Long ComplexOps) {
        this.ComplexOps = ComplexOps;
    }

    /**
     * Get <p>Outbound public traffic (bytes)</p> 
     * @return EgressBytes <p>Outbound public traffic (bytes)</p>
     */
    public Long getEgressBytes() {
        return this.EgressBytes;
    }

    /**
     * Set <p>Outbound public traffic (bytes)</p>
     * @param EgressBytes <p>Outbound public traffic (bytes)</p>
     */
    public void setEgressBytes(Long EgressBytes) {
        this.EgressBytes = EgressBytes;
    }

    /**
     * Get <p>Inbound traffic (bytes)</p> 
     * @return IngressBytes <p>Inbound traffic (bytes)</p>
     */
    public Long getIngressBytes() {
        return this.IngressBytes;
    }

    /**
     * Set <p>Inbound traffic (bytes)</p>
     * @param IngressBytes <p>Inbound traffic (bytes)</p>
     */
    public void setIngressBytes(Long IngressBytes) {
        this.IngressBytes = IngressBytes;
    }

    public BlobTimeSeriesItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BlobTimeSeriesItem(BlobTimeSeriesItem source) {
        if (source.TimeBucket != null) {
            this.TimeBucket = new String(source.TimeBucket);
        }
        if (source.SimpleOps != null) {
            this.SimpleOps = new Long(source.SimpleOps);
        }
        if (source.ComplexOps != null) {
            this.ComplexOps = new Long(source.ComplexOps);
        }
        if (source.EgressBytes != null) {
            this.EgressBytes = new Long(source.EgressBytes);
        }
        if (source.IngressBytes != null) {
            this.IngressBytes = new Long(source.IngressBytes);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TimeBucket", this.TimeBucket);
        this.setParamSimple(map, prefix + "SimpleOps", this.SimpleOps);
        this.setParamSimple(map, prefix + "ComplexOps", this.ComplexOps);
        this.setParamSimple(map, prefix + "EgressBytes", this.EgressBytes);
        this.setParamSimple(map, prefix + "IngressBytes", this.IngressBytes);

    }
}

