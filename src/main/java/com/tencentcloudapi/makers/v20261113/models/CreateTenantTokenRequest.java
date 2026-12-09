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

public class CreateTenantTokenRequest extends AbstractModel {

    /**
    * <p>Makers site ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>Token name, 1 to 128 characters.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Tenant ID, up to 64 characters. Sub-tokens can only access projects created with the same TenantId.</p>
    */
    @SerializedName("TenantId")
    @Expose
    private String TenantId;

    /**
    * <p>Validity period, starting from the time of issuance.</p><p>Value range: [10, 315360000].</p><p>Unit: second</p>
    */
    @SerializedName("Expired")
    @Expose
    private Long Expired;

    /**
     * Get <p>Makers site ID</p> 
     * @return ZoneId <p>Makers site ID</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Makers site ID</p>
     * @param ZoneId <p>Makers site ID</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>Token name, 1 to 128 characters.</p> 
     * @return Name <p>Token name, 1 to 128 characters.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Token name, 1 to 128 characters.</p>
     * @param Name <p>Token name, 1 to 128 characters.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Tenant ID, up to 64 characters. Sub-tokens can only access projects created with the same TenantId.</p> 
     * @return TenantId <p>Tenant ID, up to 64 characters. Sub-tokens can only access projects created with the same TenantId.</p>
     */
    public String getTenantId() {
        return this.TenantId;
    }

    /**
     * Set <p>Tenant ID, up to 64 characters. Sub-tokens can only access projects created with the same TenantId.</p>
     * @param TenantId <p>Tenant ID, up to 64 characters. Sub-tokens can only access projects created with the same TenantId.</p>
     */
    public void setTenantId(String TenantId) {
        this.TenantId = TenantId;
    }

    /**
     * Get <p>Validity period, starting from the time of issuance.</p><p>Value range: [10, 315360000].</p><p>Unit: second</p> 
     * @return Expired <p>Validity period, starting from the time of issuance.</p><p>Value range: [10, 315360000].</p><p>Unit: second</p>
     */
    public Long getExpired() {
        return this.Expired;
    }

    /**
     * Set <p>Validity period, starting from the time of issuance.</p><p>Value range: [10, 315360000].</p><p>Unit: second</p>
     * @param Expired <p>Validity period, starting from the time of issuance.</p><p>Value range: [10, 315360000].</p><p>Unit: second</p>
     */
    public void setExpired(Long Expired) {
        this.Expired = Expired;
    }

    public CreateTenantTokenRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateTenantTokenRequest(CreateTenantTokenRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.TenantId != null) {
            this.TenantId = new String(source.TenantId);
        }
        if (source.Expired != null) {
            this.Expired = new Long(source.Expired);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "TenantId", this.TenantId);
        this.setParamSimple(map, prefix + "Expired", this.Expired);

    }
}

