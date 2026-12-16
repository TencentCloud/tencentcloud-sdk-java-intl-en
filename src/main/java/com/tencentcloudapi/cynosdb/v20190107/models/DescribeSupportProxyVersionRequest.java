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
package com.tencentcloudapi.cynosdb.v20190107.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeSupportProxyVersionRequest extends AbstractModel {

    /**
    * <p>Cluster ID. Either this parameter or Zone/DbVersion/CynosVersion is required: It is required when querying proxy versions supported by existing clusters; If not passed, it indicates a pre-creation query scenario, in which case Zone, DbVersion, and CynosVersion must be passed at the same time.</p>
    */
    @SerializedName("ClusterId")
    @Expose
    private String ClusterId;

    /**
    * <p>Database proxy group ID. It is valid only when ClusterId is passed. If passed, the current proxy version is returned.</p>
    */
    @SerializedName("ProxyGroupId")
    @Expose
    private String ProxyGroupId;

    /**
    * <p>AZ, such as ap-guangzhou-3. It is required in the pre-creation query scenario (when ClusterId is not passed).</p>
    */
    @SerializedName("Zone")
    @Expose
    private String Zone;

    /**
    * <p>Database engine version, such as 5.7 and 8.0. It is required in the pre-creation query scenario (when ClusterId is not passed).</p>
    */
    @SerializedName("DbVersion")
    @Expose
    private String DbVersion;

    /**
    * <p>Target kernel version, such as 3.1.20.001. It is required in the pre-creation query scenario (when ClusterId is not passed).</p>
    */
    @SerializedName("CynosVersion")
    @Expose
    private String CynosVersion;

    /**
    * <p>Storage version. Valid values: 1.0 and 2.0. This parameter is optional and valid only in the pre-creation query scenario.</p>
    */
    @SerializedName("StorageVersion")
    @Expose
    private String StorageVersion;

    /**
     * Get <p>Cluster ID. Either this parameter or Zone/DbVersion/CynosVersion is required: It is required when querying proxy versions supported by existing clusters; If not passed, it indicates a pre-creation query scenario, in which case Zone, DbVersion, and CynosVersion must be passed at the same time.</p> 
     * @return ClusterId <p>Cluster ID. Either this parameter or Zone/DbVersion/CynosVersion is required: It is required when querying proxy versions supported by existing clusters; If not passed, it indicates a pre-creation query scenario, in which case Zone, DbVersion, and CynosVersion must be passed at the same time.</p>
     */
    public String getClusterId() {
        return this.ClusterId;
    }

    /**
     * Set <p>Cluster ID. Either this parameter or Zone/DbVersion/CynosVersion is required: It is required when querying proxy versions supported by existing clusters; If not passed, it indicates a pre-creation query scenario, in which case Zone, DbVersion, and CynosVersion must be passed at the same time.</p>
     * @param ClusterId <p>Cluster ID. Either this parameter or Zone/DbVersion/CynosVersion is required: It is required when querying proxy versions supported by existing clusters; If not passed, it indicates a pre-creation query scenario, in which case Zone, DbVersion, and CynosVersion must be passed at the same time.</p>
     */
    public void setClusterId(String ClusterId) {
        this.ClusterId = ClusterId;
    }

    /**
     * Get <p>Database proxy group ID. It is valid only when ClusterId is passed. If passed, the current proxy version is returned.</p> 
     * @return ProxyGroupId <p>Database proxy group ID. It is valid only when ClusterId is passed. If passed, the current proxy version is returned.</p>
     */
    public String getProxyGroupId() {
        return this.ProxyGroupId;
    }

    /**
     * Set <p>Database proxy group ID. It is valid only when ClusterId is passed. If passed, the current proxy version is returned.</p>
     * @param ProxyGroupId <p>Database proxy group ID. It is valid only when ClusterId is passed. If passed, the current proxy version is returned.</p>
     */
    public void setProxyGroupId(String ProxyGroupId) {
        this.ProxyGroupId = ProxyGroupId;
    }

    /**
     * Get <p>AZ, such as ap-guangzhou-3. It is required in the pre-creation query scenario (when ClusterId is not passed).</p> 
     * @return Zone <p>AZ, such as ap-guangzhou-3. It is required in the pre-creation query scenario (when ClusterId is not passed).</p>
     */
    public String getZone() {
        return this.Zone;
    }

    /**
     * Set <p>AZ, such as ap-guangzhou-3. It is required in the pre-creation query scenario (when ClusterId is not passed).</p>
     * @param Zone <p>AZ, such as ap-guangzhou-3. It is required in the pre-creation query scenario (when ClusterId is not passed).</p>
     */
    public void setZone(String Zone) {
        this.Zone = Zone;
    }

    /**
     * Get <p>Database engine version, such as 5.7 and 8.0. It is required in the pre-creation query scenario (when ClusterId is not passed).</p> 
     * @return DbVersion <p>Database engine version, such as 5.7 and 8.0. It is required in the pre-creation query scenario (when ClusterId is not passed).</p>
     */
    public String getDbVersion() {
        return this.DbVersion;
    }

    /**
     * Set <p>Database engine version, such as 5.7 and 8.0. It is required in the pre-creation query scenario (when ClusterId is not passed).</p>
     * @param DbVersion <p>Database engine version, such as 5.7 and 8.0. It is required in the pre-creation query scenario (when ClusterId is not passed).</p>
     */
    public void setDbVersion(String DbVersion) {
        this.DbVersion = DbVersion;
    }

    /**
     * Get <p>Target kernel version, such as 3.1.20.001. It is required in the pre-creation query scenario (when ClusterId is not passed).</p> 
     * @return CynosVersion <p>Target kernel version, such as 3.1.20.001. It is required in the pre-creation query scenario (when ClusterId is not passed).</p>
     */
    public String getCynosVersion() {
        return this.CynosVersion;
    }

    /**
     * Set <p>Target kernel version, such as 3.1.20.001. It is required in the pre-creation query scenario (when ClusterId is not passed).</p>
     * @param CynosVersion <p>Target kernel version, such as 3.1.20.001. It is required in the pre-creation query scenario (when ClusterId is not passed).</p>
     */
    public void setCynosVersion(String CynosVersion) {
        this.CynosVersion = CynosVersion;
    }

    /**
     * Get <p>Storage version. Valid values: 1.0 and 2.0. This parameter is optional and valid only in the pre-creation query scenario.</p> 
     * @return StorageVersion <p>Storage version. Valid values: 1.0 and 2.0. This parameter is optional and valid only in the pre-creation query scenario.</p>
     */
    public String getStorageVersion() {
        return this.StorageVersion;
    }

    /**
     * Set <p>Storage version. Valid values: 1.0 and 2.0. This parameter is optional and valid only in the pre-creation query scenario.</p>
     * @param StorageVersion <p>Storage version. Valid values: 1.0 and 2.0. This parameter is optional and valid only in the pre-creation query scenario.</p>
     */
    public void setStorageVersion(String StorageVersion) {
        this.StorageVersion = StorageVersion;
    }

    public DescribeSupportProxyVersionRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeSupportProxyVersionRequest(DescribeSupportProxyVersionRequest source) {
        if (source.ClusterId != null) {
            this.ClusterId = new String(source.ClusterId);
        }
        if (source.ProxyGroupId != null) {
            this.ProxyGroupId = new String(source.ProxyGroupId);
        }
        if (source.Zone != null) {
            this.Zone = new String(source.Zone);
        }
        if (source.DbVersion != null) {
            this.DbVersion = new String(source.DbVersion);
        }
        if (source.CynosVersion != null) {
            this.CynosVersion = new String(source.CynosVersion);
        }
        if (source.StorageVersion != null) {
            this.StorageVersion = new String(source.StorageVersion);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ClusterId", this.ClusterId);
        this.setParamSimple(map, prefix + "ProxyGroupId", this.ProxyGroupId);
        this.setParamSimple(map, prefix + "Zone", this.Zone);
        this.setParamSimple(map, prefix + "DbVersion", this.DbVersion);
        this.setParamSimple(map, prefix + "CynosVersion", this.CynosVersion);
        this.setParamSimple(map, prefix + "StorageVersion", this.StorageVersion);

    }
}

