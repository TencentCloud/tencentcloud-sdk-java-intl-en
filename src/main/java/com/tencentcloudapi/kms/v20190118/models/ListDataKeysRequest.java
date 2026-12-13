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
package com.tencentcloudapi.kms.v20190118.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ListDataKeysRequest extends AbstractModel {

    /**
    * <p>Same meaning as Offset in SQL queries. Indicates that this retrieval starts from the Offset-th element of the array arranged in a certain order. The default value is 0.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Same meaning as Limit in SQL queries. Indicates that a maximum of Limit elements are obtained this time. The default value is 10, and the maximum value is 200.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Filter by creator role. The default value 0 indicates data keys created by the user, and 1 indicates data keys automatically created by other authorized cloud products.</p>
    */
    @SerializedName("Role")
    @Expose
    private Long Role;

    /**
    * <p>HSM cluster ID corresponding to KMS Advanced Edition (valid only for KMS Exclusive/Managed service instances). You can obtain it by calling the API to query the HSM cluster list or view it on the cluster page in the console.</p>
    */
    @SerializedName("HsmClusterId")
    @Expose
    private String HsmClusterId;

    /**
     * Get <p>Same meaning as Offset in SQL queries. Indicates that this retrieval starts from the Offset-th element of the array arranged in a certain order. The default value is 0.</p> 
     * @return Offset <p>Same meaning as Offset in SQL queries. Indicates that this retrieval starts from the Offset-th element of the array arranged in a certain order. The default value is 0.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Same meaning as Offset in SQL queries. Indicates that this retrieval starts from the Offset-th element of the array arranged in a certain order. The default value is 0.</p>
     * @param Offset <p>Same meaning as Offset in SQL queries. Indicates that this retrieval starts from the Offset-th element of the array arranged in a certain order. The default value is 0.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>Same meaning as Limit in SQL queries. Indicates that a maximum of Limit elements are obtained this time. The default value is 10, and the maximum value is 200.</p> 
     * @return Limit <p>Same meaning as Limit in SQL queries. Indicates that a maximum of Limit elements are obtained this time. The default value is 10, and the maximum value is 200.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Same meaning as Limit in SQL queries. Indicates that a maximum of Limit elements are obtained this time. The default value is 10, and the maximum value is 200.</p>
     * @param Limit <p>Same meaning as Limit in SQL queries. Indicates that a maximum of Limit elements are obtained this time. The default value is 10, and the maximum value is 200.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>Filter by creator role. The default value 0 indicates data keys created by the user, and 1 indicates data keys automatically created by other authorized cloud products.</p> 
     * @return Role <p>Filter by creator role. The default value 0 indicates data keys created by the user, and 1 indicates data keys automatically created by other authorized cloud products.</p>
     */
    public Long getRole() {
        return this.Role;
    }

    /**
     * Set <p>Filter by creator role. The default value 0 indicates data keys created by the user, and 1 indicates data keys automatically created by other authorized cloud products.</p>
     * @param Role <p>Filter by creator role. The default value 0 indicates data keys created by the user, and 1 indicates data keys automatically created by other authorized cloud products.</p>
     */
    public void setRole(Long Role) {
        this.Role = Role;
    }

    /**
     * Get <p>HSM cluster ID corresponding to KMS Advanced Edition (valid only for KMS Exclusive/Managed service instances). You can obtain it by calling the API to query the HSM cluster list or view it on the cluster page in the console.</p> 
     * @return HsmClusterId <p>HSM cluster ID corresponding to KMS Advanced Edition (valid only for KMS Exclusive/Managed service instances). You can obtain it by calling the API to query the HSM cluster list or view it on the cluster page in the console.</p>
     */
    public String getHsmClusterId() {
        return this.HsmClusterId;
    }

    /**
     * Set <p>HSM cluster ID corresponding to KMS Advanced Edition (valid only for KMS Exclusive/Managed service instances). You can obtain it by calling the API to query the HSM cluster list or view it on the cluster page in the console.</p>
     * @param HsmClusterId <p>HSM cluster ID corresponding to KMS Advanced Edition (valid only for KMS Exclusive/Managed service instances). You can obtain it by calling the API to query the HSM cluster list or view it on the cluster page in the console.</p>
     */
    public void setHsmClusterId(String HsmClusterId) {
        this.HsmClusterId = HsmClusterId;
    }

    public ListDataKeysRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListDataKeysRequest(ListDataKeysRequest source) {
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Role != null) {
            this.Role = new Long(source.Role);
        }
        if (source.HsmClusterId != null) {
            this.HsmClusterId = new String(source.HsmClusterId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Role", this.Role);
        this.setParamSimple(map, prefix + "HsmClusterId", this.HsmClusterId);

    }
}

