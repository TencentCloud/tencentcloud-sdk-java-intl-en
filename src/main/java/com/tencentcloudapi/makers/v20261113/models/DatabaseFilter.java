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

public class DatabaseFilter extends AbstractModel {

    /**
    * <p>Database name prefix match, with LIKE wildcards escaped. Maximum length: 64.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Exact match. Valid values: CREATING, READY, MIGRATING, DELETING, and FAILED. DELETED is not accepted.</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Exact match by database region. Valid values: ap-guangzhou and ap-singapore.</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>Exact match by site. Maximum length: 64.</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
     * Get <p>Database name prefix match, with LIKE wildcards escaped. Maximum length: 64.</p> 
     * @return Name <p>Database name prefix match, with LIKE wildcards escaped. Maximum length: 64.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Database name prefix match, with LIKE wildcards escaped. Maximum length: 64.</p>
     * @param Name <p>Database name prefix match, with LIKE wildcards escaped. Maximum length: 64.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Exact match. Valid values: CREATING, READY, MIGRATING, DELETING, and FAILED. DELETED is not accepted.</p> 
     * @return Status <p>Exact match. Valid values: CREATING, READY, MIGRATING, DELETING, and FAILED. DELETED is not accepted.</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Exact match. Valid values: CREATING, READY, MIGRATING, DELETING, and FAILED. DELETED is not accepted.</p>
     * @param Status <p>Exact match. Valid values: CREATING, READY, MIGRATING, DELETING, and FAILED. DELETED is not accepted.</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Exact match by database region. Valid values: ap-guangzhou and ap-singapore.</p> 
     * @return Region <p>Exact match by database region. Valid values: ap-guangzhou and ap-singapore.</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>Exact match by database region. Valid values: ap-guangzhou and ap-singapore.</p>
     * @param Region <p>Exact match by database region. Valid values: ap-guangzhou and ap-singapore.</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>Exact match by site. Maximum length: 64.</p> 
     * @return ZoneId <p>Exact match by site. Maximum length: 64.</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Exact match by site. Maximum length: 64.</p>
     * @param ZoneId <p>Exact match by site. Maximum length: 64.</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    public DatabaseFilter() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DatabaseFilter(DatabaseFilter source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);

    }
}

